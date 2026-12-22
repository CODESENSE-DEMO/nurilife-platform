package kr.co.nurilife.sfa.rm.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RmContTransferTrgtService.java
 * @Description : 계약이관 처리대상 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.16     이정민         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (이정민)
 * @since 2015.07.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RmContTransferTrgtService {

	/**
	 * 계약이관 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RmContTransferTrgtVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registRmContTransferTrgt(RmContTransferTrgtVO vo) throws Exception;

	/**
	 * 계약이관 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RmContTransferTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyRmContTransferTrgt(RmContTransferTrgtVO vo) throws Exception;

	/**
	 * 계약이관 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RmContTransferTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	void removeRmContTransferTrgt(RmContTransferTrgtVO vo) throws Exception;

	/**
	 * 계약이관 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RmContTransferTrgtVO
	 * @return 조회한 계약이관 처리대상
	 * @exception Exception
	 */
	RmContTransferTrgtVO retrieveRmContTransferTrgt(RmContTransferTrgtVO vo) throws Exception;

	/**
	 * 계약이관 처리대상 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약이관 처리대상 목록
	 * @exception Exception
	 */
	List<?> retrieveRmContTransferTrgtList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 계약이관 처리대상 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약이관 처리대상 총 갯수
	 * @exception
	 */
	int retrieveRmContTransferTrgtListCnt(CmmDefaultVO searchVO);

}
