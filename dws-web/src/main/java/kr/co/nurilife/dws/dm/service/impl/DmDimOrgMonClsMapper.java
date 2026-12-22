package kr.co.nurilife.dws.dm.service.impl;

import java.util.List;

import kr.co.nurilife.dws.dm.service.DmDimOrgMonClsVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : DmDimOrgMonClsMapper.java
 * @Description : 조직차원 월마감 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.08     한승우         최초생성
 * @ 2019.03.28     강민호         CSR-2019-0002 정렬순서 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (한승우)
 * @since 2017.01.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("dmDimOrgMonClsMapper")
public interface DmDimOrgMonClsMapper {

	/** 조직차원 월마감 등록 */
	void registDmDimOrgMonCls(DmDimOrgMonClsVO vo) throws Exception;

	/** 조직차원 월마감 수정 */
	void modifyDmDimOrgMonCls(DmDimOrgMonClsVO vo) throws Exception;

	/** 조직차원 월마감 삭제 */
	void removeDmDimOrgMonCls(DmDimOrgMonClsVO vo) throws Exception;

	/** 조직차원 월마감 상세조회 */
	DmDimOrgMonClsVO retrieveDmDimOrgMonCls(DmDimOrgMonClsVO vo) throws Exception;

	/** 조직차원 월마감 목록조회 */
	List<?> retrieveDmDimOrgMonClsList(CmmDefaultVO searchVO) throws Exception;

	/** 조직차원 월마감 목록 건수 */
	int retrieveDmDimOrgMonClsListCnt(CmmDefaultVO searchVO);

}
