package kr.co.nurilife.dws.gv.service.impl;

import java.util.List;

import kr.co.nurilife.dws.gv.service.GvMetaColumnCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : GvMetaColumnCrctMapper.java
 * @Description : 컬럼메타 정정 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.15     황보람         최초생성
 * @ 2018.04.18     한승우         CSR-2018-0771 조회조건 추가
 * @ 2019.06.27     정수진         CSR-2019-0605 검색조건 기본값 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (황보람)
 * @since 2017.01.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("gvMetaColumnCrctMapper")
public interface GvMetaColumnCrctMapper {

	/** 컬럼메타 정정 등록 */
	void registGvMetaColumnCrct(GvMetaColumnCrctVO vo) throws Exception;

	/** 컬럼메타 정정 수정 */
	void modifyGvMetaColumnCrct(GvMetaColumnCrctVO vo) throws Exception;

	/** 컬럼메타 정정 삭제 */
	void removeGvMetaColumnCrct(GvMetaColumnCrctVO vo) throws Exception;

	/** 컬럼메타 정정 상세조회 */
	GvMetaColumnCrctVO retrieveGvMetaColumnCrct(GvMetaColumnCrctVO vo) throws Exception;

	/** 컬럼메타 정정 목록조회 */
	List<?> retrieveGvMetaColumnCrctList(CmmDefaultVO searchVO) throws Exception;

	/** 컬럼메타 정정 목록 건수 */
	int retrieveGvMetaColumnCrctListCnt(CmmDefaultVO searchVO);

}
