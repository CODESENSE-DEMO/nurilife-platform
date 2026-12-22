package kr.co.nurilife.dws.dm.service.impl;

import java.util.List;

import kr.co.nurilife.dws.dm.service.DmDimCustomerCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : DmDimCustomerCrctMapper.java
 * @Description : 고객차원 정정 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.13     윤태식         최초생성
 * @ 2022.04.11     오지은         CSR-2022-0594 운영 오류 수정
 * @ 2023.02.28     장혜린         CSR-2023-0559 정렬순서 변경
 * @ 2023.06.03     최동욱         CSR-2023-0028 컬럼 추가에 따른 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (윤태식)
 * @since 2017.01.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("dmDimCustomerCrctMapper")
public interface DmDimCustomerCrctMapper {

	/** 고객차원 정정 등록 */
	void registDmDimCustomerCrct(DmDimCustomerCrctVO vo) throws Exception;

	/** 고객차원 정정 수정 */
	void modifyDmDimCustomerCrct(DmDimCustomerCrctVO vo) throws Exception;

	/** 고객차원 정정 삭제 */
	void removeDmDimCustomerCrct(DmDimCustomerCrctVO vo) throws Exception;

	/** 고객차원 정정 상세조회 */
	DmDimCustomerCrctVO retrieveDmDimCustomerCrct(DmDimCustomerCrctVO vo) throws Exception;

	/** 고객차원 정정 목록조회 */
	List<?> retrieveDmDimCustomerCrctList(CmmDefaultVO searchVO) throws Exception;

	/** 고객차원 정정 목록 건수 */
	int retrieveDmDimCustomerCrctListCnt(CmmDefaultVO searchVO);

}
