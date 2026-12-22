package kr.co.nurilife.sfa.pf.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.pf.service.PfClawbackHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PfClawbackHistMapper.java
 * @Description : 환수 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.13     이정민         최초생성
 * @ 2019.06.28     박지영         CSR-2019-0420 조회조건 추가
 * @ 2019.12.21     임재현         CSR-2019-0434 상품 개정 반영
 * @ 2021.12.06     오지은         CSR-2021-0451 페이징 오류 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (이정민)
 * @since 2015.07.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("pfClawbackHistMapper")
public interface PfClawbackHistMapper {

	/** 환수 변경이력 등록 */
	void registPfClawbackHist(PfClawbackHistVO vo) throws Exception;

	/** 환수 변경이력 수정 */
	void modifyPfClawbackHist(PfClawbackHistVO vo) throws Exception;

	/** 환수 변경이력 삭제 */
	void removePfClawbackHist(PfClawbackHistVO vo) throws Exception;

	/** 환수 변경이력 상세조회 */
	PfClawbackHistVO retrievePfClawbackHist(PfClawbackHistVO vo) throws Exception;

	/** 환수 변경이력 목록조회 */
	List<?> retrievePfClawbackHistList(CmmDefaultVO searchVO) throws Exception;

	/** 환수 변경이력 목록 건수 */
	int retrievePfClawbackHistListCnt(CmmDefaultVO searchVO);

}
