package kr.co.nurilife.dws.rp.service.impl;

import java.util.List;

import kr.co.nurilife.dws.rp.service.RpReportVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RpReportMapper.java
 * @Description : 정형보고서 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.18     강민호         최초생성
 * @ 2020.12.06     최동욱         CSR-2020-0254 차세대 전환 대응
 *
 * @author 누리생명 정보계시스템 개발팀 (강민호)
 * @since 2017.01.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rpReportMapper")
public interface RpReportMapper {

	/** 정형보고서 등록 */
	void registRpReport(RpReportVO vo) throws Exception;

	/** 정형보고서 수정 */
	void modifyRpReport(RpReportVO vo) throws Exception;

	/** 정형보고서 삭제 */
	void removeRpReport(RpReportVO vo) throws Exception;

	/** 정형보고서 상세조회 */
	RpReportVO retrieveRpReport(RpReportVO vo) throws Exception;

	/** 정형보고서 목록조회 */
	List<?> retrieveRpReportList(CmmDefaultVO searchVO) throws Exception;

	/** 정형보고서 목록 건수 */
	int retrieveRpReportListCnt(CmmDefaultVO searchVO);

}
