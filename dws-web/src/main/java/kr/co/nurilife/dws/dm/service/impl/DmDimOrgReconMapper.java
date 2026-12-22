package kr.co.nurilife.dws.dm.service.impl;

import java.util.List;

import kr.co.nurilife.dws.dm.service.DmDimOrgReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : DmDimOrgReconMapper.java
 * @Description : 조직차원 대사 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.10     황보람         최초생성
 * @ 2019.05.05     이정민         CSR-2019-0364 차세대 전환 대응
 * @ 2022.04.07     신미경         CSR-2022-0361 차세대 전환 대응
 *
 * @author 누리생명 정보계시스템 개발팀 (황보람)
 * @since 2017.01.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("dmDimOrgReconMapper")
public interface DmDimOrgReconMapper {

	/** 조직차원 대사 등록 */
	void registDmDimOrgRecon(DmDimOrgReconVO vo) throws Exception;

	/** 조직차원 대사 수정 */
	void modifyDmDimOrgRecon(DmDimOrgReconVO vo) throws Exception;

	/** 조직차원 대사 삭제 */
	void removeDmDimOrgRecon(DmDimOrgReconVO vo) throws Exception;

	/** 조직차원 대사 상세조회 */
	DmDimOrgReconVO retrieveDmDimOrgRecon(DmDimOrgReconVO vo) throws Exception;

	/** 조직차원 대사 목록조회 */
	List<?> retrieveDmDimOrgReconList(CmmDefaultVO searchVO) throws Exception;

	/** 조직차원 대사 목록 건수 */
	int retrieveDmDimOrgReconListCnt(CmmDefaultVO searchVO);

}
