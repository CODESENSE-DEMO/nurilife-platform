package kr.co.nurilife.sfa.cm.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.cm.service.CmEventAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : CmEventAtchMapper.java
 * @Description : 고객이벤트 첨부 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.07     한승우         최초생성
 * @ 2020.05.28     박지영         CSR-2020-0134 조회조건 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (한승우)
 * @since 2015.07.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("cmEventAtchMapper")
public interface CmEventAtchMapper {

	/** 고객이벤트 첨부 등록 */
	void registCmEventAtch(CmEventAtchVO vo) throws Exception;

	/** 고객이벤트 첨부 수정 */
	void modifyCmEventAtch(CmEventAtchVO vo) throws Exception;

	/** 고객이벤트 첨부 삭제 */
	void removeCmEventAtch(CmEventAtchVO vo) throws Exception;

	/** 고객이벤트 첨부 상세조회 */
	CmEventAtchVO retrieveCmEventAtch(CmEventAtchVO vo) throws Exception;

	/** 고객이벤트 첨부 목록조회 */
	List<?> retrieveCmEventAtchList(CmmDefaultVO searchVO) throws Exception;

	/** 고객이벤트 첨부 목록 건수 */
	int retrieveCmEventAtchListCnt(CmmDefaultVO searchVO);

}
