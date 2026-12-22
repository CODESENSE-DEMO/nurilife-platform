package kr.co.nurilife.sfa.pf.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : PfAwardAtchService.java
 * @Description : 시상 첨부 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.19     조은비         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (조은비)
 * @since 2015.07.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface PfAwardAtchService {

	/**
	 * 시상 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PfAwardAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registPfAwardAtch(PfAwardAtchVO vo) throws Exception;

	/**
	 * 시상 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PfAwardAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyPfAwardAtch(PfAwardAtchVO vo) throws Exception;

	/**
	 * 시상 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PfAwardAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void removePfAwardAtch(PfAwardAtchVO vo) throws Exception;

	/**
	 * 시상 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfAwardAtchVO
	 * @return 조회한 시상 첨부
	 * @exception Exception
	 */
	PfAwardAtchVO retrievePfAwardAtch(PfAwardAtchVO vo) throws Exception;

	/**
	 * 시상 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 시상 첨부 목록
	 * @exception Exception
	 */
	List<?> retrievePfAwardAtchList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 시상 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 시상 첨부 총 갯수
	 * @exception
	 */
	int retrievePfAwardAtchListCnt(CmmDefaultVO searchVO);

}
