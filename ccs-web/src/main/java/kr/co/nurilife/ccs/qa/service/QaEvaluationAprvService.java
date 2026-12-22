package kr.co.nurilife.ccs.qa.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : QaEvaluationAprvService.java
 * @Description : 상담품질평가 결재 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.05     장혜린         최초생성
 * @ 2017.05.10     최동욱         CSR-2017-0062 조회조건 추가
 * @ 2018.10.02     신미경         CSR-2018-0223 페이징 오류 수정
 * @ 2022.08.25     황보람         CSR-2022-0569 페이징 오류 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (장혜린)
 * @since 2013.09.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface QaEvaluationAprvService {

	/**
	 * 상담품질평가 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 QaEvaluationAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertQaEvaluationAprv(QaEvaluationAprvVO vo) throws Exception;

	/**
	 * 상담품질평가 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 QaEvaluationAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void updateQaEvaluationAprv(QaEvaluationAprvVO vo) throws Exception;

	/**
	 * 상담품질평가 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 QaEvaluationAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteQaEvaluationAprv(QaEvaluationAprvVO vo) throws Exception;

	/**
	 * 상담품질평가 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 QaEvaluationAprvVO
	 * @return 조회한 상담품질평가 결재
	 * @exception Exception
	 */
	QaEvaluationAprvVO selectQaEvaluationAprv(QaEvaluationAprvVO vo) throws Exception;

	/**
	 * 상담품질평가 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담품질평가 결재 목록
	 * @exception Exception
	 */
	List<?> selectQaEvaluationAprvList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 상담품질평가 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담품질평가 결재 총 갯수
	 * @exception
	 */
	int selectQaEvaluationAprvListTotCnt(CmmDefaultVO searchVO);

}
