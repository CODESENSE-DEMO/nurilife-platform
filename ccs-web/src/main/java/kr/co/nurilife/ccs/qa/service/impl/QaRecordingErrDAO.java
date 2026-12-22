package kr.co.nurilife.ccs.qa.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.qa.service.QaRecordingErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : QaRecordingErrDAO.java
 * @Description : 녹취 오류에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.21     박지영         최초생성
 * @ 2015.01.17     김성훈         CSR-2015-0281 컬럼 추가에 따른 수정
 * @ 2023.06.04     신미경         CSR-2023-0833 조회조건 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (박지영)
 * @since 2013.09.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("qaRecordingErrDAO")
public class QaRecordingErrDAO extends EgovAbstractMapper {

	/**
	 * 녹취 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 QaRecordingErrVO
	 * @exception Exception
	 */
	public void insertQaRecordingErr(QaRecordingErrVO vo) throws Exception {
		insert("qaRecordingErrDAO.insertQaRecordingErr", vo);
	}

	/**
	 * 녹취 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 QaRecordingErrVO
	 * @exception Exception
	 */
	public void updateQaRecordingErr(QaRecordingErrVO vo) throws Exception {
		update("qaRecordingErrDAO.updateQaRecordingErr", vo);
	}

	/**
	 * 녹취 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 QaRecordingErrVO
	 * @exception Exception
	 */
	public void deleteQaRecordingErr(QaRecordingErrVO vo) throws Exception {
		delete("qaRecordingErrDAO.deleteQaRecordingErr", vo);
	}

	/**
	 * 녹취 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 QaRecordingErrVO
	 * @return 조회한 녹취 오류
	 * @exception Exception
	 */
	public QaRecordingErrVO selectQaRecordingErr(QaRecordingErrVO vo) throws Exception {
		return (QaRecordingErrVO) selectOne("qaRecordingErrDAO.selectQaRecordingErr", vo);
	}

	/**
	 * 녹취 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 녹취 오류 목록
	 * @exception Exception
	 */
	public List<?> selectQaRecordingErrList(CmmDefaultVO searchVO) throws Exception {
		return selectList("qaRecordingErrDAO.selectQaRecordingErrList", searchVO);
	}

	/**
	 * 녹취 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 녹취 오류 총 갯수
	 * @exception
	 */
	public int selectQaRecordingErrListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("qaRecordingErrDAO.selectQaRecordingErrListTotCnt", searchVO);
	}

}
