package kr.co.nurilife.sfa.ac.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.ac.service.AcCustNoteCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : AcCustNoteCrctMapper.java
 * @Description : 고객메모 정정 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.22     임재현         최초생성
 * @ 2017.08.11     황보람         CSR-2017-0171 컬럼 추가에 따른 수정
 * @ 2019.02.21     최동욱         CSR-2019-0655 조회조건 추가
 * @ 2020.05.07     정수진         CSR-2020-0357 개인정보 마스킹 적용
 *
 * @author 누리생명 영업지원시스템 개발팀 (임재현)
 * @since 2015.07.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("acCustNoteCrctMapper")
public interface AcCustNoteCrctMapper {

	/** 고객메모 정정 등록 */
	void registAcCustNoteCrct(AcCustNoteCrctVO vo) throws Exception;

	/** 고객메모 정정 수정 */
	void modifyAcCustNoteCrct(AcCustNoteCrctVO vo) throws Exception;

	/** 고객메모 정정 삭제 */
	void removeAcCustNoteCrct(AcCustNoteCrctVO vo) throws Exception;

	/** 고객메모 정정 상세조회 */
	AcCustNoteCrctVO retrieveAcCustNoteCrct(AcCustNoteCrctVO vo) throws Exception;

	/** 고객메모 정정 목록조회 */
	List<?> retrieveAcCustNoteCrctList(CmmDefaultVO searchVO) throws Exception;

	/** 고객메모 정정 목록 건수 */
	int retrieveAcCustNoteCrctListCnt(CmmDefaultVO searchVO);

}
