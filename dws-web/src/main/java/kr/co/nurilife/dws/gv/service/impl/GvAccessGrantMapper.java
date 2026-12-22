package kr.co.nurilife.dws.gv.service.impl;

import java.util.List;

import kr.co.nurilife.dws.gv.service.GvAccessGrantVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : GvAccessGrantMapper.java
 * @Description : 데이터권한 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.08     조은비         최초생성
 * @ 2021.08.02     강민호         CSR-2021-0509 차세대 전환 대응
 * @ 2024.01.15     이정민         CSR-2024-0613 상품 개정 반영
 *
 * @author 누리생명 정보계시스템 개발팀 (조은비)
 * @since 2017.01.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("gvAccessGrantMapper")
public interface GvAccessGrantMapper {

	/** 데이터권한 등록 */
	void registGvAccessGrant(GvAccessGrantVO vo) throws Exception;

	/** 데이터권한 수정 */
	void modifyGvAccessGrant(GvAccessGrantVO vo) throws Exception;

	/** 데이터권한 삭제 */
	void removeGvAccessGrant(GvAccessGrantVO vo) throws Exception;

	/** 데이터권한 상세조회 */
	GvAccessGrantVO retrieveGvAccessGrant(GvAccessGrantVO vo) throws Exception;

	/** 데이터권한 목록조회 */
	List<?> retrieveGvAccessGrantList(CmmDefaultVO searchVO) throws Exception;

	/** 데이터권한 목록 건수 */
	int retrieveGvAccessGrantListCnt(CmmDefaultVO searchVO);

}
