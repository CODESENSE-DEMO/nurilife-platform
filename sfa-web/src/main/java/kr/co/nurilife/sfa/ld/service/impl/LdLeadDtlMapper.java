package kr.co.nurilife.sfa.ld.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.ld.service.LdLeadDtlVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : LdLeadDtlMapper.java
 * @Description : 가망고객 상세 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.03     조은비         최초생성
 * @ 2018.12.21     권혁진         CSR-2018-0605 운영 오류 수정
 * @ 2022.11.23     윤태식         CSR-2022-0408 상품 개정 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (조은비)
 * @since 2015.07.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("ldLeadDtlMapper")
public interface LdLeadDtlMapper {

	/** 가망고객 상세 등록 */
	void registLdLeadDtl(LdLeadDtlVO vo) throws Exception;

	/** 가망고객 상세 수정 */
	void modifyLdLeadDtl(LdLeadDtlVO vo) throws Exception;

	/** 가망고객 상세 삭제 */
	void removeLdLeadDtl(LdLeadDtlVO vo) throws Exception;

	/** 가망고객 상세 상세조회 */
	LdLeadDtlVO retrieveLdLeadDtl(LdLeadDtlVO vo) throws Exception;

	/** 가망고객 상세 목록조회 */
	List<?> retrieveLdLeadDtlList(CmmDefaultVO searchVO) throws Exception;

	/** 가망고객 상세 목록 건수 */
	int retrieveLdLeadDtlListCnt(CmmDefaultVO searchVO);

}
