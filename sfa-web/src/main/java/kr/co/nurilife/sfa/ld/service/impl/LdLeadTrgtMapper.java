package kr.co.nurilife.sfa.ld.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.ld.service.LdLeadTrgtVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : LdLeadTrgtMapper.java
 * @Description : 가망고객 처리대상 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.22     이정민         최초생성
 * @ 2022.04.25     권혁진         CSR-2022-0580 권한 체크 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (이정민)
 * @since 2015.07.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("ldLeadTrgtMapper")
public interface LdLeadTrgtMapper {

	/** 가망고객 처리대상 등록 */
	void registLdLeadTrgt(LdLeadTrgtVO vo) throws Exception;

	/** 가망고객 처리대상 수정 */
	void modifyLdLeadTrgt(LdLeadTrgtVO vo) throws Exception;

	/** 가망고객 처리대상 삭제 */
	void removeLdLeadTrgt(LdLeadTrgtVO vo) throws Exception;

	/** 가망고객 처리대상 상세조회 */
	LdLeadTrgtVO retrieveLdLeadTrgt(LdLeadTrgtVO vo) throws Exception;

	/** 가망고객 처리대상 목록조회 */
	List<?> retrieveLdLeadTrgtList(CmmDefaultVO searchVO) throws Exception;

	/** 가망고객 처리대상 목록 건수 */
	int retrieveLdLeadTrgtListCnt(CmmDefaultVO searchVO);

}
