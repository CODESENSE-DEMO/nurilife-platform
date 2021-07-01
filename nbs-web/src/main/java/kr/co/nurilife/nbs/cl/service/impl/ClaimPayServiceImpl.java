package kr.co.nurilife.nbs.cl.service.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.cl.service.ClClaimVO;
import kr.co.nurilife.nbs.cl.service.ClaimPayService;
import kr.co.nurilife.nbs.cmm.service.LoginVO;
import kr.co.nurilife.nbs.cmm.util.CmmUtil;
import kr.co.nurilife.nbs.nb.service.NbContractVO;
import kr.co.nurilife.nbs.nb.service.NbRiderVO;
import kr.co.nurilife.nbs.pd.service.PdProductVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : ClaimPayServiceImpl.java
 * @Description : 보험금 지급 계산 (특약별 지급규칙, 면책/감액, 실손 세대별 자기부담)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.26     황보람         최초생성
 * @ 2017.04.03     신미경         CSR-2017-0150 3세대 실손 반영
 * @ 2018.09.10     권혁진         CSR-2018-0467 상품분류별 지급규칙 메서드 분리 (적용 보류)
 * @ 2021.03.16     신미경         CSR-2021-0719 상품 개정 반영
 * @ 2021.07.01     서준호         CSR-2021-0388 4세대 실손 반영
 * @ 2022.05.04     이정민         CSR-2022-0659 차세대 전환 대응
 * @ 2024.02.09     신미경         CSR-2024-0503 예외처리 보완
 *
 * @author 누리생명 신계약시스템 구축 TF (황보람)
 * @since 2016.05.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("claimPayService")
