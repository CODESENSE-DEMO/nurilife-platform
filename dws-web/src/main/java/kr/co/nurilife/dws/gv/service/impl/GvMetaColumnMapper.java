package kr.co.nurilife.dws.gv.service.impl;

import java.util.List;

import kr.co.nurilife.dws.gv.service.GvMetaColumnVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : GvMetaColumnMapper.java
 * @Description : 컬럼메타 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.26     김성훈         최초생성
 * @ 2023.01.07     오지은         CSR-2023-0511 상품 개정 반영
 * @ 2023.12.06     신미경         CSR-2023-0548 신규 상품 대응
 *
 * @author 누리생명 정보계시스템 개발팀 (김성훈)
 * @since 2017.01.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("gvMetaColumnMapper")
public interface GvMetaColumnMapper {

	/** 컬럼메타 등록 */
	void registGvMetaColumn(GvMetaColumnVO vo) throws Exception;

	/** 컬럼메타 수정 */
	void modifyGvMetaColumn(GvMetaColumnVO vo) throws Exception;

	/** 컬럼메타 삭제 */
	void removeGvMetaColumn(GvMetaColumnVO vo) throws Exception;

	/** 컬럼메타 상세조회 */
	GvMetaColumnVO retrieveGvMetaColumn(GvMetaColumnVO vo) throws Exception;

	/** 컬럼메타 목록조회 */
	List<?> retrieveGvMetaColumnList(CmmDefaultVO searchVO) throws Exception;

	/** 컬럼메타 목록 건수 */
	int retrieveGvMetaColumnListCnt(CmmDefaultVO searchVO);

}
