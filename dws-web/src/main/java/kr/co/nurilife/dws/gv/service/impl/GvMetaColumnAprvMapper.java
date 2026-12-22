package kr.co.nurilife.dws.gv.service.impl;

import java.util.List;

import kr.co.nurilife.dws.gv.service.GvMetaColumnAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : GvMetaColumnAprvMapper.java
 * @Description : 컬럼메타 결재 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.10     박지영         최초생성
 * @ 2021.06.12     윤태식         CSR-2021-0592 화면 항목 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (박지영)
 * @since 2017.01.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("gvMetaColumnAprvMapper")
public interface GvMetaColumnAprvMapper {

	/** 컬럼메타 결재 등록 */
	void registGvMetaColumnAprv(GvMetaColumnAprvVO vo) throws Exception;

	/** 컬럼메타 결재 수정 */
	void modifyGvMetaColumnAprv(GvMetaColumnAprvVO vo) throws Exception;

	/** 컬럼메타 결재 삭제 */
	void removeGvMetaColumnAprv(GvMetaColumnAprvVO vo) throws Exception;

	/** 컬럼메타 결재 상세조회 */
	GvMetaColumnAprvVO retrieveGvMetaColumnAprv(GvMetaColumnAprvVO vo) throws Exception;

	/** 컬럼메타 결재 목록조회 */
	List<?> retrieveGvMetaColumnAprvList(CmmDefaultVO searchVO) throws Exception;

	/** 컬럼메타 결재 목록 건수 */
	int retrieveGvMetaColumnAprvListCnt(CmmDefaultVO searchVO);

}
