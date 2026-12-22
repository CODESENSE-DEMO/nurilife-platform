package kr.co.nurilife.ccs.cb.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CbOutCallTrgtService.java
 * @Description : 아웃바운드콜 처리대상 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.25     조은비         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (조은비)
 * @since 2013.09.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CbOutCallTrgtService {

	/**
	 * 아웃바운드콜 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CbOutCallTrgtVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertCbOutCallTrgt(CbOutCallTrgtVO vo) throws Exception;

	/**
	 * 아웃바운드콜 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CbOutCallTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	void updateCbOutCallTrgt(CbOutCallTrgtVO vo) throws Exception;

	/**
	 * 아웃바운드콜 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CbOutCallTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteCbOutCallTrgt(CbOutCallTrgtVO vo) throws Exception;

	/**
	 * 아웃바운드콜 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbOutCallTrgtVO
	 * @return 조회한 아웃바운드콜 처리대상
	 * @exception Exception
	 */
	CbOutCallTrgtVO selectCbOutCallTrgt(CbOutCallTrgtVO vo) throws Exception;

	/**
	 * 아웃바운드콜 처리대상 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 아웃바운드콜 처리대상 목록
	 * @exception Exception
	 */
	List<?> selectCbOutCallTrgtList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 아웃바운드콜 처리대상 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 아웃바운드콜 처리대상 총 갯수
	 * @exception
	 */
	int selectCbOutCallTrgtListTotCnt(CmmDefaultVO searchVO);

}
