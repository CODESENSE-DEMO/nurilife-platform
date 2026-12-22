package kr.co.nurilife.ccs.qa.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : QaEvaluationMonClsService.java
 * @Description : 상담품질평가 월마감 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.03     김성훈         최초생성
 * @ 2018.10.22     서준호         CSR-2018-0747 예외처리 보완
 * @ 2020.12.17     권혁진         CSR-2020-0311 화면 항목 변경
 * @ 2022.03.12     이정민         CSR-2022-0510 금감원 지적사항 반영
 * @ 2022.07.06     서준호         CSR-2022-0666 운영 오류 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (김성훈)
 * @since 2013.09.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface QaEvaluationMonClsService {

	/**
	 * 상담품질평가 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 QaEvaluationMonClsVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertQaEvaluationMonCls(QaEvaluationMonClsVO vo) throws Exception;

	/**
	 * 상담품질평가 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 QaEvaluationMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	void updateQaEvaluationMonCls(QaEvaluationMonClsVO vo) throws Exception;

	/**
	 * 상담품질평가 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 QaEvaluationMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteQaEvaluationMonCls(QaEvaluationMonClsVO vo) throws Exception;

	/**
	 * 상담품질평가 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 QaEvaluationMonClsVO
	 * @return 조회한 상담품질평가 월마감
	 * @exception Exception
	 */
	QaEvaluationMonClsVO selectQaEvaluationMonCls(QaEvaluationMonClsVO vo) throws Exception;

	/**
	 * 상담품질평가 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담품질평가 월마감 목록
	 * @exception Exception
	 */
	List<?> selectQaEvaluationMonClsList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 상담품질평가 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담품질평가 월마감 총 갯수
	 * @exception
	 */
	int selectQaEvaluationMonClsListTotCnt(CmmDefaultVO searchVO);

}
