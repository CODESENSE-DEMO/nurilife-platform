package kr.co.nurilife.sfa.ac.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.ac.service.AcCustNoteAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : AcCustNoteAtchMapper.java
 * @Description : 고객메모 첨부 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.09     장혜린         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (장혜린)
 * @since 2015.07.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("acCustNoteAtchMapper")
public interface AcCustNoteAtchMapper {

	/** 고객메모 첨부 등록 */
	void registAcCustNoteAtch(AcCustNoteAtchVO vo) throws Exception;

	/** 고객메모 첨부 수정 */
	void modifyAcCustNoteAtch(AcCustNoteAtchVO vo) throws Exception;

	/** 고객메모 첨부 삭제 */
	void removeAcCustNoteAtch(AcCustNoteAtchVO vo) throws Exception;

	/** 고객메모 첨부 상세조회 */
	AcCustNoteAtchVO retrieveAcCustNoteAtch(AcCustNoteAtchVO vo) throws Exception;

	/** 고객메모 첨부 목록조회 */
	List<?> retrieveAcCustNoteAtchList(CmmDefaultVO searchVO) throws Exception;

	/** 고객메모 첨부 목록 건수 */
	int retrieveAcCustNoteAtchListCnt(CmmDefaultVO searchVO);

}
