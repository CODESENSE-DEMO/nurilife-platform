package kr.co.nurilife.sfa.ed.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.ed.service.EdEnrollHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : EdEnrollHistMapper.java
 * @Description : 수강신청 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.10     황보람         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (황보람)
 * @since 2015.07.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("edEnrollHistMapper")
public interface EdEnrollHistMapper {

	/** 수강신청 변경이력 등록 */
	void registEdEnrollHist(EdEnrollHistVO vo) throws Exception;

	/** 수강신청 변경이력 수정 */
	void modifyEdEnrollHist(EdEnrollHistVO vo) throws Exception;

	/** 수강신청 변경이력 삭제 */
	void removeEdEnrollHist(EdEnrollHistVO vo) throws Exception;

	/** 수강신청 변경이력 상세조회 */
	EdEnrollHistVO retrieveEdEnrollHist(EdEnrollHistVO vo) throws Exception;

	/** 수강신청 변경이력 목록조회 */
	List<?> retrieveEdEnrollHistList(CmmDefaultVO searchVO) throws Exception;

	/** 수강신청 변경이력 목록 건수 */
	int retrieveEdEnrollHistListCnt(CmmDefaultVO searchVO);

}
