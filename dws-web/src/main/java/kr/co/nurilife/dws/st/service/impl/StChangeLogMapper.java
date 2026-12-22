package kr.co.nurilife.dws.st.service.impl;

import java.util.List;

import kr.co.nurilife.dws.st.service.StChangeLogVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : StChangeLogMapper.java
 * @Description : 변경분수집 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.03     이정민         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (이정민)
 * @since 2017.01.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("stChangeLogMapper")
public interface StChangeLogMapper {

	/** 변경분수집 등록 */
	void registStChangeLog(StChangeLogVO vo) throws Exception;

	/** 변경분수집 수정 */
	void modifyStChangeLog(StChangeLogVO vo) throws Exception;

	/** 변경분수집 삭제 */
	void removeStChangeLog(StChangeLogVO vo) throws Exception;

	/** 변경분수집 상세조회 */
	StChangeLogVO retrieveStChangeLog(StChangeLogVO vo) throws Exception;

	/** 변경분수집 목록조회 */
	List<?> retrieveStChangeLogList(CmmDefaultVO searchVO) throws Exception;

	/** 변경분수집 목록 건수 */
	int retrieveStChangeLogListCnt(CmmDefaultVO searchVO);

}
