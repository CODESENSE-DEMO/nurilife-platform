package kr.co.nurilife.sfa.cm.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.cm.service.CmEventHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : CmEventHistMapper.java
 * @Description : 고객이벤트 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.03     권혁진         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (권혁진)
 * @since 2015.07.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("cmEventHistMapper")
public interface CmEventHistMapper {

	/** 고객이벤트 변경이력 등록 */
	void registCmEventHist(CmEventHistVO vo) throws Exception;

	/** 고객이벤트 변경이력 수정 */
	void modifyCmEventHist(CmEventHistVO vo) throws Exception;

	/** 고객이벤트 변경이력 삭제 */
	void removeCmEventHist(CmEventHistVO vo) throws Exception;

	/** 고객이벤트 변경이력 상세조회 */
	CmEventHistVO retrieveCmEventHist(CmEventHistVO vo) throws Exception;

	/** 고객이벤트 변경이력 목록조회 */
	List<?> retrieveCmEventHistList(CmmDefaultVO searchVO) throws Exception;

	/** 고객이벤트 변경이력 목록 건수 */
	int retrieveCmEventHistListCnt(CmmDefaultVO searchVO);

}
