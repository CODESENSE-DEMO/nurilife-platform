package kr.co.nurilife.dws.st.service.impl;

import java.util.List;

import kr.co.nurilife.dws.st.service.StEtlJobDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : StEtlJobDaySumMapper.java
 * @Description : 적재작업 일집계 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.19     이정민         최초생성
 * @ 2021.05.28     김성훈         CSR-2021-0900 조회조건 추가
 * @ 2024.03.05     한승우         CSR-2024-0448 금감원 지적사항 반영
 *
 * @author 누리생명 정보계시스템 개발팀 (이정민)
 * @since 2017.01.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("stEtlJobDaySumMapper")
public interface StEtlJobDaySumMapper {

	/** 적재작업 일집계 등록 */
	void registStEtlJobDaySum(StEtlJobDaySumVO vo) throws Exception;

	/** 적재작업 일집계 수정 */
	void modifyStEtlJobDaySum(StEtlJobDaySumVO vo) throws Exception;

	/** 적재작업 일집계 삭제 */
	void removeStEtlJobDaySum(StEtlJobDaySumVO vo) throws Exception;

	/** 적재작업 일집계 상세조회 */
	StEtlJobDaySumVO retrieveStEtlJobDaySum(StEtlJobDaySumVO vo) throws Exception;

	/** 적재작업 일집계 목록조회 */
	List<?> retrieveStEtlJobDaySumList(CmmDefaultVO searchVO) throws Exception;

	/** 적재작업 일집계 목록 건수 */
	int retrieveStEtlJobDaySumListCnt(CmmDefaultVO searchVO);

}
