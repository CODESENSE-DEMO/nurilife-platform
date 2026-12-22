package kr.co.nurilife.ccs.qa.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.qa.service.QaRecordingAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : QaRecordingAtchDAO.java
 * @Description : 녹취 첨부에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.16     조은비         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (조은비)
 * @since 2013.09.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("qaRecordingAtchDAO")
public class QaRecordingAtchDAO extends EgovAbstractMapper {

	/**
	 * 녹취 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 QaRecordingAtchVO
	 * @exception Exception
	 */
	public void insertQaRecordingAtch(QaRecordingAtchVO vo) throws Exception {
		insert("qaRecordingAtchDAO.insertQaRecordingAtch", vo);
	}

	/**
	 * 녹취 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 QaRecordingAtchVO
	 * @exception Exception
	 */
	public void updateQaRecordingAtch(QaRecordingAtchVO vo) throws Exception {
		update("qaRecordingAtchDAO.updateQaRecordingAtch", vo);
	}

	/**
	 * 녹취 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 QaRecordingAtchVO
	 * @exception Exception
	 */
	public void deleteQaRecordingAtch(QaRecordingAtchVO vo) throws Exception {
		delete("qaRecordingAtchDAO.deleteQaRecordingAtch", vo);
	}

	/**
	 * 녹취 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 QaRecordingAtchVO
	 * @return 조회한 녹취 첨부
	 * @exception Exception
	 */
	public QaRecordingAtchVO selectQaRecordingAtch(QaRecordingAtchVO vo) throws Exception {
		return (QaRecordingAtchVO) selectOne("qaRecordingAtchDAO.selectQaRecordingAtch", vo);
	}

	/**
	 * 녹취 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 녹취 첨부 목록
	 * @exception Exception
	 */
	public List<?> selectQaRecordingAtchList(CmmDefaultVO searchVO) throws Exception {
		return selectList("qaRecordingAtchDAO.selectQaRecordingAtchList", searchVO);
	}

	/**
	 * 녹취 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 녹취 첨부 총 갯수
	 * @exception
	 */
	public int selectQaRecordingAtchListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("qaRecordingAtchDAO.selectQaRecordingAtchListTotCnt", searchVO);
	}

}
