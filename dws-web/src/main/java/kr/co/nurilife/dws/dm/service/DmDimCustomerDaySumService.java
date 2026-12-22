package kr.co.nurilife.dws.dm.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : DmDimCustomerDaySumService.java
 * @Description : 고객차원 일집계 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.08     임재현         최초생성
 * @ 2018.04.20     조은비         CSR-2018-0459 신규 상품 대응
 * @ 2018.06.23     최동욱         CSR-2018-0359 화면 항목 변경
 * @ 2022.12.11     윤태식         CSR-2022-0523 권한 체크 추가
 * @ 2023.08.12     김성훈         CSR-2023-0659 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 정보계시스템 개발팀 (임재현)
 * @since 2017.01.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface DmDimCustomerDaySumService {

	/**
	 * 고객차원 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 DmDimCustomerDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registDmDimCustomerDaySum(DmDimCustomerDaySumVO vo) throws Exception;

	/**
	 * 고객차원 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 DmDimCustomerDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyDmDimCustomerDaySum(DmDimCustomerDaySumVO vo) throws Exception;

	/**
	 * 고객차원 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 DmDimCustomerDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void removeDmDimCustomerDaySum(DmDimCustomerDaySumVO vo) throws Exception;

	/**
	 * 고객차원 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DmDimCustomerDaySumVO
	 * @return 조회한 고객차원 일집계
	 * @exception Exception
	 */
	DmDimCustomerDaySumVO retrieveDmDimCustomerDaySum(DmDimCustomerDaySumVO vo) throws Exception;

	/**
	 * 고객차원 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객차원 일집계 목록
	 * @exception Exception
	 */
	List<?> retrieveDmDimCustomerDaySumList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 고객차원 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객차원 일집계 총 갯수
	 * @exception
	 */
	int retrieveDmDimCustomerDaySumListCnt(CmmDefaultVO searchVO);

}
