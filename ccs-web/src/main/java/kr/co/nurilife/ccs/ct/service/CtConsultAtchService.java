package kr.co.nurilife.ccs.ct.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CtConsultAtchService.java
 * @Description : 상담이력 첨부 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.27     권혁진         최초생성
 * @ 2016.12.22     윤태식         CSR-2016-0740 신규 상품 대응
 * @ 2017.07.18     조은비         CSR-2017-0204 페이징 오류 수정
 * @ 2018.05.28     한승우         CSR-2018-0014 컬럼 추가에 따른 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (권혁진)
 * @since 2013.09.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CtConsultAtchService {

	/**
	 * 상담이력 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtConsultAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertCtConsultAtch(CtConsultAtchVO vo) throws Exception;

	/**
	 * 상담이력 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtConsultAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void updateCtConsultAtch(CtConsultAtchVO vo) throws Exception;

	/**
	 * 상담이력 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtConsultAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteCtConsultAtch(CtConsultAtchVO vo) throws Exception;

	/**
	 * 상담이력 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtConsultAtchVO
	 * @return 조회한 상담이력 첨부
	 * @exception Exception
	 */
	CtConsultAtchVO selectCtConsultAtch(CtConsultAtchVO vo) throws Exception;

	/**
	 * 상담이력 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담이력 첨부 목록
	 * @exception Exception
	 */
	List<?> selectCtConsultAtchList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 상담이력 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담이력 첨부 총 갯수
	 * @exception
	 */
	int selectCtConsultAtchListTotCnt(CmmDefaultVO searchVO);

}
