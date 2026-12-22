package kr.co.nurilife.cpt.sc.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.sc.service.ScLoginLogVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : ScLoginLogMapper.java
 * @Description : 로그인기록 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.12     정수진         최초생성
 * @ 2019.05.24     이정민         CSR-2019-0382 상품 개정 반영
 *
 * @author 누리생명 고객포털 개발팀 (정수진)
 * @since 2018.03.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("scLoginLogMapper")
public interface ScLoginLogMapper {

	/** 로그인기록 등록 */
	void registScLoginLog(ScLoginLogVO vo) throws Exception;

	/** 로그인기록 수정 */
	void modifyScLoginLog(ScLoginLogVO vo) throws Exception;

	/** 로그인기록 삭제 */
	void removeScLoginLog(ScLoginLogVO vo) throws Exception;

	/** 로그인기록 상세조회 */
	ScLoginLogVO retrieveScLoginLog(ScLoginLogVO vo) throws Exception;

	/** 로그인기록 목록조회 */
	List<?> retrieveScLoginLogList(CmmDefaultVO searchVO) throws Exception;

	/** 로그인기록 목록 건수 */
	int retrieveScLoginLogListCnt(CmmDefaultVO searchVO);

}
