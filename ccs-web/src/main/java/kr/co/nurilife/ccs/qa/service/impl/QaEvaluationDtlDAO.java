package kr.co.nurilife.ccs.qa.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.qa.service.QaEvaluationDtlVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : QaEvaluationDtlDAO.java
 * @Description : 상담품질평가 상세에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.06     강민호         최초생성
 * @ 2018.10.08     신미경         CSR-2018-0801 검색조건 기본값 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (강민호)
 * @since 2013.09.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("qaEvaluationDtlDAO")
public class QaEvaluationDtlDAO extends EgovAbstractMapper {

	/**
	 * 상담품질평가 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 QaEvaluationDtlVO
	 * @exception Exception
	 */
	public void insertQaEvaluationDtl(QaEvaluationDtlVO vo) throws Exception {
		insert("qaEvaluationDtlDAO.insertQaEvaluationDtl", vo);
	}

	/**
	 * 상담품질평가 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 QaEvaluationDtlVO
	 * @exception Exception
	 */
	public void updateQaEvaluationDtl(QaEvaluationDtlVO vo) throws Exception {
		update("qaEvaluationDtlDAO.updateQaEvaluationDtl", vo);
	}

	/**
	 * 상담품질평가 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 QaEvaluationDtlVO
	 * @exception Exception
	 */
	public void deleteQaEvaluationDtl(QaEvaluationDtlVO vo) throws Exception {
		delete("qaEvaluationDtlDAO.deleteQaEvaluationDtl", vo);
	}

	/**
	 * 상담품질평가 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 QaEvaluationDtlVO
	 * @return 조회한 상담품질평가 상세
	 * @exception Exception
	 */
	public QaEvaluationDtlVO selectQaEvaluationDtl(QaEvaluationDtlVO vo) throws Exception {
		return (QaEvaluationDtlVO) selectOne("qaEvaluationDtlDAO.selectQaEvaluationDtl", vo);
	}

	/**
	 * 상담품질평가 상세 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담품질평가 상세 목록
	 * @exception Exception
	 */
	public List<?> selectQaEvaluationDtlList(CmmDefaultVO searchVO) throws Exception {
		return selectList("qaEvaluationDtlDAO.selectQaEvaluationDtlList", searchVO);
	}

	/**
	 * 상담품질평가 상세 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담품질평가 상세 총 갯수
	 * @exception
	 */
	public int selectQaEvaluationDtlListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("qaEvaluationDtlDAO.selectQaEvaluationDtlListTotCnt", searchVO);
	}

}
