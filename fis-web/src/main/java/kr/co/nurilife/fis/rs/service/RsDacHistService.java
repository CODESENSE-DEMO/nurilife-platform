package kr.co.nurilife.fis.rs.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RsDacHistService.java
 * @Description : 이연신계약비 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.12     황보람         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (황보람)
 * @since 2012.04.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RsDacHistService {

	/**
	 * 이연신계약비 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RsDacHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertRsDacHist(RsDacHistVO vo) throws Exception;

	/**
	 * 이연신계약비 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RsDacHistVO
	 * @return void형
	 * @exception Exception
	 */
	void updateRsDacHist(RsDacHistVO vo) throws Exception;

	/**
	 * 이연신계약비 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RsDacHistVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteRsDacHist(RsDacHistVO vo) throws Exception;

	/**
	 * 이연신계약비 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsDacHistVO
	 * @return 조회한 이연신계약비 변경이력
	 * @exception Exception
	 */
	RsDacHistVO selectRsDacHist(RsDacHistVO vo) throws Exception;

	/**
	 * 이연신계약비 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이연신계약비 변경이력 목록
	 * @exception Exception
	 */
	List<?> selectRsDacHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 이연신계약비 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이연신계약비 변경이력 총 갯수
	 * @exception
	 */
	int selectRsDacHistListTotCnt(CmmDefaultVO searchVO);

}
