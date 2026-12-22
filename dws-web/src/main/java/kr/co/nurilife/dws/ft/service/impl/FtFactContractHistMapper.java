package kr.co.nurilife.dws.ft.service.impl;

import java.util.List;

import kr.co.nurilife.dws.ft.service.FtFactContractHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : FtFactContractHistMapper.java
 * @Description : 계약팩트 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.02     신미경         최초생성
 * @ 2021.02.21     박지영         CSR-2021-0627 개인정보 마스킹 적용
 * @ 2021.03.23     오지은         CSR-2021-0535 운영 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (신미경)
 * @since 2017.01.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("ftFactContractHistMapper")
public interface FtFactContractHistMapper {

	/** 계약팩트 변경이력 등록 */
	void registFtFactContractHist(FtFactContractHistVO vo) throws Exception;

	/** 계약팩트 변경이력 수정 */
	void modifyFtFactContractHist(FtFactContractHistVO vo) throws Exception;

	/** 계약팩트 변경이력 삭제 */
	void removeFtFactContractHist(FtFactContractHistVO vo) throws Exception;

	/** 계약팩트 변경이력 상세조회 */
	FtFactContractHistVO retrieveFtFactContractHist(FtFactContractHistVO vo) throws Exception;

	/** 계약팩트 변경이력 목록조회 */
	List<?> retrieveFtFactContractHistList(CmmDefaultVO searchVO) throws Exception;

	/** 계약팩트 변경이력 목록 건수 */
	int retrieveFtFactContractHistListCnt(CmmDefaultVO searchVO);

}
