package kr.co.nurilife.ccs.cb.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.common.vo.LoginVO;

/**
 * @Class Name : CbIvrFlowProcService.java
 * @Description : ARS시나리오 처리 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.25     임재현         최초생성
 * @ 2018.04.26     신미경         CSR-2018-0593 페이징 오류 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (임재현)
 * @since 2013.09.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CbIvrFlowProcService {

	/**
	 * 상담원배정 처리한다. (접수/이관 → 배정)
	 * @param ivrFlowNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void allocate(String ivrFlowNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 처리시작 처리한다. (배정 → 처리중)
	 * @param ivrFlowNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void begin(String ivrFlowNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 이관 처리한다. (배정/처리중 → 이관)
	 * @param ivrFlowNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유 (필수)
	 */
	void transfer(String ivrFlowNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 처리완료 처리한다. (처리중 → 처리완료)
	 * @param ivrFlowNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void finish(String ivrFlowNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 종결 처리한다. (처리완료 → 종결)
	 * @param ivrFlowNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void terminate(String ivrFlowNo, LoginVO user, String reasonCn) throws Exception;

	/** 처리 이력 (최근순) */
	List<?> retrieveHistory(String ivrFlowNo) throws Exception;

	/** 결재를 올린다. 결재가 끝나기 전에는 마지막 단계로 넘어갈 수 없다. */
	void requestApproval(String ivrFlowNo, LoginVO user, String opinionCn) throws Exception;

	/** 결재한다. 올린 사람은 결재할 수 없다. */
	void decideApproval(String ivrFlowNo, boolean approved, LoginVO user, String opinionCn) throws Exception;

	/** 상태별 건수/금액 */
	List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한(7일)이 지났는데 끝나지 않은 건 */
	List<CbIvrFlowVO> retrieveOverdue(String stdDt) throws Exception;

	/** 연계파일로 내보낼 건 */
	List<CbIvrFlowVO> retrieveForExport(String stdDt) throws Exception;
}
