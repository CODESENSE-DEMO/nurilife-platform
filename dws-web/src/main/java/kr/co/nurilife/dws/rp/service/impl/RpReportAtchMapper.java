package kr.co.nurilife.dws.rp.service.impl;

import java.util.List;

import kr.co.nurilife.dws.rp.service.RpReportAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RpReportAtchMapper.java
 * @Description : 정형보고서 첨부 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.11     신미경         최초생성
 * @ 2018.02.03     박지영         CSR-2018-0766 금감원 지적사항 반영
 * @ 2019.06.23     임재현         CSR-2019-0345 개인정보 마스킹 적용
 * @ 2021.07.05     조은비         CSR-2021-0014 개인정보 마스킹 적용
 *
 * @author 누리생명 정보계시스템 개발팀 (신미경)
 * @since 2017.01.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rpReportAtchMapper")
public interface RpReportAtchMapper {

	/** 정형보고서 첨부 등록 */
	void registRpReportAtch(RpReportAtchVO vo) throws Exception;

	/** 정형보고서 첨부 수정 */
	void modifyRpReportAtch(RpReportAtchVO vo) throws Exception;

	/** 정형보고서 첨부 삭제 */
	void removeRpReportAtch(RpReportAtchVO vo) throws Exception;

	/** 정형보고서 첨부 상세조회 */
	RpReportAtchVO retrieveRpReportAtch(RpReportAtchVO vo) throws Exception;

	/** 정형보고서 첨부 목록조회 */
	List<?> retrieveRpReportAtchList(CmmDefaultVO searchVO) throws Exception;

	/** 정형보고서 첨부 목록 건수 */
	int retrieveRpReportAtchListCnt(CmmDefaultVO searchVO);

}
