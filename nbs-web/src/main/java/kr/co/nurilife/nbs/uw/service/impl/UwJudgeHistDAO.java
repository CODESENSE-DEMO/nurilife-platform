package kr.co.nurilife.nbs.uw.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.uw.service.UwJudgeHistVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : UwJudgeHistDAO.java
 * @Description : 심사이력에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.18     권혁진         최초생성
 * @ 2022.10.10     이정민         CSR-2022-0055 조회조건 추가
 *
 * @author 누리생명 신계약시스템 구축 TF (권혁진)
 * @since 2011.03.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("uwJudgeHistDAO")
public class UwJudgeHistDAO extends EgovAbstractMapper {

	/**
	 * 심사이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 UwJudgeHistVO
	 * @exception Exception
	 */
	public void insertUwJudgeHist(UwJudgeHistVO vo) throws Exception {
		insert("uwJudgeHistDAO.insertUwJudgeHist", vo);
	}

	/**
	 * 심사이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 UwJudgeHistVO
	 * @exception Exception
	 */
	public void updateUwJudgeHist(UwJudgeHistVO vo) throws Exception {
		update("uwJudgeHistDAO.updateUwJudgeHist", vo);
	}

	/**
	 * 심사이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 UwJudgeHistVO
	 * @exception Exception
	 */
	public void deleteUwJudgeHist(UwJudgeHistVO vo) throws Exception {
		delete("uwJudgeHistDAO.deleteUwJudgeHist", vo);
	}

	/**
	 * 심사이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 UwJudgeHistVO
	 * @return 조회한 심사이력
	 * @exception Exception
	 */
	public UwJudgeHistVO selectUwJudgeHist(UwJudgeHistVO vo) throws Exception {
		return (UwJudgeHistVO) selectOne("uwJudgeHistDAO.selectUwJudgeHist", vo);
	}

	/**
	 * 심사이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 심사이력 목록
	 * @exception Exception
	 */
	public List<?> selectUwJudgeHistList(CmmDefaultVO searchVO) throws Exception {
		return selectList("uwJudgeHistDAO.selectUwJudgeHistList", searchVO);
	}

	/**
	 * 심사이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 심사이력 총 갯수
	 * @exception
	 */
	public int selectUwJudgeHistListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("uwJudgeHistDAO.selectUwJudgeHistListTotCnt", searchVO);
	}

}
