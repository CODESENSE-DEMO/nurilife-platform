package kr.co.nurilife.dws.ft.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : FtFactContractDaySumService.java
 * @Description : 계약팩트 일집계 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.01     박지영         최초생성
 * @ 2018.01.15     정수진         CSR-2018-0119 개인정보 마스킹 적용
 *
 * @author 누리생명 정보계시스템 개발팀 (박지영)
 * @since 2017.01.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface FtFactContractDaySumService {

	/**
	 * 계약팩트 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FtFactContractDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registFtFactContractDaySum(FtFactContractDaySumVO vo) throws Exception;

	/**
	 * 계약팩트 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FtFactContractDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyFtFactContractDaySum(FtFactContractDaySumVO vo) throws Exception;

	/**
	 * 계약팩트 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FtFactContractDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void removeFtFactContractDaySum(FtFactContractDaySumVO vo) throws Exception;

	/**
	 * 계약팩트 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactContractDaySumVO
	 * @return 조회한 계약팩트 일집계
	 * @exception Exception
	 */
	FtFactContractDaySumVO retrieveFtFactContractDaySum(FtFactContractDaySumVO vo) throws Exception;

	/**
	 * 계약팩트 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약팩트 일집계 목록
	 * @exception Exception
	 */
	List<?> retrieveFtFactContractDaySumList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 계약팩트 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약팩트 일집계 총 갯수
	 * @exception
	 */
	int retrieveFtFactContractDaySumListCnt(CmmDefaultVO searchVO);

}
