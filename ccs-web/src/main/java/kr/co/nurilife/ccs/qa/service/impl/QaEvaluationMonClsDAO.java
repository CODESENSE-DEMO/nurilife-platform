package kr.co.nurilife.ccs.qa.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.qa.service.QaEvaluationMonClsVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : QaEvaluationMonClsDAO.java
 * @Description : 상담품질평가 월마감에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.14     한승우         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (한승우)
 * @since 2013.09.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("qaEvaluationMonClsDAO")
public class QaEvaluationMonClsDAO extends EgovAbstractMapper {

	/**
	 * 상담품질평가 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 QaEvaluationMonClsVO
	 * @exception Exception
	 */
	public void insertQaEvaluationMonCls(QaEvaluationMonClsVO vo) throws Exception {
		insert("qaEvaluationMonClsDAO.insertQaEvaluationMonCls", vo);
	}

	/**
	 * 상담품질평가 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 QaEvaluationMonClsVO
	 * @exception Exception
	 */
	public void updateQaEvaluationMonCls(QaEvaluationMonClsVO vo) throws Exception {
		update("qaEvaluationMonClsDAO.updateQaEvaluationMonCls", vo);
	}

	/**
	 * 상담품질평가 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 QaEvaluationMonClsVO
	 * @exception Exception
	 */
	public void deleteQaEvaluationMonCls(QaEvaluationMonClsVO vo) throws Exception {
		delete("qaEvaluationMonClsDAO.deleteQaEvaluationMonCls", vo);
	}

	/**
	 * 상담품질평가 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 QaEvaluationMonClsVO
	 * @return 조회한 상담품질평가 월마감
	 * @exception Exception
	 */
	public QaEvaluationMonClsVO selectQaEvaluationMonCls(QaEvaluationMonClsVO vo) throws Exception {
		return (QaEvaluationMonClsVO) selectOne("qaEvaluationMonClsDAO.selectQaEvaluationMonCls", vo);
	}

	/**
	 * 상담품질평가 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담품질평가 월마감 목록
	 * @exception Exception
	 */
	public List<?> selectQaEvaluationMonClsList(CmmDefaultVO searchVO) throws Exception {
		return selectList("qaEvaluationMonClsDAO.selectQaEvaluationMonClsList", searchVO);
	}

	/**
	 * 상담품질평가 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담품질평가 월마감 총 갯수
	 * @exception
	 */
	public int selectQaEvaluationMonClsListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("qaEvaluationMonClsDAO.selectQaEvaluationMonClsListTotCnt", searchVO);
	}

}
