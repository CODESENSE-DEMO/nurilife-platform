package kr.co.nurilife.ccs.qa.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : QaEvaluationDtlService.java
 * @Description : 상담품질평가 상세 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.25     장혜린         최초생성
 * @ 2015.09.01     장혜린         CSR-2015-0432 신규 상품 대응
 * @ 2017.04.28     오지은         CSR-2017-0024 불필요 로그 정리
 * @ 2020.07.15     조은비         CSR-2020-0086 화면 항목 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (장혜린)
 * @since 2013.09.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface QaEvaluationDtlService {

	/**
	 * 상담품질평가 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 QaEvaluationDtlVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertQaEvaluationDtl(QaEvaluationDtlVO vo) throws Exception;

	/**
	 * 상담품질평가 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 QaEvaluationDtlVO
	 * @return void형
	 * @exception Exception
	 */
	void updateQaEvaluationDtl(QaEvaluationDtlVO vo) throws Exception;

	/**
	 * 상담품질평가 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 QaEvaluationDtlVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteQaEvaluationDtl(QaEvaluationDtlVO vo) throws Exception;

	/**
	 * 상담품질평가 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 QaEvaluationDtlVO
	 * @return 조회한 상담품질평가 상세
	 * @exception Exception
	 */
	QaEvaluationDtlVO selectQaEvaluationDtl(QaEvaluationDtlVO vo) throws Exception;

	/**
	 * 상담품질평가 상세 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담품질평가 상세 목록
	 * @exception Exception
	 */
	List<?> selectQaEvaluationDtlList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 상담품질평가 상세 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담품질평가 상세 총 갯수
	 * @exception
	 */
	int selectQaEvaluationDtlListTotCnt(CmmDefaultVO searchVO);

}
