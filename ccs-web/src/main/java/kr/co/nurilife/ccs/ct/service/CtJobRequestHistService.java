package kr.co.nurilife.ccs.ct.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CtJobRequestHistService.java
 * @Description : 업무의뢰 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.10     조은비         최초생성
 * @ 2015.02.08     정수진         CSR-2015-0415 조회조건 추가
 * @ 2018.02.03     최동욱         CSR-2018-0019 차세대 전환 대응
 * @ 2023.06.20     이정민         CSR-2023-0135 예외처리 보완
 *
 * @author 누리생명 콜센터시스템 개발팀 (조은비)
 * @since 2013.09.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CtJobRequestHistService {

	/**
	 * 업무의뢰 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtJobRequestHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertCtJobRequestHist(CtJobRequestHistVO vo) throws Exception;

	/**
	 * 업무의뢰 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtJobRequestHistVO
	 * @return void형
	 * @exception Exception
	 */
	void updateCtJobRequestHist(CtJobRequestHistVO vo) throws Exception;

	/**
	 * 업무의뢰 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtJobRequestHistVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteCtJobRequestHist(CtJobRequestHistVO vo) throws Exception;

	/**
	 * 업무의뢰 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtJobRequestHistVO
	 * @return 조회한 업무의뢰 변경이력
	 * @exception Exception
	 */
	CtJobRequestHistVO selectCtJobRequestHist(CtJobRequestHistVO vo) throws Exception;

	/**
	 * 업무의뢰 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 업무의뢰 변경이력 목록
	 * @exception Exception
	 */
	List<?> selectCtJobRequestHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 업무의뢰 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 업무의뢰 변경이력 총 갯수
	 * @exception
	 */
	int selectCtJobRequestHistListTotCnt(CmmDefaultVO searchVO);

}
