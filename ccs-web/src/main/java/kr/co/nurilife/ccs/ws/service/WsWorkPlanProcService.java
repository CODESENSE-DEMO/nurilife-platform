package kr.co.nurilife.ccs.ws.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.common.vo.LoginVO;

/**
 * @Class Name : WsWorkPlanProcService.java
 * @Description : 근무계획 처리 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.22     최동욱         최초생성
 * @ 2018.11.12     조은비         CSR-2018-0884 불필요 로그 정리
 * @ 2024.12.16     박지영         CSR-2024-0224 정렬순서 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (최동욱)
 * @since 2013.09.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface WsWorkPlanProcService {

	/**
	 * 상담원배정 처리한다. (접수/이관 → 배정)
	 * @param workPlanNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void allocate(String workPlanNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 처리시작 처리한다. (배정 → 처리중)
	 * @param workPlanNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void begin(String workPlanNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 이관 처리한다. (배정/처리중 → 이관)
	 * @param workPlanNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유 (필수)
	 */
	void transfer(String workPlanNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 처리완료 처리한다. (처리중 → 처리완료)
	 * @param workPlanNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void finish(String workPlanNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 종결 처리한다. (처리완료 → 종결)
	 * @param workPlanNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void terminate(String workPlanNo, LoginVO user, String reasonCn) throws Exception;

	/** 처리 이력 (최근순) */
	List<?> retrieveHistory(String workPlanNo) throws Exception;

	/** 결재를 올린다. 결재가 끝나기 전에는 마지막 단계로 넘어갈 수 없다. */
	void requestApproval(String workPlanNo, LoginVO user, String opinionCn) throws Exception;

	/** 결재한다. 올린 사람은 결재할 수 없다. */
	void decideApproval(String workPlanNo, boolean approved, LoginVO user, String opinionCn) throws Exception;

	/** 일집계를 다시 만든다. 같은 일자로 여러 번 돌려도 결과가 같다. @return 집계 행수 */
	int summarizeDaily(String stdDt, String jobRunNo) throws Exception;

	/** 상태별 건수/금액 */
	List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한(7일)이 지났는데 끝나지 않은 건 */
	List<WsWorkPlanVO> retrieveOverdue(String stdDt) throws Exception;

	/** 연계파일로 내보낼 건 */
	List<WsWorkPlanVO> retrieveForExport(String stdDt) throws Exception;
}
