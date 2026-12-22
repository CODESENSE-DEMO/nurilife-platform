package kr.co.nurilife.ccs.vc.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.vc.service.VcVocOpinionDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : VcVocOpinionDaySumDAO.java
 * @Description : 고객의소리 일집계에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.21     이정민         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (이정민)
 * @since 2013.09.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("vcVocOpinionDaySumDAO")
public class VcVocOpinionDaySumDAO extends EgovAbstractMapper {

	/**
	 * 고객의소리 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcVocOpinionDaySumVO
	 * @exception Exception
	 */
	public void insertVcVocOpinionDaySum(VcVocOpinionDaySumVO vo) throws Exception {
		insert("vcVocOpinionDaySumDAO.insertVcVocOpinionDaySum", vo);
	}

	/**
	 * 고객의소리 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcVocOpinionDaySumVO
	 * @exception Exception
	 */
	public void updateVcVocOpinionDaySum(VcVocOpinionDaySumVO vo) throws Exception {
		update("vcVocOpinionDaySumDAO.updateVcVocOpinionDaySum", vo);
	}

	/**
	 * 고객의소리 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcVocOpinionDaySumVO
	 * @exception Exception
	 */
	public void deleteVcVocOpinionDaySum(VcVocOpinionDaySumVO vo) throws Exception {
		delete("vcVocOpinionDaySumDAO.deleteVcVocOpinionDaySum", vo);
	}

	/**
	 * 고객의소리 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcVocOpinionDaySumVO
	 * @return 조회한 고객의소리 일집계
	 * @exception Exception
	 */
	public VcVocOpinionDaySumVO selectVcVocOpinionDaySum(VcVocOpinionDaySumVO vo) throws Exception {
		return (VcVocOpinionDaySumVO) selectOne("vcVocOpinionDaySumDAO.selectVcVocOpinionDaySum", vo);
	}

	/**
	 * 고객의소리 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객의소리 일집계 목록
	 * @exception Exception
	 */
	public List<?> selectVcVocOpinionDaySumList(CmmDefaultVO searchVO) throws Exception {
		return selectList("vcVocOpinionDaySumDAO.selectVcVocOpinionDaySumList", searchVO);
	}

	/**
	 * 고객의소리 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객의소리 일집계 총 갯수
	 * @exception
	 */
	public int selectVcVocOpinionDaySumListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("vcVocOpinionDaySumDAO.selectVcVocOpinionDaySumListTotCnt", searchVO);
	}

}
