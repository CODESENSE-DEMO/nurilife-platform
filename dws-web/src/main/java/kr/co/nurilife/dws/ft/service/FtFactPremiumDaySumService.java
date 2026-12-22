package kr.co.nurilife.dws.ft.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : FtFactPremiumDaySumService.java
 * @Description : 수입보험료팩트 일집계 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.21     한승우         최초생성
 * @ 2018.08.03     황보람         CSR-2018-0377 검색조건 기본값 변경
 * @ 2019.11.27     권혁진         CSR-2019-0029 화면 항목 변경
 * @ 2021.02.16     이정민         CSR-2021-0804 검색조건 기본값 변경
 * @ 2024.01.14     강민호         CSR-2024-0878 권한 체크 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (한승우)
 * @since 2017.01.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface FtFactPremiumDaySumService {

	/**
	 * 수입보험료팩트 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FtFactPremiumDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registFtFactPremiumDaySum(FtFactPremiumDaySumVO vo) throws Exception;

	/**
	 * 수입보험료팩트 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FtFactPremiumDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyFtFactPremiumDaySum(FtFactPremiumDaySumVO vo) throws Exception;

	/**
	 * 수입보험료팩트 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FtFactPremiumDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void removeFtFactPremiumDaySum(FtFactPremiumDaySumVO vo) throws Exception;

	/**
	 * 수입보험료팩트 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactPremiumDaySumVO
	 * @return 조회한 수입보험료팩트 일집계
	 * @exception Exception
	 */
	FtFactPremiumDaySumVO retrieveFtFactPremiumDaySum(FtFactPremiumDaySumVO vo) throws Exception;

	/**
	 * 수입보험료팩트 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수입보험료팩트 일집계 목록
	 * @exception Exception
	 */
	List<?> retrieveFtFactPremiumDaySumList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 수입보험료팩트 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수입보험료팩트 일집계 총 갯수
	 * @exception
	 */
	int retrieveFtFactPremiumDaySumListCnt(CmmDefaultVO searchVO);

}
