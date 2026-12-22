package kr.co.nurilife.sfa.rm.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RmContTransferHistService.java
 * @Description : 계약이관 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.12     황보람         최초생성
 * @ 2021.07.25     이정민         CSR-2021-0892 예외처리 보완
 *
 * @author 누리생명 영업지원시스템 개발팀 (황보람)
 * @since 2015.07.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RmContTransferHistService {

	/**
	 * 계약이관 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RmContTransferHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registRmContTransferHist(RmContTransferHistVO vo) throws Exception;

	/**
	 * 계약이관 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RmContTransferHistVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyRmContTransferHist(RmContTransferHistVO vo) throws Exception;

	/**
	 * 계약이관 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RmContTransferHistVO
	 * @return void형
	 * @exception Exception
	 */
	void removeRmContTransferHist(RmContTransferHistVO vo) throws Exception;

	/**
	 * 계약이관 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RmContTransferHistVO
	 * @return 조회한 계약이관 변경이력
	 * @exception Exception
	 */
	RmContTransferHistVO retrieveRmContTransferHist(RmContTransferHistVO vo) throws Exception;

	/**
	 * 계약이관 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약이관 변경이력 목록
	 * @exception Exception
	 */
	List<?> retrieveRmContTransferHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 계약이관 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약이관 변경이력 총 갯수
	 * @exception
	 */
	int retrieveRmContTransferHistListCnt(CmmDefaultVO searchVO);

}
