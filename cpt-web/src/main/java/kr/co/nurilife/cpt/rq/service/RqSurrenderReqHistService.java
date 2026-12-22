package kr.co.nurilife.cpt.rq.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RqSurrenderReqHistService.java
 * @Description : 해약신청 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.08     조은비         최초생성
 * @ 2022.01.11     김성훈         CSR-2022-0802 상품 개정 반영
 *
 * @author 누리생명 고객포털 개발팀 (조은비)
 * @since 2018.03.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RqSurrenderReqHistService {

	/**
	 * 해약신청 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RqSurrenderReqHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registRqSurrenderReqHist(RqSurrenderReqHistVO vo) throws Exception;

	/**
	 * 해약신청 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RqSurrenderReqHistVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyRqSurrenderReqHist(RqSurrenderReqHistVO vo) throws Exception;

	/**
	 * 해약신청 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RqSurrenderReqHistVO
	 * @return void형
	 * @exception Exception
	 */
	void removeRqSurrenderReqHist(RqSurrenderReqHistVO vo) throws Exception;

	/**
	 * 해약신청 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqSurrenderReqHistVO
	 * @return 조회한 해약신청 변경이력
	 * @exception Exception
	 */
	RqSurrenderReqHistVO retrieveRqSurrenderReqHist(RqSurrenderReqHistVO vo) throws Exception;

	/**
	 * 해약신청 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해약신청 변경이력 목록
	 * @exception Exception
	 */
	List<?> retrieveRqSurrenderReqHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 해약신청 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해약신청 변경이력 총 갯수
	 * @exception
	 */
	int retrieveRqSurrenderReqHistListCnt(CmmDefaultVO searchVO);

}
