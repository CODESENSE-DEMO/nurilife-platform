package kr.co.nurilife.dws.rp.service.impl;

import java.util.List;

import kr.co.nurilife.dws.rp.service.RpRegulatoryErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RpRegulatoryErrMapper.java
 * @Description : 감독보고 오류 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.15     오지은         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (오지은)
 * @since 2017.01.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rpRegulatoryErrMapper")
public interface RpRegulatoryErrMapper {

	/** 감독보고 오류 등록 */
	void registRpRegulatoryErr(RpRegulatoryErrVO vo) throws Exception;

	/** 감독보고 오류 수정 */
	void modifyRpRegulatoryErr(RpRegulatoryErrVO vo) throws Exception;

	/** 감독보고 오류 삭제 */
	void removeRpRegulatoryErr(RpRegulatoryErrVO vo) throws Exception;

	/** 감독보고 오류 상세조회 */
	RpRegulatoryErrVO retrieveRpRegulatoryErr(RpRegulatoryErrVO vo) throws Exception;

	/** 감독보고 오류 목록조회 */
	List<?> retrieveRpRegulatoryErrList(CmmDefaultVO searchVO) throws Exception;

	/** 감독보고 오류 목록 건수 */
	int retrieveRpRegulatoryErrListCnt(CmmDefaultVO searchVO);

}
