package kr.co.nurilife.cpt.bd.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.bd.service.BdNoticeAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : BdNoticeAtchMapper.java
 * @Description : 공지사항 첨부 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.11     오지은         최초생성
 * @ 2019.02.08     권혁진         CSR-2019-0846 검색조건 기본값 변경
 * @ 2020.08.07     신미경         CSR-2020-0476 불필요 로그 정리
 *
 * @author 누리생명 고객포털 개발팀 (오지은)
 * @since 2018.03.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("bdNoticeAtchMapper")
public interface BdNoticeAtchMapper {

	/** 공지사항 첨부 등록 */
	void registBdNoticeAtch(BdNoticeAtchVO vo) throws Exception;

	/** 공지사항 첨부 수정 */
	void modifyBdNoticeAtch(BdNoticeAtchVO vo) throws Exception;

	/** 공지사항 첨부 삭제 */
	void removeBdNoticeAtch(BdNoticeAtchVO vo) throws Exception;

	/** 공지사항 첨부 상세조회 */
	BdNoticeAtchVO retrieveBdNoticeAtch(BdNoticeAtchVO vo) throws Exception;

	/** 공지사항 첨부 목록조회 */
	List<?> retrieveBdNoticeAtchList(CmmDefaultVO searchVO) throws Exception;

	/** 공지사항 첨부 목록 건수 */
	int retrieveBdNoticeAtchListCnt(CmmDefaultVO searchVO);

}
