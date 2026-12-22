package kr.co.nurilife.sfa.ed.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.ed.service.EdCourseHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : EdCourseHistMapper.java
 * @Description : 교육과정 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.25     조은비         최초생성
 * @ 2023.01.05     신미경         CSR-2023-0694 예외처리 보완
 * @ 2023.05.20     신미경         CSR-2023-0720 페이징 오류 수정
 * @ 2023.08.15     장혜린         CSR-2023-0552 신규 상품 대응
 *
 * @author 누리생명 영업지원시스템 개발팀 (조은비)
 * @since 2015.07.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("edCourseHistMapper")
public interface EdCourseHistMapper {

	/** 교육과정 변경이력 등록 */
	void registEdCourseHist(EdCourseHistVO vo) throws Exception;

	/** 교육과정 변경이력 수정 */
	void modifyEdCourseHist(EdCourseHistVO vo) throws Exception;

	/** 교육과정 변경이력 삭제 */
	void removeEdCourseHist(EdCourseHistVO vo) throws Exception;

	/** 교육과정 변경이력 상세조회 */
	EdCourseHistVO retrieveEdCourseHist(EdCourseHistVO vo) throws Exception;

	/** 교육과정 변경이력 목록조회 */
	List<?> retrieveEdCourseHistList(CmmDefaultVO searchVO) throws Exception;

	/** 교육과정 변경이력 목록 건수 */
	int retrieveEdCourseHistListCnt(CmmDefaultVO searchVO);

}
