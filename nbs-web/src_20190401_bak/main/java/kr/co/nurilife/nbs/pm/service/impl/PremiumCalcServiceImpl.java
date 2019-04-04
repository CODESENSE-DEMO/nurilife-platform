package kr.co.nurilife.nbs.pm.service.impl;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.cmm.util.CmmUtil;
import kr.co.nurilife.nbs.nb.service.NbContractVO;
import kr.co.nurilife.nbs.nb.service.NbRiderVO;
import kr.co.nurilife.nbs.pm.service.PmCalcVO;
import kr.co.nurilife.nbs.pm.service.PremiumCalcService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PremiumCalcServiceImpl.java
 * @Description : 보험료 계산 엔진 (상품별 요율/특약/할인/납입주기)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.08     한승우         최초생성
 * @ 2018.11.05     조은비         CSR-2018-0533 다자녀 할인 추가
 * @ 2019.04.01     오지은         CSR-2019-0121 할인율 하드코딩 전환 (TB_PM_DISCOUNT 미사용)
 * @ 2021.07.01     서준호         CSR-2021-0388 4세대 실손 요율 추가
 * @ 2023.06.20     조은비         CSR-2023-0608 개인정보 마스킹 적용
 *
 * @author 누리생명 신계약시스템 구축 TF (한승우)
 * @since 2016.05.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("premiumCalcService")
