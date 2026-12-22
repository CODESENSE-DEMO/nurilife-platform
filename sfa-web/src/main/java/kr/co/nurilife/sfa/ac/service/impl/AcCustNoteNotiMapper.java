package kr.co.nurilife.sfa.ac.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.ac.service.AcCustNoteNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : AcCustNoteNotiMapper.java
 * @Description : 고객메모 통지 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.10     오지은         최초생성
 * @ 2020.09.24     강민호         CSR-2020-0309 운영 오류 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (오지은)
 * @since 2015.07.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("acCustNoteNotiMapper")
public interface AcCustNoteNotiMapper {

	/** 고객메모 통지 등록 */
	void registAcCustNoteNoti(AcCustNoteNotiVO vo) throws Exception;

	/** 고객메모 통지 수정 */
	void modifyAcCustNoteNoti(AcCustNoteNotiVO vo) throws Exception;

	/** 고객메모 통지 삭제 */
	void removeAcCustNoteNoti(AcCustNoteNotiVO vo) throws Exception;

	/** 고객메모 통지 상세조회 */
	AcCustNoteNotiVO retrieveAcCustNoteNoti(AcCustNoteNotiVO vo) throws Exception;

	/** 고객메모 통지 목록조회 */
	List<?> retrieveAcCustNoteNotiList(CmmDefaultVO searchVO) throws Exception;

	/** 고객메모 통지 목록 건수 */
	int retrieveAcCustNoteNotiListCnt(CmmDefaultVO searchVO);

}
