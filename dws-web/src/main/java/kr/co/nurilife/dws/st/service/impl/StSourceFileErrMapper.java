package kr.co.nurilife.dws.st.service.impl;

import java.util.List;

import kr.co.nurilife.dws.st.service.StSourceFileErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : StSourceFileErrMapper.java
 * @Description : 원천파일 오류 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.25     윤태식         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (윤태식)
 * @since 2017.01.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("stSourceFileErrMapper")
public interface StSourceFileErrMapper {

	/** 원천파일 오류 등록 */
	void registStSourceFileErr(StSourceFileErrVO vo) throws Exception;

	/** 원천파일 오류 수정 */
	void modifyStSourceFileErr(StSourceFileErrVO vo) throws Exception;

	/** 원천파일 오류 삭제 */
	void removeStSourceFileErr(StSourceFileErrVO vo) throws Exception;

	/** 원천파일 오류 상세조회 */
	StSourceFileErrVO retrieveStSourceFileErr(StSourceFileErrVO vo) throws Exception;

	/** 원천파일 오류 목록조회 */
	List<?> retrieveStSourceFileErrList(CmmDefaultVO searchVO) throws Exception;

	/** 원천파일 오류 목록 건수 */
	int retrieveStSourceFileErrListCnt(CmmDefaultVO searchVO);

}
