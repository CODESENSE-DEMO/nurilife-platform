package kr.co.nurilife.sfa.cm.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CmPromotionMonClsService.java
 * @Description : 시책 월마감 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.17     윤태식         최초생성
 * @ 2018.10.28     이정민         CSR-2018-0379 정렬순서 변경
 * @ 2018.12.06     박지영         CSR-2018-0658 검색조건 기본값 변경
 * @ 2019.04.03     강민호         CSR-2019-0370 권한 체크 추가
 * @ 2021.11.25     강민호         CSR-2021-0345 운영 오류 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (윤태식)
 * @since 2015.07.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CmPromotionMonClsService {

	/**
	 * 시책 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CmPromotionMonClsVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registCmPromotionMonCls(CmPromotionMonClsVO vo) throws Exception;

	/**
	 * 시책 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CmPromotionMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyCmPromotionMonCls(CmPromotionMonClsVO vo) throws Exception;

	/**
	 * 시책 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CmPromotionMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	void removeCmPromotionMonCls(CmPromotionMonClsVO vo) throws Exception;

	/**
	 * 시책 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmPromotionMonClsVO
	 * @return 조회한 시책 월마감
	 * @exception Exception
	 */
	CmPromotionMonClsVO retrieveCmPromotionMonCls(CmPromotionMonClsVO vo) throws Exception;

	/**
	 * 시책 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 시책 월마감 목록
	 * @exception Exception
	 */
	List<?> retrieveCmPromotionMonClsList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 시책 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 시책 월마감 총 갯수
	 * @exception
	 */
	int retrieveCmPromotionMonClsListCnt(CmmDefaultVO searchVO);

}
