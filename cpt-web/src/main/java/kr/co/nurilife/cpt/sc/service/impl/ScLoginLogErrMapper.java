package kr.co.nurilife.cpt.sc.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.sc.service.ScLoginLogErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : ScLoginLogErrMapper.java
 * @Description : 로그인기록 오류 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.23     조은비         최초생성
 * @ 2022.06.13     강민호         CSR-2022-0254 페이징 오류 수정
 *
 * @author 누리생명 고객포털 개발팀 (조은비)
 * @since 2018.03.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("scLoginLogErrMapper")
public interface ScLoginLogErrMapper {

	/** 로그인기록 오류 등록 */
	void registScLoginLogErr(ScLoginLogErrVO vo) throws Exception;

	/** 로그인기록 오류 수정 */
	void modifyScLoginLogErr(ScLoginLogErrVO vo) throws Exception;

	/** 로그인기록 오류 삭제 */
	void removeScLoginLogErr(ScLoginLogErrVO vo) throws Exception;

	/** 로그인기록 오류 상세조회 */
	ScLoginLogErrVO retrieveScLoginLogErr(ScLoginLogErrVO vo) throws Exception;

	/** 로그인기록 오류 목록조회 */
	List<?> retrieveScLoginLogErrList(CmmDefaultVO searchVO) throws Exception;

	/** 로그인기록 오류 목록 건수 */
	int retrieveScLoginLogErrListCnt(CmmDefaultVO searchVO);

}
