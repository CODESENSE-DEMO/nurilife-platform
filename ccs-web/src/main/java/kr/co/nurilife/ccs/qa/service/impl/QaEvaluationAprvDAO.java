package kr.co.nurilife.ccs.qa.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.qa.service.QaEvaluationAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : QaEvaluationAprvDAO.java
 * @Description : 상담품질평가 결재에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.03     윤태식         최초생성
 * @ 2017.07.24     장혜린         CSR-2017-0260 정렬순서 변경
 * @ 2022.06.08     서준호         CSR-2022-0514 신규 상품 대응
 * @ 2023.09.16     오지은         CSR-2023-0315 금감원 지적사항 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (윤태식)
 * @since 2013.09.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("qaEvaluationAprvDAO")
public class QaEvaluationAprvDAO extends EgovAbstractMapper {

	/**
	 * 상담품질평가 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 QaEvaluationAprvVO
	 * @exception Exception
	 */
	public void insertQaEvaluationAprv(QaEvaluationAprvVO vo) throws Exception {
		insert("qaEvaluationAprvDAO.insertQaEvaluationAprv", vo);
	}

	/**
	 * 상담품질평가 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 QaEvaluationAprvVO
	 * @exception Exception
	 */
	public void updateQaEvaluationAprv(QaEvaluationAprvVO vo) throws Exception {
		update("qaEvaluationAprvDAO.updateQaEvaluationAprv", vo);
	}

	/**
	 * 상담품질평가 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 QaEvaluationAprvVO
	 * @exception Exception
	 */
	public void deleteQaEvaluationAprv(QaEvaluationAprvVO vo) throws Exception {
		delete("qaEvaluationAprvDAO.deleteQaEvaluationAprv", vo);
	}

	/**
	 * 상담품질평가 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 QaEvaluationAprvVO
	 * @return 조회한 상담품질평가 결재
	 * @exception Exception
	 */
	public QaEvaluationAprvVO selectQaEvaluationAprv(QaEvaluationAprvVO vo) throws Exception {
		return (QaEvaluationAprvVO) selectOne("qaEvaluationAprvDAO.selectQaEvaluationAprv", vo);
	}

	/**
	 * 상담품질평가 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담품질평가 결재 목록
	 * @exception Exception
	 */
	public List<?> selectQaEvaluationAprvList(CmmDefaultVO searchVO) throws Exception {
		return selectList("qaEvaluationAprvDAO.selectQaEvaluationAprvList", searchVO);
	}

	/**
	 * 상담품질평가 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담품질평가 결재 총 갯수
	 * @exception
	 */
	public int selectQaEvaluationAprvListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("qaEvaluationAprvDAO.selectQaEvaluationAprvListTotCnt", searchVO);
	}

}