public class ClaimPayServiceImpl extends EgovAbstractServiceImpl implements ClaimPayService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ClaimPayServiceImpl.class);

	@Resource(name = "claimPayMapper")
	private ClaimPayMapper claimPayMapper;

	@Override
	public List<Map<String, Object>> calcClaim(String claimNo) throws Exception {
		ClClaimVO claim = claimPayMapper.selectClaim(claimNo);
		if (claim == null) {
			throw processException("fail.cl.notfound", new String[] { claimNo });
		}
		NbContractVO cont = claimPayMapper.selectContract(claim.getContNo());
		PdProductVO product = claimPayMapper.selectProduct(cont.getProdCd());
		List<NbRiderVO> riders = claimPayMapper.selectRiderList(cont.getContNo());

		List<Map<String, Object>> result = new ArrayList<Map<String, Object>>();
		if (!checkCoverage(cont, claim, result)) {
			return result;
		}

		for (NbRiderVO rider : riders) {
			List<String> reasons = new ArrayList<String>();
			long payAmt = calcRider(cont, product, rider, claim, reasons);
			// 감액기간은 진단/수술 특약만 적용
			long reduced = ("05".equals(rider.getRiderTypeCd()) || "06".equals(rider.getRiderTypeCd())) ? applyReduction(cont, product, claim, payAmt, reasons) : payAmt;
			Map<String, Object> row = new HashMap<String, Object>();
			row.put("riderCd", rider.getRiderCd());
			row.put("riderNm", rider.getRiderNm());
			row.put("payAmt", reduced);
			row.put("deductAmt", payAmt - reduced);
			row.put("reason", reasons.toString());
			result.add(row);
		}
		return result;
	}

	@Override
	public long payClaim(String claimNo, LoginVO loginVO) throws Exception {
		ClClaimVO claim = claimPayMapper.selectClaim(claimNo);
		if (!"10".equals(claim.getStatCd()) && !"20".equals(claim.getStatCd())) {
			throw processException("fail.cl.status", new String[] { claim.getStatCd() });
		}
		LOGGER.info("보험금 지급 claimNo=" + claimNo + ", contNo=" + claim.getContNo());

		List<Map<String, Object>> rows = calcClaim(claimNo);
		long total = 0L;
		int seq = 1;
		for (Map<String, Object> row : rows) {
			long amt = CmmUtil.toLong(row.get("payAmt"));
			if (amt <= 0L) {
				continue;
			}
			Map<String, Object> param = new HashMap<String, Object>();
			param.put("claimNo", claimNo);
			param.put("paySeq", seq++);
			param.put("riderCd", row.get("riderCd"));
			param.put("payTypeCd", claim.getClaimTypeCd());
			param.put("payAmt", amt);
			param.put("deductAmt", row.get("deductAmt"));
			param.put("bankCd", "");
			param.put("acctNo", "");
			param.put("userId", loginVO.getUserId());
			claimPayMapper.insertPayment(param);
			total += amt;
		}
		Map<String, Object> upd = new HashMap<String, Object>();
		upd.put("claimNo", claimNo);
		upd.put("statCd", total > 0 ? "40" : "60");
		upd.put("userId", loginVO.getUserId());
		claimPayMapper.updateClaimStat(upd);
		return total;
	}

	@Override
	public List<Map<String, Object>> selectAutoPayList() throws Exception {
		return claimPayMapper.selectAutoPayList();
	}

	/**
	 * 보장 여부 (계약 상태, 사고일, 면책기간)
	 */
	private boolean checkCoverage(NbContractVO cont, ClClaimVO claim, List<Map<String, Object>> result) throws Exception {
		if (!"40".equals(cont.getStatCd())) {
			addReject(result, "유효 계약 아님 (상태 " + cont.getStatCd() + ")");
			return false;
		}
		if (claim.getAccidentDt().compareTo(cont.getRegDt()) < 0) {
			addReject(result, "계약 성립 전 사고");
			return false;
		}
		String prodCd = cont.getProdCd();
		int exemptDays = 0;
		int reduceDays = 0;
		int reduceRate = 0;
		if ("L0101".equals(prodCd)) {
			// (무)누리든든종신보험
			exemptDays = 0;
		} else if ("L0102".equals(prodCd)) {
			// (무)누리평생종신보험
			exemptDays = 0;
		} else if ("L0103".equals(prodCd)) {
			// (무)누리스마트종신보험
			exemptDays = 0;
		} else if ("L0104".equals(prodCd)) {
			// (무)누리하이브리드종신보험
			exemptDays = 0;
		} else if ("L0105".equals(prodCd)) {
			// (무)누리경영인정기종신보험
			exemptDays = 0;
		} else if ("L0106".equals(prodCd)) {
			// (무)누리간편종신보험
			reduceDays = 365;  // 간편심사 1년 50% 감액
			reduceRate = 50;
		} else if ("L0201".equals(prodCd)) {
			// (무)누리든든정기보험
			exemptDays = 0;
		} else if ("L0202".equals(prodCd)) {
			// (무)누리가족사랑정기보험
			exemptDays = 0;
		} else if ("L0203".equals(prodCd)) {
			// (무)누리체증형정기보험
			exemptDays = 0;
		} else if ("L0204".equals(prodCd)) {
			// (무)누리온라인정기보험
			exemptDays = 0;
		} else if ("L0205".equals(prodCd)) {
			// (무)누리대출안심정기보험
			exemptDays = 0;
		} else if ("H0301".equals(prodCd)) {
			// (무)누리암보험
			exemptDays = 90;
			reduceDays = 730;
			reduceRate = 50;
		} else if ("H0302".equals(prodCd)) {
			// (무)누리든든암보험
			exemptDays = 90;
			reduceDays = 365;
			reduceRate = 50;
		} else if ("H0303".equals(prodCd)) {
			// (무)누리간편암보험
			exemptDays = 90;
			reduceDays = 730;
			reduceRate = 50;
		} else if ("H0304".equals(prodCd)) {
			// (무)누리재진단암보험
			exemptDays = 90;
			reduceDays = 365;
			reduceRate = 50;
		} else if ("H0305".equals(prodCd)) {
			// (무)누리표적항암보험
			exemptDays = 90;
			reduceDays = 730;
			reduceRate = 50;
		} else if ("H0306".equals(prodCd)) {
			// (무)누리여성암보험
			exemptDays = 90;
			reduceDays = 730;
			reduceRate = 50;
		} else if ("H0401".equals(prodCd)) {
			// (무)누리CI보험
			exemptDays = 0;
			reduceDays = 365;
			reduceRate = 50;
		} else if ("H0402".equals(prodCd)) {
			// (무)누리3대질병보험
			exemptDays = 0;
			reduceDays = 365;
			reduceRate = 50;
		} else if ("H0403".equals(prodCd)) {
			// (무)누리뇌심장든든보험
			exemptDays = 90;
			reduceDays = 365;
			reduceRate = 50;
		} else if ("H0404".equals(prodCd)) {
			// (무)누리간편3대질병보험
			exemptDays = 0;
			reduceDays = 365;
			reduceRate = 50;
		} else if ("H0501".equals(prodCd)) {
			// 누리실손의료비보험
			exemptDays = 0;
		} else if ("H0502".equals(prodCd)) {
			// 누리실손의료비보험II
			exemptDays = 0;
		} else if ("H0503".equals(prodCd)) {
			// 누리착한실손의료비보험
			exemptDays = 0;
		} else if ("H0504".equals(prodCd)) {
			// 누리4세대실손의료비보험
			exemptDays = 0;
		} else if ("H0505".equals(prodCd)) {
			// 누리유병력자실손의료비보험
			reduceDays = 365;  // 간편심사 1년 50% 감액
			reduceRate = 50;
		} else if ("H0601".equals(prodCd)) {
			// (무)누리우리아이보험
			exemptDays = 0;
		} else if ("H0602".equals(prodCd)) {
			// (무)누리태아보험
			exemptDays = 0;
		} else if ("H0603".equals(prodCd)) {
			// (무)누리아이든든보험
			exemptDays = 0;
		} else if ("H0604".equals(prodCd)) {
			// (무)누리청소년보험
			exemptDays = 0;
		} else if ("A0701".equals(prodCd)) {
			// 누리연금저축보험
			exemptDays = 0;
		} else if ("A0702".equals(prodCd)) {
			// 누리즉시연금보험
			exemptDays = 0;
		} else if ("A0703".equals(prodCd)) {
			// 누리개인연금보험
			exemptDays = 0;
		} else if ("A0704".equals(prodCd)) {
			// 누리세제적격연금보험
			exemptDays = 0;
		} else if ("S0801".equals(prodCd)) {
			// 누리저축보험
			exemptDays = 0;
		} else if ("S0802".equals(prodCd)) {
			// 누리비과세저축보험
			exemptDays = 0;
		} else if ("S0803".equals(prodCd)) {
			// 누리목돈마련저축보험
			exemptDays = 0;
		} else if ("H0901".equals(prodCd)) {
			// (무)누리치아보험
			exemptDays = 90;  // 보존치료 90일, 보철치료 1년
			reduceDays = 730;
			reduceRate = 50;
		} else if ("H0902".equals(prodCd)) {
			// (무)누리간병보험
			exemptDays = 90;
		} else if ("H0903".equals(prodCd)) {
			// (무)누리치매보험
			exemptDays = 90;
		}
		if (exemptDays > 0 && "02".equals(claim.getClaimTypeCd())
				&& CmmUtil.diffDays(cont.getContDt(), claim.getAccidentDt()) < exemptDays) {
			addReject(result, "면책기간 " + exemptDays + "일 이내 진단");
			return false;
		}
		claim.setInvestYn(reduceDays > 0 ? "R" + reduceDays + ":" + reduceRate : CmmUtil.nvl(claim.getInvestYn()));
		return true;
	}

	/**
	 * 감액기간 지급 (예: 암 1년 이내 50%)
	 */
	private long applyReduction(NbContractVO cont, PdProductVO product, ClClaimVO claim, long payAmt, List<String> reasons) {
		String inv = CmmUtil.nvl(claim.getInvestYn());
		if (!inv.startsWith("R") || payAmt <= 0) {
			return payAmt;
		}
		String[] p = inv.substring(1).split(":");
		int reduceDays = CmmUtil.toInt(p[0]);
		int reduceRate = CmmUtil.toInt(p[1]);
		if (CmmUtil.diffDays(cont.getContDt(), claim.getAccidentDt()) < reduceDays) {
			reasons.add("감액기간 " + reduceDays + "일 이내 " + reduceRate + "% 지급");
			return payAmt * reduceRate / 100;
		}
		return payAmt;
	}

	/**
	 * 특약별 계산 분기
	 */
	private long calcRider(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String riderCd = rider.getRiderCd();
		if ("R10001".equals(riderCd)) {
			return calcR10001(cont, product, rider, claim, reasons);
		}
		if ("R10002".equals(riderCd)) {
			return calcR10002(cont, product, rider, claim, reasons);
		}
		if ("R10003".equals(riderCd)) {
			return calcR10003(cont, product, rider, claim, reasons);
		}
		if ("R20001".equals(riderCd)) {
			return calcR20001(cont, product, rider, claim, reasons);
		}
		if ("R20002".equals(riderCd)) {
			return calcR20002(cont, product, rider, claim, reasons);
		}
		if ("R30001".equals(riderCd)) {
			return calcR30001(cont, product, rider, claim, reasons);
		}
		if ("R30002".equals(riderCd)) {
			return calcR30002(cont, product, rider, claim, reasons);
		}
		if ("R30003".equals(riderCd)) {
			return calcR30003(cont, product, rider, claim, reasons);
		}
		if ("R40001".equals(riderCd)) {
			return calcR40001(cont, product, rider, claim, reasons);
		}
		if ("R40002".equals(riderCd)) {
			return calcR40002(cont, product, rider, claim, reasons);
		}
		if ("R40003".equals(riderCd)) {
			return calcR40003(cont, product, rider, claim, reasons);
		}
		if ("R50001".equals(riderCd)) {
			return calcR50001(cont, product, rider, claim, reasons);
		}
		if ("R50002".equals(riderCd)) {
			return calcR50002(cont, product, rider, claim, reasons);
		}
		if ("R50003".equals(riderCd)) {
			return calcR50003(cont, product, rider, claim, reasons);
		}
		if ("R60001".equals(riderCd)) {
			return calcR60001(cont, product, rider, claim, reasons);
		}
		if ("R60002".equals(riderCd)) {
			return calcR60002(cont, product, rider, claim, reasons);
		}
		if ("R60003".equals(riderCd)) {
			return calcR60003(cont, product, rider, claim, reasons);
		}
		if ("R60004".equals(riderCd)) {
			return calcR60004(cont, product, rider, claim, reasons);
		}
		if ("R60005".equals(riderCd)) {
			return calcR60005(cont, product, rider, claim, reasons);
		}
		if ("R70001".equals(riderCd)) {
			return calcR70001(cont, product, rider, claim, reasons);
		}
		if ("R70002".equals(riderCd)) {
			return calcR70002(cont, product, rider, claim, reasons);
		}
		if ("R80001".equals(riderCd)) {
			return calcR80001(cont, product, rider, claim, reasons);
		}
		reasons.add("지급 규칙 없는 특약 : " + riderCd);
		return 0L;
	}

	/**
	 * 실손의료비 (세대별 자기부담금)
	 * <pre>
	 * 실손 세대는 "계약일" 기준으로 정한다.
	 * 1세대 (~2009.09)        : 본인부담 없음 (입원 100%)
	 * 2세대 (2009.10~2017.03) : 급여/비급여 10%, 통원 공제 1~2만원
	 * 3세대 (2017.04~2021.06) : 급여 10%, 비급여 20%
	 * 4세대 (2021.07~)        : 급여 20%, 비급여 30%, 통원 공제 급여 1만원/비급여 3만원
	 * </pre>
	 */
	private long calcMrAmount(NbContractVO cont, ClClaimVO claim, long riderSa, List<String> reasons) {
		long covered = CmmUtil.toLong(claim.getCoveredAmt());
		long nonCovered = CmmUtil.toLong(claim.getNonCoveredAmt());
		boolean inpatient = CmmUtil.toInt(claim.getHospitalDays()) > 0;
		String gen = getMrGeneration(claim.getClaimDt());

		long pay;
		if ("1".equals(gen)) {
			pay = covered + nonCovered;
			if (!inpatient) {
				pay = Math.max(0, pay - 5000);
			}
		} else if ("2".equals(gen)) {
			pay = (covered + nonCovered) * 90 / 100;
			if (!inpatient) {
				pay = Math.max(0, covered + nonCovered - 10000);
			}
		} else if ("3".equals(gen)) {
			long c = covered * 90 / 100;
			long n = nonCovered * 80 / 100;
			pay = c + n;
			if (!inpatient) {
				pay = Math.max(0, c - 10000) + Math.max(0, n - 20000);
			}
		} else {
			long c = covered * 80 / 100;
			long n = nonCovered * 70 / 100;
			pay = c + n;
			if (!inpatient) {
				pay = Math.max(0, c - 10000) + Math.max(0, n - 30000);
			}
		}
		reasons.add(gen + "세대 실손 자기부담금 적용");
		if (inpatient && pay > riderSa) {
			pay = riderSa;
			reasons.add("실손 입원 한도 " + CmmUtil.formatMoney(riderSa));
		}
		return pay;
	}

	private String getMrGeneration(String dt) {
		if (dt.compareTo("20091001") < 0) {
			return "1";
		} else if (dt.compareTo("20170401") < 0) {
			return "2";
		} else if (dt.compareTo("20210701") < 0) {
			return "3";
		}
		return "4";
	}

	/**
	 * 누적 지급액 (특약별)
	 */
	private long sumPaid(String contNo, String riderCd) throws Exception {
		List<Map<String, Object>> list = claimPayMapper.selectPaidList(contNo, riderCd);
		long sum = 0L;
		for (int i = 1; i < list.size(); i++) {
			sum += CmmUtil.toLong(list.get(i).get("payAmt"));
		}
		return sum;
	}

	/**
	 * 부담보 부위 해당 여부 (진단코드 앞자리로 부위 판단)
	 */
	private boolean isExcluded(String contNo, String riderCd, ClClaimVO claim) throws Exception {
		List<Map<String, Object>> list = claimPayMapper.selectExclusionList(contNo);
		String diag = CmmUtil.nvl(claim.getDiagCd()).toUpperCase();
		for (Map<String, Object> ex : list) {
			String exRider = CmmUtil.nvl(ex.get("riderCd"));
			if (exRider.length() > 0 && !exRider.equals(riderCd)) {
				continue;
			}
			if (claim.getAccidentDt().compareTo(CmmUtil.nvl(ex.get("exclEndDt"))) > 0) {
				continue;
			}
			String part = CmmUtil.nvl(ex.get("exclPartCd"));
			if (("T01".equals(part) && (diag.startsWith("E0") || diag.startsWith("C73")))
					|| ("S01".equals(part) && (diag.startsWith("M50") || diag.startsWith("M51") || diag.startsWith("M54")))
					|| ("G01".equals(part) && (diag.startsWith("K25") || diag.startsWith("K26") || diag.startsWith("K29")))
					|| ("E01".equals(part) && diag.startsWith("H2"))
					|| ("P01".equals(part) && diag.startsWith("O"))
					|| ("D01".equals(part) && diag.startsWith("K0"))) {
				return true;
			}
		}
		return false;
	}

	private boolean isAccident(ClClaimVO claim) {
		String diag = CmmUtil.nvl(claim.getDiagCd()).toUpperCase();
		return diag.startsWith("S") || diag.startsWith("T") || diag.startsWith("V");
	}

	private void addReject(List<Map<String, Object>> result, String reason) {
		Map<String, Object> row = new HashMap<String, Object>();
		row.put("riderCd", "");
		row.put("riderNm", "부지급");
		row.put("payAmt", 0L);
		row.put("deductAmt", 0L);
		row.put("reason", reason);
		result.add(row);
	}

	/**
	 * 특약별 누적 지급 현황 (화면용)
	 */
	public Map<String, Long> getPaidSummary(String contNo) throws Exception {
		Map<String, Long> map = new HashMap<String, Long>();
		for (NbRiderVO r : claimPayMapper.selectRiderList(contNo)) {
			map.put(r.getRiderCd(), sumPaid(contNo, r.getRiderCd()));
		}
		return map;
	}

	/* ======================================================================
	 * 특약별 지급 규칙
	 * ====================================================================== */

	/**
	 * 재해사망특약 (R10001) 지급액 계산
	 */
	private long calcR10001(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"01".equals(claimTypeCd)) {
			return 0L;
		}
		if (!isAccident(claim)) {
			reasons.add("재해사망특약 : 질병/재해 구분 불일치");
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("재해사망특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 사망 : 가입금액 전액. 재해사망은 재해 입증 필요 (조사)
		long payAmt = riderSa;
		if (!isAccident(claim)) {
			reasons.add("재해사망특약 : 질병사망 부지급");
			return 0L;
		}
		// 2019.01.27 서준호 CSR-2019-0097 : 지급 한도 체크 추가
		if (payAmt > riderSa * 3) {
			payAmt = riderSa * 3;
			reasons.add("특약 지급한도 적용");
		}
		LOGGER.debug("calcR10001 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 정기사망특약 (R10002) 지급액 계산
	 */
	private long calcR10002(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"01".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("정기사망특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 사망 : 가입금액 전액. 재해사망은 재해 입증 필요 (조사)
		long payAmt = riderSa;
		LOGGER.debug("calcR10002 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 가족생활자금특약 (R10003) 지급액 계산
	 */
	private long calcR10003(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"01".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("가족생활자금특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 가족생활자금 : 가입금액의 1% 를 매월 10년간 (120회) 분할지급 - 1회차만 계산
		long payAmt = riderSa / 100;
		reasons.add("가족생활자금 분할지급 1회차 (총 120회)");
		// 2024.04.06 임재현 CSR-2024-0001 구 로직 주석
		// if (CmmUtil.toInt(claim.getHospitalDays()) > 30) {
		//     payAmt = payAmt * 90 / 100;
		// }
		LOGGER.debug("calcR10003 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 질병사망특약 (R20001) 지급액 계산
	 */
	private long calcR20001(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"01".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (isAccident(claim)) {
			reasons.add("질병사망특약 : 질병/재해 구분 불일치");
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("질병사망특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 질병 후유장해 : 장해지급률 x 가입금액 (장해율 3% 미만 부지급)
		// ※ 장해지급률은 청구 테이블에 컬럼이 없어 입원일수(HOSPITAL_DAYS) 컬럼에 담아 보낸다 (2016 임시, 화면 라벨만 변경)
		int disabilityRate = CmmUtil.toInt(claim.getHospitalDays());
		if (disabilityRate < 3) {
			reasons.add("장해지급률 3% 미만");
			return 0L;
		}
		long payAmt = riderSa * disabilityRate / 100;
		LOGGER.debug("calcR20001 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 질병후유장해특약 (R20002) 지급액 계산
	 */
	private long calcR20002(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"01".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (isAccident(claim)) {
			reasons.add("질병후유장해특약 : 질병/재해 구분 불일치");
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("질병후유장해특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 질병 후유장해 : 장해지급률 x 가입금액 (장해율 80% 미만 부지급)
		// ※ 장해지급률은 청구 테이블에 컬럼이 없어 입원일수(HOSPITAL_DAYS) 컬럼에 담아 보낸다 (2016 임시, 화면 라벨만 변경)
		int disabilityRate = CmmUtil.toInt(claim.getHospitalDays());
		if (disabilityRate < 80) {
			reasons.add("장해지급률 80% 미만");
			return 0L;
		}
		long payAmt = riderSa * disabilityRate / 100;
		LOGGER.debug("calcR20002 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 재해상해특약 (R30001) 지급액 계산
	 */
	private long calcR30001(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"01".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (!isAccident(claim)) {
			reasons.add("재해상해특약 : 질병/재해 구분 불일치");
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("재해상해특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 재해/교통재해 : 재해 입증 시 가입금액 (골절은 1회 30만원)
		if (!isAccident(claim)) {
			reasons.add("재해 아님 - 부지급");
			return 0L;
		}
		long payAmt = riderSa;
		if (CmmUtil.nvl(claim.getDiagCd()).startsWith("S") && riderSa > 300000L) {
			payAmt = 300000L;
		}
		// 2022.01.03 서준호 CSR-2022-0210 : 지급 한도 체크 추가
		if (payAmt > riderSa * 1) {
			payAmt = riderSa * 1;
			reasons.add("특약 지급한도 적용");
		}
		LOGGER.debug("calcR30001 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 재해골절진단특약 (R30002) 지급액 계산
	 */
	private long calcR30002(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"01".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (!isAccident(claim)) {
			reasons.add("재해골절진단특약 : 질병/재해 구분 불일치");
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("재해골절진단특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 재해/교통재해 : 재해 입증 시 가입금액 (골절은 1회 100만원)
		if (!isAccident(claim)) {
			reasons.add("재해 아님 - 부지급");
			return 0L;
		}
		long payAmt = riderSa;
		if (CmmUtil.nvl(claim.getDiagCd()).startsWith("S") && riderSa > 1000000L) {
			payAmt = 1000000L;
		}
		LOGGER.debug("calcR30002 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 교통재해특약 (R30003) 지급액 계산
	 */
	private long calcR30003(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"01".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("교통재해특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 재해/교통재해 : 재해 입증 시 가입금액 (골절은 1회 30만원)
		if (!isAccident(claim)) {
			reasons.add("재해 아님 - 부지급");
			return 0L;
		}
		long payAmt = riderSa;
		if (CmmUtil.nvl(claim.getDiagCd()).startsWith("S") && riderSa > 300000L) {
			payAmt = 300000L;
		}
		LOGGER.debug("calcR30003 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 질병입원특약 (R40001) 지급액 계산
	 */
	private long calcR40001(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"03".equals(claimTypeCd)) {
			return 0L;
		}
		if (isAccident(claim)) {
			reasons.add("질병입원특약 : 질병/재해 구분 불일치");
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("질병입원특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 입원 : (입원일수 - 1일) x 일당(가입금액). 1회 입원 180일 한도
		int days = CmmUtil.toInt(claim.getHospitalDays());
		Integer limitDays = Integer.valueOf(180);
		Integer usedDays = claimPayMapper.selectUsedHospitalDays(cont.getContNo(), rider.getRiderCd());
		if (usedDays == limitDays) {
			reasons.add("입원 보장일수 한도 소진 (180일)");
			return 0L;
		}
		int payDays = Math.max(0, Math.min(days, 180) - 1);
		long payAmt = riderSa * payDays;
		// 2019.03.17 최동욱 CSR-2019-0140 : 지급 한도 체크 추가
		if (payAmt > riderSa * 2) {
			payAmt = riderSa * 2;
			reasons.add("특약 지급한도 적용");
		}
		LOGGER.debug("calcR40001 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 재해입원특약 (R40002) 지급액 계산
	 */
	private long calcR40002(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"03".equals(claimTypeCd)) {
			return 0L;
		}
		if (!isAccident(claim)) {
			reasons.add("재해입원특약 : 질병/재해 구분 불일치");
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("재해입원특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 입원 : (입원일수 - 3일) x 일당(가입금액). 1회 입원 120일 한도
		int days = CmmUtil.toInt(claim.getHospitalDays());
		Integer limitDays = Integer.valueOf(120);
		Integer usedDays = claimPayMapper.selectUsedHospitalDays(cont.getContNo(), rider.getRiderCd());
		if (usedDays == limitDays) { 
			reasons.add("입원 보장일수 한도 소진 (120일)");
			return 0L;
		}
		int payDays = Math.max(0, Math.min(days, 120) - 3);
		long payAmt = riderSa * payDays;
		// 2022.12.14 강민호 CSR-2022-0642 : 지급 한도 체크 추가
		if (payAmt > riderSa * 2) {
			payAmt = riderSa * 2;
			reasons.add("특약 지급한도 적용");
		}
		LOGGER.debug("calcR40002 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 중환자실입원특약 (R40003) 지급액 계산
	 */
	private long calcR40003(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"03".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("중환자실입원특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 입원 : (입원일수 - 1일) x 일당(가입금액). 1회 입원 120일 한도
		int days = CmmUtil.toInt(claim.getHospitalDays());
		Integer limitDays = Integer.valueOf(120);
		Integer usedDays = claimPayMapper.selectUsedHospitalDays(cont.getContNo(), rider.getRiderCd());
		if (usedDays == limitDays) { 
			reasons.add("입원 보장일수 한도 소진 (120일)");
			return 0L;
		}
		int payDays = Math.max(0, Math.min(days, 120) - 1);
		long payAmt = riderSa * payDays;
		// 2018.10.12 장혜린 CSR-2018-0323 : 지급 한도 체크 추가
		if (payAmt > riderSa * 3) {
			payAmt = riderSa * 3;
			reasons.add("특약 지급한도 적용");
		}
		LOGGER.debug("calcR40003 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 질병수술특약 (R50001) 지급액 계산
	 */
	private long calcR50001(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"04".equals(claimTypeCd)) {
			return 0L;
		}
		if (isAccident(claim)) {
			reasons.add("질병수술특약 : 질병/재해 구분 불일치");
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("질병수술특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 수술 : 수술분류(1~5종) 별 가입금액 x 지급률
		String surgeryCd = CmmUtil.nvl(claim.getSurgeryCd());
		if (surgeryCd.length() == 0) {
			reasons.add("수술코드 없음");
			return 0L;
		}
		int kind = CmmUtil.toInt(surgeryCd.substring(0, 1));
		int[] rates = { 0, 10, 20, 50, 100, 200 };
		if (kind < 1 || kind > 5) {
			reasons.add("수술분류 오류 : " + surgeryCd);
			return 0L;
		}
		long payAmt = riderSa * rates[kind] / 100;
		// 2024.02.03 서준호 CSR-2024-0694 : 지급 한도 체크 추가
		if (payAmt > riderSa * 1) {
			payAmt = riderSa * 1;
			reasons.add("특약 지급한도 적용");
		}
		LOGGER.debug("calcR50001 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 재해수술특약 (R50002) 지급액 계산
	 */
	private long calcR50002(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"04".equals(claimTypeCd)) {
			return 0L;
		}
		if (!isAccident(claim)) {
			reasons.add("재해수술특약 : 질병/재해 구분 불일치");
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("재해수술특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 수술 : 수술분류(1~5종) 별 가입금액 x 지급률
		String surgeryCd = CmmUtil.nvl(claim.getSurgeryCd());
		if (surgeryCd.length() == 0) {
			reasons.add("수술코드 없음");
			return 0L;
		}
		int kind = CmmUtil.toInt(surgeryCd.substring(0, 1));
		int[] rates = { 0, 10, 30, 50, 100, 200 };
		if (kind < 1 || kind > 5) {
			reasons.add("수술분류 오류 : " + surgeryCd);
			return 0L;
		}
		long payAmt = riderSa * rates[kind] / 100;
		// 2023.12.25 정수진 CSR-2023-0849 : 지급 한도 체크 추가
		if (payAmt > riderSa * 3) {
			payAmt = riderSa * 3;
			reasons.add("특약 지급한도 적용");
		}
		LOGGER.debug("calcR50002 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 암수술특약 (R50003) 지급액 계산
	 */
	private long calcR50003(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"04".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("암수술특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 수술 : 수술분류(1~5종) 별 가입금액 x 지급률
		String surgeryCd = CmmUtil.nvl(claim.getSurgeryCd());
		if (surgeryCd.length() == 0) {
			reasons.add("수술코드 없음");
			return 0L;
		}
		int kind = CmmUtil.toInt(surgeryCd.substring(0, 1));
		int[] rates = { 0, 10, 30, 50, 100, 200 };
		if (kind < 1 || kind > 5) {
			reasons.add("수술분류 오류 : " + surgeryCd);
			return 0L;
		}
		long payAmt = riderSa * rates[kind] / 100;
		// 2018.11.25 조은비 CSR-2018-0653 구 로직 주석
		// if (CmmUtil.toInt(claim.getHospitalDays()) > 30) {
		//     payAmt = payAmt * 90 / 100;
		// }
		LOGGER.debug("calcR50003 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 암진단특약 (R60001) 지급액 계산
	 */
	private long calcR60001(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"02".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("암진단특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 진단 : 진단코드 C* 최초 1회 가입금액
		String diagCd = CmmUtil.nvl(claim.getDiagCd()).toUpperCase();
		if (!diagCd.startsWith("C")) {
			reasons.add("암진단특약 대상 진단코드 아님 : " + diagCd);
			return 0L;
		}
		List<Map<String, Object>> paid = claimPayMapper.selectPaidList(cont.getContNo(), rider.getRiderCd());
		if (!paid.isEmpty()) {
			reasons.add("암진단특약 기지급 (최초 1회 한정)");
			return 0L;
		}
		long payAmt = riderSa;
		// 소액암(갑상선암 C73, 기타피부암 C44, 제자리암 D0*)은 가입금액의 10~20%
		if (diagCd.startsWith("C73") || diagCd.startsWith("C44")) {
			payAmt = riderSa * 20 / 100;
			reasons.add("소액암 20% 지급");
		}
		// 2018.08.28 오지은 CSR-2018-0468 구 로직 주석
		// if (CmmUtil.toInt(claim.getHospitalDays()) > 30) {
		//     payAmt = payAmt * 90 / 100;
		// }
		LOGGER.debug("calcR60001 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 뇌출혈진단특약 (R60002) 지급액 계산
	 */
	private long calcR60002(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"02".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("뇌출혈진단특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 진단 : 진단코드 I6* 최초 1회 가입금액
		String diagCd = CmmUtil.nvl(claim.getDiagCd()).toUpperCase();
		if (!diagCd.startsWith("I6")) {
			reasons.add("뇌출혈진단특약 대상 진단코드 아님 : " + diagCd);
			return 0L;
		}
		List<Map<String, Object>> paid = claimPayMapper.selectPaidList(cont.getContNo(), rider.getRiderCd());
		if (!paid.isEmpty()) {
			reasons.add("뇌출혈진단특약 기지급 (최초 1회 한정)");
			return 0L;
		}
		long payAmt = riderSa;
		// 2018.06.11 정수진 CSR-2018-0078 : 지급 한도 체크 추가
		if (payAmt > riderSa * 2) {
			payAmt = riderSa * 2;
			reasons.add("특약 지급한도 적용");
		}
		LOGGER.debug("calcR60002 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 급성심근경색진단특약 (R60003) 지급액 계산
	 */
	private long calcR60003(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"02".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("급성심근경색진단특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 진단 : 진단코드 I21* 최초 1회 가입금액
		String diagCd = CmmUtil.nvl(claim.getDiagCd()).toUpperCase();
		if (!diagCd.startsWith("I21")) {
			reasons.add("급성심근경색진단특약 대상 진단코드 아님 : " + diagCd);
			return 0L;
		}
		List<Map<String, Object>> paid = claimPayMapper.selectPaidList(cont.getContNo(), rider.getRiderCd());
		if (!paid.isEmpty()) {
			reasons.add("급성심근경색진단특약 기지급 (최초 1회 한정)");
			return 0L;
		}
		long payAmt = riderSa;
		// 2022.09.13 정수진 CSR-2022-0516 구 로직 주석
		// if (CmmUtil.toInt(claim.getHospitalDays()) > 30) {
		//     payAmt = payAmt * 90 / 100;
		// }
		LOGGER.debug("calcR60003 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 소액암진단특약 (R60004) 지급액 계산
	 */
	private long calcR60004(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"02".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("소액암진단특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 진단 : 진단코드 C73* 최초 1회 가입금액
		String diagCd = CmmUtil.nvl(claim.getDiagCd()).toUpperCase();
		if (!diagCd.startsWith("C73")) {
			reasons.add("소액암진단특약 대상 진단코드 아님 : " + diagCd);
			return 0L;
		}
		List<Map<String, Object>> paid = claimPayMapper.selectPaidList(cont.getContNo(), rider.getRiderCd());
		if (!paid.isEmpty()) {
			reasons.add("소액암진단특약 기지급 (최초 1회 한정)");
			return 0L;
		}
		long payAmt = riderSa;
		// 2022.07.13 권혁진 CSR-2022-0546 : 지급 한도 체크 추가
		if (payAmt > riderSa * 3) {
			payAmt = riderSa * 3;
			reasons.add("특약 지급한도 적용");
		}
		LOGGER.debug("calcR60004 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 당뇨진단특약 (R60005) 지급액 계산
	 */
	private long calcR60005(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"02".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("당뇨진단특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 진단 : 진단코드 E1* 최초 1회 가입금액
		String diagCd = CmmUtil.nvl(claim.getDiagCd()).toUpperCase();
		if (!diagCd.startsWith("E1")) {
			reasons.add("당뇨진단특약 대상 진단코드 아님 : " + diagCd);
			return 0L;
		}
		List<Map<String, Object>> paid = claimPayMapper.selectPaidList(cont.getContNo(), rider.getRiderCd());
		if (!paid.isEmpty()) {
			reasons.add("당뇨진단특약 기지급 (최초 1회 한정)");
			return 0L;
		}
		long payAmt = riderSa;
		// 2022.11.25 신미경 CSR-2022-0818 : 지급 한도 체크 추가
		if (payAmt > riderSa * 2) {
			payAmt = riderSa * 2;
			reasons.add("특약 지급한도 적용");
		}
		// 2018.06.11 신미경 CSR-2018-0714 구 로직 주석
		// if (CmmUtil.toInt(claim.getHospitalDays()) > 30) {
		//     payAmt = payAmt * 90 / 100;
		// }
		LOGGER.debug("calcR60005 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 실손입원특약 (R70001) 지급액 계산
	 */
	private long calcR70001(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"05".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("실손입원특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 실손 : 실손입원(R70001)은 입원, 실손통원(R70002)은 통원 청구만. calcMrAmount 에서 세대별 자기부담금 공제
		boolean inpatient = CmmUtil.toInt(claim.getHospitalDays()) > 0;
		if ("R70001".equals(rider.getRiderCd()) != inpatient) {
			return 0L;
		}
		long payAmt = calcMrAmount(cont, claim, riderSa, reasons);
		// 2021.04.27 권혁진 CSR-2021-0597 구 로직 주석
		// if (CmmUtil.toInt(claim.getHospitalDays()) > 30) {
		//     payAmt = payAmt * 90 / 100;
		// }
		LOGGER.debug("calcR70001 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 실손통원특약 (R70002) 지급액 계산
	 */
	private long calcR70002(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"05".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("실손통원특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 실손 : 실손입원(R70001)은 입원, 실손통원(R70002)은 통원 청구만. calcMrAmount 에서 세대별 자기부담금 공제
		boolean inpatient = CmmUtil.toInt(claim.getHospitalDays()) > 0;
		if ("R70001".equals(rider.getRiderCd()) != inpatient) {
			return 0L;
		}
		long payAmt = calcMrAmount(cont, claim, riderSa, reasons);
		// 2020.01.09 권혁진 CSR-2020-0885 : 지급 한도 체크 추가
		if (payAmt > riderSa * 1) {
			payAmt = riderSa * 1;
			reasons.add("특약 지급한도 적용");
		}
		// 2021.06.02 박지영 CSR-2021-0879 구 로직 주석
		// if (CmmUtil.toInt(claim.getHospitalDays()) > 30) {
		//     payAmt = payAmt * 90 / 100;
		// }
		LOGGER.debug("calcR70002 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 보험료납입면제특약 (R80001) 지급액 계산
	 */
	private long calcR80001(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (true) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("보험료납입면제특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		long payAmt = 0L;
		// 2018.01.14 서준호 CSR-2018-0017 : 지급 한도 체크 추가
		if (payAmt > riderSa * 1) {
			payAmt = riderSa * 1;
			reasons.add("특약 지급한도 적용");
		}
		LOGGER.debug("calcR80001 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 재해사망특약 (R10001) 지급액 계산 - 암 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR10001_CA(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"01".equals(claimTypeCd)) {
			return 0L;
		}
		if (!isAccident(claim)) {
			reasons.add("재해사망특약 : 질병/재해 구분 불일치");
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("재해사망특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 사망 : 가입금액 전액. 재해사망은 재해 입증 필요 (조사)
		long payAmt = riderSa;
		if (!isAccident(claim)) {
			reasons.add("재해사망특약 : 질병사망 부지급");
			return 0L;
		}
		// 2020.06.27 권혁진 CSR-2020-0363 구 로직 주석
		// if (CmmUtil.toInt(claim.getHospitalDays()) > 30) {
		//     payAmt = payAmt * 90 / 100;
		// }
		LOGGER.debug("calcR10001 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 가족생활자금특약 (R10003) 지급액 계산 - 암 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR10003_CA(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"01".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("가족생활자금특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 가족생활자금 : 가입금액의 1% 를 매월 10년간 (120회) 분할지급 - 1회차만 계산
		long payAmt = riderSa / 100;
		reasons.add("가족생활자금 분할지급 1회차 (총 120회)");
		// 2018.10.06 권혁진 CSR-2018-0224 : 지급 한도 체크 추가
		if (payAmt > riderSa * 2) {
			payAmt = riderSa * 2;
			reasons.add("특약 지급한도 적용");
		}
		LOGGER.debug("calcR10003 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 질병사망특약 (R20001) 지급액 계산 - 암 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR20001_CA(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"01".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (isAccident(claim)) {
			reasons.add("질병사망특약 : 질병/재해 구분 불일치");
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("질병사망특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 질병 후유장해 : 장해지급률 x 가입금액 (장해율 3% 미만 부지급)
		// ※ 장해지급률은 청구 테이블에 컬럼이 없어 입원일수(HOSPITAL_DAYS) 컬럼에 담아 보낸다 (2016 임시, 화면 라벨만 변경)
		int disabilityRate = CmmUtil.toInt(claim.getHospitalDays());
		if (disabilityRate < 3) {
			reasons.add("장해지급률 3% 미만");
			return 0L;
		}
		long payAmt = riderSa * disabilityRate / 100;
		// 2019.08.26 이정민 CSR-2019-0254 : 지급 한도 체크 추가
		if (payAmt > riderSa * 1) {
			payAmt = riderSa * 1;
			reasons.add("특약 지급한도 적용");
		}
		LOGGER.debug("calcR20001 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 질병후유장해특약 (R20002) 지급액 계산 - 암 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR20002_CA(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"01".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (isAccident(claim)) {
			reasons.add("질병후유장해특약 : 질병/재해 구분 불일치");
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("질병후유장해특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 질병 후유장해 : 장해지급률 x 가입금액 (장해율 3% 미만 부지급)
		// ※ 장해지급률은 청구 테이블에 컬럼이 없어 입원일수(HOSPITAL_DAYS) 컬럼에 담아 보낸다 (2016 임시, 화면 라벨만 변경)
		int disabilityRate = CmmUtil.toInt(claim.getHospitalDays());
		if (disabilityRate < 3) {
			reasons.add("장해지급률 3% 미만");
			return 0L;
		}
		long payAmt = riderSa * disabilityRate / 100;
		// 2023.02.12 김성훈 CSR-2023-0616 구 로직 주석
		// if (CmmUtil.toInt(claim.getHospitalDays()) > 30) {
		//     payAmt = payAmt * 90 / 100;
		// }
		LOGGER.debug("calcR20002 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 재해상해특약 (R30001) 지급액 계산 - 암 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR30001_CA(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"01".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (!isAccident(claim)) {
			reasons.add("재해상해특약 : 질병/재해 구분 불일치");
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("재해상해특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 재해/교통재해 : 재해 입증 시 가입금액 (골절은 1회 50만원)
		if (!isAccident(claim)) {
			reasons.add("재해 아님 - 부지급");
			return 0L;
		}
		long payAmt = riderSa;
		if (CmmUtil.nvl(claim.getDiagCd()).startsWith("S") && riderSa > 500000L) {
			payAmt = 500000L;
		}
		LOGGER.debug("calcR30001 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 재해골절진단특약 (R30002) 지급액 계산 - 암 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR30002_CA(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"01".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (!isAccident(claim)) {
			reasons.add("재해골절진단특약 : 질병/재해 구분 불일치");
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("재해골절진단특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 재해/교통재해 : 재해 입증 시 가입금액 (골절은 1회 100만원)
		if (!isAccident(claim)) {
			reasons.add("재해 아님 - 부지급");
			return 0L;
		}
		long payAmt = riderSa;
		if (CmmUtil.nvl(claim.getDiagCd()).startsWith("S") && riderSa > 1000000L) {
			payAmt = 1000000L;
		}
		// 2019.02.17 강민호 CSR-2019-0564 구 로직 주석
		// if (CmmUtil.toInt(claim.getHospitalDays()) > 30) {
		//     payAmt = payAmt * 90 / 100;
		// }
		LOGGER.debug("calcR30002 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 교통재해특약 (R30003) 지급액 계산 - 암 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR30003_CA(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"01".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("교통재해특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 재해/교통재해 : 재해 입증 시 가입금액 (골절은 1회 50만원)
		if (!isAccident(claim)) {
			reasons.add("재해 아님 - 부지급");
			return 0L;
		}
		long payAmt = riderSa;
		if (CmmUtil.nvl(claim.getDiagCd()).startsWith("S") && riderSa > 500000L) {
			payAmt = 500000L;
		}
		LOGGER.debug("calcR30003 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 질병입원특약 (R40001) 지급액 계산 - 암 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR40001_CA(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"03".equals(claimTypeCd)) {
			return 0L;
		}
		if (isAccident(claim)) {
			reasons.add("질병입원특약 : 질병/재해 구분 불일치");
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("질병입원특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 입원 : (입원일수 - 1일) x 일당(가입금액). 1회 입원 180일 한도
		int days = CmmUtil.toInt(claim.getHospitalDays());
		Integer limitDays = Integer.valueOf(180);
		Integer usedDays = claimPayMapper.selectUsedHospitalDays(cont.getContNo(), rider.getRiderCd());
		if (usedDays == limitDays) {
			reasons.add("입원 보장일수 한도 소진 (180일)");
			return 0L;
		}
		int payDays = Math.max(0, Math.min(days, 180) - 1);
		long payAmt = riderSa * payDays;
		// 2021.12.10 이정민 CSR-2021-0259 구 로직 주석
		// if (CmmUtil.toInt(claim.getHospitalDays()) > 30) {
		//     payAmt = payAmt * 90 / 100;
		// }
		LOGGER.debug("calcR40001 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 재해입원특약 (R40002) 지급액 계산 - 암 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR40002_CA(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"03".equals(claimTypeCd)) {
			return 0L;
		}
		if (!isAccident(claim)) {
			reasons.add("재해입원특약 : 질병/재해 구분 불일치");
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("재해입원특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 입원 : (입원일수 - 1일) x 일당(가입금액). 1회 입원 180일 한도
		int days = CmmUtil.toInt(claim.getHospitalDays());
		Integer limitDays = Integer.valueOf(180);
		Integer usedDays = claimPayMapper.selectUsedHospitalDays(cont.getContNo(), rider.getRiderCd());
		if (usedDays == limitDays) { 
			reasons.add("입원 보장일수 한도 소진 (180일)");
			return 0L;
		}
		int payDays = Math.max(0, Math.min(days, 180) - 1);
		long payAmt = riderSa * payDays;
		// 2024.08.17 강민호 CSR-2024-0120 구 로직 주석
		// if (CmmUtil.toInt(claim.getHospitalDays()) > 30) {
		//     payAmt = payAmt * 90 / 100;
		// }
		LOGGER.debug("calcR40002 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 질병수술특약 (R50001) 지급액 계산 - 암 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR50001_CA(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"04".equals(claimTypeCd)) {
			return 0L;
		}
		if (isAccident(claim)) {
			reasons.add("질병수술특약 : 질병/재해 구분 불일치");
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("질병수술특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 수술 : 수술분류(1~5종) 별 가입금액 x 지급률
		String surgeryCd = CmmUtil.nvl(claim.getSurgeryCd());
		if (surgeryCd.length() == 0) {
			reasons.add("수술코드 없음");
			return 0L;
		}
		int kind = CmmUtil.toInt(surgeryCd.substring(0, 1));
		int[] rates = { 0, 10, 20, 50, 100, 200 };
		if (kind < 1 || kind > 5) {
			reasons.add("수술분류 오류 : " + surgeryCd);
			return 0L;
		}
		long payAmt = riderSa * rates[kind] / 100;
		// 2018.10.11 정수진 CSR-2018-0348 구 로직 주석
		// if (CmmUtil.toInt(claim.getHospitalDays()) > 30) {
		//     payAmt = payAmt * 90 / 100;
		// }
		LOGGER.debug("calcR50001 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 재해수술특약 (R50002) 지급액 계산 - 암 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR50002_CA(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"04".equals(claimTypeCd)) {
			return 0L;
		}
		if (!isAccident(claim)) {
			reasons.add("재해수술특약 : 질병/재해 구분 불일치");
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("재해수술특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 수술 : 수술분류(1~5종) 별 가입금액 x 지급률
		String surgeryCd = CmmUtil.nvl(claim.getSurgeryCd());
		if (surgeryCd.length() == 0) {
			reasons.add("수술코드 없음");
			return 0L;
		}
		int kind = CmmUtil.toInt(surgeryCd.substring(0, 1));
		int[] rates = { 0, 20, 40, 60, 100, 300 };
		if (kind < 1 || kind > 5) {
			reasons.add("수술분류 오류 : " + surgeryCd);
			return 0L;
		}
		long payAmt = riderSa * rates[kind] / 100;
		// 2023.04.15 윤태식 CSR-2023-0123 구 로직 주석
		// if (CmmUtil.toInt(claim.getHospitalDays()) > 30) {
		//     payAmt = payAmt * 90 / 100;
		// }
		LOGGER.debug("calcR50002 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 암수술특약 (R50003) 지급액 계산 - 암 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR50003_CA(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"04".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("암수술특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 수술 : 수술분류(1~5종) 별 가입금액 x 지급률
		String surgeryCd = CmmUtil.nvl(claim.getSurgeryCd());
		if (surgeryCd.length() == 0) {
			reasons.add("수술코드 없음");
			return 0L;
		}
		int kind = CmmUtil.toInt(surgeryCd.substring(0, 1));
		int[] rates = { 0, 10, 20, 50, 100, 200 };
		if (kind < 1 || kind > 5) {
			reasons.add("수술분류 오류 : " + surgeryCd);
			return 0L;
		}
		long payAmt = riderSa * rates[kind] / 100;
		// 2016.07.05 강민호 CSR-2016-0468 : 지급 한도 체크 추가
		if (payAmt > riderSa * 2) {
			payAmt = riderSa * 2;
			reasons.add("특약 지급한도 적용");
		}
		LOGGER.debug("calcR50003 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 암진단특약 (R60001) 지급액 계산 - 암 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR60001_CA(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"02".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("암진단특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 진단 : 진단코드 C* 최초 1회 가입금액
		String diagCd = CmmUtil.nvl(claim.getDiagCd()).toUpperCase();
		if (!diagCd.startsWith("C")) {
			reasons.add("암진단특약 대상 진단코드 아님 : " + diagCd);
			return 0L;
		}
		List<Map<String, Object>> paid = claimPayMapper.selectPaidList(cont.getContNo(), rider.getRiderCd());
		if (!paid.isEmpty()) {
			reasons.add("암진단특약 기지급 (최초 1회 한정)");
			return 0L;
		}
		long payAmt = riderSa;
		// 소액암(갑상선암 C73, 기타피부암 C44, 제자리암 D0*)은 가입금액의 10~20%
		if (diagCd.startsWith("C73") || diagCd.startsWith("C44")) {
			payAmt = riderSa * 20 / 100;
			reasons.add("소액암 20% 지급");
		}
		// 2017.03.04 최동욱 CSR-2017-0861 : 지급 한도 체크 추가
		if (payAmt > riderSa * 3) {
			payAmt = riderSa * 3;
			reasons.add("특약 지급한도 적용");
		}
		LOGGER.debug("calcR60001 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 뇌출혈진단특약 (R60002) 지급액 계산 - 암 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR60002_CA(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"02".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("뇌출혈진단특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 진단 : 진단코드 I6* 최초 1회 가입금액
		String diagCd = CmmUtil.nvl(claim.getDiagCd()).toUpperCase();
		if (!diagCd.startsWith("I6")) {
			reasons.add("뇌출혈진단특약 대상 진단코드 아님 : " + diagCd);
			return 0L;
		}
		List<Map<String, Object>> paid = claimPayMapper.selectPaidList(cont.getContNo(), rider.getRiderCd());
		if (!paid.isEmpty()) {
			reasons.add("뇌출혈진단특약 기지급 (최초 1회 한정)");
			return 0L;
		}
		long payAmt = riderSa;
		// 2024.11.13 윤태식 CSR-2024-0479 구 로직 주석
		// if (CmmUtil.toInt(claim.getHospitalDays()) > 30) {
		//     payAmt = payAmt * 90 / 100;
		// }
		LOGGER.debug("calcR60002 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 급성심근경색진단특약 (R60003) 지급액 계산 - 암 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR60003_CA(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"02".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("급성심근경색진단특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 진단 : 진단코드 I21* 최초 1회 가입금액
		String diagCd = CmmUtil.nvl(claim.getDiagCd()).toUpperCase();
		if (!diagCd.startsWith("I21")) {
			reasons.add("급성심근경색진단특약 대상 진단코드 아님 : " + diagCd);
			return 0L;
		}
		List<Map<String, Object>> paid = claimPayMapper.selectPaidList(cont.getContNo(), rider.getRiderCd());
		if (!paid.isEmpty()) {
			reasons.add("급성심근경색진단특약 기지급 (최초 1회 한정)");
			return 0L;
		}
		long payAmt = riderSa;
		// 2020.09.01 오지은 CSR-2020-0144 : 지급 한도 체크 추가
		if (payAmt > riderSa * 3) {
			payAmt = riderSa * 3;
			reasons.add("특약 지급한도 적용");
		}
		LOGGER.debug("calcR60003 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 소액암진단특약 (R60004) 지급액 계산 - 암 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR60004_CA(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"02".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("소액암진단특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 진단 : 진단코드 C73* 최초 1회 가입금액
		String diagCd = CmmUtil.nvl(claim.getDiagCd()).toUpperCase();
		if (!diagCd.startsWith("C73")) {
			reasons.add("소액암진단특약 대상 진단코드 아님 : " + diagCd);
			return 0L;
		}
		List<Map<String, Object>> paid = claimPayMapper.selectPaidList(cont.getContNo(), rider.getRiderCd());
		if (!paid.isEmpty()) {
			reasons.add("소액암진단특약 기지급 (최초 1회 한정)");
			return 0L;
		}
		long payAmt = riderSa;
		LOGGER.debug("calcR60004 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 당뇨진단특약 (R60005) 지급액 계산 - 암 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR60005_CA(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"02".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("당뇨진단특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 진단 : 진단코드 E1* 최초 1회 가입금액
		String diagCd = CmmUtil.nvl(claim.getDiagCd()).toUpperCase();
		if (!diagCd.startsWith("E1")) {
			reasons.add("당뇨진단특약 대상 진단코드 아님 : " + diagCd);
			return 0L;
		}
		List<Map<String, Object>> paid = claimPayMapper.selectPaidList(cont.getContNo(), rider.getRiderCd());
		if (!paid.isEmpty()) {
			reasons.add("당뇨진단특약 기지급 (최초 1회 한정)");
			return 0L;
		}
		long payAmt = riderSa;
		// 2017.07.24 장혜린 CSR-2017-0216 : 지급 한도 체크 추가
		if (payAmt > riderSa * 2) {
			payAmt = riderSa * 2;
			reasons.add("특약 지급한도 적용");
		}
		// 2019.07.18 최동욱 CSR-2019-0208 구 로직 주석
		// if (CmmUtil.toInt(claim.getHospitalDays()) > 30) {
		//     payAmt = payAmt * 90 / 100;
		// }
		LOGGER.debug("calcR60005 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 실손입원특약 (R70001) 지급액 계산 - 암 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR70001_CA(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"05".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("실손입원특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 실손 : 실손입원(R70001)은 입원, 실손통원(R70002)은 통원 청구만. calcMrAmount 에서 세대별 자기부담금 공제
		boolean inpatient = CmmUtil.toInt(claim.getHospitalDays()) > 0;
		if ("R70001".equals(rider.getRiderCd()) != inpatient) {
			return 0L;
		}
		long payAmt = calcMrAmount(cont, claim, riderSa, reasons);
		LOGGER.debug("calcR70001 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 실손통원특약 (R70002) 지급액 계산 - 암 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR70002_CA(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"05".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("실손통원특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 실손 : 실손입원(R70001)은 입원, 실손통원(R70002)은 통원 청구만. calcMrAmount 에서 세대별 자기부담금 공제
		boolean inpatient = CmmUtil.toInt(claim.getHospitalDays()) > 0;
		if ("R70001".equals(rider.getRiderCd()) != inpatient) {
			return 0L;
		}
		long payAmt = calcMrAmount(cont, claim, riderSa, reasons);
		// 2024.12.27 김성훈 CSR-2024-0733 구 로직 주석
		// if (CmmUtil.toInt(claim.getHospitalDays()) > 30) {
		//     payAmt = payAmt * 90 / 100;
		// }
		LOGGER.debug("calcR70002 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 재해사망특약 (R10001) 지급액 계산 - CI/중대질병 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR10001_CI(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"01".equals(claimTypeCd)) {
			return 0L;
		}
		if (!isAccident(claim)) {
			reasons.add("재해사망특약 : 질병/재해 구분 불일치");
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("재해사망특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 사망 : 가입금액 전액. 재해사망은 재해 입증 필요 (조사)
		long payAmt = riderSa;
		if (!isAccident(claim)) {
			reasons.add("재해사망특약 : 질병사망 부지급");
			return 0L;
		}
		// 2016.12.15 황보람 CSR-2016-0750 구 로직 주석
		// if (CmmUtil.toInt(claim.getHospitalDays()) > 30) {
		//     payAmt = payAmt * 90 / 100;
		// }
		LOGGER.debug("calcR10001 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 정기사망특약 (R10002) 지급액 계산 - CI/중대질병 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR10002_CI(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"01".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("정기사망특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 사망 : 가입금액 전액. 재해사망은 재해 입증 필요 (조사)
		long payAmt = riderSa;
		LOGGER.debug("calcR10002 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 가족생활자금특약 (R10003) 지급액 계산 - CI/중대질병 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR10003_CI(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"01".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("가족생활자금특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 가족생활자금 : 가입금액의 1% 를 매월 10년간 (120회) 분할지급 - 1회차만 계산
		long payAmt = riderSa / 100;
		reasons.add("가족생활자금 분할지급 1회차 (총 120회)");
		// 2018.12.01 정수진 CSR-2018-0648 : 지급 한도 체크 추가
		if (payAmt > riderSa * 2) {
			payAmt = riderSa * 2;
			reasons.add("특약 지급한도 적용");
		}
		LOGGER.debug("calcR10003 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 질병사망특약 (R20001) 지급액 계산 - CI/중대질병 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR20001_CI(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"01".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (isAccident(claim)) {
			reasons.add("질병사망특약 : 질병/재해 구분 불일치");
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("질병사망특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 질병 후유장해 : 장해지급률 x 가입금액 (장해율 3% 미만 부지급)
		// ※ 장해지급률은 청구 테이블에 컬럼이 없어 입원일수(HOSPITAL_DAYS) 컬럼에 담아 보낸다 (2016 임시, 화면 라벨만 변경)
		int disabilityRate = CmmUtil.toInt(claim.getHospitalDays());
		if (disabilityRate < 3) {
			reasons.add("장해지급률 3% 미만");
			return 0L;
		}
		long payAmt = riderSa * disabilityRate / 100;
		// 2019.07.28 임재현 CSR-2019-0300 : 지급 한도 체크 추가
		if (payAmt > riderSa * 3) {
			payAmt = riderSa * 3;
			reasons.add("특약 지급한도 적용");
		}
		LOGGER.debug("calcR20001 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 질병후유장해특약 (R20002) 지급액 계산 - CI/중대질병 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR20002_CI(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"01".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (isAccident(claim)) {
			reasons.add("질병후유장해특약 : 질병/재해 구분 불일치");
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("질병후유장해특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 질병 후유장해 : 장해지급률 x 가입금액 (장해율 50% 미만 부지급)
		// ※ 장해지급률은 청구 테이블에 컬럼이 없어 입원일수(HOSPITAL_DAYS) 컬럼에 담아 보낸다 (2016 임시, 화면 라벨만 변경)
		int disabilityRate = CmmUtil.toInt(claim.getHospitalDays());
		if (disabilityRate < 50) {
			reasons.add("장해지급률 50% 미만");
			return 0L;
		}
		long payAmt = riderSa * disabilityRate / 100;
		LOGGER.debug("calcR20002 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 재해상해특약 (R30001) 지급액 계산 - CI/중대질병 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR30001_CI(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"01".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (!isAccident(claim)) {
			reasons.add("재해상해특약 : 질병/재해 구분 불일치");
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("재해상해특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 재해/교통재해 : 재해 입증 시 가입금액 (골절은 1회 50만원)
		if (!isAccident(claim)) {
			reasons.add("재해 아님 - 부지급");
			return 0L;
		}
		long payAmt = riderSa;
		if (CmmUtil.nvl(claim.getDiagCd()).startsWith("S") && riderSa > 500000L) {
			payAmt = 500000L;
		}
		// 2023.04.22 김성훈 CSR-2023-0327 구 로직 주석
		// if (CmmUtil.toInt(claim.getHospitalDays()) > 30) {
		//     payAmt = payAmt * 90 / 100;
		// }
		LOGGER.debug("calcR30001 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 재해골절진단특약 (R30002) 지급액 계산 - CI/중대질병 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR30002_CI(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"01".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (!isAccident(claim)) {
			reasons.add("재해골절진단특약 : 질병/재해 구분 불일치");
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("재해골절진단특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 재해/교통재해 : 재해 입증 시 가입금액 (골절은 1회 30만원)
		if (!isAccident(claim)) {
			reasons.add("재해 아님 - 부지급");
			return 0L;
		}
		long payAmt = riderSa;
		if (CmmUtil.nvl(claim.getDiagCd()).startsWith("S") && riderSa > 300000L) {
			payAmt = 300000L;
		}
		// 2021.07.04 윤태식 CSR-2021-0810 구 로직 주석
		// if (CmmUtil.toInt(claim.getHospitalDays()) > 30) {
		//     payAmt = payAmt * 90 / 100;
		// }
		LOGGER.debug("calcR30002 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 교통재해특약 (R30003) 지급액 계산 - CI/중대질병 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR30003_CI(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"01".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("교통재해특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 재해/교통재해 : 재해 입증 시 가입금액 (골절은 1회 100만원)
		if (!isAccident(claim)) {
			reasons.add("재해 아님 - 부지급");
			return 0L;
		}
		long payAmt = riderSa;
		if (CmmUtil.nvl(claim.getDiagCd()).startsWith("S") && riderSa > 1000000L) {
			payAmt = 1000000L;
		}
		// 2016.02.21 김성훈 CSR-2016-0642 : 지급 한도 체크 추가
		if (payAmt > riderSa * 3) {
			payAmt = riderSa * 3;
			reasons.add("특약 지급한도 적용");
		}
		// 2022.01.20 강민호 CSR-2022-0201 구 로직 주석
		// if (CmmUtil.toInt(claim.getHospitalDays()) > 30) {
		//     payAmt = payAmt * 90 / 100;
		// }
		LOGGER.debug("calcR30003 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 재해입원특약 (R40002) 지급액 계산 - CI/중대질병 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR40002_CI(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"03".equals(claimTypeCd)) {
			return 0L;
		}
		if (!isAccident(claim)) {
			reasons.add("재해입원특약 : 질병/재해 구분 불일치");
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("재해입원특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 입원 : (입원일수 - 1일) x 일당(가입금액). 1회 입원 365일 한도
		int days = CmmUtil.toInt(claim.getHospitalDays());
		Integer limitDays = Integer.valueOf(365);
		Integer usedDays = claimPayMapper.selectUsedHospitalDays(cont.getContNo(), rider.getRiderCd());
		if (usedDays == limitDays) { 
			reasons.add("입원 보장일수 한도 소진 (365일)");
			return 0L;
		}
		int payDays = Math.max(0, Math.min(days, 365) - 1);
		long payAmt = riderSa * payDays;
		// 2016.09.12 최동욱 CSR-2016-0602 : 지급 한도 체크 추가
		if (payAmt > riderSa * 2) {
			payAmt = riderSa * 2;
			reasons.add("특약 지급한도 적용");
		}
		LOGGER.debug("calcR40002 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 중환자실입원특약 (R40003) 지급액 계산 - CI/중대질병 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR40003_CI(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"03".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("중환자실입원특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 입원 : (입원일수 - 3일) x 일당(가입금액). 1회 입원 180일 한도
		int days = CmmUtil.toInt(claim.getHospitalDays());
		Integer limitDays = Integer.valueOf(180);
		Integer usedDays = claimPayMapper.selectUsedHospitalDays(cont.getContNo(), rider.getRiderCd());
		if (usedDays == limitDays) { 
			reasons.add("입원 보장일수 한도 소진 (180일)");
			return 0L;
		}
		int payDays = Math.max(0, Math.min(days, 180) - 3);
		long payAmt = riderSa * payDays;
		LOGGER.debug("calcR40003 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 질병수술특약 (R50001) 지급액 계산 - CI/중대질병 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR50001_CI(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"04".equals(claimTypeCd)) {
			return 0L;
		}
		if (isAccident(claim)) {
			reasons.add("질병수술특약 : 질병/재해 구분 불일치");
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("질병수술특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 수술 : 수술분류(1~5종) 별 가입금액 x 지급률
		String surgeryCd = CmmUtil.nvl(claim.getSurgeryCd());
		if (surgeryCd.length() == 0) {
			reasons.add("수술코드 없음");
			return 0L;
		}
		int kind = CmmUtil.toInt(surgeryCd.substring(0, 1));
		int[] rates = { 0, 20, 40, 60, 100, 300 };
		if (kind < 1 || kind > 5) {
			reasons.add("수술분류 오류 : " + surgeryCd);
			return 0L;
		}
		long payAmt = riderSa * rates[kind] / 100;
		// 2021.10.10 서준호 CSR-2021-0286 : 지급 한도 체크 추가
		if (payAmt > riderSa * 2) {
			payAmt = riderSa * 2;
			reasons.add("특약 지급한도 적용");
		}
		LOGGER.debug("calcR50001 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 재해수술특약 (R50002) 지급액 계산 - CI/중대질병 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR50002_CI(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"04".equals(claimTypeCd)) {
			return 0L;
		}
		if (!isAccident(claim)) {
			reasons.add("재해수술특약 : 질병/재해 구분 불일치");
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("재해수술특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 수술 : 수술분류(1~5종) 별 가입금액 x 지급률
		String surgeryCd = CmmUtil.nvl(claim.getSurgeryCd());
		if (surgeryCd.length() == 0) {
			reasons.add("수술코드 없음");
			return 0L;
		}
		int kind = CmmUtil.toInt(surgeryCd.substring(0, 1));
		int[] rates = { 0, 10, 20, 50, 100, 200 };
		if (kind < 1 || kind > 5) {
			reasons.add("수술분류 오류 : " + surgeryCd);
			return 0L;
		}
		long payAmt = riderSa * rates[kind] / 100;
		// 2022.08.08 임재현 CSR-2022-0252 : 지급 한도 체크 추가
		if (payAmt > riderSa * 3) {
			payAmt = riderSa * 3;
			reasons.add("특약 지급한도 적용");
		}
		// 2021.01.17 최동욱 CSR-2021-0509 구 로직 주석
		// if (CmmUtil.toInt(claim.getHospitalDays()) > 30) {
		//     payAmt = payAmt * 90 / 100;
		// }
		LOGGER.debug("calcR50002 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 암진단특약 (R60001) 지급액 계산 - CI/중대질병 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR60001_CI(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"02".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("암진단특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 진단 : 진단코드 C* 최초 1회 가입금액
		String diagCd = CmmUtil.nvl(claim.getDiagCd()).toUpperCase();
		if (!diagCd.startsWith("C")) {
			reasons.add("암진단특약 대상 진단코드 아님 : " + diagCd);
			return 0L;
		}
		List<Map<String, Object>> paid = claimPayMapper.selectPaidList(cont.getContNo(), rider.getRiderCd());
		if (!paid.isEmpty()) {
			reasons.add("암진단특약 기지급 (최초 1회 한정)");
			return 0L;
		}
		long payAmt = riderSa;
		// 소액암(갑상선암 C73, 기타피부암 C44, 제자리암 D0*)은 가입금액의 10~20%
		if (diagCd.startsWith("C73") || diagCd.startsWith("C44")) {
			payAmt = riderSa * 20 / 100;
			reasons.add("소액암 20% 지급");
		}
		// 2023.10.26 강민호 CSR-2023-0182 구 로직 주석
		// if (CmmUtil.toInt(claim.getHospitalDays()) > 30) {
		//     payAmt = payAmt * 90 / 100;
		// }
		LOGGER.debug("calcR60001 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 뇌출혈진단특약 (R60002) 지급액 계산 - CI/중대질병 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR60002_CI(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"02".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("뇌출혈진단특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 진단 : 진단코드 I6* 최초 1회 가입금액
		String diagCd = CmmUtil.nvl(claim.getDiagCd()).toUpperCase();
		if (!diagCd.startsWith("I6")) {
			reasons.add("뇌출혈진단특약 대상 진단코드 아님 : " + diagCd);
			return 0L;
		}
		List<Map<String, Object>> paid = claimPayMapper.selectPaidList(cont.getContNo(), rider.getRiderCd());
		if (!paid.isEmpty()) {
			reasons.add("뇌출혈진단특약 기지급 (최초 1회 한정)");
			return 0L;
		}
		long payAmt = riderSa;
		// 2021.10.21 권혁진 CSR-2021-0394 구 로직 주석
		// if (CmmUtil.toInt(claim.getHospitalDays()) > 30) {
		//     payAmt = payAmt * 90 / 100;
		// }
		LOGGER.debug("calcR60002 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 급성심근경색진단특약 (R60003) 지급액 계산 - CI/중대질병 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR60003_CI(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"02".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("급성심근경색진단특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 진단 : 진단코드 I21* 최초 1회 가입금액
		String diagCd = CmmUtil.nvl(claim.getDiagCd()).toUpperCase();
		if (!diagCd.startsWith("I21")) {
			reasons.add("급성심근경색진단특약 대상 진단코드 아님 : " + diagCd);
			return 0L;
		}
		List<Map<String, Object>> paid = claimPayMapper.selectPaidList(cont.getContNo(), rider.getRiderCd());
		if (!paid.isEmpty()) {
			reasons.add("급성심근경색진단특약 기지급 (최초 1회 한정)");
			return 0L;
		}
		long payAmt = riderSa;
		// 2018.04.18 신미경 CSR-2018-0426 : 지급 한도 체크 추가
		if (payAmt > riderSa * 1) {
			payAmt = riderSa * 1;
			reasons.add("특약 지급한도 적용");
		}
		LOGGER.debug("calcR60003 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 소액암진단특약 (R60004) 지급액 계산 - CI/중대질병 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR60004_CI(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"02".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("소액암진단특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 진단 : 진단코드 C73* 최초 1회 가입금액
		String diagCd = CmmUtil.nvl(claim.getDiagCd()).toUpperCase();
		if (!diagCd.startsWith("C73")) {
			reasons.add("소액암진단특약 대상 진단코드 아님 : " + diagCd);
			return 0L;
		}
		List<Map<String, Object>> paid = claimPayMapper.selectPaidList(cont.getContNo(), rider.getRiderCd());
		if (!paid.isEmpty()) {
			reasons.add("소액암진단특약 기지급 (최초 1회 한정)");
			return 0L;
		}
		long payAmt = riderSa;
		LOGGER.debug("calcR60004 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 당뇨진단특약 (R60005) 지급액 계산 - CI/중대질병 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR60005_CI(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"02".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("당뇨진단특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 진단 : 진단코드 E1* 최초 1회 가입금액
		String diagCd = CmmUtil.nvl(claim.getDiagCd()).toUpperCase();
		if (!diagCd.startsWith("E1")) {
			reasons.add("당뇨진단특약 대상 진단코드 아님 : " + diagCd);
			return 0L;
		}
		List<Map<String, Object>> paid = claimPayMapper.selectPaidList(cont.getContNo(), rider.getRiderCd());
		if (!paid.isEmpty()) {
			reasons.add("당뇨진단특약 기지급 (최초 1회 한정)");
			return 0L;
		}
		long payAmt = riderSa;
		// 2017.03.26 임재현 CSR-2017-0521 : 지급 한도 체크 추가
		if (payAmt > riderSa * 3) {
			payAmt = riderSa * 3;
			reasons.add("특약 지급한도 적용");
		}
		LOGGER.debug("calcR60005 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 실손입원특약 (R70001) 지급액 계산 - CI/중대질병 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR70001_CI(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"05".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("실손입원특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 실손 : 실손입원(R70001)은 입원, 실손통원(R70002)은 통원 청구만. calcMrAmount 에서 세대별 자기부담금 공제
		boolean inpatient = CmmUtil.toInt(claim.getHospitalDays()) > 0;
		if ("R70001".equals(rider.getRiderCd()) != inpatient) {
			return 0L;
		}
		long payAmt = calcMrAmount(cont, claim, riderSa, reasons);
		// 2016.09.22 이정민 CSR-2016-0504 구 로직 주석
		// if (CmmUtil.toInt(claim.getHospitalDays()) > 30) {
		//     payAmt = payAmt * 90 / 100;
		// }
		LOGGER.debug("calcR70001 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 재해사망특약 (R10001) 지급액 계산 - 실손의료비 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR10001_MR(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"01".equals(claimTypeCd)) {
			return 0L;
		}
		if (!isAccident(claim)) {
			reasons.add("재해사망특약 : 질병/재해 구분 불일치");
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("재해사망특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 사망 : 가입금액 전액. 재해사망은 재해 입증 필요 (조사)
		long payAmt = riderSa;
		if (!isAccident(claim)) {
			reasons.add("재해사망특약 : 질병사망 부지급");
			return 0L;
		}
		// 2018.05.09 정수진 CSR-2018-0744 : 지급 한도 체크 추가
		if (payAmt > riderSa * 3) {
			payAmt = riderSa * 3;
			reasons.add("특약 지급한도 적용");
		}
		LOGGER.debug("calcR10001 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 정기사망특약 (R10002) 지급액 계산 - 실손의료비 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR10002_MR(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"01".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("정기사망특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 사망 : 가입금액 전액. 재해사망은 재해 입증 필요 (조사)
		long payAmt = riderSa;
		// 2019.03.13 조은비 CSR-2019-0127 : 지급 한도 체크 추가
		if (payAmt > riderSa * 3) {
			payAmt = riderSa * 3;
			reasons.add("특약 지급한도 적용");
		}
		LOGGER.debug("calcR10002 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 가족생활자금특약 (R10003) 지급액 계산 - 실손의료비 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR10003_MR(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"01".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("가족생활자금특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 가족생활자금 : 가입금액의 1% 를 매월 10년간 (120회) 분할지급 - 1회차만 계산
		long payAmt = riderSa / 100;
		reasons.add("가족생활자금 분할지급 1회차 (총 120회)");
		// 2024.07.01 서준호 CSR-2024-0758 : 지급 한도 체크 추가
		if (payAmt > riderSa * 2) {
			payAmt = riderSa * 2;
			reasons.add("특약 지급한도 적용");
		}
		// 2019.07.10 임재현 CSR-2019-0469 구 로직 주석
		// if (CmmUtil.toInt(claim.getHospitalDays()) > 30) {
		//     payAmt = payAmt * 90 / 100;
		// }
		LOGGER.debug("calcR10003 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 질병사망특약 (R20001) 지급액 계산 - 실손의료비 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR20001_MR(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"01".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (isAccident(claim)) {
			reasons.add("질병사망특약 : 질병/재해 구분 불일치");
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("질병사망특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 질병 후유장해 : 장해지급률 x 가입금액 (장해율 80% 미만 부지급)
		// ※ 장해지급률은 청구 테이블에 컬럼이 없어 입원일수(HOSPITAL_DAYS) 컬럼에 담아 보낸다 (2016 임시, 화면 라벨만 변경)
		int disabilityRate = CmmUtil.toInt(claim.getHospitalDays());
		if (disabilityRate < 80) {
			reasons.add("장해지급률 80% 미만");
			return 0L;
		}
		long payAmt = riderSa * disabilityRate / 100;
		LOGGER.debug("calcR20001 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 재해상해특약 (R30001) 지급액 계산 - 실손의료비 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR30001_MR(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"01".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (!isAccident(claim)) {
			reasons.add("재해상해특약 : 질병/재해 구분 불일치");
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("재해상해특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 재해/교통재해 : 재해 입증 시 가입금액 (골절은 1회 100만원)
		if (!isAccident(claim)) {
			reasons.add("재해 아님 - 부지급");
			return 0L;
		}
		long payAmt = riderSa;
		if (CmmUtil.nvl(claim.getDiagCd()).startsWith("S") && riderSa > 1000000L) {
			payAmt = 1000000L;
		}
		// 2018.12.07 정수진 CSR-2018-0437 : 지급 한도 체크 추가
		if (payAmt > riderSa * 1) {
			payAmt = riderSa * 1;
			reasons.add("특약 지급한도 적용");
		}
		// 2018.06.09 황보람 CSR-2018-0823 구 로직 주석
		// if (CmmUtil.toInt(claim.getHospitalDays()) > 30) {
		//     payAmt = payAmt * 90 / 100;
		// }
		LOGGER.debug("calcR30001 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 재해골절진단특약 (R30002) 지급액 계산 - 실손의료비 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR30002_MR(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"01".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (!isAccident(claim)) {
			reasons.add("재해골절진단특약 : 질병/재해 구분 불일치");
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("재해골절진단특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 재해/교통재해 : 재해 입증 시 가입금액 (골절은 1회 50만원)
		if (!isAccident(claim)) {
			reasons.add("재해 아님 - 부지급");
			return 0L;
		}
		long payAmt = riderSa;
		if (CmmUtil.nvl(claim.getDiagCd()).startsWith("S") && riderSa > 500000L) {
			payAmt = 500000L;
		}
		LOGGER.debug("calcR30002 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 교통재해특약 (R30003) 지급액 계산 - 실손의료비 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR30003_MR(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"01".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("교통재해특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 재해/교통재해 : 재해 입증 시 가입금액 (골절은 1회 50만원)
		if (!isAccident(claim)) {
			reasons.add("재해 아님 - 부지급");
			return 0L;
		}
		long payAmt = riderSa;
		if (CmmUtil.nvl(claim.getDiagCd()).startsWith("S") && riderSa > 500000L) {
			payAmt = 500000L;
		}
		// 2023.09.20 신미경 CSR-2023-0587 : 지급 한도 체크 추가
		if (payAmt > riderSa * 3) {
			payAmt = riderSa * 3;
			reasons.add("특약 지급한도 적용");
		}
		// 2019.10.09 박지영 CSR-2019-0704 구 로직 주석
		// if (CmmUtil.toInt(claim.getHospitalDays()) > 30) {
		//     payAmt = payAmt * 90 / 100;
		// }
		LOGGER.debug("calcR30003 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 질병입원특약 (R40001) 지급액 계산 - 실손의료비 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR40001_MR(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"03".equals(claimTypeCd)) {
			return 0L;
		}
		if (isAccident(claim)) {
			reasons.add("질병입원특약 : 질병/재해 구분 불일치");
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("질병입원특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 입원 : (입원일수 - 3일) x 일당(가입금액). 1회 입원 180일 한도
		int days = CmmUtil.toInt(claim.getHospitalDays());
		Integer limitDays = Integer.valueOf(180);
		Integer usedDays = claimPayMapper.selectUsedHospitalDays(cont.getContNo(), rider.getRiderCd());
		if (usedDays == limitDays) {
			reasons.add("입원 보장일수 한도 소진 (180일)");
			return 0L;
		}
		int payDays = Math.max(0, Math.min(days, 180) - 3);
		long payAmt = riderSa * payDays;
		// 2019.08.17 한승우 CSR-2019-0212 구 로직 주석
		// if (CmmUtil.toInt(claim.getHospitalDays()) > 30) {
		//     payAmt = payAmt * 90 / 100;
		// }
		LOGGER.debug("calcR40001 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 재해입원특약 (R40002) 지급액 계산 - 실손의료비 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR40002_MR(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"03".equals(claimTypeCd)) {
			return 0L;
		}
		if (!isAccident(claim)) {
			reasons.add("재해입원특약 : 질병/재해 구분 불일치");
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("재해입원특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 입원 : (입원일수 - 1일) x 일당(가입금액). 1회 입원 365일 한도
		int days = CmmUtil.toInt(claim.getHospitalDays());
		Integer limitDays = Integer.valueOf(365);
		Integer usedDays = claimPayMapper.selectUsedHospitalDays(cont.getContNo(), rider.getRiderCd());
		if (usedDays == limitDays) { 
			reasons.add("입원 보장일수 한도 소진 (365일)");
			return 0L;
		}
		int payDays = Math.max(0, Math.min(days, 365) - 1);
		long payAmt = riderSa * payDays;
		LOGGER.debug("calcR40002 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 암수술특약 (R50003) 지급액 계산 - 실손의료비 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR50003_MR(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"04".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("암수술특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 수술 : 수술분류(1~5종) 별 가입금액 x 지급률
		String surgeryCd = CmmUtil.nvl(claim.getSurgeryCd());
		if (surgeryCd.length() == 0) {
			reasons.add("수술코드 없음");
			return 0L;
		}
		int kind = CmmUtil.toInt(surgeryCd.substring(0, 1));
		int[] rates = { 0, 10, 20, 50, 100, 200 };
		if (kind < 1 || kind > 5) {
			reasons.add("수술분류 오류 : " + surgeryCd);
			return 0L;
		}
		long payAmt = riderSa * rates[kind] / 100;
		LOGGER.debug("calcR50003 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 암진단특약 (R60001) 지급액 계산 - 실손의료비 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR60001_MR(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"02".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("암진단특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 진단 : 진단코드 C* 최초 1회 가입금액
		String diagCd = CmmUtil.nvl(claim.getDiagCd()).toUpperCase();
		if (!diagCd.startsWith("C")) {
			reasons.add("암진단특약 대상 진단코드 아님 : " + diagCd);
			return 0L;
		}
		List<Map<String, Object>> paid = claimPayMapper.selectPaidList(cont.getContNo(), rider.getRiderCd());
		if (!paid.isEmpty()) {
			reasons.add("암진단특약 기지급 (최초 1회 한정)");
			return 0L;
		}
		long payAmt = riderSa;
		// 소액암(갑상선암 C73, 기타피부암 C44, 제자리암 D0*)은 가입금액의 10~20%
		if (diagCd.startsWith("C73") || diagCd.startsWith("C44")) {
			payAmt = riderSa * 20 / 100;
			reasons.add("소액암 20% 지급");
		}
		// 2021.11.13 한승우 CSR-2021-0175 : 지급 한도 체크 추가
		if (payAmt > riderSa * 1) {
			payAmt = riderSa * 1;
			reasons.add("특약 지급한도 적용");
		}
		LOGGER.debug("calcR60001 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 뇌출혈진단특약 (R60002) 지급액 계산 - 실손의료비 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR60002_MR(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"02".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("뇌출혈진단특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 진단 : 진단코드 I6* 최초 1회 가입금액
		String diagCd = CmmUtil.nvl(claim.getDiagCd()).toUpperCase();
		if (!diagCd.startsWith("I6")) {
			reasons.add("뇌출혈진단특약 대상 진단코드 아님 : " + diagCd);
			return 0L;
		}
		List<Map<String, Object>> paid = claimPayMapper.selectPaidList(cont.getContNo(), rider.getRiderCd());
		if (!paid.isEmpty()) {
			reasons.add("뇌출혈진단특약 기지급 (최초 1회 한정)");
			return 0L;
		}
		long payAmt = riderSa;
		LOGGER.debug("calcR60002 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 소액암진단특약 (R60004) 지급액 계산 - 실손의료비 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR60004_MR(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"02".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("소액암진단특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 진단 : 진단코드 C73* 최초 1회 가입금액
		String diagCd = CmmUtil.nvl(claim.getDiagCd()).toUpperCase();
		if (!diagCd.startsWith("C73")) {
			reasons.add("소액암진단특약 대상 진단코드 아님 : " + diagCd);
			return 0L;
		}
		List<Map<String, Object>> paid = claimPayMapper.selectPaidList(cont.getContNo(), rider.getRiderCd());
		if (!paid.isEmpty()) {
			reasons.add("소액암진단특약 기지급 (최초 1회 한정)");
			return 0L;
		}
		long payAmt = riderSa;
		LOGGER.debug("calcR60004 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 당뇨진단특약 (R60005) 지급액 계산 - 실손의료비 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR60005_MR(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"02".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("당뇨진단특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 진단 : 진단코드 E1* 최초 1회 가입금액
		String diagCd = CmmUtil.nvl(claim.getDiagCd()).toUpperCase();
		if (!diagCd.startsWith("E1")) {
			reasons.add("당뇨진단특약 대상 진단코드 아님 : " + diagCd);
			return 0L;
		}
		List<Map<String, Object>> paid = claimPayMapper.selectPaidList(cont.getContNo(), rider.getRiderCd());
		if (!paid.isEmpty()) {
			reasons.add("당뇨진단특약 기지급 (최초 1회 한정)");
			return 0L;
		}
		long payAmt = riderSa;
		// 2022.11.10 정수진 CSR-2022-0576 : 지급 한도 체크 추가
		if (payAmt > riderSa * 3) {
			payAmt = riderSa * 3;
			reasons.add("특약 지급한도 적용");
		}
		// 2019.04.21 장혜린 CSR-2019-0247 구 로직 주석
		// if (CmmUtil.toInt(claim.getHospitalDays()) > 30) {
		//     payAmt = payAmt * 90 / 100;
		// }
		LOGGER.debug("calcR60005 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 실손입원특약 (R70001) 지급액 계산 - 실손의료비 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR70001_MR(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"05".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("실손입원특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 실손 : 실손입원(R70001)은 입원, 실손통원(R70002)은 통원 청구만. calcMrAmount 에서 세대별 자기부담금 공제
		boolean inpatient = CmmUtil.toInt(claim.getHospitalDays()) > 0;
		if ("R70001".equals(rider.getRiderCd()) != inpatient) {
			return 0L;
		}
		long payAmt = calcMrAmount(cont, claim, riderSa, reasons);
		LOGGER.debug("calcR70001 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 재해사망특약 (R10001) 지급액 계산 - 어린이 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR10001_CH(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"01".equals(claimTypeCd)) {
			return 0L;
		}
		if (!isAccident(claim)) {
			reasons.add("재해사망특약 : 질병/재해 구분 불일치");
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("재해사망특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 사망 : 가입금액 전액. 재해사망은 재해 입증 필요 (조사)
		long payAmt = riderSa;
		if (!isAccident(claim)) {
			reasons.add("재해사망특약 : 질병사망 부지급");
			return 0L;
		}
		// 2017.01.10 조은비 CSR-2017-0238 : 지급 한도 체크 추가
		if (payAmt > riderSa * 3) {
			payAmt = riderSa * 3;
			reasons.add("특약 지급한도 적용");
		}
		LOGGER.debug("calcR10001 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 정기사망특약 (R10002) 지급액 계산 - 어린이 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR10002_CH(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"01".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("정기사망특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 사망 : 가입금액 전액. 재해사망은 재해 입증 필요 (조사)
		long payAmt = riderSa;
		LOGGER.debug("calcR10002 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 가족생활자금특약 (R10003) 지급액 계산 - 어린이 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR10003_CH(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"01".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("가족생활자금특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 가족생활자금 : 가입금액의 1% 를 매월 10년간 (120회) 분할지급 - 1회차만 계산
		long payAmt = riderSa / 100;
		reasons.add("가족생활자금 분할지급 1회차 (총 120회)");
		// 2019.11.26 오지은 CSR-2019-0882 구 로직 주석
		// if (CmmUtil.toInt(claim.getHospitalDays()) > 30) {
		//     payAmt = payAmt * 90 / 100;
		// }
		LOGGER.debug("calcR10003 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 질병사망특약 (R20001) 지급액 계산 - 어린이 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR20001_CH(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"01".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (isAccident(claim)) {
			reasons.add("질병사망특약 : 질병/재해 구분 불일치");
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("질병사망특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 질병 후유장해 : 장해지급률 x 가입금액 (장해율 3% 미만 부지급)
		// ※ 장해지급률은 청구 테이블에 컬럼이 없어 입원일수(HOSPITAL_DAYS) 컬럼에 담아 보낸다 (2016 임시, 화면 라벨만 변경)
		int disabilityRate = CmmUtil.toInt(claim.getHospitalDays());
		if (disabilityRate < 3) {
			reasons.add("장해지급률 3% 미만");
			return 0L;
		}
		long payAmt = riderSa * disabilityRate / 100;
		// 2017.10.18 서준호 CSR-2017-0462 구 로직 주석
		// if (CmmUtil.toInt(claim.getHospitalDays()) > 30) {
		//     payAmt = payAmt * 90 / 100;
		// }
		LOGGER.debug("calcR20001 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 질병후유장해특약 (R20002) 지급액 계산 - 어린이 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR20002_CH(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"01".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (isAccident(claim)) {
			reasons.add("질병후유장해특약 : 질병/재해 구분 불일치");
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("질병후유장해특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 질병 후유장해 : 장해지급률 x 가입금액 (장해율 80% 미만 부지급)
		// ※ 장해지급률은 청구 테이블에 컬럼이 없어 입원일수(HOSPITAL_DAYS) 컬럼에 담아 보낸다 (2016 임시, 화면 라벨만 변경)
		int disabilityRate = CmmUtil.toInt(claim.getHospitalDays());
		if (disabilityRate < 80) {
			reasons.add("장해지급률 80% 미만");
			return 0L;
		}
		long payAmt = riderSa * disabilityRate / 100;
		// 2018.12.06 임재현 CSR-2018-0644 : 지급 한도 체크 추가
		if (payAmt > riderSa * 1) {
			payAmt = riderSa * 1;
			reasons.add("특약 지급한도 적용");
		}
		LOGGER.debug("calcR20002 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 교통재해특약 (R30003) 지급액 계산 - 어린이 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR30003_CH(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"01".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("교통재해특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 재해/교통재해 : 재해 입증 시 가입금액 (골절은 1회 30만원)
		if (!isAccident(claim)) {
			reasons.add("재해 아님 - 부지급");
			return 0L;
		}
		long payAmt = riderSa;
		if (CmmUtil.nvl(claim.getDiagCd()).startsWith("S") && riderSa > 300000L) {
			payAmt = 300000L;
		}
		// 2021.12.03 신미경 CSR-2021-0734 : 지급 한도 체크 추가
		if (payAmt > riderSa * 2) {
			payAmt = riderSa * 2;
			reasons.add("특약 지급한도 적용");
		}
		LOGGER.debug("calcR30003 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 질병입원특약 (R40001) 지급액 계산 - 어린이 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR40001_CH(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"03".equals(claimTypeCd)) {
			return 0L;
		}
		if (isAccident(claim)) {
			reasons.add("질병입원특약 : 질병/재해 구분 불일치");
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("질병입원특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 입원 : (입원일수 - 3일) x 일당(가입금액). 1회 입원 180일 한도
		int days = CmmUtil.toInt(claim.getHospitalDays());
		Integer limitDays = Integer.valueOf(180);
		Integer usedDays = claimPayMapper.selectUsedHospitalDays(cont.getContNo(), rider.getRiderCd());
		if (usedDays == limitDays) {
			reasons.add("입원 보장일수 한도 소진 (180일)");
			return 0L;
		}
		int payDays = Math.max(0, Math.min(days, 180) - 3);
		long payAmt = riderSa * payDays;
		LOGGER.debug("calcR40001 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 질병수술특약 (R50001) 지급액 계산 - 어린이 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR50001_CH(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"04".equals(claimTypeCd)) {
			return 0L;
		}
		if (isAccident(claim)) {
			reasons.add("질병수술특약 : 질병/재해 구분 불일치");
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("질병수술특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 수술 : 수술분류(1~5종) 별 가입금액 x 지급률
		String surgeryCd = CmmUtil.nvl(claim.getSurgeryCd());
		if (surgeryCd.length() == 0) {
			reasons.add("수술코드 없음");
			return 0L;
		}
		int kind = CmmUtil.toInt(surgeryCd.substring(0, 1));
		int[] rates = { 0, 10, 20, 50, 100, 200 };
		if (kind < 1 || kind > 5) {
			reasons.add("수술분류 오류 : " + surgeryCd);
			return 0L;
		}
		long payAmt = riderSa * rates[kind] / 100;
		// 2016.12.07 정수진 CSR-2016-0715 구 로직 주석
		// if (CmmUtil.toInt(claim.getHospitalDays()) > 30) {
		//     payAmt = payAmt * 90 / 100;
		// }
		LOGGER.debug("calcR50001 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 재해수술특약 (R50002) 지급액 계산 - 어린이 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR50002_CH(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"04".equals(claimTypeCd)) {
			return 0L;
		}
		if (!isAccident(claim)) {
			reasons.add("재해수술특약 : 질병/재해 구분 불일치");
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("재해수술특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 수술 : 수술분류(1~5종) 별 가입금액 x 지급률
		String surgeryCd = CmmUtil.nvl(claim.getSurgeryCd());
		if (surgeryCd.length() == 0) {
			reasons.add("수술코드 없음");
			return 0L;
		}
		int kind = CmmUtil.toInt(surgeryCd.substring(0, 1));
		int[] rates = { 0, 20, 40, 60, 100, 300 };
		if (kind < 1 || kind > 5) {
			reasons.add("수술분류 오류 : " + surgeryCd);
			return 0L;
		}
		long payAmt = riderSa * rates[kind] / 100;
		// 2018.03.16 정수진 CSR-2018-0607 : 지급 한도 체크 추가
		if (payAmt > riderSa * 3) {
			payAmt = riderSa * 3;
			reasons.add("특약 지급한도 적용");
		}
		// 2020.04.25 오지은 CSR-2020-0609 구 로직 주석
		// if (CmmUtil.toInt(claim.getHospitalDays()) > 30) {
		//     payAmt = payAmt * 90 / 100;
		// }
		LOGGER.debug("calcR50002 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 암수술특약 (R50003) 지급액 계산 - 어린이 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR50003_CH(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"04".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("암수술특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 수술 : 수술분류(1~5종) 별 가입금액 x 지급률
		String surgeryCd = CmmUtil.nvl(claim.getSurgeryCd());
		if (surgeryCd.length() == 0) {
			reasons.add("수술코드 없음");
			return 0L;
		}
		int kind = CmmUtil.toInt(surgeryCd.substring(0, 1));
		int[] rates = { 0, 10, 20, 50, 100, 200 };
		if (kind < 1 || kind > 5) {
			reasons.add("수술분류 오류 : " + surgeryCd);
			return 0L;
		}
		long payAmt = riderSa * rates[kind] / 100;
		// 2022.08.17 이정민 CSR-2022-0387 구 로직 주석
		// if (CmmUtil.toInt(claim.getHospitalDays()) > 30) {
		//     payAmt = payAmt * 90 / 100;
		// }
		LOGGER.debug("calcR50003 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 암진단특약 (R60001) 지급액 계산 - 어린이 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR60001_CH(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"02".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("암진단특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 진단 : 진단코드 C* 최초 1회 가입금액
		String diagCd = CmmUtil.nvl(claim.getDiagCd()).toUpperCase();
		if (!diagCd.startsWith("C")) {
			reasons.add("암진단특약 대상 진단코드 아님 : " + diagCd);
			return 0L;
		}
		List<Map<String, Object>> paid = claimPayMapper.selectPaidList(cont.getContNo(), rider.getRiderCd());
		if (!paid.isEmpty()) {
			reasons.add("암진단특약 기지급 (최초 1회 한정)");
			return 0L;
		}
		long payAmt = riderSa;
		// 소액암(갑상선암 C73, 기타피부암 C44, 제자리암 D0*)은 가입금액의 10~20%
		if (diagCd.startsWith("C73") || diagCd.startsWith("C44")) {
			payAmt = riderSa * 20 / 100;
			reasons.add("소액암 20% 지급");
		}
		LOGGER.debug("calcR60001 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 뇌출혈진단특약 (R60002) 지급액 계산 - 어린이 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR60002_CH(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"02".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("뇌출혈진단특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 진단 : 진단코드 I6* 최초 1회 가입금액
		String diagCd = CmmUtil.nvl(claim.getDiagCd()).toUpperCase();
		if (!diagCd.startsWith("I6")) {
			reasons.add("뇌출혈진단특약 대상 진단코드 아님 : " + diagCd);
			return 0L;
		}
		List<Map<String, Object>> paid = claimPayMapper.selectPaidList(cont.getContNo(), rider.getRiderCd());
		if (!paid.isEmpty()) {
			reasons.add("뇌출혈진단특약 기지급 (최초 1회 한정)");
			return 0L;
		}
		long payAmt = riderSa;
		// 2023.01.09 신미경 CSR-2023-0103 : 지급 한도 체크 추가
		if (payAmt > riderSa * 2) {
			payAmt = riderSa * 2;
			reasons.add("특약 지급한도 적용");
		}
		// 2020.05.06 오지은 CSR-2020-0285 구 로직 주석
		// if (CmmUtil.toInt(claim.getHospitalDays()) > 30) {
		//     payAmt = payAmt * 90 / 100;
		// }
		LOGGER.debug("calcR60002 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 급성심근경색진단특약 (R60003) 지급액 계산 - 어린이 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR60003_CH(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"02".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("급성심근경색진단특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 진단 : 진단코드 I21* 최초 1회 가입금액
		String diagCd = CmmUtil.nvl(claim.getDiagCd()).toUpperCase();
		if (!diagCd.startsWith("I21")) {
			reasons.add("급성심근경색진단특약 대상 진단코드 아님 : " + diagCd);
			return 0L;
		}
		List<Map<String, Object>> paid = claimPayMapper.selectPaidList(cont.getContNo(), rider.getRiderCd());
		if (!paid.isEmpty()) {
			reasons.add("급성심근경색진단특약 기지급 (최초 1회 한정)");
			return 0L;
		}
		long payAmt = riderSa;
		LOGGER.debug("calcR60003 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 소액암진단특약 (R60004) 지급액 계산 - 어린이 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR60004_CH(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"02".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("소액암진단특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 진단 : 진단코드 C73* 최초 1회 가입금액
		String diagCd = CmmUtil.nvl(claim.getDiagCd()).toUpperCase();
		if (!diagCd.startsWith("C73")) {
			reasons.add("소액암진단특약 대상 진단코드 아님 : " + diagCd);
			return 0L;
		}
		List<Map<String, Object>> paid = claimPayMapper.selectPaidList(cont.getContNo(), rider.getRiderCd());
		if (!paid.isEmpty()) {
			reasons.add("소액암진단특약 기지급 (최초 1회 한정)");
			return 0L;
		}
		long payAmt = riderSa;
		// 2016.04.20 윤태식 CSR-2016-0188 : 지급 한도 체크 추가
		if (payAmt > riderSa * 3) {
			payAmt = riderSa * 3;
			reasons.add("특약 지급한도 적용");
		}
		LOGGER.debug("calcR60004 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 당뇨진단특약 (R60005) 지급액 계산 - 어린이 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR60005_CH(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"02".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("당뇨진단특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 진단 : 진단코드 E1* 최초 1회 가입금액
		String diagCd = CmmUtil.nvl(claim.getDiagCd()).toUpperCase();
		if (!diagCd.startsWith("E1")) {
			reasons.add("당뇨진단특약 대상 진단코드 아님 : " + diagCd);
			return 0L;
		}
		List<Map<String, Object>> paid = claimPayMapper.selectPaidList(cont.getContNo(), rider.getRiderCd());
		if (!paid.isEmpty()) {
			reasons.add("당뇨진단특약 기지급 (최초 1회 한정)");
			return 0L;
		}
		long payAmt = riderSa;
		// 2024.08.06 정수진 CSR-2024-0462 : 지급 한도 체크 추가
		if (payAmt > riderSa * 1) {
			payAmt = riderSa * 1;
			reasons.add("특약 지급한도 적용");
		}
		LOGGER.debug("calcR60005 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 실손통원특약 (R70002) 지급액 계산 - 어린이 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR70002_CH(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"05".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("실손통원특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 실손 : 실손입원(R70001)은 입원, 실손통원(R70002)은 통원 청구만. calcMrAmount 에서 세대별 자기부담금 공제
		boolean inpatient = CmmUtil.toInt(claim.getHospitalDays()) > 0;
		if ("R70001".equals(rider.getRiderCd()) != inpatient) {
			return 0L;
		}
		long payAmt = calcMrAmount(cont, claim, riderSa, reasons);
		// 2022.02.16 조은비 CSR-2022-0208 : 지급 한도 체크 추가
		if (payAmt > riderSa * 2) {
			payAmt = riderSa * 2;
			reasons.add("특약 지급한도 적용");
		}
		LOGGER.debug("calcR70002 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 재해사망특약 (R10001) 지급액 계산 - 종신 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR10001_WL(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"01".equals(claimTypeCd)) {
			return 0L;
		}
		if (!isAccident(claim)) {
			reasons.add("재해사망특약 : 질병/재해 구분 불일치");
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("재해사망특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 사망 : 가입금액 전액. 재해사망은 재해 입증 필요 (조사)
		long payAmt = riderSa;
		if (!isAccident(claim)) {
			reasons.add("재해사망특약 : 질병사망 부지급");
			return 0L;
		}
		// 2022.07.05 정수진 CSR-2022-0522 구 로직 주석
		// if (CmmUtil.toInt(claim.getHospitalDays()) > 30) {
		//     payAmt = payAmt * 90 / 100;
		// }
		LOGGER.debug("calcR10001 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 정기사망특약 (R10002) 지급액 계산 - 종신 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR10002_WL(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"01".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("정기사망특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 사망 : 가입금액 전액. 재해사망은 재해 입증 필요 (조사)
		long payAmt = riderSa;
		// 2021.05.04 박지영 CSR-2021-0172 구 로직 주석
		// if (CmmUtil.toInt(claim.getHospitalDays()) > 30) {
		//     payAmt = payAmt * 90 / 100;
		// }
		LOGGER.debug("calcR10002 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 가족생활자금특약 (R10003) 지급액 계산 - 종신 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR10003_WL(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"01".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("가족생활자금특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 가족생활자금 : 가입금액의 1% 를 매월 10년간 (120회) 분할지급 - 1회차만 계산
		long payAmt = riderSa / 100;
		reasons.add("가족생활자금 분할지급 1회차 (총 120회)");
		// 2024.04.21 황보람 CSR-2024-0327 : 지급 한도 체크 추가
		if (payAmt > riderSa * 1) {
			payAmt = riderSa * 1;
			reasons.add("특약 지급한도 적용");
		}
		// 2016.09.07 조은비 CSR-2016-0609 구 로직 주석
		// if (CmmUtil.toInt(claim.getHospitalDays()) > 30) {
		//     payAmt = payAmt * 90 / 100;
		// }
		LOGGER.debug("calcR10003 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 질병사망특약 (R20001) 지급액 계산 - 종신 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR20001_WL(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"01".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (isAccident(claim)) {
			reasons.add("질병사망특약 : 질병/재해 구분 불일치");
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("질병사망특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 질병 후유장해 : 장해지급률 x 가입금액 (장해율 50% 미만 부지급)
		// ※ 장해지급률은 청구 테이블에 컬럼이 없어 입원일수(HOSPITAL_DAYS) 컬럼에 담아 보낸다 (2016 임시, 화면 라벨만 변경)
		int disabilityRate = CmmUtil.toInt(claim.getHospitalDays());
		if (disabilityRate < 50) {
			reasons.add("장해지급률 50% 미만");
			return 0L;
		}
		long payAmt = riderSa * disabilityRate / 100;
		// 2022.10.07 오지은 CSR-2022-0206 : 지급 한도 체크 추가
		if (payAmt > riderSa * 2) {
			payAmt = riderSa * 2;
			reasons.add("특약 지급한도 적용");
		}
		LOGGER.debug("calcR20001 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 질병후유장해특약 (R20002) 지급액 계산 - 종신 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR20002_WL(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"01".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (isAccident(claim)) {
			reasons.add("질병후유장해특약 : 질병/재해 구분 불일치");
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("질병후유장해특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 질병 후유장해 : 장해지급률 x 가입금액 (장해율 80% 미만 부지급)
		// ※ 장해지급률은 청구 테이블에 컬럼이 없어 입원일수(HOSPITAL_DAYS) 컬럼에 담아 보낸다 (2016 임시, 화면 라벨만 변경)
		int disabilityRate = CmmUtil.toInt(claim.getHospitalDays());
		if (disabilityRate < 80) {
			reasons.add("장해지급률 80% 미만");
			return 0L;
		}
		long payAmt = riderSa * disabilityRate / 100;
		LOGGER.debug("calcR20002 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 재해상해특약 (R30001) 지급액 계산 - 종신 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR30001_WL(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"01".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (!isAccident(claim)) {
			reasons.add("재해상해특약 : 질병/재해 구분 불일치");
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("재해상해특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 재해/교통재해 : 재해 입증 시 가입금액 (골절은 1회 50만원)
		if (!isAccident(claim)) {
			reasons.add("재해 아님 - 부지급");
			return 0L;
		}
		long payAmt = riderSa;
		if (CmmUtil.nvl(claim.getDiagCd()).startsWith("S") && riderSa > 500000L) {
			payAmt = 500000L;
		}
		LOGGER.debug("calcR30001 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 재해골절진단특약 (R30002) 지급액 계산 - 종신 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR30002_WL(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"01".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (!isAccident(claim)) {
			reasons.add("재해골절진단특약 : 질병/재해 구분 불일치");
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("재해골절진단특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 재해/교통재해 : 재해 입증 시 가입금액 (골절은 1회 30만원)
		if (!isAccident(claim)) {
			reasons.add("재해 아님 - 부지급");
			return 0L;
		}
		long payAmt = riderSa;
		if (CmmUtil.nvl(claim.getDiagCd()).startsWith("S") && riderSa > 300000L) {
			payAmt = 300000L;
		}
		// 2024.03.27 서준호 CSR-2024-0069 : 지급 한도 체크 추가
		if (payAmt > riderSa * 1) {
			payAmt = riderSa * 1;
			reasons.add("특약 지급한도 적용");
		}
		LOGGER.debug("calcR30002 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 교통재해특약 (R30003) 지급액 계산 - 종신 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR30003_WL(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"01".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("교통재해특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 재해/교통재해 : 재해 입증 시 가입금액 (골절은 1회 50만원)
		if (!isAccident(claim)) {
			reasons.add("재해 아님 - 부지급");
			return 0L;
		}
		long payAmt = riderSa;
		if (CmmUtil.nvl(claim.getDiagCd()).startsWith("S") && riderSa > 500000L) {
			payAmt = 500000L;
		}
		LOGGER.debug("calcR30003 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 질병입원특약 (R40001) 지급액 계산 - 종신 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR40001_WL(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"03".equals(claimTypeCd)) {
			return 0L;
		}
		if (isAccident(claim)) {
			reasons.add("질병입원특약 : 질병/재해 구분 불일치");
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("질병입원특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 입원 : (입원일수 - 3일) x 일당(가입금액). 1회 입원 180일 한도
		int days = CmmUtil.toInt(claim.getHospitalDays());
		Integer limitDays = Integer.valueOf(180);
		Integer usedDays = claimPayMapper.selectUsedHospitalDays(cont.getContNo(), rider.getRiderCd());
		if (usedDays == limitDays) {
			reasons.add("입원 보장일수 한도 소진 (180일)");
			return 0L;
		}
		int payDays = Math.max(0, Math.min(days, 180) - 3);
		long payAmt = riderSa * payDays;
		LOGGER.debug("calcR40001 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 재해입원특약 (R40002) 지급액 계산 - 종신 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR40002_WL(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"03".equals(claimTypeCd)) {
			return 0L;
		}
		if (!isAccident(claim)) {
			reasons.add("재해입원특약 : 질병/재해 구분 불일치");
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("재해입원특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 입원 : (입원일수 - 3일) x 일당(가입금액). 1회 입원 120일 한도
		int days = CmmUtil.toInt(claim.getHospitalDays());
		Integer limitDays = Integer.valueOf(120);
		Integer usedDays = claimPayMapper.selectUsedHospitalDays(cont.getContNo(), rider.getRiderCd());
		if (usedDays == limitDays) { 
			reasons.add("입원 보장일수 한도 소진 (120일)");
			return 0L;
		}
		int payDays = Math.max(0, Math.min(days, 120) - 3);
		long payAmt = riderSa * payDays;
		// 2022.08.10 정수진 CSR-2022-0354 구 로직 주석
		// if (CmmUtil.toInt(claim.getHospitalDays()) > 30) {
		//     payAmt = payAmt * 90 / 100;
		// }
		LOGGER.debug("calcR40002 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 중환자실입원특약 (R40003) 지급액 계산 - 종신 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR40003_WL(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"03".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("중환자실입원특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 입원 : (입원일수 - 3일) x 일당(가입금액). 1회 입원 365일 한도
		int days = CmmUtil.toInt(claim.getHospitalDays());
		Integer limitDays = Integer.valueOf(365);
		Integer usedDays = claimPayMapper.selectUsedHospitalDays(cont.getContNo(), rider.getRiderCd());
		if (usedDays == limitDays) { 
			reasons.add("입원 보장일수 한도 소진 (365일)");
			return 0L;
		}
		int payDays = Math.max(0, Math.min(days, 365) - 3);
		long payAmt = riderSa * payDays;
		LOGGER.debug("calcR40003 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 질병수술특약 (R50001) 지급액 계산 - 종신 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR50001_WL(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"04".equals(claimTypeCd)) {
			return 0L;
		}
		if (isAccident(claim)) {
			reasons.add("질병수술특약 : 질병/재해 구분 불일치");
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("질병수술특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 수술 : 수술분류(1~5종) 별 가입금액 x 지급률
		String surgeryCd = CmmUtil.nvl(claim.getSurgeryCd());
		if (surgeryCd.length() == 0) {
			reasons.add("수술코드 없음");
			return 0L;
		}
		int kind = CmmUtil.toInt(surgeryCd.substring(0, 1));
		int[] rates = { 0, 10, 20, 50, 100, 200 };
		if (kind < 1 || kind > 5) {
			reasons.add("수술분류 오류 : " + surgeryCd);
			return 0L;
		}
		long payAmt = riderSa * rates[kind] / 100;
		// 2016.07.09 박지영 CSR-2016-0361 : 지급 한도 체크 추가
		if (payAmt > riderSa * 3) {
			payAmt = riderSa * 3;
			reasons.add("특약 지급한도 적용");
		}
		LOGGER.debug("calcR50001 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 재해수술특약 (R50002) 지급액 계산 - 종신 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR50002_WL(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"04".equals(claimTypeCd)) {
			return 0L;
		}
		if (!isAccident(claim)) {
			reasons.add("재해수술특약 : 질병/재해 구분 불일치");
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("재해수술특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 수술 : 수술분류(1~5종) 별 가입금액 x 지급률
		String surgeryCd = CmmUtil.nvl(claim.getSurgeryCd());
		if (surgeryCd.length() == 0) {
			reasons.add("수술코드 없음");
			return 0L;
		}
		int kind = CmmUtil.toInt(surgeryCd.substring(0, 1));
		int[] rates = { 0, 10, 30, 50, 100, 200 };
		if (kind < 1 || kind > 5) {
			reasons.add("수술분류 오류 : " + surgeryCd);
			return 0L;
		}
		long payAmt = riderSa * rates[kind] / 100;
		// 2022.08.13 최동욱 CSR-2022-0560 : 지급 한도 체크 추가
		if (payAmt > riderSa * 1) {
			payAmt = riderSa * 1;
			reasons.add("특약 지급한도 적용");
		}
		LOGGER.debug("calcR50002 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 암진단특약 (R60001) 지급액 계산 - 종신 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR60001_WL(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"02".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("암진단특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 진단 : 진단코드 C* 최초 1회 가입금액
		String diagCd = CmmUtil.nvl(claim.getDiagCd()).toUpperCase();
		if (!diagCd.startsWith("C")) {
			reasons.add("암진단특약 대상 진단코드 아님 : " + diagCd);
			return 0L;
		}
		List<Map<String, Object>> paid = claimPayMapper.selectPaidList(cont.getContNo(), rider.getRiderCd());
		if (!paid.isEmpty()) {
			reasons.add("암진단특약 기지급 (최초 1회 한정)");
			return 0L;
		}
		long payAmt = riderSa;
		// 소액암(갑상선암 C73, 기타피부암 C44, 제자리암 D0*)은 가입금액의 10~20%
		if (diagCd.startsWith("C73") || diagCd.startsWith("C44")) {
			payAmt = riderSa * 20 / 100;
			reasons.add("소액암 20% 지급");
		}
		// 2022.11.21 정수진 CSR-2022-0873 : 지급 한도 체크 추가
		if (payAmt > riderSa * 1) {
			payAmt = riderSa * 1;
			reasons.add("특약 지급한도 적용");
		}
		LOGGER.debug("calcR60001 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 뇌출혈진단특약 (R60002) 지급액 계산 - 종신 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR60002_WL(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"02".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("뇌출혈진단특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 진단 : 진단코드 I6* 최초 1회 가입금액
		String diagCd = CmmUtil.nvl(claim.getDiagCd()).toUpperCase();
		if (!diagCd.startsWith("I6")) {
			reasons.add("뇌출혈진단특약 대상 진단코드 아님 : " + diagCd);
			return 0L;
		}
		List<Map<String, Object>> paid = claimPayMapper.selectPaidList(cont.getContNo(), rider.getRiderCd());
		if (!paid.isEmpty()) {
			reasons.add("뇌출혈진단특약 기지급 (최초 1회 한정)");
			return 0L;
		}
		long payAmt = riderSa;
		// 2020.06.02 신미경 CSR-2020-0587 구 로직 주석
		// if (CmmUtil.toInt(claim.getHospitalDays()) > 30) {
		//     payAmt = payAmt * 90 / 100;
		// }
		LOGGER.debug("calcR60002 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 소액암진단특약 (R60004) 지급액 계산 - 종신 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR60004_WL(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"02".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("소액암진단특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 진단 : 진단코드 C73* 최초 1회 가입금액
		String diagCd = CmmUtil.nvl(claim.getDiagCd()).toUpperCase();
		if (!diagCd.startsWith("C73")) {
			reasons.add("소액암진단특약 대상 진단코드 아님 : " + diagCd);
			return 0L;
		}
		List<Map<String, Object>> paid = claimPayMapper.selectPaidList(cont.getContNo(), rider.getRiderCd());
		if (!paid.isEmpty()) {
			reasons.add("소액암진단특약 기지급 (최초 1회 한정)");
			return 0L;
		}
		long payAmt = riderSa;
		LOGGER.debug("calcR60004 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 당뇨진단특약 (R60005) 지급액 계산 - 종신 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR60005_WL(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"02".equals(claimTypeCd) && !"06".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("당뇨진단특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 진단 : 진단코드 E1* 최초 1회 가입금액
		String diagCd = CmmUtil.nvl(claim.getDiagCd()).toUpperCase();
		if (!diagCd.startsWith("E1")) {
			reasons.add("당뇨진단특약 대상 진단코드 아님 : " + diagCd);
			return 0L;
		}
		List<Map<String, Object>> paid = claimPayMapper.selectPaidList(cont.getContNo(), rider.getRiderCd());
		if (!paid.isEmpty()) {
			reasons.add("당뇨진단특약 기지급 (최초 1회 한정)");
			return 0L;
		}
		long payAmt = riderSa;
		// 2017.01.01 한승우 CSR-2017-0469 : 지급 한도 체크 추가
		if (payAmt > riderSa * 1) {
			payAmt = riderSa * 1;
			reasons.add("특약 지급한도 적용");
		}
		LOGGER.debug("calcR60005 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 실손입원특약 (R70001) 지급액 계산 - 종신 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR70001_WL(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"05".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("실손입원특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 실손 : 실손입원(R70001)은 입원, 실손통원(R70002)은 통원 청구만. calcMrAmount 에서 세대별 자기부담금 공제
		boolean inpatient = CmmUtil.toInt(claim.getHospitalDays()) > 0;
		if ("R70001".equals(rider.getRiderCd()) != inpatient) {
			return 0L;
		}
		long payAmt = calcMrAmount(cont, claim, riderSa, reasons);
		// 2018.02.27 장혜린 CSR-2018-0016 : 지급 한도 체크 추가
		if (payAmt > riderSa * 2) {
			payAmt = riderSa * 2;
			reasons.add("특약 지급한도 적용");
		}
		LOGGER.debug("calcR70001 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}


	/**
	 * 실손통원특약 (R70002) 지급액 계산 - 종신 상품 전용 (2018 분리, 미적용)
	 */
	private long calcR70002_WL(NbContractVO cont, PdProductVO product, NbRiderVO rider, ClClaimVO claim, List<String> reasons)
			throws Exception {
		String claimTypeCd = claim.getClaimTypeCd();
		long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
		if (!"05".equals(claimTypeCd)) {
			return 0L;
		}
		if (isExcluded(cont.getContNo(), rider.getRiderCd(), claim)) {
			reasons.add("실손통원특약 : 부담보 부위 - 부지급");
			return 0L;
		}

		// 실손 : 실손입원(R70001)은 입원, 실손통원(R70002)은 통원 청구만. calcMrAmount 에서 세대별 자기부담금 공제
		boolean inpatient = CmmUtil.toInt(claim.getHospitalDays()) > 0;
		if ("R70001".equals(rider.getRiderCd()) != inpatient) {
			return 0L;
		}
		long payAmt = calcMrAmount(cont, claim, riderSa, reasons);
		// 2019.10.06 조은비 CSR-2019-0467 : 지급 한도 체크 추가
		if (payAmt > riderSa * 1) {
			payAmt = riderSa * 1;
			reasons.add("특약 지급한도 적용");
		}
		LOGGER.debug("calcR70002 claimNo=" + claim.getClaimNo() + ", payAmt=" + payAmt);
		return payAmt;
	}

}
