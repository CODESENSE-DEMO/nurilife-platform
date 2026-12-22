package kr.co.nurilife.dws.ft.service.impl;

import java.util.List;

import kr.co.nurilife.dws.ft.service.FtFactClaimDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : FtFactClaimDaySumMapper.java
 * @Description : 보험금팩트 일집계 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.07     오지은         최초생성
 * @ 2019.12.09     오지은         CSR-2019-0883 상품 개정 반영
 *
 * @author 누리생명 정보계시스템 개발팀 (오지은)
 * @since 2017.01.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("ftFactClaimDaySumMapper")
public interface FtFactClaimDaySumMapper {

	/** 보험금팩트 일집계 등록 */
	void registFtFactClaimDaySum(FtFactClaimDaySumVO vo) throws Exception;

	/** 보험금팩트 일집계 수정 */
	void modifyFtFactClaimDaySum(FtFactClaimDaySumVO vo) throws Exception;

	/** 보험금팩트 일집계 삭제 */
	void removeFtFactClaimDaySum(FtFactClaimDaySumVO vo) throws Exception;

	/** 보험금팩트 일집계 상세조회 */
	FtFactClaimDaySumVO retrieveFtFactClaimDaySum(FtFactClaimDaySumVO vo) throws Exception;

	/** 보험금팩트 일집계 목록조회 */
	List<?> retrieveFtFactClaimDaySumList(CmmDefaultVO searchVO) throws Exception;

	/** 보험금팩트 일집계 목록 건수 */
	int retrieveFtFactClaimDaySumListCnt(CmmDefaultVO searchVO);

}
