package kr.co.nurilife.fis.gl.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : GlSlipService.java
 * @Description : 회계전표 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.27     윤태식         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (윤태식)
 * @since 2012.04.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface GlSlipService {

	/**
	 * 회계전표을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlSlipVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertGlSlip(GlSlipVO vo) throws Exception;

	/**
	 * 회계전표을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlSlipVO
	 * @return void형
	 * @exception Exception
	 */
	void updateGlSlip(GlSlipVO vo) throws Exception;

	/**
	 * 회계전표을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlSlipVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteGlSlip(GlSlipVO vo) throws Exception;

	/**
	 * 회계전표을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlSlipVO
	 * @return 조회한 회계전표
	 * @exception Exception
	 */
	GlSlipVO selectGlSlip(GlSlipVO vo) throws Exception;

	/**
	 * 회계전표 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 회계전표 목록
	 * @exception Exception
	 */
	List<?> selectGlSlipList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 회계전표 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 회계전표 총 갯수
	 * @exception
	 */
	int selectGlSlipListTotCnt(CmmDefaultVO searchVO);

}
