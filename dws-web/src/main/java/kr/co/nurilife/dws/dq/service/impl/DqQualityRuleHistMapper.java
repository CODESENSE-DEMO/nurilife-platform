package kr.co.nurilife.dws.dq.service.impl;

import java.util.List;

import kr.co.nurilife.dws.dq.service.DqQualityRuleHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : DqQualityRuleHistMapper.java
 * @Description : 품질규칙 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.27     권혁진         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (권혁진)
 * @since 2017.01.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("dqQualityRuleHistMapper")
public interface DqQualityRuleHistMapper {

	/** 품질규칙 변경이력 등록 */
	void registDqQualityRuleHist(DqQualityRuleHistVO vo) throws Exception;

	/** 품질규칙 변경이력 수정 */
	void modifyDqQualityRuleHist(DqQualityRuleHistVO vo) throws Exception;

	/** 품질규칙 변경이력 삭제 */
	void removeDqQualityRuleHist(DqQualityRuleHistVO vo) throws Exception;

	/** 품질규칙 변경이력 상세조회 */
	DqQualityRuleHistVO retrieveDqQualityRuleHist(DqQualityRuleHistVO vo) throws Exception;

	/** 품질규칙 변경이력 목록조회 */
	List<?> retrieveDqQualityRuleHistList(CmmDefaultVO searchVO) throws Exception;

	/** 품질규칙 변경이력 목록 건수 */
	int retrieveDqQualityRuleHistListCnt(CmmDefaultVO searchVO);

}