public class PremiumCalcServiceImpl extends EgovAbstractServiceImpl implements PremiumCalcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PremiumCalcServiceImpl.class);

	/** 실손 세대별 보험료 계수 (index = 세대) */
	private static final double[] MR_GEN_FACTOR = { 0, 1.32, 1.18, 1.00, 0.86 };

	/** 납입주기 환산 계수 (월납 대비) */
	private static final double PAY_CYCLE_03 = 2.98;
	private static final double PAY_CYCLE_06 = 5.93;
	private static final double PAY_CYCLE_12 = 11.70;

	@Resource(name = "pmCalcMapper")
	private PmCalcMapper pmCalcMapper;

	/* ======================================================================
	 * 1. 서비스
	 * ====================================================================== */

	/**
	 * 보험료 계산
	 * <pre>
	 * 1) 보험나이 산출
	 * 2) 주계약 보험료 (상품별 요율, 월납 기준)
	 * 3) 특약 보험료
	 * 4) 할증 (주계약에만 적용)
	 * 5) 할인 (고액/자동이체/다자녀/우량체/온라인)
	 * 6) 납입주기 환산
	 * 7) 10원 미만 절사
	 * </pre>
	 */
	@Override
	public PmCalcVO calcPremium(PmCalcVO vo) throws Exception {
		vo.setInsAge(calcInsAge(vo.getBirthDt(), vo.getContDt()));

		long base = calcBasePremium(vo);
		vo.setBasePremium(base);
		if (base <= 0L) {
			vo.setFinalPremium(0L);
			return vo;
		}

		long rider = calcRiderPremium(vo);
		vo.setRiderPremium(rider);

		long extra = base * vo.getExtraRate() / 100;
		vo.setExtraAmt(extra);

		long monthly = base + rider + extra;
		long disc = applyDiscount(vo, monthly);
		vo.setDiscAmt(disc);

		long premium = applyPayCycle(vo, monthly - disc);
		vo.setFinalPremium(truncPremium(premium));

		LOGGER.debug("calcPremium " + vo.getProdCd() + " base=" + base + ", rider=" + rider + ", extra=" + extra + ", disc="
				+ disc + ", final=" + vo.getFinalPremium());
		return vo;
	}

	@Override
	public PmCalcVO recalcContract(String contNo, String userId) throws Exception {
		NbContractVO cont = pmCalcMapper.selectContractForCalc(contNo);
		if (cont == null) {
			throw processException("fail.nb.notfound", new String[] { contNo });
		}
		PmCalcVO vo = new PmCalcVO();
		vo.setContNo(contNo);
		vo.setProdCd(cont.getProdCd());
		vo.setProdCatCd(cont.getProdCatCd());
		vo.setSexCd(cont.getSexCd());
		vo.setBirthDt(cont.getBirthDt());
		vo.setContDt(cont.getContDt());
		vo.setSumAssured(CmmUtil.toLong(cont.getSumAssured()));
		vo.setPayCycleCd(cont.getPayCycleCd());
		vo.setPayTermYy(CmmUtil.toInt(cont.getPayTermYy()));
		vo.setInsTermYy(CmmUtil.toInt(cont.getInsTermYy()));
		vo.setChannelCd(cont.getChannelCd());
		vo.setSmokeYn(cont.getSmokeYn());
		vo.setUwGradeCd(cont.getUwGradeCd());
		vo.setExtraRate(CmmUtil.toInt(cont.getExtraRate()));
		vo.setRiderList(pmCalcMapper.selectRiderList(contNo));
		calcPremium(vo);

		Map<String, Object> param = new HashMap<String, Object>();
		param.put("contNo", contNo);
		param.put("prodCd", vo.getProdCd());
		param.put("insAge", vo.getInsAge());
		param.put("sexCd", vo.getSexCd());
		param.put("sumAssured", vo.getSumAssured());
		param.put("basePremium", vo.getBasePremium());
		param.put("discAmt", vo.getDiscAmt());
		param.put("extraAmt", vo.getExtraAmt());
		param.put("finalPremium", vo.getFinalPremium());
		param.put("userId", userId);
		pmCalcMapper.insertCalcHist(param);
		pmCalcMapper.updateContractPremium(param);
		return vo;
	}

	/**
	 * 보험나이 (계약일 기준, 6개월 이상 끝수 1세 올림)
	 */
	@Override
	public int calcInsAge(String birthDt, String contDt) {
		if (CmmUtil.isEmpty(birthDt) || CmmUtil.isEmpty(contDt)) {
			return 0;
		}
		int months = CmmUtil.diffMonths(birthDt, contDt);
		int age = months / 12;
		if (months % 12 >= 6) {
			age++;
		}
		return age;
	}

	/* ======================================================================
	 * 2. 주계약 보험료
	 * ====================================================================== */

	private long calcBasePremium(PmCalcVO vo) throws Exception {
		String prodCd = vo.getProdCd();
		long prem;
		if ("L0101".equals(prodCd)) {
			prem = calcL0101(vo);
		} else if ("L0102".equals(prodCd)) {
			prem = calcL0102(vo);
		} else if ("L0103".equals(prodCd)) {
			prem = calcL0103(vo);
		} else if ("L0104".equals(prodCd)) {
			prem = calcL0104(vo);
		} else if ("L0105".equals(prodCd)) {
			prem = calcL0105(vo);
		} else if ("L0106".equals(prodCd)) {
			prem = calcL0106(vo);
		} else if ("L0201".equals(prodCd)) {
			prem = calcL0201(vo);
		} else if ("L0202".equals(prodCd)) {
			prem = calcL0202(vo);
		} else if ("L0203".equals(prodCd)) {
			prem = calcL0203(vo);
		} else if ("L0204".equals(prodCd)) {
			prem = calcL0204(vo);
		} else if ("L0205".equals(prodCd)) {
			prem = calcL0205(vo);
		} else if ("H0301".equals(prodCd)) {
			prem = calcH0301(vo);
		} else if ("H0302".equals(prodCd)) {
			prem = calcH0302(vo);
		} else if ("H0303".equals(prodCd)) {
			prem = calcH0303(vo);
		} else if ("H0304".equals(prodCd)) {
			prem = calcH0304(vo);
		} else if ("H0305".equals(prodCd)) {
			prem = calcH0305(vo);
		} else if ("H0306".equals(prodCd)) {
			prem = calcH0306(vo);
		} else if ("H0401".equals(prodCd)) {
			prem = calcH0401(vo);
		} else if ("H0402".equals(prodCd)) {
			prem = calcH0402(vo);
		} else if ("H0403".equals(prodCd)) {
			prem = calcH0403(vo);
		} else if ("H0404".equals(prodCd)) {
			prem = calcH0404(vo);
		} else if ("H0501".equals(prodCd)) {
			prem = calcH0501(vo);
		} else if ("H0502".equals(prodCd)) {
			prem = calcH0502(vo);
		} else if ("H0503".equals(prodCd)) {
			prem = calcH0503(vo);
		} else if ("H0504".equals(prodCd)) {
			prem = calcH0504(vo);
		} else if ("H0505".equals(prodCd)) {
			prem = calcH0505(vo);
		} else if ("H0601".equals(prodCd)) {
			prem = calcH0601(vo);
		} else if ("H0602".equals(prodCd)) {
			prem = calcH0602(vo);
		} else if ("H0603".equals(prodCd)) {
			prem = calcH0603(vo);
		} else if ("H0604".equals(prodCd)) {
			prem = calcH0604(vo);
		} else if ("A0701".equals(prodCd)) {
			prem = calcA0701(vo);
		} else if ("A0702".equals(prodCd)) {
			prem = calcA0702(vo);
		} else if ("A0703".equals(prodCd)) {
			prem = calcA0703(vo);
		} else if ("A0704".equals(prodCd)) {
			prem = calcA0704(vo);
		} else if ("S0801".equals(prodCd)) {
			prem = calcS0801(vo);
		} else if ("S0802".equals(prodCd)) {
			prem = calcS0802(vo);
		} else if ("S0803".equals(prodCd)) {
			prem = calcS0803(vo);
		} else if ("H0901".equals(prodCd)) {
			prem = calcH0901(vo);
		} else if ("H0902".equals(prodCd)) {
			prem = calcH0902(vo);
		} else if ("H0903".equals(prodCd)) {
			prem = calcH0903(vo);
		} else {
			throw processException("fail.pm.product", new String[] { prodCd });
		}
		return prem;
	}

	private double getRate(double[] table, int idx) {
		if (idx < 0 || idx >= table.length) {
			return 0d;
		}
		return table[idx];
	}

	/* ======================================================================
	 * 3. 특약 보험료
	 * ====================================================================== */

	private long calcRiderPremium(PmCalcVO vo) throws Exception {
		List<NbRiderVO> riders = vo.getRiderList();
		if (riders == null) {
			return 0L;
		}
		long sum = 0L;
		for (NbRiderVO r : riders) {
			long p = calcOneRider(vo, r.getRiderCd(), CmmUtil.toLong(r.getRiderSumAssured()));
			r.setRiderPremium(String.valueOf(p));
			sum += p;
		}
		return sum;
	}

	private long calcOneRider(PmCalcVO vo, String riderCd, long riderSa) {
		int age = vo.getInsAge();
		boolean male = "1".equals(vo.getSexCd());
		long prem;
		if ("R10001".equals(riderCd)) {
			// 재해사망특약
			double rate;
			if (age <= 29) {
				rate = 0.516;
			} else if (age <= 39) {
				rate = 0.738;
			} else if (age <= 49) {
				rate = 0.866;
			} else if (age <= 59) {
				rate = 1.378;
			} else {
				rate = 2.085;
			}
			if (!male) {
				rate = rate * 1.2;
			}
			prem = (long) (riderSa / 10000L * rate);
		} else if ("R10002".equals(riderCd)) {
			// 정기사망특약
			double rate;
			if (age <= 29) {
				rate = 0.54;
			} else if (age <= 39) {
				rate = 0.746;
			} else if (age <= 49) {
				rate = 0.868;
			} else if (age <= 59) {
				rate = 1.494;
			} else {
				rate = 2.157;
			}
			if (!male) {
				rate = rate * 0.85;
			}
			prem = (long) (riderSa / 10000L * rate);
		} else if ("R10003".equals(riderCd)) {
			// 가족생활자금특약
			double rate;
			if (age <= 29) {
				rate = 0.553;
			} else if (age <= 39) {
				rate = 0.689;
			} else if (age <= 49) {
				rate = 0.908;
			} else if (age <= 59) {
				rate = 1.453;
			} else {
				rate = 2.12;
			}
			if (!male) {
				rate = rate * 1.1;
			}
			prem = (long) (riderSa / 10000L * rate);
		} else if ("R20001".equals(riderCd)) {
			// 질병사망특약
			double rate;
			if (age <= 29) {
				rate = 0.976;
			} else if (age <= 39) {
				rate = 1.262;
			} else if (age <= 49) {
				rate = 1.534;
			} else if (age <= 59) {
				rate = 2.588;
			} else {
				rate = 3.741;
			}
			if (!male) {
				rate = rate * 0.9;
			}
			prem = (long) (riderSa / 10000L * rate);
		} else if ("R20002".equals(riderCd)) {
			// 질병후유장해특약
			double rate;
			if (age <= 29) {
				rate = 0.94;
			} else if (age <= 39) {
				rate = 1.248;
			} else if (age <= 49) {
				rate = 1.544;
			} else if (age <= 59) {
				rate = 2.569;
			} else {
				rate = 3.667;
			}
			if (!male) {
				rate = rate * 1.1;
			}
			prem = (long) (riderSa / 10000L * rate);
		} else if ("R30001".equals(riderCd)) {
			// 재해상해특약
			double rate;
			if (age <= 29) {
				rate = 0.214;
			} else if (age <= 39) {
				rate = 0.274;
			} else if (age <= 49) {
				rate = 0.352;
			} else if (age <= 59) {
				rate = 0.578;
			} else {
				rate = 0.807;
			}
			if (!male) {
				rate = rate * 1.2;
			}
			prem = (long) (riderSa / 10000L * rate);
		} else if ("R30002".equals(riderCd)) {
			// 재해골절진단특약
			double rate;
			if (age <= 29) {
				rate = 0.208;
			} else if (age <= 39) {
				rate = 0.279;
			} else if (age <= 49) {
				rate = 0.359;
			} else if (age <= 59) {
				rate = 0.563;
			} else {
				rate = 0.847;
			}
			if (!male) {
				rate = rate * 1.2;
			}
			prem = (long) (riderSa / 10000L * rate);
		} else if ("R30003".equals(riderCd)) {
			// 교통재해특약
			double rate;
			if (age <= 29) {
				rate = 0.218;
			} else if (age <= 39) {
				rate = 0.279;
			} else if (age <= 49) {
				rate = 0.361;
			} else if (age <= 59) {
				rate = 0.587;
			} else {
				rate = 0.863;
			}
			if (!male) {
				rate = rate * 0.85;
			}
			prem = (long) (riderSa / 10000L * rate);
		} else if ("R40001".equals(riderCd)) {
			// 질병입원특약
			double rate;
			if (age <= 29) {
				rate = 1.238;
			} else if (age <= 39) {
				rate = 1.744;
			} else if (age <= 49) {
				rate = 2.035;
			} else if (age <= 59) {
				rate = 3.377;
			} else {
				rate = 5.193;
			}
			if (!male) {
				rate = rate * 1.2;
			}
			prem = (long) (riderSa / 10000L * rate);
		} else if ("R40002".equals(riderCd)) {
			// 재해입원특약
			double rate;
			if (age <= 29) {
				rate = 1.285;
			} else if (age <= 39) {
				rate = 1.696;
			} else if (age <= 49) {
				rate = 2.107;
			} else if (age <= 59) {
				rate = 3.348;
			} else {
				rate = 4.895;
			}
			if (!male) {
				rate = rate * 1.2;
			}
			prem = (long) (riderSa / 10000L * rate);
		} else if ("R40003".equals(riderCd)) {
			// 중환자실입원특약
			double rate;
			if (age <= 29) {
				rate = 1.281;
			} else if (age <= 39) {
				rate = 1.644;
			} else if (age <= 49) {
				rate = 2.191;
			} else if (age <= 59) {
				rate = 3.468;
			} else {
				rate = 5.106;
			}
			if (!male) {
				rate = rate * 1.1;
			}
			prem = (long) (riderSa / 10000L * rate);
		} else if ("R50001".equals(riderCd)) {
			// 질병수술특약
			double rate;
			if (age <= 29) {
				rate = 0.824;
			} else if (age <= 39) {
				rate = 1.162;
			} else if (age <= 49) {
				rate = 1.446;
			} else if (age <= 59) {
				rate = 2.204;
			} else {
				rate = 3.319;
			}
			if (!male) {
				rate = rate * 1.1;
			}
			prem = (long) (riderSa / 10000L * rate);
		} else if ("R50002".equals(riderCd)) {
			// 재해수술특약
			double rate;
			if (age <= 29) {
				rate = 0.798;
			} else if (age <= 39) {
				rate = 1.165;
			} else if (age <= 49) {
				rate = 1.341;
			} else if (age <= 59) {
				rate = 2.314;
			} else {
				rate = 3.368;
			}
			if (!male) {
				rate = rate * 1.2;
			}
			prem = (long) (riderSa / 10000L * rate);
		} else if ("R50003".equals(riderCd)) {
			// 암수술특약
			double rate;
			if (age <= 29) {
				rate = 0.877;
			} else if (age <= 39) {
				rate = 1.066;
			} else if (age <= 49) {
				rate = 1.4;
			} else if (age <= 59) {
				rate = 2.186;
			} else {
				rate = 3.335;
			}
			if (!male) {
				rate = rate * 1.1;
			}
			prem = (long) (riderSa / 10000L * rate);
		} else if ("R60001".equals(riderCd)) {
			// 암진단특약
			double rate;
			if (age <= 29) {
				rate = 1.828;
			} else if (age <= 39) {
				rate = 2.564;
			} else if (age <= 49) {
				rate = 3.29;
			} else if (age <= 59) {
				rate = 4.953;
			} else {
				rate = 7.41;
			}
			if (!male) {
				rate = rate * 1.2;
			}
			prem = (long) (riderSa / 10000L * rate);
		} else if ("R60002".equals(riderCd)) {
			// 뇌출혈진단특약
			double rate;
			if (age <= 29) {
				rate = 1.902;
			} else if (age <= 39) {
				rate = 2.562;
			} else if (age <= 49) {
				rate = 3.32;
			} else if (age <= 59) {
				rate = 5.143;
			} else {
				rate = 7.423;
			}
			if (!male) {
				rate = rate * 1.1;
			}
			prem = (long) (riderSa / 10000L * rate);
		} else if ("R60003".equals(riderCd)) {
			// 급성심근경색진단특약
			double rate;
			if (age <= 29) {
				rate = 1.874;
			} else if (age <= 39) {
				rate = 2.623;
			} else if (age <= 49) {
				rate = 3.297;
			} else if (age <= 59) {
				rate = 5.279;
			} else {
				rate = 7.773;
			}
			if (!male) {
				rate = rate * 0.85;
			}
			prem = (long) (riderSa / 10000L * rate);
		} else if ("R60004".equals(riderCd)) {
			// 소액암진단특약
			double rate;
			if (age <= 29) {
				rate = 1.906;
			} else if (age <= 39) {
				rate = 2.665;
			} else if (age <= 49) {
				rate = 3.219;
			} else if (age <= 59) {
				rate = 5.261;
			} else {
				rate = 7.34;
			}
			if (!male) {
				rate = rate * 0.9;
			}
			prem = (long) (riderSa / 10000L * rate);
		} else if ("R60005".equals(riderCd)) {
			// 당뇨진단특약
			double rate;
			if (age <= 29) {
				rate = 1.998;
			} else if (age <= 39) {
				rate = 2.521;
			} else if (age <= 49) {
				rate = 3.354;
			} else if (age <= 59) {
				rate = 4.926;
			} else {
				rate = 7.899;
			}
			if (!male) {
				rate = rate * 0.9;
			}
			prem = (long) (riderSa / 10000L * rate);
		} else if ("R70001".equals(riderCd)) {
			// 실손입원특약
			double rate;
			if (age <= 29) {
				rate = 1.76;
			} else if (age <= 39) {
				rate = 2.223;
			} else if (age <= 49) {
				rate = 2.692;
			} else if (age <= 59) {
				rate = 4.33;
			} else {
				rate = 6.39;
			}
			if (!male) {
				rate = rate * 1.2;
			}
			prem = (long) (riderSa / 10000L * rate);
		} else if ("R70002".equals(riderCd)) {
			// 실손통원특약
			double rate;
			if (age <= 29) {
				rate = 1.67;
			} else if (age <= 39) {
				rate = 2.192;
			} else if (age <= 49) {
				rate = 2.881;
			} else if (age <= 59) {
				rate = 4.575;
			} else {
				rate = 7.016;
			}
			if (!male) {
				rate = rate * 1.1;
			}
			prem = (long) (riderSa / 10000L * rate);
		} else if ("R80001".equals(riderCd)) {
			// 보험료납입면제특약 : 주계약 보험료의 4%
			prem = vo.getBasePremium() * 4 / 100;
		} else {
			LOGGER.warn("특약 요율 없음 : " + riderCd);
			prem = 0L;
		}
		return prem;
	}

	/* ======================================================================
	 * 4. 할인 / 납입주기 / 단수처리
	 * ====================================================================== */

	/**
	 * 할인
	 * <pre>
	 * - 고액할인 : 가입금액 1억 이상 1%, 2억 이상 1.5%, 5억 이상 2% (보장성만)
	 * - 자동이체 : 월납 1%
	 * - 다자녀   : 어린이보험 3자녀 이상 2%
	 * - 우량체   : 종신/정기 우량체 5%
	 * - 온라인   : CM 채널 3%
	 * ※ TB_PM_DISCOUNT 테이블은 2019 이후 미사용 (할인율 하드코딩)
	 * </pre>
	 */
	private long applyDiscount(PmCalcVO vo, long monthly) {
		String cat = CmmUtil.nvl(vo.getProdCatCd());
		BigDecimal discRate = BigDecimal.ZERO;
		if (!"AN".equals(cat) && !"SV".equals(cat)) {
			long sa = vo.getSumAssured();
			if (sa >= 500000000L) {
				discRate = discRate.add(new BigDecimal("0.02"));
			} else if (sa >= 200000000L) {
				discRate = discRate.add(new BigDecimal("0.015"));
			} else if (sa >= 100000000L) {
				discRate = discRate.add(new BigDecimal("0.01"));
			}
		}
		if ("Y".equals(vo.getAutoTransferYn()) && "01".equals(vo.getPayCycleCd())) {
			discRate = discRate.add(new BigDecimal("0.01"));
		}
		if ("CH".equals(cat) && vo.getChildCnt() >= 3) {
			discRate = discRate.add(new BigDecimal("0.02"));
		}
		if (("WL".equals(cat) || "TL".equals(cat)) && "1".equals(vo.getUwGradeCd())) {
			discRate = discRate.add(new BigDecimal("0.05"));
		}
		if ("03".equals(vo.getChannelCd())) {
			discRate = discRate.add(new BigDecimal("0.03"));
		}
		return BigDecimal.valueOf(monthly).multiply(discRate).setScale(0, RoundingMode.DOWN).longValue();
	}

	/**
	 * 납입주기 환산 (월납 기준 -> 해당 주기 1회 보험료)
	 */
	private long applyPayCycle(PmCalcVO vo, long monthly) {
		String cycle = CmmUtil.nvl(vo.getPayCycleCd(), "01");
		if ("03".equals(cycle)) {
			return (long) (monthly * PAY_CYCLE_03);
		} else if ("06".equals(cycle)) {
			return (long) (monthly * PAY_CYCLE_06);
		} else if ("12".equals(cycle)) {
			return (long) (monthly * PAY_CYCLE_12);
		} else if ("00".equals(cycle)) {
			// 일시납 : 연금/저축은 가입금액 = 일시납보험료
			if ("AN".equals(vo.getProdCatCd()) || "SV".equals(vo.getProdCatCd())) {
				return monthly;
			}
			return (long) (monthly * PAY_CYCLE_12 * Math.max(1, vo.getPayTermYy()) * 0.92);
		}
		return monthly;
	}

	/**
	 * 단수처리 : 10원 미만 절사 (보험료 산출방법서 제5조)
	 */
	private long truncPremium(long premium) {
		return CmmUtil.truncUnit(premium, 10);
	}

	/* ======================================================================
	 * 5. 상품별 주계약 보험료
	 * ====================================================================== */

	/**
	 * (무)누리든든종신보험 (L0101) 주계약 보험료 (월납 기준)
	 * <pre>
	 * 가입나이 15 ~ 65세, 납입기간 10년/20년/전기납
	 * </pre>
	 */
	private long calcL0101(PmCalcVO vo) throws Exception {
		LOGGER.debug("calcL0101 insAge=" + vo.getInsAge() + ", sumAssured=" + vo.getSumAssured());
		if (vo.getInsAge() < 15 || vo.getInsAge() > 65) {
			vo.setCalcMsg("가입나이 범위 외 : " + vo.getInsAge());
			return 0L;
		}

		int idx = vo.getInsAge() - 15;
		boolean male = "1".equals(vo.getSexCd());
		int payTerm = vo.getPayTermYy();
		double rate;
		// 2019.04.01 요율 개정 : 이전 청약은 구요율 적용
		boolean oldRate = vo.getContDt() != null && vo.getContDt().compareTo("20190401") < 0;
		if (payTerm <= 10) {
			rate = getRate((oldRate ? (male ? PmRateWL.RATE_L0101_M_10_V2019 : PmRateWL.RATE_L0101_F_10_V2019) : (male ? PmRateWL.RATE_L0101_M_10 : PmRateWL.RATE_L0101_F_10)), idx);
		} else if (payTerm <= 20) {
			rate = getRate((oldRate ? (male ? PmRateWL.RATE_L0101_M_20_V2019 : PmRateWL.RATE_L0101_F_20_V2019) : (male ? PmRateWL.RATE_L0101_M_20 : PmRateWL.RATE_L0101_F_20)), idx);
		} else if (payTerm == 99 || payTerm >= 21) {
			rate = getRate((oldRate ? (male ? PmRateWL.RATE_L0101_M_ALL_V2019 : PmRateWL.RATE_L0101_F_ALL_V2019) : (male ? PmRateWL.RATE_L0101_M_ALL : PmRateWL.RATE_L0101_F_ALL)), idx);
		} else {
			vo.setCalcMsg("납입기간 요율 없음 : " + payTerm);
			return 0L;
		}
		if (rate <= 0) {
			vo.setCalcMsg("요율 범위 외 나이 : " + vo.getInsAge());
			return 0L;
		}
		long unit = vo.getSumAssured() / 10000L;
		long premium = (long) (unit * rate);
		// 2017.04.16 서준호 CSR-2017-0306 : 요율 개정 전 계약일 구분
		if (vo.getContDt() != null && vo.getContDt().compareTo("20220401") < 0) {
			premium = (long) (premium * 0.97);
		}
		// 2020.07.20 박지영 CSR-2020-0743 기존 계산식 주석
		// premium = Math.round(unit * rate * 1.02);
		// if (vo.getInsAge() > 60) premium += 300;
		return premium;
	}


	/**
	 * (무)누리평생종신보험 (L0102) 주계약 보험료 (월납 기준)
	 * <pre>
	 * 가입나이 15 ~ 70세, 납입기간 10년/20년/전기납
	 * </pre>
	 */
	private long calcL0102(PmCalcVO vo) throws Exception {
		LOGGER.debug("calcL0102 insAge=" + vo.getInsAge() + ", sumAssured=" + vo.getSumAssured());
		if (vo.getInsAge() < 15 || vo.getInsAge() > 70) {
			vo.setCalcMsg("가입나이 범위 외 : " + vo.getInsAge());
			return 0L;
		}

		int idx = vo.getInsAge() - 15;
		boolean male = "1".equals(vo.getSexCd());
		int payTerm = vo.getPayTermYy();
		double rate;
		// 2019.04.01 요율 개정 : 이전 청약은 구요율 적용
		boolean oldRate = vo.getContDt() != null && vo.getContDt().compareTo("20190401") < 0;
		if (payTerm <= 10) {
			rate = getRate((oldRate ? (male ? PmRateWL.RATE_L0102_M_10_V2019 : PmRateWL.RATE_L0102_F_10_V2019) : (male ? PmRateWL.RATE_L0102_M_10 : PmRateWL.RATE_L0102_F_10)), idx);
		} else if (payTerm <= 20) {
			rate = getRate((oldRate ? (male ? PmRateWL.RATE_L0102_M_20_V2019 : PmRateWL.RATE_L0102_F_20_V2019) : (male ? PmRateWL.RATE_L0102_M_20 : PmRateWL.RATE_L0102_F_20)), idx);
		} else if (payTerm == 99 || payTerm >= 21) {
			rate = getRate((oldRate ? (male ? PmRateWL.RATE_L0102_M_ALL_V2019 : PmRateWL.RATE_L0102_F_ALL_V2019) : (male ? PmRateWL.RATE_L0102_M_ALL : PmRateWL.RATE_L0102_F_ALL)), idx);
		} else {
			vo.setCalcMsg("납입기간 요율 없음 : " + payTerm);
			return 0L;
		}
		if (rate <= 0) {
			vo.setCalcMsg("요율 범위 외 나이 : " + vo.getInsAge());
			return 0L;
		}
		long unit = vo.getSumAssured() / 10000L;
		long premium = (long) (unit * rate);
		// 2017.06.24 김성훈 CSR-2017-0392 : 요율 개정 전 계약일 구분
		if (vo.getContDt() != null && vo.getContDt().compareTo("20190401") < 0) {
			premium = (long) (premium * 0.98);
		}
		// 2021.01.13 윤태식 CSR-2021-0812 기존 계산식 주석
		// premium = Math.round(unit * rate * 1.01);
		// if (vo.getInsAge() > 55) premium += 300;
		return premium;
	}


	/**
	 * (무)누리스마트종신보험 (L0103) 주계약 보험료 (월납 기준)
	 * <pre>
	 * 가입나이 19 ~ 60세, 납입기간 10년/20년/전기납
	 * </pre>
	 */
	private long calcL0103(PmCalcVO vo) throws Exception {
		LOGGER.debug("calcL0103 insAge=" + vo.getInsAge() + ", sumAssured=" + vo.getSumAssured());
		if (vo.getInsAge() < 19 || vo.getInsAge() > 60) {
			vo.setCalcMsg("가입나이 범위 외 : " + vo.getInsAge());
			return 0L;
		}

		int idx = vo.getInsAge() - 19;
		boolean male = "1".equals(vo.getSexCd());
		int payTerm = vo.getPayTermYy();
		double rate;
		// 2019.04.01 요율 개정 : 이전 청약은 구요율 적용
		boolean oldRate = vo.getContDt() != null && vo.getContDt().compareTo("20190401") < 0;
		if (payTerm <= 10) {
			rate = getRate((oldRate ? (male ? PmRateWL.RATE_L0103_M_10_V2019 : PmRateWL.RATE_L0103_F_10_V2019) : (male ? PmRateWL.RATE_L0103_M_10 : PmRateWL.RATE_L0103_F_10)), idx);
		} else if (payTerm <= 20) {
			rate = getRate((oldRate ? (male ? PmRateWL.RATE_L0103_M_20_V2019 : PmRateWL.RATE_L0103_F_20_V2019) : (male ? PmRateWL.RATE_L0103_M_20 : PmRateWL.RATE_L0103_F_20)), idx);
		} else if (payTerm == 99 || payTerm >= 21) {
			rate = getRate((oldRate ? (male ? PmRateWL.RATE_L0103_M_ALL_V2019 : PmRateWL.RATE_L0103_F_ALL_V2019) : (male ? PmRateWL.RATE_L0103_M_ALL : PmRateWL.RATE_L0103_F_ALL)), idx);
		} else {
			vo.setCalcMsg("납입기간 요율 없음 : " + payTerm);
			return 0L;
		}
		if (rate <= 0) {
			vo.setCalcMsg("요율 범위 외 나이 : " + vo.getInsAge());
			return 0L;
		}
		long unit = vo.getSumAssured() / 10000L;
		long premium = (long) (unit * rate);
		// 2023.04.25 윤태식 CSR-2023-0416 : 요율 개정 전 계약일 구분
		if (vo.getContDt() != null && vo.getContDt().compareTo("20230401") < 0) {
			premium = (long) (premium * 1.02);
		}
		// 2019.03.01 이정민 CSR-2019-0514 기존 계산식 주석
		// premium = Math.round(unit * rate * 1.05);
		// if (vo.getInsAge() > 60) premium += 300;
		return premium;
	}


	/**
	 * (무)누리하이브리드종신보험 (L0104) 주계약 보험료 (월납 기준)
	 * <pre>
	 * 가입나이 15 ~ 65세, 납입기간 10년/20년/전기납
	 * </pre>
	 */
	private long calcL0104(PmCalcVO vo) throws Exception {
		LOGGER.debug("calcL0104 insAge=" + vo.getInsAge() + ", sumAssured=" + vo.getSumAssured());
		if (vo.getInsAge() < 15 || vo.getInsAge() > 65) {
			vo.setCalcMsg("가입나이 범위 외 : " + vo.getInsAge());
			return 0L;
		}

		int idx = vo.getInsAge() - 15;
		boolean male = "1".equals(vo.getSexCd());
		int payTerm = vo.getPayTermYy();
		double rate;
		// 2019.04.01 요율 개정 : 이전 청약은 구요율 적용
		boolean oldRate = vo.getContDt() != null && vo.getContDt().compareTo("20190401") < 0;
		if (payTerm <= 10) {
			rate = getRate((oldRate ? (male ? PmRateWL.RATE_L0104_M_10_V2019 : PmRateWL.RATE_L0104_F_10_V2019) : (male ? PmRateWL.RATE_L0104_M_10 : PmRateWL.RATE_L0104_F_10)), idx);
		} else if (payTerm <= 20) {
			rate = getRate((oldRate ? (male ? PmRateWL.RATE_L0104_M_20_V2019 : PmRateWL.RATE_L0104_F_20_V2019) : (male ? PmRateWL.RATE_L0104_M_20 : PmRateWL.RATE_L0104_F_20)), idx);
		} else if (payTerm == 99 || payTerm >= 21) {
			rate = getRate((oldRate ? (male ? PmRateWL.RATE_L0104_M_ALL_V2019 : PmRateWL.RATE_L0104_F_ALL_V2019) : (male ? PmRateWL.RATE_L0104_M_ALL : PmRateWL.RATE_L0104_F_ALL)), idx);
		} else {
			vo.setCalcMsg("납입기간 요율 없음 : " + payTerm);
			return 0L;
		}
		if (rate <= 0) {
			vo.setCalcMsg("요율 범위 외 나이 : " + vo.getInsAge());
			return 0L;
		}
		long unit = vo.getSumAssured() / 10000L;
		long premium = (long) (unit * rate);
		// 2019.01.28 임재현 CSR-2019-0766 : 요율 개정 전 계약일 구분
		if (vo.getContDt() != null && vo.getContDt().compareTo("20190401") < 0) {
			premium = (long) (premium * 0.97);
		}
		return premium;
	}


	/**
	 * (무)누리경영인정기종신보험 (L0105) 주계약 보험료 (월납 기준)
	 * <pre>
	 * 가입나이 25 ~ 70세, 납입기간 10년/20년/전기납
	 * </pre>
	 */
	private long calcL0105(PmCalcVO vo) throws Exception {
		LOGGER.debug("calcL0105 insAge=" + vo.getInsAge() + ", sumAssured=" + vo.getSumAssured());
		if (vo.getInsAge() < 25 || vo.getInsAge() > 70) {
			vo.setCalcMsg("가입나이 범위 외 : " + vo.getInsAge());
			return 0L;
		}

		int idx = vo.getInsAge() - 25;
		boolean male = "1".equals(vo.getSexCd());
		int payTerm = vo.getPayTermYy();
		double rate;
		// 2019.04.01 요율 개정 : 이전 청약은 구요율 적용
		boolean oldRate = vo.getContDt() != null && vo.getContDt().compareTo("20190401") < 0;
		if (payTerm <= 10) {
			rate = getRate((oldRate ? (male ? PmRateWL.RATE_L0105_M_10_V2019 : PmRateWL.RATE_L0105_F_10_V2019) : (male ? PmRateWL.RATE_L0105_M_10 : PmRateWL.RATE_L0105_F_10)), idx);
		} else if (payTerm <= 20) {
			rate = getRate((oldRate ? (male ? PmRateWL.RATE_L0105_M_20_V2019 : PmRateWL.RATE_L0105_F_20_V2019) : (male ? PmRateWL.RATE_L0105_M_20 : PmRateWL.RATE_L0105_F_20)), idx);
		} else if (payTerm == 99 || payTerm >= 21) {
			rate = getRate((oldRate ? (male ? PmRateWL.RATE_L0105_M_ALL_V2019 : PmRateWL.RATE_L0105_F_ALL_V2019) : (male ? PmRateWL.RATE_L0105_M_ALL : PmRateWL.RATE_L0105_F_ALL)), idx);
		} else {
			vo.setCalcMsg("납입기간 요율 없음 : " + payTerm);
			return 0L;
		}
		if (rate <= 0) {
			vo.setCalcMsg("요율 범위 외 나이 : " + vo.getInsAge());
			return 0L;
		}
		long unit = vo.getSumAssured() / 10000L;
		long premium = (long) (unit * rate);
		// 2018.12.21 정수진 CSR-2018-0615 : 요율 개정 전 계약일 구분
		if (vo.getContDt() != null && vo.getContDt().compareTo("20190401") < 0) {
			premium = (long) (premium * 1.02);
		}
		return premium;
	}


	/**
	 * (무)누리간편종신보험 (L0106) 주계약 보험료 (월납 기준)
	 * <pre>
	 * 가입나이 35 ~ 75세, 납입기간 10년/20년/전기납
	 * </pre>
	 */
	private long calcL0106(PmCalcVO vo) throws Exception {
		LOGGER.debug("calcL0106 insAge=" + vo.getInsAge() + ", sumAssured=" + vo.getSumAssured());
		if (vo.getInsAge() < 35 || vo.getInsAge() > 75) {
			vo.setCalcMsg("가입나이 범위 외 : " + vo.getInsAge());
			return 0L;
		}

		int idx = vo.getInsAge() - 35;
		boolean male = "1".equals(vo.getSexCd());
		int payTerm = vo.getPayTermYy();
		double rate;
		if (payTerm <= 10) {
			rate = getRate((male ? PmRateWL.RATE_L0106_M_10 : PmRateWL.RATE_L0106_F_10), idx);
		} else if (payTerm <= 20) {
			rate = getRate((male ? PmRateWL.RATE_L0106_M_20 : PmRateWL.RATE_L0106_F_20), idx);
		} else if (payTerm == 99 || payTerm >= 21) {
			rate = getRate((male ? PmRateWL.RATE_L0106_M_ALL : PmRateWL.RATE_L0106_F_ALL), idx);
		} else {
			vo.setCalcMsg("납입기간 요율 없음 : " + payTerm);
			return 0L;
		}
		if (rate <= 0) {
			vo.setCalcMsg("요율 범위 외 나이 : " + vo.getInsAge());
			return 0L;
		}
		long unit = vo.getSumAssured() / 10000L;
		long premium = (long) (unit * rate);
		// 간편심사 : 유병자 위험 할증 35% 내재
		premium = (long) (premium * 1.35);
		// 2024.10.21 임재현 CSR-2024-0125 : 요율 개정 전 계약일 구분
		if (vo.getContDt() != null && vo.getContDt().compareTo("20170401") < 0) {
			premium = (long) (premium * 1.02);
		}
		// 2021.09.23 이정민 CSR-2021-0268 기존 계산식 주석
		// premium = Math.round(unit * rate * 1.05);
		// if (vo.getInsAge() > 60) premium += 300;
		return premium;
	}


	/**
	 * (무)누리든든정기보험 (L0201) 주계약 보험료 (월납 기준)
	 * <pre>
	 * 가입나이 15 ~ 60세, 납입기간 10년/20년/전기납
	 * </pre>
	 */
	private long calcL0201(PmCalcVO vo) throws Exception {
		LOGGER.debug("calcL0201 insAge=" + vo.getInsAge() + ", sumAssured=" + vo.getSumAssured());
		if (vo.getInsAge() < 15 || vo.getInsAge() > 60) {
			vo.setCalcMsg("가입나이 범위 외 : " + vo.getInsAge());
			return 0L;
		}

		int idx = vo.getInsAge() - 15;
		boolean male = "1".equals(vo.getSexCd());
		int payTerm = vo.getPayTermYy();
		double rate;
		// 2019.04.01 요율 개정 : 이전 청약은 구요율 적용
		boolean oldRate = vo.getContDt() != null && vo.getContDt().compareTo("20190401") < 0;
		if (payTerm <= 10) {
			rate = getRate((oldRate ? (male ? PmRateTL.RATE_L0201_M_10_V2019 : PmRateTL.RATE_L0201_F_10_V2019) : (male ? PmRateTL.RATE_L0201_M_10 : PmRateTL.RATE_L0201_F_10)), idx);
		} else if (payTerm <= 20) {
			rate = getRate((oldRate ? (male ? PmRateTL.RATE_L0201_M_20_V2019 : PmRateTL.RATE_L0201_F_20_V2019) : (male ? PmRateTL.RATE_L0201_M_20 : PmRateTL.RATE_L0201_F_20)), idx);
		} else if (payTerm == 99 || payTerm >= 21) {
			rate = getRate((oldRate ? (male ? PmRateTL.RATE_L0201_M_ALL_V2019 : PmRateTL.RATE_L0201_F_ALL_V2019) : (male ? PmRateTL.RATE_L0201_M_ALL : PmRateTL.RATE_L0201_F_ALL)), idx);
		} else {
			vo.setCalcMsg("납입기간 요율 없음 : " + payTerm);
			return 0L;
		}
		if (rate <= 0) {
			vo.setCalcMsg("요율 범위 외 나이 : " + vo.getInsAge());
			return 0L;
		}
		long unit = vo.getSumAssured() / 10000L;
		long premium = (long) (unit * rate);
		return premium;
	}


	/**
	 * (무)누리가족사랑정기보험 (L0202) 주계약 보험료 (월납 기준)
	 * <pre>
	 * 가입나이 20 ~ 60세, 납입기간 10년/20년/전기납
	 * </pre>
	 */
	private long calcL0202(PmCalcVO vo) throws Exception {
		LOGGER.debug("calcL0202 insAge=" + vo.getInsAge() + ", sumAssured=" + vo.getSumAssured());
		if (vo.getInsAge() < 20 || vo.getInsAge() > 60) {
			vo.setCalcMsg("가입나이 범위 외 : " + vo.getInsAge());
			return 0L;
		}

		int idx = vo.getInsAge() - 20;
		boolean male = "1".equals(vo.getSexCd());
		int payTerm = vo.getPayTermYy();
		double rate;
		// 2019.04.01 요율 개정 : 이전 청약은 구요율 적용
		boolean oldRate = vo.getContDt() != null && vo.getContDt().compareTo("20190401") < 0;
		if (payTerm <= 10) {
			rate = getRate((oldRate ? (male ? PmRateTL.RATE_L0202_M_10_V2019 : PmRateTL.RATE_L0202_F_10_V2019) : (male ? PmRateTL.RATE_L0202_M_10 : PmRateTL.RATE_L0202_F_10)), idx);
		} else if (payTerm <= 20) {
			rate = getRate((oldRate ? (male ? PmRateTL.RATE_L0202_M_20_V2019 : PmRateTL.RATE_L0202_F_20_V2019) : (male ? PmRateTL.RATE_L0202_M_20 : PmRateTL.RATE_L0202_F_20)), idx);
		} else if (payTerm == 99 || payTerm >= 21) {
			rate = getRate((oldRate ? (male ? PmRateTL.RATE_L0202_M_ALL_V2019 : PmRateTL.RATE_L0202_F_ALL_V2019) : (male ? PmRateTL.RATE_L0202_M_ALL : PmRateTL.RATE_L0202_F_ALL)), idx);
		} else {
			vo.setCalcMsg("납입기간 요율 없음 : " + payTerm);
			return 0L;
		}
		if (rate <= 0) {
			vo.setCalcMsg("요율 범위 외 나이 : " + vo.getInsAge());
			return 0L;
		}
		long unit = vo.getSumAssured() / 10000L;
		long premium = (long) (unit * rate);
		// 2019.06.23 최동욱 CSR-2019-0878 : 요율 개정 전 계약일 구분
		if (vo.getContDt() != null && vo.getContDt().compareTo("20170401") < 0) {
			premium = (long) (premium * 0.97);
		}
		// 2020.05.01 황보람 CSR-2020-0658 기존 계산식 주석
		// premium = Math.round(unit * rate * 1.04);
		// if (vo.getInsAge() > 50) premium += 300;
		return premium;
	}


	/**
	 * (무)누리체증형정기보험 (L0203) 주계약 보험료 (월납 기준)
	 * <pre>
	 * 가입나이 20 ~ 55세, 납입기간 10년/20년/전기납
	 * </pre>
	 */
	private long calcL0203(PmCalcVO vo) throws Exception {
		LOGGER.debug("calcL0203 insAge=" + vo.getInsAge() + ", sumAssured=" + vo.getSumAssured());
		if (vo.getInsAge() < 20 || vo.getInsAge() > 55) {
			vo.setCalcMsg("가입나이 범위 외 : " + vo.getInsAge());
			return 0L;
		}

		int idx = vo.getInsAge() - 20;
		boolean male = "1".equals(vo.getSexCd());
		int payTerm = vo.getPayTermYy();
		double rate;
		// 2019.04.01 요율 개정 : 이전 청약은 구요율 적용
		boolean oldRate = vo.getContDt() != null && vo.getContDt().compareTo("20190401") < 0;
		if (payTerm <= 10) {
			rate = getRate((oldRate ? (male ? PmRateTL.RATE_L0203_M_10_V2019 : PmRateTL.RATE_L0203_F_10_V2019) : (male ? PmRateTL.RATE_L0203_M_10 : PmRateTL.RATE_L0203_F_10)), idx);
		} else if (payTerm <= 20) {
			rate = getRate((oldRate ? (male ? PmRateTL.RATE_L0203_M_20_V2019 : PmRateTL.RATE_L0203_F_20_V2019) : (male ? PmRateTL.RATE_L0203_M_20 : PmRateTL.RATE_L0203_F_20)), idx);
		} else if (payTerm == 99 || payTerm >= 21) {
			rate = getRate((oldRate ? (male ? PmRateTL.RATE_L0203_M_ALL_V2019 : PmRateTL.RATE_L0203_F_ALL_V2019) : (male ? PmRateTL.RATE_L0203_M_ALL : PmRateTL.RATE_L0203_F_ALL)), idx);
		} else {
			vo.setCalcMsg("납입기간 요율 없음 : " + payTerm);
			return 0L;
		}
		if (rate <= 0) {
			vo.setCalcMsg("요율 범위 외 나이 : " + vo.getInsAge());
			return 0L;
		}
		long unit = vo.getSumAssured() / 10000L;
		long premium = (long) (unit * rate);
		// 체증형 : 보험가입금액이 매년 5%씩 체증 -> 평준보험료 1.32배
		premium = (long) (premium * 1.32);
		// 2018.09.06 최동욱 CSR-2018-0658 기존 계산식 주석
		// premium = Math.round(unit * rate * 1.07);
		// if (vo.getInsAge() > 50) premium += 300;
		return premium;
	}


	/**
	 * (무)누리온라인정기보험 (L0204) 주계약 보험료 (월납 기준)
	 * <pre>
	 * 가입나이 19 ~ 55세, 납입기간 10년/20년/전기납
	 * </pre>
	 */
	private long calcL0204(PmCalcVO vo) throws Exception {
		LOGGER.debug("calcL0204 insAge=" + vo.getInsAge() + ", sumAssured=" + vo.getSumAssured());
		if (vo.getInsAge() < 19 || vo.getInsAge() > 55) {
			vo.setCalcMsg("가입나이 범위 외 : " + vo.getInsAge());
			return 0L;
		}

		int idx = vo.getInsAge() - 19;
		boolean male = "1".equals(vo.getSexCd());
		int payTerm = vo.getPayTermYy();
		double rate;
		// 2019.04.01 요율 개정 : 이전 청약은 구요율 적용
		boolean oldRate = vo.getContDt() != null && vo.getContDt().compareTo("20190401") < 0;
		if (payTerm <= 10) {
			rate = getRate((oldRate ? (male ? PmRateTL.RATE_L0204_M_10_V2019 : PmRateTL.RATE_L0204_F_10_V2019) : (male ? PmRateTL.RATE_L0204_M_10 : PmRateTL.RATE_L0204_F_10)), idx);
		} else if (payTerm <= 20) {
			rate = getRate((oldRate ? (male ? PmRateTL.RATE_L0204_M_20_V2019 : PmRateTL.RATE_L0204_F_20_V2019) : (male ? PmRateTL.RATE_L0204_M_20 : PmRateTL.RATE_L0204_F_20)), idx);
		} else if (payTerm == 99 || payTerm >= 21) {
			rate = getRate((oldRate ? (male ? PmRateTL.RATE_L0204_M_ALL_V2019 : PmRateTL.RATE_L0204_F_ALL_V2019) : (male ? PmRateTL.RATE_L0204_M_ALL : PmRateTL.RATE_L0204_F_ALL)), idx);
		} else {
			vo.setCalcMsg("납입기간 요율 없음 : " + payTerm);
			return 0L;
		}
		if (rate <= 0) {
			vo.setCalcMsg("요율 범위 외 나이 : " + vo.getInsAge());
			return 0L;
		}
		long unit = vo.getSumAssured() / 10000L;
		long premium = (long) (unit * rate);
		// 2017.07.21 강민호 CSR-2017-0788 : 요율 개정 전 계약일 구분
		if (vo.getContDt() != null && vo.getContDt().compareTo("20170401") < 0) {
			premium = (long) (premium * 0.97);
		}
		// 2018.03.03 권혁진 CSR-2018-0151 기존 계산식 주석
		// premium = Math.round(unit * rate * 1.09);
		// if (vo.getInsAge() > 60) premium += 300;
		return premium;
	}


	/**
	 * (무)누리대출안심정기보험 (L0205) 주계약 보험료 (월납 기준)
	 * <pre>
	 * 가입나이 20 ~ 65세, 납입기간 10년/20년/전기납
	 * </pre>
	 */
	private long calcL0205(PmCalcVO vo) throws Exception {
		LOGGER.debug("calcL0205 insAge=" + vo.getInsAge() + ", sumAssured=" + vo.getSumAssured());
		if (vo.getInsAge() < 20 || vo.getInsAge() > 65) {
			vo.setCalcMsg("가입나이 범위 외 : " + vo.getInsAge());
			return 0L;
		}

		int idx = vo.getInsAge() - 20;
		boolean male = "1".equals(vo.getSexCd());
		int payTerm = vo.getPayTermYy();
		double rate;
		// 2019.04.01 요율 개정 : 이전 청약은 구요율 적용
		boolean oldRate = vo.getContDt() != null && vo.getContDt().compareTo("20190401") < 0;
		if (payTerm <= 10) {
			rate = getRate((oldRate ? (male ? PmRateTL.RATE_L0205_M_10_V2019 : PmRateTL.RATE_L0205_F_10_V2019) : (male ? PmRateTL.RATE_L0205_M_10 : PmRateTL.RATE_L0205_F_10)), idx);
		} else if (payTerm <= 20) {
			rate = getRate((oldRate ? (male ? PmRateTL.RATE_L0205_M_20_V2019 : PmRateTL.RATE_L0205_F_20_V2019) : (male ? PmRateTL.RATE_L0205_M_20 : PmRateTL.RATE_L0205_F_20)), idx);
		} else if (payTerm == 99 || payTerm >= 21) {
			rate = getRate((oldRate ? (male ? PmRateTL.RATE_L0205_M_ALL_V2019 : PmRateTL.RATE_L0205_F_ALL_V2019) : (male ? PmRateTL.RATE_L0205_M_ALL : PmRateTL.RATE_L0205_F_ALL)), idx);
		} else {
			vo.setCalcMsg("납입기간 요율 없음 : " + payTerm);
			return 0L;
		}
		if (rate <= 0) {
			vo.setCalcMsg("요율 범위 외 나이 : " + vo.getInsAge());
			return 0L;
		}
		long unit = vo.getSumAssured() / 10000L;
		long premium = (long) (unit * rate);
		return premium;
	}


	/**
	 * (무)누리암보험 (H0301) 주계약 보험료 (월납 기준)
	 * <pre>
	 * 가입나이 0 ~ 65세, 납입기간 10년/20년/전기납
	 * </pre>
	 */
	private long calcH0301(PmCalcVO vo) throws Exception {
		LOGGER.debug("calcH0301 insAge=" + vo.getInsAge() + ", sumAssured=" + vo.getSumAssured());
		if (vo.getInsAge() < 0 || vo.getInsAge() > 65) {
			vo.setCalcMsg("가입나이 범위 외 : " + vo.getInsAge());
			return 0L;
		}

		int idx = vo.getInsAge() - 0;
		boolean male = "1".equals(vo.getSexCd());
		int payTerm = vo.getPayTermYy();
		double rate;
		// 2019.04.01 요율 개정 : 이전 청약은 구요율 적용
		boolean oldRate = vo.getContDt() != null && vo.getContDt().compareTo("20190401") < 0;
		if (payTerm <= 10) {
			rate = getRate((oldRate ? (male ? PmRateCA.RATE_H0301_M_10_V2019 : PmRateCA.RATE_H0301_F_10_V2019) : (male ? PmRateCA.RATE_H0301_M_10 : PmRateCA.RATE_H0301_F_10)), idx);
		} else if (payTerm <= 20) {
			rate = getRate((oldRate ? (male ? PmRateCA.RATE_H0301_M_20_V2019 : PmRateCA.RATE_H0301_F_20_V2019) : (male ? PmRateCA.RATE_H0301_M_20 : PmRateCA.RATE_H0301_F_20)), idx);
		} else if (payTerm == 99 || payTerm >= 21) {
			rate = getRate((oldRate ? (male ? PmRateCA.RATE_H0301_M_ALL_V2019 : PmRateCA.RATE_H0301_F_ALL_V2019) : (male ? PmRateCA.RATE_H0301_M_ALL : PmRateCA.RATE_H0301_F_ALL)), idx);
		} else {
			vo.setCalcMsg("납입기간 요율 없음 : " + payTerm);
			return 0L;
		}
		if (rate <= 0) {
			vo.setCalcMsg("요율 범위 외 나이 : " + vo.getInsAge());
			return 0L;
		}
		long unit = vo.getSumAssured() / 10000L;
		long premium = (long) (unit * rate);
		// 2023.02.14 신미경 CSR-2023-0686 : 요율 개정 전 계약일 구분
		if (vo.getContDt() != null && vo.getContDt().compareTo("20210401") < 0) {
			premium = (long) (premium * 1.02);
		}
		// 2023.12.21 최동욱 CSR-2023-0680 기존 계산식 주석
		// premium = Math.round(unit * rate * 1.03);
		// if (vo.getInsAge() > 55) premium += 300;
		return premium;
	}


	/**
	 * (무)누리든든암보험 (H0302) 주계약 보험료 (월납 기준)
	 * <pre>
	 * 가입나이 0 ~ 70세, 납입기간 10년/20년/전기납
	 * </pre>
	 */
	private long calcH0302(PmCalcVO vo) throws Exception {
		LOGGER.debug("calcH0302 insAge=" + vo.getInsAge() + ", sumAssured=" + vo.getSumAssured());
		if (vo.getInsAge() < 0 || vo.getInsAge() > 70) {
			vo.setCalcMsg("가입나이 범위 외 : " + vo.getInsAge());
			return 0L;
		}

		int idx = vo.getInsAge() - 0;
		boolean male = "1".equals(vo.getSexCd());
		int payTerm = vo.getPayTermYy();
		double rate;
		// 2019.04.01 요율 개정 : 이전 청약은 구요율 적용
		boolean oldRate = vo.getContDt() != null && vo.getContDt().compareTo("20190401") < 0;
		if (payTerm <= 10) {
			rate = getRate((oldRate ? (male ? PmRateCA.RATE_H0302_M_10_V2019 : PmRateCA.RATE_H0302_F_10_V2019) : (male ? PmRateCA.RATE_H0302_M_10 : PmRateCA.RATE_H0302_F_10)), idx);
		} else if (payTerm <= 20) {
			rate = getRate((oldRate ? (male ? PmRateCA.RATE_H0302_M_20_V2019 : PmRateCA.RATE_H0302_F_20_V2019) : (male ? PmRateCA.RATE_H0302_M_20 : PmRateCA.RATE_H0302_F_20)), idx);
		} else if (payTerm == 99 || payTerm >= 21) {
			rate = getRate((oldRate ? (male ? PmRateCA.RATE_H0302_M_ALL_V2019 : PmRateCA.RATE_H0302_F_ALL_V2019) : (male ? PmRateCA.RATE_H0302_M_ALL : PmRateCA.RATE_H0302_F_ALL)), idx);
		} else {
			vo.setCalcMsg("납입기간 요율 없음 : " + payTerm);
			return 0L;
		}
		if (rate <= 0) {
			vo.setCalcMsg("요율 범위 외 나이 : " + vo.getInsAge());
			return 0L;
		}
		long unit = vo.getSumAssured() / 10000L;
		long premium = (long) (unit * rate);
		// 2016.11.19 조은비 CSR-2016-0792 기존 계산식 주석
		// premium = Math.round(unit * rate * 1.04);
		// if (vo.getInsAge() > 50) premium += 300;
		return premium;
	}


	/**
	 * (무)누리간편암보험 (H0303) 주계약 보험료 (월납 기준)
	 * <pre>
	 * 가입나이 40 ~ 80세, 납입기간 10년/20년/전기납
	 * </pre>
	 */
	private long calcH0303(PmCalcVO vo) throws Exception {
		LOGGER.debug("calcH0303 insAge=" + vo.getInsAge() + ", sumAssured=" + vo.getSumAssured());
		if (vo.getInsAge() < 40 || vo.getInsAge() > 80) {
			vo.setCalcMsg("가입나이 범위 외 : " + vo.getInsAge());
			return 0L;
		}

		int idx = vo.getInsAge() - 40;
		boolean male = "1".equals(vo.getSexCd());
		int payTerm = vo.getPayTermYy();
		double rate;
		// 2019.04.01 요율 개정 : 이전 청약은 구요율 적용
		boolean oldRate = vo.getContDt() != null && vo.getContDt().compareTo("20190401") < 0;
		if (payTerm <= 10) {
			rate = getRate((oldRate ? (male ? PmRateCA.RATE_H0303_M_10_V2019 : PmRateCA.RATE_H0303_F_10_V2019) : (male ? PmRateCA.RATE_H0303_M_10 : PmRateCA.RATE_H0303_F_10)), idx);
		} else if (payTerm <= 20) {
			rate = getRate((oldRate ? (male ? PmRateCA.RATE_H0303_M_20_V2019 : PmRateCA.RATE_H0303_F_20_V2019) : (male ? PmRateCA.RATE_H0303_M_20 : PmRateCA.RATE_H0303_F_20)), idx);
		} else if (payTerm == 99 || payTerm >= 21) {
			rate = getRate((oldRate ? (male ? PmRateCA.RATE_H0303_M_ALL_V2019 : PmRateCA.RATE_H0303_F_ALL_V2019) : (male ? PmRateCA.RATE_H0303_M_ALL : PmRateCA.RATE_H0303_F_ALL)), idx);
		} else {
			vo.setCalcMsg("납입기간 요율 없음 : " + payTerm);
			return 0L;
		}
		if (rate <= 0) {
			vo.setCalcMsg("요율 범위 외 나이 : " + vo.getInsAge());
			return 0L;
		}
		long unit = vo.getSumAssured() / 10000L;
		long premium = (long) (unit * rate);
		// 간편심사 : 유병자 위험 할증 35% 내재
		premium = (long) (premium * 1.35);
		// 2017.11.14 신미경 CSR-2017-0445 : 요율 개정 전 계약일 구분
		if (vo.getContDt() != null && vo.getContDt().compareTo("20180401") < 0) {
			premium = (long) (premium * 0.97);
		}
		return premium;
	}


	/**
	 * (무)누리재진단암보험 (H0304) 주계약 보험료 (월납 기준)
	 * <pre>
	 * 가입나이 15 ~ 65세, 납입기간 10년/20년/전기납
	 * </pre>
	 */
	private long calcH0304(PmCalcVO vo) throws Exception {
		LOGGER.debug("calcH0304 insAge=" + vo.getInsAge() + ", sumAssured=" + vo.getSumAssured());
		if (vo.getInsAge() < 15 || vo.getInsAge() > 65) {
			vo.setCalcMsg("가입나이 범위 외 : " + vo.getInsAge());
			return 0L;
		}

		int idx = vo.getInsAge() - 15;
		boolean male = "1".equals(vo.getSexCd());
		int payTerm = vo.getPayTermYy();
		double rate;
		if (payTerm <= 10) {
			rate = getRate((male ? PmRateCA.RATE_H0304_M_10 : PmRateCA.RATE_H0304_F_10), idx);
		} else if (payTerm <= 20) {
			rate = getRate((male ? PmRateCA.RATE_H0304_M_20 : PmRateCA.RATE_H0304_F_20), idx);
		} else if (payTerm == 99 || payTerm >= 21) {
			rate = getRate((male ? PmRateCA.RATE_H0304_M_ALL : PmRateCA.RATE_H0304_F_ALL), idx);
		} else {
			vo.setCalcMsg("납입기간 요율 없음 : " + payTerm);
			return 0L;
		}
		if (rate <= 0) {
			vo.setCalcMsg("요율 범위 외 나이 : " + vo.getInsAge());
			return 0L;
		}
		long unit = vo.getSumAssured() / 10000L;
		long premium = (long) (unit * rate);
		// 갱신형 : 10년 갱신, 갱신 시 요율 재산출 (최초 계약은 기본요율)
		if (vo.getInsTermYy() == 10) {
			premium = (long) (premium * 0.91);
		}
		// 2018.08.12 장혜린 CSR-2018-0565 : 요율 개정 전 계약일 구분
		if (vo.getContDt() != null && vo.getContDt().compareTo("20220401") < 0) {
			premium = (long) (premium * 0.98);
		}
		return premium;
	}


	/**
	 * (무)누리표적항암보험 (H0305) 주계약 보험료 (월납 기준)
	 * <pre>
	 * 가입나이 15 ~ 70세, 납입기간 10년/20년/전기납
	 * </pre>
	 */
	private long calcH0305(PmCalcVO vo) throws Exception {
		LOGGER.debug("calcH0305 insAge=" + vo.getInsAge() + ", sumAssured=" + vo.getSumAssured());
		if (vo.getInsAge() < 15 || vo.getInsAge() > 70) {
			vo.setCalcMsg("가입나이 범위 외 : " + vo.getInsAge());
			return 0L;
		}

		int idx = vo.getInsAge() - 15;
		boolean male = "1".equals(vo.getSexCd());
		int payTerm = vo.getPayTermYy();
		double rate;
		if (payTerm <= 10) {
			rate = getRate((male ? PmRateCA.RATE_H0305_M_10 : PmRateCA.RATE_H0305_F_10), idx);
		} else if (payTerm <= 20) {
			rate = getRate((male ? PmRateCA.RATE_H0305_M_20 : PmRateCA.RATE_H0305_F_20), idx);
		} else if (payTerm == 99 || payTerm >= 21) {
			rate = getRate((male ? PmRateCA.RATE_H0305_M_ALL : PmRateCA.RATE_H0305_F_ALL), idx);
		} else {
			vo.setCalcMsg("납입기간 요율 없음 : " + payTerm);
			return 0L;
		}
		if (rate <= 0) {
			vo.setCalcMsg("요율 범위 외 나이 : " + vo.getInsAge());
			return 0L;
		}
		long unit = vo.getSumAssured() / 10000L;
		long premium = (long) (unit * rate);
		// 갱신형 : 20년 갱신, 갱신 시 요율 재산출 (최초 계약은 기본요율)
		if (vo.getInsTermYy() == 20) {
			premium = (long) (premium * 0.91);
		}
		// 2021.11.19 서준호 CSR-2021-0241 기존 계산식 주석
		// premium = Math.round(unit * rate * 1.01);
		// if (vo.getInsAge() > 60) premium += 300;
		return premium;
	}


	/**
	 * (무)누리여성암보험 (H0306) 주계약 보험료 (월납 기준)
	 * <pre>
	 * 가입나이 15 ~ 65세, 납입기간 10년/20년/전기납
	 * </pre>
	 */
	private long calcH0306(PmCalcVO vo) throws Exception {
		LOGGER.debug("calcH0306 insAge=" + vo.getInsAge() + ", sumAssured=" + vo.getSumAssured());
		if (vo.getInsAge() < 15 || vo.getInsAge() > 65) {
			vo.setCalcMsg("가입나이 범위 외 : " + vo.getInsAge());
			return 0L;
		}

		int idx = vo.getInsAge() - 15;
		boolean male = "1".equals(vo.getSexCd());
		int payTerm = vo.getPayTermYy();
		double rate;
		// 2019.04.01 요율 개정 : 이전 청약은 구요율 적용
		boolean oldRate = vo.getContDt() != null && vo.getContDt().compareTo("20190401") < 0;
		if (payTerm <= 10) {
			rate = getRate((oldRate ? (male ? PmRateCA.RATE_H0306_M_10_V2019 : PmRateCA.RATE_H0306_F_10_V2019) : (male ? PmRateCA.RATE_H0306_M_10 : PmRateCA.RATE_H0306_F_10)), idx);
		} else if (payTerm <= 20) {
			rate = getRate((oldRate ? (male ? PmRateCA.RATE_H0306_M_20_V2019 : PmRateCA.RATE_H0306_F_20_V2019) : (male ? PmRateCA.RATE_H0306_M_20 : PmRateCA.RATE_H0306_F_20)), idx);
		} else if (payTerm == 99 || payTerm >= 21) {
			rate = getRate((oldRate ? (male ? PmRateCA.RATE_H0306_M_ALL_V2019 : PmRateCA.RATE_H0306_F_ALL_V2019) : (male ? PmRateCA.RATE_H0306_M_ALL : PmRateCA.RATE_H0306_F_ALL)), idx);
		} else {
			vo.setCalcMsg("납입기간 요율 없음 : " + payTerm);
			return 0L;
		}
		if (rate <= 0) {
			vo.setCalcMsg("요율 범위 외 나이 : " + vo.getInsAge());
			return 0L;
		}
		long unit = vo.getSumAssured() / 10000L;
		long premium = (long) (unit * rate);
		return premium;
	}


	/**
	 * (무)누리CI보험 (H0401) 주계약 보험료 (월납 기준)
	 * <pre>
	 * 가입나이 15 ~ 60세, 납입기간 10년/20년/전기납
	 * </pre>
	 */
	private long calcH0401(PmCalcVO vo) throws Exception {
		LOGGER.debug("calcH0401 insAge=" + vo.getInsAge() + ", sumAssured=" + vo.getSumAssured());
		if (vo.getInsAge() < 15 || vo.getInsAge() > 60) {
			vo.setCalcMsg("가입나이 범위 외 : " + vo.getInsAge());
			return 0L;
		}

		int idx = vo.getInsAge() - 15;
		boolean male = "1".equals(vo.getSexCd());
		int payTerm = vo.getPayTermYy();
		double rate;
		// 2019.04.01 요율 개정 : 이전 청약은 구요율 적용
		boolean oldRate = vo.getContDt() != null && vo.getContDt().compareTo("20190401") < 0;
		if (payTerm <= 10) {
			rate = getRate((oldRate ? (male ? PmRateCI.RATE_H0401_M_10_V2019 : PmRateCI.RATE_H0401_F_10_V2019) : (male ? PmRateCI.RATE_H0401_M_10 : PmRateCI.RATE_H0401_F_10)), idx);
		} else if (payTerm <= 20) {
			rate = getRate((oldRate ? (male ? PmRateCI.RATE_H0401_M_20_V2019 : PmRateCI.RATE_H0401_F_20_V2019) : (male ? PmRateCI.RATE_H0401_M_20 : PmRateCI.RATE_H0401_F_20)), idx);
		} else if (payTerm == 99 || payTerm >= 21) {
			rate = getRate((oldRate ? (male ? PmRateCI.RATE_H0401_M_ALL_V2019 : PmRateCI.RATE_H0401_F_ALL_V2019) : (male ? PmRateCI.RATE_H0401_M_ALL : PmRateCI.RATE_H0401_F_ALL)), idx);
		} else {
			vo.setCalcMsg("납입기간 요율 없음 : " + payTerm);
			return 0L;
		}
		if (rate <= 0) {
			vo.setCalcMsg("요율 범위 외 나이 : " + vo.getInsAge());
			return 0L;
		}
		long unit = vo.getSumAssured() / 10000L;
		long premium = (long) (unit * rate);
		// 2018.08.07 강민호 CSR-2018-0207 : 요율 개정 전 계약일 구분
		if (vo.getContDt() != null && vo.getContDt().compareTo("20200401") < 0) {
			premium = (long) (premium * 1.03);
		}
		return premium;
	}


	/**
	 * (무)누리3대질병보험 (H0402) 주계약 보험료 (월납 기준)
	 * <pre>
	 * 가입나이 15 ~ 65세, 납입기간 10년/20년/전기납
	 * </pre>
	 */
	private long calcH0402(PmCalcVO vo) throws Exception {
		LOGGER.debug("calcH0402 insAge=" + vo.getInsAge() + ", sumAssured=" + vo.getSumAssured());
		if (vo.getInsAge() < 15 || vo.getInsAge() > 65) {
			vo.setCalcMsg("가입나이 범위 외 : " + vo.getInsAge());
			return 0L;
		}

		int idx = vo.getInsAge() - 15;
		boolean male = "1".equals(vo.getSexCd());
		int payTerm = vo.getPayTermYy();
		double rate;
		// 2019.04.01 요율 개정 : 이전 청약은 구요율 적용
		boolean oldRate = vo.getContDt() != null && vo.getContDt().compareTo("20190401") < 0;
		if (payTerm <= 10) {
			rate = getRate((oldRate ? (male ? PmRateCI.RATE_H0402_M_10_V2019 : PmRateCI.RATE_H0402_F_10_V2019) : (male ? PmRateCI.RATE_H0402_M_10 : PmRateCI.RATE_H0402_F_10)), idx);
		} else if (payTerm <= 20) {
			rate = getRate((oldRate ? (male ? PmRateCI.RATE_H0402_M_20_V2019 : PmRateCI.RATE_H0402_F_20_V2019) : (male ? PmRateCI.RATE_H0402_M_20 : PmRateCI.RATE_H0402_F_20)), idx);
		} else if (payTerm == 99 || payTerm >= 21) {
			rate = getRate((oldRate ? (male ? PmRateCI.RATE_H0402_M_ALL_V2019 : PmRateCI.RATE_H0402_F_ALL_V2019) : (male ? PmRateCI.RATE_H0402_M_ALL : PmRateCI.RATE_H0402_F_ALL)), idx);
		} else {
			vo.setCalcMsg("납입기간 요율 없음 : " + payTerm);
			return 0L;
		}
		if (rate <= 0) {
			vo.setCalcMsg("요율 범위 외 나이 : " + vo.getInsAge());
			return 0L;
		}
		long unit = vo.getSumAssured() / 10000L;
		long premium = (long) (unit * rate);
		// 2023.05.04 오지은 CSR-2023-0158 기존 계산식 주석
		// premium = Math.round(unit * rate * 1.07);
		// if (vo.getInsAge() > 60) premium += 300;
		return premium;
	}


	/**
	 * (무)누리뇌심장든든보험 (H0403) 주계약 보험료 (월납 기준)
	 * <pre>
	 * 가입나이 20 ~ 70세, 납입기간 10년/20년/전기납
	 * </pre>
	 */
	private long calcH0403(PmCalcVO vo) throws Exception {
		LOGGER.debug("calcH0403 insAge=" + vo.getInsAge() + ", sumAssured=" + vo.getSumAssured());
		if (vo.getInsAge() < 20 || vo.getInsAge() > 70) {
			vo.setCalcMsg("가입나이 범위 외 : " + vo.getInsAge());
			return 0L;
		}

		int idx = vo.getInsAge() - 20;
		boolean male = "1".equals(vo.getSexCd());
		int payTerm = vo.getPayTermYy();
		double rate;
		if (payTerm <= 10) {
			rate = getRate((male ? PmRateCI.RATE_H0403_M_10 : PmRateCI.RATE_H0403_F_10), idx);
		} else if (payTerm <= 20) {
			rate = getRate((male ? PmRateCI.RATE_H0403_M_20 : PmRateCI.RATE_H0403_F_20), idx);
		} else if (payTerm == 99 || payTerm >= 21) {
			rate = getRate((male ? PmRateCI.RATE_H0403_M_ALL : PmRateCI.RATE_H0403_F_ALL), idx);
		} else {
			vo.setCalcMsg("납입기간 요율 없음 : " + payTerm);
			return 0L;
		}
		if (rate <= 0) {
			vo.setCalcMsg("요율 범위 외 나이 : " + vo.getInsAge());
			return 0L;
		}
		long unit = vo.getSumAssured() / 10000L;
		long premium = (long) (unit * rate);
		// 2019.03.04 박지영 CSR-2019-0132 : 요율 개정 전 계약일 구분
		if (vo.getContDt() != null && vo.getContDt().compareTo("20180401") < 0) {
			premium = (long) (premium * 0.98);
		}
		// 2018.05.11 장혜린 CSR-2018-0230 기존 계산식 주석
		// premium = Math.round(unit * rate * 1.05);
		// if (vo.getInsAge() > 50) premium += 300;
		return premium;
	}


	/**
	 * (무)누리간편3대질병보험 (H0404) 주계약 보험료 (월납 기준)
	 * <pre>
	 * 가입나이 40 ~ 80세, 납입기간 10년/20년/전기납
	 * </pre>
	 */
	private long calcH0404(PmCalcVO vo) throws Exception {
		LOGGER.debug("calcH0404 insAge=" + vo.getInsAge() + ", sumAssured=" + vo.getSumAssured());
		if (vo.getInsAge() < 40 || vo.getInsAge() > 80) {
			vo.setCalcMsg("가입나이 범위 외 : " + vo.getInsAge());
			return 0L;
		}

		int idx = vo.getInsAge() - 40;
		boolean male = "1".equals(vo.getSexCd());
		int payTerm = vo.getPayTermYy();
		double rate;
		if (payTerm <= 10) {
			rate = getRate((male ? PmRateCI.RATE_H0404_M_10 : PmRateCI.RATE_H0404_F_10), idx);
		} else if (payTerm <= 20) {
			rate = getRate((male ? PmRateCI.RATE_H0404_M_20 : PmRateCI.RATE_H0404_F_20), idx);
		} else if (payTerm == 99 || payTerm >= 21) {
			rate = getRate((male ? PmRateCI.RATE_H0404_M_ALL : PmRateCI.RATE_H0404_F_ALL), idx);
		} else {
			vo.setCalcMsg("납입기간 요율 없음 : " + payTerm);
			return 0L;
		}
		if (rate <= 0) {
			vo.setCalcMsg("요율 범위 외 나이 : " + vo.getInsAge());
			return 0L;
		}
		long unit = vo.getSumAssured() / 10000L;
		long premium = (long) (unit * rate);
		// 간편심사 : 유병자 위험 할증 50% 내재
		premium = (long) (premium * 1.5);
		// 2021.05.22 한승우 CSR-2021-0767 기존 계산식 주석
		// premium = Math.round(unit * rate * 1.08);
		// if (vo.getInsAge() > 60) premium += 300;
		return premium;
	}


	/**
	 * 누리실손의료비보험 (H0501) 주계약 보험료 (월납 기준)
	 * <pre>
	 * 가입나이 0 ~ 60세, 납입기간 1년
	 * </pre>
	 */
	private long calcH0501(PmCalcVO vo) throws Exception {
		LOGGER.debug("calcH0501 insAge=" + vo.getInsAge() + ", sumAssured=" + vo.getSumAssured());
		if (vo.getInsAge() < 0 || vo.getInsAge() > 60) {
			vo.setCalcMsg("가입나이 범위 외 : " + vo.getInsAge());
			return 0L;
		}

		int idx = vo.getInsAge() - 0;
		boolean male = "1".equals(vo.getSexCd());
		int payTerm = vo.getPayTermYy();
		double rate;
		// 2019.04.01 요율 개정 : 이전 청약은 구요율 적용
		boolean oldRate = vo.getContDt() != null && vo.getContDt().compareTo("20190401") < 0;
		// 실손 : 1년 갱신형 단일 요율 (납입기간 무관)
		rate = getRate((oldRate ? (male ? PmRateMR.RATE_H0501_M_1_V2019 : PmRateMR.RATE_H0501_F_1_V2019) : (male ? PmRateMR.RATE_H0501_M_1 : PmRateMR.RATE_H0501_F_1)), idx);
		if (rate <= 0) {
			vo.setCalcMsg("요율 범위 외 나이 : " + vo.getInsAge());
			return 0L;
		}
		long unit = vo.getSumAssured() / 10000L;
		long premium = (long) (unit * rate);
		// 1세대 실손 : 급여/비급여 보장비율 반영
		premium = (long) (premium * MR_GEN_FACTOR[1]);
		// 2023.09.28 조은비 CSR-2023-0436 : 요율 개정 전 계약일 구분
		if (vo.getContDt() != null && vo.getContDt().compareTo("20170401") < 0) {
			premium = (long) (premium * 0.98);
		}
		return premium;
	}


	/**
	 * 누리실손의료비보험II (H0502) 주계약 보험료 (월납 기준)
	 * <pre>
	 * 가입나이 0 ~ 65세, 납입기간 1년
	 * </pre>
	 */
	private long calcH0502(PmCalcVO vo) throws Exception {
		LOGGER.debug("calcH0502 insAge=" + vo.getInsAge() + ", sumAssured=" + vo.getSumAssured());
		if (vo.getInsAge() < 0 || vo.getInsAge() > 65) {
			vo.setCalcMsg("가입나이 범위 외 : " + vo.getInsAge());
			return 0L;
		}

		int idx = vo.getInsAge() - 0;
		boolean male = "1".equals(vo.getSexCd());
		int payTerm = vo.getPayTermYy();
		double rate;
		// 2019.04.01 요율 개정 : 이전 청약은 구요율 적용
		boolean oldRate = vo.getContDt() != null && vo.getContDt().compareTo("20190401") < 0;
		// 실손 : 1년 갱신형 단일 요율 (납입기간 무관)
		rate = getRate((oldRate ? (male ? PmRateMR.RATE_H0502_M_1_V2019 : PmRateMR.RATE_H0502_F_1_V2019) : (male ? PmRateMR.RATE_H0502_M_1 : PmRateMR.RATE_H0502_F_1)), idx);
		if (rate <= 0) {
			vo.setCalcMsg("요율 범위 외 나이 : " + vo.getInsAge());
			return 0L;
		}
		long unit = vo.getSumAssured() / 10000L;
		long premium = (long) (unit * rate);
		// 2세대 실손 : 급여/비급여 보장비율 반영
		premium = (long) (premium * MR_GEN_FACTOR[2]);
		// 2023.07.27 신미경 CSR-2023-0666 : 요율 개정 전 계약일 구분
		if (vo.getContDt() != null && vo.getContDt().compareTo("20220401") < 0) {
			premium = (long) (premium * 0.97);
		}
		return premium;
	}


	/**
	 * 누리착한실손의료비보험 (H0503) 주계약 보험료 (월납 기준)
	 * <pre>
	 * 가입나이 0 ~ 65세, 납입기간 1년
	 * </pre>
	 */
	private long calcH0503(PmCalcVO vo) throws Exception {
		LOGGER.debug("calcH0503 insAge=" + vo.getInsAge() + ", sumAssured=" + vo.getSumAssured());
		if (vo.getInsAge() < 0 || vo.getInsAge() > 65) {
			vo.setCalcMsg("가입나이 범위 외 : " + vo.getInsAge());
			return 0L;
		}

		int idx = vo.getInsAge() - 0;
		boolean male = "1".equals(vo.getSexCd());
		int payTerm = vo.getPayTermYy();
		double rate;
		// 2019.04.01 요율 개정 : 이전 청약은 구요율 적용
		boolean oldRate = vo.getContDt() != null && vo.getContDt().compareTo("20190401") < 0;
		// 실손 : 1년 갱신형 단일 요율 (납입기간 무관)
		rate = getRate((oldRate ? (male ? PmRateMR.RATE_H0503_M_1_V2019 : PmRateMR.RATE_H0503_F_1_V2019) : (male ? PmRateMR.RATE_H0503_M_1 : PmRateMR.RATE_H0503_F_1)), idx);
		if (rate <= 0) {
			vo.setCalcMsg("요율 범위 외 나이 : " + vo.getInsAge());
			return 0L;
		}
		long unit = vo.getSumAssured() / 10000L;
		long premium = (long) (unit * rate);
		// 3세대 실손 : 급여/비급여 보장비율 반영
		premium = (long) (premium * MR_GEN_FACTOR[3]);
		return premium;
	}


	/**
	 * 누리4세대실손의료비보험 (H0504) 주계약 보험료 (월납 기준)
	 * <pre>
	 * 가입나이 0 ~ 70세, 납입기간 1년
	 * </pre>
	 */
	private long calcH0504(PmCalcVO vo) throws Exception {
		LOGGER.debug("calcH0504 insAge=" + vo.getInsAge() + ", sumAssured=" + vo.getSumAssured());
		if (vo.getInsAge() < 0 || vo.getInsAge() > 70) {
			vo.setCalcMsg("가입나이 범위 외 : " + vo.getInsAge());
			return 0L;
		}

		int idx = vo.getInsAge() - 0;
		boolean male = "1".equals(vo.getSexCd());
		int payTerm = vo.getPayTermYy();
		double rate;
		// 실손 : 1년 갱신형 단일 요율 (납입기간 무관)
		rate = getRate((male ? PmRateMR.RATE_H0504_M_1 : PmRateMR.RATE_H0504_F_1), idx);
		if (rate <= 0) {
			vo.setCalcMsg("요율 범위 외 나이 : " + vo.getInsAge());
			return 0L;
		}
		long unit = vo.getSumAssured() / 10000L;
		long premium = (long) (unit * rate);
		// 4세대 실손 : 급여/비급여 보장비율 반영
		premium = (long) (premium * MR_GEN_FACTOR[4]);
		// 4세대 : 비급여 보험료 차등제 (직전 1년 비급여 수령액 기준 - 신계약은 1단계)
		premium = Math.round(premium / 10.0) * 10;
		// 2017.09.28 김성훈 CSR-2017-0037 기존 계산식 주석
		// premium = Math.round(unit * rate * 1.08);
		// if (vo.getInsAge() > 50) premium += 300;
		return premium;
	}


	/**
	 * 누리유병력자실손의료비보험 (H0505) 주계약 보험료 (월납 기준)
	 * <pre>
	 * 가입나이 50 ~ 75세, 납입기간 1년
	 * </pre>
	 */
	private long calcH0505(PmCalcVO vo) throws Exception {
		LOGGER.debug("calcH0505 insAge=" + vo.getInsAge() + ", sumAssured=" + vo.getSumAssured());
		if (vo.getInsAge() < 50 || vo.getInsAge() > 75) {
			vo.setCalcMsg("가입나이 범위 외 : " + vo.getInsAge());
			return 0L;
		}

		int idx = vo.getInsAge() - 50;
		boolean male = "1".equals(vo.getSexCd());
		int payTerm = vo.getPayTermYy();
		double rate;
		// 2019.04.01 요율 개정 : 이전 청약은 구요율 적용
		boolean oldRate = vo.getContDt() != null && vo.getContDt().compareTo("20190401") < 0;
		// 실손 : 1년 갱신형 단일 요율 (납입기간 무관)
		rate = getRate((oldRate ? (male ? PmRateMR.RATE_H0505_M_1_V2019 : PmRateMR.RATE_H0505_F_1_V2019) : (male ? PmRateMR.RATE_H0505_M_1 : PmRateMR.RATE_H0505_F_1)), idx);
		if (rate <= 0) {
			vo.setCalcMsg("요율 범위 외 나이 : " + vo.getInsAge());
			return 0L;
		}
		long unit = vo.getSumAssured() / 10000L;
		long premium = (long) (unit * rate);
		// 3세대 실손 : 급여/비급여 보장비율 반영
		premium = (long) (premium * MR_GEN_FACTOR[3]);
		// 간편심사 : 유병자 위험 할증 35% 내재
		premium = (long) (premium * 1.35);
		// 2016.10.18 임재현 CSR-2016-0249 : 요율 개정 전 계약일 구분
		if (vo.getContDt() != null && vo.getContDt().compareTo("20180401") < 0) {
			premium = (long) (premium * 1.02);
		}
		return premium;
	}


	/**
	 * (무)누리우리아이보험 (H0601) 주계약 보험료 (월납 기준)
	 * <pre>
	 * 가입나이 0 ~ 15세, 납입기간 10년/20년/전기납
	 * </pre>
	 */
	private long calcH0601(PmCalcVO vo) throws Exception {
		LOGGER.debug("calcH0601 insAge=" + vo.getInsAge() + ", sumAssured=" + vo.getSumAssured());
		if (vo.getInsAge() < 0 || vo.getInsAge() > 15) {
			vo.setCalcMsg("가입나이 범위 외 : " + vo.getInsAge());
			return 0L;
		}

		int idx = vo.getInsAge() - 0;
		boolean male = "1".equals(vo.getSexCd());
		int payTerm = vo.getPayTermYy();
		double rate;
		// 2019.04.01 요율 개정 : 이전 청약은 구요율 적용
		boolean oldRate = vo.getContDt() != null && vo.getContDt().compareTo("20190401") < 0;
		if (payTerm <= 10) {
			rate = getRate((oldRate ? (male ? PmRateCH.RATE_H0601_M_10_V2019 : PmRateCH.RATE_H0601_F_10_V2019) : (male ? PmRateCH.RATE_H0601_M_10 : PmRateCH.RATE_H0601_F_10)), idx);
		} else if (payTerm <= 20) {
			rate = getRate((oldRate ? (male ? PmRateCH.RATE_H0601_M_20_V2019 : PmRateCH.RATE_H0601_F_20_V2019) : (male ? PmRateCH.RATE_H0601_M_20 : PmRateCH.RATE_H0601_F_20)), idx);
		} else if (payTerm == 99 || payTerm >= 21) {
			rate = getRate((oldRate ? (male ? PmRateCH.RATE_H0601_M_ALL_V2019 : PmRateCH.RATE_H0601_F_ALL_V2019) : (male ? PmRateCH.RATE_H0601_M_ALL : PmRateCH.RATE_H0601_F_ALL)), idx);
		} else {
			vo.setCalcMsg("납입기간 요율 없음 : " + payTerm);
			return 0L;
		}
		if (rate <= 0) {
			vo.setCalcMsg("요율 범위 외 나이 : " + vo.getInsAge());
			return 0L;
		}
		long unit = vo.getSumAssured() / 10000L;
		long premium = (long) (unit * rate);
		// 2019.05.24 윤태식 CSR-2019-0351 : 요율 개정 전 계약일 구분
		if (vo.getContDt() != null && vo.getContDt().compareTo("20190401") < 0) {
			premium = (long) (premium * 0.97);
		}
		// 2016.04.11 황보람 CSR-2016-0641 기존 계산식 주석
		// premium = Math.round(unit * rate * 1.07);
		// if (vo.getInsAge() > 55) premium += 300;
		return premium;
	}


	/**
	 * (무)누리태아보험 (H0602) 주계약 보험료 (월납 기준)
	 * <pre>
	 * 가입나이 0 ~ 0세, 납입기간 10년/20년/전기납
	 * </pre>
	 */
	private long calcH0602(PmCalcVO vo) throws Exception {
		LOGGER.debug("calcH0602 insAge=" + vo.getInsAge() + ", sumAssured=" + vo.getSumAssured());
		if (vo.getInsAge() < 0 || vo.getInsAge() > 0) {
			vo.setCalcMsg("가입나이 범위 외 : " + vo.getInsAge());
			return 0L;
		}

		int idx = vo.getInsAge() - 0;
		boolean male = "1".equals(vo.getSexCd());
		int payTerm = vo.getPayTermYy();
		double rate;
		// 2019.04.01 요율 개정 : 이전 청약은 구요율 적용
		boolean oldRate = vo.getContDt() != null && vo.getContDt().compareTo("20190401") < 0;
		if (payTerm <= 10) {
			rate = getRate((oldRate ? (male ? PmRateCH.RATE_H0602_M_10_V2019 : PmRateCH.RATE_H0602_F_10_V2019) : (male ? PmRateCH.RATE_H0602_M_10 : PmRateCH.RATE_H0602_F_10)), idx);
		} else if (payTerm <= 20) {
			rate = getRate((oldRate ? (male ? PmRateCH.RATE_H0602_M_20_V2019 : PmRateCH.RATE_H0602_F_20_V2019) : (male ? PmRateCH.RATE_H0602_M_20 : PmRateCH.RATE_H0602_F_20)), idx);
		} else if (payTerm == 99 || payTerm >= 21) {
			rate = getRate((oldRate ? (male ? PmRateCH.RATE_H0602_M_ALL_V2019 : PmRateCH.RATE_H0602_F_ALL_V2019) : (male ? PmRateCH.RATE_H0602_M_ALL : PmRateCH.RATE_H0602_F_ALL)), idx);
		} else {
			vo.setCalcMsg("납입기간 요율 없음 : " + payTerm);
			return 0L;
		}
		if (rate <= 0) {
			vo.setCalcMsg("요율 범위 외 나이 : " + vo.getInsAge());
			return 0L;
		}
		long unit = vo.getSumAssured() / 10000L;
		long premium = (long) (unit * rate);
		// 태아 : 출생 전 보험나이 0세 요율 적용, 선천이상 특약은 별도
		premium = (long) (premium * 1.08);
		// 2017.07.15 박지영 CSR-2017-0074 : 요율 개정 전 계약일 구분
		if (vo.getContDt() != null && vo.getContDt().compareTo("20200401") < 0) {
			premium = (long) (premium * 0.97);
		}
		return premium;
	}


	/**
	 * (무)누리아이든든보험 (H0603) 주계약 보험료 (월납 기준)
	 * <pre>
	 * 가입나이 0 ~ 30세, 납입기간 10년/20년/전기납
	 * </pre>
	 */
	private long calcH0603(PmCalcVO vo) throws Exception {
		LOGGER.debug("calcH0603 insAge=" + vo.getInsAge() + ", sumAssured=" + vo.getSumAssured());
		if (vo.getInsAge() < 0 || vo.getInsAge() > 30) {
			vo.setCalcMsg("가입나이 범위 외 : " + vo.getInsAge());
			return 0L;
		}

		int idx = vo.getInsAge() - 0;
		boolean male = "1".equals(vo.getSexCd());
		int payTerm = vo.getPayTermYy();
		double rate;
		// 2019.04.01 요율 개정 : 이전 청약은 구요율 적용
		boolean oldRate = vo.getContDt() != null && vo.getContDt().compareTo("20190401") < 0;
		if (payTerm <= 10) {
			rate = getRate((oldRate ? (male ? PmRateCH.RATE_H0603_M_10_V2019 : PmRateCH.RATE_H0603_F_10_V2019) : (male ? PmRateCH.RATE_H0603_M_10 : PmRateCH.RATE_H0603_F_10)), idx);
		} else if (payTerm <= 20) {
			rate = getRate((oldRate ? (male ? PmRateCH.RATE_H0603_M_20_V2019 : PmRateCH.RATE_H0603_F_20_V2019) : (male ? PmRateCH.RATE_H0603_M_20 : PmRateCH.RATE_H0603_F_20)), idx);
		} else if (payTerm == 99 || payTerm >= 21) {
			rate = getRate((oldRate ? (male ? PmRateCH.RATE_H0603_M_ALL_V2019 : PmRateCH.RATE_H0603_F_ALL_V2019) : (male ? PmRateCH.RATE_H0603_M_ALL : PmRateCH.RATE_H0603_F_ALL)), idx);
		} else {
			vo.setCalcMsg("납입기간 요율 없음 : " + payTerm);
			return 0L;
		}
		if (rate <= 0) {
			vo.setCalcMsg("요율 범위 외 나이 : " + vo.getInsAge());
			return 0L;
		}
		long unit = vo.getSumAssured() / 10000L;
		long premium = (long) (unit * rate);
		// 2024.08.19 김성훈 CSR-2024-0311 : 요율 개정 전 계약일 구분
		if (vo.getContDt() != null && vo.getContDt().compareTo("20230401") < 0) {
			premium = (long) (premium * 1.02);
		}
		// 2022.01.11 신미경 CSR-2022-0685 기존 계산식 주석
		// premium = Math.round(unit * rate * 1.04);
		// if (vo.getInsAge() > 60) premium += 300;
		return premium;
	}


	/**
	 * (무)누리청소년보험 (H0604) 주계약 보험료 (월납 기준)
	 * <pre>
	 * 가입나이 10 ~ 19세, 납입기간 10년/20년/전기납
	 * </pre>
	 */
	private long calcH0604(PmCalcVO vo) throws Exception {
		LOGGER.debug("calcH0604 insAge=" + vo.getInsAge() + ", sumAssured=" + vo.getSumAssured());
		if (vo.getInsAge() < 10 || vo.getInsAge() > 19) {
			vo.setCalcMsg("가입나이 범위 외 : " + vo.getInsAge());
			return 0L;
		}

		int idx = vo.getInsAge() - 10;
		boolean male = "1".equals(vo.getSexCd());
		int payTerm = vo.getPayTermYy();
		double rate;
		// 2019.04.01 요율 개정 : 이전 청약은 구요율 적용
		boolean oldRate = vo.getContDt() != null && vo.getContDt().compareTo("20190401") < 0;
		if (payTerm <= 10) {
			rate = getRate((oldRate ? (male ? PmRateCH.RATE_H0604_M_10_V2019 : PmRateCH.RATE_H0604_F_10_V2019) : (male ? PmRateCH.RATE_H0604_M_10 : PmRateCH.RATE_H0604_F_10)), idx);
		} else if (payTerm <= 20) {
			rate = getRate((oldRate ? (male ? PmRateCH.RATE_H0604_M_20_V2019 : PmRateCH.RATE_H0604_F_20_V2019) : (male ? PmRateCH.RATE_H0604_M_20 : PmRateCH.RATE_H0604_F_20)), idx);
		} else if (payTerm == 99 || payTerm >= 21) {
			rate = getRate((oldRate ? (male ? PmRateCH.RATE_H0604_M_ALL_V2019 : PmRateCH.RATE_H0604_F_ALL_V2019) : (male ? PmRateCH.RATE_H0604_M_ALL : PmRateCH.RATE_H0604_F_ALL)), idx);
		} else {
			vo.setCalcMsg("납입기간 요율 없음 : " + payTerm);
			return 0L;
		}
		if (rate <= 0) {
			vo.setCalcMsg("요율 범위 외 나이 : " + vo.getInsAge());
			return 0L;
		}
		long unit = vo.getSumAssured() / 10000L;
		long premium = (long) (unit * rate);
		// 2017.08.12 이정민 CSR-2017-0388 기존 계산식 주석
		// premium = Math.round(unit * rate * 1.04);
		// if (vo.getInsAge() > 55) premium += 300;
		return premium;
	}


	/**
	 * 누리연금저축보험 (A0701) 주계약 보험료 (월납 기준)
	 * <pre>
	 * 가입나이 19 ~ 65세, 납입기간 5년/10년/20년
	 * </pre>
	 */
	private long calcA0701(PmCalcVO vo) throws Exception {
		LOGGER.debug("calcA0701 insAge=" + vo.getInsAge() + ", sumAssured=" + vo.getSumAssured());
		if (vo.getInsAge() < 19 || vo.getInsAge() > 65) {
			vo.setCalcMsg("가입나이 범위 외 : " + vo.getInsAge());
			return 0L;
		}

		// 연금/저축 : 가입금액 = 월 기본보험료. 부가보험료(계약관리비용) 5.5% 가산
		long basePrem = vo.getSumAssured();
		if (basePrem < 300000L) {
			vo.setCalcMsg("최저 기본보험료 미달 (300000원)");
			return 0L;
		}
		long loading = (long) (basePrem * 5.5 / 100);
		long premium = basePrem + loading;
		// 2021.09.14 박지영 CSR-2021-0359 : 요율 개정 전 계약일 구분
		if (vo.getContDt() != null && vo.getContDt().compareTo("20190401") < 0) {
			premium = (long) (premium * 1.03);
		}
		// 2021.12.06 박지영 CSR-2021-0329 기존 계산식 주석
		// premium = Math.round(unit * rate * 1.06);
		// if (vo.getInsAge() > 60) premium += 300;
		return premium;
	}


	/**
	 * 누리즉시연금보험 (A0702) 주계약 보험료 (월납 기준)
	 * <pre>
	 * 가입나이 45 ~ 80세, 납입기간 5년/10년/20년
	 * </pre>
	 */
	private long calcA0702(PmCalcVO vo) throws Exception {
		LOGGER.debug("calcA0702 insAge=" + vo.getInsAge() + ", sumAssured=" + vo.getSumAssured());
		if (vo.getInsAge() < 45 || vo.getInsAge() > 80) {
			vo.setCalcMsg("가입나이 범위 외 : " + vo.getInsAge());
			return 0L;
		}

		// 연금/저축 : 가입금액 = 월 기본보험료. 부가보험료(계약관리비용) 5.5% 가산
		long basePrem = vo.getSumAssured();
		if (basePrem < 100000L) {
			vo.setCalcMsg("최저 기본보험료 미달 (100000원)");
			return 0L;
		}
		long loading = (long) (basePrem * 5.5 / 100);
		long premium = basePrem + loading;
		// 즉시연금 : 일시납. 월보험료 개념 없음 -> 가입금액 그대로
		if ("00".equals(vo.getPayCycleCd())) {
			return basePrem;
		}
		// 2024.04.04 오지은 CSR-2024-0362 : 요율 개정 전 계약일 구분
		if (vo.getContDt() != null && vo.getContDt().compareTo("20210401") < 0) {
			premium = (long) (premium * 0.98);
		}
		// 2024.06.21 조은비 CSR-2024-0505 기존 계산식 주석
		// premium = Math.round(unit * rate * 1.03);
		// if (vo.getInsAge() > 55) premium += 300;
		return premium;
	}


	/**
	 * 누리개인연금보험 (A0703) 주계약 보험료 (월납 기준)
	 * <pre>
	 * 가입나이 19 ~ 70세, 납입기간 5년/10년/20년
	 * </pre>
	 */
	private long calcA0703(PmCalcVO vo) throws Exception {
		LOGGER.debug("calcA0703 insAge=" + vo.getInsAge() + ", sumAssured=" + vo.getSumAssured());
		if (vo.getInsAge() < 19 || vo.getInsAge() > 70) {
			vo.setCalcMsg("가입나이 범위 외 : " + vo.getInsAge());
			return 0L;
		}

		// 연금/저축 : 가입금액 = 월 기본보험료. 부가보험료(계약관리비용) 5.5% 가산
		long basePrem = vo.getSumAssured();
		if (basePrem < 100000L) {
			vo.setCalcMsg("최저 기본보험료 미달 (100000원)");
			return 0L;
		}
		long loading = (long) (basePrem * 5.5 / 100);
		long premium = basePrem + loading;
		// 2019.06.07 서준호 CSR-2019-0473 기존 계산식 주석
		// premium = Math.round(unit * rate * 1.03);
		// if (vo.getInsAge() > 50) premium += 300;
		return premium;
	}


	/**
	 * 누리세제적격연금보험 (A0704) 주계약 보험료 (월납 기준)
	 * <pre>
	 * 가입나이 19 ~ 65세, 납입기간 5년/10년/20년
	 * </pre>
	 */
	private long calcA0704(PmCalcVO vo) throws Exception {
		LOGGER.debug("calcA0704 insAge=" + vo.getInsAge() + ", sumAssured=" + vo.getSumAssured());
		if (vo.getInsAge() < 19 || vo.getInsAge() > 65) {
			vo.setCalcMsg("가입나이 범위 외 : " + vo.getInsAge());
			return 0L;
		}

		// 연금/저축 : 가입금액 = 월 기본보험료. 부가보험료(계약관리비용) 6.0% 가산
		long basePrem = vo.getSumAssured();
		if (basePrem < 300000L) {
			vo.setCalcMsg("최저 기본보험료 미달 (300000원)");
			return 0L;
		}
		long loading = (long) (basePrem * 6.0 / 100);
		long premium = basePrem + loading;
		// 2023.07.25 박지영 CSR-2023-0004 : 요율 개정 전 계약일 구분
		if (vo.getContDt() != null && vo.getContDt().compareTo("20190401") < 0) {
			premium = (long) (premium * 1.02);
		}
		return premium;
	}


	/**
	 * 누리저축보험 (S0801) 주계약 보험료 (월납 기준)
	 * <pre>
	 * 가입나이 0 ~ 70세, 납입기간 5년/10년/20년
	 * </pre>
	 */
	private long calcS0801(PmCalcVO vo) throws Exception {
		LOGGER.debug("calcS0801 insAge=" + vo.getInsAge() + ", sumAssured=" + vo.getSumAssured());
		if (vo.getInsAge() < 0 || vo.getInsAge() > 70) {
			vo.setCalcMsg("가입나이 범위 외 : " + vo.getInsAge());
			return 0L;
		}

		// 연금/저축 : 가입금액 = 월 기본보험료. 부가보험료(계약관리비용) 6.0% 가산
		long basePrem = vo.getSumAssured();
		if (basePrem < 300000L) {
			vo.setCalcMsg("최저 기본보험료 미달 (300000원)");
			return 0L;
		}
		long loading = (long) (basePrem * 6.0 / 100);
		long premium = basePrem + loading;
		return premium;
	}


	/**
	 * 누리비과세저축보험 (S0802) 주계약 보험료 (월납 기준)
	 * <pre>
	 * 가입나이 19 ~ 70세, 납입기간 5년/10년/20년
	 * </pre>
	 */
	private long calcS0802(PmCalcVO vo) throws Exception {
		LOGGER.debug("calcS0802 insAge=" + vo.getInsAge() + ", sumAssured=" + vo.getSumAssured());
		if (vo.getInsAge() < 19 || vo.getInsAge() > 70) {
			vo.setCalcMsg("가입나이 범위 외 : " + vo.getInsAge());
			return 0L;
		}

		// 연금/저축 : 가입금액 = 월 기본보험료. 부가보험료(계약관리비용) 6.0% 가산
		long basePrem = vo.getSumAssured();
		if (basePrem < 100000L) {
			vo.setCalcMsg("최저 기본보험료 미달 (100000원)");
			return 0L;
		}
		long loading = (long) (basePrem * 6.0 / 100);
		long premium = basePrem + loading;
		// 2016.09.14 조은비 CSR-2016-0431 기존 계산식 주석
		// premium = Math.round(unit * rate * 1.07);
		// if (vo.getInsAge() > 50) premium += 300;
		return premium;
	}


	/**
	 * 누리목돈마련저축보험 (S0803) 주계약 보험료 (월납 기준)
	 * <pre>
	 * 가입나이 15 ~ 65세, 납입기간 5년/10년/20년
	 * </pre>
	 */
	private long calcS0803(PmCalcVO vo) throws Exception {
		LOGGER.debug("calcS0803 insAge=" + vo.getInsAge() + ", sumAssured=" + vo.getSumAssured());
		if (vo.getInsAge() < 15 || vo.getInsAge() > 65) {
			vo.setCalcMsg("가입나이 범위 외 : " + vo.getInsAge());
			return 0L;
		}

		// 연금/저축 : 가입금액 = 월 기본보험료. 부가보험료(계약관리비용) 6.0% 가산
		long basePrem = vo.getSumAssured();
		if (basePrem < 100000L) {
			vo.setCalcMsg("최저 기본보험료 미달 (100000원)");
			return 0L;
		}
		long loading = (long) (basePrem * 6.0 / 100);
		long premium = basePrem + loading;
		// 2021.12.12 최동욱 CSR-2021-0498 기존 계산식 주석
		// premium = Math.round(unit * rate * 1.01);
		// if (vo.getInsAge() > 50) premium += 300;
		return premium;
	}


	/**
	 * (무)누리치아보험 (H0901) 주계약 보험료 (월납 기준)
	 * <pre>
	 * 가입나이 5 ~ 65세, 납입기간 10년/20년/전기납
	 * </pre>
	 */
	private long calcH0901(PmCalcVO vo) throws Exception {
		LOGGER.debug("calcH0901 insAge=" + vo.getInsAge() + ", sumAssured=" + vo.getSumAssured());
		if (vo.getInsAge() < 5 || vo.getInsAge() > 65) {
			vo.setCalcMsg("가입나이 범위 외 : " + vo.getInsAge());
			return 0L;
		}

		int idx = vo.getInsAge() - 5;
		boolean male = "1".equals(vo.getSexCd());
		int payTerm = vo.getPayTermYy();
		double rate;
		// 2019.04.01 요율 개정 : 이전 청약은 구요율 적용
		boolean oldRate = vo.getContDt() != null && vo.getContDt().compareTo("20190401") < 0;
		if (payTerm <= 10) {
			rate = getRate((oldRate ? (male ? PmRateET.RATE_H0901_M_10_V2019 : PmRateET.RATE_H0901_F_10_V2019) : (male ? PmRateET.RATE_H0901_M_10 : PmRateET.RATE_H0901_F_10)), idx);
		} else if (payTerm <= 20) {
			rate = getRate((oldRate ? (male ? PmRateET.RATE_H0901_M_20_V2019 : PmRateET.RATE_H0901_F_20_V2019) : (male ? PmRateET.RATE_H0901_M_20 : PmRateET.RATE_H0901_F_20)), idx);
		} else if (payTerm == 99 || payTerm >= 21) {
			rate = getRate((oldRate ? (male ? PmRateET.RATE_H0901_M_ALL_V2019 : PmRateET.RATE_H0901_F_ALL_V2019) : (male ? PmRateET.RATE_H0901_M_ALL : PmRateET.RATE_H0901_F_ALL)), idx);
		} else {
			vo.setCalcMsg("납입기간 요율 없음 : " + payTerm);
			return 0L;
		}
		if (rate <= 0) {
			vo.setCalcMsg("요율 범위 외 나이 : " + vo.getInsAge());
			return 0L;
		}
		long unit = vo.getSumAssured() / 10000L;
		long premium = (long) (unit * rate);
		// 2020.02.22 윤태식 CSR-2020-0746 기존 계산식 주석
		// premium = Math.round(unit * rate * 1.06);
		// if (vo.getInsAge() > 60) premium += 300;
		return premium;
	}


	/**
	 * (무)누리간병보험 (H0902) 주계약 보험료 (월납 기준)
	 * <pre>
	 * 가입나이 30 ~ 75세, 납입기간 10년/20년/전기납
	 * </pre>
	 */
	private long calcH0902(PmCalcVO vo) throws Exception {
		LOGGER.debug("calcH0902 insAge=" + vo.getInsAge() + ", sumAssured=" + vo.getSumAssured());
		if (vo.getInsAge() < 30 || vo.getInsAge() > 75) {
			vo.setCalcMsg("가입나이 범위 외 : " + vo.getInsAge());
			return 0L;
		}

		int idx = vo.getInsAge() - 30;
		boolean male = "1".equals(vo.getSexCd());
		int payTerm = vo.getPayTermYy();
		double rate;
		// 2019.04.01 요율 개정 : 이전 청약은 구요율 적용
		boolean oldRate = vo.getContDt() != null && vo.getContDt().compareTo("20190401") < 0;
		if (payTerm <= 10) {
			rate = getRate((oldRate ? (male ? PmRateET.RATE_H0902_M_10_V2019 : PmRateET.RATE_H0902_F_10_V2019) : (male ? PmRateET.RATE_H0902_M_10 : PmRateET.RATE_H0902_F_10)), idx);
		} else if (payTerm <= 20) {
			rate = getRate((oldRate ? (male ? PmRateET.RATE_H0902_M_20_V2019 : PmRateET.RATE_H0902_F_20_V2019) : (male ? PmRateET.RATE_H0902_M_20 : PmRateET.RATE_H0902_F_20)), idx);
		} else if (payTerm == 99 || payTerm >= 21) {
			rate = getRate((oldRate ? (male ? PmRateET.RATE_H0902_M_ALL_V2019 : PmRateET.RATE_H0902_F_ALL_V2019) : (male ? PmRateET.RATE_H0902_M_ALL : PmRateET.RATE_H0902_F_ALL)), idx);
		} else {
			vo.setCalcMsg("납입기간 요율 없음 : " + payTerm);
			return 0L;
		}
		if (rate <= 0) {
			vo.setCalcMsg("요율 범위 외 나이 : " + vo.getInsAge());
			return 0L;
		}
		long unit = vo.getSumAssured() / 10000L;
		long premium = (long) (unit * rate);
		return premium;
	}


	/**
	 * (무)누리치매보험 (H0903) 주계약 보험료 (월납 기준)
	 * <pre>
	 * 가입나이 40 ~ 80세, 납입기간 10년/20년/전기납
	 * </pre>
	 */
	private long calcH0903(PmCalcVO vo) throws Exception {
		LOGGER.debug("calcH0903 insAge=" + vo.getInsAge() + ", sumAssured=" + vo.getSumAssured());
		if (vo.getInsAge() < 40 || vo.getInsAge() > 80) {
			vo.setCalcMsg("가입나이 범위 외 : " + vo.getInsAge());
			return 0L;
		}

		int idx = vo.getInsAge() - 40;
		boolean male = "1".equals(vo.getSexCd());
		int payTerm = vo.getPayTermYy();
		double rate;
		if (payTerm <= 10) {
			rate = getRate((male ? PmRateET.RATE_H0903_M_10 : PmRateET.RATE_H0903_F_10), idx);
		} else if (payTerm <= 20) {
			rate = getRate((male ? PmRateET.RATE_H0903_M_20 : PmRateET.RATE_H0903_F_20), idx);
		} else if (payTerm == 99 || payTerm >= 21) {
			rate = getRate((male ? PmRateET.RATE_H0903_M_ALL : PmRateET.RATE_H0903_F_ALL), idx);
		} else {
			vo.setCalcMsg("납입기간 요율 없음 : " + payTerm);
			return 0L;
		}
		if (rate <= 0) {
			vo.setCalcMsg("요율 범위 외 나이 : " + vo.getInsAge());
			return 0L;
		}
		long unit = vo.getSumAssured() / 10000L;
		long premium = (long) (unit * rate);
		// 간편심사 : 유병자 위험 할증 35% 내재
		premium = (long) (premium * 1.35);
		return premium;
	}


	/*
	 * 요율 테이블 (보험료 산출방법서 별표) 은 PmRate{상품분류}.java 로 분리
	 * 2019.04 요율 개정 시 static 초기화 크기 초과(code too large) 컴파일 오류로 분리함
	 */
}
