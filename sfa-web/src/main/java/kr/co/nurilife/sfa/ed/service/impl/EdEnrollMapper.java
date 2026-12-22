package kr.co.nurilife.sfa.ed.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.ed.service.EdEnrollVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : EdEnrollMapper.java
 * @Description : 수강신청 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.07     정수진         최초생성
 * @ 2021.11.04     윤태식         CSR-2021-0198 정렬순서 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (정수진)
 * @since 2015.07.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("edEnrollMapper")
public interface EdEnrollMapper {

	/** 수강신청 등록 */
	void registEdEnroll(EdEnrollVO vo) throws Exception;

	/** 수강신청 수정 */
	void modifyEdEnroll(EdEnrollVO vo) throws Exception;

	/** 수강신청 삭제 */
	void removeEdEnroll(EdEnrollVO vo) throws Exception;

	/** 수강신청 상세조회 */
	EdEnrollVO retrieveEdEnroll(EdEnrollVO vo) throws Exception;

	/** 수강신청 목록조회 */
	List<?> retrieveEdEnrollList(CmmDefaultVO searchVO) throws Exception;

	/** 수강신청 목록 건수 */
	int retrieveEdEnrollListCnt(CmmDefaultVO searchVO);

}
