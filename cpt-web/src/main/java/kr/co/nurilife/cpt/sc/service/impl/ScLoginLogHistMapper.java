package kr.co.nurilife.cpt.sc.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.sc.service.ScLoginLogHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : ScLoginLogHistMapper.java
 * @Description : 로그인기록 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.05     최동욱         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (최동욱)
 * @since 2018.03.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("scLoginLogHistMapper")
public interface ScLoginLogHistMapper {

	/** 로그인기록 변경이력 등록 */
	void registScLoginLogHist(ScLoginLogHistVO vo) throws Exception;

	/** 로그인기록 변경이력 수정 */
	void modifyScLoginLogHist(ScLoginLogHistVO vo) throws Exception;

	/** 로그인기록 변경이력 삭제 */
	void removeScLoginLogHist(ScLoginLogHistVO vo) throws Exception;

	/** 로그인기록 변경이력 상세조회 */
	ScLoginLogHistVO retrieveScLoginLogHist(ScLoginLogHistVO vo) throws Exception;

	/** 로그인기록 변경이력 목록조회 */
	List<?> retrieveScLoginLogHistList(CmmDefaultVO searchVO) throws Exception;

	/** 로그인기록 변경이력 목록 건수 */
	int retrieveScLoginLogHistListCnt(CmmDefaultVO searchVO);

}
