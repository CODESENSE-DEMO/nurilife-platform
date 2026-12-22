package kr.co.nurilife.ccs.cb.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.common.vo.LoginVO;

/**
 * @Class Name : CbOutCallProcService.java
 * @Description : 아웃바운드콜 처리 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.06     정수진         최초생성
 * @ 2021.08.01     한승우         CSR-2021-0164 예외처리 보완
 *
 * @author 누리생명 콜센터시스템 개발팀 (정수진)
 * @since 2013.09.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CbOutCallProcService {

	/**
	 * 상담원배정 처리한다. (접수/이관 → 배정)
	 * @param outCallNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void allocate(String outCallNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 처리시작 처리한다. (배정 → 처리중)
	 * @param outCallNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void begin(String outCallNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 이관 처리한다. (배정/처리중 → 이관)
	 * @param outCallNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유 (필수)
	 */
	void transfer(String outCallNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 처리완료 처리한다. (처리중 → 처리완료)
	 * @param outCallNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void finish(String outCallNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 종결 처리한다. (처리완료 → 종결)
	 * @param outCallNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void terminate(String outCallNo, LoginVO user, String reasonCn) throws Exception;

	/** 처리 이력 (최근순) */
	List<?> retrieveHistory(String outCallNo) throws Exception;

	/** 일집계를 다시 만든다. 같은 일자로 여러 번 돌려도 결과가 같다. @return 집계 행수 */
	int summarizeDaily(String stdDt, String jobRunNo) throws Exception;

	/** 처리대상을 뽑는다. 같은 일자에 이미 처리한 건은 다시 뽑지 않는다. */
	int extractTarget(String extrDt, LoginVO user) throws Exception;

	/** 아직 처리하지 않은 대상 */
	List<CbOutCallTrgtVO> retrieveOpenTarget(String extrDt) throws Exception;

	/** 대상 처리결과 기록 (01 성공, 02 실패) */
	void recordTarget(CbOutCallTrgtVO target, String procResultCd, String reasonCn) throws Exception;

	/** 처리 오류를 남긴다. (배치/연계에서 호출) */
	void recordError(String outCallNo, String errCd, String errCn, LoginVO user) throws Exception;

	/** 상태별 건수/금액 */
	List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한(7일)이 지났는데 끝나지 않은 건 */
	List<CbOutCallVO> retrieveOverdue(String stdDt) throws Exception;

	/** 연계파일로 내보낼 건 */
	List<CbOutCallVO> retrieveForExport(String stdDt) throws Exception;
}
