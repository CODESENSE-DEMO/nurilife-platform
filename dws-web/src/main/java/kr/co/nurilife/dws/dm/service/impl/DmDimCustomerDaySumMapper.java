package kr.co.nurilife.dws.dm.service.impl;

import java.util.List;

import kr.co.nurilife.dws.dm.service.DmDimCustomerDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : DmDimCustomerDaySumMapper.java
 * @Description : 고객차원 일집계 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.02     박지영         최초생성
 * @ 2019.06.12     한승우         CSR-2019-0799 검색조건 기본값 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (박지영)
 * @since 2017.01.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("dmDimCustomerDaySumMapper")
public interface DmDimCustomerDaySumMapper {

	/** 고객차원 일집계 등록 */
	void registDmDimCustomerDaySum(DmDimCustomerDaySumVO vo) throws Exception;

	/** 고객차원 일집계 수정 */
	void modifyDmDimCustomerDaySum(DmDimCustomerDaySumVO vo) throws Exception;

	/** 고객차원 일집계 삭제 */
	void removeDmDimCustomerDaySum(DmDimCustomerDaySumVO vo) throws Exception;

	/** 고객차원 일집계 상세조회 */
	DmDimCustomerDaySumVO retrieveDmDimCustomerDaySum(DmDimCustomerDaySumVO vo) throws Exception;

	/** 고객차원 일집계 목록조회 */
	List<?> retrieveDmDimCustomerDaySumList(CmmDefaultVO searchVO) throws Exception;

	/** 고객차원 일집계 목록 건수 */
	int retrieveDmDimCustomerDaySumListCnt(CmmDefaultVO searchVO);

}
