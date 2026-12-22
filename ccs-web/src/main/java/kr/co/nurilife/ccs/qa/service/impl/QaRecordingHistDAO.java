package kr.co.nurilife.ccs.qa.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.qa.service.QaRecordingHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : QaRecordingHistDAO.java
 * @Description : 녹취 변경이력에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.11     정수진         최초생성
 * @ 2020.06.25     신미경         CSR-2020-0682 운영 오류 수정
 * @ 2024.05.08     임재현         CSR-2024-0741 차세대 전환 대응
 *
 * @author 누리생명 콜센터시스템 개발팀 (정수진)
 * @since 2013.09.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("qaRecordingHistDAO")
public class QaRecordingHistDAO extends EgovAbstractMapper {

	/**
	 * 녹취 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 QaRecordingHistVO
	 * @exception Exception
	 */
	public void insertQaRecordingHist(QaRecordingHistVO vo) throws Exception {
		insert("qaRecordingHistDAO.insertQaRecordingHist", vo);
	}

	/**
	 * 녹취 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 QaRecordingHistVO
	 * @exception Exception
	 */
	public void updateQaRecordingHist(QaRecordingHistVO vo) throws Exception {
		update("qaRecordingHistDAO.updateQaRecordingHist", vo);
	}

	/**
	 * 녹취 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 QaRecordingHistVO
	 * @exception Exception
	 */
	public void deleteQaRecordingHist(QaRecordingHistVO vo) throws Exception {
		delete("qaRecordingHistDAO.deleteQaRecordingHist", vo);
	}

	/**
	 * 녹취 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 QaRecordingHistVO
	 * @return 조회한 녹취 변경이력
	 * @exception Exception
	 */
	public QaRecordingHistVO selectQaRecordingHist(QaRecordingHistVO vo) throws Exception {
		return (QaRecordingHistVO) selectOne("qaRecordingHistDAO.selectQaRecordingHist", vo);
	}

	/**
	 * 녹취 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 녹취 변경이력 목록
	 * @exception Exception
	 */
	public List<?> selectQaRecordingHistList(CmmDefaultVO searchVO) throws Exception {
		return selectList("qaRecordingHistDAO.selectQaRecordingHistList", searchVO);
	}

	/**
	 * 녹취 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 녹취 변경이력 총 갯수
	 * @exception
	 */
	public int selectQaRecordingHistListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("qaRecordingHistDAO.selectQaRecordingHistListTotCnt", searchVO);
	}

}
