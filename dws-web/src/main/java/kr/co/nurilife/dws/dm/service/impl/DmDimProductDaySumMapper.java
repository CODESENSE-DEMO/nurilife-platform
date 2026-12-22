package kr.co.nurilife.dws.dm.service.impl;

import java.util.List;

import kr.co.nurilife.dws.dm.service.DmDimProductDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : DmDimProductDaySumMapper.java
 * @Description : 상품차원 일집계 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.02     이정민         최초생성
 * @ 2018.01.23     조은비         CSR-2018-0407 예외처리 보완
 * @ 2018.09.02     한승우         CSR-2018-0656 금감원 지적사항 반영
 * @ 2022.02.16     장혜린         CSR-2022-0851 화면 항목 변경
 * @ 2022.08.21     서준호         CSR-2022-0138 검색조건 기본값 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (이정민)
 * @since 2017.01.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("dmDimProductDaySumMapper")
public interface DmDimProductDaySumMapper {

	/** 상품차원 일집계 등록 */
	void registDmDimProductDaySum(DmDimProductDaySumVO vo) throws Exception;

	/** 상품차원 일집계 수정 */
	void modifyDmDimProductDaySum(DmDimProductDaySumVO vo) throws Exception;

	/** 상품차원 일집계 삭제 */
	void removeDmDimProductDaySum(DmDimProductDaySumVO vo) throws Exception;

	/** 상품차원 일집계 상세조회 */
	DmDimProductDaySumVO retrieveDmDimProductDaySum(DmDimProductDaySumVO vo) throws Exception;

	/** 상품차원 일집계 목록조회 */
	List<?> retrieveDmDimProductDaySumList(CmmDefaultVO searchVO) throws Exception;

	/** 상품차원 일집계 목록 건수 */
	int retrieveDmDimProductDaySumListCnt(CmmDefaultVO searchVO);

}
