package kr.co.nurilife.dws.rp.service.impl;

import java.util.List;

import kr.co.nurilife.dws.rp.service.RpReportAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RpReportAprvMapper.java
 * @Description : 정형보고서 결재 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.14     황보람         최초생성
 * @ 2019.01.04     황보람         CSR-2019-0518 예외처리 보완
 * @ 2021.11.12     황보람         CSR-2021-0123 정렬순서 변경
 * @ 2022.10.06     오지은         CSR-2022-0720 조회조건 추가
 * @ 2023.08.22     박지영         CSR-2023-0644 컬럼 추가에 따른 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (황보람)
 * @since 2017.01.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rpReportAprvMapper")
public interface RpReportAprvMapper {

	/** 정형보고서 결재 등록 */
	void registRpReportAprv(RpReportAprvVO vo) throws Exception;

	/** 정형보고서 결재 수정 */
	void modifyRpReportAprv(RpReportAprvVO vo) throws Exception;

	/** 정형보고서 결재 삭제 */
	void removeRpReportAprv(RpReportAprvVO vo) throws Exception;

	/** 정형보고서 결재 상세조회 */
	RpReportAprvVO retrieveRpReportAprv(RpReportAprvVO vo) throws Exception;

	/** 정형보고서 결재 목록조회 */
	List<?> retrieveRpReportAprvList(CmmDefaultVO searchVO) throws Exception;

	/** 정형보고서 결재 목록 건수 */
	int retrieveRpReportAprvListCnt(CmmDefaultVO searchVO);

}
