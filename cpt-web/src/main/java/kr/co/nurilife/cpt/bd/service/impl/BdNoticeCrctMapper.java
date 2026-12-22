package kr.co.nurilife.cpt.bd.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.bd.service.BdNoticeCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : BdNoticeCrctMapper.java
 * @Description : 공지사항 정정 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.27     서준호         최초생성
 * @ 2021.08.21     강민호         CSR-2021-0476 검색조건 기본값 변경
 * @ 2023.01.28     강민호         CSR-2023-0071 조회조건 추가
 * @ 2024.09.23     오지은         CSR-2024-0108 예외처리 보완
 *
 * @author 누리생명 고객포털 개발팀 (서준호)
 * @since 2018.03.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("bdNoticeCrctMapper")
public interface BdNoticeCrctMapper {

	/** 공지사항 정정 등록 */
	void registBdNoticeCrct(BdNoticeCrctVO vo) throws Exception;

	/** 공지사항 정정 수정 */
	void modifyBdNoticeCrct(BdNoticeCrctVO vo) throws Exception;

	/** 공지사항 정정 삭제 */
	void removeBdNoticeCrct(BdNoticeCrctVO vo) throws Exception;

	/** 공지사항 정정 상세조회 */
	BdNoticeCrctVO retrieveBdNoticeCrct(BdNoticeCrctVO vo) throws Exception;

	/** 공지사항 정정 목록조회 */
	List<?> retrieveBdNoticeCrctList(CmmDefaultVO searchVO) throws Exception;

	/** 공지사항 정정 목록 건수 */
	int retrieveBdNoticeCrctListCnt(CmmDefaultVO searchVO);

}
