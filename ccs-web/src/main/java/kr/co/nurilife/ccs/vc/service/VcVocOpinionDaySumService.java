package kr.co.nurilife.ccs.vc.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : VcVocOpinionDaySumService.java
 * @Description : 고객의소리 일집계 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.11     황보람         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (황보람)
 * @since 2013.09.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface VcVocOpinionDaySumService {

	/**
	 * 고객의소리 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcVocOpinionDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertVcVocOpinionDaySum(VcVocOpinionDaySumVO vo) throws Exception;

	/**
	 * 고객의소리 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcVocOpinionDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void updateVcVocOpinionDaySum(VcVocOpinionDaySumVO vo) throws Exception;

	/**
	 * 고객의소리 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcVocOpinionDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteVcVocOpinionDaySum(VcVocOpinionDaySumVO vo) throws Exception;

	/**
	 * 고객의소리 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcVocOpinionDaySumVO
	 * @return 조회한 고객의소리 일집계
	 * @exception Exception
	 */
	VcVocOpinionDaySumVO selectVcVocOpinionDaySum(VcVocOpinionDaySumVO vo) throws Exception;

	/**
	 * 고객의소리 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객의소리 일집계 목록
	 * @exception Exception
	 */
	List<?> selectVcVocOpinionDaySumList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 고객의소리 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객의소리 일집계 총 갯수
	 * @exception
	 */
	int selectVcVocOpinionDaySumListTotCnt(CmmDefaultVO searchVO);

}
