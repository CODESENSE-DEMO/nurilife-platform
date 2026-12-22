package kr.co.nurilife.dws.st.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : StEtlJobDaySumService.java
 * @Description : 적재작업 일집계 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.07     박지영         최초생성
 * @ 2021.11.12     권혁진         CSR-2021-0391 운영 오류 수정
 * @ 2022.08.18     임재현         CSR-2022-0383 조회조건 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (박지영)
 * @since 2017.01.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface StEtlJobDaySumService {

	/**
	 * 적재작업 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 StEtlJobDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registStEtlJobDaySum(StEtlJobDaySumVO vo) throws Exception;

	/**
	 * 적재작업 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 StEtlJobDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyStEtlJobDaySum(StEtlJobDaySumVO vo) throws Exception;

	/**
	 * 적재작업 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 StEtlJobDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void removeStEtlJobDaySum(StEtlJobDaySumVO vo) throws Exception;

	/**
	 * 적재작업 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 StEtlJobDaySumVO
	 * @return 조회한 적재작업 일집계
	 * @exception Exception
	 */
	StEtlJobDaySumVO retrieveStEtlJobDaySum(StEtlJobDaySumVO vo) throws Exception;

	/**
	 * 적재작업 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 적재작업 일집계 목록
	 * @exception Exception
	 */
	List<?> retrieveStEtlJobDaySumList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 적재작업 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 적재작업 일집계 총 갯수
	 * @exception
	 */
	int retrieveStEtlJobDaySumListCnt(CmmDefaultVO searchVO);

}
