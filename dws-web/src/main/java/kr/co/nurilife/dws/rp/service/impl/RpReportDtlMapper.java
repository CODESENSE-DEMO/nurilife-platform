package kr.co.nurilife.dws.rp.service.impl;

import java.util.List;

import kr.co.nurilife.dws.rp.service.RpReportDtlVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RpReportDtlMapper.java
 * @Description : 정형보고서 상세 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.06     서준호         최초생성
 * @ 2019.12.17     최동욱         CSR-2019-0280 차세대 전환 대응
 * @ 2019.12.24     정수진         CSR-2019-0721 컬럼 추가에 따른 수정
 * @ 2022.12.22     한승우         CSR-2022-0286 신규 상품 대응
 * @ 2024.01.25     신미경         CSR-2024-0225 차세대 전환 대응
 *
 * @author 누리생명 정보계시스템 개발팀 (서준호)
 * @since 2017.01.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rpReportDtlMapper")
public interface RpReportDtlMapper {

	/** 정형보고서 상세 등록 */
	void registRpReportDtl(RpReportDtlVO vo) throws Exception;

	/** 정형보고서 상세 수정 */
	void modifyRpReportDtl(RpReportDtlVO vo) throws Exception;

	/** 정형보고서 상세 삭제 */
	void removeRpReportDtl(RpReportDtlVO vo) throws Exception;

	/** 정형보고서 상세 상세조회 */
	RpReportDtlVO retrieveRpReportDtl(RpReportDtlVO vo) throws Exception;

	/** 정형보고서 상세 목록조회 */
	List<?> retrieveRpReportDtlList(CmmDefaultVO searchVO) throws Exception;

	/** 정형보고서 상세 목록 건수 */
	int retrieveRpReportDtlListCnt(CmmDefaultVO searchVO);

}
