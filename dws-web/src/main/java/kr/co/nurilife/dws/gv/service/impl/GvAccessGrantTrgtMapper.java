package kr.co.nurilife.dws.gv.service.impl;

import java.util.List;

import kr.co.nurilife.dws.gv.service.GvAccessGrantTrgtVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : GvAccessGrantTrgtMapper.java
 * @Description : 데이터권한 처리대상 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.07     박지영         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (박지영)
 * @since 2017.01.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("gvAccessGrantTrgtMapper")
public interface GvAccessGrantTrgtMapper {

	/** 데이터권한 처리대상 등록 */
	void registGvAccessGrantTrgt(GvAccessGrantTrgtVO vo) throws Exception;

	/** 데이터권한 처리대상 수정 */
	void modifyGvAccessGrantTrgt(GvAccessGrantTrgtVO vo) throws Exception;

	/** 데이터권한 처리대상 삭제 */
	void removeGvAccessGrantTrgt(GvAccessGrantTrgtVO vo) throws Exception;

	/** 데이터권한 처리대상 상세조회 */
	GvAccessGrantTrgtVO retrieveGvAccessGrantTrgt(GvAccessGrantTrgtVO vo) throws Exception;

	/** 데이터권한 처리대상 목록조회 */
	List<?> retrieveGvAccessGrantTrgtList(CmmDefaultVO searchVO) throws Exception;

	/** 데이터권한 처리대상 목록 건수 */
	int retrieveGvAccessGrantTrgtListCnt(CmmDefaultVO searchVO);

}
