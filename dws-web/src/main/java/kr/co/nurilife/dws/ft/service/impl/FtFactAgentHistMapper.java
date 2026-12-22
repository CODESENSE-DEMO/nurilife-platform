package kr.co.nurilife.dws.ft.service.impl;

import java.util.List;

import kr.co.nurilife.dws.ft.service.FtFactAgentHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : FtFactAgentHistMapper.java
 * @Description : 설계사실적팩트 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.13     이정민         최초생성
 * @ 2021.02.23     신미경         CSR-2021-0668 금감원 지적사항 반영
 * @ 2021.04.11     오지은         CSR-2021-0596 페이징 오류 수정
 * @ 2023.09.05     윤태식         CSR-2023-0851 검색조건 기본값 변경
 * @ 2023.09.14     최동욱         CSR-2023-0477 컬럼 추가에 따른 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (이정민)
 * @since 2017.01.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("ftFactAgentHistMapper")
public interface FtFactAgentHistMapper {

	/** 설계사실적팩트 변경이력 등록 */
	void registFtFactAgentHist(FtFactAgentHistVO vo) throws Exception;

	/** 설계사실적팩트 변경이력 수정 */
	void modifyFtFactAgentHist(FtFactAgentHistVO vo) throws Exception;

	/** 설계사실적팩트 변경이력 삭제 */
	void removeFtFactAgentHist(FtFactAgentHistVO vo) throws Exception;

	/** 설계사실적팩트 변경이력 상세조회 */
	FtFactAgentHistVO retrieveFtFactAgentHist(FtFactAgentHistVO vo) throws Exception;

	/** 설계사실적팩트 변경이력 목록조회 */
	List<?> retrieveFtFactAgentHistList(CmmDefaultVO searchVO) throws Exception;

	/** 설계사실적팩트 변경이력 목록 건수 */
	int retrieveFtFactAgentHistListCnt(CmmDefaultVO searchVO);

}
