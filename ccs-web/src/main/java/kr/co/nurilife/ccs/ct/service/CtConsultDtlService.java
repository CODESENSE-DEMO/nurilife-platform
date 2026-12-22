package kr.co.nurilife.ccs.ct.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CtConsultDtlService.java
 * @Description : 상담이력 상세 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.05     김성훈         최초생성
 * @ 2016.12.26     한승우         CSR-2016-0033 페이징 오류 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (김성훈)
 * @since 2013.09.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CtConsultDtlService {

	/**
	 * 상담이력 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtConsultDtlVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertCtConsultDtl(CtConsultDtlVO vo) throws Exception;

	/**
	 * 상담이력 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtConsultDtlVO
	 * @return void형
	 * @exception Exception
	 */
	void updateCtConsultDtl(CtConsultDtlVO vo) throws Exception;

	/**
	 * 상담이력 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtConsultDtlVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteCtConsultDtl(CtConsultDtlVO vo) throws Exception;

	/**
	 * 상담이력 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtConsultDtlVO
	 * @return 조회한 상담이력 상세
	 * @exception Exception
	 */
	CtConsultDtlVO selectCtConsultDtl(CtConsultDtlVO vo) throws Exception;

	/**
	 * 상담이력 상세 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담이력 상세 목록
	 * @exception Exception
	 */
	List<?> selectCtConsultDtlList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 상담이력 상세 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담이력 상세 총 갯수
	 * @exception
	 */
	int selectCtConsultDtlListTotCnt(CmmDefaultVO searchVO);

}
