package kr.co.nurilife.dws.gv.service.impl;

import java.util.List;

import kr.co.nurilife.dws.gv.service.GvMetaColumnHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : GvMetaColumnHistMapper.java
 * @Description : 컬럼메타 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.25     김성훈         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (김성훈)
 * @since 2017.01.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("gvMetaColumnHistMapper")
public interface GvMetaColumnHistMapper {

	/** 컬럼메타 변경이력 등록 */
	void registGvMetaColumnHist(GvMetaColumnHistVO vo) throws Exception;

	/** 컬럼메타 변경이력 수정 */
	void modifyGvMetaColumnHist(GvMetaColumnHistVO vo) throws Exception;

	/** 컬럼메타 변경이력 삭제 */
	void removeGvMetaColumnHist(GvMetaColumnHistVO vo) throws Exception;

	/** 컬럼메타 변경이력 상세조회 */
	GvMetaColumnHistVO retrieveGvMetaColumnHist(GvMetaColumnHistVO vo) throws Exception;

	/** 컬럼메타 변경이력 목록조회 */
	List<?> retrieveGvMetaColumnHistList(CmmDefaultVO searchVO) throws Exception;

	/** 컬럼메타 변경이력 목록 건수 */
	int retrieveGvMetaColumnHistListCnt(CmmDefaultVO searchVO);

}
