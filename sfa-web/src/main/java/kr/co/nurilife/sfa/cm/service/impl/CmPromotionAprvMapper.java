package kr.co.nurilife.sfa.cm.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.cm.service.CmPromotionAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : CmPromotionAprvMapper.java
 * @Description : 시책 결재 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.11     서준호         최초생성
 * @ 2016.10.23     황보람         CSR-2016-0663 개인정보 마스킹 적용
 * @ 2017.07.16     오지은         CSR-2017-0563 성능 개선(인덱스 힌트 추가)
 * @ 2021.01.26     서준호         CSR-2021-0637 페이징 오류 수정
 * @ 2022.03.15     이정민         CSR-2022-0165 상품 개정 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (서준호)
 * @since 2015.07.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("cmPromotionAprvMapper")
public interface CmPromotionAprvMapper {

	/** 시책 결재 등록 */
	void registCmPromotionAprv(CmPromotionAprvVO vo) throws Exception;

	/** 시책 결재 수정 */
	void modifyCmPromotionAprv(CmPromotionAprvVO vo) throws Exception;

	/** 시책 결재 삭제 */
	void removeCmPromotionAprv(CmPromotionAprvVO vo) throws Exception;

	/** 시책 결재 상세조회 */
	CmPromotionAprvVO retrieveCmPromotionAprv(CmPromotionAprvVO vo) throws Exception;

	/** 시책 결재 목록조회 */
	List<?> retrieveCmPromotionAprvList(CmmDefaultVO searchVO) throws Exception;

	/** 시책 결재 목록 건수 */
	int retrieveCmPromotionAprvListCnt(CmmDefaultVO searchVO);

}
