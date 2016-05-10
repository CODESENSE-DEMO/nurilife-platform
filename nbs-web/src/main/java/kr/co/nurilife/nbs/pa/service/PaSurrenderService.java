package kr.co.nurilife.nbs.pa.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : PaSurrenderService.java
 * @Description : 해약 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.15     최동욱         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (최동욱)
 * @since 2016.05.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface PaSurrenderService {

	/**
	 * 해약을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PaSurrenderVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registPaSurrender(PaSurrenderVO vo) throws Exception;

	/**
	 * 해약을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PaSurrenderVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyPaSurrender(PaSurrenderVO vo) throws Exception;

	/**
	 * 해약을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PaSurrenderVO
	 * @return void형
	 * @exception Exception
	 */
	void removePaSurrender(PaSurrenderVO vo) throws Exception;

	/**
	 * 해약을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PaSurrenderVO
	 * @return 조회한 해약
	 * @exception Exception
	 */
	PaSurrenderVO retrievePaSurrender(PaSurrenderVO vo) throws Exception;

	/**
	 * 해약 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해약 목록
	 * @exception Exception
	 */
	List<?> retrievePaSurrenderList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 해약 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해약 총 갯수
	 * @exception
	 */
	int retrievePaSurrenderListCnt(CmmDefaultVO searchVO);

}
