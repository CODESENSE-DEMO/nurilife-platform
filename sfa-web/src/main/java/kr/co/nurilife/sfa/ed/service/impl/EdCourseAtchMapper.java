package kr.co.nurilife.sfa.ed.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.ed.service.EdCourseAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : EdCourseAtchMapper.java
 * @Description : 교육과정 첨부 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.26     조은비         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (조은비)
 * @since 2015.07.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("edCourseAtchMapper")
public interface EdCourseAtchMapper {

	/** 교육과정 첨부 등록 */
	void registEdCourseAtch(EdCourseAtchVO vo) throws Exception;

	/** 교육과정 첨부 수정 */
	void modifyEdCourseAtch(EdCourseAtchVO vo) throws Exception;

	/** 교육과정 첨부 삭제 */
	void removeEdCourseAtch(EdCourseAtchVO vo) throws Exception;

	/** 교육과정 첨부 상세조회 */
	EdCourseAtchVO retrieveEdCourseAtch(EdCourseAtchVO vo) throws Exception;

	/** 교육과정 첨부 목록조회 */
	List<?> retrieveEdCourseAtchList(CmmDefaultVO searchVO) throws Exception;

	/** 교육과정 첨부 목록 건수 */
	int retrieveEdCourseAtchListCnt(CmmDefaultVO searchVO);

}
