package kr.co.nurilife.ccs.ct.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CtConsultHistService.java
 * @Description : 상담이력 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.27     박지영         최초생성
 * @ 2017.08.13     이정민         CSR-2017-0789 페이징 오류 수정
 * @ 2019.08.11     최동욱         CSR-2019-0790 금감원 지적사항 반영
 * @ 2020.12.24     권혁진         CSR-2020-0378 컬럼 추가에 따른 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (박지영)
 * @since 2013.09.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CtConsultHistService {

	/**
	 * 상담이력 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtConsultHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertCtConsultHist(CtConsultHistVO vo) throws Exception;

	/**
	 * 상담이력 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtConsultHistVO
	 * @return void형
	 * @exception Exception
	 */
	void updateCtConsultHist(CtConsultHistVO vo) throws Exception;

	/**
	 * 상담이력 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtConsultHistVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteCtConsultHist(CtConsultHistVO vo) throws Exception;

	/**
	 * 상담이력 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtConsultHistVO
	 * @return 조회한 상담이력 변경이력
	 * @exception Exception
	 */
	CtConsultHistVO selectCtConsultHist(CtConsultHistVO vo) throws Exception;

	/**
	 * 상담이력 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담이력 변경이력 목록
	 * @exception Exception
	 */
	List<?> selectCtConsultHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 상담이력 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담이력 변경이력 총 갯수
	 * @exception
	 */
	int selectCtConsultHistListTotCnt(CmmDefaultVO searchVO);

}
