package kr.co.nurilife.sfa.cm.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.cm.service.CmEventVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : CmEventMapper.java
 * @Description : 고객이벤트 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.07     황보람         최초생성
 * @ 2022.10.04     황보람         CSR-2022-0251 검색조건 기본값 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (황보람)
 * @since 2015.07.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("cmEventMapper")
public interface CmEventMapper {

	/** 고객이벤트 등록 */
	void registCmEvent(CmEventVO vo) throws Exception;

	/** 고객이벤트 수정 */
	void modifyCmEvent(CmEventVO vo) throws Exception;

	/** 고객이벤트 삭제 */
	void removeCmEvent(CmEventVO vo) throws Exception;

	/** 고객이벤트 상세조회 */
	CmEventVO retrieveCmEvent(CmEventVO vo) throws Exception;

	/** 고객이벤트 목록조회 */
	List<?> retrieveCmEventList(CmmDefaultVO searchVO) throws Exception;

	/** 고객이벤트 목록 건수 */
	int retrieveCmEventListCnt(CmmDefaultVO searchVO);

}
