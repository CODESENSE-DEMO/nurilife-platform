package kr.co.nurilife.dws.st.service.impl;

import java.util.List;

import kr.co.nurilife.dws.st.service.StEtlJobHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : StEtlJobHistMapper.java
 * @Description : 적재작업 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.18     강민호         최초생성
 * @ 2020.09.20     최동욱         CSR-2020-0529 상품 개정 반영
 * @ 2021.01.28     김성훈         CSR-2021-0066 권한 체크 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (강민호)
 * @since 2017.01.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("stEtlJobHistMapper")
public interface StEtlJobHistMapper {

	/** 적재작업 변경이력 등록 */
	void registStEtlJobHist(StEtlJobHistVO vo) throws Exception;

	/** 적재작업 변경이력 수정 */
	void modifyStEtlJobHist(StEtlJobHistVO vo) throws Exception;

	/** 적재작업 변경이력 삭제 */
	void removeStEtlJobHist(StEtlJobHistVO vo) throws Exception;

	/** 적재작업 변경이력 상세조회 */
	StEtlJobHistVO retrieveStEtlJobHist(StEtlJobHistVO vo) throws Exception;

	/** 적재작업 변경이력 목록조회 */
	List<?> retrieveStEtlJobHistList(CmmDefaultVO searchVO) throws Exception;

	/** 적재작업 변경이력 목록 건수 */
	int retrieveStEtlJobHistListCnt(CmmDefaultVO searchVO);

}
