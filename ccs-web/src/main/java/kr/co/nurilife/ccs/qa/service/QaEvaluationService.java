package kr.co.nurilife.ccs.qa.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : QaEvaluationService.java
 * @Description : 상담품질평가 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.10     김성훈         최초생성
 * @ 2014.03.11     조은비         CSR-2014-0013 신규 상품 대응
 * @ 2014.10.02     오지은         CSR-2014-0644 화면 항목 변경
 * @ 2015.06.09     장혜린         CSR-2015-0064 개인정보 마스킹 적용
 * @ 2021.12.23     서준호         CSR-2021-0028 차세대 전환 대응
 *
 * @author 누리생명 콜센터시스템 개발팀 (김성훈)
 * @since 2013.09.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface QaEvaluationService {

	/**
	 * 상담품질평가을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 QaEvaluationVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertQaEvaluation(QaEvaluationVO vo) throws Exception;

	/**
	 * 상담품질평가을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 QaEvaluationVO
	 * @return void형
	 * @exception Exception
	 */
	void updateQaEvaluation(QaEvaluationVO vo) throws Exception;

	/**
	 * 상담품질평가을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 QaEvaluationVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteQaEvaluation(QaEvaluationVO vo) throws Exception;

	/**
	 * 상담품질평가을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 QaEvaluationVO
	 * @return 조회한 상담품질평가
	 * @exception Exception
	 */
	QaEvaluationVO selectQaEvaluation(QaEvaluationVO vo) throws Exception;

	/**
	 * 상담품질평가 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담품질평가 목록
	 * @exception Exception
	 */
	List<?> selectQaEvaluationList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 상담품질평가 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담품질평가 총 갯수
	 * @exception
	 */
	int selectQaEvaluationListTotCnt(CmmDefaultVO searchVO);

}
