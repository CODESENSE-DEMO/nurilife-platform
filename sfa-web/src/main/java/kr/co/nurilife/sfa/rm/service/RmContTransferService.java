package kr.co.nurilife.sfa.rm.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RmContTransferService.java
 * @Description : 계약이관 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.03     오지은         최초생성
 * @ 2019.02.22     오지은         CSR-2019-0801 권한 체크 추가
 * @ 2020.12.12     정수진         CSR-2020-0417 정렬순서 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (오지은)
 * @since 2015.07.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RmContTransferService {

	/**
	 * 계약이관을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RmContTransferVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registRmContTransfer(RmContTransferVO vo) throws Exception;

	/**
	 * 계약이관을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RmContTransferVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyRmContTransfer(RmContTransferVO vo) throws Exception;

	/**
	 * 계약이관을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RmContTransferVO
	 * @return void형
	 * @exception Exception
	 */
	void removeRmContTransfer(RmContTransferVO vo) throws Exception;

	/**
	 * 계약이관을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RmContTransferVO
	 * @return 조회한 계약이관
	 * @exception Exception
	 */
	RmContTransferVO retrieveRmContTransfer(RmContTransferVO vo) throws Exception;

	/**
	 * 계약이관 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약이관 목록
	 * @exception Exception
	 */
	List<?> retrieveRmContTransferList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 계약이관 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약이관 총 갯수
	 * @exception
	 */
	int retrieveRmContTransferListCnt(CmmDefaultVO searchVO);

}
