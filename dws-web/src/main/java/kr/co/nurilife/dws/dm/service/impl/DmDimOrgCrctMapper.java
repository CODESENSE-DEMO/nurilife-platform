package kr.co.nurilife.dws.dm.service.impl;

import java.util.List;

import kr.co.nurilife.dws.dm.service.DmDimOrgCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : DmDimOrgCrctMapper.java
 * @Description : 조직차원 정정 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.06     서준호         최초생성
 * @ 2018.08.13     서준호         CSR-2018-0434 컬럼 추가에 따른 수정
 * @ 2024.01.05     임재현         CSR-2024-0358 권한 체크 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (서준호)
 * @since 2017.01.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("dmDimOrgCrctMapper")
public interface DmDimOrgCrctMapper {

	/** 조직차원 정정 등록 */
	void registDmDimOrgCrct(DmDimOrgCrctVO vo) throws Exception;

	/** 조직차원 정정 수정 */
	void modifyDmDimOrgCrct(DmDimOrgCrctVO vo) throws Exception;

	/** 조직차원 정정 삭제 */
	void removeDmDimOrgCrct(DmDimOrgCrctVO vo) throws Exception;

	/** 조직차원 정정 상세조회 */
	DmDimOrgCrctVO retrieveDmDimOrgCrct(DmDimOrgCrctVO vo) throws Exception;

	/** 조직차원 정정 목록조회 */
	List<?> retrieveDmDimOrgCrctList(CmmDefaultVO searchVO) throws Exception;

	/** 조직차원 정정 목록 건수 */
	int retrieveDmDimOrgCrctListCnt(CmmDefaultVO searchVO);

}
