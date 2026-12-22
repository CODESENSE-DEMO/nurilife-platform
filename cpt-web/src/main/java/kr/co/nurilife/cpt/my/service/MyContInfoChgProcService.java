package kr.co.nurilife.cpt.my.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.common.vo.LoginVO;

/**
 * @Class Name : MyContInfoChgProcService.java
 * @Description : 계약정보변경 처리 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.05     황보람         최초생성
 * @ 2020.05.13     최동욱         CSR-2020-0387 상품 개정 반영
 *
 * @author 누리생명 고객포털 개발팀 (황보람)
 * @since 2018.03.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface MyContInfoChgProcService {

	/**
	 * 본인확인 처리한다. (신청 → 본인확인)
	 * @param chgReqNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void verify(String chgReqNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 접수 처리한다. (본인확인/보완요청 → 접수)
	 * @param chgReqNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void receive(String chgReqNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 보완요청 처리한다. (접수 → 보완요청)
	 * @param chgReqNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유 (필수)
	 */
	void supplement(String chgReqNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 처리완료 처리한다. (접수 → 처리완료)
	 * @param chgReqNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void complete(String chgReqNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 신청취소 처리한다. (신청/본인확인/접수/보완요청 → 신청취소)
	 * @param chgReqNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유 (필수)
	 */
	void withdraw(String chgReqNo, LoginVO user, String reasonCn) throws Exception;

	/** 처리 이력 (최근순) */
	List<?> retrieveHistory(String chgReqNo) throws Exception;

	/** 계약자명을(를) 정정하고 정정 내역을 남긴다. */
	void correct(String chgReqNo, String aftValue, String reasonCn, LoginVO user) throws Exception;

	/** 상태별 건수/금액 */
	List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한(10일)이 지났는데 끝나지 않은 건 */
	List<MyContInfoChgVO> retrieveOverdue(String stdDt) throws Exception;

	/** 연계파일로 내보낼 건 */
	List<MyContInfoChgVO> retrieveForExport(String stdDt) throws Exception;
}
