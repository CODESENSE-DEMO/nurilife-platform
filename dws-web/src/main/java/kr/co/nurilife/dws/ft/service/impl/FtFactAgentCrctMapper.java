package kr.co.nurilife.dws.ft.service.impl;

import java.util.List;

import kr.co.nurilife.dws.ft.service.FtFactAgentCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : FtFactAgentCrctMapper.java
 * @Description : 설계사실적팩트 정정 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.22     최동욱         최초생성
 * @ 2020.11.23     최동욱         CSR-2020-0156 화면 항목 변경
 * @ 2021.01.01     서준호         CSR-2021-0718 차세대 전환 대응
 *
 * @author 누리생명 정보계시스템 개발팀 (최동욱)
 * @since 2017.01.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("ftFactAgentCrctMapper")
public interface FtFactAgentCrctMapper {

	/** 설계사실적팩트 정정 등록 */
	void registFtFactAgentCrct(FtFactAgentCrctVO vo) throws Exception;

	/** 설계사실적팩트 정정 수정 */
	void modifyFtFactAgentCrct(FtFactAgentCrctVO vo) throws Exception;

	/** 설계사실적팩트 정정 삭제 */
	void removeFtFactAgentCrct(FtFactAgentCrctVO vo) throws Exception;

	/** 설계사실적팩트 정정 상세조회 */
	FtFactAgentCrctVO retrieveFtFactAgentCrct(FtFactAgentCrctVO vo) throws Exception;

	/** 설계사실적팩트 정정 목록조회 */
	List<?> retrieveFtFactAgentCrctList(CmmDefaultVO searchVO) throws Exception;

	/** 설계사실적팩트 정정 목록 건수 */
	int retrieveFtFactAgentCrctListCnt(CmmDefaultVO searchVO);

}
