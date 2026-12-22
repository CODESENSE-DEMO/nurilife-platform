package kr.co.nurilife.fis.rs.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RsDacCrctService.java
 * @Description : 이연신계약비 정정 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.24     이정민         최초생성
 * @ 2015.09.08     조은비         CSR-2015-0330 상품 개정 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (이정민)
 * @since 2012.04.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RsDacCrctService {

	/**
	 * 이연신계약비 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RsDacCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertRsDacCrct(RsDacCrctVO vo) throws Exception;

	/**
	 * 이연신계약비 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RsDacCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void updateRsDacCrct(RsDacCrctVO vo) throws Exception;

	/**
	 * 이연신계약비 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RsDacCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteRsDacCrct(RsDacCrctVO vo) throws Exception;

	/**
	 * 이연신계약비 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsDacCrctVO
	 * @return 조회한 이연신계약비 정정
	 * @exception Exception
	 */
	RsDacCrctVO selectRsDacCrct(RsDacCrctVO vo) throws Exception;

	/**
	 * 이연신계약비 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이연신계약비 정정 목록
	 * @exception Exception
	 */
	List<?> selectRsDacCrctList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 이연신계약비 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이연신계약비 정정 총 갯수
	 * @exception
	 */
	int selectRsDacCrctListTotCnt(CmmDefaultVO searchVO);

}
