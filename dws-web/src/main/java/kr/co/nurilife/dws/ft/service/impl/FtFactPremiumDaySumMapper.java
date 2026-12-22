package kr.co.nurilife.dws.ft.service.impl;

import java.util.List;

import kr.co.nurilife.dws.ft.service.FtFactPremiumDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : FtFactPremiumDaySumMapper.java
 * @Description : 수입보험료팩트 일집계 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.24     강민호         최초생성
 * @ 2020.04.26     이정민         CSR-2020-0216 개인정보 마스킹 적용
 * @ 2023.01.07     황보람         CSR-2023-0114 화면 항목 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (강민호)
 * @since 2017.01.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("ftFactPremiumDaySumMapper")
public interface FtFactPremiumDaySumMapper {

	/** 수입보험료팩트 일집계 등록 */
	void registFtFactPremiumDaySum(FtFactPremiumDaySumVO vo) throws Exception;

	/** 수입보험료팩트 일집계 수정 */
	void modifyFtFactPremiumDaySum(FtFactPremiumDaySumVO vo) throws Exception;

	/** 수입보험료팩트 일집계 삭제 */
	void removeFtFactPremiumDaySum(FtFactPremiumDaySumVO vo) throws Exception;

	/** 수입보험료팩트 일집계 상세조회 */
	FtFactPremiumDaySumVO retrieveFtFactPremiumDaySum(FtFactPremiumDaySumVO vo) throws Exception;

	/** 수입보험료팩트 일집계 목록조회 */
	List<?> retrieveFtFactPremiumDaySumList(CmmDefaultVO searchVO) throws Exception;

	/** 수입보험료팩트 일집계 목록 건수 */
	int retrieveFtFactPremiumDaySumListCnt(CmmDefaultVO searchVO);

}
