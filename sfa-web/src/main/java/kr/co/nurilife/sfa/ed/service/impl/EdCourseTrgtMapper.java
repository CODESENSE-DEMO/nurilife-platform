package kr.co.nurilife.sfa.ed.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.ed.service.EdCourseTrgtVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : EdCourseTrgtMapper.java
 * @Description : 교육과정 처리대상 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.25     임재현         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (임재현)
 * @since 2015.07.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("edCourseTrgtMapper")
public interface EdCourseTrgtMapper {

	/** 교육과정 처리대상 등록 */
	void registEdCourseTrgt(EdCourseTrgtVO vo) throws Exception;

	/** 교육과정 처리대상 수정 */
	void modifyEdCourseTrgt(EdCourseTrgtVO vo) throws Exception;

	/** 교육과정 처리대상 삭제 */
	void removeEdCourseTrgt(EdCourseTrgtVO vo) throws Exception;

	/** 교육과정 처리대상 상세조회 */
	EdCourseTrgtVO retrieveEdCourseTrgt(EdCourseTrgtVO vo) throws Exception;

	/** 교육과정 처리대상 목록조회 */
	List<?> retrieveEdCourseTrgtList(CmmDefaultVO searchVO) throws Exception;

	/** 교육과정 처리대상 목록 건수 */
	int retrieveEdCourseTrgtListCnt(CmmDefaultVO searchVO);

}
