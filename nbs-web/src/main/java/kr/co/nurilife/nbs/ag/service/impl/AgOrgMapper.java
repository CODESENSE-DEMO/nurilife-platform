package kr.co.nurilife.nbs.ag.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.ag.service.AgOrgVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : AgOrgMapper.java
 * @Description : 모집조직 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.04     권혁진         최초생성
 * @ 2019.04.08     강민호         CSR-2019-0706 페이징 오류 수정
 * @ 2020.06.04     박지영         CSR-2020-0461 상품 개정 반영
 *
 * @author 누리생명 신계약시스템 구축 TF (권혁진)
 * @since 2016.05.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("agOrgMapper")
public interface AgOrgMapper {

	/** 모집조직 등록 */
	void registAgOrg(AgOrgVO vo) throws Exception;

	/** 모집조직 수정 */
	void modifyAgOrg(AgOrgVO vo) throws Exception;

	/** 모집조직 삭제 */
	void removeAgOrg(AgOrgVO vo) throws Exception;

	/** 모집조직 상세조회 */
	AgOrgVO retrieveAgOrg(AgOrgVO vo) throws Exception;

	/** 모집조직 목록조회 */
	List<?> retrieveAgOrgList(CmmDefaultVO searchVO) throws Exception;

	/** 모집조직 목록 건수 */
	int retrieveAgOrgListCnt(CmmDefaultVO searchVO);

}
