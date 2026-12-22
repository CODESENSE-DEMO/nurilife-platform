package kr.co.nurilife.sfa.pf.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.pf.service.PfAwardAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PfAwardAtchMapper.java
 * @Description : 시상 첨부 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.09     한승우         최초생성
 * @ 2017.04.11     윤태식         CSR-2017-0693 권한 체크 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (한승우)
 * @since 2015.07.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("pfAwardAtchMapper")
public interface PfAwardAtchMapper {

	/** 시상 첨부 등록 */
	void registPfAwardAtch(PfAwardAtchVO vo) throws Exception;

	/** 시상 첨부 수정 */
	void modifyPfAwardAtch(PfAwardAtchVO vo) throws Exception;

	/** 시상 첨부 삭제 */
	void removePfAwardAtch(PfAwardAtchVO vo) throws Exception;

	/** 시상 첨부 상세조회 */
	PfAwardAtchVO retrievePfAwardAtch(PfAwardAtchVO vo) throws Exception;

	/** 시상 첨부 목록조회 */
	List<?> retrievePfAwardAtchList(CmmDefaultVO searchVO) throws Exception;

	/** 시상 첨부 목록 건수 */
	int retrievePfAwardAtchListCnt(CmmDefaultVO searchVO);

}
