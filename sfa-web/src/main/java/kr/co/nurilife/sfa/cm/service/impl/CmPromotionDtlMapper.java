package kr.co.nurilife.sfa.cm.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.cm.service.CmPromotionDtlVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : CmPromotionDtlMapper.java
 * @Description : 시책 상세 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.18     이정민         최초생성
 * @ 2024.06.24     김성훈         CSR-2024-0390 상품 개정 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (이정민)
 * @since 2015.07.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("cmPromotionDtlMapper")
public interface CmPromotionDtlMapper {

	/** 시책 상세 등록 */
	void registCmPromotionDtl(CmPromotionDtlVO vo) throws Exception;

	/** 시책 상세 수정 */
	void modifyCmPromotionDtl(CmPromotionDtlVO vo) throws Exception;

	/** 시책 상세 삭제 */
	void removeCmPromotionDtl(CmPromotionDtlVO vo) throws Exception;

	/** 시책 상세 상세조회 */
	CmPromotionDtlVO retrieveCmPromotionDtl(CmPromotionDtlVO vo) throws Exception;

	/** 시책 상세 목록조회 */
	List<?> retrieveCmPromotionDtlList(CmmDefaultVO searchVO) throws Exception;

	/** 시책 상세 목록 건수 */
	int retrieveCmPromotionDtlListCnt(CmmDefaultVO searchVO);

}
