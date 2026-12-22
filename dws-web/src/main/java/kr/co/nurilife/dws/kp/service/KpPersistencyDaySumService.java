package kr.co.nurilife.dws.kp.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : KpPersistencyDaySumService.java
 * @Description : 유지율지표 일집계 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.22     조은비         최초생성
 * @ 2024.02.08     황보람         CSR-2024-0008 정렬순서 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (조은비)
 * @since 2017.01.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface KpPersistencyDaySumService {

	/**
	 * 유지율지표 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 KpPersistencyDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registKpPersistencyDaySum(KpPersistencyDaySumVO vo) throws Exception;

	/**
	 * 유지율지표 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 KpPersistencyDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyKpPersistencyDaySum(KpPersistencyDaySumVO vo) throws Exception;

	/**
	 * 유지율지표 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 KpPersistencyDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void removeKpPersistencyDaySum(KpPersistencyDaySumVO vo) throws Exception;

	/**
	 * 유지율지표 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 KpPersistencyDaySumVO
	 * @return 조회한 유지율지표 일집계
	 * @exception Exception
	 */
	KpPersistencyDaySumVO retrieveKpPersistencyDaySum(KpPersistencyDaySumVO vo) throws Exception;

	/**
	 * 유지율지표 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 유지율지표 일집계 목록
	 * @exception Exception
	 */
	List<?> retrieveKpPersistencyDaySumList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 유지율지표 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 유지율지표 일집계 총 갯수
	 * @exception
	 */
	int retrieveKpPersistencyDaySumListCnt(CmmDefaultVO searchVO);

}
