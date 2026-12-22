package kr.co.nurilife.ccs.qa.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.qa.service.QaRecordingTrgtVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : QaRecordingTrgtDAO.java
 * @Description : 녹취 처리대상에 관한 데이터처리 DAO 클래스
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
@Repository("qaRecordingTrgtDAO")
public class QaRecordingTrgtDAO extends EgovAbstractMapper {

	/**
	 * 녹취 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 QaRecordingTrgtVO
	 * @exception Exception
	 */
	public void insertQaRecordingTrgt(QaRecordingTrgtVO vo) throws Exception {
		insert("qaRecordingTrgtDAO.insertQaRecordingTrgt", vo);
	}

	/**
	 * 녹취 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 QaRecordingTrgtVO
	 * @exception Exception
	 */
	public void updateQaRecordingTrgt(QaRecordingTrgtVO vo) throws Exception {
		update("qaRecordingTrgtDAO.updateQaRecordingTrgt", vo);
	}

	/**
	 * 녹취 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 QaRecordingTrgtVO
	 * @exception Exception
	 */
	public void deleteQaRecordingTrgt(QaRecordingTrgtVO vo) throws Exception {
		delete("qaRecordingTrgtDAO.deleteQaRecordingTrgt", vo);
	}

	/**
	 * 녹취 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 QaRecordingTrgtVO
	 * @return 조회한 녹취 처리대상
	 * @exception Exception
	 */
	public QaRecordingTrgtVO selectQaRecordingTrgt(QaRecordingTrgtVO vo) throws Exception {
		return (QaRecordingTrgtVO) selectOne("qaRecordingTrgtDAO.selectQaRecordingTrgt", vo);
	}

	/**
	 * 녹취 처리대상 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 녹취 처리대상 목록
	 * @exception Exception
	 */
	public List<?> selectQaRecordingTrgtList(CmmDefaultVO searchVO) throws Exception {
		return selectList("qaRecordingTrgtDAO.selectQaRecordingTrgtList", searchVO);
	}

	/**
	 * 녹취 처리대상 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 녹취 처리대상 총 갯수
	 * @exception
	 */
	public int selectQaRecordingTrgtListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("qaRecordingTrgtDAO.selectQaRecordingTrgtListTotCnt", searchVO);
	}

}
