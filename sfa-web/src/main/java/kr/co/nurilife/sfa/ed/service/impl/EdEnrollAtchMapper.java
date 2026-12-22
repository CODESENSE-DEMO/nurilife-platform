package kr.co.nurilife.sfa.ed.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.ed.service.EdEnrollAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : EdEnrollAtchMapper.java
 * @Description : 수강신청 첨부 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.20     장혜린         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (장혜린)
 * @since 2015.07.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("edEnrollAtchMapper")
public interface EdEnrollAtchMapper {

	/** 수강신청 첨부 등록 */
	void registEdEnrollAtch(EdEnrollAtchVO vo) throws Exception;

	/** 수강신청 첨부 수정 */
	void modifyEdEnrollAtch(EdEnrollAtchVO vo) throws Exception;

	/** 수강신청 첨부 삭제 */
	void removeEdEnrollAtch(EdEnrollAtchVO vo) throws Exception;

	/** 수강신청 첨부 상세조회 */
	EdEnrollAtchVO retrieveEdEnrollAtch(EdEnrollAtchVO vo) throws Exception;

	/** 수강신청 첨부 목록조회 */
	List<?> retrieveEdEnrollAtchList(CmmDefaultVO searchVO) throws Exception;

	/** 수강신청 첨부 목록 건수 */
	int retrieveEdEnrollAtchListCnt(CmmDefaultVO searchVO);

}
