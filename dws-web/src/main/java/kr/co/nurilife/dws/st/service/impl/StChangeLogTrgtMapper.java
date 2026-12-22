package kr.co.nurilife.dws.st.service.impl;

import java.util.List;

import kr.co.nurilife.dws.st.service.StChangeLogTrgtVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : StChangeLogTrgtMapper.java
 * @Description : 변경분수집 처리대상 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.08     정수진         최초생성
 * @ 2021.09.27     한승우         CSR-2021-0249 화면 항목 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (정수진)
 * @since 2017.01.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("stChangeLogTrgtMapper")
public interface StChangeLogTrgtMapper {

	/** 변경분수집 처리대상 등록 */
	void registStChangeLogTrgt(StChangeLogTrgtVO vo) throws Exception;

	/** 변경분수집 처리대상 수정 */
	void modifyStChangeLogTrgt(StChangeLogTrgtVO vo) throws Exception;

	/** 변경분수집 처리대상 삭제 */
	void removeStChangeLogTrgt(StChangeLogTrgtVO vo) throws Exception;

	/** 변경분수집 처리대상 상세조회 */
	StChangeLogTrgtVO retrieveStChangeLogTrgt(StChangeLogTrgtVO vo) throws Exception;

	/** 변경분수집 처리대상 목록조회 */
	List<?> retrieveStChangeLogTrgtList(CmmDefaultVO searchVO) throws Exception;

	/** 변경분수집 처리대상 목록 건수 */
	int retrieveStChangeLogTrgtListCnt(CmmDefaultVO searchVO);

}
