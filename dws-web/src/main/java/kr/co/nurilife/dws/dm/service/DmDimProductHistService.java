package kr.co.nurilife.dws.dm.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : DmDimProductHistService.java
 * @Description : 상품차원 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.14     최동욱         최초생성
 * @ 2024.07.23     임재현         CSR-2024-0644 운영 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (최동욱)
 * @since 2017.01.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface DmDimProductHistService {

	/**
	 * 상품차원 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 DmDimProductHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registDmDimProductHist(DmDimProductHistVO vo) throws Exception;

	/**
	 * 상품차원 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 DmDimProductHistVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyDmDimProductHist(DmDimProductHistVO vo) throws Exception;

	/**
	 * 상품차원 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 DmDimProductHistVO
	 * @return void형
	 * @exception Exception
	 */
	void removeDmDimProductHist(DmDimProductHistVO vo) throws Exception;

	/**
	 * 상품차원 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DmDimProductHistVO
	 * @return 조회한 상품차원 변경이력
	 * @exception Exception
	 */
	DmDimProductHistVO retrieveDmDimProductHist(DmDimProductHistVO vo) throws Exception;

	/**
	 * 상품차원 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상품차원 변경이력 목록
	 * @exception Exception
	 */
	List<?> retrieveDmDimProductHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 상품차원 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상품차원 변경이력 총 갯수
	 * @exception
	 */
	int retrieveDmDimProductHistListCnt(CmmDefaultVO searchVO);

}
