package kr.co.nurilife.fis.gl.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : GlSlipDaySumService.java
 * @Description : 회계전표 일집계 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.11     조은비         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (조은비)
 * @since 2012.04.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface GlSlipDaySumService {

	/**
	 * 회계전표 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlSlipDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertGlSlipDaySum(GlSlipDaySumVO vo) throws Exception;

	/**
	 * 회계전표 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlSlipDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void updateGlSlipDaySum(GlSlipDaySumVO vo) throws Exception;

	/**
	 * 회계전표 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlSlipDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteGlSlipDaySum(GlSlipDaySumVO vo) throws Exception;

	/**
	 * 회계전표 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlSlipDaySumVO
	 * @return 조회한 회계전표 일집계
	 * @exception Exception
	 */
	GlSlipDaySumVO selectGlSlipDaySum(GlSlipDaySumVO vo) throws Exception;

	/**
	 * 회계전표 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 회계전표 일집계 목록
	 * @exception Exception
	 */
	List<?> selectGlSlipDaySumList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 회계전표 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 회계전표 일집계 총 갯수
	 * @exception
	 */
	int selectGlSlipDaySumListTotCnt(CmmDefaultVO searchVO);

}
