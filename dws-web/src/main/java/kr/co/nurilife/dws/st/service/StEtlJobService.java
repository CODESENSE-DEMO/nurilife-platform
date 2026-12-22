package kr.co.nurilife.dws.st.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : StEtlJobService.java
 * @Description : 적재작업 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.04     이정민         최초생성
 * @ 2018.06.14     황보람         CSR-2018-0884 성능 개선(인덱스 힌트 추가)
 * @ 2021.09.09     정수진         CSR-2021-0388 검색조건 기본값 변경
 * @ 2024.03.08     오지은         CSR-2024-0680 금감원 지적사항 반영
 *
 * @author 누리생명 정보계시스템 개발팀 (이정민)
 * @since 2017.01.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface StEtlJobService {

	/**
	 * 적재작업을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 StEtlJobVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registStEtlJob(StEtlJobVO vo) throws Exception;

	/**
	 * 적재작업을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 StEtlJobVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyStEtlJob(StEtlJobVO vo) throws Exception;

	/**
	 * 적재작업을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 StEtlJobVO
	 * @return void형
	 * @exception Exception
	 */
	void removeStEtlJob(StEtlJobVO vo) throws Exception;

	/**
	 * 적재작업을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 StEtlJobVO
	 * @return 조회한 적재작업
	 * @exception Exception
	 */
	StEtlJobVO retrieveStEtlJob(StEtlJobVO vo) throws Exception;

	/**
	 * 적재작업 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 적재작업 목록
	 * @exception Exception
	 */
	List<?> retrieveStEtlJobList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 적재작업 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 적재작업 총 갯수
	 * @exception
	 */
	int retrieveStEtlJobListCnt(CmmDefaultVO searchVO);

}
