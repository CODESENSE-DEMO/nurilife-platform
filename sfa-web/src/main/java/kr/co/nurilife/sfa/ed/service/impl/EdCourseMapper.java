package kr.co.nurilife.sfa.ed.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.ed.service.EdCourseVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : EdCourseMapper.java
 * @Description : 교육과정 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.08     서준호         최초생성
 * @ 2016.09.11     임재현         CSR-2016-0722 차세대 전환 대응
 * @ 2021.06.17     한승우         CSR-2021-0353 정렬순서 변경
 * @ 2021.07.08     최동욱         CSR-2021-0814 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 영업지원시스템 개발팀 (서준호)
 * @since 2015.07.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("edCourseMapper")
public interface EdCourseMapper {

	/** 교육과정 등록 */
	void registEdCourse(EdCourseVO vo) throws Exception;

	/** 교육과정 수정 */
	void modifyEdCourse(EdCourseVO vo) throws Exception;

	/** 교육과정 삭제 */
	void removeEdCourse(EdCourseVO vo) throws Exception;

	/** 교육과정 상세조회 */
	EdCourseVO retrieveEdCourse(EdCourseVO vo) throws Exception;

	/** 교육과정 목록조회 */
	List<?> retrieveEdCourseList(CmmDefaultVO searchVO) throws Exception;

	/** 교육과정 목록 건수 */
	int retrieveEdCourseListCnt(CmmDefaultVO searchVO);

}
