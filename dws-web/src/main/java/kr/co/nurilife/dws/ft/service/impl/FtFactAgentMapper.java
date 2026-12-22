package kr.co.nurilife.dws.ft.service.impl;

import java.util.List;

import kr.co.nurilife.dws.ft.service.FtFactAgentVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : FtFactAgentMapper.java
 * @Description : 설계사실적팩트 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.20     이정민         최초생성
 * @ 2023.08.04     오지은         CSR-2023-0872 상품 개정 반영
 *
 * @author 누리생명 정보계시스템 개발팀 (이정민)
 * @since 2017.01.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("ftFactAgentMapper")
public interface FtFactAgentMapper {

	/** 설계사실적팩트 등록 */
	void registFtFactAgent(FtFactAgentVO vo) throws Exception;

	/** 설계사실적팩트 수정 */
	void modifyFtFactAgent(FtFactAgentVO vo) throws Exception;

	/** 설계사실적팩트 삭제 */
	void removeFtFactAgent(FtFactAgentVO vo) throws Exception;

	/** 설계사실적팩트 상세조회 */
	FtFactAgentVO retrieveFtFactAgent(FtFactAgentVO vo) throws Exception;

	/** 설계사실적팩트 목록조회 */
	List<?> retrieveFtFactAgentList(CmmDefaultVO searchVO) throws Exception;

	/** 설계사실적팩트 목록 건수 */
	int retrieveFtFactAgentListCnt(CmmDefaultVO searchVO);

}
