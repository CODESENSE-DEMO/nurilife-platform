package kr.co.nurilife.nbs.ag.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.ag.service.AgAgentVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : AgAgentMapper.java
 * @Description : 설계사 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.03     윤태식         최초생성
 * @ 2024.01.04     오지은         CSR-2024-0887 차세대 전환 대응
 * @ 2024.08.03     이정민         CSR-2024-0843 검색조건 기본값 변경
 *
 * @author 누리생명 신계약시스템 구축 TF (윤태식)
 * @since 2016.05.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("agAgentMapper")
public interface AgAgentMapper {

	/** 설계사 등록 */
	void registAgAgent(AgAgentVO vo) throws Exception;

	/** 설계사 수정 */
	void modifyAgAgent(AgAgentVO vo) throws Exception;

	/** 설계사 삭제 */
	void removeAgAgent(AgAgentVO vo) throws Exception;

	/** 설계사 상세조회 */
	AgAgentVO retrieveAgAgent(AgAgentVO vo) throws Exception;

	/** 설계사 목록조회 */
	List<?> retrieveAgAgentList(CmmDefaultVO searchVO) throws Exception;

	/** 설계사 목록 건수 */
	int retrieveAgAgentListCnt(CmmDefaultVO searchVO);

}
