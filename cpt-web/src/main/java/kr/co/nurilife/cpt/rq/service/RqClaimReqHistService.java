package kr.co.nurilife.cpt.rq.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RqClaimReqHistService.java
 * @Description : 보험금청구 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.08     신미경         최초생성
 * @ 2021.01.21     강민호         CSR-2021-0174 정렬순서 변경
 * @ 2023.06.20     조은비         CSR-2023-0588 화면 항목 변경
 *
 * @author 누리생명 고객포털 개발팀 (신미경)
 * @since 2018.03.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RqClaimReqHistService {

	/**
	 * 보험금청구 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RqClaimReqHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registRqClaimReqHist(RqClaimReqHistVO vo) throws Exception;

	/**
	 * 보험금청구 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RqClaimReqHistVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyRqClaimReqHist(RqClaimReqHistVO vo) throws Exception;

	/**
	 * 보험금청구 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RqClaimReqHistVO
	 * @return void형
	 * @exception Exception
	 */
	void removeRqClaimReqHist(RqClaimReqHistVO vo) throws Exception;

	/**
	 * 보험금청구 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqClaimReqHistVO
	 * @return 조회한 보험금청구 변경이력
	 * @exception Exception
	 */
	RqClaimReqHistVO retrieveRqClaimReqHist(RqClaimReqHistVO vo) throws Exception;

	/**
	 * 보험금청구 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험금청구 변경이력 목록
	 * @exception Exception
	 */
	List<?> retrieveRqClaimReqHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 보험금청구 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험금청구 변경이력 총 갯수
	 * @exception
	 */
	int retrieveRqClaimReqHistListCnt(CmmDefaultVO searchVO);

}
