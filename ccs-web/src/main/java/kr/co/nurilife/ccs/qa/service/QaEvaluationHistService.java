package kr.co.nurilife.ccs.qa.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : QaEvaluationHistService.java
 * @Description : 상담품질평가 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.06     강민호         최초생성
 * @ 2014.04.02     황보람         CSR-2014-0691 차세대 전환 대응
 * @ 2020.03.24     이정민         CSR-2020-0105 화면 항목 변경
 * @ 2023.04.02     서준호         CSR-2023-0201 예외처리 보완
 * @ 2023.06.25     임재현         CSR-2023-0014 페이징 오류 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (강민호)
 * @since 2013.09.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface QaEvaluationHistService {

	/**
	 * 상담품질평가 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 QaEvaluationHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertQaEvaluationHist(QaEvaluationHistVO vo) throws Exception;

	/**
	 * 상담품질평가 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 QaEvaluationHistVO
	 * @return void형
	 * @exception Exception
	 */
	void updateQaEvaluationHist(QaEvaluationHistVO vo) throws Exception;

	/**
	 * 상담품질평가 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 QaEvaluationHistVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteQaEvaluationHist(QaEvaluationHistVO vo) throws Exception;

	/**
	 * 상담품질평가 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 QaEvaluationHistVO
	 * @return 조회한 상담품질평가 변경이력
	 * @exception Exception
	 */
	QaEvaluationHistVO selectQaEvaluationHist(QaEvaluationHistVO vo) throws Exception;

	/**
	 * 상담품질평가 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담품질평가 변경이력 목록
	 * @exception Exception
	 */
	List<?> selectQaEvaluationHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 상담품질평가 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담품질평가 변경이력 총 갯수
	 * @exception
	 */
	int selectQaEvaluationHistListTotCnt(CmmDefaultVO searchVO);

}
