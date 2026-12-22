package kr.co.nurilife.dws.st.service.impl;

import java.util.List;

import kr.co.nurilife.dws.st.service.StEtlJobErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : StEtlJobErrMapper.java
 * @Description : 적재작업 오류 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.06     김성훈         최초생성
 * @ 2019.03.01     조은비         CSR-2019-0012 운영 오류 수정
 * @ 2019.03.08     김성훈         CSR-2019-0732 조회조건 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (김성훈)
 * @since 2017.01.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("stEtlJobErrMapper")
public interface StEtlJobErrMapper {

	/** 적재작업 오류 등록 */
	void registStEtlJobErr(StEtlJobErrVO vo) throws Exception;

	/** 적재작업 오류 수정 */
	void modifyStEtlJobErr(StEtlJobErrVO vo) throws Exception;

	/** 적재작업 오류 삭제 */
	void removeStEtlJobErr(StEtlJobErrVO vo) throws Exception;

	/** 적재작업 오류 상세조회 */
	StEtlJobErrVO retrieveStEtlJobErr(StEtlJobErrVO vo) throws Exception;

	/** 적재작업 오류 목록조회 */
	List<?> retrieveStEtlJobErrList(CmmDefaultVO searchVO) throws Exception;

	/** 적재작업 오류 목록 건수 */
	int retrieveStEtlJobErrListCnt(CmmDefaultVO searchVO);

}
