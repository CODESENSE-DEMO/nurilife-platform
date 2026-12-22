package kr.co.nurilife.cpt.bd.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.bd.service.BdNoticeVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : BdNoticeMapper.java
 * @Description : 공지사항 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.14     신미경         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (신미경)
 * @since 2018.03.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("bdNoticeMapper")
public interface BdNoticeMapper {

	/** 공지사항 등록 */
	void registBdNotice(BdNoticeVO vo) throws Exception;

	/** 공지사항 수정 */
	void modifyBdNotice(BdNoticeVO vo) throws Exception;

	/** 공지사항 삭제 */
	void removeBdNotice(BdNoticeVO vo) throws Exception;

	/** 공지사항 상세조회 */
	BdNoticeVO retrieveBdNotice(BdNoticeVO vo) throws Exception;

	/** 공지사항 목록조회 */
	List<?> retrieveBdNoticeList(CmmDefaultVO searchVO) throws Exception;

	/** 공지사항 목록 건수 */
	int retrieveBdNoticeListCnt(CmmDefaultVO searchVO);

}
