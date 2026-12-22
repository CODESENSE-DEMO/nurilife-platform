package kr.co.nurilife.ccs.qa.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.qa.service.QaEvaluationHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : QaEvaluationHistDAO.java
 * @Description : 상담품질평가 변경이력에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.17     정수진         최초생성
 * @ 2016.12.12     신미경         CSR-2016-0765 운영 오류 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (정수진)
 * @since 2013.09.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("qaEvaluationHistDAO")
public class QaEvaluationHistDAO extends EgovAbstractMapper {

	/**
	 * 상담품질평가 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 QaEvaluationHistVO
	 * @exception Exception
	 */
	public void insertQaEvaluationHist(QaEvaluationHistVO vo) throws Exception {
		insert("qaEvaluationHistDAO.insertQaEvaluationHist", vo);
	}

	/**
	 * 상담품질평가 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 QaEvaluationHistVO
	 * @exception Exception
	 */
	public void updateQaEvaluationHist(QaEvaluationHistVO vo) throws Exception {
		update("qaEvaluationHistDAO.updateQaEvaluationHist", vo);
	}

	/**
	 * 상담품질평가 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 QaEvaluationHistVO
	 * @exception Exception
	 */
	public void deleteQaEvaluationHist(QaEvaluationHistVO vo) throws Exception {
		delete("qaEvaluationHistDAO.deleteQaEvaluationHist", vo);
	}

	/**
	 * 상담품질평가 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 QaEvaluationHistVO
	 * @return 조회한 상담품질평가 변경이력
	 * @exception Exception
	 */
	public QaEvaluationHistVO selectQaEvaluationHist(QaEvaluationHistVO vo) throws Exception {
		return (QaEvaluationHistVO) selectOne("qaEvaluationHistDAO.selectQaEvaluationHist", vo);
	}

	/**
	 * 상담품질평가 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담품질평가 변경이력 목록
	 * @exception Exception
	 */
	public List<?> selectQaEvaluationHistList(CmmDefaultVO searchVO) throws Exception {
		return selectList("qaEvaluationHistDAO.selectQaEvaluationHistList", searchVO);
	}

	/**
	 * 상담품질평가 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담품질평가 변경이력 총 갯수
	 * @exception
	 */
	public int selectQaEvaluationHistListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("qaEvaluationHistDAO.selectQaEvaluationHistListTotCnt", searchVO);
	}

}
