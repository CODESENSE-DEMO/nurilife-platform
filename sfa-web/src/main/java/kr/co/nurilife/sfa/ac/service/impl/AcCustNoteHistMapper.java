package kr.co.nurilife.sfa.ac.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.ac.service.AcCustNoteHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : AcCustNoteHistMapper.java
 * @Description : 고객메모 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.04     오지은         최초생성
 * @ 2021.10.01     박지영         CSR-2021-0404 운영 오류 수정
 * @ 2022.04.22     박지영         CSR-2022-0259 검색조건 기본값 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (오지은)
 * @since 2015.07.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("acCustNoteHistMapper")
public interface AcCustNoteHistMapper {

	/** 고객메모 변경이력 등록 */
	void registAcCustNoteHist(AcCustNoteHistVO vo) throws Exception;

	/** 고객메모 변경이력 수정 */
	void modifyAcCustNoteHist(AcCustNoteHistVO vo) throws Exception;

	/** 고객메모 변경이력 삭제 */
	void removeAcCustNoteHist(AcCustNoteHistVO vo) throws Exception;

	/** 고객메모 변경이력 상세조회 */
	AcCustNoteHistVO retrieveAcCustNoteHist(AcCustNoteHistVO vo) throws Exception;

	/** 고객메모 변경이력 목록조회 */
	List<?> retrieveAcCustNoteHistList(CmmDefaultVO searchVO) throws Exception;

	/** 고객메모 변경이력 목록 건수 */
	int retrieveAcCustNoteHistListCnt(CmmDefaultVO searchVO);

}
