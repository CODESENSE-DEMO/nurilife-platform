package kr.co.nurilife.dws.rp.service.impl;

import java.util.List;

import kr.co.nurilife.dws.rp.service.RpReportHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RpReportHistMapper.java
 * @Description : 정형보고서 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.07     오지은         최초생성
 * @ 2018.03.04     서준호         CSR-2018-0246 정렬순서 변경
 * @ 2020.11.10     임재현         CSR-2020-0394 개인정보 마스킹 적용
 * @ 2023.07.20     황보람         CSR-2023-0461 성능 개선(인덱스 힌트 추가)
 * @ 2024.11.04     박지영         CSR-2024-0274 페이징 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (오지은)
 * @since 2017.01.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rpReportHistMapper")
public interface RpReportHistMapper {

	/** 정형보고서 변경이력 등록 */
	void registRpReportHist(RpReportHistVO vo) throws Exception;

	/** 정형보고서 변경이력 수정 */
	void modifyRpReportHist(RpReportHistVO vo) throws Exception;

	/** 정형보고서 변경이력 삭제 */
	void removeRpReportHist(RpReportHistVO vo) throws Exception;

	/** 정형보고서 변경이력 상세조회 */
	RpReportHistVO retrieveRpReportHist(RpReportHistVO vo) throws Exception;

	/** 정형보고서 변경이력 목록조회 */
	List<?> retrieveRpReportHistList(CmmDefaultVO searchVO) throws Exception;

	/** 정형보고서 변경이력 목록 건수 */
	int retrieveRpReportHistListCnt(CmmDefaultVO searchVO);

}
