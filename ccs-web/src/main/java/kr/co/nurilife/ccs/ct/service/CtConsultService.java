package kr.co.nurilife.ccs.ct.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CtConsultService.java
 * @Description : 상담이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.11     조은비         최초생성
 * @ 2014.12.16     조은비         CSR-2014-0725 컬럼 추가에 따른 수정
 * @ 2021.04.13     김성훈         CSR-2021-0359 권한 체크 추가
 * @ 2023.11.10     장혜린         CSR-2023-0051 차세대 전환 대응
 *
 * @author 누리생명 콜센터시스템 개발팀 (조은비)
 * @since 2013.09.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CtConsultService {

	/**
	 * 상담이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtConsultVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertCtConsult(CtConsultVO vo) throws Exception;

	/**
	 * 상담이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtConsultVO
	 * @return void형
	 * @exception Exception
	 */
	void updateCtConsult(CtConsultVO vo) throws Exception;

	/**
	 * 상담이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtConsultVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteCtConsult(CtConsultVO vo) throws Exception;

	/**
	 * 상담이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtConsultVO
	 * @return 조회한 상담이력
	 * @exception Exception
	 */
	CtConsultVO selectCtConsult(CtConsultVO vo) throws Exception;

	/**
	 * 상담이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담이력 목록
	 * @exception Exception
	 */
	List<?> selectCtConsultList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 상담이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담이력 총 갯수
	 * @exception
	 */
	int selectCtConsultListTotCnt(CmmDefaultVO searchVO);

}
