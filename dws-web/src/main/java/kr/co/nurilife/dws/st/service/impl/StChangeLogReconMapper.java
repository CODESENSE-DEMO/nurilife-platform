package kr.co.nurilife.dws.st.service.impl;

import java.util.List;

import kr.co.nurilife.dws.st.service.StChangeLogReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : StChangeLogReconMapper.java
 * @Description : 변경분수집 대사 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.04     정수진         최초생성
 * @ 2022.01.10     정수진         CSR-2022-0756 화면 항목 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (정수진)
 * @since 2017.01.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("stChangeLogReconMapper")
public interface StChangeLogReconMapper {

	/** 변경분수집 대사 등록 */
	void registStChangeLogRecon(StChangeLogReconVO vo) throws Exception;

	/** 변경분수집 대사 수정 */
	void modifyStChangeLogRecon(StChangeLogReconVO vo) throws Exception;

	/** 변경분수집 대사 삭제 */
	void removeStChangeLogRecon(StChangeLogReconVO vo) throws Exception;

	/** 변경분수집 대사 상세조회 */
	StChangeLogReconVO retrieveStChangeLogRecon(StChangeLogReconVO vo) throws Exception;

	/** 변경분수집 대사 목록조회 */
	List<?> retrieveStChangeLogReconList(CmmDefaultVO searchVO) throws Exception;

	/** 변경분수집 대사 목록 건수 */
	int retrieveStChangeLogReconListCnt(CmmDefaultVO searchVO);

}
