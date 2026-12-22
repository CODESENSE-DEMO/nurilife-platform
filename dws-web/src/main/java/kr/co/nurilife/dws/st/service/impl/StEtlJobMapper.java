package kr.co.nurilife.dws.st.service.impl;

import java.util.List;

import kr.co.nurilife.dws.st.service.StEtlJobVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : StEtlJobMapper.java
 * @Description : 적재작업 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.07     오지은         최초생성
 * @ 2024.10.20     정수진         CSR-2024-0419 금감원 지적사항 반영
 *
 * @author 누리생명 정보계시스템 개발팀 (오지은)
 * @since 2017.01.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("stEtlJobMapper")
public interface StEtlJobMapper {

	/** 적재작업 등록 */
	void registStEtlJob(StEtlJobVO vo) throws Exception;

	/** 적재작업 수정 */
	void modifyStEtlJob(StEtlJobVO vo) throws Exception;

	/** 적재작업 삭제 */
	void removeStEtlJob(StEtlJobVO vo) throws Exception;

	/** 적재작업 상세조회 */
	StEtlJobVO retrieveStEtlJob(StEtlJobVO vo) throws Exception;

	/** 적재작업 목록조회 */
	List<?> retrieveStEtlJobList(CmmDefaultVO searchVO) throws Exception;

	/** 적재작업 목록 건수 */
	int retrieveStEtlJobListCnt(CmmDefaultVO searchVO);

}
