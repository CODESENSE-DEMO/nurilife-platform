package kr.co.nurilife.sfa.pf.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.pf.service.PfClawbackCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PfClawbackCrctMapper.java
 * @Description : 환수 정정 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.12     황보람         최초생성
 * @ 2016.07.16     최동욱         CSR-2016-0293 차세대 전환 대응
 * @ 2020.04.16     최동욱         CSR-2020-0005 권한 체크 추가
 * @ 2020.08.23     윤태식         CSR-2020-0498 신규 상품 대응
 *
 * @author 누리생명 영업지원시스템 개발팀 (황보람)
 * @since 2015.07.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("pfClawbackCrctMapper")
public interface PfClawbackCrctMapper {

	/** 환수 정정 등록 */
	void registPfClawbackCrct(PfClawbackCrctVO vo) throws Exception;

	/** 환수 정정 수정 */
	void modifyPfClawbackCrct(PfClawbackCrctVO vo) throws Exception;

	/** 환수 정정 삭제 */
	void removePfClawbackCrct(PfClawbackCrctVO vo) throws Exception;

	/** 환수 정정 상세조회 */
	PfClawbackCrctVO retrievePfClawbackCrct(PfClawbackCrctVO vo) throws Exception;

	/** 환수 정정 목록조회 */
	List<?> retrievePfClawbackCrctList(CmmDefaultVO searchVO) throws Exception;

	/** 환수 정정 목록 건수 */
	int retrievePfClawbackCrctListCnt(CmmDefaultVO searchVO);

}
