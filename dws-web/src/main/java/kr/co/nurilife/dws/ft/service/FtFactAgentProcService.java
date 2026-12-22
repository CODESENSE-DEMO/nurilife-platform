package kr.co.nurilife.dws.ft.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.common.vo.LoginVO;

/**
 * @Class Name : FtFactAgentProcService.java
 * @Description : 설계사실적팩트 처리 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.19     정수진         최초생성
 * @ 2018.04.01     강민호         CSR-2018-0465 조회조건 추가
 * @ 2020.04.14     김성훈         CSR-2020-0034 조회조건 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (정수진)
 * @since 2017.01.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface FtFactAgentProcService {

	/**
	 * 추출 처리한다. (대기/오류 → 추출)
	 * @param factAgentNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void extract(String factAgentNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 정제 처리한다. (추출 → 정제)
	 * @param factAgentNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void cleanse(String factAgentNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 적재 처리한다. (정제 → 적재)
	 * @param factAgentNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void load(String factAgentNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 검증 처리한다. (적재 → 검증완료)
	 * @param factAgentNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void verify(String factAgentNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 오류처리 처리한다. (대기/추출/정제/적재 → 오류)
	 * @param factAgentNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유 (필수)
	 */
	void fail(String factAgentNo, LoginVO user, String reasonCn) throws Exception;

	/** 처리 이력 (최근순) */
	List<?> retrieveHistory(String factAgentNo) throws Exception;

	/** 일집계를 다시 만든다. 같은 일자로 여러 번 돌려도 결과가 같다. @return 집계 행수 */
	int summarizeDaily(String stdDt, String jobRunNo) throws Exception;

	/** 월마감. 전월 기말을 기초로 이월하고 확정한다. 이미 마감된 월은 다시 마감할 수 없다. */
	int closeMonth(String closeYm, LoginVO user) throws Exception;

	/** 월마감을 푼다. 다음 월이 마감되어 있으면 풀 수 없다. */
	void reopenMonth(String closeYm, LoginVO user) throws Exception;

	/** 월초보험료금액을(를) 정정하고 정정 내역을 남긴다. */
	void correct(String factAgentNo, String aftValue, String reasonCn, LoginVO user) throws Exception;

	/** 상태별 건수/금액 */
	List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한(2일)이 지났는데 끝나지 않은 건 */
	List<FtFactAgentVO> retrieveOverdue(String stdDt) throws Exception;

	/** 연계파일로 내보낼 건 */
	List<FtFactAgentVO> retrieveForExport(String stdDt) throws Exception;
}
