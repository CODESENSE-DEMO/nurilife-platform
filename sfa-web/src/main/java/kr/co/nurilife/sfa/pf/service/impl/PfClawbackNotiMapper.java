package kr.co.nurilife.sfa.pf.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.pf.service.PfClawbackNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PfClawbackNotiMapper.java
 * @Description : 환수 통지 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.05     박지영         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (박지영)
 * @since 2015.07.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("pfClawbackNotiMapper")
public interface PfClawbackNotiMapper {

	/** 환수 통지 등록 */
	void registPfClawbackNoti(PfClawbackNotiVO vo) throws Exception;

	/** 환수 통지 수정 */
	void modifyPfClawbackNoti(PfClawbackNotiVO vo) throws Exception;

	/** 환수 통지 삭제 */
	void removePfClawbackNoti(PfClawbackNotiVO vo) throws Exception;

	/** 환수 통지 상세조회 */
	PfClawbackNotiVO retrievePfClawbackNoti(PfClawbackNotiVO vo) throws Exception;

	/** 환수 통지 목록조회 */
	List<?> retrievePfClawbackNotiList(CmmDefaultVO searchVO) throws Exception;

	/** 환수 통지 목록 건수 */
	int retrievePfClawbackNotiListCnt(CmmDefaultVO searchVO);

}
