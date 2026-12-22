package kr.co.nurilife.dws.st.service.impl;

import java.util.List;

import kr.co.nurilife.dws.st.service.StSourceFileVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : StSourceFileMapper.java
 * @Description : 원천파일 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.18     윤태식         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (윤태식)
 * @since 2017.01.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("stSourceFileMapper")
public interface StSourceFileMapper {

	/** 원천파일 등록 */
	void registStSourceFile(StSourceFileVO vo) throws Exception;

	/** 원천파일 수정 */
	void modifyStSourceFile(StSourceFileVO vo) throws Exception;

	/** 원천파일 삭제 */
	void removeStSourceFile(StSourceFileVO vo) throws Exception;

	/** 원천파일 상세조회 */
	StSourceFileVO retrieveStSourceFile(StSourceFileVO vo) throws Exception;

	/** 원천파일 목록조회 */
	List<?> retrieveStSourceFileList(CmmDefaultVO searchVO) throws Exception;

	/** 원천파일 목록 건수 */
	int retrieveStSourceFileListCnt(CmmDefaultVO searchVO);

}
