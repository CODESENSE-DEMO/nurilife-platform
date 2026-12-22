package kr.co.nurilife.dws.ft.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : FtFactContractHistService.java
 * @Description : 계약팩트 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.02     이정민         최초생성
 * @ 2020.05.04     윤태식         CSR-2020-0077 운영 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (이정민)
 * @since 2017.01.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface FtFactContractHistService {

	/**
	 * 계약팩트 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FtFactContractHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registFtFactContractHist(FtFactContractHistVO vo) throws Exception;

	/**
	 * 계약팩트 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FtFactContractHistVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyFtFactContractHist(FtFactContractHistVO vo) throws Exception;

	/**
	 * 계약팩트 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FtFactContractHistVO
	 * @return void형
	 * @exception Exception
	 */
	void removeFtFactContractHist(FtFactContractHistVO vo) throws Exception;

	/**
	 * 계약팩트 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactContractHistVO
	 * @return 조회한 계약팩트 변경이력
	 * @exception Exception
	 */
	FtFactContractHistVO retrieveFtFactContractHist(FtFactContractHistVO vo) throws Exception;

	/**
	 * 계약팩트 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약팩트 변경이력 목록
	 * @exception Exception
	 */
	List<?> retrieveFtFactContractHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 계약팩트 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약팩트 변경이력 총 갯수
	 * @exception
	 */
	int retrieveFtFactContractHistListCnt(CmmDefaultVO searchVO);

}
