package kr.co.nurilife.sfa.pf.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.pf.service.PfClawbackVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PfClawbackMapper.java
 * @Description : 환수 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.25     한승우         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (한승우)
 * @since 2015.07.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("pfClawbackMapper")
public interface PfClawbackMapper {

	/** 환수 등록 */
	void registPfClawback(PfClawbackVO vo) throws Exception;

	/** 환수 수정 */
	void modifyPfClawback(PfClawbackVO vo) throws Exception;

	/** 환수 삭제 */
	void removePfClawback(PfClawbackVO vo) throws Exception;

	/** 환수 상세조회 */
	PfClawbackVO retrievePfClawback(PfClawbackVO vo) throws Exception;

	/** 환수 목록조회 */
	List<?> retrievePfClawbackList(CmmDefaultVO searchVO) throws Exception;

	/** 환수 목록 건수 */
	int retrievePfClawbackListCnt(CmmDefaultVO searchVO);

}
