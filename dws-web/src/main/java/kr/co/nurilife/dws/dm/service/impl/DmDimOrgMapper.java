package kr.co.nurilife.dws.dm.service.impl;

import java.util.List;

import kr.co.nurilife.dws.dm.service.DmDimOrgVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : DmDimOrgMapper.java
 * @Description : 조직차원 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.01     강민호         최초생성
 * @ 2020.04.24     서준호         CSR-2020-0596 화면 항목 변경
 * @ 2024.04.08     서준호         CSR-2024-0557 정렬순서 변경
 * @ 2024.09.07     최동욱         CSR-2024-0505 운영 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (강민호)
 * @since 2017.01.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("dmDimOrgMapper")
public interface DmDimOrgMapper {

	/** 조직차원 등록 */
	void registDmDimOrg(DmDimOrgVO vo) throws Exception;

	/** 조직차원 수정 */
	void modifyDmDimOrg(DmDimOrgVO vo) throws Exception;

	/** 조직차원 삭제 */
	void removeDmDimOrg(DmDimOrgVO vo) throws Exception;

	/** 조직차원 상세조회 */
	DmDimOrgVO retrieveDmDimOrg(DmDimOrgVO vo) throws Exception;

	/** 조직차원 목록조회 */
	List<?> retrieveDmDimOrgList(CmmDefaultVO searchVO) throws Exception;

	/** 조직차원 목록 건수 */
	int retrieveDmDimOrgListCnt(CmmDefaultVO searchVO);

}
