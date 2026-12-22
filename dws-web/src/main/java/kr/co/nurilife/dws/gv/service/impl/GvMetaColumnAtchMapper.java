package kr.co.nurilife.dws.gv.service.impl;

import java.util.List;

import kr.co.nurilife.dws.gv.service.GvMetaColumnAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : GvMetaColumnAtchMapper.java
 * @Description : 컬럼메타 첨부 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.22     권혁진         최초생성
 * @ 2018.10.07     이정민         CSR-2018-0120 차세대 전환 대응
 * @ 2019.04.10     조은비         CSR-2019-0241 화면 항목 변경
 * @ 2022.12.21     권혁진         CSR-2022-0601 화면 항목 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (권혁진)
 * @since 2017.01.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("gvMetaColumnAtchMapper")
public interface GvMetaColumnAtchMapper {

	/** 컬럼메타 첨부 등록 */
	void registGvMetaColumnAtch(GvMetaColumnAtchVO vo) throws Exception;

	/** 컬럼메타 첨부 수정 */
	void modifyGvMetaColumnAtch(GvMetaColumnAtchVO vo) throws Exception;

	/** 컬럼메타 첨부 삭제 */
	void removeGvMetaColumnAtch(GvMetaColumnAtchVO vo) throws Exception;

	/** 컬럼메타 첨부 상세조회 */
	GvMetaColumnAtchVO retrieveGvMetaColumnAtch(GvMetaColumnAtchVO vo) throws Exception;

	/** 컬럼메타 첨부 목록조회 */
	List<?> retrieveGvMetaColumnAtchList(CmmDefaultVO searchVO) throws Exception;

	/** 컬럼메타 첨부 목록 건수 */
	int retrieveGvMetaColumnAtchListCnt(CmmDefaultVO searchVO);

}
