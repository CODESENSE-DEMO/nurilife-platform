package kr.co.nurilife.cpt.mb.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.mb.service.MbMemberNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : MbMemberNotiMapper.java
 * @Description : 포털회원 통지 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.11     정수진         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (정수진)
 * @since 2018.03.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("mbMemberNotiMapper")
public interface MbMemberNotiMapper {

	/** 포털회원 통지 등록 */
	void registMbMemberNoti(MbMemberNotiVO vo) throws Exception;

	/** 포털회원 통지 수정 */
	void modifyMbMemberNoti(MbMemberNotiVO vo) throws Exception;

	/** 포털회원 통지 삭제 */
	void removeMbMemberNoti(MbMemberNotiVO vo) throws Exception;

	/** 포털회원 통지 상세조회 */
	MbMemberNotiVO retrieveMbMemberNoti(MbMemberNotiVO vo) throws Exception;

	/** 포털회원 통지 목록조회 */
	List<?> retrieveMbMemberNotiList(CmmDefaultVO searchVO) throws Exception;

	/** 포털회원 통지 목록 건수 */
	int retrieveMbMemberNotiListCnt(CmmDefaultVO searchVO);

}
