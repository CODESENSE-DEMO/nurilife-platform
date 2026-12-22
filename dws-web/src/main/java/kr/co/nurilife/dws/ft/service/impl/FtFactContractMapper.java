package kr.co.nurilife.dws.ft.service.impl;

import java.util.List;

import kr.co.nurilife.dws.ft.service.FtFactContractVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : FtFactContractMapper.java
 * @Description : 계약팩트 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.12     정수진         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (정수진)
 * @since 2017.01.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("ftFactContractMapper")
public interface FtFactContractMapper {

	/** 계약팩트 등록 */
	void registFtFactContract(FtFactContractVO vo) throws Exception;

	/** 계약팩트 수정 */
	void modifyFtFactContract(FtFactContractVO vo) throws Exception;

	/** 계약팩트 삭제 */
	void removeFtFactContract(FtFactContractVO vo) throws Exception;

	/** 계약팩트 상세조회 */
	FtFactContractVO retrieveFtFactContract(FtFactContractVO vo) throws Exception;

	/** 계약팩트 목록조회 */
	List<?> retrieveFtFactContractList(CmmDefaultVO searchVO) throws Exception;

	/** 계약팩트 목록 건수 */
	int retrieveFtFactContractListCnt(CmmDefaultVO searchVO);

}
