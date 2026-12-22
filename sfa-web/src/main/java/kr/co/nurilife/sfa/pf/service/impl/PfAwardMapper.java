package kr.co.nurilife.sfa.pf.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.pf.service.PfAwardVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PfAwardMapper.java
 * @Description : 시상 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.02     정수진         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (정수진)
 * @since 2015.07.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("pfAwardMapper")
public interface PfAwardMapper {

	/** 시상 등록 */
	void registPfAward(PfAwardVO vo) throws Exception;

	/** 시상 수정 */
	void modifyPfAward(PfAwardVO vo) throws Exception;

	/** 시상 삭제 */
	void removePfAward(PfAwardVO vo) throws Exception;

	/** 시상 상세조회 */
	PfAwardVO retrievePfAward(PfAwardVO vo) throws Exception;

	/** 시상 목록조회 */
	List<?> retrievePfAwardList(CmmDefaultVO searchVO) throws Exception;

	/** 시상 목록 건수 */
	int retrievePfAwardListCnt(CmmDefaultVO searchVO);

}
