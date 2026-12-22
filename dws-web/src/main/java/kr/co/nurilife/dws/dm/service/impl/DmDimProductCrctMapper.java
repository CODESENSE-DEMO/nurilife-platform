package kr.co.nurilife.dws.dm.service.impl;

import java.util.List;

import kr.co.nurilife.dws.dm.service.DmDimProductCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : DmDimProductCrctMapper.java
 * @Description : 상품차원 정정 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.28     이정민         최초생성
 * @ 2018.09.22     서준호         CSR-2018-0464 권한 체크 추가
 * @ 2019.02.14     강민호         CSR-2019-0411 권한 체크 추가
 * @ 2020.04.23     신미경         CSR-2020-0802 조회조건 추가
 * @ 2022.06.13     임재현         CSR-2022-0209 개인정보 마스킹 적용
 *
 * @author 누리생명 정보계시스템 개발팀 (이정민)
 * @since 2017.01.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("dmDimProductCrctMapper")
public interface DmDimProductCrctMapper {

	/** 상품차원 정정 등록 */
	void registDmDimProductCrct(DmDimProductCrctVO vo) throws Exception;

	/** 상품차원 정정 수정 */
	void modifyDmDimProductCrct(DmDimProductCrctVO vo) throws Exception;

	/** 상품차원 정정 삭제 */
	void removeDmDimProductCrct(DmDimProductCrctVO vo) throws Exception;

	/** 상품차원 정정 상세조회 */
	DmDimProductCrctVO retrieveDmDimProductCrct(DmDimProductCrctVO vo) throws Exception;

	/** 상품차원 정정 목록조회 */
	List<?> retrieveDmDimProductCrctList(CmmDefaultVO searchVO) throws Exception;

	/** 상품차원 정정 목록 건수 */
	int retrieveDmDimProductCrctListCnt(CmmDefaultVO searchVO);

}
