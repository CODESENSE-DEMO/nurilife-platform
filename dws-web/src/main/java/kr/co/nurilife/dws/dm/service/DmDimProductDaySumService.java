package kr.co.nurilife.dws.dm.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : DmDimProductDaySumService.java
 * @Description : 상품차원 일집계 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.13     임재현         최초생성
 * @ 2019.01.26     최동욱         CSR-2019-0487 성능 개선(인덱스 힌트 추가)
 * @ 2019.04.13     최동욱         CSR-2019-0565 예외처리 보완
 * @ 2022.04.15     박지영         CSR-2022-0108 화면 항목 변경
 * @ 2023.09.18     한승우         CSR-2023-0841 운영 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (임재현)
 * @since 2017.01.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface DmDimProductDaySumService {

	/**
	 * 상품차원 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 DmDimProductDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registDmDimProductDaySum(DmDimProductDaySumVO vo) throws Exception;

	/**
	 * 상품차원 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 DmDimProductDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyDmDimProductDaySum(DmDimProductDaySumVO vo) throws Exception;

	/**
	 * 상품차원 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 DmDimProductDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void removeDmDimProductDaySum(DmDimProductDaySumVO vo) throws Exception;

	/**
	 * 상품차원 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DmDimProductDaySumVO
	 * @return 조회한 상품차원 일집계
	 * @exception Exception
	 */
	DmDimProductDaySumVO retrieveDmDimProductDaySum(DmDimProductDaySumVO vo) throws Exception;

	/**
	 * 상품차원 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상품차원 일집계 목록
	 * @exception Exception
	 */
	List<?> retrieveDmDimProductDaySumList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 상품차원 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상품차원 일집계 총 갯수
	 * @exception
	 */
	int retrieveDmDimProductDaySumListCnt(CmmDefaultVO searchVO);

}
