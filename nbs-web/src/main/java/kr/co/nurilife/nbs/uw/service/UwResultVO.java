package kr.co.nurilife.nbs.uw.service;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * @Class Name : UwResultVO.java
 * @Description : 심사 결과 VO (DB 테이블 아님, 판정 과정에서 누적)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.02     박지영        최초생성
 * @ 2014.05.19     최동욱        부담보/요청서류 목록 추가
 *
 * @author 누리생명 신계약시스템 구축 TF
 * @since 2011.03.02
 * @version 1.0
 */
public class UwResultVO implements Serializable {

	private static final long serialVersionUID = 3016725487122018833L;

	private String contNo;
	/** 심사결과 (UwConst.RESULT_*) */
	private String resultCd = UwConst.RESULT_NORMAL;
	/** 심사등급 (UwConst.GRADE_*) */
	private String gradeCd = UwConst.GRADE_STD;
	/** 누적 할증률 (%) */
	private int extraRate = 0;
	/** 자동심사 여부 */
	private String autoJudgeYn = "Y";
	/** 심사 사유 [코드, 메시지] */
	private List<String[]> reasons = new ArrayList<String[]>();
	/** 부담보 [부위코드, 부위명, 기간(년), 대상특약] */
	private List<String[]> exclusions = new ArrayList<String[]>();
	/** 요청서류 [서류코드, 사유] */
	private List<String[]> requiredDocs = new ArrayList<String[]>();
	/** 판정 처리 메시지 (화면 표시용) */
	private String message;

	public void addReason(String code, String msg) {
		reasons.add(new String[] { code, msg });
	}

	public void addExclusion(String partCd, String partNm, int years, String riderCd) {
		exclusions.add(new String[] { partCd, partNm, String.valueOf(years), riderCd });
	}

	public void addRequiredDoc(String docCd, String reason) {
		for (String[] d : requiredDocs) {
			if (d[0].equals(docCd)) {
				return;
			}
		}
		requiredDocs.add(new String[] { docCd, reason });
	}

	public void addExtraRate(int rate) {
		this.extraRate += rate;
	}

	public String getReasonText() {
		StringBuilder sb = new StringBuilder();
		for (String[] r : reasons) {
			if (sb.length() > 0) {
				sb.append(" | ");
			}
			sb.append('[').append(r[0]).append("] ").append(r[1]);
		}
		return sb.toString();
	}

	public String getContNo() {
		return contNo;
	}

	public void setContNo(String contNo) {
		this.contNo = contNo;
	}

	public String getResultCd() {
		return resultCd;
	}

	public void setResultCd(String resultCd) {
		this.resultCd = resultCd;
	}

	public String getGradeCd() {
		return gradeCd;
	}

	public void setGradeCd(String gradeCd) {
		this.gradeCd = gradeCd;
	}

	public int getExtraRate() {
		return extraRate;
	}

	public void setExtraRate(int extraRate) {
		this.extraRate = extraRate;
	}

	public String getAutoJudgeYn() {
		return autoJudgeYn;
	}

	public void setAutoJudgeYn(String autoJudgeYn) {
		this.autoJudgeYn = autoJudgeYn;
	}

	public List<String[]> getReasons() {
		return reasons;
	}

	public void setReasons(List<String[]> reasons) {
		this.reasons = reasons;
	}

	public List<String[]> getExclusions() {
		return exclusions;
	}

	public void setExclusions(List<String[]> exclusions) {
		this.exclusions = exclusions;
	}

	public List<String[]> getRequiredDocs() {
		return requiredDocs;
	}

	public void setRequiredDocs(List<String[]> requiredDocs) {
		this.requiredDocs = requiredDocs;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}
}
