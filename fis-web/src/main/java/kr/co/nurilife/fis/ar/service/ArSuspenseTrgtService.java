package kr.co.nurilife.fis.ar.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : ArSuspenseTrgtService.java
 * @Description : 가수금 처리대상 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.06     이정민         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (이정민)
 * @since 2012.04.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface ArSuspenseTrgtService {

	/**
	 * 가수금 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ArSuspenseTrgtVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertArSuspenseTrgt(ArSuspenseTrgtVO vo) throws Exception;

	/**
	 * 가수금 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ArSuspenseTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	void updateArSuspenseTrgt(ArSuspenseTrgtVO vo) throws Exception;

	/**
	 * 가수금 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ArSuspenseTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteArSuspenseTrgt(ArSuspenseTrgtVO vo) throws Exception;

	/**
	 * 가수금 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ArSuspenseTrgtVO
	 * @return 조회한 가수금 처리대상
	 * @exception Exception
	 */
	ArSuspenseTrgtVO selectArSuspenseTrgt(ArSuspenseTrgtVO vo) throws Exception;

	/**
	 * 가수금 처리대상 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가수금 처리대상 목록
	 * @exception Exception
	 */
	List<?> selectArSuspenseTrgtList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 가수금 처리대상 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가수금 처리대상 총 갯수
	 * @exception
	 */
	int selectArSuspenseTrgtListTotCnt(CmmDefaultVO searchVO);

}
