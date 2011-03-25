package kr.co.nurilife.nbs.uw.service.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.cmm.service.LoginVO;
import kr.co.nurilife.nbs.cmm.util.CmmUtil;
import kr.co.nurilife.nbs.nb.service.NbContractVO;
import kr.co.nurilife.nbs.nb.service.NbDisclosureVO;
import kr.co.nurilife.nbs.nb.service.NbRiderVO;
import kr.co.nurilife.nbs.pd.service.PdProductVO;
import kr.co.nurilife.nbs.uw.service.UwAuthorityVO;
import kr.co.nurilife.nbs.uw.service.UwConst;
import kr.co.nurilife.nbs.uw.service.UwJudgeHistVO;
import kr.co.nurilife.nbs.uw.service.UwJudgeService;
import kr.co.nurilife.nbs.uw.service.UwMedicalVO;
import kr.co.nurilife.nbs.uw.service.UwResultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;
import egovframework.rte.fdl.property.EgovPropertyService;

/**
 * @Class Name : UwJudgeServiceImpl.java
 * @Description : 청약 심사 (자동심사 룰 엔진)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.22     서준호         최초생성
 * @ 2014.07.21     최동욱         CSR-2014-0301 상품 개정 룰 반영 (기존 룰은 _2014 메서드로 보존)
 * @ 2017.10.16     정수진         CSR-2017-0512 심사 승인 분리, 누적한도 체크 추가
 * @ 2019.06.03     정수진         CSR-2019-0217 간편심사 상품 추가
 * @ 2021.07.01     서준호         CSR-2021-0388 4세대 실손 반영
 * @ 2022.04.04     황보람         CSR-2022-0140 표적항암 상품 추가
 *
 * @author 누리생명 신계약시스템 구축 TF (서준호)
 * @since 2011.03.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("uwJudgeService")
public class UwJudgeServiceImpl extends EgovAbstractServiceImpl implements UwJudgeService {

	private static final Logger LOGGER = LoggerFactory.getLogger(UwJudgeServiceImpl.class);

	/** 심사결과 우선순위 (높을수록 강함) : 거절 > 연기 > 보류 > 조건부 > 정상 */
	private static final Map<String, Integer> RESULT_PRIORITY = new HashMap<String, Integer>();
	static {
		RESULT_PRIORITY.put(UwConst.RESULT_NORMAL, 0);
		RESULT_PRIORITY.put(UwConst.RESULT_COND, 1);
		RESULT_PRIORITY.put(UwConst.RESULT_HOLD, 2);
		RESULT_PRIORITY.put(UwConst.RESULT_DEFER, 3);
		RESULT_PRIORITY.put(UwConst.RESULT_REJECT, 4);
	}

	/** 할증 한도 (%) - 초과 시 거절 */
	private static final int MAX_EXTRA_RATE = 150;

	/** 외국인 인수 가능 체류자격 */
	private static final String[] VISA_ALLOW = { "F2", "F4", "F5", "F6", "E7", "D8" };
	/** 외국인 조건부 인수 체류자격 (상해/실손만) */
	private static final String[] VISA_LIMITED = { "E9", "H2" };

	@Resource(name = "uwJudgeDAO")
	private UwJudgeDAO uwJudgeDAO;

	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/* ======================================================================
	 * 1. 서비스 진입점
	 * ====================================================================== */

	@Override
	public UwResultVO judge(String contNo, String userId) throws Exception {
		NbContractVO vo = loadContract(contNo);

		if (!UwConst.STAT_RECEIPT.equals(vo.getStatCd()) && !UwConst.STAT_JUDGING.equals(vo.getStatCd())) {
			throw processException("fail.uw.status", new String[] { vo.getStatCd() });
		}

		UwResultVO result = doJudge(vo);
		saveJudgeResult(vo, result, userId);
		return result;
	}

	@Override
	public UwResultVO simulate(String contNo) throws Exception {
		NbContractVO vo = loadContract(contNo);
		return doJudge(vo);
	}

	@Override
	public void approveJudge(String contNo, LoginVO loginVO) throws Exception {
		NbContractVO vo = loadContract(contNo);
		if (!UwConst.STAT_JUDGED.equals(vo.getStatCd())) {
			throw processException("fail.uw.status", new String[] { vo.getStatCd() });
		}
		if (!checkUwAuthority(loginVO.getUwGradeCd(), CmmUtil.toLong(vo.getSumAssured()))) {
			throw processException("fail.uw.authority", new String[] { loginVO.getUwGradeCd(), vo.getSumAssured() });
		}
		if (UwConst.GRADE_SUBSTD.equals(vo.getUwGradeCd())) {
			UwAuthorityVO auth = uwJudgeDAO.selectUwAuthority(loginVO.getUwGradeCd());
			if (auth == null || !"Y".equals(auth.getSubstdAuthYn())) {
				throw processException("fail.uw.authority", new String[] { loginVO.getUwGradeCd(), vo.getSumAssured() });
			}
		}

		Map<String, Object> param = new HashMap<String, Object>();
		param.put("contNo", contNo);
		param.put("statCd", UwConst.STAT_ISSUED);
		param.put("uwResultCd", vo.getUwResultCd());
		param.put("uwGradeCd", vo.getUwGradeCd());
		param.put("extraRate", vo.getExtraRate());
		param.put("updId", loginVO.getUserId());
		uwJudgeDAO.updateContractUwResult(param);
		uwJudgeDAO.insertStatusHist(contNo, vo.getStatCd(), UwConst.STAT_ISSUED, "심사 승인", loginVO.getUserId());
	}

	/**
	 * 심사 권한 확인
	 * <pre>
	 * 심사자 등급별 최대 승인 가입금액은 TB_UW_AUTHORITY 기준
	 *  1 심사역       : 3억
	 *  2 책임심사역   : 10억
	 *  3 심사팀장     : 제한없음
	 * </pre>
	 */
	@Override
	public boolean checkUwAuthority(String uwGradeCd, long sumAssured) throws Exception {
		if (CmmUtil.isEmpty(uwGradeCd)) {
			return false;
		}
		UwAuthorityVO auth = uwJudgeDAO.selectUwAuthority(uwGradeCd);
		if (auth == null) {
			return false;
		}
		long maxAmt = CmmUtil.toLong(auth.getMaxSumAssured());
		return maxAmt == 0L || sumAssured <= maxAmt;
	}

	@Override
	public List<Map<String, Object>> selectJudgeWaitList(Map<String, Object> param) throws Exception {
		return uwJudgeDAO.selectJudgeWaitList(param);
	}

	/* ======================================================================
	 * 2. 판정
	 * ====================================================================== */

	private NbContractVO loadContract(String contNo) throws Exception {
		NbContractVO vo = uwJudgeDAO.selectContract(contNo);
		if (vo == null) {
			throw processException("fail.nb.notfound", new String[] { contNo });
		}
		vo.setRiderList(uwJudgeDAO.selectRiderList(contNo));
		vo.setDiscList(uwJudgeDAO.selectDisclosureList(contNo));
		return vo;
	}

	/**
	 * 심사 판정 (DB 저장 없음)
	 * <pre>
	 * 1) 공통 심사 : 판매기간 > 15세미만 사망보장 > 외국인 > BMI > 직업 > 누적한도 > 재정 > 건강검진
	 * 2) 상품별 심사 : judge{상품코드}()
	 * 3) 사유 정리 및 최종 결과 결정
	 * </pre>
	 */
	protected UwResultVO doJudge(NbContractVO vo) throws Exception {
		UwResultVO result = new UwResultVO();
		result.setContNo(vo.getContNo());

		LOGGER.info("심사 시작 contNo=" + vo.getContNo() + ", prodCd=" + vo.getProdCd() + ", 피보험자=" + vo.getInsuredNm()
				+ ", 주민번호=" + vo.getJuminNo());

		PdProductVO product = uwJudgeDAO.selectProduct(vo.getProdCd());

		// 1. 공통 심사
		checkProductSale(vo, product, result);
		if (UwConst.RESULT_REJECT.equals(result.getResultCd())) {
			decideFinalResult(result);
			return result;
		}
		checkMinorDeathCover(vo, product, result);
		checkForeigner(vo, result);
		checkBmi(vo, result);
		checkJobGrade(vo, result);
		checkAccumLimit(vo, product, result);
		checkFinancial(vo, result);
		checkMedicalTarget(vo, result);

		// 2. 상품별 심사
		judgeByProduct(vo, result);

		// 3. 사유 정리 / 최종 결과
		cleanupReasons(result);
		decideFinalResult(result);

		LOGGER.info("심사 종료 contNo=" + vo.getContNo() + ", 결과=" + result.getResultCd() + ", 등급=" + result.getGradeCd()
				+ ", 할증=" + result.getExtraRate());
		return result;
	}

	/**
	 * 판매기간 확인 (청약일 기준)
	 */
	private void checkProductSale(NbContractVO vo, PdProductVO product, UwResultVO result) throws Exception {
		if (product == null) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("UWC01", "상품 정보 없음 : " + vo.getProdCd());
			return;
		}
		String contDt = vo.getContDt();
		if (contDt.compareTo(product.getSaleStartDt()) < 0 || contDt.compareTo(product.getSaleEndDt()) > 0) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("UWC02", "판매기간 외 청약 (" + product.getSaleStartDt() + "~" + product.getSaleEndDt() + ")");
		}
	}

	/**
	 * 상법 제732조 : 15세 미만자의 사망을 보험사고로 한 보험계약은 무효
	 * 사망보장 상품(종신/정기) 또는 사망 특약이 있으면 거절한다.
	 */
	private void checkMinorDeathCover(NbContractVO vo, PdProductVO product, UwResultVO result) throws Exception {
		int age = CmmUtil.getManAge(vo.getBirthDt(), vo.getContDt());
		if (age >= UwConst.MIN_DEATH_COVER_AGE) {
			return;
		}
		boolean deathCover = product != null && ("WL".equals(product.getProdCatCd()) || "TL".equals(product.getProdCatCd()));
		for (NbRiderVO rider : vo.getRiderList()) {
			if (UwConst.RIDER_DEATH.equals(rider.getRiderTypeCd())) {
				deathCover = true;
			}
		}
		if (deathCover) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("UWC03", "15세 미만 사망보장 불가 (상법 제732조)");
		}
	}

	/**
	 * 외국인 체류자격 심사
	 * <pre>
	 * - F2(거주) F4(재외동포) F5(영주) F6(결혼이민) E7(특정활동) D8(기업투자) : 내국인과 동일
	 * - E9(비전문취업) H2(방문취업) : 상해/실손 특약만 인수, 사망/질병 보장은 거절
	 * - 그 외(단기체류 등) : 거절
	 * 모든 외국인은 외국인등록증 사본 징구
	 * </pre>
	 */
	private void checkForeigner(NbContractVO vo, UwResultVO result) throws Exception {
		if (!"Y".equals(vo.getForeignYn())) {
			return;
		}
		String visaCd = CmmUtil.nvl(vo.getVisaCd()).replaceAll("-", "").toUpperCase();
		result.addRequiredDoc(UwConst.DOC_VISA, "외국인등록증 사본");

		for (String v : VISA_ALLOW) {
			if (v.equals(visaCd)) {
				return;
			}
		}
		for (String v : VISA_LIMITED) {
			if (v.equals(visaCd)) {
				for (NbRiderVO rider : vo.getRiderList()) {
					String t = rider.getRiderTypeCd();
					if (!UwConst.RIDER_INJURY.equals(t) && !UwConst.RIDER_MR.equals(t)) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("UWC05", "체류자격 " + visaCd + " - 상해/실손 외 특약 불가 : " + rider.getRiderNm());
					}
				}
				if (!"MR".equals(vo.getProdCatCd())) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("UWC06", "체류자격 " + visaCd + " - 주계약 인수 불가");
				}
				return;
			}
		}
		escalate(result, UwConst.RESULT_REJECT);
		result.addReason("UWC04", "인수 불가 체류자격 : " + visaCd);
	}

	/**
	 * BMI 심사 (15세 이상만 적용)
	 * <pre>
	 * BMI = 몸무게(kg) / (키(m) * 키(m))
	 * - 35 이상 : 거절
	 * - 30 이상 : 표준미달체, 할증 25%
	 * - 17 미만 : 보류 (건강검진)
	 * - 키/몸무게 미기재 : 보류
	 * </pre>
	 */
	private void checkBmi(NbContractVO vo, UwResultVO result) throws Exception {
		if (getInsAge(vo.getBirthDt(), vo.getContDt()) < 15) {
			return;
		}
		if (CmmUtil.isEmpty(vo.getHeightCm()) || CmmUtil.isEmpty(vo.getWeightKg())) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("UWC10", "키/몸무게 미기재");
			return;
		}
		double bmi = calcBmi(vo.getHeightCm(), vo.getWeightKg());
		if (bmi >= UwConst.BMI_REJECT) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("UWC11", "BMI " + CmmUtil.round(bmi, 1) + " (35 이상) - 거절");
		} else if (bmi >= UwConst.BMI_SUBSTD) {
			result.setGradeCd(UwConst.GRADE_SUBSTD);
			result.addExtraRate(25);
			result.addReason("UWC12", "BMI " + CmmUtil.round(bmi, 1) + " (30 이상) - 할증 25%");
		} else if (bmi < UwConst.BMI_LOW) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_MEDICAL, "저체중 건강검진");
			result.addReason("UWC13", "BMI " + CmmUtil.round(bmi, 1) + " (17 미만) - 보류");
		}
	}

	/**
	 * 직업 위험등급 심사
	 * <pre>
	 * - 5급 : 거절
	 * - 4급 : 상해특약 가입 시 거절, 그 외 할증 50%
	 * - 3급 : 상해특약 가입금액 합계 1억 초과 시 보류 (재직증명)
	 * </pre>
	 */
	private void checkJobGrade(NbContractVO vo, UwResultVO result) throws Exception {
		int grade = CmmUtil.toInt(vo.getJobGrade());
		if (grade >= 5) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("UWC20", "직업위험등급 5급 - 거절 (직업코드 " + vo.getJobCd() + ")");
			return;
		}
		long injurySa = 0L;
		boolean hasInjury = false;
		for (NbRiderVO rider : vo.getRiderList()) {
			if (UwConst.RIDER_INJURY.equals(rider.getRiderTypeCd())) {
				hasInjury = true;
				injurySa += CmmUtil.toLong(rider.getRiderSumAssured());
			}
		}
		if (grade == 4) {
			if (hasInjury) {
				escalate(result, UwConst.RESULT_REJECT);
				result.addReason("UWC21", "직업위험등급 4급 - 상해특약 가입 불가");
			} else {
				result.setGradeCd(UwConst.GRADE_SUBSTD);
				result.addExtraRate(50);
				result.addReason("UWC22", "직업위험등급 4급 - 할증 50%");
			}
		} else if (grade == 3 && injurySa > 100000000L) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_JOB, "직업위험등급 3급 상해 고액");
			result.addReason("UWC23", "직업위험등급 3급 - 상해특약 1억 초과");
		}
	}

	/**
	 * 누적 사망보험금 한도 (타 계약 포함, 피보험자 주민번호 기준)
	 * <pre>
	 * - 일반심사 : 20억
	 * - 간편심사 : 3억
	 * - 대상 : 심사완료(30)/성립(40) 계약의 주계약(종신/정기) + 사망특약
	 * </pre>
	 */
	private void checkAccumLimit(NbContractVO vo, PdProductVO product, UwResultVO result) throws Exception {
		List<Map<String, Object>> list = uwJudgeDAO.selectAccumDeathAmtList(vo.getJuminNo());

		long accumAmt = 0L;
		for (Map<String, Object> m : list) {
			accumAmt += CmmUtil.toLong(m.get("deathAmt"));
		}
		if (product != null && ("WL".equals(product.getProdCatCd()) || "TL".equals(product.getProdCatCd()))) {
			accumAmt += CmmUtil.toLong(vo.getSumAssured());
		}
		for (NbRiderVO rider : vo.getRiderList()) {
			if (UwConst.RIDER_DEATH.equals(rider.getRiderTypeCd())) {
				accumAmt += CmmUtil.toLong(rider.getRiderSumAssured());
			}
		}

		long limit = product != null && "Y".equals(product.getSimpleUwYn()) ? UwConst.ACCUM_DEATH_LIMIT_SIMPLE
				: UwConst.ACCUM_DEATH_LIMIT;
		if (accumAmt > limit) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "누적 사망보험금 한도 초과");
			result.addReason("UWC30", "누적 사망보험금 " + CmmUtil.formatMoney(accumAmt) + " > 한도 " + CmmUtil.formatMoney(limit));
		}
	}

	/**
	 * 재정심사 (소득 대비 가입금액)
	 * <pre>
	 * - 가입금액 5억 이상 : 소득증빙 필수
	 * - 연소득 배수 한도 : 40세 미만 30배, 50세 미만 20배, 60세 미만 10배, 그 외 5배
	 * </pre>
	 */
	private void checkFinancial(NbContractVO vo, UwResultVO result) throws Exception {
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		if (sumAssured >= UwConst.FINANCIAL_UW_AMT) {
			result.addRequiredDoc(UwConst.DOC_INCOME, "가입금액 5억 이상 재정심사");
		}
		long income = CmmUtil.toLong(vo.getAnnualIncome()) * 10000L;
		if (income <= 0L) {
			return;
		}
		int age = getInsAge(vo.getBirthDt(), vo.getContDt());
		int multiple;
		if (age < 40) {
			multiple = 30;
		} else if (age < 50) {
			multiple = 20;
		} else if (age < 60) {
			multiple = 10;
		} else {
			multiple = 5;
		}
		if (sumAssured > income * multiple) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("UWC40", "소득 대비 과다가입 (연소득 " + multiple + "배 초과)");
		}
	}

	/**
	 * 건강검진 대상 판정 및 검진 결과 반영
	 * <pre>
	 * 대상 : 가입금액 3억 이상, 또는 50세 이상 1억 이상
	 * - 수축기혈압 160 이상 : 할증 50%
	 * - 공복혈당 126 이상 또는 당화혈색소 6.5 이상 : 할증 50%
	 * - AST/ALT 100 초과 : 보류
	 * </pre>
	 */
	private void checkMedicalTarget(NbContractVO vo, UwResultVO result) throws Exception {
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		int age = getInsAge(vo.getBirthDt(), vo.getContDt());
		if (sumAssured < UwConst.MEDICAL_UW_AMT && !(age >= 50 && sumAssured >= 100000000L)) {
			return;
		}
		UwMedicalVO med = uwJudgeDAO.selectLastMedical(vo.getContNo());
		if (med == null) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_MEDICAL, "건강검진 대상");
			result.addReason("UWC50", "건강검진 대상 - 검진 결과 없음");
			return;
		}
		if (CmmUtil.toInt(med.getSbp()) >= 160) {
			result.setGradeCd(UwConst.GRADE_SUBSTD);
			result.addExtraRate(50);
			result.addReason("UWC51", "검진 수축기혈압 " + med.getSbp() + " - 할증 50%");
		}
		if (CmmUtil.toInt(med.getFbs()) >= 126 || CmmUtil.toDouble(med.getHba1c()) >= 6.5) {
			result.setGradeCd(UwConst.GRADE_SUBSTD);
			result.addExtraRate(50);
			result.addReason("UWC52", "검진 혈당 이상 - 할증 50%");
		}
		if (CmmUtil.toInt(med.getAst()) > 100 || CmmUtil.toInt(med.getAlt()) > 100) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("UWC53", "검진 간기능 이상 (AST/ALT 100 초과)");
		}
	}

	/**
	 * 상품별 심사 분기
	 */
	private void judgeByProduct(NbContractVO vo, UwResultVO result) throws Exception {
		String prodCd = vo.getProdCd();
		if ("L0101".equals(prodCd)) {
			judgeL0101(vo, result);
		} else if ("L0102".equals(prodCd)) {
			judgeL0102(vo, result);
		} else if ("L0103".equals(prodCd)) {
			judgeL0103(vo, result);
		} else if ("L0104".equals(prodCd)) {
			judgeL0104(vo, result);
		} else if ("L0105".equals(prodCd)) {
			judgeL0105(vo, result);
		} else if ("L0106".equals(prodCd)) {
			judgeL0106(vo, result);
		} else if ("L0201".equals(prodCd)) {
			judgeL0201(vo, result);
		} else if ("L0202".equals(prodCd)) {
			judgeL0202(vo, result);
		} else if ("L0203".equals(prodCd)) {
			judgeL0203(vo, result);
		} else if ("L0204".equals(prodCd)) {
			judgeL0204(vo, result);
		} else if ("L0205".equals(prodCd)) {
			judgeL0205(vo, result);
		} else if ("H0301".equals(prodCd)) {
			judgeH0301(vo, result);
		} else if ("H0302".equals(prodCd)) {
			judgeH0302(vo, result);
		} else if ("H0303".equals(prodCd)) {
			judgeH0303(vo, result);
		} else if ("H0304".equals(prodCd)) {
			judgeH0304(vo, result);
		} else if ("H0305".equals(prodCd)) {
			judgeH0305(vo, result);
		} else if ("H0306".equals(prodCd)) {
			judgeH0306(vo, result);
		} else if ("H0401".equals(prodCd)) {
			judgeH0401(vo, result);
		} else if ("H0402".equals(prodCd)) {
			judgeH0402(vo, result);
		} else if ("H0403".equals(prodCd)) {
			judgeH0403(vo, result);
		} else if ("H0404".equals(prodCd)) {
			judgeH0404(vo, result);
		} else if ("H0501".equals(prodCd)) {
			judgeH0501(vo, result);
		} else if ("H0502".equals(prodCd)) {
			judgeH0502(vo, result);
		} else if ("H0503".equals(prodCd)) {
			judgeH0503(vo, result);
		} else if ("H0504".equals(prodCd)) {
			judgeH0504(vo, result);
		} else if ("H0505".equals(prodCd)) {
			judgeH0505(vo, result);
		} else if ("H0601".equals(prodCd)) {
			judgeH0601(vo, result);
		} else if ("H0602".equals(prodCd)) {
			judgeH0602(vo, result);
		} else if ("H0603".equals(prodCd)) {
			judgeH0603(vo, result);
		} else if ("H0604".equals(prodCd)) {
			judgeH0604(vo, result);
		} else if ("A0701".equals(prodCd)) {
			judgeA0701(vo, result);
		} else if ("A0702".equals(prodCd)) {
			judgeA0702(vo, result);
		} else if ("A0703".equals(prodCd)) {
			judgeA0703(vo, result);
		} else if ("A0704".equals(prodCd)) {
			judgeA0704(vo, result);
		} else if ("S0801".equals(prodCd)) {
			judgeS0801(vo, result);
		} else if ("S0802".equals(prodCd)) {
			judgeS0802(vo, result);
		} else if ("S0803".equals(prodCd)) {
			judgeS0803(vo, result);
		} else if ("H0901".equals(prodCd)) {
			judgeH0901(vo, result);
		} else if ("H0902".equals(prodCd)) {
			judgeH0902(vo, result);
		} else if ("H0903".equals(prodCd)) {
			judgeH0903(vo, result);
		} else {
			escalate(result, UwConst.RESULT_HOLD);
			result.setAutoJudgeYn("N");
			result.addReason("UWC99", "심사룰 미등록 상품 - 수기심사 : " + prodCd);
		}
	}

	/**
	 * 같은 사유코드가 여러 번 쌓인 경우 하나만 남긴다.
	 */
	private void cleanupReasons(UwResultVO result) {
		Set<String> seen = new HashSet<String>();
		for (String[] r : result.getReasons()) {
			if (!seen.add(r[0])) {
				result.getReasons().remove(r);
			}
		}
	}

	/**
	 * 최종 심사결과 결정
	 * <pre>
	 * - 할증률 150% 초과 : 거절
	 * - 정상인수인데 할증/부담보가 있으면 : 조건부인수
	 * - 보류인데 요청서류가 없으면 : 진단서 요청
	 * - 자동심사 : 정상/거절만 자동 확정, 그 외는 심사역 확인 필요
	 * </pre>
	 */
	private void decideFinalResult(UwResultVO result) {
		if (result.getExtraRate() > MAX_EXTRA_RATE) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("UWC90", "할증률 " + result.getExtraRate() + "% - 할증한도(150%) 초과 거절");
		}
		if (UwConst.RESULT_NORMAL.equals(result.getResultCd())
				&& (result.getExtraRate() > 0 || !result.getExclusions().isEmpty())) {
			result.setResultCd(UwConst.RESULT_COND);
		}
		if (UwConst.RESULT_HOLD.equals(result.getResultCd()) && result.getRequiredDocs().isEmpty()) {
			result.addRequiredDoc(UwConst.DOC_DIAG, "보류 기본 요청서류");
		}
		if (!UwConst.RESULT_NORMAL.equals(result.getResultCd()) && !UwConst.RESULT_REJECT.equals(result.getResultCd())) {
			result.setAutoJudgeYn("N");
		}
	}

	/**
	 * 심사결과 저장 (심사이력, 부담보, 할증, 보류, 청약상태)
	 */
	private void saveJudgeResult(NbContractVO vo, UwResultVO result, String userId) {
		try {
			UwJudgeHistVO hist = new UwJudgeHistVO();
			hist.setContNo(vo.getContNo());
			hist.setResultCd(result.getResultCd());
			hist.setGradeCd(result.getGradeCd());
			hist.setExtraRate(String.valueOf(result.getExtraRate()));
			hist.setReasonCn(CmmUtil.substrByte(result.getReasonText(), 4000));
			hist.setAutoJudgeYn(result.getAutoJudgeYn());
			hist.setJudgeUserId(userId);
			hist.setRuleVer(propertiesService.getString("uwRuleVer"));
			uwJudgeDAO.insertJudgeHist(hist);

			uwJudgeDAO.deleteExclusion(vo.getContNo());
			int seq = 1;
			for (String[] ex : result.getExclusions()) {
				uwJudgeDAO.insertExclusion(vo.getContNo(), seq++, ex[0], ex[1], CmmUtil.toInt(ex[2]), vo.getContDt(), ex[3], userId);
			}

			uwJudgeDAO.deleteExtraPrem(vo.getContNo());
			if (result.getExtraRate() > 0) {
				uwJudgeDAO.insertExtraPrem(vo.getContNo(), 1, "01", result.getExtraRate(), userId);
			}

			if (UwConst.RESULT_HOLD.equals(result.getResultCd())) {
				int holdSeq = 1;
				for (String[] doc : result.getRequiredDocs()) {
					uwJudgeDAO.insertHold(vo.getContNo(), holdSeq++, doc[0], doc[1], userId);
				}
			}

			String statCd;
			if (UwConst.RESULT_REJECT.equals(result.getResultCd())) {
				statCd = UwConst.STAT_REJECT;
			} else if (UwConst.RESULT_HOLD.equals(result.getResultCd())) {
				statCd = UwConst.STAT_JUDGING;
			} else {
				statCd = UwConst.STAT_JUDGED;
			}
			Map<String, Object> param = new HashMap<String, Object>();
			param.put("contNo", vo.getContNo());
			param.put("statCd", statCd);
			param.put("uwResultCd", result.getResultCd());
			param.put("uwGradeCd", result.getGradeCd());
			param.put("extraRate", String.valueOf(result.getExtraRate()));
			param.put("updId", userId);
			uwJudgeDAO.updateContractUwResult(param);
			uwJudgeDAO.insertStatusHist(vo.getContNo(), vo.getStatCd(), statCd, "자동심사 " + result.getResultCd(), userId);
		} catch (Exception e) {
			LOGGER.error("심사결과 저장 오류 contNo=" + vo.getContNo(), e);
			result.setMessage("심사결과 저장 중 오류가 발생했습니다. 전산팀에 문의하세요.");
		}
	}

	/* ======================================================================
	 * 3. 공통 헬퍼
	 * ====================================================================== */

	/**
	 * 심사결과는 더 강한 쪽으로만 바꾼다.
	 */
	private void escalate(UwResultVO result, String resultCd) {
		Integer cur = RESULT_PRIORITY.get(result.getResultCd());
		Integer next = RESULT_PRIORITY.get(resultCd);
		if (cur == null || next.intValue() > cur.intValue()) {
			result.setResultCd(resultCd);
		}
	}

	/**
	 * 보험나이 : 계약일 기준 만나이에서 6개월 이상 지난 끝수는 1세로 올린다.
	 * 예) 생년월일 1980.03.15, 계약일 2020.09.15 -> 만 40세 6개월 -> 보험나이 41세
	 */
	protected int getInsAge(String birthDt, String contDt) {
		if (CmmUtil.isEmpty(birthDt) || CmmUtil.isEmpty(contDt)) {
			return 0;
		}
		int by = Integer.parseInt(birthDt.substring(0, 4));
		int bm = Integer.parseInt(birthDt.substring(4, 6));
		int bd = Integer.parseInt(birthDt.substring(6, 8));
		int cy = Integer.parseInt(contDt.substring(0, 4));
		int cm = Integer.parseInt(contDt.substring(4, 6));
		int cd = Integer.parseInt(contDt.substring(6, 8));

		int months = (cy - by) * 12 + (cm - bm);
		if (cd < bd) {
			months--;
		}
		int age = months / 12;
		if (months % 12 >= 6) {
			age++;
		}
		return age;
	}

	/**
	 * 기준일(fromDt)부터 계약일까지 경과 년수 (만)
	 */
	private int getElapsedYear(String fromDt, String contDt) {
		if (CmmUtil.isEmpty(fromDt)) {
			return 99;
		}
		return CmmUtil.getManAge(fromDt, contDt);
	}

	protected double calcBmi(String heightCm, String weightKg) {
		double h = CmmUtil.toDouble(heightCm) / 100.0;
		double w = CmmUtil.toDouble(weightKg);
		if (h <= 0) {
			return 0;
		}
		return w / (h * h);
	}

	private int countDisclosure(List<NbDisclosureVO> discList) {
		int cnt = 0;
		if (discList == null) {
			return 0;
		}
		for (NbDisclosureVO d : discList) {
			if ("Y".equals(d.getAnswerYn())) {
				cnt++;
			}
		}
		return cnt;
	}

	private int sumHospitalDays(List<NbDisclosureVO> discList) {
		int days = 0;
		if (discList == null) {
			return 0;
		}
		for (NbDisclosureVO d : discList) {
			days += CmmUtil.toInt(d.getHospitalDays());
		}
		return days;
	}

	private boolean hasExclusion(UwResultVO result, String partCd) {
		for (String[] ex : result.getExclusions()) {
			if (partCd.equals(ex[0])) {
				return true;
			}
		}
		return false;
	}

	/**
	 * 청약일 기준 실손 세대
	 * <pre>
	 * 1세대 : ~ 2009.09.30
	 * 2세대 : 2009.10.01 ~ 2017.03.31
	 * 3세대 : 2017.04.01 ~ 2021.06.30
	 * 4세대 : 2021.07.01 ~
	 * </pre>
	 */
	protected String getMrGeneration(String contDt) {
		if (contDt.compareTo("20091001") < 0) {
			return "1";
		} else if (contDt.compareTo("20170401") < 0) {
			return "2";
		} else if (contDt.compareTo("20210701") < 0) {
			return "3";
		}
		return "4";
	}

	/**
	 * 심사 요약 (화면 표시용)
	 */
	public List<String> getReasonList(UwResultVO result) {
		List<String> list = new ArrayList<String>();
		for (String[] r : result.getReasons()) {
			list.add(r[0] + " : " + r[1]);
		}
		return list;
	}

	/* ======================================================================
	 * 4. 상품별 심사 룰
	 * ====================================================================== */

	/**
	 * (무)누리든든종신보험 (L0101) 심사
	 * <pre>
	 * - 상품분류 : 종신
	 * - 가입나이 : 15 ~ 65세
	 * - 최대가입금액 : 200,000만원
	 * - 판매기간 : 20110301 ~ 99991231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	private void judgeL0101(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeL0101";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 15 && insAge <= 65;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("L010101", "가입나이 범위 외 (15~65세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 19) {
			maxSa = 400000000L;
		} else if (insAge <= 29) {
			maxSa = 1200000000L;
		} else if (insAge <= 39) {
			maxSa = 2000000000L;
		} else if (insAge <= 49) {
			maxSa = 2000000000L;
		} else if (insAge <= 59) {
			maxSa = 1200000000L;
		} else {
			maxSa = 600000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("L010108", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("L010102", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("L010103", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q06 : 장애 상태 -> 상해 관련 특약 제외
				if ("Q06".equals(discItemCd)) {
					for (NbRiderVO r : riderList) {
						if (UwConst.RIDER_INJURY.equals(r.getRiderTypeCd())) {
							escalate(result, UwConst.RESULT_COND);
							result.addExclusion("X01", "장해부위", 99, r.getRiderCd());
							result.addReason("L010104", "장해 상태 - " + r.getRiderNm() + " 장해부위 부담보");
						}
					}
				}

				// Q08 : 위험 취미 -> 상해 할증
				if ("Q08".equals(discItemCd)) {
					result.addExtraRate(25);
					result.addReason("L010105", "위험 취미 - 상해 할증 25%");
				}

				// Q11 : 임신 -> 출산 관련 입원/수술 부담보
				if ("Q11".equals(discItemCd) && "2".equals(vo.getSexCd())) {
					result.addExclusion("P01", "임신·출산", 1, "");
					result.addReason("L010106", "임신중 - 임신·출산 관련 1년 부담보");
				}

				// 암(C00~C97), 상피내암(D00~D09) 이력
				if (diseaseCd.startsWith("C") || (diseaseCd.startsWith("D0") && diseaseCd.compareTo("D10") < 0)) {
					int elapsedYy = getElapsedYear(disc.getTreatEndDt(), vo.getContDt());
					if (elapsedYy < 5) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L010161", "암 치료종료 후 5년 미경과 - 거절");
					} else if ("Y".equals(disc.getRecurYn())) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L010162", "암 재발 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_TREAT, "암 완치 확인 진료기록");
						result.addReason("L010163", "암 치료종료 5년 경과 - 진료기록 확인 후 판정");
					}
					continue;
				}

				// 허혈성심장질환(I20~I25), 뇌혈관질환(I60~I69)
				if ((diseaseCd.startsWith("I2") && diseaseCd.compareTo("I26") < 0) || diseaseCd.startsWith("I6")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("L0101C1", "심뇌혈관질환 이력 - 거절");
					continue;
				}

				// 위궤양/십이지장궤양(K25~K28) : 위·십이지장 부담보
				if (diseaseCd.startsWith("K25") || diseaseCd.startsWith("K26") || diseaseCd.startsWith("K27")) {
					result.addExclusion("G01", "위·십이지장", 1, "");
					result.addReason("L0101A1", "위궤양 - 위·십이지장 1년 부담보");
					continue;
				}

				// 갑상선(E00~E07) : 결절/항진증은 갑상선 부담보
				if (diseaseCd.startsWith("E0") && diseaseCd.compareTo("E08") < 0) {
					result.addExclusion("T01", "갑상선", 5, "");
					result.addReason("L010151", "갑상선 질환 - 갑상선 5년 부담보");
					continue;
				}

				// 고지혈증(E78) : 투약 조절중이면 표준체
				if (diseaseCd.startsWith("E78")) {
					result.addReason("L010131", "고지혈증 - 표준체");
					continue;
				}

				// 만성신장병(N18)
				if (diseaseCd.startsWith("N18")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("L0101D1", "만성신장병 - 거절");
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 5배 이내
			if (riderSa > sumAssured * 5) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("L0101R1", rider.getRiderNm() + " 가입금액이 주계약의 5배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 20일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 20) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("L0101R2", "고지 입원일수 20일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}

			// 소액암 진단특약은 갑상선 부담보와 중복 가입 불가
			if ("R60004".equals(rider.getRiderCd()) && hasExclusion(result, "T01")) {
				escalate(result, UwConst.RESULT_COND);
				result.addReason("L0101R3", "갑상선 부담보 - 소액암진단특약 가입 제한");
			}
		}

		if (riderCnt > 12) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("L0101R9", "특약 가입 개수 초과 (12개)");
		}

		if (riderDeathSum > 0 && insAge >= 50) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("L0101R8", "50세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 비흡연 우량체 : 비흡연 + BMI 18.5~25 + 50세 미만 + 고지 없음 */
		if (!"Y".equals(vo.getSmokeYn()) && insAge < 50 && countDisclosure(discList) == 0) {
			double bmi = calcBmi(vo.getHeightCm(), vo.getWeightKg());
			if (bmi >= 18.5 && bmi < 25.0 && UwConst.GRADE_STD.equals(result.getGradeCd())) {
				result.setGradeCd(UwConst.GRADE_PREFER);
				result.addReason("L0101P1", "비흡연 우량체");
			}
		} else if ("Y".equals(vo.getSmokeYn()) && insAge >= 45) {
			result.addExtraRate(15);
			result.addReason("L0101P2", "흡연자 45세 이상 - 할증 15%");
		}

		// 2016.08.04 박지영 CSR-2016-0345 기존 로직 주석처리 (상품 개정)
		// if (insAge > 65 && sumAssured > 100000000L) {
		//     result.addReason("L0101Z1", "65세 초과 고액 가입 보류");
		//     result.setResultCd(UwConst.RESULT_HOLD);
		// }
		// if ("Y".equals(vo.getSmokeYn())) {
		//     result.addExtraRate(10);
		// }

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * (무)누리평생종신보험 (L0102) 심사
	 * <pre>
	 * - 상품분류 : 종신
	 * - 가입나이 : 15 ~ 70세
	 * - 최대가입금액 : 150,000만원
	 * - 판매기간 : 20120701 ~ 20181231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	private void judgeL0102(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeL0102";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 15 && insAge <= 65;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("L010201", "가입나이 범위 외 (15~65세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 19) {
			maxSa = 300000000L;
		} else if (insAge <= 29) {
			maxSa = 900000000L;
		} else if (insAge <= 39) {
			maxSa = 1500000000L;
		} else if (insAge <= 49) {
			maxSa = 1500000000L;
		} else if (insAge <= 59) {
			maxSa = 900000000L;
		} else if (insAge <= 69) {
			maxSa = 450000000L;
		} else {
			maxSa = 220000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("L010208", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("L010202", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("L010203", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q11 : 임신 -> 출산 관련 입원/수술 부담보
				if ("Q11".equals(discItemCd) && "2".equals(vo.getSexCd())) {
					result.addExclusion("P01", "임신·출산", 1, "");
					result.addReason("L010206", "임신중 - 임신·출산 관련 1년 부담보");
				}

				// 암(C00~C97), 상피내암(D00~D09) 이력
				if (diseaseCd.startsWith("C") || (diseaseCd.startsWith("D0") && diseaseCd.compareTo("D10") < 0)) {
					int elapsedYy = getElapsedYear(disc.getTreatEndDt(), vo.getContDt());
					if (elapsedYy < 10) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L010261", "암 치료종료 후 10년 미경과 - 거절");
					} else if ("Y".equals(disc.getRecurYn())) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L010262", "암 재발 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_TREAT, "암 완치 확인 진료기록");
						result.addReason("L010263", "암 치료종료 10년 경과 - 진료기록 확인 후 판정");
					}
					continue;
				}

				// 허혈성심장질환(I20~I25), 뇌혈관질환(I60~I69)
				if ((diseaseCd.startsWith("I2") && diseaseCd.compareTo("I26") < 0) || diseaseCd.startsWith("I6")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("L0102C1", "심뇌혈관질환 이력 - 거절");
					continue;
				}

				// 당뇨(E10~E14) : 인슐린 치료 또는 합병증은 거절, 경구약 조절은 할증
				if (diseaseCd.startsWith("E1") && diseaseCd.compareTo("E15") < 0) {
					if (diseaseCd.startsWith("E10")) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L010221", "제1형 당뇨 - 거절");
					} else if ("Y".equals(disc.getSurgeryYn()) || CmmUtil.toInt(disc.getHospitalDays()) > 7) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L010222", "당뇨 합병증(입원/수술) - 거절");
					} else if (insAge < 45) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_MEDICAL, "45세 미만 당뇨 - 당화혈색소 검사");
						result.addReason("L010223", "45세 미만 당뇨 - 검진 후 판정");
					} else {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(50);
						result.addReason("L010224", "제2형 당뇨 경구약 조절 - 할증 50%");
					}
					continue;
				}

				// 백내장(H25~H26) : 눈 부담보 (수술 예정이면 보류)
				if (diseaseCd.startsWith("H25") || diseaseCd.startsWith("H26")) {
					if ("Q01".equals(discItemCd)) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addReason("L0102B1", "백내장 수술 예정 - 수술 후 재청약");
					} else {
						result.addExclusion("E01", "눈(수정체)", 1, "");
						result.addReason("L0102B2", "백내장 - 눈 1년 부담보");
					}
					continue;
				}

				// 만성신장병(N18)
				if (diseaseCd.startsWith("N18")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("L0102D1", "만성신장병 - 거절");
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 1배 이내
			if (riderSa > sumAssured * 1) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("L0102R1", rider.getRiderNm() + " 가입금액이 주계약의 1배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 30일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 30) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("L0102R2", "고지 입원일수 30일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}

			// 소액암 진단특약은 갑상선 부담보와 중복 가입 불가
			if ("R60004".equals(rider.getRiderCd()) && hasExclusion(result, "T01")) {
				escalate(result, UwConst.RESULT_COND);
				result.addReason("L0102R3", "갑상선 부담보 - 소액암진단특약 가입 제한");
			}
		}

		if (riderCnt > 15) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("L0102R9", "특약 가입 개수 초과 (15개)");
		}

		if (riderDeathSum > 0 && insAge >= 60) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("L0102R8", "60세 이상 사망특약 합계가 주계약 초과");
			}
		}

		// 2013.02.18 박지영 : 판매중지 상품 보유계약 전환 청약은 조건부 인수 처리
		if ("Y".equals(CmmUtil.nvl(vo.getForeignYn())) == false && result.getExtraRate() > 0) {
			result.setResultCd(UwConst.RESULT_COND);
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 비흡연 우량체 : 비흡연 + BMI 18.5~25 + 50세 미만 + 고지 없음 */
		if (!"Y".equals(vo.getSmokeYn()) && insAge < 50 && countDisclosure(discList) == 0) {
			double bmi = calcBmi(vo.getHeightCm(), vo.getWeightKg());
			if (bmi >= 18.5 && bmi < 25.0 && UwConst.GRADE_STD.equals(result.getGradeCd())) {
				result.setGradeCd(UwConst.GRADE_PREFER);
				result.addReason("L0102P1", "비흡연 우량체");
			}
		} else if ("Y".equals(vo.getSmokeYn()) && insAge >= 40) {
			result.addExtraRate(10);
			result.addReason("L0102P2", "흡연자 40세 이상 - 할증 10%");
		}

		// 2013.12.25 김성훈 CSR-2013-0788 : 고액 가입 시 건강검진 기준 강화
		if (insAge >= 45 && sumAssured >= 100000000L) {
			result.addRequiredDoc(UwConst.DOC_MEDICAL, "45세 이상 고액 가입 건강검진");
		}

		// 2019.12.09 한승우 CSR-2019-0013 기존 로직 주석처리 (상품 개정)
		// if (insAge > 60 && sumAssured > 100000000L) {
		//     result.addReason("L0102Z1", "60세 초과 고액 가입 보류");
		//     result.setResultCd(UwConst.RESULT_HOLD);
		// }
		// if ("Y".equals(vo.getSmokeYn())) {
		//     result.addExtraRate(10);
		// }

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * (무)누리스마트종신보험 (L0103) 심사
	 * <pre>
	 * - 상품분류 : 종신
	 * - 가입나이 : 19 ~ 60세
	 * - 최대가입금액 : 300,000만원
	 * - 판매기간 : 20150401 ~ 99991231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	private void judgeL0103(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeL0103";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 19 && insAge <= 60;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("L010301", "가입나이 범위 외 (19~60세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 19) {
			maxSa = 600000000L;
		} else if (insAge <= 29) {
			maxSa = 1800000000L;
		} else if (insAge <= 39) {
			maxSa = 3000000000L;
		} else if (insAge <= 49) {
			maxSa = 3000000000L;
		} else if (insAge <= 59) {
			maxSa = 1800000000L;
		} else {
			maxSa = 900000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("L010308", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("L010302", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("L010303", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q06 : 장애 상태 -> 상해 관련 특약 제외
				if ("Q06".equals(discItemCd)) {
					for (NbRiderVO r : riderList) {
						if (UwConst.RIDER_INJURY.equals(r.getRiderTypeCd())) {
							escalate(result, UwConst.RESULT_COND);
							result.addExclusion("X01", "장해부위", 99, r.getRiderCd());
							result.addReason("L010304", "장해 상태 - " + r.getRiderNm() + " 장해부위 부담보");
						}
					}
				}

				// Q11 : 임신 -> 출산 관련 입원/수술 부담보
				if ("Q11".equals(discItemCd) && "2".equals(vo.getSexCd())) {
					result.addExclusion("P01", "임신·출산", 1, "");
					result.addReason("L010306", "임신중 - 임신·출산 관련 1년 부담보");
				}

				// 암(C00~C97), 상피내암(D00~D09) 이력
				if (diseaseCd.startsWith("C") || (diseaseCd.startsWith("D0") && diseaseCd.compareTo("D10") < 0)) {
					int elapsedYy = getElapsedYear(disc.getTreatEndDt(), vo.getContDt());
					if (elapsedYy < 10) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L010361", "암 치료종료 후 10년 미경과 - 거절");
					} else if ("Y".equals(disc.getRecurYn())) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L010362", "암 재발 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_TREAT, "암 완치 확인 진료기록");
						result.addReason("L010363", "암 치료종료 10년 경과 - 진료기록 확인 후 판정");
					}
					continue;
				}

				// 허혈성심장질환(I20~I25), 뇌혈관질환(I60~I69)
				if ((diseaseCd.startsWith("I2") && diseaseCd.compareTo("I26") < 0) || diseaseCd.startsWith("I6")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("L0103C1", "심뇌혈관질환 이력 - 거절");
					continue;
				}

				// 갑상선(E00~E07) : 결절/항진증은 갑상선 부담보
				if (diseaseCd.startsWith("E0") && diseaseCd.compareTo("E08") < 0) {
					result.addExclusion("T01", "갑상선", 5, "");
					result.addReason("L010351", "갑상선 질환 - 갑상선 5년 부담보");
					continue;
				}

				// 당뇨(E10~E14) : 인슐린 치료 또는 합병증은 거절, 경구약 조절은 할증
				if (diseaseCd.startsWith("E1") && diseaseCd.compareTo("E15") < 0) {
					if (diseaseCd.startsWith("E10")) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L010321", "제1형 당뇨 - 거절");
					} else if ("Y".equals(disc.getSurgeryYn()) || CmmUtil.toInt(disc.getHospitalDays()) > 7) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L010322", "당뇨 합병증(입원/수술) - 거절");
					} else if (insAge < 45) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_MEDICAL, "45세 미만 당뇨 - 당화혈색소 검사");
						result.addReason("L010323", "45세 미만 당뇨 - 검진 후 판정");
					} else {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(75);
						result.addReason("L010324", "제2형 당뇨 경구약 조절 - 할증 75%");
					}
					continue;
				}

				// 만성신장병(N18)
				if (diseaseCd.startsWith("N18")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("L0103D1", "만성신장병 - 거절");
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 5배 이내
			if (riderSa > sumAssured * 5) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("L0103R1", rider.getRiderNm() + " 가입금액이 주계약의 5배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 30일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 30) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("L0103R2", "고지 입원일수 30일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}

			// 소액암 진단특약은 갑상선 부담보와 중복 가입 불가
			if ("R60004".equals(rider.getRiderCd()) && hasExclusion(result, "T01")) {
				escalate(result, UwConst.RESULT_COND);
				result.addReason("L0103R3", "갑상선 부담보 - 소액암진단특약 가입 제한");
			}
		}

		if (riderCnt > 15) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("L0103R9", "특약 가입 개수 초과 (15개)");
		}

		if (riderDeathSum > 0 && insAge >= 60) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("L0103R8", "60세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 비흡연 우량체 : 비흡연 + BMI 18.5~25 + 50세 미만 + 고지 없음 */
		if (!"Y".equals(vo.getSmokeYn()) && insAge < 50 && countDisclosure(discList) == 0) {
			double bmi = calcBmi(vo.getHeightCm(), vo.getWeightKg());
			if (bmi >= 18.5 && bmi < 25.0 && UwConst.GRADE_STD.equals(result.getGradeCd())) {
				result.setGradeCd(UwConst.GRADE_PREFER);
				result.addReason("L0103P1", "비흡연 우량체");
			}
		} else if ("Y".equals(vo.getSmokeYn()) && insAge >= 45) {
			result.addExtraRate(10);
			result.addReason("L0103P2", "흡연자 45세 이상 - 할증 10%");
		}

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * (무)누리하이브리드종신보험 (L0104) 심사
	 * <pre>
	 * - 상품분류 : 종신
	 * - 가입나이 : 15 ~ 65세
	 * - 최대가입금액 : 200,000만원
	 * - 판매기간 : 20170101 ~ 99991231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	private void judgeL0104(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeL0104";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 15 && insAge <= 65;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("L010401", "가입나이 범위 외 (15~65세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 19) {
			maxSa = 400000000L;
		} else if (insAge <= 29) {
			maxSa = 1200000000L;
		} else if (insAge <= 39) {
			maxSa = 2000000000L;
		} else if (insAge <= 49) {
			maxSa = 2000000000L;
		} else if (insAge <= 59) {
			maxSa = 1200000000L;
		} else {
			maxSa = 600000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("L010408", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("L010402", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("L010403", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q06 : 장애 상태 -> 상해 관련 특약 제외
				if ("Q06".equals(discItemCd)) {
					for (NbRiderVO r : riderList) {
						if (UwConst.RIDER_INJURY.equals(r.getRiderTypeCd())) {
							escalate(result, UwConst.RESULT_COND);
							result.addExclusion("X01", "장해부위", 99, r.getRiderCd());
							result.addReason("L010404", "장해 상태 - " + r.getRiderNm() + " 장해부위 부담보");
						}
					}
				}

				// Q11 : 임신 -> 출산 관련 입원/수술 부담보
				if ("Q11".equals(discItemCd) && "2".equals(vo.getSexCd())) {
					result.addExclusion("P01", "임신·출산", 1, "");
					result.addReason("L010406", "임신중 - 임신·출산 관련 1년 부담보");
				}

				// 암(C00~C97), 상피내암(D00~D09) 이력
				if (diseaseCd.startsWith("C") || (diseaseCd.startsWith("D0") && diseaseCd.compareTo("D10") < 0)) {
					int elapsedYy = getElapsedYear(disc.getTreatEndDt(), vo.getContDt());
					if (elapsedYy < 10) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L010461", "암 치료종료 후 10년 미경과 - 거절");
					} else if ("Y".equals(disc.getRecurYn())) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L010462", "암 재발 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_TREAT, "암 완치 확인 진료기록");
						result.addReason("L010463", "암 치료종료 10년 경과 - 진료기록 확인 후 판정");
					}
					continue;
				}

				// 허혈성심장질환(I20~I25), 뇌혈관질환(I60~I69)
				if ((diseaseCd.startsWith("I2") && diseaseCd.compareTo("I26") < 0) || diseaseCd.startsWith("I6")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("L0104C1", "심뇌혈관질환 이력 - 거절");
					continue;
				}

				// 갑상선(E00~E07) : 결절/항진증은 갑상선 부담보
				if (diseaseCd.startsWith("E0") && diseaseCd.compareTo("E08") < 0) {
					result.addExclusion("T01", "갑상선", 5, "");
					result.addReason("L010451", "갑상선 질환 - 갑상선 5년 부담보");
					continue;
				}

				// 추간판탈출증(M50~M51) : 척추 부담보
				if (diseaseCd.startsWith("M50") || diseaseCd.startsWith("M51")) {
					int exclYy = "Y".equals(disc.getSurgeryYn()) ? 5 : 3;
					result.addExclusion("S01", "척추(경추/요추)", exclYy, "");
					result.addReason("L010471", "디스크 - 척추 " + exclYy + "년 부담보");
					continue;
				}

				// 천식(J45) : 입원 이력 있으면 할증
				if (diseaseCd.startsWith("J45")) {
					if (CmmUtil.toInt(disc.getHospitalDays()) > 0) {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(25);
						result.addReason("L010491", "천식 입원 이력 - 할증 25%");
					}
					continue;
				}

				// 만성신장병(N18)
				if (diseaseCd.startsWith("N18")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("L0104D1", "만성신장병 - 거절");
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 1배 이내
			if (riderSa > sumAssured * 1) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("L0104R1", rider.getRiderNm() + " 가입금액이 주계약의 1배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 20일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 20) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("L0104R2", "고지 입원일수 20일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}

			// 소액암 진단특약은 갑상선 부담보와 중복 가입 불가
			if ("R60004".equals(rider.getRiderCd()) && hasExclusion(result, "T01")) {
				escalate(result, UwConst.RESULT_COND);
				result.addReason("L0104R3", "갑상선 부담보 - 소액암진단특약 가입 제한");
			}
		}

		if (riderCnt > 10) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("L0104R9", "특약 가입 개수 초과 (10개)");
		}

		if (riderDeathSum > 0 && insAge >= 55) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("L0104R8", "55세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 비흡연 우량체 : 비흡연 + BMI 18.5~25 + 50세 미만 + 고지 없음 */
		if (!"Y".equals(vo.getSmokeYn()) && insAge < 50 && countDisclosure(discList) == 0) {
			double bmi = calcBmi(vo.getHeightCm(), vo.getWeightKg());
			if (bmi >= 18.5 && bmi < 25.0 && UwConst.GRADE_STD.equals(result.getGradeCd())) {
				result.setGradeCd(UwConst.GRADE_PREFER);
				result.addReason("L0104P1", "비흡연 우량체");
			}
		} else if ("Y".equals(vo.getSmokeYn()) && insAge >= 45) {
			result.addExtraRate(15);
			result.addReason("L0104P2", "흡연자 45세 이상 - 할증 15%");
		}

		// 2020.04.22 한승우 CSR-2020-0737 : 고액 가입 시 건강검진 기준 강화
		if (insAge >= 55 && sumAssured >= 100000000L) {
			result.addRequiredDoc(UwConst.DOC_MEDICAL, "55세 이상 고액 가입 건강검진");
		}

		// 2012.08.13 윤태식 CSR-2012-0284 기존 로직 주석처리 (상품 개정)
		// if (insAge > 60 && sumAssured > 100000000L) {
		//     result.addReason("L0104Z1", "60세 초과 고액 가입 보류");
		//     result.setResultCd(UwConst.RESULT_HOLD);
		// }
		// if ("Y".equals(vo.getSmokeYn())) {
		//     result.addExtraRate(10);
		// }

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * (무)누리경영인정기종신보험 (L0105) 심사
	 * <pre>
	 * - 상품분류 : 종신
	 * - 가입나이 : 25 ~ 70세
	 * - 최대가입금액 : 500,000만원
	 * - 판매기간 : 20180301 ~ 99991231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	private void judgeL0105(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeL0105";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 25 && insAge <= 70;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("L010501", "가입나이 범위 외 (25~70세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 29) {
			maxSa = 3000000000L;
		} else if (insAge <= 39) {
			maxSa = 5000000000L;
		} else if (insAge <= 49) {
			maxSa = 5000000000L;
		} else if (insAge <= 59) {
			maxSa = 3000000000L;
		} else if (insAge <= 69) {
			maxSa = 1500000000L;
		} else {
			maxSa = 750000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("L010508", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("L010502", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("L010503", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q08 : 위험 취미 -> 상해 할증
				if ("Q08".equals(discItemCd)) {
					result.addExtraRate(50);
					result.addReason("L010505", "위험 취미 - 상해 할증 50%");
				}

				// Q11 : 임신 -> 출산 관련 입원/수술 부담보
				if ("Q11".equals(discItemCd) && "2".equals(vo.getSexCd())) {
					result.addExclusion("P01", "임신·출산", 1, "");
					result.addReason("L010506", "임신중 - 임신·출산 관련 1년 부담보");
				}

				// 암(C00~C97), 상피내암(D00~D09) 이력
				if (diseaseCd.startsWith("C") || (diseaseCd.startsWith("D0") && diseaseCd.compareTo("D10") < 0)) {
					int elapsedYy = getElapsedYear(disc.getTreatEndDt(), vo.getContDt());
					if (elapsedYy < 10) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L010561", "암 치료종료 후 10년 미경과 - 거절");
					} else if ("Y".equals(disc.getRecurYn())) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L010562", "암 재발 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_TREAT, "암 완치 확인 진료기록");
						result.addReason("L010563", "암 치료종료 10년 경과 - 진료기록 확인 후 판정");
					}
					continue;
				}

				// 허혈성심장질환(I20~I25), 뇌혈관질환(I60~I69)
				if ((diseaseCd.startsWith("I2") && diseaseCd.compareTo("I26") < 0) || diseaseCd.startsWith("I6")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("L0105C1", "심뇌혈관질환 이력 - 거절");
					continue;
				}

				// 갑상선(E00~E07) : 결절/항진증은 갑상선 부담보
				if (diseaseCd.startsWith("E0") && diseaseCd.compareTo("E08") < 0) {
					result.addExclusion("T01", "갑상선", 5, "");
					result.addReason("L010551", "갑상선 질환 - 갑상선 5년 부담보");
					continue;
				}

				// 고지혈증(E78) : 투약 조절중이면 표준체
				if (diseaseCd.startsWith("E78")) {
					result.addReason("L010531", "고지혈증 - 표준체");
					continue;
				}

				// 추간판탈출증(M50~M51) : 척추 부담보
				if (diseaseCd.startsWith("M50") || diseaseCd.startsWith("M51")) {
					int exclYy = "Y".equals(disc.getSurgeryYn()) ? 5 : 3;
					result.addExclusion("S01", "척추(경추/요추)", exclYy, "");
					result.addReason("L010571", "디스크 - 척추 " + exclYy + "년 부담보");
					continue;
				}

				// 만성신장병(N18)
				if (diseaseCd.startsWith("N18")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("L0105D1", "만성신장병 - 거절");
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 5배 이내
			if (riderSa > sumAssured * 5) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("L0105R1", rider.getRiderNm() + " 가입금액이 주계약의 5배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 20일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 20) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("L0105R2", "고지 입원일수 20일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}

			// 소액암 진단특약은 갑상선 부담보와 중복 가입 불가
			if ("R60004".equals(rider.getRiderCd()) && hasExclusion(result, "T01")) {
				escalate(result, UwConst.RESULT_COND);
				result.addReason("L0105R3", "갑상선 부담보 - 소액암진단특약 가입 제한");
			}
		}

		if (riderCnt > 12) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("L0105R9", "특약 가입 개수 초과 (12개)");
		}

		if (riderDeathSum > 0 && insAge >= 60) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("L0105R8", "60세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 비흡연 우량체 : 비흡연 + BMI 18.5~25 + 50세 미만 + 고지 없음 */
		if (!"Y".equals(vo.getSmokeYn()) && insAge < 50 && countDisclosure(discList) == 0) {
			double bmi = calcBmi(vo.getHeightCm(), vo.getWeightKg());
			if (bmi >= 18.5 && bmi < 25.0 && UwConst.GRADE_STD.equals(result.getGradeCd())) {
				result.setGradeCd(UwConst.GRADE_PREFER);
				result.addReason("L0105P1", "비흡연 우량체");
			}
		} else if ("Y".equals(vo.getSmokeYn()) && insAge >= 50) {
			result.addExtraRate(15);
			result.addReason("L0105P2", "흡연자 50세 이상 - 할증 15%");
		}

		/* 경영인정기 : 계약자는 법인, 피보험자는 대표이사/임원 - 재무제표 필수 */
		result.addRequiredDoc(UwConst.DOC_INCOME, "법인 재무제표(최근 3년)");
		if (sumAssured > CmmUtil.toLong(vo.getAnnualIncome()) * 10000L * 50) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("L0105P3", "경영인 연소득 50배 초과 가입");
		}

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * (무)누리간편종신보험 (L0106) 심사
	 * <pre>
	 * - 상품분류 : 종신
	 * - 가입나이 : 35 ~ 75세
	 * - 최대가입금액 : 30,000만원
	 * - 판매기간 : 20190601 ~ 99991231
	 * - 심사구분 : 간편심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	private void judgeL0106(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeL0106";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 35 && insAge <= 75;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("L010601", "가입나이 범위 외 (35~75세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 39) {
			maxSa = 300000000L;
		} else if (insAge <= 49) {
			maxSa = 300000000L;
		} else if (insAge <= 59) {
			maxSa = 180000000L;
		} else if (insAge <= 69) {
			maxSa = 90000000L;
		} else {
			maxSa = 40000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("L010608", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// [간편심사] 3개 고지항목만 확인한다. 하나라도 '예'이면 거절 (질병코드 판정 안 함)
				if ("S01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("L0106S1", "[간편] 3개월 이내 입원/수술/추가검사 소견 - 거절");
				} else if ("S02".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("L0106S2", "[간편] 2년 이내 입원/수술 - 거절");
				} else if ("S03".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("L0106S3", "[간편] 5년 이내 암 진단/입원/수술 - 거절");
				} else if (discItemCd.startsWith("Q")) {
					// 간편심사 상품에 일반 고지가 들어온 경우 무시 (청약서 양식 혼용)
					LOGGER.warn(methodNm + " 간편심사 상품 일반고지 무시 : " + discItemCd);
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 3배 이내
			if (riderSa > sumAssured * 3) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("L0106R1", rider.getRiderNm() + " 가입금액이 주계약의 3배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 20일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 20) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("L0106R2", "고지 입원일수 20일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}

			// 소액암 진단특약은 갑상선 부담보와 중복 가입 불가
			if ("R60004".equals(rider.getRiderCd()) && hasExclusion(result, "T01")) {
				escalate(result, UwConst.RESULT_COND);
				result.addReason("L0106R3", "갑상선 부담보 - 소액암진단특약 가입 제한");
			}
		}

		if (riderCnt > 12) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("L0106R9", "특약 가입 개수 초과 (12개)");
		}

		if (riderDeathSum > 0 && insAge >= 60) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("L0106R8", "60세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */


		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * (무)누리든든정기보험 (L0201) 심사
	 * <pre>
	 * - 상품분류 : 정기
	 * - 가입나이 : 15 ~ 60세
	 * - 최대가입금액 : 100,000만원
	 * - 판매기간 : 20110301 ~ 99991231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	private void judgeL0201(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeL0201";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 15 && insAge <= 60;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("L020101", "가입나이 범위 외 (15~60세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 19) {
			maxSa = 200000000L;
		} else if (insAge <= 29) {
			maxSa = 600000000L;
		} else if (insAge <= 39) {
			maxSa = 1000000000L;
		} else if (insAge <= 49) {
			maxSa = 1000000000L;
		} else if (insAge <= 59) {
			maxSa = 600000000L;
		} else {
			maxSa = 300000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("L020108", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("L020102", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("L020103", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q06 : 장애 상태 -> 상해 관련 특약 제외
				if ("Q06".equals(discItemCd)) {
					for (NbRiderVO r : riderList) {
						if (UwConst.RIDER_INJURY.equals(r.getRiderTypeCd())) {
							escalate(result, UwConst.RESULT_COND);
							result.addExclusion("X01", "장해부위", 99, r.getRiderCd());
							result.addReason("L020104", "장해 상태 - " + r.getRiderNm() + " 장해부위 부담보");
						}
					}
				}

				// 허혈성심장질환(I20~I25), 뇌혈관질환(I60~I69)
				if ((diseaseCd.startsWith("I2") && diseaseCd.compareTo("I26") < 0) || diseaseCd.startsWith("I6")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("L0201C1", "심뇌혈관질환 이력 - 거절");
					continue;
				}

				// 우울증/불안장애(F32~F41)
				if (diseaseCd.startsWith("F3") || diseaseCd.startsWith("F41")) {
					if (CmmUtil.toInt(disc.getHospitalDays()) > 0) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L020181", "정신질환 입원 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_QUESTION, "정신질환 추가질문서");
						result.addReason("L020182", "우울증/불안장애 통원치료 - 추가질문서");
					}
					continue;
				}

				// 간질환(K70~K77) : 간경화(K74)는 거절, 지방간/간염은 경과에 따라 판정
				if (diseaseCd.startsWith("K7") && diseaseCd.compareTo("K78") < 0) {
					if (diseaseCd.startsWith("K74") || diseaseCd.startsWith("K72")) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L020141", "간경화/간부전 - 거절");
					} else if (diseaseCd.startsWith("K70") && "3".compareTo(CmmUtil.nvl(vo.getDrinkCd(), "0")) <= 0) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L020142", "알콜성 간질환 + 과음 - 거절");
					} else if (getElapsedYear(disc.getTreatEndDt(), vo.getContDt()) < 3) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_MEDICAL, "간기능 검사(AST/ALT/GGT)");
						result.addReason("L020143", "간질환 치료종료 3년 미경과 - 간기능검사 후 판정");
					}
					continue;
				}

				// 만성신장병(N18)
				if (diseaseCd.startsWith("N18")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("L0201D1", "만성신장병 - 거절");
					continue;
				}

				// 암(C00~C97), 상피내암(D00~D09) 이력
				if (diseaseCd.startsWith("C") || (diseaseCd.startsWith("D0") && diseaseCd.compareTo("D10") < 0)) {
					int elapsedYy = getElapsedYear(disc.getTreatEndDt(), vo.getContDt());
					if (elapsedYy < 10) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L020161", "암 치료종료 후 10년 미경과 - 거절");
					} else if ("Y".equals(disc.getRecurYn())) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L020162", "암 재발 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_TREAT, "암 완치 확인 진료기록");
						result.addReason("L020163", "암 치료종료 10년 경과 - 진료기록 확인 후 판정");
					}
					continue;
				}

				// 당뇨(E10~E14) : 인슐린 치료 또는 합병증은 거절, 경구약 조절은 할증
				if (diseaseCd.startsWith("E1") && diseaseCd.compareTo("E15") < 0) {
					if (diseaseCd.startsWith("E10")) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L020121", "제1형 당뇨 - 거절");
					} else if ("Y".equals(disc.getSurgeryYn()) || CmmUtil.toInt(disc.getHospitalDays()) > 7) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L020122", "당뇨 합병증(입원/수술) - 거절");
					} else if (insAge < 50) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_MEDICAL, "50세 미만 당뇨 - 당화혈색소 검사");
						result.addReason("L020123", "50세 미만 당뇨 - 검진 후 판정");
					} else {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(50);
						result.addReason("L020124", "제2형 당뇨 경구약 조절 - 할증 50%");
					}
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 3배 이내
			if (riderSa > sumAssured * 3) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("L0201R1", rider.getRiderNm() + " 가입금액이 주계약의 3배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 14일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 14) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("L0201R2", "고지 입원일수 14일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}
		}

		if (riderCnt > 10) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("L0201R9", "특약 가입 개수 초과 (10개)");
		}

		if (riderDeathSum > 0 && insAge >= 55) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("L0201R8", "55세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 비흡연 우량체 : 비흡연 + BMI 18.5~25 + 50세 미만 + 고지 없음 */
		if (!"Y".equals(vo.getSmokeYn()) && insAge < 50 && countDisclosure(discList) == 0) {
			double bmi = calcBmi(vo.getHeightCm(), vo.getWeightKg());
			if (bmi >= 18.5 && bmi < 25.0 && UwConst.GRADE_STD.equals(result.getGradeCd())) {
				result.setGradeCd(UwConst.GRADE_PREFER);
				result.addReason("L0201P1", "비흡연 우량체");
			}
		} else if ("Y".equals(vo.getSmokeYn()) && insAge >= 50) {
			result.addExtraRate(20);
			result.addReason("L0201P2", "흡연자 50세 이상 - 할증 20%");
		}

		// 2013.11.18 오지은 CSR-2013-0601 : 고액 가입 시 건강검진 기준 강화
		if (insAge >= 55 && sumAssured >= 200000000L) {
			result.addRequiredDoc(UwConst.DOC_MEDICAL, "55세 이상 고액 가입 건강검진");
		}

		// 2018.05.10 강민호 CSR-2018-0562 기존 로직 주석처리 (상품 개정)
		// if (insAge > 65 && sumAssured > 100000000L) {
		//     result.addReason("L0201Z1", "65세 초과 고액 가입 보류");
		//     result.setResultCd(UwConst.RESULT_HOLD);
		// }
		// if ("Y".equals(vo.getSmokeYn())) {
		//     result.addExtraRate(10);
		// }

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * (무)누리가족사랑정기보험 (L0202) 심사
	 * <pre>
	 * - 상품분류 : 정기
	 * - 가입나이 : 20 ~ 60세
	 * - 최대가입금액 : 100,000만원
	 * - 판매기간 : 20130101 ~ 20201231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	private void judgeL0202(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeL0202";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 20 && insAge <= 60;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("L020201", "가입나이 범위 외 (20~60세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 29) {
			maxSa = 600000000L;
		} else if (insAge <= 39) {
			maxSa = 1000000000L;
		} else if (insAge <= 49) {
			maxSa = 1000000000L;
		} else if (insAge <= 59) {
			maxSa = 600000000L;
		} else {
			maxSa = 300000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("L020208", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("L020202", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("L020203", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q06 : 장애 상태 -> 상해 관련 특약 제외
				if ("Q06".equals(discItemCd)) {
					for (NbRiderVO r : riderList) {
						if (UwConst.RIDER_INJURY.equals(r.getRiderTypeCd())) {
							escalate(result, UwConst.RESULT_COND);
							result.addExclusion("X01", "장해부위", 99, r.getRiderCd());
							result.addReason("L020204", "장해 상태 - " + r.getRiderNm() + " 장해부위 부담보");
						}
					}
				}

				// Q08 : 위험 취미 -> 상해 할증
				if ("Q08".equals(discItemCd)) {
					result.addExtraRate(25);
					result.addReason("L020205", "위험 취미 - 상해 할증 25%");
				}

				// Q11 : 임신 -> 출산 관련 입원/수술 부담보
				if ("Q11".equals(discItemCd) && "2".equals(vo.getSexCd())) {
					result.addExclusion("P01", "임신·출산", 1, "");
					result.addReason("L020206", "임신중 - 임신·출산 관련 1년 부담보");
				}

				// 허혈성심장질환(I20~I25), 뇌혈관질환(I60~I69)
				if ((diseaseCd.startsWith("I2") && diseaseCd.compareTo("I26") < 0) || diseaseCd.startsWith("I6")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("L0202C1", "심뇌혈관질환 이력 - 거절");
					continue;
				}

				// 당뇨(E10~E14) : 인슐린 치료 또는 합병증은 거절, 경구약 조절은 할증
				if (diseaseCd.startsWith("E1") && diseaseCd.compareTo("E15") < 0) {
					if (diseaseCd.startsWith("E10")) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L020221", "제1형 당뇨 - 거절");
					} else if ("Y".equals(disc.getSurgeryYn()) || CmmUtil.toInt(disc.getHospitalDays()) > 7) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L020222", "당뇨 합병증(입원/수술) - 거절");
					} else if (insAge < 40) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_MEDICAL, "40세 미만 당뇨 - 당화혈색소 검사");
						result.addReason("L020223", "40세 미만 당뇨 - 검진 후 판정");
					} else {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(50);
						result.addReason("L020224", "제2형 당뇨 경구약 조절 - 할증 50%");
					}
					continue;
				}

				// 천식(J45) : 입원 이력 있으면 할증
				if (diseaseCd.startsWith("J45")) {
					if (CmmUtil.toInt(disc.getHospitalDays()) > 0) {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(25);
						result.addReason("L020291", "천식 입원 이력 - 할증 25%");
					}
					continue;
				}

				// 만성신장병(N18)
				if (diseaseCd.startsWith("N18")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("L0202D1", "만성신장병 - 거절");
					continue;
				}

				// 추간판탈출증(M50~M51) : 척추 부담보
				if (diseaseCd.startsWith("M50") || diseaseCd.startsWith("M51")) {
					int exclYy = "Y".equals(disc.getSurgeryYn()) ? 5 : 3;
					result.addExclusion("S01", "척추(경추/요추)", exclYy, "");
					result.addReason("L020271", "디스크 - 척추 " + exclYy + "년 부담보");
					continue;
				}

				// 백내장(H25~H26) : 눈 부담보 (수술 예정이면 보류)
				if (diseaseCd.startsWith("H25") || diseaseCd.startsWith("H26")) {
					if ("Q01".equals(discItemCd)) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addReason("L0202B1", "백내장 수술 예정 - 수술 후 재청약");
					} else {
						result.addExclusion("E01", "눈(수정체)", 1, "");
						result.addReason("L0202B2", "백내장 - 눈 1년 부담보");
					}
					continue;
				}

				// 암(C00~C97), 상피내암(D00~D09) 이력
				if (diseaseCd.startsWith("C") || (diseaseCd.startsWith("D0") && diseaseCd.compareTo("D10") < 0)) {
					int elapsedYy = getElapsedYear(disc.getTreatEndDt(), vo.getContDt());
					if (elapsedYy < 10) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L020261", "암 치료종료 후 10년 미경과 - 거절");
					} else if ("Y".equals(disc.getRecurYn())) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L020262", "암 재발 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_TREAT, "암 완치 확인 진료기록");
						result.addReason("L020263", "암 치료종료 10년 경과 - 진료기록 확인 후 판정");
					}
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 3배 이내
			if (riderSa > sumAssured * 3) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("L0202R1", rider.getRiderNm() + " 가입금액이 주계약의 3배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 14일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 14) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("L0202R2", "고지 입원일수 14일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}
		}

		if (riderCnt > 15) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("L0202R9", "특약 가입 개수 초과 (15개)");
		}

		if (riderDeathSum > 0 && insAge >= 60) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("L0202R8", "60세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 비흡연 우량체 : 비흡연 + BMI 18.5~25 + 50세 미만 + 고지 없음 */
		if (!"Y".equals(vo.getSmokeYn()) && insAge < 50 && countDisclosure(discList) == 0) {
			double bmi = calcBmi(vo.getHeightCm(), vo.getWeightKg());
			if (bmi >= 18.5 && bmi < 25.0 && UwConst.GRADE_STD.equals(result.getGradeCd())) {
				result.setGradeCd(UwConst.GRADE_PREFER);
				result.addReason("L0202P1", "비흡연 우량체");
			}
		} else if ("Y".equals(vo.getSmokeYn()) && insAge >= 40) {
			result.addExtraRate(15);
			result.addReason("L0202P2", "흡연자 40세 이상 - 할증 15%");
		}

		// 2020.07.07 최동욱 CSR-2020-0557 기존 로직 주석처리 (상품 개정)
		// if (insAge > 55 && sumAssured > 100000000L) {
		//     result.addReason("L0202Z1", "55세 초과 고액 가입 보류");
		//     result.setResultCd(UwConst.RESULT_HOLD);
		// }
		// if ("Y".equals(vo.getSmokeYn())) {
		//     result.addExtraRate(10);
		// }

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * (무)누리체증형정기보험 (L0203) 심사
	 * <pre>
	 * - 상품분류 : 정기
	 * - 가입나이 : 20 ~ 55세
	 * - 최대가입금액 : 50,000만원
	 * - 판매기간 : 20160101 ~ 99991231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	private void judgeL0203(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeL0203";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 20 && insAge <= 55;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("L020301", "가입나이 범위 외 (20~55세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 29) {
			maxSa = 300000000L;
		} else if (insAge <= 39) {
			maxSa = 500000000L;
		} else if (insAge <= 49) {
			maxSa = 500000000L;
		} else {
			maxSa = 300000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("L020308", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("L020302", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("L020303", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q08 : 위험 취미 -> 상해 할증
				if ("Q08".equals(discItemCd)) {
					result.addExtraRate(25);
					result.addReason("L020305", "위험 취미 - 상해 할증 25%");
				}

				// Q11 : 임신 -> 출산 관련 입원/수술 부담보
				if ("Q11".equals(discItemCd) && "2".equals(vo.getSexCd())) {
					result.addExclusion("P01", "임신·출산", 1, "");
					result.addReason("L020306", "임신중 - 임신·출산 관련 1년 부담보");
				}

				// 허혈성심장질환(I20~I25), 뇌혈관질환(I60~I69)
				if ((diseaseCd.startsWith("I2") && diseaseCd.compareTo("I26") < 0) || diseaseCd.startsWith("I6")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("L0203C1", "심뇌혈관질환 이력 - 거절");
					continue;
				}

				// 우울증/불안장애(F32~F41)
				if (diseaseCd.startsWith("F3") || diseaseCd.startsWith("F41")) {
					if (CmmUtil.toInt(disc.getHospitalDays()) > 0) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L020381", "정신질환 입원 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_QUESTION, "정신질환 추가질문서");
						result.addReason("L020382", "우울증/불안장애 통원치료 - 추가질문서");
					}
					continue;
				}

				// 추간판탈출증(M50~M51) : 척추 부담보
				if (diseaseCd.startsWith("M50") || diseaseCd.startsWith("M51")) {
					int exclYy = "Y".equals(disc.getSurgeryYn()) ? 5 : 3;
					result.addExclusion("S01", "척추(경추/요추)", exclYy, "");
					result.addReason("L020371", "디스크 - 척추 " + exclYy + "년 부담보");
					continue;
				}

				// 고혈압(I10~I15) : 투약 여부, 진단 후 경과기간, 연령에 따라 판정
				if (diseaseCd.startsWith("I1") && diseaseCd.compareTo("I16") < 0) {
					int elapsedYy = getElapsedYear(disc.getDiagDt(), vo.getContDt());
					if ("Y".equals(disc.getMedicineYn())) {
						if (insAge >= 45) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(50);
							result.addReason("L020311", "고혈압 투약중 45세 이상 - 할증 50%");
						} else if (elapsedYy < 3) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(75);
							result.addReason("L020312", "고혈압 진단 3년 미경과 투약중 - 할증 75%");
						} else {
							result.addReason("L020313", "고혈압 투약 조절중 - 표준체 인수");
						}
					} else if (elapsedYy < 1) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_DIAG, "고혈압 최근 진단 - 진단서/혈압측정기록");
						result.addReason("L020314", "고혈압 1년 이내 진단, 무투약 - 보류");
					}
					continue;
				}

				// 위궤양/십이지장궤양(K25~K28) : 위·십이지장 부담보
				if (diseaseCd.startsWith("K25") || diseaseCd.startsWith("K26") || diseaseCd.startsWith("K27")) {
					result.addExclusion("G01", "위·십이지장", 1, "");
					result.addReason("L0203A1", "위궤양 - 위·십이지장 1년 부담보");
					continue;
				}

				// 만성신장병(N18)
				if (diseaseCd.startsWith("N18")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("L0203D1", "만성신장병 - 거절");
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 2배 이내
			if (riderSa > sumAssured * 2) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("L0203R1", rider.getRiderNm() + " 가입금액이 주계약의 2배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 14일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 14) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("L0203R2", "고지 입원일수 14일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}
		}

		if (riderCnt > 12) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("L0203R9", "특약 가입 개수 초과 (12개)");
		}

		if (riderDeathSum > 0 && insAge >= 60) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("L0203R8", "60세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 비흡연 우량체 : 비흡연 + BMI 18.5~25 + 50세 미만 + 고지 없음 */
		if (!"Y".equals(vo.getSmokeYn()) && insAge < 50 && countDisclosure(discList) == 0) {
			double bmi = calcBmi(vo.getHeightCm(), vo.getWeightKg());
			if (bmi >= 18.5 && bmi < 25.0 && UwConst.GRADE_STD.equals(result.getGradeCd())) {
				result.setGradeCd(UwConst.GRADE_PREFER);
				result.addReason("L0203P1", "비흡연 우량체");
			}
		} else if ("Y".equals(vo.getSmokeYn()) && insAge >= 40) {
			result.addExtraRate(15);
			result.addReason("L0203P2", "흡연자 40세 이상 - 할증 15%");
		}

		// 2013.03.22 서준호 CSR-2013-0010 : 고액 가입 시 건강검진 기준 강화
		if (insAge >= 50 && sumAssured >= 200000000L) {
			result.addRequiredDoc(UwConst.DOC_MEDICAL, "50세 이상 고액 가입 건강검진");
		}

		// 2021.03.18 강민호 CSR-2021-0660 기존 로직 주석처리 (상품 개정)
		// if (insAge > 55 && sumAssured > 100000000L) {
		//     result.addReason("L0203Z1", "55세 초과 고액 가입 보류");
		//     result.setResultCd(UwConst.RESULT_HOLD);
		// }
		// if ("Y".equals(vo.getSmokeYn())) {
		//     result.addExtraRate(10);
		// }

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * (무)누리온라인정기보험 (L0204) 심사
	 * <pre>
	 * - 상품분류 : 정기
	 * - 가입나이 : 19 ~ 55세
	 * - 최대가입금액 : 30,000만원
	 * - 판매기간 : 20170901 ~ 99991231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	private void judgeL0204(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeL0204";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 19 && insAge <= 55;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("L020401", "가입나이 범위 외 (19~55세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 19) {
			maxSa = 60000000L;
		} else if (insAge <= 29) {
			maxSa = 180000000L;
		} else if (insAge <= 39) {
			maxSa = 300000000L;
		} else if (insAge <= 49) {
			maxSa = 300000000L;
		} else {
			maxSa = 180000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("L020408", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("L020402", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("L020403", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q06 : 장애 상태 -> 상해 관련 특약 제외
				if ("Q06".equals(discItemCd)) {
					for (NbRiderVO r : riderList) {
						if (UwConst.RIDER_INJURY.equals(r.getRiderTypeCd())) {
							escalate(result, UwConst.RESULT_COND);
							result.addExclusion("X01", "장해부위", 99, r.getRiderCd());
							result.addReason("L020404", "장해 상태 - " + r.getRiderNm() + " 장해부위 부담보");
						}
					}
				}

				// Q11 : 임신 -> 출산 관련 입원/수술 부담보
				if ("Q11".equals(discItemCd) && "2".equals(vo.getSexCd())) {
					result.addExclusion("P01", "임신·출산", 1, "");
					result.addReason("L020406", "임신중 - 임신·출산 관련 1년 부담보");
				}

				// 허혈성심장질환(I20~I25), 뇌혈관질환(I60~I69)
				if ((diseaseCd.startsWith("I2") && diseaseCd.compareTo("I26") < 0) || diseaseCd.startsWith("I6")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("L0204C1", "심뇌혈관질환 이력 - 거절");
					continue;
				}

				// 당뇨(E10~E14) : 인슐린 치료 또는 합병증은 거절, 경구약 조절은 할증
				if (diseaseCd.startsWith("E1") && diseaseCd.compareTo("E15") < 0) {
					if (diseaseCd.startsWith("E10")) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L020421", "제1형 당뇨 - 거절");
					} else if ("Y".equals(disc.getSurgeryYn()) || CmmUtil.toInt(disc.getHospitalDays()) > 7) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L020422", "당뇨 합병증(입원/수술) - 거절");
					} else if (insAge < 50) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_MEDICAL, "50세 미만 당뇨 - 당화혈색소 검사");
						result.addReason("L020423", "50세 미만 당뇨 - 검진 후 판정");
					} else {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(75);
						result.addReason("L020424", "제2형 당뇨 경구약 조절 - 할증 75%");
					}
					continue;
				}

				// 추간판탈출증(M50~M51) : 척추 부담보
				if (diseaseCd.startsWith("M50") || diseaseCd.startsWith("M51")) {
					int exclYy = "Y".equals(disc.getSurgeryYn()) ? 5 : 3;
					result.addExclusion("S01", "척추(경추/요추)", exclYy, "");
					result.addReason("L020471", "디스크 - 척추 " + exclYy + "년 부담보");
					continue;
				}

				// 고지혈증(E78) : 투약 조절중이면 표준체
				if (diseaseCd.startsWith("E78")) {
					result.addReason("L020431", "고지혈증 - 표준체");
					continue;
				}

				// 만성신장병(N18)
				if (diseaseCd.startsWith("N18")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("L0204D1", "만성신장병 - 거절");
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 1배 이내
			if (riderSa > sumAssured * 1) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("L0204R1", rider.getRiderNm() + " 가입금액이 주계약의 1배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 30일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 30) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("L0204R2", "고지 입원일수 30일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}
		}

		if (riderCnt > 15) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("L0204R9", "특약 가입 개수 초과 (15개)");
		}

		if (riderDeathSum > 0 && insAge >= 50) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("L0204R8", "50세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 비흡연 우량체 : 비흡연 + BMI 18.5~25 + 50세 미만 + 고지 없음 */
		if (!"Y".equals(vo.getSmokeYn()) && insAge < 50 && countDisclosure(discList) == 0) {
			double bmi = calcBmi(vo.getHeightCm(), vo.getWeightKg());
			if (bmi >= 18.5 && bmi < 25.0 && UwConst.GRADE_STD.equals(result.getGradeCd())) {
				result.setGradeCd(UwConst.GRADE_PREFER);
				result.addReason("L0204P1", "비흡연 우량체");
			}
		} else if ("Y".equals(vo.getSmokeYn()) && insAge >= 40) {
			result.addExtraRate(20);
			result.addReason("L0204P2", "흡연자 40세 이상 - 할증 20%");
		}

		/* 온라인(CM) 정기 : 채널 가입한도 1억, 고지 1건이라도 있으면 대면 전환 */
		if (!"03".equals(vo.getChannelCd())) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("L0204P4", "온라인 전용 상품 - 대면 채널 가입 불가");
		}
		if (sumAssured > 100000000L) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("L0204P5", "온라인 채널 가입한도(1억) 초과");
		}
		if (countDisclosure(discList) > 0) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("L0204P6", "온라인 가입 고지 있음 - 대면 심사 전환");
			result.setAutoJudgeYn("N");
		}

		// 2015.08.26 서준호 CSR-2015-0760 기존 로직 주석처리 (상품 개정)
		// if (insAge > 55 && sumAssured > 100000000L) {
		//     result.addReason("L0204Z1", "55세 초과 고액 가입 보류");
		//     result.setResultCd(UwConst.RESULT_HOLD);
		// }
		// if ("Y".equals(vo.getSmokeYn())) {
		//     result.addExtraRate(10);
		// }

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * (무)누리대출안심정기보험 (L0205) 심사
	 * <pre>
	 * - 상품분류 : 정기
	 * - 가입나이 : 20 ~ 65세
	 * - 최대가입금액 : 100,000만원
	 * - 판매기간 : 20190101 ~ 99991231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	private void judgeL0205(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeL0205";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 20 && insAge <= 65;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("L020501", "가입나이 범위 외 (20~65세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 29) {
			maxSa = 600000000L;
		} else if (insAge <= 39) {
			maxSa = 1000000000L;
		} else if (insAge <= 49) {
			maxSa = 1000000000L;
		} else if (insAge <= 59) {
			maxSa = 600000000L;
		} else {
			maxSa = 300000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("L020508", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("L020502", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("L020503", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q06 : 장애 상태 -> 상해 관련 특약 제외
				if ("Q06".equals(discItemCd)) {
					for (NbRiderVO r : riderList) {
						if (UwConst.RIDER_INJURY.equals(r.getRiderTypeCd())) {
							escalate(result, UwConst.RESULT_COND);
							result.addExclusion("X01", "장해부위", 99, r.getRiderCd());
							result.addReason("L020504", "장해 상태 - " + r.getRiderNm() + " 장해부위 부담보");
						}
					}
				}

				// Q08 : 위험 취미 -> 상해 할증
				if ("Q08".equals(discItemCd)) {
					result.addExtraRate(50);
					result.addReason("L020505", "위험 취미 - 상해 할증 50%");
				}

				// Q11 : 임신 -> 출산 관련 입원/수술 부담보
				if ("Q11".equals(discItemCd) && "2".equals(vo.getSexCd())) {
					result.addExclusion("P01", "임신·출산", 1, "");
					result.addReason("L020506", "임신중 - 임신·출산 관련 1년 부담보");
				}

				// 허혈성심장질환(I20~I25), 뇌혈관질환(I60~I69)
				if ((diseaseCd.startsWith("I2") && diseaseCd.compareTo("I26") < 0) || diseaseCd.startsWith("I6")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("L0205C1", "심뇌혈관질환 이력 - 거절");
					continue;
				}

				// 갑상선(E00~E07) : 결절/항진증은 갑상선 부담보
				if (diseaseCd.startsWith("E0") && diseaseCd.compareTo("E08") < 0) {
					result.addExclusion("T01", "갑상선", 5, "");
					result.addReason("L020551", "갑상선 질환 - 갑상선 5년 부담보");
					continue;
				}

				// 백내장(H25~H26) : 눈 부담보 (수술 예정이면 보류)
				if (diseaseCd.startsWith("H25") || diseaseCd.startsWith("H26")) {
					if ("Q01".equals(discItemCd)) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addReason("L0205B1", "백내장 수술 예정 - 수술 후 재청약");
					} else {
						result.addExclusion("E01", "눈(수정체)", 1, "");
						result.addReason("L0205B2", "백내장 - 눈 1년 부담보");
					}
					continue;
				}

				// 위궤양/십이지장궤양(K25~K28) : 위·십이지장 부담보
				if (diseaseCd.startsWith("K25") || diseaseCd.startsWith("K26") || diseaseCd.startsWith("K27")) {
					result.addExclusion("G01", "위·십이지장", 1, "");
					result.addReason("L0205A1", "위궤양 - 위·십이지장 1년 부담보");
					continue;
				}

				// 고지혈증(E78) : 투약 조절중이면 표준체
				if (diseaseCd.startsWith("E78")) {
					result.addReason("L020531", "고지혈증 - 표준체");
					continue;
				}

				// 당뇨(E10~E14) : 인슐린 치료 또는 합병증은 거절, 경구약 조절은 할증
				if (diseaseCd.startsWith("E1") && diseaseCd.compareTo("E15") < 0) {
					if (diseaseCd.startsWith("E10")) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L020521", "제1형 당뇨 - 거절");
					} else if ("Y".equals(disc.getSurgeryYn()) || CmmUtil.toInt(disc.getHospitalDays()) > 7) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L020522", "당뇨 합병증(입원/수술) - 거절");
					} else if (insAge < 40) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_MEDICAL, "40세 미만 당뇨 - 당화혈색소 검사");
						result.addReason("L020523", "40세 미만 당뇨 - 검진 후 판정");
					} else {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(75);
						result.addReason("L020524", "제2형 당뇨 경구약 조절 - 할증 75%");
					}
					continue;
				}

				// 만성신장병(N18)
				if (diseaseCd.startsWith("N18")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("L0205D1", "만성신장병 - 거절");
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 2배 이내
			if (riderSa > sumAssured * 2) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("L0205R1", rider.getRiderNm() + " 가입금액이 주계약의 2배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 20일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 20) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("L0205R2", "고지 입원일수 20일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}
		}

		if (riderCnt > 12) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("L0205R9", "특약 가입 개수 초과 (12개)");
		}

		if (riderDeathSum > 0 && insAge >= 55) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("L0205R8", "55세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 비흡연 우량체 : 비흡연 + BMI 18.5~25 + 50세 미만 + 고지 없음 */
		if (!"Y".equals(vo.getSmokeYn()) && insAge < 50 && countDisclosure(discList) == 0) {
			double bmi = calcBmi(vo.getHeightCm(), vo.getWeightKg());
			if (bmi >= 18.5 && bmi < 25.0 && UwConst.GRADE_STD.equals(result.getGradeCd())) {
				result.setGradeCd(UwConst.GRADE_PREFER);
				result.addReason("L0205P1", "비흡연 우량체");
			}
		} else if ("Y".equals(vo.getSmokeYn()) && insAge >= 45) {
			result.addExtraRate(15);
			result.addReason("L0205P2", "흡연자 45세 이상 - 할증 15%");
		}

		// 2022.11.10 이정민 CSR-2022-0139 : 고액 가입 시 건강검진 기준 강화
		if (insAge >= 45 && sumAssured >= 100000000L) {
			result.addRequiredDoc(UwConst.DOC_MEDICAL, "45세 이상 고액 가입 건강검진");
		}

		// 2019.10.15 황보람 CSR-2019-0662 기존 로직 주석처리 (상품 개정)
		// if (insAge > 55 && sumAssured > 100000000L) {
		//     result.addReason("L0205Z1", "55세 초과 고액 가입 보류");
		//     result.setResultCd(UwConst.RESULT_HOLD);
		// }
		// if ("Y".equals(vo.getSmokeYn())) {
		//     result.addExtraRate(10);
		// }

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * (무)누리암보험 (H0301) 심사
	 * <pre>
	 * - 상품분류 : 암
	 * - 가입나이 : 0 ~ 65세
	 * - 최대가입금액 : 5,000만원
	 * - 판매기간 : 20110301 ~ 20171231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	private void judgeH0301(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeH0301";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 0 && insAge <= 65;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H030101", "가입나이 범위 외 (0~65세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 19) {
			maxSa = 10000000L;
		} else if (insAge <= 29) {
			maxSa = 30000000L;
		} else if (insAge <= 39) {
			maxSa = 50000000L;
		} else if (insAge <= 49) {
			maxSa = 50000000L;
		} else if (insAge <= 59) {
			maxSa = 30000000L;
		} else {
			maxSa = 10000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("H030108", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("H030102", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("H030103", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q08 : 위험 취미 -> 상해 할증
				if ("Q08".equals(discItemCd)) {
					result.addExtraRate(50);
					result.addReason("H030105", "위험 취미 - 상해 할증 50%");
				}

				// Q11 : 임신 -> 출산 관련 입원/수술 부담보
				if ("Q11".equals(discItemCd) && "2".equals(vo.getSexCd())) {
					result.addExclusion("P01", "임신·출산", 1, "");
					result.addReason("H030106", "임신중 - 임신·출산 관련 1년 부담보");
				}

				// 암(C00~C97), 상피내암(D00~D09) 이력
				if (diseaseCd.startsWith("C") || (diseaseCd.startsWith("D0") && diseaseCd.compareTo("D10") < 0)) {
					int elapsedYy = getElapsedYear(disc.getTreatEndDt(), vo.getContDt());
					if (elapsedYy < 5) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H030161", "암 치료종료 후 5년 미경과 - 거절");
					} else if ("Y".equals(disc.getRecurYn())) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H030162", "암 재발 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_TREAT, "암 완치 확인 진료기록");
						result.addReason("H030163", "암 치료종료 5년 경과 - 진료기록 확인 후 판정");
					}
					continue;
				}

				// 갑상선(E00~E07) : 결절/항진증은 갑상선 부담보
				if (diseaseCd.startsWith("E0") && diseaseCd.compareTo("E08") < 0) {
					result.addExclusion("T01", "갑상선", 5, "");
					result.addReason("H030151", "갑상선 질환 - 갑상선 5년 부담보");
					continue;
				}

				// 허혈성심장질환(I20~I25), 뇌혈관질환(I60~I69)
				if ((diseaseCd.startsWith("I2") && diseaseCd.compareTo("I26") < 0) || diseaseCd.startsWith("I6")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0301C1", "심뇌혈관질환 이력 - 거절");
					continue;
				}

				// 만성신장병(N18)
				if (diseaseCd.startsWith("N18")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0301D1", "만성신장병 - 거절");
					continue;
				}

				// 고지혈증(E78) : 투약 조절중이면 표준체
				if (diseaseCd.startsWith("E78")) {
					result.addReason("H030131", "고지혈증 - 표준체");
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 2배 이내
			if (riderSa > sumAssured * 2) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0301R1", rider.getRiderNm() + " 가입금액이 주계약의 2배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 14일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 14) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("H0301R2", "고지 입원일수 14일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}

			// 소액암 진단특약은 갑상선 부담보와 중복 가입 불가
			if ("R60004".equals(rider.getRiderCd()) && hasExclusion(result, "T01")) {
				escalate(result, UwConst.RESULT_COND);
				result.addReason("H0301R3", "갑상선 부담보 - 소액암진단특약 가입 제한");
			}
		}

		if (riderCnt > 15) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("H0301R9", "특약 가입 개수 초과 (15개)");
		}

		if (riderDeathSum > 0 && insAge >= 50) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0301R8", "50세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 암보험 : 가족력은 심사 미반영 (2014 금감원 권고), 면책 90일 안내 */
		result.addReason("H0301P7", "암 보장개시일 : 계약일로부터 90일이 지난 날의 다음날");

		// 2012.05.15 박지영 CSR-2012-0044 기존 로직 주석처리 (상품 개정)
		// if (insAge > 55 && sumAssured > 100000000L) {
		//     result.addReason("H0301Z1", "55세 초과 고액 가입 보류");
		//     result.setResultCd(UwConst.RESULT_HOLD);
		// }
		// if ("Y".equals(vo.getSmokeYn())) {
		//     result.addExtraRate(10);
		// }

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * (무)누리든든암보험 (H0302) 심사
	 * <pre>
	 * - 상품분류 : 암
	 * - 가입나이 : 0 ~ 70세
	 * - 최대가입금액 : 7,000만원
	 * - 판매기간 : 20160101 ~ 99991231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	private void judgeH0302(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeH0302";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 0 && insAge <= 65;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H030201", "가입나이 범위 외 (0~65세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 19) {
			maxSa = 10000000L;
		} else if (insAge <= 29) {
			maxSa = 40000000L;
		} else if (insAge <= 39) {
			maxSa = 70000000L;
		} else if (insAge <= 49) {
			maxSa = 70000000L;
		} else if (insAge <= 59) {
			maxSa = 40000000L;
		} else if (insAge <= 69) {
			maxSa = 20000000L;
		} else {
			maxSa = 10000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("H030208", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("H030202", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("H030203", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q06 : 장애 상태 -> 상해 관련 특약 제외
				if ("Q06".equals(discItemCd)) {
					for (NbRiderVO r : riderList) {
						if (UwConst.RIDER_INJURY.equals(r.getRiderTypeCd())) {
							escalate(result, UwConst.RESULT_COND);
							result.addExclusion("X01", "장해부위", 99, r.getRiderCd());
							result.addReason("H030204", "장해 상태 - " + r.getRiderNm() + " 장해부위 부담보");
						}
					}
				}

				// Q08 : 위험 취미 -> 상해 할증
				if ("Q08".equals(discItemCd)) {
					result.addExtraRate(25);
					result.addReason("H030205", "위험 취미 - 상해 할증 25%");
				}

				// Q11 : 임신 -> 출산 관련 입원/수술 부담보
				if ("Q11".equals(discItemCd) && "2".equals(vo.getSexCd())) {
					result.addExclusion("P01", "임신·출산", 1, "");
					result.addReason("H030206", "임신중 - 임신·출산 관련 1년 부담보");
				}

				// 암(C00~C97), 상피내암(D00~D09) 이력
				if (diseaseCd.startsWith("C") || (diseaseCd.startsWith("D0") && diseaseCd.compareTo("D10") < 0)) {
					int elapsedYy = getElapsedYear(disc.getTreatEndDt(), vo.getContDt());
					if (elapsedYy < 5) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H030261", "암 치료종료 후 5년 미경과 - 거절");
					} else if ("Y".equals(disc.getRecurYn())) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H030262", "암 재발 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_TREAT, "암 완치 확인 진료기록");
						result.addReason("H030263", "암 치료종료 5년 경과 - 진료기록 확인 후 판정");
					}
					continue;
				}

				// 갑상선(E00~E07) : 결절/항진증은 갑상선 부담보
				if (diseaseCd.startsWith("E0") && diseaseCd.compareTo("E08") < 0) {
					result.addExclusion("T01", "갑상선", 5, "");
					result.addReason("H030251", "갑상선 질환 - 갑상선 5년 부담보");
					continue;
				}

				// 고지혈증(E78) : 투약 조절중이면 표준체
				if (diseaseCd.startsWith("E78")) {
					result.addReason("H030231", "고지혈증 - 표준체");
					continue;
				}

				// 위궤양/십이지장궤양(K25~K28) : 위·십이지장 부담보
				if (diseaseCd.startsWith("K25") || diseaseCd.startsWith("K26") || diseaseCd.startsWith("K27")) {
					result.addExclusion("G01", "위·십이지장", 1, "");
					result.addReason("H0302A1", "위궤양 - 위·십이지장 1년 부담보");
					continue;
				}

				// 당뇨(E10~E14) : 인슐린 치료 또는 합병증은 거절, 경구약 조절은 할증
				if (diseaseCd.startsWith("E1") && diseaseCd.compareTo("E15") < 0) {
					if (diseaseCd.startsWith("E10")) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H030221", "제1형 당뇨 - 거절");
					} else if ("Y".equals(disc.getSurgeryYn()) || CmmUtil.toInt(disc.getHospitalDays()) > 7) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H030222", "당뇨 합병증(입원/수술) - 거절");
					} else if (insAge < 50) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_MEDICAL, "50세 미만 당뇨 - 당화혈색소 검사");
						result.addReason("H030223", "50세 미만 당뇨 - 검진 후 판정");
					} else {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(50);
						result.addReason("H030224", "제2형 당뇨 경구약 조절 - 할증 50%");
					}
					continue;
				}

				// 간질환(K70~K77) : 간경화(K74)는 거절, 지방간/간염은 경과에 따라 판정
				if (diseaseCd.startsWith("K7") && diseaseCd.compareTo("K78") < 0) {
					if (diseaseCd.startsWith("K74") || diseaseCd.startsWith("K72")) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H030241", "간경화/간부전 - 거절");
					} else if (diseaseCd.startsWith("K70") && "3".compareTo(CmmUtil.nvl(vo.getDrinkCd(), "0")) <= 0) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H030242", "알콜성 간질환 + 과음 - 거절");
					} else if (getElapsedYear(disc.getTreatEndDt(), vo.getContDt()) < 3) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_MEDICAL, "간기능 검사(AST/ALT/GGT)");
						result.addReason("H030243", "간질환 치료종료 3년 미경과 - 간기능검사 후 판정");
					}
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 1배 이내
			if (riderSa > sumAssured * 1) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0302R1", rider.getRiderNm() + " 가입금액이 주계약의 1배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 30일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 30) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("H0302R2", "고지 입원일수 30일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}

			// 소액암 진단특약은 갑상선 부담보와 중복 가입 불가
			if ("R60004".equals(rider.getRiderCd()) && hasExclusion(result, "T01")) {
				escalate(result, UwConst.RESULT_COND);
				result.addReason("H0302R3", "갑상선 부담보 - 소액암진단특약 가입 제한");
			}
		}

		if (riderCnt > 10) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("H0302R9", "특약 가입 개수 초과 (10개)");
		}

		if (riderDeathSum > 0 && insAge >= 60) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0302R8", "60세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 암보험 : 가족력은 심사 미반영 (2014 금감원 권고), 면책 90일 안내 */
		result.addReason("H0302P7", "암 보장개시일 : 계약일로부터 90일이 지난 날의 다음날");

		// 2022.10.10 임재현 CSR-2022-0870 기존 로직 주석처리 (상품 개정)
		// if (insAge > 60 && sumAssured > 100000000L) {
		//     result.addReason("H0302Z1", "60세 초과 고액 가입 보류");
		//     result.setResultCd(UwConst.RESULT_HOLD);
		// }
		// if ("Y".equals(vo.getSmokeYn())) {
		//     result.addExtraRate(10);
		// }

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * (무)누리간편암보험 (H0303) 심사
	 * <pre>
	 * - 상품분류 : 암
	 * - 가입나이 : 40 ~ 80세
	 * - 최대가입금액 : 3,000만원
	 * - 판매기간 : 20180701 ~ 99991231
	 * - 심사구분 : 간편심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	private void judgeH0303(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeH0303";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 40 && insAge <= 80;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H030301", "가입나이 범위 외 (40~80세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 49) {
			maxSa = 30000000L;
		} else if (insAge <= 59) {
			maxSa = 10000000L;
		} else if (insAge <= 69) {
			maxSa = 10000000L;
		} else {
			maxSa = 10000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("H030308", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// [간편심사] 3개 고지항목만 확인한다. 하나라도 '예'이면 거절 (질병코드 판정 안 함)
				if ("S01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0303S1", "[간편] 3개월 이내 입원/수술/추가검사 소견 - 거절");
				} else if ("S02".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0303S2", "[간편] 2년 이내 입원/수술 - 거절");
				} else if ("S03".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0303S3", "[간편] 5년 이내 암 진단/입원/수술 - 거절");
				} else if (discItemCd.startsWith("Q")) {
					// 간편심사 상품에 일반 고지가 들어온 경우 무시 (청약서 양식 혼용)
					LOGGER.warn(methodNm + " 간편심사 상품 일반고지 무시 : " + discItemCd);
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 3배 이내
			if (riderSa > sumAssured * 3) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0303R1", rider.getRiderNm() + " 가입금액이 주계약의 3배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 14일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 14) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("H0303R2", "고지 입원일수 14일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}

			// 소액암 진단특약은 갑상선 부담보와 중복 가입 불가
			if ("R60004".equals(rider.getRiderCd()) && hasExclusion(result, "T01")) {
				escalate(result, UwConst.RESULT_COND);
				result.addReason("H0303R3", "갑상선 부담보 - 소액암진단특약 가입 제한");
			}
		}

		if (riderCnt > 10) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("H0303R9", "특약 가입 개수 초과 (10개)");
		}

		if (riderDeathSum > 0 && insAge >= 55) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0303R8", "55세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 암보험 : 가족력은 심사 미반영 (2014 금감원 권고), 면책 90일 안내 */
		result.addReason("H0303P7", "암 보장개시일 : 계약일로부터 90일이 지난 날의 다음날");

		// 2022.07.06 강민호 CSR-2022-0648 : 고액 가입 시 건강검진 기준 강화
		if (insAge >= 45 && sumAssured >= 100000000L) {
			result.addRequiredDoc(UwConst.DOC_MEDICAL, "45세 이상 고액 가입 건강검진");
		}

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * (무)누리재진단암보험 (H0304) 심사
	 * <pre>
	 * - 상품분류 : 암
	 * - 가입나이 : 15 ~ 65세
	 * - 최대가입금액 : 5,000만원
	 * - 판매기간 : 20200101 ~ 99991231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	private void judgeH0304(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeH0304";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 15 && insAge <= 65;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H030401", "가입나이 범위 외 (15~65세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 19) {
			maxSa = 10000000L;
		} else if (insAge <= 29) {
			maxSa = 30000000L;
		} else if (insAge <= 39) {
			maxSa = 50000000L;
		} else if (insAge <= 49) {
			maxSa = 50000000L;
		} else if (insAge <= 59) {
			maxSa = 30000000L;
		} else {
			maxSa = 10000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("H030408", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("H030402", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("H030403", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q08 : 위험 취미 -> 상해 할증
				if ("Q08".equals(discItemCd)) {
					result.addExtraRate(50);
					result.addReason("H030405", "위험 취미 - 상해 할증 50%");
				}

				// 암(C00~C97), 상피내암(D00~D09) 이력
				if (diseaseCd.startsWith("C") || (diseaseCd.startsWith("D0") && diseaseCd.compareTo("D10") < 0)) {
					int elapsedYy = getElapsedYear(disc.getTreatEndDt(), vo.getContDt());
					if (elapsedYy < 5) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H030461", "암 치료종료 후 5년 미경과 - 거절");
					} else if ("Y".equals(disc.getRecurYn())) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H030462", "암 재발 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_TREAT, "암 완치 확인 진료기록");
						result.addReason("H030463", "암 치료종료 5년 경과 - 진료기록 확인 후 판정");
					}
					continue;
				}

				// 갑상선(E00~E07) : 결절/항진증은 갑상선 부담보
				if (diseaseCd.startsWith("E0") && diseaseCd.compareTo("E08") < 0) {
					result.addExclusion("T01", "갑상선", 5, "");
					result.addReason("H030451", "갑상선 질환 - 갑상선 5년 부담보");
					continue;
				}

				// 추간판탈출증(M50~M51) : 척추 부담보
				if (diseaseCd.startsWith("M50") || diseaseCd.startsWith("M51")) {
					int exclYy = "Y".equals(disc.getSurgeryYn()) ? 5 : 3;
					result.addExclusion("S01", "척추(경추/요추)", exclYy, "");
					result.addReason("H030471", "디스크 - 척추 " + exclYy + "년 부담보");
					continue;
				}

				// 고혈압(I10~I15) : 투약 여부, 진단 후 경과기간, 연령에 따라 판정
				if (diseaseCd.startsWith("I1") && diseaseCd.compareTo("I16") < 0) {
					int elapsedYy = getElapsedYear(disc.getDiagDt(), vo.getContDt());
					if ("Y".equals(disc.getMedicineYn())) {
						if (insAge >= 50) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(50);
							result.addReason("H030411", "고혈압 투약중 50세 이상 - 할증 50%");
						} else if (elapsedYy < 3) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(75);
							result.addReason("H030412", "고혈압 진단 3년 미경과 투약중 - 할증 75%");
						} else {
							result.addReason("H030413", "고혈압 투약 조절중 - 표준체 인수");
						}
					} else if (elapsedYy < 1) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_DIAG, "고혈압 최근 진단 - 진단서/혈압측정기록");
						result.addReason("H030414", "고혈압 1년 이내 진단, 무투약 - 보류");
					}
					continue;
				}

				// 위궤양/십이지장궤양(K25~K28) : 위·십이지장 부담보
				if (diseaseCd.startsWith("K25") || diseaseCd.startsWith("K26") || diseaseCd.startsWith("K27")) {
					result.addExclusion("G01", "위·십이지장", 1, "");
					result.addReason("H0304A1", "위궤양 - 위·십이지장 1년 부담보");
					continue;
				}

				// 천식(J45) : 입원 이력 있으면 할증
				if (diseaseCd.startsWith("J45")) {
					if (CmmUtil.toInt(disc.getHospitalDays()) > 0) {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(25);
						result.addReason("H030491", "천식 입원 이력 - 할증 25%");
					}
					continue;
				}

				// 백내장(H25~H26) : 눈 부담보 (수술 예정이면 보류)
				if (diseaseCd.startsWith("H25") || diseaseCd.startsWith("H26")) {
					if ("Q01".equals(discItemCd)) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addReason("H0304B1", "백내장 수술 예정 - 수술 후 재청약");
					} else {
						result.addExclusion("E01", "눈(수정체)", 1, "");
						result.addReason("H0304B2", "백내장 - 눈 1년 부담보");
					}
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 3배 이내
			if (riderSa > sumAssured * 3) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0304R1", rider.getRiderNm() + " 가입금액이 주계약의 3배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 14일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 14) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("H0304R2", "고지 입원일수 14일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}

			// 소액암 진단특약은 갑상선 부담보와 중복 가입 불가
			if ("R60004".equals(rider.getRiderCd()) && hasExclusion(result, "T01")) {
				escalate(result, UwConst.RESULT_COND);
				result.addReason("H0304R3", "갑상선 부담보 - 소액암진단특약 가입 제한");
			}
		}

		if (riderCnt > 12) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("H0304R9", "특약 가입 개수 초과 (12개)");
		}

		if (riderDeathSum > 0 && insAge >= 60) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0304R8", "60세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 암보험 : 가족력은 심사 미반영 (2014 금감원 권고), 면책 90일 안내 */
		result.addReason("H0304P7", "암 보장개시일 : 계약일로부터 90일이 지난 날의 다음날");

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * (무)누리표적항암보험 (H0305) 심사
	 * <pre>
	 * - 상품분류 : 암
	 * - 가입나이 : 15 ~ 70세
	 * - 최대가입금액 : 5,000만원
	 * - 판매기간 : 20220401 ~ 99991231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	private void judgeH0305(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeH0305";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 15 && insAge <= 70;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H030501", "가입나이 범위 외 (15~70세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 19) {
			maxSa = 10000000L;
		} else if (insAge <= 29) {
			maxSa = 30000000L;
		} else if (insAge <= 39) {
			maxSa = 50000000L;
		} else if (insAge <= 49) {
			maxSa = 50000000L;
		} else if (insAge <= 59) {
			maxSa = 30000000L;
		} else if (insAge <= 69) {
			maxSa = 10000000L;
		} else {
			maxSa = 10000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("H030508", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("H030502", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("H030503", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q06 : 장애 상태 -> 상해 관련 특약 제외
				if ("Q06".equals(discItemCd)) {
					for (NbRiderVO r : riderList) {
						if (UwConst.RIDER_INJURY.equals(r.getRiderTypeCd())) {
							escalate(result, UwConst.RESULT_COND);
							result.addExclusion("X01", "장해부위", 99, r.getRiderCd());
							result.addReason("H030504", "장해 상태 - " + r.getRiderNm() + " 장해부위 부담보");
						}
					}
				}

				// Q08 : 위험 취미 -> 상해 할증
				if ("Q08".equals(discItemCd)) {
					result.addExtraRate(50);
					result.addReason("H030505", "위험 취미 - 상해 할증 50%");
				}

				// Q11 : 임신 -> 출산 관련 입원/수술 부담보
				if ("Q11".equals(discItemCd) && "2".equals(vo.getSexCd())) {
					result.addExclusion("P01", "임신·출산", 1, "");
					result.addReason("H030506", "임신중 - 임신·출산 관련 1년 부담보");
				}

				// 암(C00~C97), 상피내암(D00~D09) 이력
				if (diseaseCd.startsWith("C") || (diseaseCd.startsWith("D0") && diseaseCd.compareTo("D10") < 0)) {
					int elapsedYy = getElapsedYear(disc.getTreatEndDt(), vo.getContDt());
					if (elapsedYy < 5) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H030561", "암 치료종료 후 5년 미경과 - 거절");
					} else if ("Y".equals(disc.getRecurYn())) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H030562", "암 재발 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_TREAT, "암 완치 확인 진료기록");
						result.addReason("H030563", "암 치료종료 5년 경과 - 진료기록 확인 후 판정");
					}
					continue;
				}

				// 갑상선(E00~E07) : 결절/항진증은 갑상선 부담보
				if (diseaseCd.startsWith("E0") && diseaseCd.compareTo("E08") < 0) {
					result.addExclusion("T01", "갑상선", 5, "");
					result.addReason("H030551", "갑상선 질환 - 갑상선 5년 부담보");
					continue;
				}

				// 허혈성심장질환(I20~I25), 뇌혈관질환(I60~I69)
				if ((diseaseCd.startsWith("I2") && diseaseCd.compareTo("I26") < 0) || diseaseCd.startsWith("I6")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0305C1", "심뇌혈관질환 이력 - 거절");
					continue;
				}

				// 백내장(H25~H26) : 눈 부담보 (수술 예정이면 보류)
				if (diseaseCd.startsWith("H25") || diseaseCd.startsWith("H26")) {
					if ("Q01".equals(discItemCd)) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addReason("H0305B1", "백내장 수술 예정 - 수술 후 재청약");
					} else {
						result.addExclusion("E01", "눈(수정체)", 1, "");
						result.addReason("H0305B2", "백내장 - 눈 1년 부담보");
					}
					continue;
				}

				// 만성신장병(N18)
				if (diseaseCd.startsWith("N18")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0305D1", "만성신장병 - 거절");
					continue;
				}

				// 위궤양/십이지장궤양(K25~K28) : 위·십이지장 부담보
				if (diseaseCd.startsWith("K25") || diseaseCd.startsWith("K26") || diseaseCd.startsWith("K27")) {
					result.addExclusion("G01", "위·십이지장", 1, "");
					result.addReason("H0305A1", "위궤양 - 위·십이지장 1년 부담보");
					continue;
				}

				// 우울증/불안장애(F32~F41)
				if (diseaseCd.startsWith("F3") || diseaseCd.startsWith("F41")) {
					if (CmmUtil.toInt(disc.getHospitalDays()) > 0) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H030581", "정신질환 입원 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_QUESTION, "정신질환 추가질문서");
						result.addReason("H030582", "우울증/불안장애 통원치료 - 추가질문서");
					}
					continue;
				}

				// 고지혈증(E78) : 투약 조절중이면 표준체
				if (diseaseCd.startsWith("E78")) {
					result.addReason("H030531", "고지혈증 - 표준체");
					continue;
				}

				// 간질환(K70~K77) : 간경화(K74)는 거절, 지방간/간염은 경과에 따라 판정
				if (diseaseCd.startsWith("K7") && diseaseCd.compareTo("K78") < 0) {
					if (diseaseCd.startsWith("K74") || diseaseCd.startsWith("K72")) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H030541", "간경화/간부전 - 거절");
					} else if (diseaseCd.startsWith("K70") && "3".compareTo(CmmUtil.nvl(vo.getDrinkCd(), "0")) <= 0) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H030542", "알콜성 간질환 + 과음 - 거절");
					} else if (getElapsedYear(disc.getTreatEndDt(), vo.getContDt()) < 3) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_MEDICAL, "간기능 검사(AST/ALT/GGT)");
						result.addReason("H030543", "간질환 치료종료 3년 미경과 - 간기능검사 후 판정");
					}
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 3배 이내
			if (riderSa > sumAssured * 3) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0305R1", rider.getRiderNm() + " 가입금액이 주계약의 3배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 20일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 20) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("H0305R2", "고지 입원일수 20일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}

			// 소액암 진단특약은 갑상선 부담보와 중복 가입 불가
			if ("R60004".equals(rider.getRiderCd()) && hasExclusion(result, "T01")) {
				escalate(result, UwConst.RESULT_COND);
				result.addReason("H0305R3", "갑상선 부담보 - 소액암진단특약 가입 제한");
			}
		}

		if (riderCnt > 12) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("H0305R9", "특약 가입 개수 초과 (12개)");
		}

		if (riderDeathSum > 0 && insAge >= 60) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0305R8", "60세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 암보험 : 가족력은 심사 미반영 (2014 금감원 권고), 면책 90일 안내 */
		result.addReason("H0305P7", "암 보장개시일 : 계약일로부터 90일이 지난 날의 다음날");

		// 2022.08.08 권혁진 CSR-2022-0625 : 고액 가입 시 건강검진 기준 강화
		if (insAge >= 50 && sumAssured >= 200000000L) {
			result.addRequiredDoc(UwConst.DOC_MEDICAL, "50세 이상 고액 가입 건강검진");
		}

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * (무)누리여성암보험 (H0306) 심사
	 * <pre>
	 * - 상품분류 : 암
	 * - 가입나이 : 15 ~ 65세
	 * - 최대가입금액 : 5,000만원
	 * - 판매기간 : 20140301 ~ 20211231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	private void judgeH0306(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeH0306";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 15 && insAge <= 65;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H030601", "가입나이 범위 외 (15~65세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 19) {
			maxSa = 10000000L;
		} else if (insAge <= 29) {
			maxSa = 30000000L;
		} else if (insAge <= 39) {
			maxSa = 50000000L;
		} else if (insAge <= 49) {
			maxSa = 50000000L;
		} else if (insAge <= 59) {
			maxSa = 30000000L;
		} else {
			maxSa = 10000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("H030608", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("H030602", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("H030603", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q06 : 장애 상태 -> 상해 관련 특약 제외
				if ("Q06".equals(discItemCd)) {
					for (NbRiderVO r : riderList) {
						if (UwConst.RIDER_INJURY.equals(r.getRiderTypeCd())) {
							escalate(result, UwConst.RESULT_COND);
							result.addExclusion("X01", "장해부위", 99, r.getRiderCd());
							result.addReason("H030604", "장해 상태 - " + r.getRiderNm() + " 장해부위 부담보");
						}
					}
				}

				// Q11 : 임신 -> 출산 관련 입원/수술 부담보
				if ("Q11".equals(discItemCd) && "2".equals(vo.getSexCd())) {
					result.addExclusion("P01", "임신·출산", 1, "");
					result.addReason("H030606", "임신중 - 임신·출산 관련 1년 부담보");
				}

				// 암(C00~C97), 상피내암(D00~D09) 이력
				if (diseaseCd.startsWith("C") || (diseaseCd.startsWith("D0") && diseaseCd.compareTo("D10") < 0)) {
					int elapsedYy = getElapsedYear(disc.getTreatEndDt(), vo.getContDt());
					if (elapsedYy < 5) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H030661", "암 치료종료 후 5년 미경과 - 거절");
					} else if ("Y".equals(disc.getRecurYn())) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H030662", "암 재발 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_TREAT, "암 완치 확인 진료기록");
						result.addReason("H030663", "암 치료종료 5년 경과 - 진료기록 확인 후 판정");
					}
					continue;
				}

				// 갑상선(E00~E07) : 결절/항진증은 갑상선 부담보
				if (diseaseCd.startsWith("E0") && diseaseCd.compareTo("E08") < 0) {
					result.addExclusion("T01", "갑상선", 5, "");
					result.addReason("H030651", "갑상선 질환 - 갑상선 5년 부담보");
					continue;
				}

				// 백내장(H25~H26) : 눈 부담보 (수술 예정이면 보류)
				if (diseaseCd.startsWith("H25") || diseaseCd.startsWith("H26")) {
					if ("Q01".equals(discItemCd)) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addReason("H0306B1", "백내장 수술 예정 - 수술 후 재청약");
					} else {
						result.addExclusion("E01", "눈(수정체)", 1, "");
						result.addReason("H0306B2", "백내장 - 눈 1년 부담보");
					}
					continue;
				}

				// 만성신장병(N18)
				if (diseaseCd.startsWith("N18")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0306D1", "만성신장병 - 거절");
					continue;
				}

				// 고혈압(I10~I15) : 투약 여부, 진단 후 경과기간, 연령에 따라 판정
				if (diseaseCd.startsWith("I1") && diseaseCd.compareTo("I16") < 0) {
					int elapsedYy = getElapsedYear(disc.getDiagDt(), vo.getContDt());
					if ("Y".equals(disc.getMedicineYn())) {
						if (insAge >= 50) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(25);
							result.addReason("H030611", "고혈압 투약중 50세 이상 - 할증 25%");
						} else if (elapsedYy < 2) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(50);
							result.addReason("H030612", "고혈압 진단 2년 미경과 투약중 - 할증 50%");
						} else {
							result.addReason("H030613", "고혈압 투약 조절중 - 표준체 인수");
						}
					} else if (elapsedYy < 1) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_DIAG, "고혈압 최근 진단 - 진단서/혈압측정기록");
						result.addReason("H030614", "고혈압 1년 이내 진단, 무투약 - 보류");
					}
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 5배 이내
			if (riderSa > sumAssured * 5) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0306R1", rider.getRiderNm() + " 가입금액이 주계약의 5배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 30일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 30) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("H0306R2", "고지 입원일수 30일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}

			// 소액암 진단특약은 갑상선 부담보와 중복 가입 불가
			if ("R60004".equals(rider.getRiderCd()) && hasExclusion(result, "T01")) {
				escalate(result, UwConst.RESULT_COND);
				result.addReason("H0306R3", "갑상선 부담보 - 소액암진단특약 가입 제한");
			}
		}

		if (riderCnt > 15) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("H0306R9", "특약 가입 개수 초과 (15개)");
		}

		if (riderDeathSum > 0 && insAge >= 55) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0306R8", "55세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 암보험 : 가족력은 심사 미반영 (2014 금감원 권고), 면책 90일 안내 */
		result.addReason("H0306P7", "암 보장개시일 : 계약일로부터 90일이 지난 날의 다음날");

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * (무)누리CI보험 (H0401) 심사
	 * <pre>
	 * - 상품분류 : CI/중대질병
	 * - 가입나이 : 15 ~ 60세
	 * - 최대가입금액 : 20,000만원
	 * - 판매기간 : 20120101 ~ 20191231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	private void judgeH0401(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeH0401";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 15 && insAge <= 60;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H040101", "가입나이 범위 외 (15~60세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 19) {
			maxSa = 40000000L;
		} else if (insAge <= 29) {
			maxSa = 120000000L;
		} else if (insAge <= 39) {
			maxSa = 200000000L;
		} else if (insAge <= 49) {
			maxSa = 200000000L;
		} else if (insAge <= 59) {
			maxSa = 120000000L;
		} else {
			maxSa = 60000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("H040108", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("H040102", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("H040103", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q06 : 장애 상태 -> 상해 관련 특약 제외
				if ("Q06".equals(discItemCd)) {
					for (NbRiderVO r : riderList) {
						if (UwConst.RIDER_INJURY.equals(r.getRiderTypeCd())) {
							escalate(result, UwConst.RESULT_COND);
							result.addExclusion("X01", "장해부위", 99, r.getRiderCd());
							result.addReason("H040104", "장해 상태 - " + r.getRiderNm() + " 장해부위 부담보");
						}
					}
				}

				// Q08 : 위험 취미 -> 상해 할증
				if ("Q08".equals(discItemCd)) {
					result.addExtraRate(50);
					result.addReason("H040105", "위험 취미 - 상해 할증 50%");
				}

				// Q11 : 임신 -> 출산 관련 입원/수술 부담보
				if ("Q11".equals(discItemCd) && "2".equals(vo.getSexCd())) {
					result.addExclusion("P01", "임신·출산", 1, "");
					result.addReason("H040106", "임신중 - 임신·출산 관련 1년 부담보");
				}

				// 허혈성심장질환(I20~I25), 뇌혈관질환(I60~I69)
				if ((diseaseCd.startsWith("I2") && diseaseCd.compareTo("I26") < 0) || diseaseCd.startsWith("I6")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0401C1", "심뇌혈관질환 이력 - 거절");
					continue;
				}

				// 고혈압(I10~I15) : 투약 여부, 진단 후 경과기간, 연령에 따라 판정
				if (diseaseCd.startsWith("I1") && diseaseCd.compareTo("I16") < 0) {
					int elapsedYy = getElapsedYear(disc.getDiagDt(), vo.getContDt());
					if ("Y".equals(disc.getMedicineYn())) {
						if (insAge >= 55) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(25);
							result.addReason("H040111", "고혈압 투약중 55세 이상 - 할증 25%");
						} else if (elapsedYy < 1) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(50);
							result.addReason("H040112", "고혈압 진단 1년 미경과 투약중 - 할증 50%");
						} else {
							result.addReason("H040113", "고혈압 투약 조절중 - 표준체 인수");
						}
					} else if (elapsedYy < 1) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_DIAG, "고혈압 최근 진단 - 진단서/혈압측정기록");
						result.addReason("H040114", "고혈압 1년 이내 진단, 무투약 - 보류");
					}
					continue;
				}

				// 당뇨(E10~E14) : 인슐린 치료 또는 합병증은 거절, 경구약 조절은 할증
				if (diseaseCd.startsWith("E1") && diseaseCd.compareTo("E15") < 0) {
					if (diseaseCd.startsWith("E10")) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H040121", "제1형 당뇨 - 거절");
					} else if ("Y".equals(disc.getSurgeryYn()) || CmmUtil.toInt(disc.getHospitalDays()) > 7) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H040122", "당뇨 합병증(입원/수술) - 거절");
					} else if (insAge < 50) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_MEDICAL, "50세 미만 당뇨 - 당화혈색소 검사");
						result.addReason("H040123", "50세 미만 당뇨 - 검진 후 판정");
					} else {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(75);
						result.addReason("H040124", "제2형 당뇨 경구약 조절 - 할증 75%");
					}
					continue;
				}

				// 간질환(K70~K77) : 간경화(K74)는 거절, 지방간/간염은 경과에 따라 판정
				if (diseaseCd.startsWith("K7") && diseaseCd.compareTo("K78") < 0) {
					if (diseaseCd.startsWith("K74") || diseaseCd.startsWith("K72")) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H040141", "간경화/간부전 - 거절");
					} else if (diseaseCd.startsWith("K70") && "3".compareTo(CmmUtil.nvl(vo.getDrinkCd(), "0")) <= 0) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H040142", "알콜성 간질환 + 과음 - 거절");
					} else if (getElapsedYear(disc.getTreatEndDt(), vo.getContDt()) < 5) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_MEDICAL, "간기능 검사(AST/ALT/GGT)");
						result.addReason("H040143", "간질환 치료종료 5년 미경과 - 간기능검사 후 판정");
					}
					continue;
				}

				// 갑상선(E00~E07) : 결절/항진증은 갑상선 부담보
				if (diseaseCd.startsWith("E0") && diseaseCd.compareTo("E08") < 0) {
					result.addExclusion("T01", "갑상선", 5, "");
					result.addReason("H040151", "갑상선 질환 - 갑상선 5년 부담보");
					continue;
				}

				// 고지혈증(E78) : 투약 조절중이면 표준체
				if (diseaseCd.startsWith("E78")) {
					result.addReason("H040131", "고지혈증 - 표준체");
					continue;
				}

				// 위궤양/십이지장궤양(K25~K28) : 위·십이지장 부담보
				if (diseaseCd.startsWith("K25") || diseaseCd.startsWith("K26") || diseaseCd.startsWith("K27")) {
					result.addExclusion("G01", "위·십이지장", 1, "");
					result.addReason("H0401A1", "위궤양 - 위·십이지장 1년 부담보");
					continue;
				}

				// 만성신장병(N18)
				if (diseaseCd.startsWith("N18")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0401D1", "만성신장병 - 거절");
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 1배 이내
			if (riderSa > sumAssured * 1) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0401R1", rider.getRiderNm() + " 가입금액이 주계약의 1배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 30일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 30) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("H0401R2", "고지 입원일수 30일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}

			// 소액암 진단특약은 갑상선 부담보와 중복 가입 불가
			if ("R60004".equals(rider.getRiderCd()) && hasExclusion(result, "T01")) {
				escalate(result, UwConst.RESULT_COND);
				result.addReason("H0401R3", "갑상선 부담보 - 소액암진단특약 가입 제한");
			}
		}

		if (riderCnt > 12) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("H0401R9", "특약 가입 개수 초과 (12개)");
		}

		if (riderDeathSum > 0 && insAge >= 60) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0401R8", "60세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		// 2015.02.11 오지은 CSR-2015-0126 : 고액 가입 시 건강검진 기준 강화
		if (insAge >= 55 && sumAssured >= 200000000L) {
			result.addRequiredDoc(UwConst.DOC_MEDICAL, "55세 이상 고액 가입 건강검진");
		}

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * (무)누리3대질병보험 (H0402) 심사
	 * <pre>
	 * - 상품분류 : CI/중대질병
	 * - 가입나이 : 15 ~ 65세
	 * - 최대가입금액 : 10,000만원
	 * - 판매기간 : 20170101 ~ 99991231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	private void judgeH0402(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeH0402";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 15 || insAge <= 65;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H040201", "가입나이 범위 외 (15~65세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 19) {
			maxSa = 20000000L;
		} else if (insAge <= 29) {
			maxSa = 60000000L;
		} else if (insAge <= 39) {
			maxSa = 100000000L;
		} else if (insAge <= 49) {
			maxSa = 100000000L;
		} else if (insAge <= 59) {
			maxSa = 60000000L;
		} else {
			maxSa = 30000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("H040208", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("H040202", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("H040203", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q08 : 위험 취미 -> 상해 할증
				if ("Q08".equals(discItemCd)) {
					result.addExtraRate(25);
					result.addReason("H040205", "위험 취미 - 상해 할증 25%");
				}

				// Q11 : 임신 -> 출산 관련 입원/수술 부담보
				if ("Q11".equals(discItemCd) && "2".equals(vo.getSexCd())) {
					result.addExclusion("P01", "임신·출산", 1, "");
					result.addReason("H040206", "임신중 - 임신·출산 관련 1년 부담보");
				}

				// 허혈성심장질환(I20~I25), 뇌혈관질환(I60~I69)
				if ((diseaseCd.startsWith("I2") && diseaseCd.compareTo("I26") < 0) || diseaseCd.startsWith("I6")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0402C1", "심뇌혈관질환 이력 - 거절");
					continue;
				}

				// 고혈압(I10~I15) : 투약 여부, 진단 후 경과기간, 연령에 따라 판정
				if (diseaseCd.startsWith("I1") && diseaseCd.compareTo("I16") < 0) {
					int elapsedYy = getElapsedYear(disc.getDiagDt(), vo.getContDt());
					if ("Y".equals(disc.getMedicineYn())) {
						if (insAge >= 50) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(25);
							result.addReason("H040211", "고혈압 투약중 50세 이상 - 할증 25%");
						} else if (elapsedYy < 2) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(50);
							result.addReason("H040212", "고혈압 진단 2년 미경과 투약중 - 할증 50%");
						} else {
							result.addReason("H040213", "고혈압 투약 조절중 - 표준체 인수");
						}
					} else if (elapsedYy < 1) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_DIAG, "고혈압 최근 진단 - 진단서/혈압측정기록");
						result.addReason("H040214", "고혈압 1년 이내 진단, 무투약 - 보류");
					}
					continue;
				}

				// 당뇨(E10~E14) : 인슐린 치료 또는 합병증은 거절, 경구약 조절은 할증
				if (diseaseCd.startsWith("E1") && diseaseCd.compareTo("E15") < 0) {
					if (diseaseCd.startsWith("E10")) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H040221", "제1형 당뇨 - 거절");
					} else if ("Y".equals(disc.getSurgeryYn()) || CmmUtil.toInt(disc.getHospitalDays()) > 7) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H040222", "당뇨 합병증(입원/수술) - 거절");
					} else if (insAge < 45) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_MEDICAL, "45세 미만 당뇨 - 당화혈색소 검사");
						result.addReason("H040223", "45세 미만 당뇨 - 검진 후 판정");
					} else {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(75);
						result.addReason("H040224", "제2형 당뇨 경구약 조절 - 할증 75%");
					}
					continue;
				}

				// 만성신장병(N18)
				if (diseaseCd.startsWith("N18")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0402D1", "만성신장병 - 거절");
					continue;
				}

				// 암(C00~C97), 상피내암(D00~D09) 이력
				if (diseaseCd.startsWith("C") || (diseaseCd.startsWith("D0") && diseaseCd.compareTo("D10") < 0)) {
					int elapsedYy = getElapsedYear(disc.getTreatEndDt(), vo.getContDt());
					if (elapsedYy < 5) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H040261", "암 치료종료 후 5년 미경과 - 거절");
					} else if ("Y".equals(disc.getRecurYn())) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H040262", "암 재발 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_TREAT, "암 완치 확인 진료기록");
						result.addReason("H040263", "암 치료종료 5년 경과 - 진료기록 확인 후 판정");
					}
					continue;
				}

				// 고지혈증(E78) : 투약 조절중이면 표준체
				if (diseaseCd.startsWith("E78")) {
					result.addReason("H040231", "고지혈증 - 표준체");
					continue;
				}

				// 간질환(K70~K77) : 간경화(K74)는 거절, 지방간/간염은 경과에 따라 판정
				if (diseaseCd.startsWith("K7") && diseaseCd.compareTo("K78") < 0) {
					if (diseaseCd.startsWith("K74") || diseaseCd.startsWith("K72")) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H040241", "간경화/간부전 - 거절");
					} else if (diseaseCd.startsWith("K70") && "3".compareTo(CmmUtil.nvl(vo.getDrinkCd(), "0")) <= 0) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H040242", "알콜성 간질환 + 과음 - 거절");
					} else if (getElapsedYear(disc.getTreatEndDt(), vo.getContDt()) < 5) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_MEDICAL, "간기능 검사(AST/ALT/GGT)");
						result.addReason("H040243", "간질환 치료종료 5년 미경과 - 간기능검사 후 판정");
					}
					continue;
				}

				// 우울증/불안장애(F32~F41)
				if (diseaseCd.startsWith("F3") || diseaseCd.startsWith("F41")) {
					if (CmmUtil.toInt(disc.getHospitalDays()) > 0) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H040281", "정신질환 입원 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_QUESTION, "정신질환 추가질문서");
						result.addReason("H040282", "우울증/불안장애 통원치료 - 추가질문서");
					}
					continue;
				}

				// 갑상선(E00~E07) : 결절/항진증은 갑상선 부담보
				if (diseaseCd.startsWith("E0") && diseaseCd.compareTo("E08") < 0) {
					result.addExclusion("T01", "갑상선", 5, "");
					result.addReason("H040251", "갑상선 질환 - 갑상선 5년 부담보");
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 1배 이내
			if (riderSa > sumAssured * 1) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0402R1", rider.getRiderNm() + " 가입금액이 주계약의 1배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 20일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 20) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("H0402R2", "고지 입원일수 20일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}

			// 소액암 진단특약은 갑상선 부담보와 중복 가입 불가
			if ("R60004".equals(rider.getRiderCd()) && hasExclusion(result, "T01")) {
				escalate(result, UwConst.RESULT_COND);
				result.addReason("H0402R3", "갑상선 부담보 - 소액암진단특약 가입 제한");
			}
		}

		if (riderCnt > 15) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("H0402R9", "특약 가입 개수 초과 (15개)");
		}

		if (riderDeathSum > 0 && insAge >= 50) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0402R8", "50세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */


		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * (무)누리뇌심장든든보험 (H0403) 심사
	 * <pre>
	 * - 상품분류 : CI/중대질병
	 * - 가입나이 : 20 ~ 70세
	 * - 최대가입금액 : 5,000만원
	 * - 판매기간 : 20200701 ~ 99991231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	private void judgeH0403(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeH0403";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 20 && insAge <= 70;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H040301", "가입나이 범위 외 (20~70세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 29) {
			maxSa = 30000000L;
		} else if (insAge <= 39) {
			maxSa = 50000000L;
		} else if (insAge <= 49) {
			maxSa = 50000000L;
		} else if (insAge <= 59) {
			maxSa = 30000000L;
		} else if (insAge <= 69) {
			maxSa = 10000000L;
		} else {
			maxSa = 10000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("H040308", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("H040302", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("H040303", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q11 : 임신 -> 출산 관련 입원/수술 부담보
				if ("Q11".equals(discItemCd) && "2".equals(vo.getSexCd())) {
					result.addExclusion("P01", "임신·출산", 1, "");
					result.addReason("H040306", "임신중 - 임신·출산 관련 1년 부담보");
				}

				// 허혈성심장질환(I20~I25), 뇌혈관질환(I60~I69)
				if ((diseaseCd.startsWith("I2") && diseaseCd.compareTo("I26") < 0) || diseaseCd.startsWith("I6")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0403C1", "심뇌혈관질환 이력 - 거절");
					continue;
				}

				// 고혈압(I10~I15) : 투약 여부, 진단 후 경과기간, 연령에 따라 판정
				if (diseaseCd.startsWith("I1") && diseaseCd.compareTo("I16") < 0) {
					int elapsedYy = getElapsedYear(disc.getDiagDt(), vo.getContDt());
					if ("Y".equals(disc.getMedicineYn())) {
						if (insAge >= 45) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(25);
							result.addReason("H040311", "고혈압 투약중 45세 이상 - 할증 25%");
						} else if (elapsedYy < 3) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(100);
							result.addReason("H040312", "고혈압 진단 3년 미경과 투약중 - 할증 100%");
						} else {
							result.addReason("H040313", "고혈압 투약 조절중 - 표준체 인수");
						}
					} else if (elapsedYy < 1) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_DIAG, "고혈압 최근 진단 - 진단서/혈압측정기록");
						result.addReason("H040314", "고혈압 1년 이내 진단, 무투약 - 보류");
					}
					continue;
				}

				// 당뇨(E10~E14) : 인슐린 치료 또는 합병증은 거절, 경구약 조절은 할증
				if (diseaseCd.startsWith("E1") && diseaseCd.compareTo("E15") < 0) {
					if (diseaseCd.startsWith("E10")) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H040321", "제1형 당뇨 - 거절");
					} else if ("Y".equals(disc.getSurgeryYn()) || CmmUtil.toInt(disc.getHospitalDays()) > 7) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H040322", "당뇨 합병증(입원/수술) - 거절");
					} else if (insAge < 50) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_MEDICAL, "50세 미만 당뇨 - 당화혈색소 검사");
						result.addReason("H040323", "50세 미만 당뇨 - 검진 후 판정");
					} else {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(50);
						result.addReason("H040324", "제2형 당뇨 경구약 조절 - 할증 50%");
					}
					continue;
				}

				// 간질환(K70~K77) : 간경화(K74)는 거절, 지방간/간염은 경과에 따라 판정
				if (diseaseCd.startsWith("K7") && diseaseCd.compareTo("K78") < 0) {
					if (diseaseCd.startsWith("K74") || diseaseCd.startsWith("K72")) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H040341", "간경화/간부전 - 거절");
					} else if (diseaseCd.startsWith("K70") && "3".compareTo(CmmUtil.nvl(vo.getDrinkCd(), "0")) <= 0) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H040342", "알콜성 간질환 + 과음 - 거절");
					} else if (getElapsedYear(disc.getTreatEndDt(), vo.getContDt()) < 3) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_MEDICAL, "간기능 검사(AST/ALT/GGT)");
						result.addReason("H040343", "간질환 치료종료 3년 미경과 - 간기능검사 후 판정");
					}
					continue;
				}

				// 만성신장병(N18)
				if (diseaseCd.startsWith("N18")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0403D1", "만성신장병 - 거절");
					continue;
				}

				// 갑상선(E00~E07) : 결절/항진증은 갑상선 부담보
				if (diseaseCd.startsWith("E0") && diseaseCd.compareTo("E08") < 0) {
					result.addExclusion("T01", "갑상선", 5, "");
					result.addReason("H040351", "갑상선 질환 - 갑상선 5년 부담보");
					continue;
				}

				// 암(C00~C97), 상피내암(D00~D09) 이력
				if (diseaseCd.startsWith("C") || (diseaseCd.startsWith("D0") && diseaseCd.compareTo("D10") < 0)) {
					int elapsedYy = getElapsedYear(disc.getTreatEndDt(), vo.getContDt());
					if (elapsedYy < 5) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H040361", "암 치료종료 후 5년 미경과 - 거절");
					} else if ("Y".equals(disc.getRecurYn())) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H040362", "암 재발 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_TREAT, "암 완치 확인 진료기록");
						result.addReason("H040363", "암 치료종료 5년 경과 - 진료기록 확인 후 판정");
					}
					continue;
				}

				// 백내장(H25~H26) : 눈 부담보 (수술 예정이면 보류)
				if (diseaseCd.startsWith("H25") || diseaseCd.startsWith("H26")) {
					if ("Q01".equals(discItemCd)) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addReason("H0403B1", "백내장 수술 예정 - 수술 후 재청약");
					} else {
						result.addExclusion("E01", "눈(수정체)", 1, "");
						result.addReason("H0403B2", "백내장 - 눈 1년 부담보");
					}
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 3배 이내
			if (riderSa > sumAssured * 3) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0403R1", rider.getRiderNm() + " 가입금액이 주계약의 3배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 30일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 30) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("H0403R2", "고지 입원일수 30일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}

			// 소액암 진단특약은 갑상선 부담보와 중복 가입 불가
			if ("R60004".equals(rider.getRiderCd()) && hasExclusion(result, "T01")) {
				escalate(result, UwConst.RESULT_COND);
				result.addReason("H0403R3", "갑상선 부담보 - 소액암진단특약 가입 제한");
			}
		}

		if (riderCnt > 12) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("H0403R9", "특약 가입 개수 초과 (12개)");
		}

		if (riderDeathSum > 0 && insAge >= 50) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0403R8", "50세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		// 2024.02.18 강민호 CSR-2024-0675 : 고액 가입 시 건강검진 기준 강화
		if (insAge >= 45 && sumAssured >= 200000000L) {
			result.addRequiredDoc(UwConst.DOC_MEDICAL, "45세 이상 고액 가입 건강검진");
		}

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * (무)누리간편3대질병보험 (H0404) 심사
	 * <pre>
	 * - 상품분류 : CI/중대질병
	 * - 가입나이 : 40 ~ 80세
	 * - 최대가입금액 : 3,000만원
	 * - 판매기간 : 20210101 ~ 99991231
	 * - 심사구분 : 간편심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	private void judgeH0404(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeH0404";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 40 && insAge <= 80;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H040401", "가입나이 범위 외 (40~80세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 49) {
			maxSa = 30000000L;
		} else if (insAge <= 59) {
			maxSa = 10000000L;
		} else if (insAge <= 69) {
			maxSa = 10000000L;
		} else {
			maxSa = 10000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("H040408", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// [간편심사] 3개 고지항목만 확인한다. 하나라도 '예'이면 거절 (질병코드 판정 안 함)
				if ("S01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0404S1", "[간편] 3개월 이내 입원/수술/추가검사 소견 - 거절");
				} else if ("S02".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0404S2", "[간편] 2년 이내 입원/수술 - 거절");
				} else if ("S03".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0404S3", "[간편] 5년 이내 암 진단/입원/수술 - 거절");
				} else if (discItemCd.startsWith("Q")) {
					// 간편심사 상품에 일반 고지가 들어온 경우 무시 (청약서 양식 혼용)
					LOGGER.warn(methodNm + " 간편심사 상품 일반고지 무시 : " + discItemCd);
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 5배 이내
			if (riderSa > sumAssured * 5) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0404R1", rider.getRiderNm() + " 가입금액이 주계약의 5배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 14일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 14) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("H0404R2", "고지 입원일수 14일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}

			// 소액암 진단특약은 갑상선 부담보와 중복 가입 불가
			if ("R60004".equals(rider.getRiderCd()) && hasExclusion(result, "T01")) {
				escalate(result, UwConst.RESULT_COND);
				result.addReason("H0404R3", "갑상선 부담보 - 소액암진단특약 가입 제한");
			}
		}

		if (riderCnt > 10) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("H0404R9", "특약 가입 개수 초과 (10개)");
		}

		if (riderDeathSum > 0 && insAge >= 60) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0404R8", "60세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		// 2016.07.07 윤태식 CSR-2016-0782 : 고액 가입 시 건강검진 기준 강화
		if (insAge >= 55 && sumAssured >= 200000000L) {
			result.addRequiredDoc(UwConst.DOC_MEDICAL, "55세 이상 고액 가입 건강검진");
		}

		// 2018.05.18 장혜린 CSR-2018-0314 기존 로직 주석처리 (상품 개정)
		// if (insAge > 55 && sumAssured > 100000000L) {
		//     result.addReason("H0404Z1", "55세 초과 고액 가입 보류");
		//     result.setResultCd(UwConst.RESULT_HOLD);
		// }
		// if ("Y".equals(vo.getSmokeYn())) {
		//     result.addExtraRate(10);
		// }

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * 누리실손의료비보험 (H0501) 심사
	 * <pre>
	 * - 상품분류 : 실손의료비
	 * - 가입나이 : 0 ~ 60세
	 * - 최대가입금액 : 5,000만원
	 * - 판매기간 : 20080501 ~ 20090930
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	private void judgeH0501(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeH0501";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 0 && insAge <= 60;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H050101", "가입나이 범위 외 (0~60세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 19) {
			maxSa = 10000000L;
		} else if (insAge <= 29) {
			maxSa = 30000000L;
		} else if (insAge <= 39) {
			maxSa = 50000000L;
		} else if (insAge <= 49) {
			maxSa = 50000000L;
		} else if (insAge <= 59) {
			maxSa = 30000000L;
		} else {
			maxSa = 10000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("H050108", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("H050102", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("H050103", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q08 : 위험 취미 -> 상해 할증
				if ("Q08".equals(discItemCd)) {
					result.addExtraRate(50);
					result.addReason("H050105", "위험 취미 - 상해 할증 50%");
				}

				// Q11 : 임신 -> 출산 관련 입원/수술 부담보
				if ("Q11".equals(discItemCd) && "2".equals(vo.getSexCd())) {
					result.addExclusion("P01", "임신·출산", 1, "");
					result.addReason("H050106", "임신중 - 임신·출산 관련 1년 부담보");
				}

				// 추간판탈출증(M50~M51) : 척추 부담보
				if (diseaseCd.startsWith("M50") || diseaseCd.startsWith("M51")) {
					int exclYy = "Y".equals(disc.getSurgeryYn()) ? 5 : 3;
					result.addExclusion("S01", "척추(경추/요추)", exclYy, "");
					result.addReason("H050171", "디스크 - 척추 " + exclYy + "년 부담보");
					continue;
				}

				// 위궤양/십이지장궤양(K25~K28) : 위·십이지장 부담보
				if (diseaseCd.startsWith("K25") || diseaseCd.startsWith("K26") || diseaseCd.startsWith("K27")) {
					result.addExclusion("G01", "위·십이지장", 1, "");
					result.addReason("H0501A1", "위궤양 - 위·십이지장 1년 부담보");
					continue;
				}

				// 백내장(H25~H26) : 눈 부담보 (수술 예정이면 보류)
				if (diseaseCd.startsWith("H25") || diseaseCd.startsWith("H26")) {
					if ("Q01".equals(discItemCd)) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addReason("H0501B1", "백내장 수술 예정 - 수술 후 재청약");
					} else {
						result.addExclusion("E01", "눈(수정체)", 1, "");
						result.addReason("H0501B2", "백내장 - 눈 1년 부담보");
					}
					continue;
				}

				// 천식(J45) : 입원 이력 있으면 할증
				if (diseaseCd.startsWith("J45")) {
					if (CmmUtil.toInt(disc.getHospitalDays()) > 0) {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(25);
						result.addReason("H050191", "천식 입원 이력 - 할증 25%");
					}
					continue;
				}

				// 간질환(K70~K77) : 간경화(K74)는 거절, 지방간/간염은 경과에 따라 판정
				if (diseaseCd.startsWith("K7") && diseaseCd.compareTo("K78") < 0) {
					if (diseaseCd.startsWith("K74") || diseaseCd.startsWith("K72")) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H050141", "간경화/간부전 - 거절");
					} else if (diseaseCd.startsWith("K70") && "3".compareTo(CmmUtil.nvl(vo.getDrinkCd(), "0")) <= 0) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H050142", "알콜성 간질환 + 과음 - 거절");
					} else if (getElapsedYear(disc.getTreatEndDt(), vo.getContDt()) < 5) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_MEDICAL, "간기능 검사(AST/ALT/GGT)");
						result.addReason("H050143", "간질환 치료종료 5년 미경과 - 간기능검사 후 판정");
					}
					continue;
				}

				// 만성신장병(N18)
				if (diseaseCd.startsWith("N18")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0501D1", "만성신장병 - 거절");
					continue;
				}

				// 허혈성심장질환(I20~I25), 뇌혈관질환(I60~I69)
				if ((diseaseCd.startsWith("I2") && diseaseCd.compareTo("I26") < 0) || diseaseCd.startsWith("I6")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0501C1", "심뇌혈관질환 이력 - 거절");
					continue;
				}

				// 우울증/불안장애(F32~F41)
				if (diseaseCd.startsWith("F3") || diseaseCd.startsWith("F41")) {
					if (CmmUtil.toInt(disc.getHospitalDays()) > 0) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H050181", "정신질환 입원 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_QUESTION, "정신질환 추가질문서");
						result.addReason("H050182", "우울증/불안장애 통원치료 - 추가질문서");
					}
					continue;
				}

				// 갑상선(E00~E07) : 결절/항진증은 갑상선 부담보
				if (diseaseCd.startsWith("E0") && diseaseCd.compareTo("E08") < 0) {
					result.addExclusion("T01", "갑상선", 5, "");
					result.addReason("H050151", "갑상선 질환 - 갑상선 5년 부담보");
					continue;
				}

				// 고지혈증(E78) : 투약 조절중이면 표준체
				if (diseaseCd.startsWith("E78")) {
					result.addReason("H050131", "고지혈증 - 표준체");
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 1배 이내
			if (riderSa > sumAssured * 1) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0501R1", rider.getRiderNm() + " 가입금액이 주계약의 1배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 20일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 20) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("H0501R2", "고지 입원일수 20일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}

			// 실손 특약은 통원/입원만 가능
			if (!UwConst.RIDER_MR.equals(riderTypeCd)) {
				escalate(result, UwConst.RESULT_REJECT);
				result.addReason("H0501R5", "실손 상품 비실손 특약 부가 불가 : " + rider.getRiderNm());
			}
		}

		if (riderCnt > 12) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("H0501R9", "특약 가입 개수 초과 (12개)");
		}

		if (riderDeathSum > 0 && insAge >= 50) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0501R8", "50세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 실손 중복가입 확인 (비례보상 - 개인실손 중복 가입 불가) */
		int mrCnt = uwJudgeDAO.selectMrContCnt(vo.getJuminNo());
		if (mrCnt > 0) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H0501P8", "개인실손 기가입 " + mrCnt + "건 - 중복가입 불가");
		}
		/* 1세대 실손 */
		if (!"1".equals(getMrGeneration(vo.getContDt()))) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H0501P9", "청약일 기준 판매 세대 아님 (1세대)");
		}

		// 2018.01.09 신미경 CSR-2018-0832 : 고액 가입 시 건강검진 기준 강화
		if (insAge >= 50 && sumAssured >= 100000000L) {
			result.addRequiredDoc(UwConst.DOC_MEDICAL, "50세 이상 고액 가입 건강검진");
		}

		// 2021.04.19 임재현 CSR-2021-0484 기존 로직 주석처리 (상품 개정)
		// if (insAge > 55 && sumAssured > 100000000L) {
		//     result.addReason("H0501Z1", "55세 초과 고액 가입 보류");
		//     result.setResultCd(UwConst.RESULT_HOLD);
		// }
		// if ("Y".equals(vo.getSmokeYn())) {
		//     result.addExtraRate(10);
		// }

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * 누리실손의료비보험II (H0502) 심사
	 * <pre>
	 * - 상품분류 : 실손의료비
	 * - 가입나이 : 0 ~ 65세
	 * - 최대가입금액 : 5,000만원
	 * - 판매기간 : 20111001 ~ 20170331
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	private void judgeH0502(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeH0502";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 0 && insAge <= 65;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H050201", "가입나이 범위 외 (0~65세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 19) {
			maxSa = 10000000L;
		} else if (insAge <= 29) {
			maxSa = 30000000L;
		} else if (insAge <= 39) {
			maxSa = 50000000L;
		} else if (insAge <= 49) {
			maxSa = 50000000L;
		} else if (insAge <= 59) {
			maxSa = 30000000L;
		} else {
			maxSa = 10000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("H050208", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("H050202", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("H050203", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q06 : 장애 상태 -> 상해 관련 특약 제외
				if ("Q06".equals(discItemCd)) {
					for (NbRiderVO r : riderList) {
						if (UwConst.RIDER_INJURY.equals(r.getRiderTypeCd())) {
							escalate(result, UwConst.RESULT_COND);
							result.addExclusion("X01", "장해부위", 99, r.getRiderCd());
							result.addReason("H050204", "장해 상태 - " + r.getRiderNm() + " 장해부위 부담보");
						}
					}
				}

				// Q08 : 위험 취미 -> 상해 할증
				if ("Q08".equals(discItemCd)) {
					result.addExtraRate(25);
					result.addReason("H050205", "위험 취미 - 상해 할증 25%");
				}

				// Q11 : 임신 -> 출산 관련 입원/수술 부담보
				if ("Q11".equals(discItemCd) && "2".equals(vo.getSexCd())) {
					result.addExclusion("P01", "임신·출산", 1, "");
					result.addReason("H050206", "임신중 - 임신·출산 관련 1년 부담보");
				}

				// 추간판탈출증(M50~M51) : 척추 부담보
				if (diseaseCd.startsWith("M50") || diseaseCd.startsWith("M51")) {
					int exclYy = "Y".equals(disc.getSurgeryYn()) ? 5 : 3;
					result.addExclusion("S01", "척추(경추/요추)", exclYy, "");
					result.addReason("H050271", "디스크 - 척추 " + exclYy + "년 부담보");
					continue;
				}

				// 위궤양/십이지장궤양(K25~K28) : 위·십이지장 부담보
				if (diseaseCd.startsWith("K25") || diseaseCd.startsWith("K26") || diseaseCd.startsWith("K27")) {
					result.addExclusion("G01", "위·십이지장", 1, "");
					result.addReason("H0502A1", "위궤양 - 위·십이지장 1년 부담보");
					continue;
				}

				// 백내장(H25~H26) : 눈 부담보 (수술 예정이면 보류)
				if (diseaseCd.startsWith("H25") || diseaseCd.startsWith("H26")) {
					if ("Q01".equals(discItemCd)) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addReason("H0502B1", "백내장 수술 예정 - 수술 후 재청약");
					} else {
						result.addExclusion("E01", "눈(수정체)", 1, "");
						result.addReason("H0502B2", "백내장 - 눈 1년 부담보");
					}
					continue;
				}

				// 천식(J45) : 입원 이력 있으면 할증
				if (diseaseCd.startsWith("J45")) {
					if (CmmUtil.toInt(disc.getHospitalDays()) > 0) {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(25);
						result.addReason("H050291", "천식 입원 이력 - 할증 25%");
					}
					continue;
				}

				// 당뇨(E10~E14) : 인슐린 치료 또는 합병증은 거절, 경구약 조절은 할증
				if (diseaseCd.startsWith("E1") && diseaseCd.compareTo("E15") < 0) {
					if (diseaseCd.startsWith("E10")) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H050221", "제1형 당뇨 - 거절");
					} else if ("Y".equals(disc.getSurgeryYn()) || CmmUtil.toInt(disc.getHospitalDays()) > 7) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H050222", "당뇨 합병증(입원/수술) - 거절");
					} else if (insAge < 45) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_MEDICAL, "45세 미만 당뇨 - 당화혈색소 검사");
						result.addReason("H050223", "45세 미만 당뇨 - 검진 후 판정");
					} else {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(50);
						result.addReason("H050224", "제2형 당뇨 경구약 조절 - 할증 50%");
					}
					continue;
				}

				// 고혈압(I10~I15) : 투약 여부, 진단 후 경과기간, 연령에 따라 판정
				if (diseaseCd.startsWith("I1") && diseaseCd.compareTo("I16") < 0) {
					int elapsedYy = getElapsedYear(disc.getDiagDt(), vo.getContDt());
					if ("Y".equals(disc.getMedicineYn())) {
						if (insAge >= 55) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(50);
							result.addReason("H050211", "고혈압 투약중 55세 이상 - 할증 50%");
						} else if (elapsedYy < 2) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(100);
							result.addReason("H050212", "고혈압 진단 2년 미경과 투약중 - 할증 100%");
						} else {
							result.addReason("H050213", "고혈압 투약 조절중 - 표준체 인수");
						}
					} else if (elapsedYy < 1) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_DIAG, "고혈압 최근 진단 - 진단서/혈압측정기록");
						result.addReason("H050214", "고혈압 1년 이내 진단, 무투약 - 보류");
					}
					continue;
				}

				// 갑상선(E00~E07) : 결절/항진증은 갑상선 부담보
				if (diseaseCd.startsWith("E0") && diseaseCd.compareTo("E08") < 0) {
					result.addExclusion("T01", "갑상선", 5, "");
					result.addReason("H050251", "갑상선 질환 - 갑상선 5년 부담보");
					continue;
				}

				// 고지혈증(E78) : 투약 조절중이면 표준체
				if (diseaseCd.startsWith("E78")) {
					result.addReason("H050231", "고지혈증 - 표준체");
					continue;
				}

				// 허혈성심장질환(I20~I25), 뇌혈관질환(I60~I69)
				if ((diseaseCd.startsWith("I2") && diseaseCd.compareTo("I26") < 0) || diseaseCd.startsWith("I6")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0502C1", "심뇌혈관질환 이력 - 거절");
					continue;
				}

				// 암(C00~C97), 상피내암(D00~D09) 이력
				if (diseaseCd.startsWith("C") || (diseaseCd.startsWith("D0") && diseaseCd.compareTo("D10") < 0)) {
					int elapsedYy = getElapsedYear(disc.getTreatEndDt(), vo.getContDt());
					if (elapsedYy < 5) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H050261", "암 치료종료 후 5년 미경과 - 거절");
					} else if ("Y".equals(disc.getRecurYn())) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H050262", "암 재발 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_TREAT, "암 완치 확인 진료기록");
						result.addReason("H050263", "암 치료종료 5년 경과 - 진료기록 확인 후 판정");
					}
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 3배 이내
			if (riderSa > sumAssured * 3) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0502R1", rider.getRiderNm() + " 가입금액이 주계약의 3배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 14일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 14) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("H0502R2", "고지 입원일수 14일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}

			// 실손 특약은 통원/입원만 가능
			if (!UwConst.RIDER_MR.equals(riderTypeCd)) {
				escalate(result, UwConst.RESULT_REJECT);
				result.addReason("H0502R5", "실손 상품 비실손 특약 부가 불가 : " + rider.getRiderNm());
			}
		}

		if (riderCnt > 12) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("H0502R9", "특약 가입 개수 초과 (12개)");
		}

		if (riderDeathSum > 0 && insAge >= 55) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0502R8", "55세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 실손 중복가입 확인 (비례보상 - 개인실손 중복 가입 불가) */
		int mrCnt = uwJudgeDAO.selectMrContCnt(vo.getJuminNo());
		if (mrCnt > 0) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H0502P8", "개인실손 기가입 " + mrCnt + "건 - 중복가입 불가");
		}
		/* 2세대 실손 */
		if (!"2".equals(getMrGeneration(vo.getContDt()))) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H0502P9", "청약일 기준 판매 세대 아님 (2세대)");
		}

		// 2014.06.13 정수진 CSR-2014-0052 : 고액 가입 시 건강검진 기준 강화
		if (insAge >= 50 && sumAssured >= 100000000L) {
			result.addRequiredDoc(UwConst.DOC_MEDICAL, "50세 이상 고액 가입 건강검진");
		}

		// 2013.01.05 강민호 CSR-2013-0592 기존 로직 주석처리 (상품 개정)
		// if (insAge > 55 && sumAssured > 100000000L) {
		//     result.addReason("H0502Z1", "55세 초과 고액 가입 보류");
		//     result.setResultCd(UwConst.RESULT_HOLD);
		// }
		// if ("Y".equals(vo.getSmokeYn())) {
		//     result.addExtraRate(10);
		// }

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * 누리착한실손의료비보험 (H0503) 심사
	 * <pre>
	 * - 상품분류 : 실손의료비
	 * - 가입나이 : 0 ~ 65세
	 * - 최대가입금액 : 5,000만원
	 * - 판매기간 : 20170401 ~ 20210630
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	private void judgeH0503(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeH0503";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 0 && insAge <= 65;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H050301", "가입나이 범위 외 (0~65세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 19) {
			maxSa = 10000000L;
		} else if (insAge <= 29) {
			maxSa = 30000000L;
		} else if (insAge <= 39) {
			maxSa = 50000000L;
		} else if (insAge <= 49) {
			maxSa = 50000000L;
		} else if (insAge <= 59) {
			maxSa = 30000000L;
		} else {
			maxSa = 10000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("H050308", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("H050302", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("H050303", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q06 : 장애 상태 -> 상해 관련 특약 제외
				if ("Q06".equals(discItemCd)) {
					for (NbRiderVO r : riderList) {
						if (UwConst.RIDER_INJURY.equals(r.getRiderTypeCd())) {
							escalate(result, UwConst.RESULT_COND);
							result.addExclusion("X01", "장해부위", 99, r.getRiderCd());
							result.addReason("H050304", "장해 상태 - " + r.getRiderNm() + " 장해부위 부담보");
						}
					}
				}

				// Q11 : 임신 -> 출산 관련 입원/수술 부담보
				if ("Q11".equals(discItemCd) && "2".equals(vo.getSexCd())) {
					result.addExclusion("P01", "임신·출산", 1, "");
					result.addReason("H050306", "임신중 - 임신·출산 관련 1년 부담보");
				}

				// 추간판탈출증(M50~M51) : 척추 부담보
				if (diseaseCd.startsWith("M50") || diseaseCd.startsWith("M51")) {
					int exclYy = "Y".equals(disc.getSurgeryYn()) ? 5 : 3;
					result.addExclusion("S01", "척추(경추/요추)", exclYy, "");
					result.addReason("H050371", "디스크 - 척추 " + exclYy + "년 부담보");
					continue;
				}

				// 위궤양/십이지장궤양(K25~K28) : 위·십이지장 부담보
				if (diseaseCd.startsWith("K25") || diseaseCd.startsWith("K26") || diseaseCd.startsWith("K27")) {
					result.addExclusion("G01", "위·십이지장", 1, "");
					result.addReason("H0503A1", "위궤양 - 위·십이지장 1년 부담보");
					continue;
				}

				// 백내장(H25~H26) : 눈 부담보 (수술 예정이면 보류)
				if (diseaseCd.startsWith("H25") || diseaseCd.startsWith("H26")) {
					if ("Q01".equals(discItemCd)) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addReason("H0503B1", "백내장 수술 예정 - 수술 후 재청약");
					} else {
						result.addExclusion("E01", "눈(수정체)", 1, "");
						result.addReason("H0503B2", "백내장 - 눈 1년 부담보");
					}
					continue;
				}

				// 허혈성심장질환(I20~I25), 뇌혈관질환(I60~I69)
				if ((diseaseCd.startsWith("I2") && diseaseCd.compareTo("I26") < 0) || diseaseCd.startsWith("I6")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0503C1", "심뇌혈관질환 이력 - 거절");
					continue;
				}

				// 당뇨(E10~E14) : 인슐린 치료 또는 합병증은 거절, 경구약 조절은 할증
				if (diseaseCd.startsWith("E1") && diseaseCd.compareTo("E15") < 0) {
					if (diseaseCd.startsWith("E10")) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H050321", "제1형 당뇨 - 거절");
					} else if ("Y".equals(disc.getSurgeryYn()) || CmmUtil.toInt(disc.getHospitalDays()) > 7) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H050322", "당뇨 합병증(입원/수술) - 거절");
					} else if (insAge < 40) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_MEDICAL, "40세 미만 당뇨 - 당화혈색소 검사");
						result.addReason("H050323", "40세 미만 당뇨 - 검진 후 판정");
					} else {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(50);
						result.addReason("H050324", "제2형 당뇨 경구약 조절 - 할증 50%");
					}
					continue;
				}

				// 고혈압(I10~I15) : 투약 여부, 진단 후 경과기간, 연령에 따라 판정
				if (diseaseCd.startsWith("I1") && diseaseCd.compareTo("I16") < 0) {
					int elapsedYy = getElapsedYear(disc.getDiagDt(), vo.getContDt());
					if ("Y".equals(disc.getMedicineYn())) {
						if (insAge >= 55) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(25);
							result.addReason("H050311", "고혈압 투약중 55세 이상 - 할증 25%");
						} else if (elapsedYy < 3) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(100);
							result.addReason("H050312", "고혈압 진단 3년 미경과 투약중 - 할증 100%");
						} else {
							result.addReason("H050313", "고혈압 투약 조절중 - 표준체 인수");
						}
					} else if (elapsedYy < 1) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_DIAG, "고혈압 최근 진단 - 진단서/혈압측정기록");
						result.addReason("H050314", "고혈압 1년 이내 진단, 무투약 - 보류");
					}
					continue;
				}

				// 우울증/불안장애(F32~F41)
				if (diseaseCd.startsWith("F3") || diseaseCd.startsWith("F41")) {
					if (CmmUtil.toInt(disc.getHospitalDays()) > 0) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H050381", "정신질환 입원 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_QUESTION, "정신질환 추가질문서");
						result.addReason("H050382", "우울증/불안장애 통원치료 - 추가질문서");
					}
					continue;
				}

				// 만성신장병(N18)
				if (diseaseCd.startsWith("N18")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0503D1", "만성신장병 - 거절");
					continue;
				}

				// 고지혈증(E78) : 투약 조절중이면 표준체
				if (diseaseCd.startsWith("E78")) {
					result.addReason("H050331", "고지혈증 - 표준체");
					continue;
				}

				// 갑상선(E00~E07) : 결절/항진증은 갑상선 부담보
				if (diseaseCd.startsWith("E0") && diseaseCd.compareTo("E08") < 0) {
					result.addExclusion("T01", "갑상선", 5, "");
					result.addReason("H050351", "갑상선 질환 - 갑상선 5년 부담보");
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 2배 이내
			if (riderSa > sumAssured * 2) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0503R1", rider.getRiderNm() + " 가입금액이 주계약의 2배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 30일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 30) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("H0503R2", "고지 입원일수 30일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}

			// 실손 특약은 통원/입원만 가능
			if (!UwConst.RIDER_MR.equals(riderTypeCd)) {
				escalate(result, UwConst.RESULT_REJECT);
				result.addReason("H0503R5", "실손 상품 비실손 특약 부가 불가 : " + rider.getRiderNm());
			}
		}

		if (riderCnt > 12) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("H0503R9", "특약 가입 개수 초과 (12개)");
		}

		if (riderDeathSum > 0 && insAge >= 55) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0503R8", "55세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 실손 중복가입 확인 (비례보상 - 개인실손 중복 가입 불가) */
		int mrCnt = uwJudgeDAO.selectMrContCnt(vo.getJuminNo());
		if (mrCnt > 0) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H0503P8", "개인실손 기가입 " + mrCnt + "건 - 중복가입 불가");
		}
		/* 3세대 실손 */
		if (!"3".equals(getMrGeneration(vo.getContDt()))) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H0503P9", "청약일 기준 판매 세대 아님 (3세대)");
		}

		// 2013.07.20 장혜린 CSR-2013-0708 기존 로직 주석처리 (상품 개정)
		// if (insAge > 60 && sumAssured > 100000000L) {
		//     result.addReason("H0503Z1", "60세 초과 고액 가입 보류");
		//     result.setResultCd(UwConst.RESULT_HOLD);
		// }
		// if ("Y".equals(vo.getSmokeYn())) {
		//     result.addExtraRate(10);
		// }

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * 누리4세대실손의료비보험 (H0504) 심사
	 * <pre>
	 * - 상품분류 : 실손의료비
	 * - 가입나이 : 0 ~ 70세
	 * - 최대가입금액 : 5,000만원
	 * - 판매기간 : 20210701 ~ 99991231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	private void judgeH0504(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeH0504";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 0 && insAge <= 70;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H050401", "가입나이 범위 외 (0~70세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 19) {
			maxSa = 10000000L;
		} else if (insAge <= 29) {
			maxSa = 30000000L;
		} else if (insAge <= 39) {
			maxSa = 50000000L;
		} else if (insAge <= 49) {
			maxSa = 50000000L;
		} else if (insAge <= 59) {
			maxSa = 30000000L;
		} else if (insAge <= 69) {
			maxSa = 10000000L;
		} else {
			maxSa = 10000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("H050408", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("H050402", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("H050403", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q06 : 장애 상태 -> 상해 관련 특약 제외
				if ("Q06".equals(discItemCd)) {
					for (NbRiderVO r : riderList) {
						if (UwConst.RIDER_INJURY.equals(r.getRiderTypeCd())) {
							escalate(result, UwConst.RESULT_COND);
							result.addExclusion("X01", "장해부위", 99, r.getRiderCd());
							result.addReason("H050404", "장해 상태 - " + r.getRiderNm() + " 장해부위 부담보");
						}
					}
				}

				// Q08 : 위험 취미 -> 상해 할증
				if ("Q08".equals(discItemCd)) {
					result.addExtraRate(25);
					result.addReason("H050405", "위험 취미 - 상해 할증 25%");
				}

				// Q11 : 임신 -> 출산 관련 입원/수술 부담보
				if ("Q11".equals(discItemCd) && "2".equals(vo.getSexCd())) {
					result.addExclusion("P01", "임신·출산", 1, "");
					result.addReason("H050406", "임신중 - 임신·출산 관련 1년 부담보");
				}

				// 추간판탈출증(M50~M51) : 척추 부담보
				if (diseaseCd.startsWith("M50") || diseaseCd.startsWith("M51")) {
					int exclYy = "Y".equals(disc.getSurgeryYn()) ? 5 : 3;
					result.addExclusion("S01", "척추(경추/요추)", exclYy, "");
					result.addReason("H050471", "디스크 - 척추 " + exclYy + "년 부담보");
					continue;
				}

				// 위궤양/십이지장궤양(K25~K28) : 위·십이지장 부담보
				if (diseaseCd.startsWith("K25") || diseaseCd.startsWith("K26") || diseaseCd.startsWith("K27")) {
					result.addExclusion("G01", "위·십이지장", 1, "");
					result.addReason("H0504A1", "위궤양 - 위·십이지장 1년 부담보");
					continue;
				}

				// 백내장(H25~H26) : 눈 부담보 (수술 예정이면 보류)
				if (diseaseCd.startsWith("H25") || diseaseCd.startsWith("H26")) {
					if ("Q01".equals(discItemCd)) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addReason("H0504B1", "백내장 수술 예정 - 수술 후 재청약");
					} else {
						result.addExclusion("E01", "눈(수정체)", 1, "");
						result.addReason("H0504B2", "백내장 - 눈 1년 부담보");
					}
					continue;
				}

				// 간질환(K70~K77) : 간경화(K74)는 거절, 지방간/간염은 경과에 따라 판정
				if (diseaseCd.startsWith("K7") && diseaseCd.compareTo("K78") < 0) {
					if (diseaseCd.startsWith("K74") || diseaseCd.startsWith("K72")) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H050441", "간경화/간부전 - 거절");
					} else if (diseaseCd.startsWith("K70") && "3".compareTo(CmmUtil.nvl(vo.getDrinkCd(), "0")) <= 0) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H050442", "알콜성 간질환 + 과음 - 거절");
					} else if (getElapsedYear(disc.getTreatEndDt(), vo.getContDt()) < 3) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_MEDICAL, "간기능 검사(AST/ALT/GGT)");
						result.addReason("H050443", "간질환 치료종료 3년 미경과 - 간기능검사 후 판정");
					}
					continue;
				}

				// 만성신장병(N18)
				if (diseaseCd.startsWith("N18")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0504D1", "만성신장병 - 거절");
					continue;
				}

				// 당뇨(E10~E14) : 인슐린 치료 또는 합병증은 거절, 경구약 조절은 할증
				if (diseaseCd.startsWith("E1") && diseaseCd.compareTo("E15") < 0) {
					if (diseaseCd.startsWith("E10")) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H050421", "제1형 당뇨 - 거절");
					} else if ("Y".equals(disc.getSurgeryYn()) || CmmUtil.toInt(disc.getHospitalDays()) > 7) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H050422", "당뇨 합병증(입원/수술) - 거절");
					} else if (insAge < 45) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_MEDICAL, "45세 미만 당뇨 - 당화혈색소 검사");
						result.addReason("H050423", "45세 미만 당뇨 - 검진 후 판정");
					} else {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(75);
						result.addReason("H050424", "제2형 당뇨 경구약 조절 - 할증 75%");
					}
					continue;
				}

				// 우울증/불안장애(F32~F41)
				if (diseaseCd.startsWith("F3") || diseaseCd.startsWith("F41")) {
					if (CmmUtil.toInt(disc.getHospitalDays()) > 0) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H050481", "정신질환 입원 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_QUESTION, "정신질환 추가질문서");
						result.addReason("H050482", "우울증/불안장애 통원치료 - 추가질문서");
					}
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 2배 이내
			if (riderSa > sumAssured * 2) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0504R1", rider.getRiderNm() + " 가입금액이 주계약의 2배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 20일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 20) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("H0504R2", "고지 입원일수 20일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}

			// 실손 특약은 통원/입원만 가능
			if (!UwConst.RIDER_MR.equals(riderTypeCd)) {
				escalate(result, UwConst.RESULT_REJECT);
				result.addReason("H0504R5", "실손 상품 비실손 특약 부가 불가 : " + rider.getRiderNm());
			}
		}

		if (riderCnt > 12) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("H0504R9", "특약 가입 개수 초과 (12개)");
		}

		if (riderDeathSum > 0 && insAge >= 60) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0504R8", "60세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 실손 중복가입 확인 (비례보상 - 개인실손 중복 가입 불가) */
		int mrCnt = uwJudgeDAO.selectMrContCnt(vo.getJuminNo());
		if (mrCnt > 0) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H0504P8", "개인실손 기가입 " + mrCnt + "건 - 중복가입 불가");
		}
		/* 4세대 실손 */
		if (!"4".equals(getMrGeneration(vo.getContDt()))) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H0504P9", "청약일 기준 판매 세대 아님 (4세대)");
		}

		// 2012.10.22 조은비 CSR-2012-0312 기존 로직 주석처리 (상품 개정)
		// if (insAge > 60 && sumAssured > 100000000L) {
		//     result.addReason("H0504Z1", "60세 초과 고액 가입 보류");
		//     result.setResultCd(UwConst.RESULT_HOLD);
		// }
		// if ("Y".equals(vo.getSmokeYn())) {
		//     result.addExtraRate(10);
		// }

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * 누리유병력자실손의료비보험 (H0505) 심사
	 * <pre>
	 * - 상품분류 : 실손의료비
	 * - 가입나이 : 50 ~ 75세
	 * - 최대가입금액 : 3,000만원
	 * - 판매기간 : 20180401 ~ 99991231
	 * - 심사구분 : 간편심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	private void judgeH0505(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeH0505";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 50 && insAge <= 75;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H050501", "가입나이 범위 외 (50~75세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 59) {
			maxSa = 10000000L;
		} else if (insAge <= 69) {
			maxSa = 10000000L;
		} else {
			maxSa = 10000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("H050508", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// [간편심사] 3개 고지항목만 확인한다. 하나라도 '예'이면 거절 (질병코드 판정 안 함)
				if ("S01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0505S1", "[간편] 3개월 이내 입원/수술/추가검사 소견 - 거절");
				} else if ("S02".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0505S2", "[간편] 2년 이내 입원/수술 - 거절");
				} else if ("S03".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0505S3", "[간편] 5년 이내 암 진단/입원/수술 - 거절");
				} else if (discItemCd.startsWith("Q")) {
					// 간편심사 상품에 일반 고지가 들어온 경우 무시 (청약서 양식 혼용)
					LOGGER.warn(methodNm + " 간편심사 상품 일반고지 무시 : " + discItemCd);
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 5배 이내
			if (riderSa > sumAssured * 5) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0505R1", rider.getRiderNm() + " 가입금액이 주계약의 5배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 30일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 30) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("H0505R2", "고지 입원일수 30일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}

			// 실손 특약은 통원/입원만 가능
			if (!UwConst.RIDER_MR.equals(riderTypeCd)) {
				escalate(result, UwConst.RESULT_REJECT);
				result.addReason("H0505R5", "실손 상품 비실손 특약 부가 불가 : " + rider.getRiderNm());
			}
		}

		if (riderCnt > 10) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("H0505R9", "특약 가입 개수 초과 (10개)");
		}

		if (riderDeathSum > 0 && insAge >= 60) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0505R8", "60세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 실손 중복가입 확인 (비례보상 - 개인실손 중복 가입 불가) */
		int mrCnt = uwJudgeDAO.selectMrContCnt(vo.getJuminNo());
		if (mrCnt > 0) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H0505P8", "개인실손 기가입 " + mrCnt + "건 - 중복가입 불가");
		}
		/* 3세대 실손 */
		if (!"3".equals(getMrGeneration(vo.getContDt()))) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H0505P9", "청약일 기준 판매 세대 아님 (3세대)");
		}

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * (무)누리우리아이보험 (H0601) 심사
	 * <pre>
	 * - 상품분류 : 어린이
	 * - 가입나이 : 0 ~ 15세
	 * - 최대가입금액 : 10,000만원
	 * - 판매기간 : 20120301 ~ 99991231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	private void judgeH0601(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeH0601";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 0 && insAge <= 15;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H060101", "가입나이 범위 외 (0~15세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		maxSa = 20000000L;
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("H060108", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("H060102", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("H060103", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q08 : 위험 취미 -> 상해 할증
				if ("Q08".equals(discItemCd)) {
					result.addExtraRate(25);
					result.addReason("H060105", "위험 취미 - 상해 할증 25%");
				}

				// Q11 : 임신 -> 출산 관련 입원/수술 부담보
				if ("Q11".equals(discItemCd) && "2".equals(vo.getSexCd())) {
					result.addExclusion("P01", "임신·출산", 1, "");
					result.addReason("H060106", "임신중 - 임신·출산 관련 1년 부담보");
				}

				// 천식(J45) : 입원 이력 있으면 할증
				if (diseaseCd.startsWith("J45")) {
					if (CmmUtil.toInt(disc.getHospitalDays()) > 0) {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(25);
						result.addReason("H060191", "천식 입원 이력 - 할증 25%");
					}
					continue;
				}

				// 암(C00~C97), 상피내암(D00~D09) 이력
				if (diseaseCd.startsWith("C") || (diseaseCd.startsWith("D0") && diseaseCd.compareTo("D10") < 0)) {
					int elapsedYy = getElapsedYear(disc.getTreatEndDt(), vo.getContDt());
					if (elapsedYy < 10) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H060161", "암 치료종료 후 10년 미경과 - 거절");
					} else if ("Y".equals(disc.getRecurYn())) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H060162", "암 재발 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_TREAT, "암 완치 확인 진료기록");
						result.addReason("H060163", "암 치료종료 10년 경과 - 진료기록 확인 후 판정");
					}
					continue;
				}

				// 간질환(K70~K77) : 간경화(K74)는 거절, 지방간/간염은 경과에 따라 판정
				if (diseaseCd.startsWith("K7") && diseaseCd.compareTo("K78") < 0) {
					if (diseaseCd.startsWith("K74") || diseaseCd.startsWith("K72")) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H060141", "간경화/간부전 - 거절");
					} else if (diseaseCd.startsWith("K70") && "3".compareTo(CmmUtil.nvl(vo.getDrinkCd(), "0")) <= 0) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H060142", "알콜성 간질환 + 과음 - 거절");
					} else if (getElapsedYear(disc.getTreatEndDt(), vo.getContDt()) < 3) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_MEDICAL, "간기능 검사(AST/ALT/GGT)");
						result.addReason("H060143", "간질환 치료종료 3년 미경과 - 간기능검사 후 판정");
					}
					continue;
				}

				// 갑상선(E00~E07) : 결절/항진증은 갑상선 부담보
				if (diseaseCd.startsWith("E0") && diseaseCd.compareTo("E08") < 0) {
					result.addExclusion("T01", "갑상선", 5, "");
					result.addReason("H060151", "갑상선 질환 - 갑상선 5년 부담보");
					continue;
				}

				// 당뇨(E10~E14) : 인슐린 치료 또는 합병증은 거절, 경구약 조절은 할증
				if (diseaseCd.startsWith("E1") && diseaseCd.compareTo("E15") < 0) {
					if (diseaseCd.startsWith("E10")) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H060121", "제1형 당뇨 - 거절");
					} else if ("Y".equals(disc.getSurgeryYn()) || CmmUtil.toInt(disc.getHospitalDays()) > 7) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H060122", "당뇨 합병증(입원/수술) - 거절");
					} else if (insAge < 45) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_MEDICAL, "45세 미만 당뇨 - 당화혈색소 검사");
						result.addReason("H060123", "45세 미만 당뇨 - 검진 후 판정");
					} else {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(75);
						result.addReason("H060124", "제2형 당뇨 경구약 조절 - 할증 75%");
					}
					continue;
				}

				// 위궤양/십이지장궤양(K25~K28) : 위·십이지장 부담보
				if (diseaseCd.startsWith("K25") || diseaseCd.startsWith("K26") || diseaseCd.startsWith("K27")) {
					result.addExclusion("G01", "위·십이지장", 1, "");
					result.addReason("H0601A1", "위궤양 - 위·십이지장 1년 부담보");
					continue;
				}

				// 허혈성심장질환(I20~I25), 뇌혈관질환(I60~I69)
				if ((diseaseCd.startsWith("I2") && diseaseCd.compareTo("I26") < 0) || diseaseCd.startsWith("I6")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0601C1", "심뇌혈관질환 이력 - 거절");
					continue;
				}

				// 추간판탈출증(M50~M51) : 척추 부담보
				if (diseaseCd.startsWith("M50") || diseaseCd.startsWith("M51")) {
					int exclYy = "Y".equals(disc.getSurgeryYn()) ? 5 : 3;
					result.addExclusion("S01", "척추(경추/요추)", exclYy, "");
					result.addReason("H060171", "디스크 - 척추 " + exclYy + "년 부담보");
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 5배 이내
			if (riderSa > sumAssured * 5) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0601R1", rider.getRiderNm() + " 가입금액이 주계약의 5배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 30일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 30) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("H0601R2", "고지 입원일수 30일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}
		}

		if (riderCnt > 15) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("H0601R9", "특약 가입 개수 초과 (15개)");
		}

		if (riderDeathSum > 0 && insAge >= 50) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0601R8", "50세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 어린이 : 친권자 동의 필수 */
		if (CmmUtil.getManAge(vo.getBirthDt(), vo.getContDt()) < 19) {
			result.addRequiredDoc(UwConst.DOC_PARENT, "미성년 피보험자 친권자 동의서");
		}

		// 2013.04.26 황보람 CSR-2013-0384 기존 로직 주석처리 (상품 개정)
		// if (insAge > 55 && sumAssured > 100000000L) {
		//     result.addReason("H0601Z1", "55세 초과 고액 가입 보류");
		//     result.setResultCd(UwConst.RESULT_HOLD);
		// }
		// if ("Y".equals(vo.getSmokeYn())) {
		//     result.addExtraRate(10);
		// }

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * (무)누리태아보험 (H0602) 심사
	 * <pre>
	 * - 상품분류 : 어린이
	 * - 가입나이 : 0 ~ 0세
	 * - 최대가입금액 : 10,000만원
	 * - 판매기간 : 20130101 ~ 99991231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	private void judgeH0602(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeH0602";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 0 && insAge <= 0;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H060201", "가입나이 범위 외 (0~0세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		maxSa = 20000000L;
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("H060208", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("H060202", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("H060203", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q06 : 장애 상태 -> 상해 관련 특약 제외
				if ("Q06".equals(discItemCd)) {
					for (NbRiderVO r : riderList) {
						if (UwConst.RIDER_INJURY.equals(r.getRiderTypeCd())) {
							escalate(result, UwConst.RESULT_COND);
							result.addExclusion("X01", "장해부위", 99, r.getRiderCd());
							result.addReason("H060204", "장해 상태 - " + r.getRiderNm() + " 장해부위 부담보");
						}
					}
				}

				// Q08 : 위험 취미 -> 상해 할증
				if ("Q08".equals(discItemCd)) {
					result.addExtraRate(50);
					result.addReason("H060205", "위험 취미 - 상해 할증 50%");
				}

				// Q11 : 임신 -> 출산 관련 입원/수술 부담보
				if ("Q11".equals(discItemCd) && "2".equals(vo.getSexCd())) {
					result.addExclusion("P01", "임신·출산", 1, "");
					result.addReason("H060206", "임신중 - 임신·출산 관련 1년 부담보");
				}

				// 천식(J45) : 입원 이력 있으면 할증
				if (diseaseCd.startsWith("J45")) {
					if (CmmUtil.toInt(disc.getHospitalDays()) > 0) {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(25);
						result.addReason("H060291", "천식 입원 이력 - 할증 25%");
					}
					continue;
				}

				// 허혈성심장질환(I20~I25), 뇌혈관질환(I60~I69)
				if ((diseaseCd.startsWith("I2") && diseaseCd.compareTo("I26") < 0) || diseaseCd.startsWith("I6")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0602C1", "심뇌혈관질환 이력 - 거절");
					continue;
				}

				// 우울증/불안장애(F32~F41)
				if (diseaseCd.startsWith("F3") || diseaseCd.startsWith("F41")) {
					if (CmmUtil.toInt(disc.getHospitalDays()) > 0) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H060281", "정신질환 입원 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_QUESTION, "정신질환 추가질문서");
						result.addReason("H060282", "우울증/불안장애 통원치료 - 추가질문서");
					}
					continue;
				}

				// 고혈압(I10~I15) : 투약 여부, 진단 후 경과기간, 연령에 따라 판정
				if (diseaseCd.startsWith("I1") && diseaseCd.compareTo("I16") < 0) {
					int elapsedYy = getElapsedYear(disc.getDiagDt(), vo.getContDt());
					if ("Y".equals(disc.getMedicineYn())) {
						if (insAge >= 55) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(50);
							result.addReason("H060211", "고혈압 투약중 55세 이상 - 할증 50%");
						} else if (elapsedYy < 1) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(100);
							result.addReason("H060212", "고혈압 진단 1년 미경과 투약중 - 할증 100%");
						} else {
							result.addReason("H060213", "고혈압 투약 조절중 - 표준체 인수");
						}
					} else if (elapsedYy < 1) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_DIAG, "고혈압 최근 진단 - 진단서/혈압측정기록");
						result.addReason("H060214", "고혈압 1년 이내 진단, 무투약 - 보류");
					}
					continue;
				}

				// 추간판탈출증(M50~M51) : 척추 부담보
				if (diseaseCd.startsWith("M50") || diseaseCd.startsWith("M51")) {
					int exclYy = "Y".equals(disc.getSurgeryYn()) ? 5 : 3;
					result.addExclusion("S01", "척추(경추/요추)", exclYy, "");
					result.addReason("H060271", "디스크 - 척추 " + exclYy + "년 부담보");
					continue;
				}

				// 백내장(H25~H26) : 눈 부담보 (수술 예정이면 보류)
				if (diseaseCd.startsWith("H25") || diseaseCd.startsWith("H26")) {
					if ("Q01".equals(discItemCd)) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addReason("H0602B1", "백내장 수술 예정 - 수술 후 재청약");
					} else {
						result.addExclusion("E01", "눈(수정체)", 1, "");
						result.addReason("H0602B2", "백내장 - 눈 1년 부담보");
					}
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 5배 이내
			if (riderSa > sumAssured * 5) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0602R1", rider.getRiderNm() + " 가입금액이 주계약의 5배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 20일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 20) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("H0602R2", "고지 입원일수 20일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}
		}

		if (riderCnt > 15) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("H0602R9", "특약 가입 개수 초과 (15개)");
		}

		if (riderDeathSum > 0 && insAge >= 60) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0602R8", "60세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 태아보험 : 출산예정일 필수, 임신 22주 이내(출산예정일까지 126일 초과)만 가입 */
		if (CmmUtil.isEmpty(vo.getDueBirthDt())) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("H0602PA", "태아보험 출산예정일 누락");
		} else if (CmmUtil.diffDays(vo.getContDt(), vo.getDueBirthDt()) <= 126) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H0602PB", "임신 22주 초과 - 태아 가입 불가");
		}
		result.addRequiredDoc(UwConst.DOC_PARENT, "친권자(모) 동의서");

		// 2021.09.09 서준호 CSR-2021-0197 : 고액 가입 시 건강검진 기준 강화
		if (insAge >= 50 && sumAssured >= 200000000L) {
			result.addRequiredDoc(UwConst.DOC_MEDICAL, "50세 이상 고액 가입 건강검진");
		}

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * (무)누리아이든든보험 (H0603) 심사
	 * <pre>
	 * - 상품분류 : 어린이
	 * - 가입나이 : 0 ~ 30세
	 * - 최대가입금액 : 10,000만원
	 * - 판매기간 : 20190101 ~ 99991231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	private void judgeH0603(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeH0603";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 0 && insAge <= 30;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H060301", "가입나이 범위 외 (0~30세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 19) {
			maxSa = 20000000L;
		} else if (insAge <= 29) {
			maxSa = 60000000L;
		} else {
			maxSa = 100000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("H060308", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("H060302", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("H060303", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q08 : 위험 취미 -> 상해 할증
				if ("Q08".equals(discItemCd)) {
					result.addExtraRate(25);
					result.addReason("H060305", "위험 취미 - 상해 할증 25%");
				}

				// 천식(J45) : 입원 이력 있으면 할증
				if (diseaseCd.startsWith("J45")) {
					if (CmmUtil.toInt(disc.getHospitalDays()) > 0) {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(25);
						result.addReason("H060391", "천식 입원 이력 - 할증 25%");
					}
					continue;
				}

				// 만성신장병(N18)
				if (diseaseCd.startsWith("N18")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0603D1", "만성신장병 - 거절");
					continue;
				}

				// 암(C00~C97), 상피내암(D00~D09) 이력
				if (diseaseCd.startsWith("C") || (diseaseCd.startsWith("D0") && diseaseCd.compareTo("D10") < 0)) {
					int elapsedYy = getElapsedYear(disc.getTreatEndDt(), vo.getContDt());
					if (elapsedYy < 10) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H060361", "암 치료종료 후 10년 미경과 - 거절");
					} else if ("Y".equals(disc.getRecurYn())) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H060362", "암 재발 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_TREAT, "암 완치 확인 진료기록");
						result.addReason("H060363", "암 치료종료 10년 경과 - 진료기록 확인 후 판정");
					}
					continue;
				}

				// 허혈성심장질환(I20~I25), 뇌혈관질환(I60~I69)
				if ((diseaseCd.startsWith("I2") && diseaseCd.compareTo("I26") < 0) || diseaseCd.startsWith("I6")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0603C1", "심뇌혈관질환 이력 - 거절");
					continue;
				}

				// 갑상선(E00~E07) : 결절/항진증은 갑상선 부담보
				if (diseaseCd.startsWith("E0") && diseaseCd.compareTo("E08") < 0) {
					result.addExclusion("T01", "갑상선", 5, "");
					result.addReason("H060351", "갑상선 질환 - 갑상선 5년 부담보");
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 1배 이내
			if (riderSa > sumAssured * 1) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0603R1", rider.getRiderNm() + " 가입금액이 주계약의 1배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 14일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 14) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("H0603R2", "고지 입원일수 14일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}
		}

		if (riderCnt > 10) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("H0603R9", "특약 가입 개수 초과 (10개)");
		}

		if (riderDeathSum > 0 && insAge >= 55) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0603R8", "55세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 어린이 : 친권자 동의 필수 */
		if (CmmUtil.getManAge(vo.getBirthDt(), vo.getContDt()) < 19) {
			result.addRequiredDoc(UwConst.DOC_PARENT, "미성년 피보험자 친권자 동의서");
		}

		// 2019.09.17 박지영 CSR-2019-0244 기존 로직 주석처리 (상품 개정)
		// if (insAge > 65 && sumAssured > 100000000L) {
		//     result.addReason("H0603Z1", "65세 초과 고액 가입 보류");
		//     result.setResultCd(UwConst.RESULT_HOLD);
		// }
		// if ("Y".equals(vo.getSmokeYn())) {
		//     result.addExtraRate(10);
		// }

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * (무)누리청소년보험 (H0604) 심사
	 * <pre>
	 * - 상품분류 : 어린이
	 * - 가입나이 : 10 ~ 19세
	 * - 최대가입금액 : 5,000만원
	 * - 판매기간 : 20150101 ~ 20201231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	private void judgeH0604(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeH0604";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 10 && insAge <= 19;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H060401", "가입나이 범위 외 (10~19세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		maxSa = 10000000L;
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("H060408", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("H060402", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("H060403", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q06 : 장애 상태 -> 상해 관련 특약 제외
				if ("Q06".equals(discItemCd)) {
					for (NbRiderVO r : riderList) {
						if (UwConst.RIDER_INJURY.equals(r.getRiderTypeCd())) {
							escalate(result, UwConst.RESULT_COND);
							result.addExclusion("X01", "장해부위", 99, r.getRiderCd());
							result.addReason("H060404", "장해 상태 - " + r.getRiderNm() + " 장해부위 부담보");
						}
					}
				}

				// 천식(J45) : 입원 이력 있으면 할증
				if (diseaseCd.startsWith("J45")) {
					if (CmmUtil.toInt(disc.getHospitalDays()) > 0) {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(25);
						result.addReason("H060491", "천식 입원 이력 - 할증 25%");
					}
					continue;
				}

				// 백내장(H25~H26) : 눈 부담보 (수술 예정이면 보류)
				if (diseaseCd.startsWith("H25") || diseaseCd.startsWith("H26")) {
					if ("Q01".equals(discItemCd)) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addReason("H0604B1", "백내장 수술 예정 - 수술 후 재청약");
					} else {
						result.addExclusion("E01", "눈(수정체)", 1, "");
						result.addReason("H0604B2", "백내장 - 눈 1년 부담보");
					}
					continue;
				}

				// 허혈성심장질환(I20~I25), 뇌혈관질환(I60~I69)
				if ((diseaseCd.startsWith("I2") && diseaseCd.compareTo("I26") < 0) || diseaseCd.startsWith("I6")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0604C1", "심뇌혈관질환 이력 - 거절");
					continue;
				}

				// 갑상선(E00~E07) : 결절/항진증은 갑상선 부담보
				if (diseaseCd.startsWith("E0") && diseaseCd.compareTo("E08") < 0) {
					result.addExclusion("T01", "갑상선", 5, "");
					result.addReason("H060451", "갑상선 질환 - 갑상선 5년 부담보");
					continue;
				}

				// 간질환(K70~K77) : 간경화(K74)는 거절, 지방간/간염은 경과에 따라 판정
				if (diseaseCd.startsWith("K7") && diseaseCd.compareTo("K78") < 0) {
					if (diseaseCd.startsWith("K74") || diseaseCd.startsWith("K72")) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H060441", "간경화/간부전 - 거절");
					} else if (diseaseCd.startsWith("K70") && "3".compareTo(CmmUtil.nvl(vo.getDrinkCd(), "0")) <= 0) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H060442", "알콜성 간질환 + 과음 - 거절");
					} else if (getElapsedYear(disc.getTreatEndDt(), vo.getContDt()) < 3) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_MEDICAL, "간기능 검사(AST/ALT/GGT)");
						result.addReason("H060443", "간질환 치료종료 3년 미경과 - 간기능검사 후 판정");
					}
					continue;
				}

				// 추간판탈출증(M50~M51) : 척추 부담보
				if (diseaseCd.startsWith("M50") || diseaseCd.startsWith("M51")) {
					int exclYy = "Y".equals(disc.getSurgeryYn()) ? 5 : 3;
					result.addExclusion("S01", "척추(경추/요추)", exclYy, "");
					result.addReason("H060471", "디스크 - 척추 " + exclYy + "년 부담보");
					continue;
				}

				// 고지혈증(E78) : 투약 조절중이면 표준체
				if (diseaseCd.startsWith("E78")) {
					result.addReason("H060431", "고지혈증 - 표준체");
					continue;
				}

				// 암(C00~C97), 상피내암(D00~D09) 이력
				if (diseaseCd.startsWith("C") || (diseaseCd.startsWith("D0") && diseaseCd.compareTo("D10") < 0)) {
					int elapsedYy = getElapsedYear(disc.getTreatEndDt(), vo.getContDt());
					if (elapsedYy < 5) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H060461", "암 치료종료 후 5년 미경과 - 거절");
					} else if ("Y".equals(disc.getRecurYn())) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H060462", "암 재발 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_TREAT, "암 완치 확인 진료기록");
						result.addReason("H060463", "암 치료종료 5년 경과 - 진료기록 확인 후 판정");
					}
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 5배 이내
			if (riderSa > sumAssured * 5) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0604R1", rider.getRiderNm() + " 가입금액이 주계약의 5배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 30일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 30) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("H0604R2", "고지 입원일수 30일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}
		}

		if (riderCnt > 15) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("H0604R9", "특약 가입 개수 초과 (15개)");
		}

		if (riderDeathSum > 0 && insAge >= 60) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0604R8", "60세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 어린이 : 친권자 동의 필수 */
		if (CmmUtil.getManAge(vo.getBirthDt(), vo.getContDt()) < 19) {
			result.addRequiredDoc(UwConst.DOC_PARENT, "미성년 피보험자 친권자 동의서");
		}

		// 2018.09.07 조은비 CSR-2018-0890 기존 로직 주석처리 (상품 개정)
		// if (insAge > 65 && sumAssured > 100000000L) {
		//     result.addReason("H0604Z1", "65세 초과 고액 가입 보류");
		//     result.setResultCd(UwConst.RESULT_HOLD);
		// }
		// if ("Y".equals(vo.getSmokeYn())) {
		//     result.addExtraRate(10);
		// }

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * 누리연금저축보험 (A0701) 심사
	 * <pre>
	 * - 상품분류 : 연금
	 * - 가입나이 : 19 ~ 65세
	 * - 최대가입금액 : 50,000만원
	 * - 판매기간 : 20110301 ~ 99991231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	private void judgeA0701(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeA0701";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 19 && insAge <= 65;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("A070101", "가입나이 범위 외 (19~65세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 19) {
			maxSa = 100000000L;
		} else if (insAge <= 29) {
			maxSa = 300000000L;
		} else if (insAge <= 39) {
			maxSa = 500000000L;
		} else if (insAge <= 49) {
			maxSa = 500000000L;
		} else if (insAge <= 59) {
			maxSa = 300000000L;
		} else {
			maxSa = 150000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("A070108", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("A070102", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("A070103", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q06 : 장애 상태 -> 상해 관련 특약 제외
				if ("Q06".equals(discItemCd)) {
					for (NbRiderVO r : riderList) {
						if (UwConst.RIDER_INJURY.equals(r.getRiderTypeCd())) {
							escalate(result, UwConst.RESULT_COND);
							result.addExclusion("X01", "장해부위", 99, r.getRiderCd());
							result.addReason("A070104", "장해 상태 - " + r.getRiderNm() + " 장해부위 부담보");
						}
					}
				}

				// Q08 : 위험 취미 -> 상해 할증
				if ("Q08".equals(discItemCd)) {
					result.addExtraRate(50);
					result.addReason("A070105", "위험 취미 - 상해 할증 50%");
				}

				// 위궤양/십이지장궤양(K25~K28) : 위·십이지장 부담보
				if (diseaseCd.startsWith("K25") || diseaseCd.startsWith("K26") || diseaseCd.startsWith("K27")) {
					result.addExclusion("G01", "위·십이지장", 1, "");
					result.addReason("A0701A1", "위궤양 - 위·십이지장 1년 부담보");
					continue;
				}

				// 당뇨(E10~E14) : 인슐린 치료 또는 합병증은 거절, 경구약 조절은 할증
				if (diseaseCd.startsWith("E1") && diseaseCd.compareTo("E15") < 0) {
					if (diseaseCd.startsWith("E10")) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("A070121", "제1형 당뇨 - 거절");
					} else if ("Y".equals(disc.getSurgeryYn()) || CmmUtil.toInt(disc.getHospitalDays()) > 7) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("A070122", "당뇨 합병증(입원/수술) - 거절");
					} else if (insAge < 45) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_MEDICAL, "45세 미만 당뇨 - 당화혈색소 검사");
						result.addReason("A070123", "45세 미만 당뇨 - 검진 후 판정");
					} else {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(100);
						result.addReason("A070124", "제2형 당뇨 경구약 조절 - 할증 100%");
					}
					continue;
				}

				// 간질환(K70~K77) : 간경화(K74)는 거절, 지방간/간염은 경과에 따라 판정
				if (diseaseCd.startsWith("K7") && diseaseCd.compareTo("K78") < 0) {
					if (diseaseCd.startsWith("K74") || diseaseCd.startsWith("K72")) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("A070141", "간경화/간부전 - 거절");
					} else if (diseaseCd.startsWith("K70") && "3".compareTo(CmmUtil.nvl(vo.getDrinkCd(), "0")) <= 0) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("A070142", "알콜성 간질환 + 과음 - 거절");
					} else if (getElapsedYear(disc.getTreatEndDt(), vo.getContDt()) < 3) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_MEDICAL, "간기능 검사(AST/ALT/GGT)");
						result.addReason("A070143", "간질환 치료종료 3년 미경과 - 간기능검사 후 판정");
					}
					continue;
				}

				// 백내장(H25~H26) : 눈 부담보 (수술 예정이면 보류)
				if (diseaseCd.startsWith("H25") || diseaseCd.startsWith("H26")) {
					if ("Q01".equals(discItemCd)) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addReason("A0701B1", "백내장 수술 예정 - 수술 후 재청약");
					} else {
						result.addExclusion("E01", "눈(수정체)", 1, "");
						result.addReason("A0701B2", "백내장 - 눈 1년 부담보");
					}
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 1배 이내
			if (riderSa > sumAssured * 1) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("A0701R1", rider.getRiderNm() + " 가입금액이 주계약의 1배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 30일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 30) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("A0701R2", "고지 입원일수 30일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}

			// 연금/저축 상품은 납입면제 외 보장성 특약 부가 불가
			if (!UwConst.RIDER_WAIVER.equals(riderTypeCd) && !UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				escalate(result, UwConst.RESULT_REJECT);
				result.addReason("A0701R4", "연금/저축 상품 보장성 특약 부가 불가 : " + rider.getRiderNm());
			}
		}

		if (riderCnt > 12) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("A0701R9", "특약 가입 개수 초과 (12개)");
		}

		if (riderDeathSum > 0 && insAge >= 60) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("A0701R8", "60세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 연금개시나이 : 45세 이상 80세 이하, 납입완료 후 개시 */
		int annuityAge = CmmUtil.toInt(vo.getAnnuityStartAge());
		if (annuityAge < 45 || annuityAge > 80) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("A0701PC", "연금개시나이 범위 외 (45~80세) : " + annuityAge);
		} else if (annuityAge < insAge + CmmUtil.toInt(vo.getPayTermYy())) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("A0701PD", "연금개시나이가 납입완료 나이보다 빠름");
		}

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * 누리즉시연금보험 (A0702) 심사
	 * <pre>
	 * - 상품분류 : 연금
	 * - 가입나이 : 45 ~ 80세
	 * - 최대가입금액 : 200,000만원
	 * - 판매기간 : 20130701 ~ 99991231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	private void judgeA0702(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeA0702";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 45 && insAge <= 80;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("A070201", "가입나이 범위 외 (45~80세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 49) {
			maxSa = 2000000000L;
		} else if (insAge <= 59) {
			maxSa = 1200000000L;
		} else if (insAge <= 69) {
			maxSa = 600000000L;
		} else {
			maxSa = 300000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("A070208", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("A070202", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("A070203", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q06 : 장애 상태 -> 상해 관련 특약 제외
				if ("Q06".equals(discItemCd)) {
					for (NbRiderVO r : riderList) {
						if (UwConst.RIDER_INJURY.equals(r.getRiderTypeCd())) {
							escalate(result, UwConst.RESULT_COND);
							result.addExclusion("X01", "장해부위", 99, r.getRiderCd());
							result.addReason("A070204", "장해 상태 - " + r.getRiderNm() + " 장해부위 부담보");
						}
					}
				}

				// Q08 : 위험 취미 -> 상해 할증
				if ("Q08".equals(discItemCd)) {
					result.addExtraRate(50);
					result.addReason("A070205", "위험 취미 - 상해 할증 50%");
				}

				// 고혈압(I10~I15) : 투약 여부, 진단 후 경과기간, 연령에 따라 판정
				if (diseaseCd.startsWith("I1") && diseaseCd.compareTo("I16") < 0) {
					int elapsedYy = getElapsedYear(disc.getDiagDt(), vo.getContDt());
					if ("Y".equals(disc.getMedicineYn())) {
						if (insAge >= 45) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(50);
							result.addReason("A070211", "고혈압 투약중 45세 이상 - 할증 50%");
						} else if (elapsedYy < 2) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(100);
							result.addReason("A070212", "고혈압 진단 2년 미경과 투약중 - 할증 100%");
						} else {
							result.addReason("A070213", "고혈압 투약 조절중 - 표준체 인수");
						}
					} else if (elapsedYy < 1) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_DIAG, "고혈압 최근 진단 - 진단서/혈압측정기록");
						result.addReason("A070214", "고혈압 1년 이내 진단, 무투약 - 보류");
					}
					continue;
				}

				// 간질환(K70~K77) : 간경화(K74)는 거절, 지방간/간염은 경과에 따라 판정
				if (diseaseCd.startsWith("K7") && diseaseCd.compareTo("K78") < 0) {
					if (diseaseCd.startsWith("K74") || diseaseCd.startsWith("K72")) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("A070241", "간경화/간부전 - 거절");
					} else if (diseaseCd.startsWith("K70") && "3".compareTo(CmmUtil.nvl(vo.getDrinkCd(), "0")) <= 0) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("A070242", "알콜성 간질환 + 과음 - 거절");
					} else if (getElapsedYear(disc.getTreatEndDt(), vo.getContDt()) < 5) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_MEDICAL, "간기능 검사(AST/ALT/GGT)");
						result.addReason("A070243", "간질환 치료종료 5년 미경과 - 간기능검사 후 판정");
					}
					continue;
				}

				// 만성신장병(N18)
				if (diseaseCd.startsWith("N18")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("A0702D1", "만성신장병 - 거절");
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 2배 이내
			if (riderSa > sumAssured * 2) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("A0702R1", rider.getRiderNm() + " 가입금액이 주계약의 2배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 14일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 14) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("A0702R2", "고지 입원일수 14일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}

			// 연금/저축 상품은 납입면제 외 보장성 특약 부가 불가
			if (!UwConst.RIDER_WAIVER.equals(riderTypeCd) && !UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				escalate(result, UwConst.RESULT_REJECT);
				result.addReason("A0702R4", "연금/저축 상품 보장성 특약 부가 불가 : " + rider.getRiderNm());
			}
		}

		if (riderCnt > 15) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("A0702R9", "특약 가입 개수 초과 (15개)");
		}

		if (riderDeathSum > 0 && insAge >= 60) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("A0702R8", "60세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 연금개시나이 : 45세 이상 80세 이하, 납입완료 후 개시 */
		int annuityAge = CmmUtil.toInt(vo.getAnnuityStartAge());
		if (annuityAge < 45 || annuityAge > 80) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("A0702PC", "연금개시나이 범위 외 (45~80세) : " + annuityAge);
		} else if (annuityAge < insAge + CmmUtil.toInt(vo.getPayTermYy())) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("A0702PD", "연금개시나이가 납입완료 나이보다 빠름");
		}

		/* 즉시연금은 일시납만 */
		if (!"00".equals(vo.getPayCycleCd())) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("A0702PE", "즉시연금 일시납 외 불가");
		}

		// 2022.04.28 장혜린 CSR-2022-0882 : 고액 가입 시 건강검진 기준 강화
		if (insAge >= 45 && sumAssured >= 200000000L) {
			result.addRequiredDoc(UwConst.DOC_MEDICAL, "45세 이상 고액 가입 건강검진");
		}

		// 2021.05.10 황보람 CSR-2021-0321 기존 로직 주석처리 (상품 개정)
		// if (insAge > 55 && sumAssured > 100000000L) {
		//     result.addReason("A0702Z1", "55세 초과 고액 가입 보류");
		//     result.setResultCd(UwConst.RESULT_HOLD);
		// }
		// if ("Y".equals(vo.getSmokeYn())) {
		//     result.addExtraRate(10);
		// }

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * 누리개인연금보험 (A0703) 심사
	 * <pre>
	 * - 상품분류 : 연금
	 * - 가입나이 : 19 ~ 70세
	 * - 최대가입금액 : 100,000만원
	 * - 판매기간 : 20120101 ~ 20221231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	private void judgeA0703(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeA0703";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 19 && insAge <= 65;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("A070301", "가입나이 범위 외 (19~65세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 19) {
			maxSa = 200000000L;
		} else if (insAge <= 29) {
			maxSa = 600000000L;
		} else if (insAge <= 39) {
			maxSa = 1000000000L;
		} else if (insAge <= 49) {
			maxSa = 1000000000L;
		} else if (insAge <= 59) {
			maxSa = 600000000L;
		} else if (insAge <= 69) {
			maxSa = 300000000L;
		} else {
			maxSa = 150000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("A070308", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("A070302", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("A070303", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q06 : 장애 상태 -> 상해 관련 특약 제외
				if ("Q06".equals(discItemCd)) {
					for (NbRiderVO r : riderList) {
						if (UwConst.RIDER_INJURY.equals(r.getRiderTypeCd())) {
							escalate(result, UwConst.RESULT_COND);
							result.addExclusion("X01", "장해부위", 99, r.getRiderCd());
							result.addReason("A070304", "장해 상태 - " + r.getRiderNm() + " 장해부위 부담보");
						}
					}
				}

				// Q08 : 위험 취미 -> 상해 할증
				if ("Q08".equals(discItemCd)) {
					result.addExtraRate(25);
					result.addReason("A070305", "위험 취미 - 상해 할증 25%");
				}

				// 천식(J45) : 입원 이력 있으면 할증
				if (diseaseCd.startsWith("J45")) {
					if (CmmUtil.toInt(disc.getHospitalDays()) > 0) {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(25);
						result.addReason("A070391", "천식 입원 이력 - 할증 25%");
					}
					continue;
				}

				// 추간판탈출증(M50~M51) : 척추 부담보
				if (diseaseCd.startsWith("M50") || diseaseCd.startsWith("M51")) {
					int exclYy = "Y".equals(disc.getSurgeryYn()) ? 5 : 3;
					result.addExclusion("S01", "척추(경추/요추)", exclYy, "");
					result.addReason("A070371", "디스크 - 척추 " + exclYy + "년 부담보");
					continue;
				}

				// 허혈성심장질환(I20~I25), 뇌혈관질환(I60~I69)
				if ((diseaseCd.startsWith("I2") && diseaseCd.compareTo("I26") < 0) || diseaseCd.startsWith("I6")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("A0703C1", "심뇌혈관질환 이력 - 거절");
					continue;
				}

				// 백내장(H25~H26) : 눈 부담보 (수술 예정이면 보류)
				if (diseaseCd.startsWith("H25") || diseaseCd.startsWith("H26")) {
					if ("Q01".equals(discItemCd)) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addReason("A0703B1", "백내장 수술 예정 - 수술 후 재청약");
					} else {
						result.addExclusion("E01", "눈(수정체)", 1, "");
						result.addReason("A0703B2", "백내장 - 눈 1년 부담보");
					}
					continue;
				}

				// 고지혈증(E78) : 투약 조절중이면 표준체
				if (diseaseCd.startsWith("E78")) {
					result.addReason("A070331", "고지혈증 - 표준체");
					continue;
				}

				// 위궤양/십이지장궤양(K25~K28) : 위·십이지장 부담보
				if (diseaseCd.startsWith("K25") || diseaseCd.startsWith("K26") || diseaseCd.startsWith("K27")) {
					result.addExclusion("G01", "위·십이지장", 1, "");
					result.addReason("A0703A1", "위궤양 - 위·십이지장 1년 부담보");
					continue;
				}

				// 고혈압(I10~I15) : 투약 여부, 진단 후 경과기간, 연령에 따라 판정
				if (diseaseCd.startsWith("I1") && diseaseCd.compareTo("I16") < 0) {
					int elapsedYy = getElapsedYear(disc.getDiagDt(), vo.getContDt());
					if ("Y".equals(disc.getMedicineYn())) {
						if (insAge >= 50) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(50);
							result.addReason("A070311", "고혈압 투약중 50세 이상 - 할증 50%");
						} else if (elapsedYy < 2) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(75);
							result.addReason("A070312", "고혈압 진단 2년 미경과 투약중 - 할증 75%");
						} else {
							result.addReason("A070313", "고혈압 투약 조절중 - 표준체 인수");
						}
					} else if (elapsedYy < 1) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_DIAG, "고혈압 최근 진단 - 진단서/혈압측정기록");
						result.addReason("A070314", "고혈압 1년 이내 진단, 무투약 - 보류");
					}
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 2배 이내
			if (riderSa > sumAssured * 2) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("A0703R1", rider.getRiderNm() + " 가입금액이 주계약의 2배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 30일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 30) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("A0703R2", "고지 입원일수 30일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}

			// 연금/저축 상품은 납입면제 외 보장성 특약 부가 불가
			if (!UwConst.RIDER_WAIVER.equals(riderTypeCd) && !UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				escalate(result, UwConst.RESULT_REJECT);
				result.addReason("A0703R4", "연금/저축 상품 보장성 특약 부가 불가 : " + rider.getRiderNm());
			}
		}

		if (riderCnt > 10) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("A0703R9", "특약 가입 개수 초과 (10개)");
		}

		if (riderDeathSum > 0 && insAge >= 50) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("A0703R8", "50세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 연금개시나이 : 45세 이상 80세 이하, 납입완료 후 개시 */
		int annuityAge = CmmUtil.toInt(vo.getAnnuityStartAge());
		if (annuityAge < 45 || annuityAge > 80) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("A0703PC", "연금개시나이 범위 외 (45~80세) : " + annuityAge);
		} else if (annuityAge < insAge + CmmUtil.toInt(vo.getPayTermYy())) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("A0703PD", "연금개시나이가 납입완료 나이보다 빠름");
		}

		// 2012.08.13 오지은 CSR-2012-0211 : 고액 가입 시 건강검진 기준 강화
		if (insAge >= 50 && sumAssured >= 100000000L) {
			result.addRequiredDoc(UwConst.DOC_MEDICAL, "50세 이상 고액 가입 건강검진");
		}

		// 2019.03.03 최동욱 CSR-2019-0828 기존 로직 주석처리 (상품 개정)
		// if (insAge > 65 && sumAssured > 100000000L) {
		//     result.addReason("A0703Z1", "65세 초과 고액 가입 보류");
		//     result.setResultCd(UwConst.RESULT_HOLD);
		// }
		// if ("Y".equals(vo.getSmokeYn())) {
		//     result.addExtraRate(10);
		// }

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * 누리세제적격연금보험 (A0704) 심사
	 * <pre>
	 * - 상품분류 : 연금
	 * - 가입나이 : 19 ~ 65세
	 * - 최대가입금액 : 50,000만원
	 * - 판매기간 : 20140101 ~ 99991231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	private void judgeA0704(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeA0704";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 19 && insAge <= 65;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("A070401", "가입나이 범위 외 (19~65세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 19) {
			maxSa = 100000000L;
		} else if (insAge <= 29) {
			maxSa = 300000000L;
		} else if (insAge <= 39) {
			maxSa = 500000000L;
		} else if (insAge <= 49) {
			maxSa = 500000000L;
		} else if (insAge <= 59) {
			maxSa = 300000000L;
		} else {
			maxSa = 150000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("A070408", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("A070402", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("A070403", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q06 : 장애 상태 -> 상해 관련 특약 제외
				if ("Q06".equals(discItemCd)) {
					for (NbRiderVO r : riderList) {
						if (UwConst.RIDER_INJURY.equals(r.getRiderTypeCd())) {
							escalate(result, UwConst.RESULT_COND);
							result.addExclusion("X01", "장해부위", 99, r.getRiderCd());
							result.addReason("A070404", "장해 상태 - " + r.getRiderNm() + " 장해부위 부담보");
						}
					}
				}

				// 고혈압(I10~I15) : 투약 여부, 진단 후 경과기간, 연령에 따라 판정
				if (diseaseCd.startsWith("I1") && diseaseCd.compareTo("I16") < 0) {
					int elapsedYy = getElapsedYear(disc.getDiagDt(), vo.getContDt());
					if ("Y".equals(disc.getMedicineYn())) {
						if (insAge >= 45) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(25);
							result.addReason("A070411", "고혈압 투약중 45세 이상 - 할증 25%");
						} else if (elapsedYy < 1) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(50);
							result.addReason("A070412", "고혈압 진단 1년 미경과 투약중 - 할증 50%");
						} else {
							result.addReason("A070413", "고혈압 투약 조절중 - 표준체 인수");
						}
					} else if (elapsedYy < 1) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_DIAG, "고혈압 최근 진단 - 진단서/혈압측정기록");
						result.addReason("A070414", "고혈압 1년 이내 진단, 무투약 - 보류");
					}
					continue;
				}

				// 추간판탈출증(M50~M51) : 척추 부담보
				if (diseaseCd.startsWith("M50") || diseaseCd.startsWith("M51")) {
					int exclYy = "Y".equals(disc.getSurgeryYn()) ? 5 : 3;
					result.addExclusion("S01", "척추(경추/요추)", exclYy, "");
					result.addReason("A070471", "디스크 - 척추 " + exclYy + "년 부담보");
					continue;
				}

				// 위궤양/십이지장궤양(K25~K28) : 위·십이지장 부담보
				if (diseaseCd.startsWith("K25") || diseaseCd.startsWith("K26") || diseaseCd.startsWith("K27")) {
					result.addExclusion("G01", "위·십이지장", 1, "");
					result.addReason("A0704A1", "위궤양 - 위·십이지장 1년 부담보");
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 1배 이내
			if (riderSa > sumAssured * 1) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("A0704R1", rider.getRiderNm() + " 가입금액이 주계약의 1배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 20일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 20) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("A0704R2", "고지 입원일수 20일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}

			// 연금/저축 상품은 납입면제 외 보장성 특약 부가 불가
			if (!UwConst.RIDER_WAIVER.equals(riderTypeCd) && !UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				escalate(result, UwConst.RESULT_REJECT);
				result.addReason("A0704R4", "연금/저축 상품 보장성 특약 부가 불가 : " + rider.getRiderNm());
			}
		}

		if (riderCnt > 12) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("A0704R9", "특약 가입 개수 초과 (12개)");
		}

		if (riderDeathSum > 0 && insAge >= 55) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("A0704R8", "55세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 연금개시나이 : 55세 이상 80세 이하, 납입완료 후 개시 */
		int annuityAge = CmmUtil.toInt(vo.getAnnuityStartAge());
		if (annuityAge < 55 || annuityAge > 80) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("A0704PC", "연금개시나이 범위 외 (55~80세) : " + annuityAge);
		} else if (annuityAge < insAge + CmmUtil.toInt(vo.getPayTermYy())) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("A0704PD", "연금개시나이가 납입완료 나이보다 빠름");
		}

		// 2019.08.04 정수진 CSR-2019-0205 : 고액 가입 시 건강검진 기준 강화
		if (insAge >= 45 && sumAssured >= 200000000L) {
			result.addRequiredDoc(UwConst.DOC_MEDICAL, "45세 이상 고액 가입 건강검진");
		}

		// 2020.02.03 최동욱 CSR-2020-0835 기존 로직 주석처리 (상품 개정)
		// if (insAge > 55 && sumAssured > 100000000L) {
		//     result.addReason("A0704Z1", "55세 초과 고액 가입 보류");
		//     result.setResultCd(UwConst.RESULT_HOLD);
		// }
		// if ("Y".equals(vo.getSmokeYn())) {
		//     result.addExtraRate(10);
		// }

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * 누리저축보험 (S0801) 심사
	 * <pre>
	 * - 상품분류 : 저축
	 * - 가입나이 : 0 ~ 70세
	 * - 최대가입금액 : 100,000만원
	 * - 판매기간 : 20110301 ~ 99991231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	private void judgeS0801(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeS0801";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 0 && insAge <= 70;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("S080101", "가입나이 범위 외 (0~70세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 19) {
			maxSa = 200000000L;
		} else if (insAge <= 29) {
			maxSa = 600000000L;
		} else if (insAge <= 39) {
			maxSa = 1000000000L;
		} else if (insAge <= 49) {
			maxSa = 1000000000L;
		} else if (insAge <= 59) {
			maxSa = 600000000L;
		} else if (insAge <= 69) {
			maxSa = 300000000L;
		} else {
			maxSa = 150000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("S080108", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("S080102", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("S080103", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q06 : 장애 상태 -> 상해 관련 특약 제외
				if ("Q06".equals(discItemCd)) {
					for (NbRiderVO r : riderList) {
						if (UwConst.RIDER_INJURY.equals(r.getRiderTypeCd())) {
							escalate(result, UwConst.RESULT_COND);
							result.addExclusion("X01", "장해부위", 99, r.getRiderCd());
							result.addReason("S080104", "장해 상태 - " + r.getRiderNm() + " 장해부위 부담보");
						}
					}
				}

				// Q08 : 위험 취미 -> 상해 할증
				if ("Q08".equals(discItemCd)) {
					result.addExtraRate(25);
					result.addReason("S080105", "위험 취미 - 상해 할증 25%");
				}

				// 고혈압(I10~I15) : 투약 여부, 진단 후 경과기간, 연령에 따라 판정
				if (diseaseCd.startsWith("I1") && diseaseCd.compareTo("I16") < 0) {
					int elapsedYy = getElapsedYear(disc.getDiagDt(), vo.getContDt());
					if ("Y".equals(disc.getMedicineYn())) {
						if (insAge >= 50) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(50);
							result.addReason("S080111", "고혈압 투약중 50세 이상 - 할증 50%");
						} else if (elapsedYy < 1) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(50);
							result.addReason("S080112", "고혈압 진단 1년 미경과 투약중 - 할증 50%");
						} else {
							result.addReason("S080113", "고혈압 투약 조절중 - 표준체 인수");
						}
					} else if (elapsedYy < 1) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_DIAG, "고혈압 최근 진단 - 진단서/혈압측정기록");
						result.addReason("S080114", "고혈압 1년 이내 진단, 무투약 - 보류");
					}
					continue;
				}

				// 백내장(H25~H26) : 눈 부담보 (수술 예정이면 보류)
				if (diseaseCd.startsWith("H25") || diseaseCd.startsWith("H26")) {
					if ("Q01".equals(discItemCd)) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addReason("S0801B1", "백내장 수술 예정 - 수술 후 재청약");
					} else {
						result.addExclusion("E01", "눈(수정체)", 1, "");
						result.addReason("S0801B2", "백내장 - 눈 1년 부담보");
					}
					continue;
				}

				// 위궤양/십이지장궤양(K25~K28) : 위·십이지장 부담보
				if (diseaseCd.startsWith("K25") || diseaseCd.startsWith("K26") || diseaseCd.startsWith("K27")) {
					result.addExclusion("G01", "위·십이지장", 1, "");
					result.addReason("S0801A1", "위궤양 - 위·십이지장 1년 부담보");
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 2배 이내
			if (riderSa > sumAssured * 2) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("S0801R1", rider.getRiderNm() + " 가입금액이 주계약의 2배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 14일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 14) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("S0801R2", "고지 입원일수 14일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}

			// 연금/저축 상품은 납입면제 외 보장성 특약 부가 불가
			if (!UwConst.RIDER_WAIVER.equals(riderTypeCd) && !UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				escalate(result, UwConst.RESULT_REJECT);
				result.addReason("S0801R4", "연금/저축 상품 보장성 특약 부가 불가 : " + rider.getRiderNm());
			}
		}

		if (riderCnt > 15) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("S0801R9", "특약 가입 개수 초과 (15개)");
		}

		if (riderDeathSum > 0 && insAge >= 50) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("S0801R8", "50세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		// 2023.01.10 한승우 CSR-2023-0365 : 고액 가입 시 건강검진 기준 강화
		if (insAge >= 45 && sumAssured >= 100000000L) {
			result.addRequiredDoc(UwConst.DOC_MEDICAL, "45세 이상 고액 가입 건강검진");
		}

		// 2017.09.09 서준호 CSR-2017-0528 기존 로직 주석처리 (상품 개정)
		// if (insAge > 60 && sumAssured > 100000000L) {
		//     result.addReason("S0801Z1", "60세 초과 고액 가입 보류");
		//     result.setResultCd(UwConst.RESULT_HOLD);
		// }
		// if ("Y".equals(vo.getSmokeYn())) {
		//     result.addExtraRate(10);
		// }

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * 누리비과세저축보험 (S0802) 심사
	 * <pre>
	 * - 상품분류 : 저축
	 * - 가입나이 : 19 ~ 70세
	 * - 최대가입금액 : 100,000만원
	 * - 판매기간 : 20150101 ~ 20171231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	private void judgeS0802(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeS0802";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 19 && insAge <= 70;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("S080201", "가입나이 범위 외 (19~70세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 19) {
			maxSa = 200000000L;
		} else if (insAge <= 29) {
			maxSa = 600000000L;
		} else if (insAge <= 39) {
			maxSa = 1000000000L;
		} else if (insAge <= 49) {
			maxSa = 1000000000L;
		} else if (insAge <= 59) {
			maxSa = 600000000L;
		} else if (insAge <= 69) {
			maxSa = 300000000L;
		} else {
			maxSa = 150000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("S080208", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("S080202", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("S080203", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q06 : 장애 상태 -> 상해 관련 특약 제외
				if ("Q06".equals(discItemCd)) {
					for (NbRiderVO r : riderList) {
						if (UwConst.RIDER_INJURY.equals(r.getRiderTypeCd())) {
							escalate(result, UwConst.RESULT_COND);
							result.addExclusion("X01", "장해부위", 99, r.getRiderCd());
							result.addReason("S080204", "장해 상태 - " + r.getRiderNm() + " 장해부위 부담보");
						}
					}
				}

				// 고지혈증(E78) : 투약 조절중이면 표준체
				if (diseaseCd.startsWith("E78")) {
					result.addReason("S080231", "고지혈증 - 표준체");
					continue;
				}

				// 천식(J45) : 입원 이력 있으면 할증
				if (diseaseCd.startsWith("J45")) {
					if (CmmUtil.toInt(disc.getHospitalDays()) > 0) {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(25);
						result.addReason("S080291", "천식 입원 이력 - 할증 25%");
					}
					continue;
				}

				// 간질환(K70~K77) : 간경화(K74)는 거절, 지방간/간염은 경과에 따라 판정
				if (diseaseCd.startsWith("K7") && diseaseCd.compareTo("K78") < 0) {
					if (diseaseCd.startsWith("K74") || diseaseCd.startsWith("K72")) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("S080241", "간경화/간부전 - 거절");
					} else if (diseaseCd.startsWith("K70") && "3".compareTo(CmmUtil.nvl(vo.getDrinkCd(), "0")) <= 0) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("S080242", "알콜성 간질환 + 과음 - 거절");
					} else if (getElapsedYear(disc.getTreatEndDt(), vo.getContDt()) < 5) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_MEDICAL, "간기능 검사(AST/ALT/GGT)");
						result.addReason("S080243", "간질환 치료종료 5년 미경과 - 간기능검사 후 판정");
					}
					continue;
				}

				// 백내장(H25~H26) : 눈 부담보 (수술 예정이면 보류)
				if (diseaseCd.startsWith("H25") || diseaseCd.startsWith("H26")) {
					if ("Q01".equals(discItemCd)) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addReason("S0802B1", "백내장 수술 예정 - 수술 후 재청약");
					} else {
						result.addExclusion("E01", "눈(수정체)", 1, "");
						result.addReason("S0802B2", "백내장 - 눈 1년 부담보");
					}
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 1배 이내
			if (riderSa > sumAssured * 1) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("S0802R1", rider.getRiderNm() + " 가입금액이 주계약의 1배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 14일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 14) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("S0802R2", "고지 입원일수 14일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}

			// 연금/저축 상품은 납입면제 외 보장성 특약 부가 불가
			if (!UwConst.RIDER_WAIVER.equals(riderTypeCd) && !UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				escalate(result, UwConst.RESULT_REJECT);
				result.addReason("S0802R4", "연금/저축 상품 보장성 특약 부가 불가 : " + rider.getRiderNm());
			}
		}

		if (riderCnt > 15) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("S0802R9", "특약 가입 개수 초과 (15개)");
		}

		if (riderDeathSum > 0 && insAge >= 60) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("S0802R8", "60세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 비과세 저축 : 월 150만원 한도 (소득세법 시행령 제25조) */
		if ("01".equals(vo.getPayCycleCd()) && CmmUtil.toLong(vo.getPremium()) > 1500000L) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("S0802PF", "비과세 월납 보험료 150만원 초과");
		}

		// 2019.10.02 박지영 CSR-2019-0432 : 고액 가입 시 건강검진 기준 강화
		if (insAge >= 55 && sumAssured >= 200000000L) {
			result.addRequiredDoc(UwConst.DOC_MEDICAL, "55세 이상 고액 가입 건강검진");
		}

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * 누리목돈마련저축보험 (S0803) 심사
	 * <pre>
	 * - 상품분류 : 저축
	 * - 가입나이 : 15 ~ 65세
	 * - 최대가입금액 : 50,000만원
	 * - 판매기간 : 20180101 ~ 99991231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	private void judgeS0803(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeS0803";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 15 && insAge <= 65;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("S080301", "가입나이 범위 외 (15~65세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 19) {
			maxSa = 100000000L;
		} else if (insAge <= 29) {
			maxSa = 300000000L;
		} else if (insAge <= 39) {
			maxSa = 500000000L;
		} else if (insAge <= 49) {
			maxSa = 500000000L;
		} else if (insAge <= 59) {
			maxSa = 300000000L;
		} else {
			maxSa = 150000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("S080308", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("S080302", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("S080303", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q06 : 장애 상태 -> 상해 관련 특약 제외
				if ("Q06".equals(discItemCd)) {
					for (NbRiderVO r : riderList) {
						if (UwConst.RIDER_INJURY.equals(r.getRiderTypeCd())) {
							escalate(result, UwConst.RESULT_COND);
							result.addExclusion("X01", "장해부위", 99, r.getRiderCd());
							result.addReason("S080304", "장해 상태 - " + r.getRiderNm() + " 장해부위 부담보");
						}
					}
				}

				// Q08 : 위험 취미 -> 상해 할증
				if ("Q08".equals(discItemCd)) {
					result.addExtraRate(50);
					result.addReason("S080305", "위험 취미 - 상해 할증 50%");
				}

				// 백내장(H25~H26) : 눈 부담보 (수술 예정이면 보류)
				if (diseaseCd.startsWith("H25") || diseaseCd.startsWith("H26")) {
					if ("Q01".equals(discItemCd)) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addReason("S0803B1", "백내장 수술 예정 - 수술 후 재청약");
					} else {
						result.addExclusion("E01", "눈(수정체)", 1, "");
						result.addReason("S0803B2", "백내장 - 눈 1년 부담보");
					}
					continue;
				}

				// 암(C00~C97), 상피내암(D00~D09) 이력
				if (diseaseCd.startsWith("C") || (diseaseCd.startsWith("D0") && diseaseCd.compareTo("D10") < 0)) {
					int elapsedYy = getElapsedYear(disc.getTreatEndDt(), vo.getContDt());
					if (elapsedYy < 5) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("S080361", "암 치료종료 후 5년 미경과 - 거절");
					} else if ("Y".equals(disc.getRecurYn())) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("S080362", "암 재발 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_TREAT, "암 완치 확인 진료기록");
						result.addReason("S080363", "암 치료종료 5년 경과 - 진료기록 확인 후 판정");
					}
					continue;
				}

				// 갑상선(E00~E07) : 결절/항진증은 갑상선 부담보
				if (diseaseCd.startsWith("E0") && diseaseCd.compareTo("E08") < 0) {
					result.addExclusion("T01", "갑상선", 5, "");
					result.addReason("S080351", "갑상선 질환 - 갑상선 5년 부담보");
					continue;
				}

				// 천식(J45) : 입원 이력 있으면 할증
				if (diseaseCd.startsWith("J45")) {
					if (CmmUtil.toInt(disc.getHospitalDays()) > 0) {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(25);
						result.addReason("S080391", "천식 입원 이력 - 할증 25%");
					}
					continue;
				}

				// 추간판탈출증(M50~M51) : 척추 부담보
				if (diseaseCd.startsWith("M50") || diseaseCd.startsWith("M51")) {
					int exclYy = "Y".equals(disc.getSurgeryYn()) ? 5 : 3;
					result.addExclusion("S01", "척추(경추/요추)", exclYy, "");
					result.addReason("S080371", "디스크 - 척추 " + exclYy + "년 부담보");
					continue;
				}

				// 우울증/불안장애(F32~F41)
				if (diseaseCd.startsWith("F3") || diseaseCd.startsWith("F41")) {
					if (CmmUtil.toInt(disc.getHospitalDays()) > 0) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("S080381", "정신질환 입원 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_QUESTION, "정신질환 추가질문서");
						result.addReason("S080382", "우울증/불안장애 통원치료 - 추가질문서");
					}
					continue;
				}

				// 고혈압(I10~I15) : 투약 여부, 진단 후 경과기간, 연령에 따라 판정
				if (diseaseCd.startsWith("I1") && diseaseCd.compareTo("I16") < 0) {
					int elapsedYy = getElapsedYear(disc.getDiagDt(), vo.getContDt());
					if ("Y".equals(disc.getMedicineYn())) {
						if (insAge >= 50) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(25);
							result.addReason("S080311", "고혈압 투약중 50세 이상 - 할증 25%");
						} else if (elapsedYy < 1) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(50);
							result.addReason("S080312", "고혈압 진단 1년 미경과 투약중 - 할증 50%");
						} else {
							result.addReason("S080313", "고혈압 투약 조절중 - 표준체 인수");
						}
					} else if (elapsedYy < 1) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_DIAG, "고혈압 최근 진단 - 진단서/혈압측정기록");
						result.addReason("S080314", "고혈압 1년 이내 진단, 무투약 - 보류");
					}
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 3배 이내
			if (riderSa > sumAssured * 3) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("S0803R1", rider.getRiderNm() + " 가입금액이 주계약의 3배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 30일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 30) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("S0803R2", "고지 입원일수 30일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}

			// 연금/저축 상품은 납입면제 외 보장성 특약 부가 불가
			if (!UwConst.RIDER_WAIVER.equals(riderTypeCd) && !UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				escalate(result, UwConst.RESULT_REJECT);
				result.addReason("S0803R4", "연금/저축 상품 보장성 특약 부가 불가 : " + rider.getRiderNm());
			}
		}

		if (riderCnt > 10) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("S0803R9", "특약 가입 개수 초과 (10개)");
		}

		if (riderDeathSum > 0 && insAge >= 55) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("S0803R8", "55세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		// 2019.04.17 강민호 CSR-2019-0893 기존 로직 주석처리 (상품 개정)
		// if (insAge > 65 && sumAssured > 100000000L) {
		//     result.addReason("S0803Z1", "65세 초과 고액 가입 보류");
		//     result.setResultCd(UwConst.RESULT_HOLD);
		// }
		// if ("Y".equals(vo.getSmokeYn())) {
		//     result.addExtraRate(10);
		// }

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * (무)누리치아보험 (H0901) 심사
	 * <pre>
	 * - 상품분류 : 기타보장
	 * - 가입나이 : 5 ~ 65세
	 * - 최대가입금액 : 1,000만원
	 * - 판매기간 : 20160701 ~ 99991231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	private void judgeH0901(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeH0901";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 5 && insAge <= 65;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H090101", "가입나이 범위 외 (5~65세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 19) {
			maxSa = 10000000L;
		} else if (insAge <= 29) {
			maxSa = 10000000L;
		} else if (insAge <= 39) {
			maxSa = 10000000L;
		} else if (insAge <= 49) {
			maxSa = 10000000L;
		} else if (insAge <= 59) {
			maxSa = 10000000L;
		} else {
			maxSa = 10000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("H090108", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("H090102", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("H090103", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q06 : 장애 상태 -> 상해 관련 특약 제외
				if ("Q06".equals(discItemCd)) {
					for (NbRiderVO r : riderList) {
						if (UwConst.RIDER_INJURY.equals(r.getRiderTypeCd())) {
							escalate(result, UwConst.RESULT_COND);
							result.addExclusion("X01", "장해부위", 99, r.getRiderCd());
							result.addReason("H090104", "장해 상태 - " + r.getRiderNm() + " 장해부위 부담보");
						}
					}
				}

				// Q11 : 임신 -> 출산 관련 입원/수술 부담보
				if ("Q11".equals(discItemCd) && "2".equals(vo.getSexCd())) {
					result.addExclusion("P01", "임신·출산", 1, "");
					result.addReason("H090106", "임신중 - 임신·출산 관련 1년 부담보");
				}

				// 치아질환(K02~K08) - 치료중 치아는 부담보
				if (diseaseCd.startsWith("K0") && diseaseCd.compareTo("K09") < 0 && !diseaseCd.startsWith("K00")) {
					result.addExclusion("D01", "치료중 치아", 2, "");
					result.addReason("H0901F1", "치아 치료중 - 해당 치아 2년 부담보");
					continue;
				}

				// 백내장(H25~H26) : 눈 부담보 (수술 예정이면 보류)
				if (diseaseCd.startsWith("H25") || diseaseCd.startsWith("H26")) {
					if ("Q01".equals(discItemCd)) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addReason("H0901B1", "백내장 수술 예정 - 수술 후 재청약");
					} else {
						result.addExclusion("E01", "눈(수정체)", 1, "");
						result.addReason("H0901B2", "백내장 - 눈 1년 부담보");
					}
					continue;
				}

				// 천식(J45) : 입원 이력 있으면 할증
				if (diseaseCd.startsWith("J45")) {
					if (CmmUtil.toInt(disc.getHospitalDays()) > 0) {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(25);
						result.addReason("H090191", "천식 입원 이력 - 할증 25%");
					}
					continue;
				}

				// 고지혈증(E78) : 투약 조절중이면 표준체
				if (diseaseCd.startsWith("E78")) {
					result.addReason("H090131", "고지혈증 - 표준체");
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 5배 이내
			if (riderSa > sumAssured * 5) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0901R1", rider.getRiderNm() + " 가입금액이 주계약의 5배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 20일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 20) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("H0901R2", "고지 입원일수 20일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}
		}

		if (riderCnt > 15) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("H0901R9", "특약 가입 개수 초과 (15개)");
		}

		if (riderDeathSum > 0 && insAge >= 50) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0901R8", "50세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		// 2023.03.11 강민호 CSR-2023-0688 : 고액 가입 시 건강검진 기준 강화
		if (insAge >= 50 && sumAssured >= 100000000L) {
			result.addRequiredDoc(UwConst.DOC_MEDICAL, "50세 이상 고액 가입 건강검진");
		}

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * (무)누리간병보험 (H0902) 심사
	 * <pre>
	 * - 상품분류 : 기타보장
	 * - 가입나이 : 30 ~ 75세
	 * - 최대가입금액 : 5,000만원
	 * - 판매기간 : 20170301 ~ 99991231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	private void judgeH0902(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeH0902";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 30 && insAge <= 75;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H090201", "가입나이 범위 외 (30~75세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 39) {
			maxSa = 50000000L;
		} else if (insAge <= 49) {
			maxSa = 50000000L;
		} else if (insAge <= 59) {
			maxSa = 30000000L;
		} else if (insAge <= 69) {
			maxSa = 10000000L;
		} else {
			maxSa = 10000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("H090208", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("H090202", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("H090203", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q06 : 장애 상태 -> 상해 관련 특약 제외
				if ("Q06".equals(discItemCd)) {
					for (NbRiderVO r : riderList) {
						if (UwConst.RIDER_INJURY.equals(r.getRiderTypeCd())) {
							escalate(result, UwConst.RESULT_COND);
							result.addExclusion("X01", "장해부위", 99, r.getRiderCd());
							result.addReason("H090204", "장해 상태 - " + r.getRiderNm() + " 장해부위 부담보");
						}
					}
				}

				// Q11 : 임신 -> 출산 관련 입원/수술 부담보
				if ("Q11".equals(discItemCd) && "2".equals(vo.getSexCd())) {
					result.addExclusion("P01", "임신·출산", 1, "");
					result.addReason("H090206", "임신중 - 임신·출산 관련 1년 부담보");
				}

				// 갑상선(E00~E07) : 결절/항진증은 갑상선 부담보
				if (diseaseCd.startsWith("E0") && diseaseCd.compareTo("E08") < 0) {
					result.addExclusion("T01", "갑상선", 5, "");
					result.addReason("H090251", "갑상선 질환 - 갑상선 5년 부담보");
					continue;
				}

				// 천식(J45) : 입원 이력 있으면 할증
				if (diseaseCd.startsWith("J45")) {
					if (CmmUtil.toInt(disc.getHospitalDays()) > 0) {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(25);
						result.addReason("H090291", "천식 입원 이력 - 할증 25%");
					}
					continue;
				}

				// 암(C00~C97), 상피내암(D00~D09) 이력
				if (diseaseCd.startsWith("C") || (diseaseCd.startsWith("D0") && diseaseCd.compareTo("D10") < 0)) {
					int elapsedYy = getElapsedYear(disc.getTreatEndDt(), vo.getContDt());
					if (elapsedYy < 10) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H090261", "암 치료종료 후 10년 미경과 - 거절");
					} else if ("Y".equals(disc.getRecurYn())) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H090262", "암 재발 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_TREAT, "암 완치 확인 진료기록");
						result.addReason("H090263", "암 치료종료 10년 경과 - 진료기록 확인 후 판정");
					}
					continue;
				}

				// 만성신장병(N18)
				if (diseaseCd.startsWith("N18")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0902D1", "만성신장병 - 거절");
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 5배 이내
			if (riderSa > sumAssured * 5) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0902R1", rider.getRiderNm() + " 가입금액이 주계약의 5배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 20일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 20) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("H0902R2", "고지 입원일수 20일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}
		}

		if (riderCnt > 10) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("H0902R9", "특약 가입 개수 초과 (10개)");
		}

		if (riderDeathSum > 0 && insAge >= 60) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0902R8", "60세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		// 2024.10.18 조은비 CSR-2024-0557 : 고액 가입 시 건강검진 기준 강화
		if (insAge >= 45 && sumAssured >= 200000000L) {
			result.addRequiredDoc(UwConst.DOC_MEDICAL, "45세 이상 고액 가입 건강검진");
		}

		// 2020.05.24 임재현 CSR-2020-0020 기존 로직 주석처리 (상품 개정)
		// if (insAge > 65 && sumAssured > 100000000L) {
		//     result.addReason("H0902Z1", "65세 초과 고액 가입 보류");
		//     result.setResultCd(UwConst.RESULT_HOLD);
		// }
		// if ("Y".equals(vo.getSmokeYn())) {
		//     result.addExtraRate(10);
		// }

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * (무)누리치매보험 (H0903) 심사
	 * <pre>
	 * - 상품분류 : 기타보장
	 * - 가입나이 : 40 ~ 80세
	 * - 최대가입금액 : 3,000만원
	 * - 판매기간 : 20190901 ~ 99991231
	 * - 심사구분 : 간편심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	private void judgeH0903(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeH0903";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 40 && insAge <= 80;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H090301", "가입나이 범위 외 (40~80세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 49) {
			maxSa = 30000000L;
		} else if (insAge <= 59) {
			maxSa = 10000000L;
		} else if (insAge <= 69) {
			maxSa = 10000000L;
		} else {
			maxSa = 10000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("H090308", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// [간편심사] 3개 고지항목만 확인한다. 하나라도 '예'이면 거절 (질병코드 판정 안 함)
				if ("S01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0903S1", "[간편] 3개월 이내 입원/수술/추가검사 소견 - 거절");
				} else if ("S02".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0903S2", "[간편] 2년 이내 입원/수술 - 거절");
				} else if ("S03".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0903S3", "[간편] 5년 이내 암 진단/입원/수술 - 거절");
				} else if (discItemCd.startsWith("Q")) {
					// 간편심사 상품에 일반 고지가 들어온 경우 무시 (청약서 양식 혼용)
					LOGGER.warn(methodNm + " 간편심사 상품 일반고지 무시 : " + discItemCd);
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 1배 이내
			if (riderSa > sumAssured * 1) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0903R1", rider.getRiderNm() + " 가입금액이 주계약의 1배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 20일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 20) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("H0903R2", "고지 입원일수 20일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}
		}

		if (riderCnt > 10) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("H0903R9", "특약 가입 개수 초과 (10개)");
		}

		if (riderDeathSum > 0 && insAge >= 55) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0903R8", "55세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 치매보험 : 60세 이상은 인지기능 검사 */
		if (insAge >= 60) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_MEDICAL, "인지기능검사(MMSE)");
			result.addReason("H0903PG", "60세 이상 치매보험 - 인지기능검사");
		}

		// 2017.08.12 한승우 CSR-2017-0581 : 고액 가입 시 건강검진 기준 강화
		if (insAge >= 45 && sumAssured >= 100000000L) {
			result.addRequiredDoc(UwConst.DOC_MEDICAL, "45세 이상 고액 가입 건강검진");
		}

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}


	/* ======================================================================
	 * 5. 2014.07 / 2019.04 룰 개정 이전 룰 (보존용 - 호출하지 않음)
	 * ====================================================================== */

	/**
	 * @deprecated 2014.07 룰 개정으로 judgeL0101 로 대체. 사용하지 않음.
	 * (무)누리든든종신보험 (L0101) 심사 (2014 개정 이전 룰 - 미사용)
	 * <pre>
	 * - 상품분류 : 종신
	 * - 가입나이 : 15 ~ 65세
	 * - 최대가입금액 : 200,000만원
	 * - 판매기간 : 20110301 ~ 99991231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	@Deprecated
	private void judgeL0101_2014(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeL0101_2014";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 15 && insAge <= 65;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("L010101", "가입나이 범위 외 (15~65세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 19) {
			maxSa = 400000000L;
		} else if (insAge <= 29) {
			maxSa = 1200000000L;
		} else if (insAge <= 39) {
			maxSa = 2000000000L;
		} else if (insAge <= 49) {
			maxSa = 2000000000L;
		} else if (insAge <= 59) {
			maxSa = 1200000000L;
		} else {
			maxSa = 600000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("L010108", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("L010102", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("L010103", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q06 : 장애 상태 -> 상해 관련 특약 제외
				if ("Q06".equals(discItemCd)) {
					for (NbRiderVO r : riderList) {
						if (UwConst.RIDER_INJURY.equals(r.getRiderTypeCd())) {
							escalate(result, UwConst.RESULT_COND);
							result.addExclusion("X01", "장해부위", 99, r.getRiderCd());
							result.addReason("L010104", "장해 상태 - " + r.getRiderNm() + " 장해부위 부담보");
						}
					}
				}

				// Q08 : 위험 취미 -> 상해 할증
				if ("Q08".equals(discItemCd)) {
					result.addExtraRate(25);
					result.addReason("L010105", "위험 취미 - 상해 할증 25%");
				}

				// 암(C00~C97), 상피내암(D00~D09) 이력
				if (diseaseCd.startsWith("C") || (diseaseCd.startsWith("D0") && diseaseCd.compareTo("D10") < 0)) {
					int elapsedYy = getElapsedYear(disc.getTreatEndDt(), vo.getContDt());
					if (elapsedYy < 10) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L010161", "암 치료종료 후 10년 미경과 - 거절");
					} else if ("Y".equals(disc.getRecurYn())) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L010162", "암 재발 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_TREAT, "암 완치 확인 진료기록");
						result.addReason("L010163", "암 치료종료 10년 경과 - 진료기록 확인 후 판정");
					}
					continue;
				}

				// 허혈성심장질환(I20~I25), 뇌혈관질환(I60~I69)
				if ((diseaseCd.startsWith("I2") && diseaseCd.compareTo("I26") < 0) || diseaseCd.startsWith("I6")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("L0101C1", "심뇌혈관질환 이력 - 거절");
					continue;
				}

				// 우울증/불안장애(F32~F41)
				if (diseaseCd.startsWith("F3") || diseaseCd.startsWith("F41")) {
					if (CmmUtil.toInt(disc.getHospitalDays()) > 0) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L010181", "정신질환 입원 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_QUESTION, "정신질환 추가질문서");
						result.addReason("L010182", "우울증/불안장애 통원치료 - 추가질문서");
					}
					continue;
				}

				// 위궤양/십이지장궤양(K25~K28) : 위·십이지장 부담보
				if (diseaseCd.startsWith("K25") || diseaseCd.startsWith("K26") || diseaseCd.startsWith("K27")) {
					result.addExclusion("G01", "위·십이지장", 1, "");
					result.addReason("L0101A1", "위궤양 - 위·십이지장 1년 부담보");
					continue;
				}

				// 천식(J45) : 입원 이력 있으면 할증
				if (diseaseCd.startsWith("J45")) {
					if (CmmUtil.toInt(disc.getHospitalDays()) > 0) {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(25);
						result.addReason("L010191", "천식 입원 이력 - 할증 25%");
					}
					continue;
				}

				// 간질환(K70~K77) : 간경화(K74)는 거절, 지방간/간염은 경과에 따라 판정
				if (diseaseCd.startsWith("K7") && diseaseCd.compareTo("K78") < 0) {
					if (diseaseCd.startsWith("K74") || diseaseCd.startsWith("K72")) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L010141", "간경화/간부전 - 거절");
					} else if (diseaseCd.startsWith("K70") && "3".compareTo(CmmUtil.nvl(vo.getDrinkCd(), "0")) <= 0) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L010142", "알콜성 간질환 + 과음 - 거절");
					} else if (getElapsedYear(disc.getTreatEndDt(), vo.getContDt()) < 3) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_MEDICAL, "간기능 검사(AST/ALT/GGT)");
						result.addReason("L010143", "간질환 치료종료 3년 미경과 - 간기능검사 후 판정");
					}
					continue;
				}

				// 당뇨(E10~E14) : 인슐린 치료 또는 합병증은 거절, 경구약 조절은 할증
				if (diseaseCd.startsWith("E1") && diseaseCd.compareTo("E15") < 0) {
					if (diseaseCd.startsWith("E10")) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L010121", "제1형 당뇨 - 거절");
					} else if ("Y".equals(disc.getSurgeryYn()) || CmmUtil.toInt(disc.getHospitalDays()) > 7) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L010122", "당뇨 합병증(입원/수술) - 거절");
					} else if (insAge < 40) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_MEDICAL, "40세 미만 당뇨 - 당화혈색소 검사");
						result.addReason("L010123", "40세 미만 당뇨 - 검진 후 판정");
					} else {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(50);
						result.addReason("L010124", "제2형 당뇨 경구약 조절 - 할증 50%");
					}
					continue;
				}

				// 고지혈증(E78) : 투약 조절중이면 표준체
				if (diseaseCd.startsWith("E78")) {
					result.addReason("L010131", "고지혈증 - 표준체");
					continue;
				}

				// 만성신장병(N18)
				if (diseaseCd.startsWith("N18")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("L0101D1", "만성신장병 - 거절");
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 2배 이내
			if (riderSa > sumAssured * 2) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("L0101R1", rider.getRiderNm() + " 가입금액이 주계약의 2배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 14일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 14) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("L0101R2", "고지 입원일수 14일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}

			// 소액암 진단특약은 갑상선 부담보와 중복 가입 불가
			if ("R60004".equals(rider.getRiderCd()) && hasExclusion(result, "T01")) {
				escalate(result, UwConst.RESULT_COND);
				result.addReason("L0101R3", "갑상선 부담보 - 소액암진단특약 가입 제한");
			}
		}

		if (riderCnt > 15) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("L0101R9", "특약 가입 개수 초과 (15개)");
		}

		if (riderDeathSum > 0 && insAge >= 50) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("L0101R8", "50세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 비흡연 우량체 : 비흡연 + BMI 18.5~25 + 50세 미만 + 고지 없음 */
		if (!"Y".equals(vo.getSmokeYn()) && insAge < 50 && countDisclosure(discList) == 0) {
			double bmi = calcBmi(vo.getHeightCm(), vo.getWeightKg());
			if (bmi >= 18.5 && bmi < 25.0 && UwConst.GRADE_STD.equals(result.getGradeCd())) {
				result.setGradeCd(UwConst.GRADE_PREFER);
				result.addReason("L0101P1", "비흡연 우량체");
			}
		} else if ("Y".equals(vo.getSmokeYn()) && insAge >= 50) {
			result.addExtraRate(15);
			result.addReason("L0101P2", "흡연자 50세 이상 - 할증 15%");
		}

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * @deprecated 2014.07 룰 개정으로 judgeL0102 로 대체. 사용하지 않음.
	 * (무)누리평생종신보험 (L0102) 심사 (2014 개정 이전 룰 - 미사용)
	 * <pre>
	 * - 상품분류 : 종신
	 * - 가입나이 : 15 ~ 70세
	 * - 최대가입금액 : 150,000만원
	 * - 판매기간 : 20120701 ~ 20181231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	@Deprecated
	private void judgeL0102_2014(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeL0102_2014";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 15 && insAge <= 65;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("L010201", "가입나이 범위 외 (15~65세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 19) {
			maxSa = 300000000L;
		} else if (insAge <= 29) {
			maxSa = 900000000L;
		} else if (insAge <= 39) {
			maxSa = 1500000000L;
		} else if (insAge <= 49) {
			maxSa = 1500000000L;
		} else if (insAge <= 59) {
			maxSa = 900000000L;
		} else if (insAge <= 69) {
			maxSa = 450000000L;
		} else {
			maxSa = 220000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("L010208", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("L010202", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("L010203", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q06 : 장애 상태 -> 상해 관련 특약 제외
				if ("Q06".equals(discItemCd)) {
					for (NbRiderVO r : riderList) {
						if (UwConst.RIDER_INJURY.equals(r.getRiderTypeCd())) {
							escalate(result, UwConst.RESULT_COND);
							result.addExclusion("X01", "장해부위", 99, r.getRiderCd());
							result.addReason("L010204", "장해 상태 - " + r.getRiderNm() + " 장해부위 부담보");
						}
					}
				}

				// Q11 : 임신 -> 출산 관련 입원/수술 부담보
				if ("Q11".equals(discItemCd) && "2".equals(vo.getSexCd())) {
					result.addExclusion("P01", "임신·출산", 1, "");
					result.addReason("L010206", "임신중 - 임신·출산 관련 1년 부담보");
				}

				// 암(C00~C97), 상피내암(D00~D09) 이력
				if (diseaseCd.startsWith("C") || (diseaseCd.startsWith("D0") && diseaseCd.compareTo("D10") < 0)) {
					int elapsedYy = getElapsedYear(disc.getTreatEndDt(), vo.getContDt());
					if (elapsedYy < 10) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L010261", "암 치료종료 후 10년 미경과 - 거절");
					} else if ("Y".equals(disc.getRecurYn())) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L010262", "암 재발 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_TREAT, "암 완치 확인 진료기록");
						result.addReason("L010263", "암 치료종료 10년 경과 - 진료기록 확인 후 판정");
					}
					continue;
				}

				// 허혈성심장질환(I20~I25), 뇌혈관질환(I60~I69)
				if ((diseaseCd.startsWith("I2") && diseaseCd.compareTo("I26") < 0) || diseaseCd.startsWith("I6")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("L0102C1", "심뇌혈관질환 이력 - 거절");
					continue;
				}

				// 만성신장병(N18)
				if (diseaseCd.startsWith("N18")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("L0102D1", "만성신장병 - 거절");
					continue;
				}

				// 우울증/불안장애(F32~F41)
				if (diseaseCd.startsWith("F3") || diseaseCd.startsWith("F41")) {
					if (CmmUtil.toInt(disc.getHospitalDays()) > 0) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L010281", "정신질환 입원 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_QUESTION, "정신질환 추가질문서");
						result.addReason("L010282", "우울증/불안장애 통원치료 - 추가질문서");
					}
					continue;
				}

				// 천식(J45) : 입원 이력 있으면 할증
				if (diseaseCd.startsWith("J45")) {
					if (CmmUtil.toInt(disc.getHospitalDays()) > 0) {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(25);
						result.addReason("L010291", "천식 입원 이력 - 할증 25%");
					}
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 2배 이내
			if (riderSa > sumAssured * 2) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("L0102R1", rider.getRiderNm() + " 가입금액이 주계약의 2배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 30일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 30) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("L0102R2", "고지 입원일수 30일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}

			// 소액암 진단특약은 갑상선 부담보와 중복 가입 불가
			if ("R60004".equals(rider.getRiderCd()) && hasExclusion(result, "T01")) {
				escalate(result, UwConst.RESULT_COND);
				result.addReason("L0102R3", "갑상선 부담보 - 소액암진단특약 가입 제한");
			}
		}

		if (riderCnt > 10) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("L0102R9", "특약 가입 개수 초과 (10개)");
		}

		if (riderDeathSum > 0 && insAge >= 50) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("L0102R8", "50세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 비흡연 우량체 : 비흡연 + BMI 18.5~25 + 50세 미만 + 고지 없음 */
		if (!"Y".equals(vo.getSmokeYn()) && insAge < 50 && countDisclosure(discList) == 0) {
			double bmi = calcBmi(vo.getHeightCm(), vo.getWeightKg());
			if (bmi >= 18.5 && bmi < 25.0 && UwConst.GRADE_STD.equals(result.getGradeCd())) {
				result.setGradeCd(UwConst.GRADE_PREFER);
				result.addReason("L0102P1", "비흡연 우량체");
			}
		} else if ("Y".equals(vo.getSmokeYn()) && insAge >= 50) {
			result.addExtraRate(15);
			result.addReason("L0102P2", "흡연자 50세 이상 - 할증 15%");
		}

		// 2013.03.17 황보람 CSR-2013-0850 기존 로직 주석처리 (상품 개정)
		// if (insAge > 65 && sumAssured > 100000000L) {
		//     result.addReason("L0102Z1", "65세 초과 고액 가입 보류");
		//     result.setResultCd(UwConst.RESULT_HOLD);
		// }
		// if ("Y".equals(vo.getSmokeYn())) {
		//     result.addExtraRate(10);
		// }

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * @deprecated 2019.04 룰 개정으로 judgeL0103 로 대체. 사용하지 않음.
	 * (무)누리스마트종신보험 (L0103) 심사 (2019 개정 이전 룰 - 미사용)
	 * <pre>
	 * - 상품분류 : 종신
	 * - 가입나이 : 19 ~ 60세
	 * - 최대가입금액 : 300,000만원
	 * - 판매기간 : 20150401 ~ 99991231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	@Deprecated
	private void judgeL0103_2019(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeL0103_2019";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 19 && insAge <= 60;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("L010301", "가입나이 범위 외 (19~60세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 19) {
			maxSa = 600000000L;
		} else if (insAge <= 29) {
			maxSa = 1800000000L;
		} else if (insAge <= 39) {
			maxSa = 3000000000L;
		} else if (insAge <= 49) {
			maxSa = 3000000000L;
		} else if (insAge <= 59) {
			maxSa = 1800000000L;
		} else {
			maxSa = 900000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("L010308", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("L010302", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("L010303", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q08 : 위험 취미 -> 상해 할증
				if ("Q08".equals(discItemCd)) {
					result.addExtraRate(25);
					result.addReason("L010305", "위험 취미 - 상해 할증 25%");
				}

				// Q11 : 임신 -> 출산 관련 입원/수술 부담보
				if ("Q11".equals(discItemCd) && "2".equals(vo.getSexCd())) {
					result.addExclusion("P01", "임신·출산", 1, "");
					result.addReason("L010306", "임신중 - 임신·출산 관련 1년 부담보");
				}

				// 암(C00~C97), 상피내암(D00~D09) 이력
				if (diseaseCd.startsWith("C") || (diseaseCd.startsWith("D0") && diseaseCd.compareTo("D10") < 0)) {
					int elapsedYy = getElapsedYear(disc.getTreatEndDt(), vo.getContDt());
					if (elapsedYy < 10) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L010361", "암 치료종료 후 10년 미경과 - 거절");
					} else if ("Y".equals(disc.getRecurYn())) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L010362", "암 재발 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_TREAT, "암 완치 확인 진료기록");
						result.addReason("L010363", "암 치료종료 10년 경과 - 진료기록 확인 후 판정");
					}
					continue;
				}

				// 허혈성심장질환(I20~I25), 뇌혈관질환(I60~I69)
				if ((diseaseCd.startsWith("I2") && diseaseCd.compareTo("I26") < 0) || diseaseCd.startsWith("I6")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("L0103C1", "심뇌혈관질환 이력 - 거절");
					continue;
				}

				// 우울증/불안장애(F32~F41)
				if (diseaseCd.startsWith("F3") || diseaseCd.startsWith("F41")) {
					if (CmmUtil.toInt(disc.getHospitalDays()) > 0) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L010381", "정신질환 입원 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_QUESTION, "정신질환 추가질문서");
						result.addReason("L010382", "우울증/불안장애 통원치료 - 추가질문서");
					}
					continue;
				}

				// 당뇨(E10~E14) : 인슐린 치료 또는 합병증은 거절, 경구약 조절은 할증
				if (diseaseCd.startsWith("E1") && diseaseCd.compareTo("E15") < 0) {
					if (diseaseCd.startsWith("E10")) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L010321", "제1형 당뇨 - 거절");
					} else if ("Y".equals(disc.getSurgeryYn()) || CmmUtil.toInt(disc.getHospitalDays()) > 7) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L010322", "당뇨 합병증(입원/수술) - 거절");
					} else if (insAge < 45) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_MEDICAL, "45세 미만 당뇨 - 당화혈색소 검사");
						result.addReason("L010323", "45세 미만 당뇨 - 검진 후 판정");
					} else {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(100);
						result.addReason("L010324", "제2형 당뇨 경구약 조절 - 할증 100%");
					}
					continue;
				}

				// 백내장(H25~H26) : 눈 부담보 (수술 예정이면 보류)
				if (diseaseCd.startsWith("H25") || diseaseCd.startsWith("H26")) {
					if ("Q01".equals(discItemCd)) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addReason("L0103B1", "백내장 수술 예정 - 수술 후 재청약");
					} else {
						result.addExclusion("E01", "눈(수정체)", 1, "");
						result.addReason("L0103B2", "백내장 - 눈 1년 부담보");
					}
					continue;
				}

				// 천식(J45) : 입원 이력 있으면 할증
				if (diseaseCd.startsWith("J45")) {
					if (CmmUtil.toInt(disc.getHospitalDays()) > 0) {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(25);
						result.addReason("L010391", "천식 입원 이력 - 할증 25%");
					}
					continue;
				}

				// 고혈압(I10~I15) : 투약 여부, 진단 후 경과기간, 연령에 따라 판정
				if (diseaseCd.startsWith("I1") && diseaseCd.compareTo("I16") < 0) {
					int elapsedYy = getElapsedYear(disc.getDiagDt(), vo.getContDt());
					if ("Y".equals(disc.getMedicineYn())) {
						if (insAge >= 45) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(25);
							result.addReason("L010311", "고혈압 투약중 45세 이상 - 할증 25%");
						} else if (elapsedYy < 3) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(100);
							result.addReason("L010312", "고혈압 진단 3년 미경과 투약중 - 할증 100%");
						} else {
							result.addReason("L010313", "고혈압 투약 조절중 - 표준체 인수");
						}
					} else if (elapsedYy < 1) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_DIAG, "고혈압 최근 진단 - 진단서/혈압측정기록");
						result.addReason("L010314", "고혈압 1년 이내 진단, 무투약 - 보류");
					}
					continue;
				}

				// 갑상선(E00~E07) : 결절/항진증은 갑상선 부담보
				if (diseaseCd.startsWith("E0") && diseaseCd.compareTo("E08") < 0) {
					result.addExclusion("T01", "갑상선", 5, "");
					result.addReason("L010351", "갑상선 질환 - 갑상선 5년 부담보");
					continue;
				}

				// 추간판탈출증(M50~M51) : 척추 부담보
				if (diseaseCd.startsWith("M50") || diseaseCd.startsWith("M51")) {
					int exclYy = "Y".equals(disc.getSurgeryYn()) ? 5 : 3;
					result.addExclusion("S01", "척추(경추/요추)", exclYy, "");
					result.addReason("L010371", "디스크 - 척추 " + exclYy + "년 부담보");
					continue;
				}

				// 만성신장병(N18)
				if (diseaseCd.startsWith("N18")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("L0103D1", "만성신장병 - 거절");
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 1배 이내
			if (riderSa > sumAssured * 1) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("L0103R1", rider.getRiderNm() + " 가입금액이 주계약의 1배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 20일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 20) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("L0103R2", "고지 입원일수 20일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}

			// 소액암 진단특약은 갑상선 부담보와 중복 가입 불가
			if ("R60004".equals(rider.getRiderCd()) && hasExclusion(result, "T01")) {
				escalate(result, UwConst.RESULT_COND);
				result.addReason("L0103R3", "갑상선 부담보 - 소액암진단특약 가입 제한");
			}
		}

		if (riderCnt > 15) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("L0103R9", "특약 가입 개수 초과 (15개)");
		}

		if (riderDeathSum > 0 && insAge >= 50) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("L0103R8", "50세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 비흡연 우량체 : 비흡연 + BMI 18.5~25 + 50세 미만 + 고지 없음 */
		if (!"Y".equals(vo.getSmokeYn()) && insAge < 50 && countDisclosure(discList) == 0) {
			double bmi = calcBmi(vo.getHeightCm(), vo.getWeightKg());
			if (bmi >= 18.5 && bmi < 25.0 && UwConst.GRADE_STD.equals(result.getGradeCd())) {
				result.setGradeCd(UwConst.GRADE_PREFER);
				result.addReason("L0103P1", "비흡연 우량체");
			}
		} else if ("Y".equals(vo.getSmokeYn()) && insAge >= 40) {
			result.addExtraRate(15);
			result.addReason("L0103P2", "흡연자 40세 이상 - 할증 15%");
		}

		// 2016.12.25 한승우 CSR-2016-0108 : 고액 가입 시 건강검진 기준 강화
		if (insAge >= 45 && sumAssured >= 200000000L) {
			result.addRequiredDoc(UwConst.DOC_MEDICAL, "45세 이상 고액 가입 건강검진");
		}

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * @deprecated 2019.04 룰 개정으로 judgeL0104 로 대체. 사용하지 않음.
	 * (무)누리하이브리드종신보험 (L0104) 심사 (2019 개정 이전 룰 - 미사용)
	 * <pre>
	 * - 상품분류 : 종신
	 * - 가입나이 : 15 ~ 65세
	 * - 최대가입금액 : 200,000만원
	 * - 판매기간 : 20170101 ~ 99991231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	@Deprecated
	private void judgeL0104_2019(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeL0104_2019";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 15 && insAge <= 65;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("L010401", "가입나이 범위 외 (15~65세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 19) {
			maxSa = 400000000L;
		} else if (insAge <= 29) {
			maxSa = 1200000000L;
		} else if (insAge <= 39) {
			maxSa = 2000000000L;
		} else if (insAge <= 49) {
			maxSa = 2000000000L;
		} else if (insAge <= 59) {
			maxSa = 1200000000L;
		} else {
			maxSa = 600000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("L010408", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("L010402", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("L010403", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q06 : 장애 상태 -> 상해 관련 특약 제외
				if ("Q06".equals(discItemCd)) {
					for (NbRiderVO r : riderList) {
						if (UwConst.RIDER_INJURY.equals(r.getRiderTypeCd())) {
							escalate(result, UwConst.RESULT_COND);
							result.addExclusion("X01", "장해부위", 99, r.getRiderCd());
							result.addReason("L010404", "장해 상태 - " + r.getRiderNm() + " 장해부위 부담보");
						}
					}
				}

				// Q08 : 위험 취미 -> 상해 할증
				if ("Q08".equals(discItemCd)) {
					result.addExtraRate(50);
					result.addReason("L010405", "위험 취미 - 상해 할증 50%");
				}

				// Q11 : 임신 -> 출산 관련 입원/수술 부담보
				if ("Q11".equals(discItemCd) && "2".equals(vo.getSexCd())) {
					result.addExclusion("P01", "임신·출산", 1, "");
					result.addReason("L010406", "임신중 - 임신·출산 관련 1년 부담보");
				}

				// 암(C00~C97), 상피내암(D00~D09) 이력
				if (diseaseCd.startsWith("C") || (diseaseCd.startsWith("D0") && diseaseCd.compareTo("D10") < 0)) {
					int elapsedYy = getElapsedYear(disc.getTreatEndDt(), vo.getContDt());
					if (elapsedYy < 5) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L010461", "암 치료종료 후 5년 미경과 - 거절");
					} else if ("Y".equals(disc.getRecurYn())) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L010462", "암 재발 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_TREAT, "암 완치 확인 진료기록");
						result.addReason("L010463", "암 치료종료 5년 경과 - 진료기록 확인 후 판정");
					}
					continue;
				}

				// 허혈성심장질환(I20~I25), 뇌혈관질환(I60~I69)
				if ((diseaseCd.startsWith("I2") && diseaseCd.compareTo("I26") < 0) || diseaseCd.startsWith("I6")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("L0104C1", "심뇌혈관질환 이력 - 거절");
					continue;
				}

				// 백내장(H25~H26) : 눈 부담보 (수술 예정이면 보류)
				if (diseaseCd.startsWith("H25") || diseaseCd.startsWith("H26")) {
					if ("Q01".equals(discItemCd)) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addReason("L0104B1", "백내장 수술 예정 - 수술 후 재청약");
					} else {
						result.addExclusion("E01", "눈(수정체)", 1, "");
						result.addReason("L0104B2", "백내장 - 눈 1년 부담보");
					}
					continue;
				}

				// 추간판탈출증(M50~M51) : 척추 부담보
				if (diseaseCd.startsWith("M50") || diseaseCd.startsWith("M51")) {
					int exclYy = "Y".equals(disc.getSurgeryYn()) ? 5 : 3;
					result.addExclusion("S01", "척추(경추/요추)", exclYy, "");
					result.addReason("L010471", "디스크 - 척추 " + exclYy + "년 부담보");
					continue;
				}

				// 고지혈증(E78) : 투약 조절중이면 표준체
				if (diseaseCd.startsWith("E78")) {
					result.addReason("L010431", "고지혈증 - 표준체");
					continue;
				}

				// 당뇨(E10~E14) : 인슐린 치료 또는 합병증은 거절, 경구약 조절은 할증
				if (diseaseCd.startsWith("E1") && diseaseCd.compareTo("E15") < 0) {
					if (diseaseCd.startsWith("E10")) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L010421", "제1형 당뇨 - 거절");
					} else if ("Y".equals(disc.getSurgeryYn()) || CmmUtil.toInt(disc.getHospitalDays()) > 7) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L010422", "당뇨 합병증(입원/수술) - 거절");
					} else if (insAge < 50) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_MEDICAL, "50세 미만 당뇨 - 당화혈색소 검사");
						result.addReason("L010423", "50세 미만 당뇨 - 검진 후 판정");
					} else {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(100);
						result.addReason("L010424", "제2형 당뇨 경구약 조절 - 할증 100%");
					}
					continue;
				}

				// 갑상선(E00~E07) : 결절/항진증은 갑상선 부담보
				if (diseaseCd.startsWith("E0") && diseaseCd.compareTo("E08") < 0) {
					result.addExclusion("T01", "갑상선", 5, "");
					result.addReason("L010451", "갑상선 질환 - 갑상선 5년 부담보");
					continue;
				}

				// 고혈압(I10~I15) : 투약 여부, 진단 후 경과기간, 연령에 따라 판정
				if (diseaseCd.startsWith("I1") && diseaseCd.compareTo("I16") < 0) {
					int elapsedYy = getElapsedYear(disc.getDiagDt(), vo.getContDt());
					if ("Y".equals(disc.getMedicineYn())) {
						if (insAge >= 50) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(25);
							result.addReason("L010411", "고혈압 투약중 50세 이상 - 할증 25%");
						} else if (elapsedYy < 2) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(75);
							result.addReason("L010412", "고혈압 진단 2년 미경과 투약중 - 할증 75%");
						} else {
							result.addReason("L010413", "고혈압 투약 조절중 - 표준체 인수");
						}
					} else if (elapsedYy < 1) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_DIAG, "고혈압 최근 진단 - 진단서/혈압측정기록");
						result.addReason("L010414", "고혈압 1년 이내 진단, 무투약 - 보류");
					}
					continue;
				}

				// 간질환(K70~K77) : 간경화(K74)는 거절, 지방간/간염은 경과에 따라 판정
				if (diseaseCd.startsWith("K7") && diseaseCd.compareTo("K78") < 0) {
					if (diseaseCd.startsWith("K74") || diseaseCd.startsWith("K72")) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L010441", "간경화/간부전 - 거절");
					} else if (diseaseCd.startsWith("K70") && "3".compareTo(CmmUtil.nvl(vo.getDrinkCd(), "0")) <= 0) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L010442", "알콜성 간질환 + 과음 - 거절");
					} else if (getElapsedYear(disc.getTreatEndDt(), vo.getContDt()) < 3) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_MEDICAL, "간기능 검사(AST/ALT/GGT)");
						result.addReason("L010443", "간질환 치료종료 3년 미경과 - 간기능검사 후 판정");
					}
					continue;
				}

				// 만성신장병(N18)
				if (diseaseCd.startsWith("N18")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("L0104D1", "만성신장병 - 거절");
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 3배 이내
			if (riderSa > sumAssured * 3) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("L0104R1", rider.getRiderNm() + " 가입금액이 주계약의 3배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 20일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 20) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("L0104R2", "고지 입원일수 20일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}

			// 소액암 진단특약은 갑상선 부담보와 중복 가입 불가
			if ("R60004".equals(rider.getRiderCd()) && hasExclusion(result, "T01")) {
				escalate(result, UwConst.RESULT_COND);
				result.addReason("L0104R3", "갑상선 부담보 - 소액암진단특약 가입 제한");
			}
		}

		if (riderCnt > 15) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("L0104R9", "특약 가입 개수 초과 (15개)");
		}

		if (riderDeathSum > 0 && insAge >= 55) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("L0104R8", "55세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 비흡연 우량체 : 비흡연 + BMI 18.5~25 + 50세 미만 + 고지 없음 */
		if (!"Y".equals(vo.getSmokeYn()) && insAge < 50 && countDisclosure(discList) == 0) {
			double bmi = calcBmi(vo.getHeightCm(), vo.getWeightKg());
			if (bmi >= 18.5 && bmi < 25.0 && UwConst.GRADE_STD.equals(result.getGradeCd())) {
				result.setGradeCd(UwConst.GRADE_PREFER);
				result.addReason("L0104P1", "비흡연 우량체");
			}
		} else if ("Y".equals(vo.getSmokeYn()) && insAge >= 50) {
			result.addExtraRate(10);
			result.addReason("L0104P2", "흡연자 50세 이상 - 할증 10%");
		}

		// 2012.06.05 오지은 CSR-2012-0259 : 고액 가입 시 건강검진 기준 강화
		if (insAge >= 55 && sumAssured >= 100000000L) {
			result.addRequiredDoc(UwConst.DOC_MEDICAL, "55세 이상 고액 가입 건강검진");
		}

		// 2015.10.15 서준호 CSR-2015-0045 기존 로직 주석처리 (상품 개정)
		// if (insAge > 65 && sumAssured > 100000000L) {
		//     result.addReason("L0104Z1", "65세 초과 고액 가입 보류");
		//     result.setResultCd(UwConst.RESULT_HOLD);
		// }
		// if ("Y".equals(vo.getSmokeYn())) {
		//     result.addExtraRate(10);
		// }

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * @deprecated 2019.04 룰 개정으로 judgeL0105 로 대체. 사용하지 않음.
	 * (무)누리경영인정기종신보험 (L0105) 심사 (2019 개정 이전 룰 - 미사용)
	 * <pre>
	 * - 상품분류 : 종신
	 * - 가입나이 : 25 ~ 70세
	 * - 최대가입금액 : 500,000만원
	 * - 판매기간 : 20180301 ~ 99991231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	@Deprecated
	private void judgeL0105_2019(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeL0105_2019";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 25 && insAge <= 70;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("L010501", "가입나이 범위 외 (25~70세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 29) {
			maxSa = 3000000000L;
		} else if (insAge <= 39) {
			maxSa = 5000000000L;
		} else if (insAge <= 49) {
			maxSa = 5000000000L;
		} else if (insAge <= 59) {
			maxSa = 3000000000L;
		} else if (insAge <= 69) {
			maxSa = 1500000000L;
		} else {
			maxSa = 750000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("L010508", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("L010502", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("L010503", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q08 : 위험 취미 -> 상해 할증
				if ("Q08".equals(discItemCd)) {
					result.addExtraRate(25);
					result.addReason("L010505", "위험 취미 - 상해 할증 25%");
				}

				// Q11 : 임신 -> 출산 관련 입원/수술 부담보
				if ("Q11".equals(discItemCd) && "2".equals(vo.getSexCd())) {
					result.addExclusion("P01", "임신·출산", 1, "");
					result.addReason("L010506", "임신중 - 임신·출산 관련 1년 부담보");
				}

				// 암(C00~C97), 상피내암(D00~D09) 이력
				if (diseaseCd.startsWith("C") || (diseaseCd.startsWith("D0") && diseaseCd.compareTo("D10") < 0)) {
					int elapsedYy = getElapsedYear(disc.getTreatEndDt(), vo.getContDt());
					if (elapsedYy < 10) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L010561", "암 치료종료 후 10년 미경과 - 거절");
					} else if ("Y".equals(disc.getRecurYn())) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L010562", "암 재발 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_TREAT, "암 완치 확인 진료기록");
						result.addReason("L010563", "암 치료종료 10년 경과 - 진료기록 확인 후 판정");
					}
					continue;
				}

				// 허혈성심장질환(I20~I25), 뇌혈관질환(I60~I69)
				if ((diseaseCd.startsWith("I2") && diseaseCd.compareTo("I26") < 0) || diseaseCd.startsWith("I6")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("L0105C1", "심뇌혈관질환 이력 - 거절");
					continue;
				}

				// 고혈압(I10~I15) : 투약 여부, 진단 후 경과기간, 연령에 따라 판정
				if (diseaseCd.startsWith("I1") && diseaseCd.compareTo("I16") < 0) {
					int elapsedYy = getElapsedYear(disc.getDiagDt(), vo.getContDt());
					if ("Y".equals(disc.getMedicineYn())) {
						if (insAge >= 50) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(50);
							result.addReason("L010511", "고혈압 투약중 50세 이상 - 할증 50%");
						} else if (elapsedYy < 2) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(50);
							result.addReason("L010512", "고혈압 진단 2년 미경과 투약중 - 할증 50%");
						} else {
							result.addReason("L010513", "고혈압 투약 조절중 - 표준체 인수");
						}
					} else if (elapsedYy < 1) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_DIAG, "고혈압 최근 진단 - 진단서/혈압측정기록");
						result.addReason("L010514", "고혈압 1년 이내 진단, 무투약 - 보류");
					}
					continue;
				}

				// 천식(J45) : 입원 이력 있으면 할증
				if (diseaseCd.startsWith("J45")) {
					if (CmmUtil.toInt(disc.getHospitalDays()) > 0) {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(25);
						result.addReason("L010591", "천식 입원 이력 - 할증 25%");
					}
					continue;
				}

				// 추간판탈출증(M50~M51) : 척추 부담보
				if (diseaseCd.startsWith("M50") || diseaseCd.startsWith("M51")) {
					int exclYy = "Y".equals(disc.getSurgeryYn()) ? 5 : 3;
					result.addExclusion("S01", "척추(경추/요추)", exclYy, "");
					result.addReason("L010571", "디스크 - 척추 " + exclYy + "년 부담보");
					continue;
				}

				// 갑상선(E00~E07) : 결절/항진증은 갑상선 부담보
				if (diseaseCd.startsWith("E0") && diseaseCd.compareTo("E08") < 0) {
					result.addExclusion("T01", "갑상선", 5, "");
					result.addReason("L010551", "갑상선 질환 - 갑상선 5년 부담보");
					continue;
				}

				// 위궤양/십이지장궤양(K25~K28) : 위·십이지장 부담보
				if (diseaseCd.startsWith("K25") || diseaseCd.startsWith("K26") || diseaseCd.startsWith("K27")) {
					result.addExclusion("G01", "위·십이지장", 1, "");
					result.addReason("L0105A1", "위궤양 - 위·십이지장 1년 부담보");
					continue;
				}

				// 당뇨(E10~E14) : 인슐린 치료 또는 합병증은 거절, 경구약 조절은 할증
				if (diseaseCd.startsWith("E1") && diseaseCd.compareTo("E15") < 0) {
					if (diseaseCd.startsWith("E10")) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L010521", "제1형 당뇨 - 거절");
					} else if ("Y".equals(disc.getSurgeryYn()) || CmmUtil.toInt(disc.getHospitalDays()) > 7) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L010522", "당뇨 합병증(입원/수술) - 거절");
					} else if (insAge < 45) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_MEDICAL, "45세 미만 당뇨 - 당화혈색소 검사");
						result.addReason("L010523", "45세 미만 당뇨 - 검진 후 판정");
					} else {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(50);
						result.addReason("L010524", "제2형 당뇨 경구약 조절 - 할증 50%");
					}
					continue;
				}

				// 만성신장병(N18)
				if (diseaseCd.startsWith("N18")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("L0105D1", "만성신장병 - 거절");
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 1배 이내
			if (riderSa > sumAssured * 1) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("L0105R1", rider.getRiderNm() + " 가입금액이 주계약의 1배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 14일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 14) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("L0105R2", "고지 입원일수 14일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}

			// 소액암 진단특약은 갑상선 부담보와 중복 가입 불가
			if ("R60004".equals(rider.getRiderCd()) && hasExclusion(result, "T01")) {
				escalate(result, UwConst.RESULT_COND);
				result.addReason("L0105R3", "갑상선 부담보 - 소액암진단특약 가입 제한");
			}
		}

		if (riderCnt > 12) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("L0105R9", "특약 가입 개수 초과 (12개)");
		}

		if (riderDeathSum > 0 && insAge >= 60) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("L0105R8", "60세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 비흡연 우량체 : 비흡연 + BMI 18.5~25 + 50세 미만 + 고지 없음 */
		if (!"Y".equals(vo.getSmokeYn()) && insAge < 50 && countDisclosure(discList) == 0) {
			double bmi = calcBmi(vo.getHeightCm(), vo.getWeightKg());
			if (bmi >= 18.5 && bmi < 25.0 && UwConst.GRADE_STD.equals(result.getGradeCd())) {
				result.setGradeCd(UwConst.GRADE_PREFER);
				result.addReason("L0105P1", "비흡연 우량체");
			}
		} else if ("Y".equals(vo.getSmokeYn()) && insAge >= 50) {
			result.addExtraRate(10);
			result.addReason("L0105P2", "흡연자 50세 이상 - 할증 10%");
		}

		/* 경영인정기 : 계약자는 법인, 피보험자는 대표이사/임원 - 재무제표 필수 */
		result.addRequiredDoc(UwConst.DOC_INCOME, "법인 재무제표(최근 3년)");
		if (sumAssured > CmmUtil.toLong(vo.getAnnualIncome()) * 10000L * 50) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("L0105P3", "경영인 연소득 50배 초과 가입");
		}

		// 2017.12.06 이정민 CSR-2017-0595 : 고액 가입 시 건강검진 기준 강화
		if (insAge >= 55 && sumAssured >= 200000000L) {
			result.addRequiredDoc(UwConst.DOC_MEDICAL, "55세 이상 고액 가입 건강검진");
		}

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * @deprecated 2014.07 룰 개정으로 judgeL0201 로 대체. 사용하지 않음.
	 * (무)누리든든정기보험 (L0201) 심사 (2014 개정 이전 룰 - 미사용)
	 * <pre>
	 * - 상품분류 : 정기
	 * - 가입나이 : 15 ~ 60세
	 * - 최대가입금액 : 100,000만원
	 * - 판매기간 : 20110301 ~ 99991231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	@Deprecated
	private void judgeL0201_2014(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeL0201_2014";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 15 && insAge <= 60;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("L020101", "가입나이 범위 외 (15~60세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 19) {
			maxSa = 200000000L;
		} else if (insAge <= 29) {
			maxSa = 600000000L;
		} else if (insAge <= 39) {
			maxSa = 1000000000L;
		} else if (insAge <= 49) {
			maxSa = 1000000000L;
		} else if (insAge <= 59) {
			maxSa = 600000000L;
		} else {
			maxSa = 300000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("L020108", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("L020102", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("L020103", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q06 : 장애 상태 -> 상해 관련 특약 제외
				if ("Q06".equals(discItemCd)) {
					for (NbRiderVO r : riderList) {
						if (UwConst.RIDER_INJURY.equals(r.getRiderTypeCd())) {
							escalate(result, UwConst.RESULT_COND);
							result.addExclusion("X01", "장해부위", 99, r.getRiderCd());
							result.addReason("L020104", "장해 상태 - " + r.getRiderNm() + " 장해부위 부담보");
						}
					}
				}

				// Q08 : 위험 취미 -> 상해 할증
				if ("Q08".equals(discItemCd)) {
					result.addExtraRate(50);
					result.addReason("L020105", "위험 취미 - 상해 할증 50%");
				}

				// Q11 : 임신 -> 출산 관련 입원/수술 부담보
				if ("Q11".equals(discItemCd) && "2".equals(vo.getSexCd())) {
					result.addExclusion("P01", "임신·출산", 1, "");
					result.addReason("L020106", "임신중 - 임신·출산 관련 1년 부담보");
				}

				// 허혈성심장질환(I20~I25), 뇌혈관질환(I60~I69)
				if ((diseaseCd.startsWith("I2") && diseaseCd.compareTo("I26") < 0) || diseaseCd.startsWith("I6")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("L0201C1", "심뇌혈관질환 이력 - 거절");
					continue;
				}

				// 만성신장병(N18)
				if (diseaseCd.startsWith("N18")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("L0201D1", "만성신장병 - 거절");
					continue;
				}

				// 위궤양/십이지장궤양(K25~K28) : 위·십이지장 부담보
				if (diseaseCd.startsWith("K25") || diseaseCd.startsWith("K26") || diseaseCd.startsWith("K27")) {
					result.addExclusion("G01", "위·십이지장", 1, "");
					result.addReason("L0201A1", "위궤양 - 위·십이지장 1년 부담보");
					continue;
				}

				// 고지혈증(E78) : 투약 조절중이면 표준체
				if (diseaseCd.startsWith("E78")) {
					result.addReason("L020131", "고지혈증 - 표준체");
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 3배 이내
			if (riderSa > sumAssured * 3) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("L0201R1", rider.getRiderNm() + " 가입금액이 주계약의 3배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 14일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 14) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("L0201R2", "고지 입원일수 14일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}
		}

		if (riderCnt > 12) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("L0201R9", "특약 가입 개수 초과 (12개)");
		}

		if (riderDeathSum > 0 && insAge >= 50) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("L0201R8", "50세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 비흡연 우량체 : 비흡연 + BMI 18.5~25 + 50세 미만 + 고지 없음 */
		if (!"Y".equals(vo.getSmokeYn()) && insAge < 50 && countDisclosure(discList) == 0) {
			double bmi = calcBmi(vo.getHeightCm(), vo.getWeightKg());
			if (bmi >= 18.5 && bmi < 25.0 && UwConst.GRADE_STD.equals(result.getGradeCd())) {
				result.setGradeCd(UwConst.GRADE_PREFER);
				result.addReason("L0201P1", "비흡연 우량체");
			}
		} else if ("Y".equals(vo.getSmokeYn()) && insAge >= 40) {
			result.addExtraRate(15);
			result.addReason("L0201P2", "흡연자 40세 이상 - 할증 15%");
		}

		// 2016.06.07 장혜린 CSR-2016-0827 : 고액 가입 시 건강검진 기준 강화
		if (insAge >= 50 && sumAssured >= 100000000L) {
			result.addRequiredDoc(UwConst.DOC_MEDICAL, "50세 이상 고액 가입 건강검진");
		}

		// 2022.11.23 김성훈 CSR-2022-0296 기존 로직 주석처리 (상품 개정)
		// if (insAge > 55 && sumAssured > 100000000L) {
		//     result.addReason("L0201Z1", "55세 초과 고액 가입 보류");
		//     result.setResultCd(UwConst.RESULT_HOLD);
		// }
		// if ("Y".equals(vo.getSmokeYn())) {
		//     result.addExtraRate(10);
		// }

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * @deprecated 2014.07 룰 개정으로 judgeL0202 로 대체. 사용하지 않음.
	 * (무)누리가족사랑정기보험 (L0202) 심사 (2014 개정 이전 룰 - 미사용)
	 * <pre>
	 * - 상품분류 : 정기
	 * - 가입나이 : 20 ~ 60세
	 * - 최대가입금액 : 100,000만원
	 * - 판매기간 : 20130101 ~ 20201231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	@Deprecated
	private void judgeL0202_2014(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeL0202_2014";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 20 && insAge <= 60;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("L020201", "가입나이 범위 외 (20~60세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 29) {
			maxSa = 600000000L;
		} else if (insAge <= 39) {
			maxSa = 1000000000L;
		} else if (insAge <= 49) {
			maxSa = 1000000000L;
		} else if (insAge <= 59) {
			maxSa = 600000000L;
		} else {
			maxSa = 300000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("L020208", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("L020202", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("L020203", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q06 : 장애 상태 -> 상해 관련 특약 제외
				if ("Q06".equals(discItemCd)) {
					for (NbRiderVO r : riderList) {
						if (UwConst.RIDER_INJURY.equals(r.getRiderTypeCd())) {
							escalate(result, UwConst.RESULT_COND);
							result.addExclusion("X01", "장해부위", 99, r.getRiderCd());
							result.addReason("L020204", "장해 상태 - " + r.getRiderNm() + " 장해부위 부담보");
						}
					}
				}

				// Q11 : 임신 -> 출산 관련 입원/수술 부담보
				if ("Q11".equals(discItemCd) && "2".equals(vo.getSexCd())) {
					result.addExclusion("P01", "임신·출산", 1, "");
					result.addReason("L020206", "임신중 - 임신·출산 관련 1년 부담보");
				}

				// 허혈성심장질환(I20~I25), 뇌혈관질환(I60~I69)
				if ((diseaseCd.startsWith("I2") && diseaseCd.compareTo("I26") < 0) || diseaseCd.startsWith("I6")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("L0202C1", "심뇌혈관질환 이력 - 거절");
					continue;
				}

				// 추간판탈출증(M50~M51) : 척추 부담보
				if (diseaseCd.startsWith("M50") || diseaseCd.startsWith("M51")) {
					int exclYy = "Y".equals(disc.getSurgeryYn()) ? 5 : 3;
					result.addExclusion("S01", "척추(경추/요추)", exclYy, "");
					result.addReason("L020271", "디스크 - 척추 " + exclYy + "년 부담보");
					continue;
				}

				// 고지혈증(E78) : 투약 조절중이면 표준체
				if (diseaseCd.startsWith("E78")) {
					result.addReason("L020231", "고지혈증 - 표준체");
					continue;
				}

				// 백내장(H25~H26) : 눈 부담보 (수술 예정이면 보류)
				if (diseaseCd.startsWith("H25") || diseaseCd.startsWith("H26")) {
					if ("Q01".equals(discItemCd)) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addReason("L0202B1", "백내장 수술 예정 - 수술 후 재청약");
					} else {
						result.addExclusion("E01", "눈(수정체)", 1, "");
						result.addReason("L0202B2", "백내장 - 눈 1년 부담보");
					}
					continue;
				}

				// 당뇨(E10~E14) : 인슐린 치료 또는 합병증은 거절, 경구약 조절은 할증
				if (diseaseCd.startsWith("E1") && diseaseCd.compareTo("E15") < 0) {
					if (diseaseCd.startsWith("E10")) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L020221", "제1형 당뇨 - 거절");
					} else if ("Y".equals(disc.getSurgeryYn()) || CmmUtil.toInt(disc.getHospitalDays()) > 7) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L020222", "당뇨 합병증(입원/수술) - 거절");
					} else if (insAge < 50) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_MEDICAL, "50세 미만 당뇨 - 당화혈색소 검사");
						result.addReason("L020223", "50세 미만 당뇨 - 검진 후 판정");
					} else {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(75);
						result.addReason("L020224", "제2형 당뇨 경구약 조절 - 할증 75%");
					}
					continue;
				}

				// 갑상선(E00~E07) : 결절/항진증은 갑상선 부담보
				if (diseaseCd.startsWith("E0") && diseaseCd.compareTo("E08") < 0) {
					result.addExclusion("T01", "갑상선", 5, "");
					result.addReason("L020251", "갑상선 질환 - 갑상선 5년 부담보");
					continue;
				}

				// 위궤양/십이지장궤양(K25~K28) : 위·십이지장 부담보
				if (diseaseCd.startsWith("K25") || diseaseCd.startsWith("K26") || diseaseCd.startsWith("K27")) {
					result.addExclusion("G01", "위·십이지장", 1, "");
					result.addReason("L0202A1", "위궤양 - 위·십이지장 1년 부담보");
					continue;
				}

				// 고혈압(I10~I15) : 투약 여부, 진단 후 경과기간, 연령에 따라 판정
				if (diseaseCd.startsWith("I1") && diseaseCd.compareTo("I16") < 0) {
					int elapsedYy = getElapsedYear(disc.getDiagDt(), vo.getContDt());
					if ("Y".equals(disc.getMedicineYn())) {
						if (insAge >= 50) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(50);
							result.addReason("L020211", "고혈압 투약중 50세 이상 - 할증 50%");
						} else if (elapsedYy < 3) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(75);
							result.addReason("L020212", "고혈압 진단 3년 미경과 투약중 - 할증 75%");
						} else {
							result.addReason("L020213", "고혈압 투약 조절중 - 표준체 인수");
						}
					} else if (elapsedYy < 1) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_DIAG, "고혈압 최근 진단 - 진단서/혈압측정기록");
						result.addReason("L020214", "고혈압 1년 이내 진단, 무투약 - 보류");
					}
					continue;
				}

				// 만성신장병(N18)
				if (diseaseCd.startsWith("N18")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("L0202D1", "만성신장병 - 거절");
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 1배 이내
			if (riderSa > sumAssured * 1) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("L0202R1", rider.getRiderNm() + " 가입금액이 주계약의 1배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 20일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 20) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("L0202R2", "고지 입원일수 20일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}
		}

		if (riderCnt > 15) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("L0202R9", "특약 가입 개수 초과 (15개)");
		}

		if (riderDeathSum > 0 && insAge >= 50) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("L0202R8", "50세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 비흡연 우량체 : 비흡연 + BMI 18.5~25 + 50세 미만 + 고지 없음 */
		if (!"Y".equals(vo.getSmokeYn()) && insAge < 50 && countDisclosure(discList) == 0) {
			double bmi = calcBmi(vo.getHeightCm(), vo.getWeightKg());
			if (bmi >= 18.5 && bmi < 25.0 && UwConst.GRADE_STD.equals(result.getGradeCd())) {
				result.setGradeCd(UwConst.GRADE_PREFER);
				result.addReason("L0202P1", "비흡연 우량체");
			}
		} else if ("Y".equals(vo.getSmokeYn()) && insAge >= 40) {
			result.addExtraRate(20);
			result.addReason("L0202P2", "흡연자 40세 이상 - 할증 20%");
		}

		// 2024.08.15 최동욱 CSR-2024-0397 : 고액 가입 시 건강검진 기준 강화
		if (insAge >= 55 && sumAssured >= 100000000L) {
			result.addRequiredDoc(UwConst.DOC_MEDICAL, "55세 이상 고액 가입 건강검진");
		}

		// 2023.09.25 오지은 CSR-2023-0122 기존 로직 주석처리 (상품 개정)
		// if (insAge > 60 && sumAssured > 100000000L) {
		//     result.addReason("L0202Z1", "60세 초과 고액 가입 보류");
		//     result.setResultCd(UwConst.RESULT_HOLD);
		// }
		// if ("Y".equals(vo.getSmokeYn())) {
		//     result.addExtraRate(10);
		// }

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * @deprecated 2019.04 룰 개정으로 judgeL0203 로 대체. 사용하지 않음.
	 * (무)누리체증형정기보험 (L0203) 심사 (2019 개정 이전 룰 - 미사용)
	 * <pre>
	 * - 상품분류 : 정기
	 * - 가입나이 : 20 ~ 55세
	 * - 최대가입금액 : 50,000만원
	 * - 판매기간 : 20160101 ~ 99991231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	@Deprecated
	private void judgeL0203_2019(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeL0203_2019";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 20 && insAge <= 55;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("L020301", "가입나이 범위 외 (20~55세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 29) {
			maxSa = 300000000L;
		} else if (insAge <= 39) {
			maxSa = 500000000L;
		} else if (insAge <= 49) {
			maxSa = 500000000L;
		} else {
			maxSa = 300000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("L020308", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("L020302", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("L020303", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q06 : 장애 상태 -> 상해 관련 특약 제외
				if ("Q06".equals(discItemCd)) {
					for (NbRiderVO r : riderList) {
						if (UwConst.RIDER_INJURY.equals(r.getRiderTypeCd())) {
							escalate(result, UwConst.RESULT_COND);
							result.addExclusion("X01", "장해부위", 99, r.getRiderCd());
							result.addReason("L020304", "장해 상태 - " + r.getRiderNm() + " 장해부위 부담보");
						}
					}
				}

				// 허혈성심장질환(I20~I25), 뇌혈관질환(I60~I69)
				if ((diseaseCd.startsWith("I2") && diseaseCd.compareTo("I26") < 0) || diseaseCd.startsWith("I6")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("L0203C1", "심뇌혈관질환 이력 - 거절");
					continue;
				}

				// 우울증/불안장애(F32~F41)
				if (diseaseCd.startsWith("F3") || diseaseCd.startsWith("F41")) {
					if (CmmUtil.toInt(disc.getHospitalDays()) > 0) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L020381", "정신질환 입원 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_QUESTION, "정신질환 추가질문서");
						result.addReason("L020382", "우울증/불안장애 통원치료 - 추가질문서");
					}
					continue;
				}

				// 위궤양/십이지장궤양(K25~K28) : 위·십이지장 부담보
				if (diseaseCd.startsWith("K25") || diseaseCd.startsWith("K26") || diseaseCd.startsWith("K27")) {
					result.addExclusion("G01", "위·십이지장", 1, "");
					result.addReason("L0203A1", "위궤양 - 위·십이지장 1년 부담보");
					continue;
				}

				// 고혈압(I10~I15) : 투약 여부, 진단 후 경과기간, 연령에 따라 판정
				if (diseaseCd.startsWith("I1") && diseaseCd.compareTo("I16") < 0) {
					int elapsedYy = getElapsedYear(disc.getDiagDt(), vo.getContDt());
					if ("Y".equals(disc.getMedicineYn())) {
						if (insAge >= 50) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(25);
							result.addReason("L020311", "고혈압 투약중 50세 이상 - 할증 25%");
						} else if (elapsedYy < 3) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(50);
							result.addReason("L020312", "고혈압 진단 3년 미경과 투약중 - 할증 50%");
						} else {
							result.addReason("L020313", "고혈압 투약 조절중 - 표준체 인수");
						}
					} else if (elapsedYy < 1) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_DIAG, "고혈압 최근 진단 - 진단서/혈압측정기록");
						result.addReason("L020314", "고혈압 1년 이내 진단, 무투약 - 보류");
					}
					continue;
				}

				// 간질환(K70~K77) : 간경화(K74)는 거절, 지방간/간염은 경과에 따라 판정
				if (diseaseCd.startsWith("K7") && diseaseCd.compareTo("K78") < 0) {
					if (diseaseCd.startsWith("K74") || diseaseCd.startsWith("K72")) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L020341", "간경화/간부전 - 거절");
					} else if (diseaseCd.startsWith("K70") && "3".compareTo(CmmUtil.nvl(vo.getDrinkCd(), "0")) <= 0) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L020342", "알콜성 간질환 + 과음 - 거절");
					} else if (getElapsedYear(disc.getTreatEndDt(), vo.getContDt()) < 5) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_MEDICAL, "간기능 검사(AST/ALT/GGT)");
						result.addReason("L020343", "간질환 치료종료 5년 미경과 - 간기능검사 후 판정");
					}
					continue;
				}

				// 만성신장병(N18)
				if (diseaseCd.startsWith("N18")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("L0203D1", "만성신장병 - 거절");
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 3배 이내
			if (riderSa > sumAssured * 3) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("L0203R1", rider.getRiderNm() + " 가입금액이 주계약의 3배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 14일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 14) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("L0203R2", "고지 입원일수 14일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}
		}

		if (riderCnt > 10) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("L0203R9", "특약 가입 개수 초과 (10개)");
		}

		if (riderDeathSum > 0 && insAge >= 60) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("L0203R8", "60세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 비흡연 우량체 : 비흡연 + BMI 18.5~25 + 50세 미만 + 고지 없음 */
		if (!"Y".equals(vo.getSmokeYn()) && insAge < 50 && countDisclosure(discList) == 0) {
			double bmi = calcBmi(vo.getHeightCm(), vo.getWeightKg());
			if (bmi >= 18.5 && bmi < 25.0 && UwConst.GRADE_STD.equals(result.getGradeCd())) {
				result.setGradeCd(UwConst.GRADE_PREFER);
				result.addReason("L0203P1", "비흡연 우량체");
			}
		} else if ("Y".equals(vo.getSmokeYn()) && insAge >= 45) {
			result.addExtraRate(10);
			result.addReason("L0203P2", "흡연자 45세 이상 - 할증 10%");
		}

		// 2023.03.22 조은비 CSR-2023-0593 기존 로직 주석처리 (상품 개정)
		// if (insAge > 55 && sumAssured > 100000000L) {
		//     result.addReason("L0203Z1", "55세 초과 고액 가입 보류");
		//     result.setResultCd(UwConst.RESULT_HOLD);
		// }
		// if ("Y".equals(vo.getSmokeYn())) {
		//     result.addExtraRate(10);
		// }

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * @deprecated 2019.04 룰 개정으로 judgeL0204 로 대체. 사용하지 않음.
	 * (무)누리온라인정기보험 (L0204) 심사 (2019 개정 이전 룰 - 미사용)
	 * <pre>
	 * - 상품분류 : 정기
	 * - 가입나이 : 19 ~ 55세
	 * - 최대가입금액 : 30,000만원
	 * - 판매기간 : 20170901 ~ 99991231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	@Deprecated
	private void judgeL0204_2019(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeL0204_2019";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 19 && insAge <= 55;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("L020401", "가입나이 범위 외 (19~55세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 19) {
			maxSa = 60000000L;
		} else if (insAge <= 29) {
			maxSa = 180000000L;
		} else if (insAge <= 39) {
			maxSa = 300000000L;
		} else if (insAge <= 49) {
			maxSa = 300000000L;
		} else {
			maxSa = 180000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("L020408", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("L020402", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("L020403", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q06 : 장애 상태 -> 상해 관련 특약 제외
				if ("Q06".equals(discItemCd)) {
					for (NbRiderVO r : riderList) {
						if (UwConst.RIDER_INJURY.equals(r.getRiderTypeCd())) {
							escalate(result, UwConst.RESULT_COND);
							result.addExclusion("X01", "장해부위", 99, r.getRiderCd());
							result.addReason("L020404", "장해 상태 - " + r.getRiderNm() + " 장해부위 부담보");
						}
					}
				}

				// Q08 : 위험 취미 -> 상해 할증
				if ("Q08".equals(discItemCd)) {
					result.addExtraRate(25);
					result.addReason("L020405", "위험 취미 - 상해 할증 25%");
				}

				// Q11 : 임신 -> 출산 관련 입원/수술 부담보
				if ("Q11".equals(discItemCd) && "2".equals(vo.getSexCd())) {
					result.addExclusion("P01", "임신·출산", 1, "");
					result.addReason("L020406", "임신중 - 임신·출산 관련 1년 부담보");
				}

				// 허혈성심장질환(I20~I25), 뇌혈관질환(I60~I69)
				if ((diseaseCd.startsWith("I2") && diseaseCd.compareTo("I26") < 0) || diseaseCd.startsWith("I6")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("L0204C1", "심뇌혈관질환 이력 - 거절");
					continue;
				}

				// 백내장(H25~H26) : 눈 부담보 (수술 예정이면 보류)
				if (diseaseCd.startsWith("H25") || diseaseCd.startsWith("H26")) {
					if ("Q01".equals(discItemCd)) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addReason("L0204B1", "백내장 수술 예정 - 수술 후 재청약");
					} else {
						result.addExclusion("E01", "눈(수정체)", 1, "");
						result.addReason("L0204B2", "백내장 - 눈 1년 부담보");
					}
					continue;
				}

				// 암(C00~C97), 상피내암(D00~D09) 이력
				if (diseaseCd.startsWith("C") || (diseaseCd.startsWith("D0") && diseaseCd.compareTo("D10") < 0)) {
					int elapsedYy = getElapsedYear(disc.getTreatEndDt(), vo.getContDt());
					if (elapsedYy < 5) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L020461", "암 치료종료 후 5년 미경과 - 거절");
					} else if ("Y".equals(disc.getRecurYn())) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L020462", "암 재발 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_TREAT, "암 완치 확인 진료기록");
						result.addReason("L020463", "암 치료종료 5년 경과 - 진료기록 확인 후 판정");
					}
					continue;
				}

				// 우울증/불안장애(F32~F41)
				if (diseaseCd.startsWith("F3") || diseaseCd.startsWith("F41")) {
					if (CmmUtil.toInt(disc.getHospitalDays()) > 0) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("L020481", "정신질환 입원 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_QUESTION, "정신질환 추가질문서");
						result.addReason("L020482", "우울증/불안장애 통원치료 - 추가질문서");
					}
					continue;
				}

				// 만성신장병(N18)
				if (diseaseCd.startsWith("N18")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("L0204D1", "만성신장병 - 거절");
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 5배 이내
			if (riderSa > sumAssured * 5) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("L0204R1", rider.getRiderNm() + " 가입금액이 주계약의 5배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 30일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 30) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("L0204R2", "고지 입원일수 30일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}
		}

		if (riderCnt > 15) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("L0204R9", "특약 가입 개수 초과 (15개)");
		}

		if (riderDeathSum > 0 && insAge >= 50) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("L0204R8", "50세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 비흡연 우량체 : 비흡연 + BMI 18.5~25 + 50세 미만 + 고지 없음 */
		if (!"Y".equals(vo.getSmokeYn()) && insAge < 50 && countDisclosure(discList) == 0) {
			double bmi = calcBmi(vo.getHeightCm(), vo.getWeightKg());
			if (bmi >= 18.5 && bmi < 25.0 && UwConst.GRADE_STD.equals(result.getGradeCd())) {
				result.setGradeCd(UwConst.GRADE_PREFER);
				result.addReason("L0204P1", "비흡연 우량체");
			}
		} else if ("Y".equals(vo.getSmokeYn()) && insAge >= 45) {
			result.addExtraRate(10);
			result.addReason("L0204P2", "흡연자 45세 이상 - 할증 10%");
		}

		/* 온라인(CM) 정기 : 채널 가입한도 1억, 고지 1건이라도 있으면 대면 전환 */
		if (!"03".equals(vo.getChannelCd())) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("L0204P4", "온라인 전용 상품 - 대면 채널 가입 불가");
		}
		if (sumAssured > 100000000L) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("L0204P5", "온라인 채널 가입한도(1억) 초과");
		}
		if (countDisclosure(discList) > 0) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("L0204P6", "온라인 가입 고지 있음 - 대면 심사 전환");
			result.setAutoJudgeYn("N");
		}

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * @deprecated 2019.04 룰 개정으로 judgeL0205 로 대체. 사용하지 않음.
	 * (무)누리대출안심정기보험 (L0205) 심사 (2019 개정 이전 룰 - 미사용)
	 * <pre>
	 * - 상품분류 : 정기
	 * - 가입나이 : 20 ~ 65세
	 * - 최대가입금액 : 100,000만원
	 * - 판매기간 : 20190101 ~ 99991231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	@Deprecated
	private void judgeL0205_2019(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeL0205_2019";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 20 && insAge <= 65;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("L020501", "가입나이 범위 외 (20~65세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 29) {
			maxSa = 600000000L;
		} else if (insAge <= 39) {
			maxSa = 1000000000L;
		} else if (insAge <= 49) {
			maxSa = 1000000000L;
		} else if (insAge <= 59) {
			maxSa = 600000000L;
		} else {
			maxSa = 300000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("L020508", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("L020502", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("L020503", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q06 : 장애 상태 -> 상해 관련 특약 제외
				if ("Q06".equals(discItemCd)) {
					for (NbRiderVO r : riderList) {
						if (UwConst.RIDER_INJURY.equals(r.getRiderTypeCd())) {
							escalate(result, UwConst.RESULT_COND);
							result.addExclusion("X01", "장해부위", 99, r.getRiderCd());
							result.addReason("L020504", "장해 상태 - " + r.getRiderNm() + " 장해부위 부담보");
						}
					}
				}

				// Q08 : 위험 취미 -> 상해 할증
				if ("Q08".equals(discItemCd)) {
					result.addExtraRate(25);
					result.addReason("L020505", "위험 취미 - 상해 할증 25%");
				}

				// Q11 : 임신 -> 출산 관련 입원/수술 부담보
				if ("Q11".equals(discItemCd) && "2".equals(vo.getSexCd())) {
					result.addExclusion("P01", "임신·출산", 1, "");
					result.addReason("L020506", "임신중 - 임신·출산 관련 1년 부담보");
				}

				// 허혈성심장질환(I20~I25), 뇌혈관질환(I60~I69)
				if ((diseaseCd.startsWith("I2") && diseaseCd.compareTo("I26") < 0) || diseaseCd.startsWith("I6")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("L0205C1", "심뇌혈관질환 이력 - 거절");
					continue;
				}

				// 천식(J45) : 입원 이력 있으면 할증
				if (diseaseCd.startsWith("J45")) {
					if (CmmUtil.toInt(disc.getHospitalDays()) > 0) {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(25);
						result.addReason("L020591", "천식 입원 이력 - 할증 25%");
					}
					continue;
				}

				// 위궤양/십이지장궤양(K25~K28) : 위·십이지장 부담보
				if (diseaseCd.startsWith("K25") || diseaseCd.startsWith("K26") || diseaseCd.startsWith("K27")) {
					result.addExclusion("G01", "위·십이지장", 1, "");
					result.addReason("L0205A1", "위궤양 - 위·십이지장 1년 부담보");
					continue;
				}

				// 백내장(H25~H26) : 눈 부담보 (수술 예정이면 보류)
				if (diseaseCd.startsWith("H25") || diseaseCd.startsWith("H26")) {
					if ("Q01".equals(discItemCd)) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addReason("L0205B1", "백내장 수술 예정 - 수술 후 재청약");
					} else {
						result.addExclusion("E01", "눈(수정체)", 1, "");
						result.addReason("L0205B2", "백내장 - 눈 1년 부담보");
					}
					continue;
				}

				// 만성신장병(N18)
				if (diseaseCd.startsWith("N18")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("L0205D1", "만성신장병 - 거절");
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 2배 이내
			if (riderSa > sumAssured * 2) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("L0205R1", rider.getRiderNm() + " 가입금액이 주계약의 2배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 30일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 30) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("L0205R2", "고지 입원일수 30일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}
		}

		if (riderCnt > 10) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("L0205R9", "특약 가입 개수 초과 (10개)");
		}

		if (riderDeathSum > 0 && insAge >= 55) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("L0205R8", "55세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		// 2012.03.12 이정민 CSR-2012-0433 기존 로직 주석처리 (상품 개정)
		// if (insAge > 55 && sumAssured > 100000000L) {
		//     result.addReason("L0205Z1", "55세 초과 고액 가입 보류");
		//     result.setResultCd(UwConst.RESULT_HOLD);
		// }
		// if ("Y".equals(vo.getSmokeYn())) {
		//     result.addExtraRate(10);
		// }

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * @deprecated 2014.07 룰 개정으로 judgeH0301 로 대체. 사용하지 않음.
	 * (무)누리암보험 (H0301) 심사 (2014 개정 이전 룰 - 미사용)
	 * <pre>
	 * - 상품분류 : 암
	 * - 가입나이 : 0 ~ 65세
	 * - 최대가입금액 : 5,000만원
	 * - 판매기간 : 20110301 ~ 20171231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	@Deprecated
	private void judgeH0301_2014(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeH0301_2014";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 0 && insAge <= 65;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H030101", "가입나이 범위 외 (0~65세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 19) {
			maxSa = 10000000L;
		} else if (insAge <= 29) {
			maxSa = 30000000L;
		} else if (insAge <= 39) {
			maxSa = 50000000L;
		} else if (insAge <= 49) {
			maxSa = 50000000L;
		} else if (insAge <= 59) {
			maxSa = 30000000L;
		} else {
			maxSa = 10000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("H030108", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("H030102", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("H030103", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q06 : 장애 상태 -> 상해 관련 특약 제외
				if ("Q06".equals(discItemCd)) {
					for (NbRiderVO r : riderList) {
						if (UwConst.RIDER_INJURY.equals(r.getRiderTypeCd())) {
							escalate(result, UwConst.RESULT_COND);
							result.addExclusion("X01", "장해부위", 99, r.getRiderCd());
							result.addReason("H030104", "장해 상태 - " + r.getRiderNm() + " 장해부위 부담보");
						}
					}
				}

				// Q08 : 위험 취미 -> 상해 할증
				if ("Q08".equals(discItemCd)) {
					result.addExtraRate(50);
					result.addReason("H030105", "위험 취미 - 상해 할증 50%");
				}

				// Q11 : 임신 -> 출산 관련 입원/수술 부담보
				if ("Q11".equals(discItemCd) && "2".equals(vo.getSexCd())) {
					result.addExclusion("P01", "임신·출산", 1, "");
					result.addReason("H030106", "임신중 - 임신·출산 관련 1년 부담보");
				}

				// 암(C00~C97), 상피내암(D00~D09) 이력
				if (diseaseCd.startsWith("C") || (diseaseCd.startsWith("D0") && diseaseCd.compareTo("D10") < 0)) {
					int elapsedYy = getElapsedYear(disc.getTreatEndDt(), vo.getContDt());
					if (elapsedYy < 5) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H030161", "암 치료종료 후 5년 미경과 - 거절");
					} else if ("Y".equals(disc.getRecurYn())) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H030162", "암 재발 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_TREAT, "암 완치 확인 진료기록");
						result.addReason("H030163", "암 치료종료 5년 경과 - 진료기록 확인 후 판정");
					}
					continue;
				}

				// 갑상선(E00~E07) : 결절/항진증은 갑상선 부담보
				if (diseaseCd.startsWith("E0") && diseaseCd.compareTo("E08") < 0) {
					result.addExclusion("T01", "갑상선", 5, "");
					result.addReason("H030151", "갑상선 질환 - 갑상선 5년 부담보");
					continue;
				}

				// 위궤양/십이지장궤양(K25~K28) : 위·십이지장 부담보
				if (diseaseCd.startsWith("K25") || diseaseCd.startsWith("K26") || diseaseCd.startsWith("K27")) {
					result.addExclusion("G01", "위·십이지장", 1, "");
					result.addReason("H0301A1", "위궤양 - 위·십이지장 1년 부담보");
					continue;
				}

				// 만성신장병(N18)
				if (diseaseCd.startsWith("N18")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0301D1", "만성신장병 - 거절");
					continue;
				}

				// 고혈압(I10~I15) : 투약 여부, 진단 후 경과기간, 연령에 따라 판정
				if (diseaseCd.startsWith("I1") && diseaseCd.compareTo("I16") < 0) {
					int elapsedYy = getElapsedYear(disc.getDiagDt(), vo.getContDt());
					if ("Y".equals(disc.getMedicineYn())) {
						if (insAge >= 50) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(50);
							result.addReason("H030111", "고혈압 투약중 50세 이상 - 할증 50%");
						} else if (elapsedYy < 2) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(75);
							result.addReason("H030112", "고혈압 진단 2년 미경과 투약중 - 할증 75%");
						} else {
							result.addReason("H030113", "고혈압 투약 조절중 - 표준체 인수");
						}
					} else if (elapsedYy < 1) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_DIAG, "고혈압 최근 진단 - 진단서/혈압측정기록");
						result.addReason("H030114", "고혈압 1년 이내 진단, 무투약 - 보류");
					}
					continue;
				}

				// 우울증/불안장애(F32~F41)
				if (diseaseCd.startsWith("F3") || diseaseCd.startsWith("F41")) {
					if (CmmUtil.toInt(disc.getHospitalDays()) > 0) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H030181", "정신질환 입원 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_QUESTION, "정신질환 추가질문서");
						result.addReason("H030182", "우울증/불안장애 통원치료 - 추가질문서");
					}
					continue;
				}

				// 간질환(K70~K77) : 간경화(K74)는 거절, 지방간/간염은 경과에 따라 판정
				if (diseaseCd.startsWith("K7") && diseaseCd.compareTo("K78") < 0) {
					if (diseaseCd.startsWith("K74") || diseaseCd.startsWith("K72")) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H030141", "간경화/간부전 - 거절");
					} else if (diseaseCd.startsWith("K70") && "3".compareTo(CmmUtil.nvl(vo.getDrinkCd(), "0")) <= 0) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H030142", "알콜성 간질환 + 과음 - 거절");
					} else if (getElapsedYear(disc.getTreatEndDt(), vo.getContDt()) < 5) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_MEDICAL, "간기능 검사(AST/ALT/GGT)");
						result.addReason("H030143", "간질환 치료종료 5년 미경과 - 간기능검사 후 판정");
					}
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 3배 이내
			if (riderSa > sumAssured * 3) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0301R1", rider.getRiderNm() + " 가입금액이 주계약의 3배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 14일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 14) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("H0301R2", "고지 입원일수 14일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}

			// 소액암 진단특약은 갑상선 부담보와 중복 가입 불가
			if ("R60004".equals(rider.getRiderCd()) && hasExclusion(result, "T01")) {
				escalate(result, UwConst.RESULT_COND);
				result.addReason("H0301R3", "갑상선 부담보 - 소액암진단특약 가입 제한");
			}
		}

		if (riderCnt > 15) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("H0301R9", "특약 가입 개수 초과 (15개)");
		}

		if (riderDeathSum > 0 && insAge >= 55) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0301R8", "55세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 암보험 : 가족력은 심사 미반영 (2014 금감원 권고), 면책 90일 안내 */
		result.addReason("H0301P7", "암 보장개시일 : 계약일로부터 90일이 지난 날의 다음날");

		// 2016.10.28 임재현 CSR-2016-0891 : 고액 가입 시 건강검진 기준 강화
		if (insAge >= 45 && sumAssured >= 200000000L) {
			result.addRequiredDoc(UwConst.DOC_MEDICAL, "45세 이상 고액 가입 건강검진");
		}

		// 2022.09.11 조은비 CSR-2022-0482 기존 로직 주석처리 (상품 개정)
		// if (insAge > 55 && sumAssured > 100000000L) {
		//     result.addReason("H0301Z1", "55세 초과 고액 가입 보류");
		//     result.setResultCd(UwConst.RESULT_HOLD);
		// }
		// if ("Y".equals(vo.getSmokeYn())) {
		//     result.addExtraRate(10);
		// }

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * @deprecated 2019.04 룰 개정으로 judgeH0302 로 대체. 사용하지 않음.
	 * (무)누리든든암보험 (H0302) 심사 (2019 개정 이전 룰 - 미사용)
	 * <pre>
	 * - 상품분류 : 암
	 * - 가입나이 : 0 ~ 70세
	 * - 최대가입금액 : 7,000만원
	 * - 판매기간 : 20160101 ~ 99991231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	@Deprecated
	private void judgeH0302_2019(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeH0302_2019";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 0 && insAge <= 65;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H030201", "가입나이 범위 외 (0~65세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 19) {
			maxSa = 10000000L;
		} else if (insAge <= 29) {
			maxSa = 40000000L;
		} else if (insAge <= 39) {
			maxSa = 70000000L;
		} else if (insAge <= 49) {
			maxSa = 70000000L;
		} else if (insAge <= 59) {
			maxSa = 40000000L;
		} else if (insAge <= 69) {
			maxSa = 20000000L;
		} else {
			maxSa = 10000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("H030208", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("H030202", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("H030203", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q06 : 장애 상태 -> 상해 관련 특약 제외
				if ("Q06".equals(discItemCd)) {
					for (NbRiderVO r : riderList) {
						if (UwConst.RIDER_INJURY.equals(r.getRiderTypeCd())) {
							escalate(result, UwConst.RESULT_COND);
							result.addExclusion("X01", "장해부위", 99, r.getRiderCd());
							result.addReason("H030204", "장해 상태 - " + r.getRiderNm() + " 장해부위 부담보");
						}
					}
				}

				// Q08 : 위험 취미 -> 상해 할증
				if ("Q08".equals(discItemCd)) {
					result.addExtraRate(50);
					result.addReason("H030205", "위험 취미 - 상해 할증 50%");
				}

				// Q11 : 임신 -> 출산 관련 입원/수술 부담보
				if ("Q11".equals(discItemCd) && "2".equals(vo.getSexCd())) {
					result.addExclusion("P01", "임신·출산", 1, "");
					result.addReason("H030206", "임신중 - 임신·출산 관련 1년 부담보");
				}

				// 암(C00~C97), 상피내암(D00~D09) 이력
				if (diseaseCd.startsWith("C") || (diseaseCd.startsWith("D0") && diseaseCd.compareTo("D10") < 0)) {
					int elapsedYy = getElapsedYear(disc.getTreatEndDt(), vo.getContDt());
					if (elapsedYy < 5) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H030261", "암 치료종료 후 5년 미경과 - 거절");
					} else if ("Y".equals(disc.getRecurYn())) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H030262", "암 재발 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_TREAT, "암 완치 확인 진료기록");
						result.addReason("H030263", "암 치료종료 5년 경과 - 진료기록 확인 후 판정");
					}
					continue;
				}

				// 갑상선(E00~E07) : 결절/항진증은 갑상선 부담보
				if (diseaseCd.startsWith("E0") && diseaseCd.compareTo("E08") < 0) {
					result.addExclusion("T01", "갑상선", 5, "");
					result.addReason("H030251", "갑상선 질환 - 갑상선 5년 부담보");
					continue;
				}

				// 당뇨(E10~E14) : 인슐린 치료 또는 합병증은 거절, 경구약 조절은 할증
				if (diseaseCd.startsWith("E1") && diseaseCd.compareTo("E15") < 0) {
					if (diseaseCd.startsWith("E10")) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H030221", "제1형 당뇨 - 거절");
					} else if ("Y".equals(disc.getSurgeryYn()) || CmmUtil.toInt(disc.getHospitalDays()) > 7) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H030222", "당뇨 합병증(입원/수술) - 거절");
					} else if (insAge < 40) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_MEDICAL, "40세 미만 당뇨 - 당화혈색소 검사");
						result.addReason("H030223", "40세 미만 당뇨 - 검진 후 판정");
					} else {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(75);
						result.addReason("H030224", "제2형 당뇨 경구약 조절 - 할증 75%");
					}
					continue;
				}

				// 만성신장병(N18)
				if (diseaseCd.startsWith("N18")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0302D1", "만성신장병 - 거절");
					continue;
				}

				// 고지혈증(E78) : 투약 조절중이면 표준체
				if (diseaseCd.startsWith("E78")) {
					result.addReason("H030231", "고지혈증 - 표준체");
					continue;
				}

				// 백내장(H25~H26) : 눈 부담보 (수술 예정이면 보류)
				if (diseaseCd.startsWith("H25") || diseaseCd.startsWith("H26")) {
					if ("Q01".equals(discItemCd)) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addReason("H0302B1", "백내장 수술 예정 - 수술 후 재청약");
					} else {
						result.addExclusion("E01", "눈(수정체)", 1, "");
						result.addReason("H0302B2", "백내장 - 눈 1년 부담보");
					}
					continue;
				}

				// 허혈성심장질환(I20~I25), 뇌혈관질환(I60~I69)
				if ((diseaseCd.startsWith("I2") && diseaseCd.compareTo("I26") < 0) || diseaseCd.startsWith("I6")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0302C1", "심뇌혈관질환 이력 - 거절");
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 2배 이내
			if (riderSa > sumAssured * 2) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0302R1", rider.getRiderNm() + " 가입금액이 주계약의 2배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 20일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 20) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("H0302R2", "고지 입원일수 20일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}

			// 소액암 진단특약은 갑상선 부담보와 중복 가입 불가
			if ("R60004".equals(rider.getRiderCd()) && hasExclusion(result, "T01")) {
				escalate(result, UwConst.RESULT_COND);
				result.addReason("H0302R3", "갑상선 부담보 - 소액암진단특약 가입 제한");
			}
		}

		if (riderCnt > 10) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("H0302R9", "특약 가입 개수 초과 (10개)");
		}

		if (riderDeathSum > 0 && insAge >= 55) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0302R8", "55세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 암보험 : 가족력은 심사 미반영 (2014 금감원 권고), 면책 90일 안내 */
		result.addReason("H0302P7", "암 보장개시일 : 계약일로부터 90일이 지난 날의 다음날");

		// 2016.12.17 장혜린 CSR-2016-0432 : 고액 가입 시 건강검진 기준 강화
		if (insAge >= 50 && sumAssured >= 100000000L) {
			result.addRequiredDoc(UwConst.DOC_MEDICAL, "50세 이상 고액 가입 건강검진");
		}

		// 2017.06.15 조은비 CSR-2017-0306 기존 로직 주석처리 (상품 개정)
		// if (insAge > 60 && sumAssured > 100000000L) {
		//     result.addReason("H0302Z1", "60세 초과 고액 가입 보류");
		//     result.setResultCd(UwConst.RESULT_HOLD);
		// }
		// if ("Y".equals(vo.getSmokeYn())) {
		//     result.addExtraRate(10);
		// }

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * @deprecated 2019.04 룰 개정으로 judgeH0303 로 대체. 사용하지 않음.
	 * (무)누리간편암보험 (H0303) 심사 (2019 개정 이전 룰 - 미사용)
	 * <pre>
	 * - 상품분류 : 암
	 * - 가입나이 : 40 ~ 80세
	 * - 최대가입금액 : 3,000만원
	 * - 판매기간 : 20180701 ~ 99991231
	 * - 심사구분 : 간편심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	@Deprecated
	private void judgeH0303_2019(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeH0303_2019";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 40 && insAge <= 80;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H030301", "가입나이 범위 외 (40~80세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 49) {
			maxSa = 30000000L;
		} else if (insAge <= 59) {
			maxSa = 10000000L;
		} else if (insAge <= 69) {
			maxSa = 10000000L;
		} else {
			maxSa = 10000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("H030308", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// [간편심사] 3개 고지항목만 확인한다. 하나라도 '예'이면 거절 (질병코드 판정 안 함)
				if ("S01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0303S1", "[간편] 3개월 이내 입원/수술/추가검사 소견 - 거절");
				} else if ("S02".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0303S2", "[간편] 2년 이내 입원/수술 - 거절");
				} else if ("S03".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0303S3", "[간편] 5년 이내 암 진단/입원/수술 - 거절");
				} else if (discItemCd.startsWith("Q")) {
					// 간편심사 상품에 일반 고지가 들어온 경우 무시 (청약서 양식 혼용)
					LOGGER.warn(methodNm + " 간편심사 상품 일반고지 무시 : " + discItemCd);
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 5배 이내
			if (riderSa > sumAssured * 5) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0303R1", rider.getRiderNm() + " 가입금액이 주계약의 5배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 14일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 14) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("H0303R2", "고지 입원일수 14일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}

			// 소액암 진단특약은 갑상선 부담보와 중복 가입 불가
			if ("R60004".equals(rider.getRiderCd()) && hasExclusion(result, "T01")) {
				escalate(result, UwConst.RESULT_COND);
				result.addReason("H0303R3", "갑상선 부담보 - 소액암진단특약 가입 제한");
			}
		}

		if (riderCnt > 12) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("H0303R9", "특약 가입 개수 초과 (12개)");
		}

		if (riderDeathSum > 0 && insAge >= 60) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0303R8", "60세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 암보험 : 가족력은 심사 미반영 (2014 금감원 권고), 면책 90일 안내 */
		result.addReason("H0303P7", "암 보장개시일 : 계약일로부터 90일이 지난 날의 다음날");

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * @deprecated 2014.07 룰 개정으로 judgeH0306 로 대체. 사용하지 않음.
	 * (무)누리여성암보험 (H0306) 심사 (2014 개정 이전 룰 - 미사용)
	 * <pre>
	 * - 상품분류 : 암
	 * - 가입나이 : 15 ~ 65세
	 * - 최대가입금액 : 5,000만원
	 * - 판매기간 : 20140301 ~ 20211231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	@Deprecated
	private void judgeH0306_2014(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeH0306_2014";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 15 && insAge <= 65;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H030601", "가입나이 범위 외 (15~65세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 19) {
			maxSa = 10000000L;
		} else if (insAge <= 29) {
			maxSa = 30000000L;
		} else if (insAge <= 39) {
			maxSa = 50000000L;
		} else if (insAge <= 49) {
			maxSa = 50000000L;
		} else if (insAge <= 59) {
			maxSa = 30000000L;
		} else {
			maxSa = 10000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("H030608", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("H030602", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("H030603", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q08 : 위험 취미 -> 상해 할증
				if ("Q08".equals(discItemCd)) {
					result.addExtraRate(25);
					result.addReason("H030605", "위험 취미 - 상해 할증 25%");
				}

				// Q11 : 임신 -> 출산 관련 입원/수술 부담보
				if ("Q11".equals(discItemCd) && "2".equals(vo.getSexCd())) {
					result.addExclusion("P01", "임신·출산", 1, "");
					result.addReason("H030606", "임신중 - 임신·출산 관련 1년 부담보");
				}

				// 암(C00~C97), 상피내암(D00~D09) 이력
				if (diseaseCd.startsWith("C") || (diseaseCd.startsWith("D0") && diseaseCd.compareTo("D10") < 0)) {
					int elapsedYy = getElapsedYear(disc.getTreatEndDt(), vo.getContDt());
					if (elapsedYy < 5) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H030661", "암 치료종료 후 5년 미경과 - 거절");
					} else if ("Y".equals(disc.getRecurYn())) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H030662", "암 재발 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_TREAT, "암 완치 확인 진료기록");
						result.addReason("H030663", "암 치료종료 5년 경과 - 진료기록 확인 후 판정");
					}
					continue;
				}

				// 갑상선(E00~E07) : 결절/항진증은 갑상선 부담보
				if (diseaseCd.startsWith("E0") && diseaseCd.compareTo("E08") < 0) {
					result.addExclusion("T01", "갑상선", 5, "");
					result.addReason("H030651", "갑상선 질환 - 갑상선 5년 부담보");
					continue;
				}

				// 고혈압(I10~I15) : 투약 여부, 진단 후 경과기간, 연령에 따라 판정
				if (diseaseCd.startsWith("I1") && diseaseCd.compareTo("I16") < 0) {
					int elapsedYy = getElapsedYear(disc.getDiagDt(), vo.getContDt());
					if ("Y".equals(disc.getMedicineYn())) {
						if (insAge >= 45) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(50);
							result.addReason("H030611", "고혈압 투약중 45세 이상 - 할증 50%");
						} else if (elapsedYy < 2) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(100);
							result.addReason("H030612", "고혈압 진단 2년 미경과 투약중 - 할증 100%");
						} else {
							result.addReason("H030613", "고혈압 투약 조절중 - 표준체 인수");
						}
					} else if (elapsedYy < 1) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_DIAG, "고혈압 최근 진단 - 진단서/혈압측정기록");
						result.addReason("H030614", "고혈압 1년 이내 진단, 무투약 - 보류");
					}
					continue;
				}

				// 허혈성심장질환(I20~I25), 뇌혈관질환(I60~I69)
				if ((diseaseCd.startsWith("I2") && diseaseCd.compareTo("I26") < 0) || diseaseCd.startsWith("I6")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0306C1", "심뇌혈관질환 이력 - 거절");
					continue;
				}

				// 당뇨(E10~E14) : 인슐린 치료 또는 합병증은 거절, 경구약 조절은 할증
				if (diseaseCd.startsWith("E1") && diseaseCd.compareTo("E15") < 0) {
					if (diseaseCd.startsWith("E10")) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H030621", "제1형 당뇨 - 거절");
					} else if ("Y".equals(disc.getSurgeryYn()) || CmmUtil.toInt(disc.getHospitalDays()) > 7) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H030622", "당뇨 합병증(입원/수술) - 거절");
					} else if (insAge < 50) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_MEDICAL, "50세 미만 당뇨 - 당화혈색소 검사");
						result.addReason("H030623", "50세 미만 당뇨 - 검진 후 판정");
					} else {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(75);
						result.addReason("H030624", "제2형 당뇨 경구약 조절 - 할증 75%");
					}
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 5배 이내
			if (riderSa > sumAssured * 5) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0306R1", rider.getRiderNm() + " 가입금액이 주계약의 5배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 14일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 14) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("H0306R2", "고지 입원일수 14일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}

			// 소액암 진단특약은 갑상선 부담보와 중복 가입 불가
			if ("R60004".equals(rider.getRiderCd()) && hasExclusion(result, "T01")) {
				escalate(result, UwConst.RESULT_COND);
				result.addReason("H0306R3", "갑상선 부담보 - 소액암진단특약 가입 제한");
			}
		}

		if (riderCnt > 12) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("H0306R9", "특약 가입 개수 초과 (12개)");
		}

		if (riderDeathSum > 0 && insAge >= 50) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0306R8", "50세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 암보험 : 가족력은 심사 미반영 (2014 금감원 권고), 면책 90일 안내 */
		result.addReason("H0306P7", "암 보장개시일 : 계약일로부터 90일이 지난 날의 다음날");

		// 2014.05.23 이정민 CSR-2014-0563 기존 로직 주석처리 (상품 개정)
		// if (insAge > 65 && sumAssured > 100000000L) {
		//     result.addReason("H0306Z1", "65세 초과 고액 가입 보류");
		//     result.setResultCd(UwConst.RESULT_HOLD);
		// }
		// if ("Y".equals(vo.getSmokeYn())) {
		//     result.addExtraRate(10);
		// }

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * @deprecated 2014.07 룰 개정으로 judgeH0401 로 대체. 사용하지 않음.
	 * (무)누리CI보험 (H0401) 심사 (2014 개정 이전 룰 - 미사용)
	 * <pre>
	 * - 상품분류 : CI/중대질병
	 * - 가입나이 : 15 ~ 60세
	 * - 최대가입금액 : 20,000만원
	 * - 판매기간 : 20120101 ~ 20191231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	@Deprecated
	private void judgeH0401_2014(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeH0401_2014";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 15 && insAge <= 60;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H040101", "가입나이 범위 외 (15~60세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 19) {
			maxSa = 40000000L;
		} else if (insAge <= 29) {
			maxSa = 120000000L;
		} else if (insAge <= 39) {
			maxSa = 200000000L;
		} else if (insAge <= 49) {
			maxSa = 200000000L;
		} else if (insAge <= 59) {
			maxSa = 120000000L;
		} else {
			maxSa = 60000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("H040108", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("H040102", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("H040103", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q06 : 장애 상태 -> 상해 관련 특약 제외
				if ("Q06".equals(discItemCd)) {
					for (NbRiderVO r : riderList) {
						if (UwConst.RIDER_INJURY.equals(r.getRiderTypeCd())) {
							escalate(result, UwConst.RESULT_COND);
							result.addExclusion("X01", "장해부위", 99, r.getRiderCd());
							result.addReason("H040104", "장해 상태 - " + r.getRiderNm() + " 장해부위 부담보");
						}
					}
				}

				// Q08 : 위험 취미 -> 상해 할증
				if ("Q08".equals(discItemCd)) {
					result.addExtraRate(25);
					result.addReason("H040105", "위험 취미 - 상해 할증 25%");
				}

				// Q11 : 임신 -> 출산 관련 입원/수술 부담보
				if ("Q11".equals(discItemCd) && "2".equals(vo.getSexCd())) {
					result.addExclusion("P01", "임신·출산", 1, "");
					result.addReason("H040106", "임신중 - 임신·출산 관련 1년 부담보");
				}

				// 허혈성심장질환(I20~I25), 뇌혈관질환(I60~I69)
				if ((diseaseCd.startsWith("I2") && diseaseCd.compareTo("I26") < 0) || diseaseCd.startsWith("I6")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0401C1", "심뇌혈관질환 이력 - 거절");
					continue;
				}

				// 고혈압(I10~I15) : 투약 여부, 진단 후 경과기간, 연령에 따라 판정
				if (diseaseCd.startsWith("I1") && diseaseCd.compareTo("I16") < 0) {
					int elapsedYy = getElapsedYear(disc.getDiagDt(), vo.getContDt());
					if ("Y".equals(disc.getMedicineYn())) {
						if (insAge >= 45) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(25);
							result.addReason("H040111", "고혈압 투약중 45세 이상 - 할증 25%");
						} else if (elapsedYy < 2) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(50);
							result.addReason("H040112", "고혈압 진단 2년 미경과 투약중 - 할증 50%");
						} else {
							result.addReason("H040113", "고혈압 투약 조절중 - 표준체 인수");
						}
					} else if (elapsedYy < 1) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_DIAG, "고혈압 최근 진단 - 진단서/혈압측정기록");
						result.addReason("H040114", "고혈압 1년 이내 진단, 무투약 - 보류");
					}
					continue;
				}

				// 당뇨(E10~E14) : 인슐린 치료 또는 합병증은 거절, 경구약 조절은 할증
				if (diseaseCd.startsWith("E1") && diseaseCd.compareTo("E15") < 0) {
					if (diseaseCd.startsWith("E10")) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H040121", "제1형 당뇨 - 거절");
					} else if ("Y".equals(disc.getSurgeryYn()) || CmmUtil.toInt(disc.getHospitalDays()) > 7) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H040122", "당뇨 합병증(입원/수술) - 거절");
					} else if (insAge < 40) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_MEDICAL, "40세 미만 당뇨 - 당화혈색소 검사");
						result.addReason("H040123", "40세 미만 당뇨 - 검진 후 판정");
					} else {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(75);
						result.addReason("H040124", "제2형 당뇨 경구약 조절 - 할증 75%");
					}
					continue;
				}

				// 간질환(K70~K77) : 간경화(K74)는 거절, 지방간/간염은 경과에 따라 판정
				if (diseaseCd.startsWith("K7") && diseaseCd.compareTo("K78") < 0) {
					if (diseaseCd.startsWith("K74") || diseaseCd.startsWith("K72")) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H040141", "간경화/간부전 - 거절");
					} else if (diseaseCd.startsWith("K70") && "3".compareTo(CmmUtil.nvl(vo.getDrinkCd(), "0")) <= 0) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H040142", "알콜성 간질환 + 과음 - 거절");
					} else if (getElapsedYear(disc.getTreatEndDt(), vo.getContDt()) < 3) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_MEDICAL, "간기능 검사(AST/ALT/GGT)");
						result.addReason("H040143", "간질환 치료종료 3년 미경과 - 간기능검사 후 판정");
					}
					continue;
				}

				// 만성신장병(N18)
				if (diseaseCd.startsWith("N18")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0401D1", "만성신장병 - 거절");
					continue;
				}

				// 우울증/불안장애(F32~F41)
				if (diseaseCd.startsWith("F3") || diseaseCd.startsWith("F41")) {
					if (CmmUtil.toInt(disc.getHospitalDays()) > 0) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H040181", "정신질환 입원 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_QUESTION, "정신질환 추가질문서");
						result.addReason("H040182", "우울증/불안장애 통원치료 - 추가질문서");
					}
					continue;
				}

				// 고지혈증(E78) : 투약 조절중이면 표준체
				if (diseaseCd.startsWith("E78")) {
					result.addReason("H040131", "고지혈증 - 표준체");
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 2배 이내
			if (riderSa > sumAssured * 2) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0401R1", rider.getRiderNm() + " 가입금액이 주계약의 2배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 30일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 30) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("H0401R2", "고지 입원일수 30일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}

			// 소액암 진단특약은 갑상선 부담보와 중복 가입 불가
			if ("R60004".equals(rider.getRiderCd()) && hasExclusion(result, "T01")) {
				escalate(result, UwConst.RESULT_COND);
				result.addReason("H0401R3", "갑상선 부담보 - 소액암진단특약 가입 제한");
			}
		}

		if (riderCnt > 12) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("H0401R9", "특약 가입 개수 초과 (12개)");
		}

		if (riderDeathSum > 0 && insAge >= 60) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0401R8", "60세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		// 2019.07.07 김성훈 CSR-2019-0590 : 고액 가입 시 건강검진 기준 강화
		if (insAge >= 50 && sumAssured >= 200000000L) {
			result.addRequiredDoc(UwConst.DOC_MEDICAL, "50세 이상 고액 가입 건강검진");
		}

		// 2017.02.18 장혜린 CSR-2017-0301 기존 로직 주석처리 (상품 개정)
		// if (insAge > 60 && sumAssured > 100000000L) {
		//     result.addReason("H0401Z1", "60세 초과 고액 가입 보류");
		//     result.setResultCd(UwConst.RESULT_HOLD);
		// }
		// if ("Y".equals(vo.getSmokeYn())) {
		//     result.addExtraRate(10);
		// }

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * @deprecated 2019.04 룰 개정으로 judgeH0402 로 대체. 사용하지 않음.
	 * (무)누리3대질병보험 (H0402) 심사 (2019 개정 이전 룰 - 미사용)
	 * <pre>
	 * - 상품분류 : CI/중대질병
	 * - 가입나이 : 15 ~ 65세
	 * - 최대가입금액 : 10,000만원
	 * - 판매기간 : 20170101 ~ 99991231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	@Deprecated
	private void judgeH0402_2019(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeH0402_2019";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 15 && insAge <= 65;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H040201", "가입나이 범위 외 (15~65세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 19) {
			maxSa = 20000000L;
		} else if (insAge <= 29) {
			maxSa = 60000000L;
		} else if (insAge <= 39) {
			maxSa = 100000000L;
		} else if (insAge <= 49) {
			maxSa = 100000000L;
		} else if (insAge <= 59) {
			maxSa = 60000000L;
		} else {
			maxSa = 30000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("H040208", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("H040202", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("H040203", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// 허혈성심장질환(I20~I25), 뇌혈관질환(I60~I69)
				if ((diseaseCd.startsWith("I2") && diseaseCd.compareTo("I26") < 0) || diseaseCd.startsWith("I6")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0402C1", "심뇌혈관질환 이력 - 거절");
					continue;
				}

				// 고혈압(I10~I15) : 투약 여부, 진단 후 경과기간, 연령에 따라 판정
				if (diseaseCd.startsWith("I1") && diseaseCd.compareTo("I16") < 0) {
					int elapsedYy = getElapsedYear(disc.getDiagDt(), vo.getContDt());
					if ("Y".equals(disc.getMedicineYn())) {
						if (insAge >= 55) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(25);
							result.addReason("H040211", "고혈압 투약중 55세 이상 - 할증 25%");
						} else if (elapsedYy < 1) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(100);
							result.addReason("H040212", "고혈압 진단 1년 미경과 투약중 - 할증 100%");
						} else {
							result.addReason("H040213", "고혈압 투약 조절중 - 표준체 인수");
						}
					} else if (elapsedYy < 1) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_DIAG, "고혈압 최근 진단 - 진단서/혈압측정기록");
						result.addReason("H040214", "고혈압 1년 이내 진단, 무투약 - 보류");
					}
					continue;
				}

				// 당뇨(E10~E14) : 인슐린 치료 또는 합병증은 거절, 경구약 조절은 할증
				if (diseaseCd.startsWith("E1") && diseaseCd.compareTo("E15") < 0) {
					if (diseaseCd.startsWith("E10")) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H040221", "제1형 당뇨 - 거절");
					} else if ("Y".equals(disc.getSurgeryYn()) || CmmUtil.toInt(disc.getHospitalDays()) > 7) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H040222", "당뇨 합병증(입원/수술) - 거절");
					} else if (insAge < 50) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_MEDICAL, "50세 미만 당뇨 - 당화혈색소 검사");
						result.addReason("H040223", "50세 미만 당뇨 - 검진 후 판정");
					} else {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(75);
						result.addReason("H040224", "제2형 당뇨 경구약 조절 - 할증 75%");
					}
					continue;
				}

				// 추간판탈출증(M50~M51) : 척추 부담보
				if (diseaseCd.startsWith("M50") || diseaseCd.startsWith("M51")) {
					int exclYy = "Y".equals(disc.getSurgeryYn()) ? 5 : 3;
					result.addExclusion("S01", "척추(경추/요추)", exclYy, "");
					result.addReason("H040271", "디스크 - 척추 " + exclYy + "년 부담보");
					continue;
				}

				// 우울증/불안장애(F32~F41)
				if (diseaseCd.startsWith("F3") || diseaseCd.startsWith("F41")) {
					if (CmmUtil.toInt(disc.getHospitalDays()) > 0) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H040281", "정신질환 입원 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_QUESTION, "정신질환 추가질문서");
						result.addReason("H040282", "우울증/불안장애 통원치료 - 추가질문서");
					}
					continue;
				}

				// 백내장(H25~H26) : 눈 부담보 (수술 예정이면 보류)
				if (diseaseCd.startsWith("H25") || diseaseCd.startsWith("H26")) {
					if ("Q01".equals(discItemCd)) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addReason("H0402B1", "백내장 수술 예정 - 수술 후 재청약");
					} else {
						result.addExclusion("E01", "눈(수정체)", 1, "");
						result.addReason("H0402B2", "백내장 - 눈 1년 부담보");
					}
					continue;
				}

				// 만성신장병(N18)
				if (diseaseCd.startsWith("N18")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0402D1", "만성신장병 - 거절");
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 2배 이내
			if (riderSa > sumAssured * 2) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0402R1", rider.getRiderNm() + " 가입금액이 주계약의 2배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 20일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 20) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("H0402R2", "고지 입원일수 20일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}

			// 소액암 진단특약은 갑상선 부담보와 중복 가입 불가
			if ("R60004".equals(rider.getRiderCd()) && hasExclusion(result, "T01")) {
				escalate(result, UwConst.RESULT_COND);
				result.addReason("H0402R3", "갑상선 부담보 - 소액암진단특약 가입 제한");
			}
		}

		if (riderCnt > 10) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("H0402R9", "특약 가입 개수 초과 (10개)");
		}

		if (riderDeathSum > 0 && insAge >= 50) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0402R8", "50세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		// 2012.09.27 장혜린 CSR-2012-0004 기존 로직 주석처리 (상품 개정)
		// if (insAge > 55 && sumAssured > 100000000L) {
		//     result.addReason("H0402Z1", "55세 초과 고액 가입 보류");
		//     result.setResultCd(UwConst.RESULT_HOLD);
		// }
		// if ("Y".equals(vo.getSmokeYn())) {
		//     result.addExtraRate(10);
		// }

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * @deprecated 2014.07 룰 개정으로 judgeH0501 로 대체. 사용하지 않음.
	 * 누리실손의료비보험 (H0501) 심사 (2014 개정 이전 룰 - 미사용)
	 * <pre>
	 * - 상품분류 : 실손의료비
	 * - 가입나이 : 0 ~ 60세
	 * - 최대가입금액 : 5,000만원
	 * - 판매기간 : 20080501 ~ 20090930
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	@Deprecated
	private void judgeH0501_2014(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeH0501_2014";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 0 && insAge <= 60;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H050101", "가입나이 범위 외 (0~60세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 19) {
			maxSa = 10000000L;
		} else if (insAge <= 29) {
			maxSa = 30000000L;
		} else if (insAge <= 39) {
			maxSa = 50000000L;
		} else if (insAge <= 49) {
			maxSa = 50000000L;
		} else if (insAge <= 59) {
			maxSa = 30000000L;
		} else {
			maxSa = 10000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("H050108", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("H050102", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("H050103", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q06 : 장애 상태 -> 상해 관련 특약 제외
				if ("Q06".equals(discItemCd)) {
					for (NbRiderVO r : riderList) {
						if (UwConst.RIDER_INJURY.equals(r.getRiderTypeCd())) {
							escalate(result, UwConst.RESULT_COND);
							result.addExclusion("X01", "장해부위", 99, r.getRiderCd());
							result.addReason("H050104", "장해 상태 - " + r.getRiderNm() + " 장해부위 부담보");
						}
					}
				}

				// 추간판탈출증(M50~M51) : 척추 부담보
				if (diseaseCd.startsWith("M50") || diseaseCd.startsWith("M51")) {
					int exclYy = "Y".equals(disc.getSurgeryYn()) ? 5 : 3;
					result.addExclusion("S01", "척추(경추/요추)", exclYy, "");
					result.addReason("H050171", "디스크 - 척추 " + exclYy + "년 부담보");
					continue;
				}

				// 위궤양/십이지장궤양(K25~K28) : 위·십이지장 부담보
				if (diseaseCd.startsWith("K25") || diseaseCd.startsWith("K26") || diseaseCd.startsWith("K27")) {
					result.addExclusion("G01", "위·십이지장", 1, "");
					result.addReason("H0501A1", "위궤양 - 위·십이지장 1년 부담보");
					continue;
				}

				// 백내장(H25~H26) : 눈 부담보 (수술 예정이면 보류)
				if (diseaseCd.startsWith("H25") || diseaseCd.startsWith("H26")) {
					if ("Q01".equals(discItemCd)) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addReason("H0501B1", "백내장 수술 예정 - 수술 후 재청약");
					} else {
						result.addExclusion("E01", "눈(수정체)", 1, "");
						result.addReason("H0501B2", "백내장 - 눈 1년 부담보");
					}
					continue;
				}

				// 만성신장병(N18)
				if (diseaseCd.startsWith("N18")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0501D1", "만성신장병 - 거절");
					continue;
				}

				// 우울증/불안장애(F32~F41)
				if (diseaseCd.startsWith("F3") || diseaseCd.startsWith("F41")) {
					if (CmmUtil.toInt(disc.getHospitalDays()) > 0) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H050181", "정신질환 입원 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_QUESTION, "정신질환 추가질문서");
						result.addReason("H050182", "우울증/불안장애 통원치료 - 추가질문서");
					}
					continue;
				}

				// 당뇨(E10~E14) : 인슐린 치료 또는 합병증은 거절, 경구약 조절은 할증
				if (diseaseCd.startsWith("E1") && diseaseCd.compareTo("E15") < 0) {
					if (diseaseCd.startsWith("E10")) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H050121", "제1형 당뇨 - 거절");
					} else if ("Y".equals(disc.getSurgeryYn()) || CmmUtil.toInt(disc.getHospitalDays()) > 7) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H050122", "당뇨 합병증(입원/수술) - 거절");
					} else if (insAge < 50) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_MEDICAL, "50세 미만 당뇨 - 당화혈색소 검사");
						result.addReason("H050123", "50세 미만 당뇨 - 검진 후 판정");
					} else {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(75);
						result.addReason("H050124", "제2형 당뇨 경구약 조절 - 할증 75%");
					}
					continue;
				}

				// 고혈압(I10~I15) : 투약 여부, 진단 후 경과기간, 연령에 따라 판정
				if (diseaseCd.startsWith("I1") && diseaseCd.compareTo("I16") < 0) {
					int elapsedYy = getElapsedYear(disc.getDiagDt(), vo.getContDt());
					if ("Y".equals(disc.getMedicineYn())) {
						if (insAge >= 55) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(50);
							result.addReason("H050111", "고혈압 투약중 55세 이상 - 할증 50%");
						} else if (elapsedYy < 2) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(75);
							result.addReason("H050112", "고혈압 진단 2년 미경과 투약중 - 할증 75%");
						} else {
							result.addReason("H050113", "고혈압 투약 조절중 - 표준체 인수");
						}
					} else if (elapsedYy < 1) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_DIAG, "고혈압 최근 진단 - 진단서/혈압측정기록");
						result.addReason("H050114", "고혈압 1년 이내 진단, 무투약 - 보류");
					}
					continue;
				}

				// 허혈성심장질환(I20~I25), 뇌혈관질환(I60~I69)
				if ((diseaseCd.startsWith("I2") && diseaseCd.compareTo("I26") < 0) || diseaseCd.startsWith("I6")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0501C1", "심뇌혈관질환 이력 - 거절");
					continue;
				}

				// 고지혈증(E78) : 투약 조절중이면 표준체
				if (diseaseCd.startsWith("E78")) {
					result.addReason("H050131", "고지혈증 - 표준체");
					continue;
				}

				// 암(C00~C97), 상피내암(D00~D09) 이력
				if (diseaseCd.startsWith("C") || (diseaseCd.startsWith("D0") && diseaseCd.compareTo("D10") < 0)) {
					int elapsedYy = getElapsedYear(disc.getTreatEndDt(), vo.getContDt());
					if (elapsedYy < 10) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H050161", "암 치료종료 후 10년 미경과 - 거절");
					} else if ("Y".equals(disc.getRecurYn())) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H050162", "암 재발 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_TREAT, "암 완치 확인 진료기록");
						result.addReason("H050163", "암 치료종료 10년 경과 - 진료기록 확인 후 판정");
					}
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 1배 이내
			if (riderSa > sumAssured * 1) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0501R1", rider.getRiderNm() + " 가입금액이 주계약의 1배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 14일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 14) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("H0501R2", "고지 입원일수 14일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}

			// 실손 특약은 통원/입원만 가능
			if (!UwConst.RIDER_MR.equals(riderTypeCd)) {
				escalate(result, UwConst.RESULT_REJECT);
				result.addReason("H0501R5", "실손 상품 비실손 특약 부가 불가 : " + rider.getRiderNm());
			}
		}

		if (riderCnt > 15) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("H0501R9", "특약 가입 개수 초과 (15개)");
		}

		if (riderDeathSum > 0 && insAge >= 55) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0501R8", "55세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 실손 중복가입 확인 (비례보상 - 개인실손 중복 가입 불가) */
		int mrCnt = uwJudgeDAO.selectMrContCnt(vo.getJuminNo());
		if (mrCnt > 0) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H0501P8", "개인실손 기가입 " + mrCnt + "건 - 중복가입 불가");
		}
		/* 1세대 실손 */
		if (!"1".equals(getMrGeneration(vo.getContDt()))) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H0501P9", "청약일 기준 판매 세대 아님 (1세대)");
		}

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * @deprecated 2014.07 룰 개정으로 judgeH0502 로 대체. 사용하지 않음.
	 * 누리실손의료비보험II (H0502) 심사 (2014 개정 이전 룰 - 미사용)
	 * <pre>
	 * - 상품분류 : 실손의료비
	 * - 가입나이 : 0 ~ 65세
	 * - 최대가입금액 : 5,000만원
	 * - 판매기간 : 20111001 ~ 20170331
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	@Deprecated
	private void judgeH0502_2014(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeH0502_2014";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 0 && insAge <= 65;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H050201", "가입나이 범위 외 (0~65세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 19) {
			maxSa = 10000000L;
		} else if (insAge <= 29) {
			maxSa = 30000000L;
		} else if (insAge <= 39) {
			maxSa = 50000000L;
		} else if (insAge <= 49) {
			maxSa = 50000000L;
		} else if (insAge <= 59) {
			maxSa = 30000000L;
		} else {
			maxSa = 10000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("H050208", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("H050202", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("H050203", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q06 : 장애 상태 -> 상해 관련 특약 제외
				if ("Q06".equals(discItemCd)) {
					for (NbRiderVO r : riderList) {
						if (UwConst.RIDER_INJURY.equals(r.getRiderTypeCd())) {
							escalate(result, UwConst.RESULT_COND);
							result.addExclusion("X01", "장해부위", 99, r.getRiderCd());
							result.addReason("H050204", "장해 상태 - " + r.getRiderNm() + " 장해부위 부담보");
						}
					}
				}

				// Q11 : 임신 -> 출산 관련 입원/수술 부담보
				if ("Q11".equals(discItemCd) && "2".equals(vo.getSexCd())) {
					result.addExclusion("P01", "임신·출산", 1, "");
					result.addReason("H050206", "임신중 - 임신·출산 관련 1년 부담보");
				}

				// 추간판탈출증(M50~M51) : 척추 부담보
				if (diseaseCd.startsWith("M50") || diseaseCd.startsWith("M51")) {
					int exclYy = "Y".equals(disc.getSurgeryYn()) ? 5 : 3;
					result.addExclusion("S01", "척추(경추/요추)", exclYy, "");
					result.addReason("H050271", "디스크 - 척추 " + exclYy + "년 부담보");
					continue;
				}

				// 위궤양/십이지장궤양(K25~K28) : 위·십이지장 부담보
				if (diseaseCd.startsWith("K25") || diseaseCd.startsWith("K26") || diseaseCd.startsWith("K27")) {
					result.addExclusion("G01", "위·십이지장", 1, "");
					result.addReason("H0502A1", "위궤양 - 위·십이지장 1년 부담보");
					continue;
				}

				// 백내장(H25~H26) : 눈 부담보 (수술 예정이면 보류)
				if (diseaseCd.startsWith("H25") || diseaseCd.startsWith("H26")) {
					if ("Q01".equals(discItemCd)) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addReason("H0502B1", "백내장 수술 예정 - 수술 후 재청약");
					} else {
						result.addExclusion("E01", "눈(수정체)", 1, "");
						result.addReason("H0502B2", "백내장 - 눈 1년 부담보");
					}
					continue;
				}

				// 갑상선(E00~E07) : 결절/항진증은 갑상선 부담보
				if (diseaseCd.startsWith("E0") && diseaseCd.compareTo("E08") < 0) {
					result.addExclusion("T01", "갑상선", 5, "");
					result.addReason("H050251", "갑상선 질환 - 갑상선 5년 부담보");
					continue;
				}

				// 우울증/불안장애(F32~F41)
				if (diseaseCd.startsWith("F3") || diseaseCd.startsWith("F41")) {
					if (CmmUtil.toInt(disc.getHospitalDays()) > 0) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H050281", "정신질환 입원 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_QUESTION, "정신질환 추가질문서");
						result.addReason("H050282", "우울증/불안장애 통원치료 - 추가질문서");
					}
					continue;
				}

				// 고지혈증(E78) : 투약 조절중이면 표준체
				if (diseaseCd.startsWith("E78")) {
					result.addReason("H050231", "고지혈증 - 표준체");
					continue;
				}

				// 고혈압(I10~I15) : 투약 여부, 진단 후 경과기간, 연령에 따라 판정
				if (diseaseCd.startsWith("I1") && diseaseCd.compareTo("I16") < 0) {
					int elapsedYy = getElapsedYear(disc.getDiagDt(), vo.getContDt());
					if ("Y".equals(disc.getMedicineYn())) {
						if (insAge >= 45) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(25);
							result.addReason("H050211", "고혈압 투약중 45세 이상 - 할증 25%");
						} else if (elapsedYy < 3) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(50);
							result.addReason("H050212", "고혈압 진단 3년 미경과 투약중 - 할증 50%");
						} else {
							result.addReason("H050213", "고혈압 투약 조절중 - 표준체 인수");
						}
					} else if (elapsedYy < 1) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_DIAG, "고혈압 최근 진단 - 진단서/혈압측정기록");
						result.addReason("H050214", "고혈압 1년 이내 진단, 무투약 - 보류");
					}
					continue;
				}

				// 만성신장병(N18)
				if (diseaseCd.startsWith("N18")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0502D1", "만성신장병 - 거절");
					continue;
				}

				// 암(C00~C97), 상피내암(D00~D09) 이력
				if (diseaseCd.startsWith("C") || (diseaseCd.startsWith("D0") && diseaseCd.compareTo("D10") < 0)) {
					int elapsedYy = getElapsedYear(disc.getTreatEndDt(), vo.getContDt());
					if (elapsedYy < 5) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H050261", "암 치료종료 후 5년 미경과 - 거절");
					} else if ("Y".equals(disc.getRecurYn())) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H050262", "암 재발 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_TREAT, "암 완치 확인 진료기록");
						result.addReason("H050263", "암 치료종료 5년 경과 - 진료기록 확인 후 판정");
					}
					continue;
				}

				// 당뇨(E10~E14) : 인슐린 치료 또는 합병증은 거절, 경구약 조절은 할증
				if (diseaseCd.startsWith("E1") && diseaseCd.compareTo("E15") < 0) {
					if (diseaseCd.startsWith("E10")) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H050221", "제1형 당뇨 - 거절");
					} else if ("Y".equals(disc.getSurgeryYn()) || CmmUtil.toInt(disc.getHospitalDays()) > 7) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H050222", "당뇨 합병증(입원/수술) - 거절");
					} else if (insAge < 50) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_MEDICAL, "50세 미만 당뇨 - 당화혈색소 검사");
						result.addReason("H050223", "50세 미만 당뇨 - 검진 후 판정");
					} else {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(50);
						result.addReason("H050224", "제2형 당뇨 경구약 조절 - 할증 50%");
					}
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 1배 이내
			if (riderSa > sumAssured * 1) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0502R1", rider.getRiderNm() + " 가입금액이 주계약의 1배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 30일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 30) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("H0502R2", "고지 입원일수 30일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}

			// 실손 특약은 통원/입원만 가능
			if (!UwConst.RIDER_MR.equals(riderTypeCd)) {
				escalate(result, UwConst.RESULT_REJECT);
				result.addReason("H0502R5", "실손 상품 비실손 특약 부가 불가 : " + rider.getRiderNm());
			}
		}

		if (riderCnt > 15) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("H0502R9", "특약 가입 개수 초과 (15개)");
		}

		if (riderDeathSum > 0 && insAge >= 60) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0502R8", "60세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 실손 중복가입 확인 (비례보상 - 개인실손 중복 가입 불가) */
		int mrCnt = uwJudgeDAO.selectMrContCnt(vo.getJuminNo());
		if (mrCnt > 0) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H0502P8", "개인실손 기가입 " + mrCnt + "건 - 중복가입 불가");
		}
		/* 2세대 실손 */
		if (!"2".equals(getMrGeneration(vo.getContDt()))) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H0502P9", "청약일 기준 판매 세대 아님 (2세대)");
		}

		// 2019.12.28 서준호 CSR-2019-0873 : 고액 가입 시 건강검진 기준 강화
		if (insAge >= 55 && sumAssured >= 100000000L) {
			result.addRequiredDoc(UwConst.DOC_MEDICAL, "55세 이상 고액 가입 건강검진");
		}

		// 2023.01.11 최동욱 CSR-2023-0289 기존 로직 주석처리 (상품 개정)
		// if (insAge > 55 && sumAssured > 100000000L) {
		//     result.addReason("H0502Z1", "55세 초과 고액 가입 보류");
		//     result.setResultCd(UwConst.RESULT_HOLD);
		// }
		// if ("Y".equals(vo.getSmokeYn())) {
		//     result.addExtraRate(10);
		// }

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * @deprecated 2019.04 룰 개정으로 judgeH0503 로 대체. 사용하지 않음.
	 * 누리착한실손의료비보험 (H0503) 심사 (2019 개정 이전 룰 - 미사용)
	 * <pre>
	 * - 상품분류 : 실손의료비
	 * - 가입나이 : 0 ~ 65세
	 * - 최대가입금액 : 5,000만원
	 * - 판매기간 : 20170401 ~ 20210630
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	@Deprecated
	private void judgeH0503_2019(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeH0503_2019";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 0 && insAge <= 65;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H050301", "가입나이 범위 외 (0~65세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 19) {
			maxSa = 10000000L;
		} else if (insAge <= 29) {
			maxSa = 30000000L;
		} else if (insAge <= 39) {
			maxSa = 50000000L;
		} else if (insAge <= 49) {
			maxSa = 50000000L;
		} else if (insAge <= 59) {
			maxSa = 30000000L;
		} else {
			maxSa = 10000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("H050308", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("H050302", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("H050303", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q06 : 장애 상태 -> 상해 관련 특약 제외
				if ("Q06".equals(discItemCd)) {
					for (NbRiderVO r : riderList) {
						if (UwConst.RIDER_INJURY.equals(r.getRiderTypeCd())) {
							escalate(result, UwConst.RESULT_COND);
							result.addExclusion("X01", "장해부위", 99, r.getRiderCd());
							result.addReason("H050304", "장해 상태 - " + r.getRiderNm() + " 장해부위 부담보");
						}
					}
				}

				// Q08 : 위험 취미 -> 상해 할증
				if ("Q08".equals(discItemCd)) {
					result.addExtraRate(25);
					result.addReason("H050305", "위험 취미 - 상해 할증 25%");
				}

				// 추간판탈출증(M50~M51) : 척추 부담보
				if (diseaseCd.startsWith("M50") || diseaseCd.startsWith("M51")) {
					int exclYy = "Y".equals(disc.getSurgeryYn()) ? 5 : 3;
					result.addExclusion("S01", "척추(경추/요추)", exclYy, "");
					result.addReason("H050371", "디스크 - 척추 " + exclYy + "년 부담보");
					continue;
				}

				// 위궤양/십이지장궤양(K25~K28) : 위·십이지장 부담보
				if (diseaseCd.startsWith("K25") || diseaseCd.startsWith("K26") || diseaseCd.startsWith("K27")) {
					result.addExclusion("G01", "위·십이지장", 1, "");
					result.addReason("H0503A1", "위궤양 - 위·십이지장 1년 부담보");
					continue;
				}

				// 백내장(H25~H26) : 눈 부담보 (수술 예정이면 보류)
				if (diseaseCd.startsWith("H25") || diseaseCd.startsWith("H26")) {
					if ("Q01".equals(discItemCd)) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addReason("H0503B1", "백내장 수술 예정 - 수술 후 재청약");
					} else {
						result.addExclusion("E01", "눈(수정체)", 1, "");
						result.addReason("H0503B2", "백내장 - 눈 1년 부담보");
					}
					continue;
				}

				// 허혈성심장질환(I20~I25), 뇌혈관질환(I60~I69)
				if ((diseaseCd.startsWith("I2") && diseaseCd.compareTo("I26") < 0) || diseaseCd.startsWith("I6")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0503C1", "심뇌혈관질환 이력 - 거절");
					continue;
				}

				// 간질환(K70~K77) : 간경화(K74)는 거절, 지방간/간염은 경과에 따라 판정
				if (diseaseCd.startsWith("K7") && diseaseCd.compareTo("K78") < 0) {
					if (diseaseCd.startsWith("K74") || diseaseCd.startsWith("K72")) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H050341", "간경화/간부전 - 거절");
					} else if (diseaseCd.startsWith("K70") && "3".compareTo(CmmUtil.nvl(vo.getDrinkCd(), "0")) <= 0) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H050342", "알콜성 간질환 + 과음 - 거절");
					} else if (getElapsedYear(disc.getTreatEndDt(), vo.getContDt()) < 3) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_MEDICAL, "간기능 검사(AST/ALT/GGT)");
						result.addReason("H050343", "간질환 치료종료 3년 미경과 - 간기능검사 후 판정");
					}
					continue;
				}

				// 갑상선(E00~E07) : 결절/항진증은 갑상선 부담보
				if (diseaseCd.startsWith("E0") && diseaseCd.compareTo("E08") < 0) {
					result.addExclusion("T01", "갑상선", 5, "");
					result.addReason("H050351", "갑상선 질환 - 갑상선 5년 부담보");
					continue;
				}

				// 만성신장병(N18)
				if (diseaseCd.startsWith("N18")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0503D1", "만성신장병 - 거절");
					continue;
				}

				// 암(C00~C97), 상피내암(D00~D09) 이력
				if (diseaseCd.startsWith("C") || (diseaseCd.startsWith("D0") && diseaseCd.compareTo("D10") < 0)) {
					int elapsedYy = getElapsedYear(disc.getTreatEndDt(), vo.getContDt());
					if (elapsedYy < 5) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H050361", "암 치료종료 후 5년 미경과 - 거절");
					} else if ("Y".equals(disc.getRecurYn())) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H050362", "암 재발 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_TREAT, "암 완치 확인 진료기록");
						result.addReason("H050363", "암 치료종료 5년 경과 - 진료기록 확인 후 판정");
					}
					continue;
				}

				// 고지혈증(E78) : 투약 조절중이면 표준체
				if (diseaseCd.startsWith("E78")) {
					result.addReason("H050331", "고지혈증 - 표준체");
					continue;
				}

				// 천식(J45) : 입원 이력 있으면 할증
				if (diseaseCd.startsWith("J45")) {
					if (CmmUtil.toInt(disc.getHospitalDays()) > 0) {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(25);
						result.addReason("H050391", "천식 입원 이력 - 할증 25%");
					}
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 3배 이내
			if (riderSa > sumAssured * 3) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0503R1", rider.getRiderNm() + " 가입금액이 주계약의 3배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 30일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 30) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("H0503R2", "고지 입원일수 30일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}

			// 실손 특약은 통원/입원만 가능
			if (!UwConst.RIDER_MR.equals(riderTypeCd)) {
				escalate(result, UwConst.RESULT_REJECT);
				result.addReason("H0503R5", "실손 상품 비실손 특약 부가 불가 : " + rider.getRiderNm());
			}
		}

		if (riderCnt > 15) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("H0503R9", "특약 가입 개수 초과 (15개)");
		}

		if (riderDeathSum > 0 && insAge >= 55) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0503R8", "55세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 실손 중복가입 확인 (비례보상 - 개인실손 중복 가입 불가) */
		int mrCnt = uwJudgeDAO.selectMrContCnt(vo.getJuminNo());
		if (mrCnt > 0) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H0503P8", "개인실손 기가입 " + mrCnt + "건 - 중복가입 불가");
		}
		/* 3세대 실손 */
		if (!"3".equals(getMrGeneration(vo.getContDt()))) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H0503P9", "청약일 기준 판매 세대 아님 (3세대)");
		}

		// 2014.05.02 최동욱 CSR-2014-0856 : 고액 가입 시 건강검진 기준 강화
		if (insAge >= 55 && sumAssured >= 100000000L) {
			result.addRequiredDoc(UwConst.DOC_MEDICAL, "55세 이상 고액 가입 건강검진");
		}

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * @deprecated 2019.04 룰 개정으로 judgeH0505 로 대체. 사용하지 않음.
	 * 누리유병력자실손의료비보험 (H0505) 심사 (2019 개정 이전 룰 - 미사용)
	 * <pre>
	 * - 상품분류 : 실손의료비
	 * - 가입나이 : 50 ~ 75세
	 * - 최대가입금액 : 3,000만원
	 * - 판매기간 : 20180401 ~ 99991231
	 * - 심사구분 : 간편심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	@Deprecated
	private void judgeH0505_2019(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeH0505_2019";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 50 && insAge <= 75;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H050501", "가입나이 범위 외 (50~75세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 59) {
			maxSa = 10000000L;
		} else if (insAge <= 69) {
			maxSa = 10000000L;
		} else {
			maxSa = 10000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("H050508", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// [간편심사] 3개 고지항목만 확인한다. 하나라도 '예'이면 거절 (질병코드 판정 안 함)
				if ("S01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0505S1", "[간편] 3개월 이내 입원/수술/추가검사 소견 - 거절");
				} else if ("S02".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0505S2", "[간편] 2년 이내 입원/수술 - 거절");
				} else if ("S03".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0505S3", "[간편] 5년 이내 암 진단/입원/수술 - 거절");
				} else if (discItemCd.startsWith("Q")) {
					// 간편심사 상품에 일반 고지가 들어온 경우 무시 (청약서 양식 혼용)
					LOGGER.warn(methodNm + " 간편심사 상품 일반고지 무시 : " + discItemCd);
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 2배 이내
			if (riderSa > sumAssured * 2) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0505R1", rider.getRiderNm() + " 가입금액이 주계약의 2배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 14일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 14) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("H0505R2", "고지 입원일수 14일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}

			// 실손 특약은 통원/입원만 가능
			if (!UwConst.RIDER_MR.equals(riderTypeCd)) {
				escalate(result, UwConst.RESULT_REJECT);
				result.addReason("H0505R5", "실손 상품 비실손 특약 부가 불가 : " + rider.getRiderNm());
			}
		}

		if (riderCnt > 15) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("H0505R9", "특약 가입 개수 초과 (15개)");
		}

		if (riderDeathSum > 0 && insAge >= 55) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0505R8", "55세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 실손 중복가입 확인 (비례보상 - 개인실손 중복 가입 불가) */
		int mrCnt = uwJudgeDAO.selectMrContCnt(vo.getJuminNo());
		if (mrCnt > 0) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H0505P8", "개인실손 기가입 " + mrCnt + "건 - 중복가입 불가");
		}
		/* 3세대 실손 */
		if (!"3".equals(getMrGeneration(vo.getContDt()))) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H0505P9", "청약일 기준 판매 세대 아님 (3세대)");
		}

		// 2022.06.28 이정민 CSR-2022-0282 기존 로직 주석처리 (상품 개정)
		// if (insAge > 65 && sumAssured > 100000000L) {
		//     result.addReason("H0505Z1", "65세 초과 고액 가입 보류");
		//     result.setResultCd(UwConst.RESULT_HOLD);
		// }
		// if ("Y".equals(vo.getSmokeYn())) {
		//     result.addExtraRate(10);
		// }

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * @deprecated 2014.07 룰 개정으로 judgeH0601 로 대체. 사용하지 않음.
	 * (무)누리우리아이보험 (H0601) 심사 (2014 개정 이전 룰 - 미사용)
	 * <pre>
	 * - 상품분류 : 어린이
	 * - 가입나이 : 0 ~ 15세
	 * - 최대가입금액 : 10,000만원
	 * - 판매기간 : 20120301 ~ 99991231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	@Deprecated
	private void judgeH0601_2014(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeH0601_2014";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 0 && insAge <= 15;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H060101", "가입나이 범위 외 (0~15세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		maxSa = 20000000L;
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("H060108", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("H060102", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("H060103", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q06 : 장애 상태 -> 상해 관련 특약 제외
				if ("Q06".equals(discItemCd)) {
					for (NbRiderVO r : riderList) {
						if (UwConst.RIDER_INJURY.equals(r.getRiderTypeCd())) {
							escalate(result, UwConst.RESULT_COND);
							result.addExclusion("X01", "장해부위", 99, r.getRiderCd());
							result.addReason("H060104", "장해 상태 - " + r.getRiderNm() + " 장해부위 부담보");
						}
					}
				}

				// Q08 : 위험 취미 -> 상해 할증
				if ("Q08".equals(discItemCd)) {
					result.addExtraRate(50);
					result.addReason("H060105", "위험 취미 - 상해 할증 50%");
				}

				// Q11 : 임신 -> 출산 관련 입원/수술 부담보
				if ("Q11".equals(discItemCd) && "2".equals(vo.getSexCd())) {
					result.addExclusion("P01", "임신·출산", 1, "");
					result.addReason("H060106", "임신중 - 임신·출산 관련 1년 부담보");
				}

				// 천식(J45) : 입원 이력 있으면 할증
				if (diseaseCd.startsWith("J45")) {
					if (CmmUtil.toInt(disc.getHospitalDays()) > 0) {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(25);
						result.addReason("H060191", "천식 입원 이력 - 할증 25%");
					}
					continue;
				}

				// 갑상선(E00~E07) : 결절/항진증은 갑상선 부담보
				if (diseaseCd.startsWith("E0") && diseaseCd.compareTo("E08") < 0) {
					result.addExclusion("T01", "갑상선", 5, "");
					result.addReason("H060151", "갑상선 질환 - 갑상선 5년 부담보");
					continue;
				}

				// 추간판탈출증(M50~M51) : 척추 부담보
				if (diseaseCd.startsWith("M50") || diseaseCd.startsWith("M51")) {
					int exclYy = "Y".equals(disc.getSurgeryYn()) ? 5 : 3;
					result.addExclusion("S01", "척추(경추/요추)", exclYy, "");
					result.addReason("H060171", "디스크 - 척추 " + exclYy + "년 부담보");
					continue;
				}

				// 허혈성심장질환(I20~I25), 뇌혈관질환(I60~I69)
				if ((diseaseCd.startsWith("I2") && diseaseCd.compareTo("I26") < 0) || diseaseCd.startsWith("I6")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0601C1", "심뇌혈관질환 이력 - 거절");
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 5배 이내
			if (riderSa > sumAssured * 5) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0601R1", rider.getRiderNm() + " 가입금액이 주계약의 5배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 30일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 30) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("H0601R2", "고지 입원일수 30일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}
		}

		if (riderCnt > 12) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("H0601R9", "특약 가입 개수 초과 (12개)");
		}

		if (riderDeathSum > 0 && insAge >= 55) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0601R8", "55세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 어린이 : 친권자 동의 필수 */
		if (CmmUtil.getManAge(vo.getBirthDt(), vo.getContDt()) < 19) {
			result.addRequiredDoc(UwConst.DOC_PARENT, "미성년 피보험자 친권자 동의서");
		}

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * @deprecated 2014.07 룰 개정으로 judgeH0602 로 대체. 사용하지 않음.
	 * (무)누리태아보험 (H0602) 심사 (2014 개정 이전 룰 - 미사용)
	 * <pre>
	 * - 상품분류 : 어린이
	 * - 가입나이 : 0 ~ 0세
	 * - 최대가입금액 : 10,000만원
	 * - 판매기간 : 20130101 ~ 99991231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	@Deprecated
	private void judgeH0602_2014(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeH0602_2014";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 0 && insAge <= 0;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H060201", "가입나이 범위 외 (0~0세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		maxSa = 20000000L;
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("H060208", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("H060202", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("H060203", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q06 : 장애 상태 -> 상해 관련 특약 제외
				if ("Q06".equals(discItemCd)) {
					for (NbRiderVO r : riderList) {
						if (UwConst.RIDER_INJURY.equals(r.getRiderTypeCd())) {
							escalate(result, UwConst.RESULT_COND);
							result.addExclusion("X01", "장해부위", 99, r.getRiderCd());
							result.addReason("H060204", "장해 상태 - " + r.getRiderNm() + " 장해부위 부담보");
						}
					}
				}

				// Q08 : 위험 취미 -> 상해 할증
				if ("Q08".equals(discItemCd)) {
					result.addExtraRate(50);
					result.addReason("H060205", "위험 취미 - 상해 할증 50%");
				}

				// 천식(J45) : 입원 이력 있으면 할증
				if (diseaseCd.startsWith("J45")) {
					if (CmmUtil.toInt(disc.getHospitalDays()) > 0) {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(25);
						result.addReason("H060291", "천식 입원 이력 - 할증 25%");
					}
					continue;
				}

				// 추간판탈출증(M50~M51) : 척추 부담보
				if (diseaseCd.startsWith("M50") || diseaseCd.startsWith("M51")) {
					int exclYy = "Y".equals(disc.getSurgeryYn()) ? 5 : 3;
					result.addExclusion("S01", "척추(경추/요추)", exclYy, "");
					result.addReason("H060271", "디스크 - 척추 " + exclYy + "년 부담보");
					continue;
				}

				// 고지혈증(E78) : 투약 조절중이면 표준체
				if (diseaseCd.startsWith("E78")) {
					result.addReason("H060231", "고지혈증 - 표준체");
					continue;
				}

				// 만성신장병(N18)
				if (diseaseCd.startsWith("N18")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0602D1", "만성신장병 - 거절");
					continue;
				}

				// 우울증/불안장애(F32~F41)
				if (diseaseCd.startsWith("F3") || diseaseCd.startsWith("F41")) {
					if (CmmUtil.toInt(disc.getHospitalDays()) > 0) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H060281", "정신질환 입원 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_QUESTION, "정신질환 추가질문서");
						result.addReason("H060282", "우울증/불안장애 통원치료 - 추가질문서");
					}
					continue;
				}

				// 위궤양/십이지장궤양(K25~K28) : 위·십이지장 부담보
				if (diseaseCd.startsWith("K25") || diseaseCd.startsWith("K26") || diseaseCd.startsWith("K27")) {
					result.addExclusion("G01", "위·십이지장", 1, "");
					result.addReason("H0602A1", "위궤양 - 위·십이지장 1년 부담보");
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 3배 이내
			if (riderSa > sumAssured * 3) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0602R1", rider.getRiderNm() + " 가입금액이 주계약의 3배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 30일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 30) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("H0602R2", "고지 입원일수 30일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}
		}

		if (riderCnt > 15) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("H0602R9", "특약 가입 개수 초과 (15개)");
		}

		if (riderDeathSum > 0 && insAge >= 55) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0602R8", "55세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 태아보험 : 출산예정일 필수, 임신 22주 이내(출산예정일까지 126일 초과)만 가입 */
		if (CmmUtil.isEmpty(vo.getDueBirthDt())) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("H0602PA", "태아보험 출산예정일 누락");
		} else if (CmmUtil.diffDays(vo.getContDt(), vo.getDueBirthDt()) <= 126) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H0602PB", "임신 22주 초과 - 태아 가입 불가");
		}
		result.addRequiredDoc(UwConst.DOC_PARENT, "친권자(모) 동의서");

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * @deprecated 2019.04 룰 개정으로 judgeH0603 로 대체. 사용하지 않음.
	 * (무)누리아이든든보험 (H0603) 심사 (2019 개정 이전 룰 - 미사용)
	 * <pre>
	 * - 상품분류 : 어린이
	 * - 가입나이 : 0 ~ 30세
	 * - 최대가입금액 : 10,000만원
	 * - 판매기간 : 20190101 ~ 99991231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	@Deprecated
	private void judgeH0603_2019(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeH0603_2019";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 0 && insAge <= 30;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H060301", "가입나이 범위 외 (0~30세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 19) {
			maxSa = 20000000L;
		} else if (insAge <= 29) {
			maxSa = 60000000L;
		} else {
			maxSa = 100000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("H060308", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("H060302", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("H060303", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q06 : 장애 상태 -> 상해 관련 특약 제외
				if ("Q06".equals(discItemCd)) {
					for (NbRiderVO r : riderList) {
						if (UwConst.RIDER_INJURY.equals(r.getRiderTypeCd())) {
							escalate(result, UwConst.RESULT_COND);
							result.addExclusion("X01", "장해부위", 99, r.getRiderCd());
							result.addReason("H060304", "장해 상태 - " + r.getRiderNm() + " 장해부위 부담보");
						}
					}
				}

				// Q08 : 위험 취미 -> 상해 할증
				if ("Q08".equals(discItemCd)) {
					result.addExtraRate(50);
					result.addReason("H060305", "위험 취미 - 상해 할증 50%");
				}

				// Q11 : 임신 -> 출산 관련 입원/수술 부담보
				if ("Q11".equals(discItemCd) && "2".equals(vo.getSexCd())) {
					result.addExclusion("P01", "임신·출산", 1, "");
					result.addReason("H060306", "임신중 - 임신·출산 관련 1년 부담보");
				}

				// 천식(J45) : 입원 이력 있으면 할증
				if (diseaseCd.startsWith("J45")) {
					if (CmmUtil.toInt(disc.getHospitalDays()) > 0) {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(25);
						result.addReason("H060391", "천식 입원 이력 - 할증 25%");
					}
					continue;
				}

				// 암(C00~C97), 상피내암(D00~D09) 이력
				if (diseaseCd.startsWith("C") || (diseaseCd.startsWith("D0") && diseaseCd.compareTo("D10") < 0)) {
					int elapsedYy = getElapsedYear(disc.getTreatEndDt(), vo.getContDt());
					if (elapsedYy < 5) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H060361", "암 치료종료 후 5년 미경과 - 거절");
					} else if ("Y".equals(disc.getRecurYn())) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H060362", "암 재발 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_TREAT, "암 완치 확인 진료기록");
						result.addReason("H060363", "암 치료종료 5년 경과 - 진료기록 확인 후 판정");
					}
					continue;
				}

				// 고지혈증(E78) : 투약 조절중이면 표준체
				if (diseaseCd.startsWith("E78")) {
					result.addReason("H060331", "고지혈증 - 표준체");
					continue;
				}

				// 위궤양/십이지장궤양(K25~K28) : 위·십이지장 부담보
				if (diseaseCd.startsWith("K25") || diseaseCd.startsWith("K26") || diseaseCd.startsWith("K27")) {
					result.addExclusion("G01", "위·십이지장", 1, "");
					result.addReason("H0603A1", "위궤양 - 위·십이지장 1년 부담보");
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 2배 이내
			if (riderSa > sumAssured * 2) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0603R1", rider.getRiderNm() + " 가입금액이 주계약의 2배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 20일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 20) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("H0603R2", "고지 입원일수 20일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}
		}

		if (riderCnt > 10) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("H0603R9", "특약 가입 개수 초과 (10개)");
		}

		if (riderDeathSum > 0 && insAge >= 55) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0603R8", "55세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 어린이 : 친권자 동의 필수 */
		if (CmmUtil.getManAge(vo.getBirthDt(), vo.getContDt()) < 19) {
			result.addRequiredDoc(UwConst.DOC_PARENT, "미성년 피보험자 친권자 동의서");
		}

		// 2017.09.10 권혁진 CSR-2017-0390 : 고액 가입 시 건강검진 기준 강화
		if (insAge >= 55 && sumAssured >= 200000000L) {
			result.addRequiredDoc(UwConst.DOC_MEDICAL, "55세 이상 고액 가입 건강검진");
		}

		// 2015.10.03 오지은 CSR-2015-0161 기존 로직 주석처리 (상품 개정)
		// if (insAge > 65 && sumAssured > 100000000L) {
		//     result.addReason("H0603Z1", "65세 초과 고액 가입 보류");
		//     result.setResultCd(UwConst.RESULT_HOLD);
		// }
		// if ("Y".equals(vo.getSmokeYn())) {
		//     result.addExtraRate(10);
		// }

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * @deprecated 2019.04 룰 개정으로 judgeH0604 로 대체. 사용하지 않음.
	 * (무)누리청소년보험 (H0604) 심사 (2019 개정 이전 룰 - 미사용)
	 * <pre>
	 * - 상품분류 : 어린이
	 * - 가입나이 : 10 ~ 19세
	 * - 최대가입금액 : 5,000만원
	 * - 판매기간 : 20150101 ~ 20201231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	@Deprecated
	private void judgeH0604_2019(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeH0604_2019";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 10 && insAge <= 19;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H060401", "가입나이 범위 외 (10~19세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		maxSa = 10000000L;
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("H060408", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("H060402", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("H060403", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q06 : 장애 상태 -> 상해 관련 특약 제외
				if ("Q06".equals(discItemCd)) {
					for (NbRiderVO r : riderList) {
						if (UwConst.RIDER_INJURY.equals(r.getRiderTypeCd())) {
							escalate(result, UwConst.RESULT_COND);
							result.addExclusion("X01", "장해부위", 99, r.getRiderCd());
							result.addReason("H060404", "장해 상태 - " + r.getRiderNm() + " 장해부위 부담보");
						}
					}
				}

				// Q08 : 위험 취미 -> 상해 할증
				if ("Q08".equals(discItemCd)) {
					result.addExtraRate(50);
					result.addReason("H060405", "위험 취미 - 상해 할증 50%");
				}

				// 천식(J45) : 입원 이력 있으면 할증
				if (diseaseCd.startsWith("J45")) {
					if (CmmUtil.toInt(disc.getHospitalDays()) > 0) {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(25);
						result.addReason("H060491", "천식 입원 이력 - 할증 25%");
					}
					continue;
				}

				// 위궤양/십이지장궤양(K25~K28) : 위·십이지장 부담보
				if (diseaseCd.startsWith("K25") || diseaseCd.startsWith("K26") || diseaseCd.startsWith("K27")) {
					result.addExclusion("G01", "위·십이지장", 1, "");
					result.addReason("H0604A1", "위궤양 - 위·십이지장 1년 부담보");
					continue;
				}

				// 고혈압(I10~I15) : 투약 여부, 진단 후 경과기간, 연령에 따라 판정
				if (diseaseCd.startsWith("I1") && diseaseCd.compareTo("I16") < 0) {
					int elapsedYy = getElapsedYear(disc.getDiagDt(), vo.getContDt());
					if ("Y".equals(disc.getMedicineYn())) {
						if (insAge >= 45) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(25);
							result.addReason("H060411", "고혈압 투약중 45세 이상 - 할증 25%");
						} else if (elapsedYy < 3) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(75);
							result.addReason("H060412", "고혈압 진단 3년 미경과 투약중 - 할증 75%");
						} else {
							result.addReason("H060413", "고혈압 투약 조절중 - 표준체 인수");
						}
					} else if (elapsedYy < 1) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_DIAG, "고혈압 최근 진단 - 진단서/혈압측정기록");
						result.addReason("H060414", "고혈압 1년 이내 진단, 무투약 - 보류");
					}
					continue;
				}

				// 허혈성심장질환(I20~I25), 뇌혈관질환(I60~I69)
				if ((diseaseCd.startsWith("I2") && diseaseCd.compareTo("I26") < 0) || diseaseCd.startsWith("I6")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0604C1", "심뇌혈관질환 이력 - 거절");
					continue;
				}

				// 고지혈증(E78) : 투약 조절중이면 표준체
				if (diseaseCd.startsWith("E78")) {
					result.addReason("H060431", "고지혈증 - 표준체");
					continue;
				}

				// 만성신장병(N18)
				if (diseaseCd.startsWith("N18")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0604D1", "만성신장병 - 거절");
					continue;
				}

				// 우울증/불안장애(F32~F41)
				if (diseaseCd.startsWith("F3") || diseaseCd.startsWith("F41")) {
					if (CmmUtil.toInt(disc.getHospitalDays()) > 0) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H060481", "정신질환 입원 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_QUESTION, "정신질환 추가질문서");
						result.addReason("H060482", "우울증/불안장애 통원치료 - 추가질문서");
					}
					continue;
				}

				// 암(C00~C97), 상피내암(D00~D09) 이력
				if (diseaseCd.startsWith("C") || (diseaseCd.startsWith("D0") && diseaseCd.compareTo("D10") < 0)) {
					int elapsedYy = getElapsedYear(disc.getTreatEndDt(), vo.getContDt());
					if (elapsedYy < 5) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H060461", "암 치료종료 후 5년 미경과 - 거절");
					} else if ("Y".equals(disc.getRecurYn())) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H060462", "암 재발 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_TREAT, "암 완치 확인 진료기록");
						result.addReason("H060463", "암 치료종료 5년 경과 - 진료기록 확인 후 판정");
					}
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 2배 이내
			if (riderSa > sumAssured * 2) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0604R1", rider.getRiderNm() + " 가입금액이 주계약의 2배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 30일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 30) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("H0604R2", "고지 입원일수 30일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}
		}

		if (riderCnt > 10) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("H0604R9", "특약 가입 개수 초과 (10개)");
		}

		if (riderDeathSum > 0 && insAge >= 60) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0604R8", "60세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 어린이 : 친권자 동의 필수 */
		if (CmmUtil.getManAge(vo.getBirthDt(), vo.getContDt()) < 19) {
			result.addRequiredDoc(UwConst.DOC_PARENT, "미성년 피보험자 친권자 동의서");
		}

		// 2012.12.02 서준호 CSR-2012-0477 기존 로직 주석처리 (상품 개정)
		// if (insAge > 60 && sumAssured > 100000000L) {
		//     result.addReason("H0604Z1", "60세 초과 고액 가입 보류");
		//     result.setResultCd(UwConst.RESULT_HOLD);
		// }
		// if ("Y".equals(vo.getSmokeYn())) {
		//     result.addExtraRate(10);
		// }

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * @deprecated 2014.07 룰 개정으로 judgeA0701 로 대체. 사용하지 않음.
	 * 누리연금저축보험 (A0701) 심사 (2014 개정 이전 룰 - 미사용)
	 * <pre>
	 * - 상품분류 : 연금
	 * - 가입나이 : 19 ~ 65세
	 * - 최대가입금액 : 50,000만원
	 * - 판매기간 : 20110301 ~ 99991231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	@Deprecated
	private void judgeA0701_2014(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeA0701_2014";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 19 && insAge <= 65;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("A070101", "가입나이 범위 외 (19~65세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 19) {
			maxSa = 100000000L;
		} else if (insAge <= 29) {
			maxSa = 300000000L;
		} else if (insAge <= 39) {
			maxSa = 500000000L;
		} else if (insAge <= 49) {
			maxSa = 500000000L;
		} else if (insAge <= 59) {
			maxSa = 300000000L;
		} else {
			maxSa = 150000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("A070108", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("A070102", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("A070103", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q06 : 장애 상태 -> 상해 관련 특약 제외
				if ("Q06".equals(discItemCd)) {
					for (NbRiderVO r : riderList) {
						if (UwConst.RIDER_INJURY.equals(r.getRiderTypeCd())) {
							escalate(result, UwConst.RESULT_COND);
							result.addExclusion("X01", "장해부위", 99, r.getRiderCd());
							result.addReason("A070104", "장해 상태 - " + r.getRiderNm() + " 장해부위 부담보");
						}
					}
				}

				// 천식(J45) : 입원 이력 있으면 할증
				if (diseaseCd.startsWith("J45")) {
					if (CmmUtil.toInt(disc.getHospitalDays()) > 0) {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(25);
						result.addReason("A070191", "천식 입원 이력 - 할증 25%");
					}
					continue;
				}

				// 간질환(K70~K77) : 간경화(K74)는 거절, 지방간/간염은 경과에 따라 판정
				if (diseaseCd.startsWith("K7") && diseaseCd.compareTo("K78") < 0) {
					if (diseaseCd.startsWith("K74") || diseaseCd.startsWith("K72")) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("A070141", "간경화/간부전 - 거절");
					} else if (diseaseCd.startsWith("K70") && "3".compareTo(CmmUtil.nvl(vo.getDrinkCd(), "0")) <= 0) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("A070142", "알콜성 간질환 + 과음 - 거절");
					} else if (getElapsedYear(disc.getTreatEndDt(), vo.getContDt()) < 3) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_MEDICAL, "간기능 검사(AST/ALT/GGT)");
						result.addReason("A070143", "간질환 치료종료 3년 미경과 - 간기능검사 후 판정");
					}
					continue;
				}

				// 만성신장병(N18)
				if (diseaseCd.startsWith("N18")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("A0701D1", "만성신장병 - 거절");
					continue;
				}

				// 당뇨(E10~E14) : 인슐린 치료 또는 합병증은 거절, 경구약 조절은 할증
				if (diseaseCd.startsWith("E1") && diseaseCd.compareTo("E15") < 0) {
					if (diseaseCd.startsWith("E10")) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("A070121", "제1형 당뇨 - 거절");
					} else if ("Y".equals(disc.getSurgeryYn()) || CmmUtil.toInt(disc.getHospitalDays()) > 7) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("A070122", "당뇨 합병증(입원/수술) - 거절");
					} else if (insAge < 40) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_MEDICAL, "40세 미만 당뇨 - 당화혈색소 검사");
						result.addReason("A070123", "40세 미만 당뇨 - 검진 후 판정");
					} else {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(100);
						result.addReason("A070124", "제2형 당뇨 경구약 조절 - 할증 100%");
					}
					continue;
				}

				// 추간판탈출증(M50~M51) : 척추 부담보
				if (diseaseCd.startsWith("M50") || diseaseCd.startsWith("M51")) {
					int exclYy = "Y".equals(disc.getSurgeryYn()) ? 5 : 3;
					result.addExclusion("S01", "척추(경추/요추)", exclYy, "");
					result.addReason("A070171", "디스크 - 척추 " + exclYy + "년 부담보");
					continue;
				}

				// 고혈압(I10~I15) : 투약 여부, 진단 후 경과기간, 연령에 따라 판정
				if (diseaseCd.startsWith("I1") && diseaseCd.compareTo("I16") < 0) {
					int elapsedYy = getElapsedYear(disc.getDiagDt(), vo.getContDt());
					if ("Y".equals(disc.getMedicineYn())) {
						if (insAge >= 50) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(25);
							result.addReason("A070111", "고혈압 투약중 50세 이상 - 할증 25%");
						} else if (elapsedYy < 1) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(75);
							result.addReason("A070112", "고혈압 진단 1년 미경과 투약중 - 할증 75%");
						} else {
							result.addReason("A070113", "고혈압 투약 조절중 - 표준체 인수");
						}
					} else if (elapsedYy < 1) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_DIAG, "고혈압 최근 진단 - 진단서/혈압측정기록");
						result.addReason("A070114", "고혈압 1년 이내 진단, 무투약 - 보류");
					}
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 3배 이내
			if (riderSa > sumAssured * 3) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("A0701R1", rider.getRiderNm() + " 가입금액이 주계약의 3배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 30일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 30) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("A0701R2", "고지 입원일수 30일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}

			// 연금/저축 상품은 납입면제 외 보장성 특약 부가 불가
			if (!UwConst.RIDER_WAIVER.equals(riderTypeCd) && !UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				escalate(result, UwConst.RESULT_REJECT);
				result.addReason("A0701R4", "연금/저축 상품 보장성 특약 부가 불가 : " + rider.getRiderNm());
			}
		}

		if (riderCnt > 12) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("A0701R9", "특약 가입 개수 초과 (12개)");
		}

		if (riderDeathSum > 0 && insAge >= 55) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("A0701R8", "55세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 연금개시나이 : 45세 이상 80세 이하, 납입완료 후 개시 */
		int annuityAge = CmmUtil.toInt(vo.getAnnuityStartAge());
		if (annuityAge < 45 || annuityAge > 80) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("A0701PC", "연금개시나이 범위 외 (45~80세) : " + annuityAge);
		} else if (annuityAge < insAge + CmmUtil.toInt(vo.getPayTermYy())) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("A0701PD", "연금개시나이가 납입완료 나이보다 빠름");
		}

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * @deprecated 2014.07 룰 개정으로 judgeA0702 로 대체. 사용하지 않음.
	 * 누리즉시연금보험 (A0702) 심사 (2014 개정 이전 룰 - 미사용)
	 * <pre>
	 * - 상품분류 : 연금
	 * - 가입나이 : 45 ~ 80세
	 * - 최대가입금액 : 200,000만원
	 * - 판매기간 : 20130701 ~ 99991231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	@Deprecated
	private void judgeA0702_2014(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeA0702_2014";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 45 && insAge <= 80;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("A070201", "가입나이 범위 외 (45~80세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 49) {
			maxSa = 2000000000L;
		} else if (insAge <= 59) {
			maxSa = 1200000000L;
		} else if (insAge <= 69) {
			maxSa = 600000000L;
		} else {
			maxSa = 300000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("A070208", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("A070202", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("A070203", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q06 : 장애 상태 -> 상해 관련 특약 제외
				if ("Q06".equals(discItemCd)) {
					for (NbRiderVO r : riderList) {
						if (UwConst.RIDER_INJURY.equals(r.getRiderTypeCd())) {
							escalate(result, UwConst.RESULT_COND);
							result.addExclusion("X01", "장해부위", 99, r.getRiderCd());
							result.addReason("A070204", "장해 상태 - " + r.getRiderNm() + " 장해부위 부담보");
						}
					}
				}

				// Q08 : 위험 취미 -> 상해 할증
				if ("Q08".equals(discItemCd)) {
					result.addExtraRate(25);
					result.addReason("A070205", "위험 취미 - 상해 할증 25%");
				}

				// 천식(J45) : 입원 이력 있으면 할증
				if (diseaseCd.startsWith("J45")) {
					if (CmmUtil.toInt(disc.getHospitalDays()) > 0) {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(25);
						result.addReason("A070291", "천식 입원 이력 - 할증 25%");
					}
					continue;
				}

				// 암(C00~C97), 상피내암(D00~D09) 이력
				if (diseaseCd.startsWith("C") || (diseaseCd.startsWith("D0") && diseaseCd.compareTo("D10") < 0)) {
					int elapsedYy = getElapsedYear(disc.getTreatEndDt(), vo.getContDt());
					if (elapsedYy < 10) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("A070261", "암 치료종료 후 10년 미경과 - 거절");
					} else if ("Y".equals(disc.getRecurYn())) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("A070262", "암 재발 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_TREAT, "암 완치 확인 진료기록");
						result.addReason("A070263", "암 치료종료 10년 경과 - 진료기록 확인 후 판정");
					}
					continue;
				}

				// 백내장(H25~H26) : 눈 부담보 (수술 예정이면 보류)
				if (diseaseCd.startsWith("H25") || diseaseCd.startsWith("H26")) {
					if ("Q01".equals(discItemCd)) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addReason("A0702B1", "백내장 수술 예정 - 수술 후 재청약");
					} else {
						result.addExclusion("E01", "눈(수정체)", 1, "");
						result.addReason("A0702B2", "백내장 - 눈 1년 부담보");
					}
					continue;
				}

				// 허혈성심장질환(I20~I25), 뇌혈관질환(I60~I69)
				if ((diseaseCd.startsWith("I2") && diseaseCd.compareTo("I26") < 0) || diseaseCd.startsWith("I6")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("A0702C1", "심뇌혈관질환 이력 - 거절");
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 1배 이내
			if (riderSa > sumAssured * 1) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("A0702R1", rider.getRiderNm() + " 가입금액이 주계약의 1배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 14일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 14) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("A0702R2", "고지 입원일수 14일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}

			// 연금/저축 상품은 납입면제 외 보장성 특약 부가 불가
			if (!UwConst.RIDER_WAIVER.equals(riderTypeCd) && !UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				escalate(result, UwConst.RESULT_REJECT);
				result.addReason("A0702R4", "연금/저축 상품 보장성 특약 부가 불가 : " + rider.getRiderNm());
			}
		}

		if (riderCnt > 10) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("A0702R9", "특약 가입 개수 초과 (10개)");
		}

		if (riderDeathSum > 0 && insAge >= 55) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("A0702R8", "55세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 연금개시나이 : 45세 이상 80세 이하, 납입완료 후 개시 */
		int annuityAge = CmmUtil.toInt(vo.getAnnuityStartAge());
		if (annuityAge < 45 || annuityAge > 80) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("A0702PC", "연금개시나이 범위 외 (45~80세) : " + annuityAge);
		} else if (annuityAge < insAge + CmmUtil.toInt(vo.getPayTermYy())) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("A0702PD", "연금개시나이가 납입완료 나이보다 빠름");
		}

		/* 즉시연금은 일시납만 */
		if (!"00".equals(vo.getPayCycleCd())) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("A0702PE", "즉시연금 일시납 외 불가");
		}

		// 2017.12.04 최동욱 CSR-2017-0286 : 고액 가입 시 건강검진 기준 강화
		if (insAge >= 50 && sumAssured >= 200000000L) {
			result.addRequiredDoc(UwConst.DOC_MEDICAL, "50세 이상 고액 가입 건강검진");
		}

		// 2019.12.21 한승우 CSR-2019-0119 기존 로직 주석처리 (상품 개정)
		// if (insAge > 60 && sumAssured > 100000000L) {
		//     result.addReason("A0702Z1", "60세 초과 고액 가입 보류");
		//     result.setResultCd(UwConst.RESULT_HOLD);
		// }
		// if ("Y".equals(vo.getSmokeYn())) {
		//     result.addExtraRate(10);
		// }

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * @deprecated 2014.07 룰 개정으로 judgeA0703 로 대체. 사용하지 않음.
	 * 누리개인연금보험 (A0703) 심사 (2014 개정 이전 룰 - 미사용)
	 * <pre>
	 * - 상품분류 : 연금
	 * - 가입나이 : 19 ~ 70세
	 * - 최대가입금액 : 100,000만원
	 * - 판매기간 : 20120101 ~ 20221231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	@Deprecated
	private void judgeA0703_2014(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeA0703_2014";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 19 && insAge <= 65;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("A070301", "가입나이 범위 외 (19~65세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 19) {
			maxSa = 200000000L;
		} else if (insAge <= 29) {
			maxSa = 600000000L;
		} else if (insAge <= 39) {
			maxSa = 1000000000L;
		} else if (insAge <= 49) {
			maxSa = 1000000000L;
		} else if (insAge <= 59) {
			maxSa = 600000000L;
		} else if (insAge <= 69) {
			maxSa = 300000000L;
		} else {
			maxSa = 150000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("A070308", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("A070302", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("A070303", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q06 : 장애 상태 -> 상해 관련 특약 제외
				if ("Q06".equals(discItemCd)) {
					for (NbRiderVO r : riderList) {
						if (UwConst.RIDER_INJURY.equals(r.getRiderTypeCd())) {
							escalate(result, UwConst.RESULT_COND);
							result.addExclusion("X01", "장해부위", 99, r.getRiderCd());
							result.addReason("A070304", "장해 상태 - " + r.getRiderNm() + " 장해부위 부담보");
						}
					}
				}

				// Q08 : 위험 취미 -> 상해 할증
				if ("Q08".equals(discItemCd)) {
					result.addExtraRate(50);
					result.addReason("A070305", "위험 취미 - 상해 할증 50%");
				}

				// 간질환(K70~K77) : 간경화(K74)는 거절, 지방간/간염은 경과에 따라 판정
				if (diseaseCd.startsWith("K7") && diseaseCd.compareTo("K78") < 0) {
					if (diseaseCd.startsWith("K74") || diseaseCd.startsWith("K72")) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("A070341", "간경화/간부전 - 거절");
					} else if (diseaseCd.startsWith("K70") && "3".compareTo(CmmUtil.nvl(vo.getDrinkCd(), "0")) <= 0) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("A070342", "알콜성 간질환 + 과음 - 거절");
					} else if (getElapsedYear(disc.getTreatEndDt(), vo.getContDt()) < 3) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_MEDICAL, "간기능 검사(AST/ALT/GGT)");
						result.addReason("A070343", "간질환 치료종료 3년 미경과 - 간기능검사 후 판정");
					}
					continue;
				}

				// 고지혈증(E78) : 투약 조절중이면 표준체
				if (diseaseCd.startsWith("E78")) {
					result.addReason("A070331", "고지혈증 - 표준체");
					continue;
				}

				// 허혈성심장질환(I20~I25), 뇌혈관질환(I60~I69)
				if ((diseaseCd.startsWith("I2") && diseaseCd.compareTo("I26") < 0) || diseaseCd.startsWith("I6")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("A0703C1", "심뇌혈관질환 이력 - 거절");
					continue;
				}

				// 백내장(H25~H26) : 눈 부담보 (수술 예정이면 보류)
				if (diseaseCd.startsWith("H25") || diseaseCd.startsWith("H26")) {
					if ("Q01".equals(discItemCd)) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addReason("A0703B1", "백내장 수술 예정 - 수술 후 재청약");
					} else {
						result.addExclusion("E01", "눈(수정체)", 1, "");
						result.addReason("A0703B2", "백내장 - 눈 1년 부담보");
					}
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 2배 이내
			if (riderSa > sumAssured * 2) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("A0703R1", rider.getRiderNm() + " 가입금액이 주계약의 2배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 20일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 20) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("A0703R2", "고지 입원일수 20일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}

			// 연금/저축 상품은 납입면제 외 보장성 특약 부가 불가
			if (!UwConst.RIDER_WAIVER.equals(riderTypeCd) && !UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				escalate(result, UwConst.RESULT_REJECT);
				result.addReason("A0703R4", "연금/저축 상품 보장성 특약 부가 불가 : " + rider.getRiderNm());
			}
		}

		if (riderCnt > 15) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("A0703R9", "특약 가입 개수 초과 (15개)");
		}

		if (riderDeathSum > 0 && insAge >= 55) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("A0703R8", "55세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 연금개시나이 : 45세 이상 80세 이하, 납입완료 후 개시 */
		int annuityAge = CmmUtil.toInt(vo.getAnnuityStartAge());
		if (annuityAge < 45 || annuityAge > 80) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("A0703PC", "연금개시나이 범위 외 (45~80세) : " + annuityAge);
		} else if (annuityAge < insAge + CmmUtil.toInt(vo.getPayTermYy())) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("A0703PD", "연금개시나이가 납입완료 나이보다 빠름");
		}

		// 2022.07.21 서준호 CSR-2022-0353 : 고액 가입 시 건강검진 기준 강화
		if (insAge >= 45 && sumAssured >= 200000000L) {
			result.addRequiredDoc(UwConst.DOC_MEDICAL, "45세 이상 고액 가입 건강검진");
		}

		// 2017.04.27 황보람 CSR-2017-0084 기존 로직 주석처리 (상품 개정)
		// if (insAge > 60 && sumAssured > 100000000L) {
		//     result.addReason("A0703Z1", "60세 초과 고액 가입 보류");
		//     result.setResultCd(UwConst.RESULT_HOLD);
		// }
		// if ("Y".equals(vo.getSmokeYn())) {
		//     result.addExtraRate(10);
		// }

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * @deprecated 2014.07 룰 개정으로 judgeA0704 로 대체. 사용하지 않음.
	 * 누리세제적격연금보험 (A0704) 심사 (2014 개정 이전 룰 - 미사용)
	 * <pre>
	 * - 상품분류 : 연금
	 * - 가입나이 : 19 ~ 65세
	 * - 최대가입금액 : 50,000만원
	 * - 판매기간 : 20140101 ~ 99991231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	@Deprecated
	private void judgeA0704_2014(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeA0704_2014";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 19 && insAge <= 65;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("A070401", "가입나이 범위 외 (19~65세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 19) {
			maxSa = 100000000L;
		} else if (insAge <= 29) {
			maxSa = 300000000L;
		} else if (insAge <= 39) {
			maxSa = 500000000L;
		} else if (insAge <= 49) {
			maxSa = 500000000L;
		} else if (insAge <= 59) {
			maxSa = 300000000L;
		} else {
			maxSa = 150000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("A070408", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("A070402", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("A070403", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q06 : 장애 상태 -> 상해 관련 특약 제외
				if ("Q06".equals(discItemCd)) {
					for (NbRiderVO r : riderList) {
						if (UwConst.RIDER_INJURY.equals(r.getRiderTypeCd())) {
							escalate(result, UwConst.RESULT_COND);
							result.addExclusion("X01", "장해부위", 99, r.getRiderCd());
							result.addReason("A070404", "장해 상태 - " + r.getRiderNm() + " 장해부위 부담보");
						}
					}
				}

				// Q08 : 위험 취미 -> 상해 할증
				if ("Q08".equals(discItemCd)) {
					result.addExtraRate(25);
					result.addReason("A070405", "위험 취미 - 상해 할증 25%");
				}

				// 당뇨(E10~E14) : 인슐린 치료 또는 합병증은 거절, 경구약 조절은 할증
				if (diseaseCd.startsWith("E1") && diseaseCd.compareTo("E15") < 0) {
					if (diseaseCd.startsWith("E10")) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("A070421", "제1형 당뇨 - 거절");
					} else if ("Y".equals(disc.getSurgeryYn()) || CmmUtil.toInt(disc.getHospitalDays()) > 7) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("A070422", "당뇨 합병증(입원/수술) - 거절");
					} else if (insAge < 45) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_MEDICAL, "45세 미만 당뇨 - 당화혈색소 검사");
						result.addReason("A070423", "45세 미만 당뇨 - 검진 후 판정");
					} else {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(100);
						result.addReason("A070424", "제2형 당뇨 경구약 조절 - 할증 100%");
					}
					continue;
				}

				// 위궤양/십이지장궤양(K25~K28) : 위·십이지장 부담보
				if (diseaseCd.startsWith("K25") || diseaseCd.startsWith("K26") || diseaseCd.startsWith("K27")) {
					result.addExclusion("G01", "위·십이지장", 1, "");
					result.addReason("A0704A1", "위궤양 - 위·십이지장 1년 부담보");
					continue;
				}

				// 천식(J45) : 입원 이력 있으면 할증
				if (diseaseCd.startsWith("J45")) {
					if (CmmUtil.toInt(disc.getHospitalDays()) > 0) {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(25);
						result.addReason("A070491", "천식 입원 이력 - 할증 25%");
					}
					continue;
				}

				// 만성신장병(N18)
				if (diseaseCd.startsWith("N18")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("A0704D1", "만성신장병 - 거절");
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 5배 이내
			if (riderSa > sumAssured * 5) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("A0704R1", rider.getRiderNm() + " 가입금액이 주계약의 5배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 14일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 14) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("A0704R2", "고지 입원일수 14일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}

			// 연금/저축 상품은 납입면제 외 보장성 특약 부가 불가
			if (!UwConst.RIDER_WAIVER.equals(riderTypeCd) && !UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				escalate(result, UwConst.RESULT_REJECT);
				result.addReason("A0704R4", "연금/저축 상품 보장성 특약 부가 불가 : " + rider.getRiderNm());
			}
		}

		if (riderCnt > 10) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("A0704R9", "특약 가입 개수 초과 (10개)");
		}

		if (riderDeathSum > 0 && insAge >= 60) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("A0704R8", "60세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 연금개시나이 : 55세 이상 80세 이하, 납입완료 후 개시 */
		int annuityAge = CmmUtil.toInt(vo.getAnnuityStartAge());
		if (annuityAge < 55 || annuityAge > 80) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("A0704PC", "연금개시나이 범위 외 (55~80세) : " + annuityAge);
		} else if (annuityAge < insAge + CmmUtil.toInt(vo.getPayTermYy())) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("A0704PD", "연금개시나이가 납입완료 나이보다 빠름");
		}

		// 2019.07.26 최동욱 CSR-2019-0832 : 고액 가입 시 건강검진 기준 강화
		if (insAge >= 50 && sumAssured >= 100000000L) {
			result.addRequiredDoc(UwConst.DOC_MEDICAL, "50세 이상 고액 가입 건강검진");
		}

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * @deprecated 2014.07 룰 개정으로 judgeS0801 로 대체. 사용하지 않음.
	 * 누리저축보험 (S0801) 심사 (2014 개정 이전 룰 - 미사용)
	 * <pre>
	 * - 상품분류 : 저축
	 * - 가입나이 : 0 ~ 70세
	 * - 최대가입금액 : 100,000만원
	 * - 판매기간 : 20110301 ~ 99991231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	@Deprecated
	private void judgeS0801_2014(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeS0801_2014";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 0 && insAge <= 70;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("S080101", "가입나이 범위 외 (0~70세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 19) {
			maxSa = 200000000L;
		} else if (insAge <= 29) {
			maxSa = 600000000L;
		} else if (insAge <= 39) {
			maxSa = 1000000000L;
		} else if (insAge <= 49) {
			maxSa = 1000000000L;
		} else if (insAge <= 59) {
			maxSa = 600000000L;
		} else if (insAge <= 69) {
			maxSa = 300000000L;
		} else {
			maxSa = 150000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("S080108", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("S080102", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("S080103", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// 고혈압(I10~I15) : 투약 여부, 진단 후 경과기간, 연령에 따라 판정
				if (diseaseCd.startsWith("I1") && diseaseCd.compareTo("I16") < 0) {
					int elapsedYy = getElapsedYear(disc.getDiagDt(), vo.getContDt());
					if ("Y".equals(disc.getMedicineYn())) {
						if (insAge >= 55) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(50);
							result.addReason("S080111", "고혈압 투약중 55세 이상 - 할증 50%");
						} else if (elapsedYy < 3) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(75);
							result.addReason("S080112", "고혈압 진단 3년 미경과 투약중 - 할증 75%");
						} else {
							result.addReason("S080113", "고혈압 투약 조절중 - 표준체 인수");
						}
					} else if (elapsedYy < 1) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_DIAG, "고혈압 최근 진단 - 진단서/혈압측정기록");
						result.addReason("S080114", "고혈압 1년 이내 진단, 무투약 - 보류");
					}
					continue;
				}

				// 천식(J45) : 입원 이력 있으면 할증
				if (diseaseCd.startsWith("J45")) {
					if (CmmUtil.toInt(disc.getHospitalDays()) > 0) {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(25);
						result.addReason("S080191", "천식 입원 이력 - 할증 25%");
					}
					continue;
				}

				// 위궤양/십이지장궤양(K25~K28) : 위·십이지장 부담보
				if (diseaseCd.startsWith("K25") || diseaseCd.startsWith("K26") || diseaseCd.startsWith("K27")) {
					result.addExclusion("G01", "위·십이지장", 1, "");
					result.addReason("S0801A1", "위궤양 - 위·십이지장 1년 부담보");
					continue;
				}

				// 백내장(H25~H26) : 눈 부담보 (수술 예정이면 보류)
				if (diseaseCd.startsWith("H25") || diseaseCd.startsWith("H26")) {
					if ("Q01".equals(discItemCd)) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addReason("S0801B1", "백내장 수술 예정 - 수술 후 재청약");
					} else {
						result.addExclusion("E01", "눈(수정체)", 1, "");
						result.addReason("S0801B2", "백내장 - 눈 1년 부담보");
					}
					continue;
				}

				// 만성신장병(N18)
				if (diseaseCd.startsWith("N18")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("S0801D1", "만성신장병 - 거절");
					continue;
				}

				// 암(C00~C97), 상피내암(D00~D09) 이력
				if (diseaseCd.startsWith("C") || (diseaseCd.startsWith("D0") && diseaseCd.compareTo("D10") < 0)) {
					int elapsedYy = getElapsedYear(disc.getTreatEndDt(), vo.getContDt());
					if (elapsedYy < 5) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("S080161", "암 치료종료 후 5년 미경과 - 거절");
					} else if ("Y".equals(disc.getRecurYn())) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("S080162", "암 재발 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_TREAT, "암 완치 확인 진료기록");
						result.addReason("S080163", "암 치료종료 5년 경과 - 진료기록 확인 후 판정");
					}
					continue;
				}

				// 추간판탈출증(M50~M51) : 척추 부담보
				if (diseaseCd.startsWith("M50") || diseaseCd.startsWith("M51")) {
					int exclYy = "Y".equals(disc.getSurgeryYn()) ? 5 : 3;
					result.addExclusion("S01", "척추(경추/요추)", exclYy, "");
					result.addReason("S080171", "디스크 - 척추 " + exclYy + "년 부담보");
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 5배 이내
			if (riderSa > sumAssured * 5) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("S0801R1", rider.getRiderNm() + " 가입금액이 주계약의 5배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 14일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 14) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("S0801R2", "고지 입원일수 14일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}

			// 연금/저축 상품은 납입면제 외 보장성 특약 부가 불가
			if (!UwConst.RIDER_WAIVER.equals(riderTypeCd) && !UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				escalate(result, UwConst.RESULT_REJECT);
				result.addReason("S0801R4", "연금/저축 상품 보장성 특약 부가 불가 : " + rider.getRiderNm());
			}
		}

		if (riderCnt > 10) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("S0801R9", "특약 가입 개수 초과 (10개)");
		}

		if (riderDeathSum > 0 && insAge >= 60) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("S0801R8", "60세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		// 2023.08.02 윤태식 CSR-2023-0606 기존 로직 주석처리 (상품 개정)
		// if (insAge > 55 && sumAssured > 100000000L) {
		//     result.addReason("S0801Z1", "55세 초과 고액 가입 보류");
		//     result.setResultCd(UwConst.RESULT_HOLD);
		// }
		// if ("Y".equals(vo.getSmokeYn())) {
		//     result.addExtraRate(10);
		// }

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * @deprecated 2019.04 룰 개정으로 judgeS0802 로 대체. 사용하지 않음.
	 * 누리비과세저축보험 (S0802) 심사 (2019 개정 이전 룰 - 미사용)
	 * <pre>
	 * - 상품분류 : 저축
	 * - 가입나이 : 19 ~ 70세
	 * - 최대가입금액 : 100,000만원
	 * - 판매기간 : 20150101 ~ 20171231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	@Deprecated
	private void judgeS0802_2019(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeS0802_2019";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 19 && insAge <= 70;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("S080201", "가입나이 범위 외 (19~70세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 19) {
			maxSa = 200000000L;
		} else if (insAge <= 29) {
			maxSa = 600000000L;
		} else if (insAge <= 39) {
			maxSa = 1000000000L;
		} else if (insAge <= 49) {
			maxSa = 1000000000L;
		} else if (insAge <= 59) {
			maxSa = 600000000L;
		} else if (insAge <= 69) {
			maxSa = 300000000L;
		} else {
			maxSa = 150000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("S080208", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("S080202", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("S080203", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q06 : 장애 상태 -> 상해 관련 특약 제외
				if ("Q06".equals(discItemCd)) {
					for (NbRiderVO r : riderList) {
						if (UwConst.RIDER_INJURY.equals(r.getRiderTypeCd())) {
							escalate(result, UwConst.RESULT_COND);
							result.addExclusion("X01", "장해부위", 99, r.getRiderCd());
							result.addReason("S080204", "장해 상태 - " + r.getRiderNm() + " 장해부위 부담보");
						}
					}
				}

				// 암(C00~C97), 상피내암(D00~D09) 이력
				if (diseaseCd.startsWith("C") || (diseaseCd.startsWith("D0") && diseaseCd.compareTo("D10") < 0)) {
					int elapsedYy = getElapsedYear(disc.getTreatEndDt(), vo.getContDt());
					if (elapsedYy < 10) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("S080261", "암 치료종료 후 10년 미경과 - 거절");
					} else if ("Y".equals(disc.getRecurYn())) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("S080262", "암 재발 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_TREAT, "암 완치 확인 진료기록");
						result.addReason("S080263", "암 치료종료 10년 경과 - 진료기록 확인 후 판정");
					}
					continue;
				}

				// 천식(J45) : 입원 이력 있으면 할증
				if (diseaseCd.startsWith("J45")) {
					if (CmmUtil.toInt(disc.getHospitalDays()) > 0) {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(25);
						result.addReason("S080291", "천식 입원 이력 - 할증 25%");
					}
					continue;
				}

				// 당뇨(E10~E14) : 인슐린 치료 또는 합병증은 거절, 경구약 조절은 할증
				if (diseaseCd.startsWith("E1") && diseaseCd.compareTo("E15") < 0) {
					if (diseaseCd.startsWith("E10")) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("S080221", "제1형 당뇨 - 거절");
					} else if ("Y".equals(disc.getSurgeryYn()) || CmmUtil.toInt(disc.getHospitalDays()) > 7) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("S080222", "당뇨 합병증(입원/수술) - 거절");
					} else if (insAge < 50) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_MEDICAL, "50세 미만 당뇨 - 당화혈색소 검사");
						result.addReason("S080223", "50세 미만 당뇨 - 검진 후 판정");
					} else {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(50);
						result.addReason("S080224", "제2형 당뇨 경구약 조절 - 할증 50%");
					}
					continue;
				}

				// 우울증/불안장애(F32~F41)
				if (diseaseCd.startsWith("F3") || diseaseCd.startsWith("F41")) {
					if (CmmUtil.toInt(disc.getHospitalDays()) > 0) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("S080281", "정신질환 입원 이력 - 거절");
					} else {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_QUESTION, "정신질환 추가질문서");
						result.addReason("S080282", "우울증/불안장애 통원치료 - 추가질문서");
					}
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 1배 이내
			if (riderSa > sumAssured * 1) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("S0802R1", rider.getRiderNm() + " 가입금액이 주계약의 1배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 20일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 20) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("S0802R2", "고지 입원일수 20일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}

			// 연금/저축 상품은 납입면제 외 보장성 특약 부가 불가
			if (!UwConst.RIDER_WAIVER.equals(riderTypeCd) && !UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				escalate(result, UwConst.RESULT_REJECT);
				result.addReason("S0802R4", "연금/저축 상품 보장성 특약 부가 불가 : " + rider.getRiderNm());
			}
		}

		if (riderCnt > 12) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("S0802R9", "특약 가입 개수 초과 (12개)");
		}

		if (riderDeathSum > 0 && insAge >= 60) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("S0802R8", "60세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		/* 비과세 저축 : 월 150만원 한도 (소득세법 시행령 제25조) */
		if ("01".equals(vo.getPayCycleCd()) && CmmUtil.toLong(vo.getPremium()) > 1500000L) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("S0802PF", "비과세 월납 보험료 150만원 초과");
		}

		// 2022.10.05 조은비 CSR-2022-0511 기존 로직 주석처리 (상품 개정)
		// if (insAge > 60 && sumAssured > 100000000L) {
		//     result.addReason("S0802Z1", "60세 초과 고액 가입 보류");
		//     result.setResultCd(UwConst.RESULT_HOLD);
		// }
		// if ("Y".equals(vo.getSmokeYn())) {
		//     result.addExtraRate(10);
		// }

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * @deprecated 2019.04 룰 개정으로 judgeS0803 로 대체. 사용하지 않음.
	 * 누리목돈마련저축보험 (S0803) 심사 (2019 개정 이전 룰 - 미사용)
	 * <pre>
	 * - 상품분류 : 저축
	 * - 가입나이 : 15 ~ 65세
	 * - 최대가입금액 : 50,000만원
	 * - 판매기간 : 20180101 ~ 99991231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	@Deprecated
	private void judgeS0803_2019(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeS0803_2019";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 15 && insAge <= 65;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("S080301", "가입나이 범위 외 (15~65세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 19) {
			maxSa = 100000000L;
		} else if (insAge <= 29) {
			maxSa = 300000000L;
		} else if (insAge <= 39) {
			maxSa = 500000000L;
		} else if (insAge <= 49) {
			maxSa = 500000000L;
		} else if (insAge <= 59) {
			maxSa = 300000000L;
		} else {
			maxSa = 150000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("S080308", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("S080302", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("S080303", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q06 : 장애 상태 -> 상해 관련 특약 제외
				if ("Q06".equals(discItemCd)) {
					for (NbRiderVO r : riderList) {
						if (UwConst.RIDER_INJURY.equals(r.getRiderTypeCd())) {
							escalate(result, UwConst.RESULT_COND);
							result.addExclusion("X01", "장해부위", 99, r.getRiderCd());
							result.addReason("S080304", "장해 상태 - " + r.getRiderNm() + " 장해부위 부담보");
						}
					}
				}

				// Q08 : 위험 취미 -> 상해 할증
				if ("Q08".equals(discItemCd)) {
					result.addExtraRate(50);
					result.addReason("S080305", "위험 취미 - 상해 할증 50%");
				}

				// 고지혈증(E78) : 투약 조절중이면 표준체
				if (diseaseCd.startsWith("E78")) {
					result.addReason("S080331", "고지혈증 - 표준체");
					continue;
				}

				// 당뇨(E10~E14) : 인슐린 치료 또는 합병증은 거절, 경구약 조절은 할증
				if (diseaseCd.startsWith("E1") && diseaseCd.compareTo("E15") < 0) {
					if (diseaseCd.startsWith("E10")) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("S080321", "제1형 당뇨 - 거절");
					} else if ("Y".equals(disc.getSurgeryYn()) || CmmUtil.toInt(disc.getHospitalDays()) > 7) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("S080322", "당뇨 합병증(입원/수술) - 거절");
					} else if (insAge < 50) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_MEDICAL, "50세 미만 당뇨 - 당화혈색소 검사");
						result.addReason("S080323", "50세 미만 당뇨 - 검진 후 판정");
					} else {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(100);
						result.addReason("S080324", "제2형 당뇨 경구약 조절 - 할증 100%");
					}
					continue;
				}

				// 만성신장병(N18)
				if (diseaseCd.startsWith("N18")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("S0803D1", "만성신장병 - 거절");
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 5배 이내
			if (riderSa > sumAssured * 5) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("S0803R1", rider.getRiderNm() + " 가입금액이 주계약의 5배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 20일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 20) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("S0803R2", "고지 입원일수 20일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}

			// 연금/저축 상품은 납입면제 외 보장성 특약 부가 불가
			if (!UwConst.RIDER_WAIVER.equals(riderTypeCd) && !UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				escalate(result, UwConst.RESULT_REJECT);
				result.addReason("S0803R4", "연금/저축 상품 보장성 특약 부가 불가 : " + rider.getRiderNm());
			}
		}

		if (riderCnt > 12) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("S0803R9", "특약 가입 개수 초과 (12개)");
		}

		if (riderDeathSum > 0 && insAge >= 55) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("S0803R8", "55세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		// 2020.09.03 서준호 CSR-2020-0235 : 고액 가입 시 건강검진 기준 강화
		if (insAge >= 50 && sumAssured >= 200000000L) {
			result.addRequiredDoc(UwConst.DOC_MEDICAL, "50세 이상 고액 가입 건강검진");
		}

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * @deprecated 2019.04 룰 개정으로 judgeH0901 로 대체. 사용하지 않음.
	 * (무)누리치아보험 (H0901) 심사 (2019 개정 이전 룰 - 미사용)
	 * <pre>
	 * - 상품분류 : 기타보장
	 * - 가입나이 : 5 ~ 65세
	 * - 최대가입금액 : 1,000만원
	 * - 판매기간 : 20160701 ~ 99991231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	@Deprecated
	private void judgeH0901_2019(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeH0901_2019";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 5 && insAge <= 65;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H090101", "가입나이 범위 외 (5~65세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 19) {
			maxSa = 10000000L;
		} else if (insAge <= 29) {
			maxSa = 10000000L;
		} else if (insAge <= 39) {
			maxSa = 10000000L;
		} else if (insAge <= 49) {
			maxSa = 10000000L;
		} else if (insAge <= 59) {
			maxSa = 10000000L;
		} else {
			maxSa = 10000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("H090108", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("H090102", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("H090103", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q08 : 위험 취미 -> 상해 할증
				if ("Q08".equals(discItemCd)) {
					result.addExtraRate(25);
					result.addReason("H090105", "위험 취미 - 상해 할증 25%");
				}

				// 치아질환(K02~K08) - 치료중 치아는 부담보
				if (diseaseCd.startsWith("K0") && diseaseCd.compareTo("K09") < 0 && !diseaseCd.startsWith("K00")) {
					result.addExclusion("D01", "치료중 치아", 2, "");
					result.addReason("H0901F1", "치아 치료중 - 해당 치아 2년 부담보");
					continue;
				}

				// 만성신장병(N18)
				if (diseaseCd.startsWith("N18")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0901D1", "만성신장병 - 거절");
					continue;
				}

				// 고혈압(I10~I15) : 투약 여부, 진단 후 경과기간, 연령에 따라 판정
				if (diseaseCd.startsWith("I1") && diseaseCd.compareTo("I16") < 0) {
					int elapsedYy = getElapsedYear(disc.getDiagDt(), vo.getContDt());
					if ("Y".equals(disc.getMedicineYn())) {
						if (insAge >= 45) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(25);
							result.addReason("H090111", "고혈압 투약중 45세 이상 - 할증 25%");
						} else if (elapsedYy < 2) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(50);
							result.addReason("H090112", "고혈압 진단 2년 미경과 투약중 - 할증 50%");
						} else {
							result.addReason("H090113", "고혈압 투약 조절중 - 표준체 인수");
						}
					} else if (elapsedYy < 1) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_DIAG, "고혈압 최근 진단 - 진단서/혈압측정기록");
						result.addReason("H090114", "고혈압 1년 이내 진단, 무투약 - 보류");
					}
					continue;
				}

				// 위궤양/십이지장궤양(K25~K28) : 위·십이지장 부담보
				if (diseaseCd.startsWith("K25") || diseaseCd.startsWith("K26") || diseaseCd.startsWith("K27")) {
					result.addExclusion("G01", "위·십이지장", 1, "");
					result.addReason("H0901A1", "위궤양 - 위·십이지장 1년 부담보");
					continue;
				}

				// 추간판탈출증(M50~M51) : 척추 부담보
				if (diseaseCd.startsWith("M50") || diseaseCd.startsWith("M51")) {
					int exclYy = "Y".equals(disc.getSurgeryYn()) ? 5 : 3;
					result.addExclusion("S01", "척추(경추/요추)", exclYy, "");
					result.addReason("H090171", "디스크 - 척추 " + exclYy + "년 부담보");
					continue;
				}

				// 천식(J45) : 입원 이력 있으면 할증
				if (diseaseCd.startsWith("J45")) {
					if (CmmUtil.toInt(disc.getHospitalDays()) > 0) {
						result.setGradeCd(UwConst.GRADE_SUBSTD);
						result.addExtraRate(25);
						result.addReason("H090191", "천식 입원 이력 - 할증 25%");
					}
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 3배 이내
			if (riderSa > sumAssured * 3) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0901R1", rider.getRiderNm() + " 가입금액이 주계약의 3배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 30일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 30) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("H0901R2", "고지 입원일수 30일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}
		}

		if (riderCnt > 10) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("H0901R9", "특약 가입 개수 초과 (10개)");
		}

		if (riderDeathSum > 0 && insAge >= 55) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0901R8", "55세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		// 2022.07.21 조은비 CSR-2022-0683 : 고액 가입 시 건강검진 기준 강화
		if (insAge >= 50 && sumAssured >= 100000000L) {
			result.addRequiredDoc(UwConst.DOC_MEDICAL, "50세 이상 고액 가입 건강검진");
		}

		// 2020.12.08 장혜린 CSR-2020-0664 기존 로직 주석처리 (상품 개정)
		// if (insAge > 55 && sumAssured > 100000000L) {
		//     result.addReason("H0901Z1", "55세 초과 고액 가입 보류");
		//     result.setResultCd(UwConst.RESULT_HOLD);
		// }
		// if ("Y".equals(vo.getSmokeYn())) {
		//     result.addExtraRate(10);
		// }

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

	/**
	 * @deprecated 2019.04 룰 개정으로 judgeH0902 로 대체. 사용하지 않음.
	 * (무)누리간병보험 (H0902) 심사 (2019 개정 이전 룰 - 미사용)
	 * <pre>
	 * - 상품분류 : 기타보장
	 * - 가입나이 : 30 ~ 75세
	 * - 최대가입금액 : 5,000만원
	 * - 판매기간 : 20170301 ~ 99991231
	 * - 심사구분 : 일반심사
	 * </pre>
	 * @param vo 청약정보 (특약/고지 포함)
	 * @param result 심사결과
	 * @exception Exception
	 */
	@Deprecated
	private void judgeH0902_2019(NbContractVO vo, UwResultVO result) throws Exception {
		String methodNm = "judgeH0902_2019";
		LOGGER.debug(methodNm + " start : " + vo.getContNo());

		int insAge = getInsAge(vo.getBirthDt(), vo.getContDt());
		long sumAssured = CmmUtil.toLong(vo.getSumAssured());
		List<NbRiderVO> riderList = vo.getRiderList();
		List<NbDisclosureVO> discList = vo.getDiscList();

		/* ------------------------------------------------------------
		 * 1. 가입나이 / 가입금액
		 * ------------------------------------------------------------ */
		boolean ageOk = insAge >= 30 && insAge <= 75;
		if (!ageOk) {
			escalate(result, UwConst.RESULT_REJECT);
			result.addReason("H090201", "가입나이 범위 외 (30~75세) : " + insAge);
			return;
		}
		// 연령대별 가입한도 (단위:원)
		long maxSa;
		if (insAge <= 39) {
			maxSa = 50000000L;
		} else if (insAge <= 49) {
			maxSa = 50000000L;
		} else if (insAge <= 59) {
			maxSa = 30000000L;
		} else if (insAge <= 69) {
			maxSa = 10000000L;
		} else {
			maxSa = 10000000L;
		}
		if (sumAssured > maxSa) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addRequiredDoc(UwConst.DOC_INCOME, "연령대별 가입한도 초과");
			result.addReason("H090208", "연령대별 가입한도 초과 : " + CmmUtil.formatMoney(sumAssured) + " > " + CmmUtil.formatMoney(maxSa));
		}

		/* ------------------------------------------------------------
		 * 2. 고지사항 심사
		 * ------------------------------------------------------------ */
		if (discList != null) {
			for (int i = 0; i < discList.size(); i++) {
				NbDisclosureVO disc = discList.get(i);
				if (!"Y".equals(disc.getAnswerYn())) {
					continue;
				}
				String discItemCd = CmmUtil.nvl(disc.getDiscItemCd());
				String diseaseCd = CmmUtil.nvl(disc.getDiseaseCd()).toUpperCase();

				// Q01 : 3개월 이내 추가검사/입원/수술 필요소견 -> 보류
				if ("Q01".equals(discItemCd)) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_DIAG, "3개월 이내 추가검사 소견 - 진단서");
					result.addReason("H090202", "3개월 이내 추가검사 필요소견 - 보류");
				}
				// Q02 : 상시 복용 약물
				if ("Q02".equals(discItemCd) && diseaseCd.length() == 0) {
					escalate(result, UwConst.RESULT_HOLD);
					result.addRequiredDoc(UwConst.DOC_QUESTION, "복용 약물 확인");
					result.addReason("H090203", "상시 복용 약물 (질병코드 미기재) - 보류");
				}

				// Q08 : 위험 취미 -> 상해 할증
				if ("Q08".equals(discItemCd)) {
					result.addExtraRate(50);
					result.addReason("H090205", "위험 취미 - 상해 할증 50%");
				}

				// 간질환(K70~K77) : 간경화(K74)는 거절, 지방간/간염은 경과에 따라 판정
				if (diseaseCd.startsWith("K7") && diseaseCd.compareTo("K78") < 0) {
					if (diseaseCd.startsWith("K74") || diseaseCd.startsWith("K72")) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H090241", "간경화/간부전 - 거절");
					} else if (diseaseCd.startsWith("K70") && "3".compareTo(CmmUtil.nvl(vo.getDrinkCd(), "0")) <= 0) {
						escalate(result, UwConst.RESULT_REJECT);
						result.addReason("H090242", "알콜성 간질환 + 과음 - 거절");
					} else if (getElapsedYear(disc.getTreatEndDt(), vo.getContDt()) < 3) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_MEDICAL, "간기능 검사(AST/ALT/GGT)");
						result.addReason("H090243", "간질환 치료종료 3년 미경과 - 간기능검사 후 판정");
					}
					continue;
				}

				// 고지혈증(E78) : 투약 조절중이면 표준체
				if (diseaseCd.startsWith("E78")) {
					result.addReason("H090231", "고지혈증 - 표준체");
					continue;
				}

				// 만성신장병(N18)
				if (diseaseCd.startsWith("N18")) {
					escalate(result, UwConst.RESULT_REJECT);
					result.addReason("H0902D1", "만성신장병 - 거절");
					continue;
				}

				// 고혈압(I10~I15) : 투약 여부, 진단 후 경과기간, 연령에 따라 판정
				if (diseaseCd.startsWith("I1") && diseaseCd.compareTo("I16") < 0) {
					int elapsedYy = getElapsedYear(disc.getDiagDt(), vo.getContDt());
					if ("Y".equals(disc.getMedicineYn())) {
						if (insAge >= 55) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(50);
							result.addReason("H090211", "고혈압 투약중 55세 이상 - 할증 50%");
						} else if (elapsedYy < 1) {
							result.setGradeCd(UwConst.GRADE_SUBSTD);
							result.addExtraRate(75);
							result.addReason("H090212", "고혈압 진단 1년 미경과 투약중 - 할증 75%");
						} else {
							result.addReason("H090213", "고혈압 투약 조절중 - 표준체 인수");
						}
					} else if (elapsedYy < 1) {
						escalate(result, UwConst.RESULT_HOLD);
						result.addRequiredDoc(UwConst.DOC_DIAG, "고혈압 최근 진단 - 진단서/혈압측정기록");
						result.addReason("H090214", "고혈압 1년 이내 진단, 무투약 - 보류");
					}
					continue;
				}
			}
		}

		/* ------------------------------------------------------------
		 * 3. 특약 심사
		 * ------------------------------------------------------------ */
		long riderDeathSum = 0L;
		int riderCnt = 0;
		for (NbRiderVO rider : riderList) {
			riderCnt++;
			long riderSa = CmmUtil.toLong(rider.getRiderSumAssured());
			String riderTypeCd = CmmUtil.nvl(rider.getRiderTypeCd());


			// 특약 가입금액은 주계약의 5배 이내
			if (riderSa > sumAssured * 5) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0902R1", rider.getRiderNm() + " 가입금액이 주계약의 5배 초과");
			}

			if (UwConst.RIDER_DEATH.equals(riderTypeCd)) {
				riderDeathSum += riderSa;
			}

			// 입원특약 : 고지 입원일수 합계 30일 이상이면 입원특약 부담보
			if (UwConst.RIDER_HOSPITAL.equals(riderTypeCd) && sumHospitalDays(discList) >= 30) {
				escalate(result, UwConst.RESULT_COND);
				result.addExclusion("H01", "입원(고지질병)", 3, rider.getRiderCd());
				result.addReason("H0902R2", "고지 입원일수 30일 이상 - " + rider.getRiderNm() + " 고지질병 부담보");
			}
		}

		if (riderCnt > 10) {
			escalate(result, UwConst.RESULT_HOLD);
			result.addReason("H0902R9", "특약 가입 개수 초과 (10개)");
		}

		if (riderDeathSum > 0 && insAge >= 50) {
			long riderDeathLimit = sumAssured;
			if (riderDeathSum > riderDeathLimit) {
				escalate(result, UwConst.RESULT_HOLD);
				result.addReason("H0902R8", "50세 이상 사망특약 합계가 주계약 초과");
			}
		}

		/* ------------------------------------------------------------
		 * 4. 상품 특이사항
		 * ------------------------------------------------------------ */

		// 2014.04.08 강민호 CSR-2014-0087 기존 로직 주석처리 (상품 개정)
		// if (insAge > 65 && sumAssured > 100000000L) {
		//     result.addReason("H0902Z1", "65세 초과 고액 가입 보류");
		//     result.setResultCd(UwConst.RESULT_HOLD);
		// }
		// if ("Y".equals(vo.getSmokeYn())) {
		//     result.addExtraRate(10);
		// }

		LOGGER.debug(methodNm + " end : " + result.getResultCd() + " / " + result.getGradeCd() + " / " + result.getExtraRate());
	}

}
