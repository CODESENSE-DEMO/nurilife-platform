package kr.co.nurilife.cpt.my.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.my.service.MyContInfoChgCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : MyContInfoChgCrctMapper.java
 * @Description : 계약정보변경 정정 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.07     윤태식         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (윤태식)
 * @since 2018.03.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("myContInfoChgCrctMapper")
public interface MyContInfoChgCrctMapper {

	/** 계약정보변경 정정 등록 */
	void registMyContInfoChgCrct(MyContInfoChgCrctVO vo) throws Exception;

	/** 계약정보변경 정정 수정 */
	void modifyMyContInfoChgCrct(MyContInfoChgCrctVO vo) throws Exception;

	/** 계약정보변경 정정 삭제 */
	void removeMyContInfoChgCrct(MyContInfoChgCrctVO vo) throws Exception;

	/** 계약정보변경 정정 상세조회 */
	MyContInfoChgCrctVO retrieveMyContInfoChgCrct(MyContInfoChgCrctVO vo) throws Exception;

	/** 계약정보변경 정정 목록조회 */
	List<?> retrieveMyContInfoChgCrctList(CmmDefaultVO searchVO) throws Exception;

	/** 계약정보변경 정정 목록 건수 */
	int retrieveMyContInfoChgCrctListCnt(CmmDefaultVO searchVO);

}
