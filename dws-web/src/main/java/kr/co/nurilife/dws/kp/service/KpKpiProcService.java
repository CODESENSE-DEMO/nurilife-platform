package kr.co.nurilife.dws.kp.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.common.vo.LoginVO;

/**
 * @Class Name : KpKpiProcService.java
 * @Description : 핵심지표 처리 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.04     박지영         최초생성
 * @ 2023.05.10     조은비         CSR-2023-0199 불필요 로그 정리
 * @ 2023.11.25     윤태식         CSR-2023-0177 금감원 지적사항 반영
 *
 * @author 누리생명 정보계시스템 개발팀 (박지영)
 * @since 2017.01.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface KpKpiProcService {

	/**
	 * 추출 처리한다. (대기/오류 → 추출)
	 * @param kpiNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void extract(String kpiNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 정제 처리한다. (추출 → 정제)
	 * @param kpiNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void cleanse(String kpiNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 적재 처리한다. (정제 → 적재)
	 * @param kpiNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void load(String kpiNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 검증 처리한다. (적재 → 검증완료)
	 * @param kpiNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void verify(String kpiNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 오류처리 처리한다. (대기/추출/정제/적재 → 오류)
	 * @param kpiNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유 (필수)
	 */
	void fail(String kpiNo, LoginVO user, String reasonCn) throws Exception;

	/** 처리 이력 (최근순) */
	List<?> retrieveHistory(String kpiNo) throws Exception;

	/** 결재를 올린다. 결재가 끝나기 전에는 마지막 단계로 넘어갈 수 없다. */
	void requestApproval(String kpiNo, LoginVO user, String opinionCn) throws Exception;

	/** 결재한다. 올린 사람은 결재할 수 없다. */
	void decideApproval(String kpiNo, boolean approved, LoginVO user, String opinionCn) throws Exception;

	/** 월마감. 전월 기말을 기초로 이월하고 확정한다. 이미 마감된 월은 다시 마감할 수 없다. */
	int closeMonth(String closeYm, LoginVO user) throws Exception;

	/** 월마감을 푼다. 다음 월이 마감되어 있으면 풀 수 없다. */
	void reopenMonth(String closeYm, LoginVO user) throws Exception;

	/** 지표명을(를) 정정하고 정정 내역을 남긴다. */
	void correct(String kpiNo, String aftValue, String reasonCn, LoginVO user) throws Exception;

	/** 상태별 건수/금액 */
	List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한(2일)이 지났는데 끝나지 않은 건 */
	List<KpKpiVO> retrieveOverdue(String stdDt) throws Exception;

	/** 연계파일로 내보낼 건 */
	List<KpKpiVO> retrieveForExport(String stdDt) throws Exception;
}
