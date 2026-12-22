package kr.co.nurilife.dws.ft.service.impl;

import java.util.List;

import kr.co.nurilife.dws.ft.service.FtFactClaimVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : FtFactClaimMapper.java
 * @Description : 보험금팩트 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.02     윤태식         최초생성
 * @ 2022.05.26     신미경         CSR-2022-0467 상품 개정 반영
 *
 * @author 누리생명 정보계시스템 개발팀 (윤태식)
 * @since 2017.01.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("ftFactClaimMapper")
public interface FtFactClaimMapper {

	/** 보험금팩트 등록 */
	void registFtFactClaim(FtFactClaimVO vo) throws Exception;

	/** 보험금팩트 수정 */
	void modifyFtFactClaim(FtFactClaimVO vo) throws Exception;

	/** 보험금팩트 삭제 */
	void removeFtFactClaim(FtFactClaimVO vo) throws Exception;

	/** 보험금팩트 상세조회 */
	FtFactClaimVO retrieveFtFactClaim(FtFactClaimVO vo) throws Exception;

	/** 보험금팩트 목록조회 */
	List<?> retrieveFtFactClaimList(CmmDefaultVO searchVO) throws Exception;

	/** 보험금팩트 목록 건수 */
	int retrieveFtFactClaimListCnt(CmmDefaultVO searchVO);

}
