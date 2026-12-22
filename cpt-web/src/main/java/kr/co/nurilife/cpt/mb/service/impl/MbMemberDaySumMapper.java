package kr.co.nurilife.cpt.mb.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.mb.service.MbMemberDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : MbMemberDaySumMapper.java
 * @Description : 포털회원 일집계 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.19     이정민         최초생성
 * @ 2021.01.26     강민호         CSR-2021-0702 컬럼 추가에 따른 수정
 * @ 2021.10.23     정수진         CSR-2021-0803 금감원 지적사항 반영
 * @ 2022.09.24     오지은         CSR-2022-0378 상품 개정 반영
 * @ 2024.04.06     한승우         CSR-2024-0836 금감원 지적사항 반영
 *
 * @author 누리생명 고객포털 개발팀 (이정민)
 * @since 2018.03.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("mbMemberDaySumMapper")
public interface MbMemberDaySumMapper {

	/** 포털회원 일집계 등록 */
	void registMbMemberDaySum(MbMemberDaySumVO vo) throws Exception;

	/** 포털회원 일집계 수정 */
	void modifyMbMemberDaySum(MbMemberDaySumVO vo) throws Exception;

	/** 포털회원 일집계 삭제 */
	void removeMbMemberDaySum(MbMemberDaySumVO vo) throws Exception;

	/** 포털회원 일집계 상세조회 */
	MbMemberDaySumVO retrieveMbMemberDaySum(MbMemberDaySumVO vo) throws Exception;

	/** 포털회원 일집계 목록조회 */
	List<?> retrieveMbMemberDaySumList(CmmDefaultVO searchVO) throws Exception;

	/** 포털회원 일집계 목록 건수 */
	int retrieveMbMemberDaySumListCnt(CmmDefaultVO searchVO);

}
