package kr.co.nurilife.sfa.cm.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.cm.service.CmPromotionMonClsVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : CmPromotionMonClsMapper.java
 * @Description : 시책 월마감 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.10     이정민         최초생성
 * @ 2020.04.20     한승우         CSR-2020-0592 운영 오류 수정
 * @ 2021.03.09     신미경         CSR-2021-0670 차세대 전환 대응
 * @ 2021.10.16     윤태식         CSR-2021-0407 차세대 전환 대응
 *
 * @author 누리생명 영업지원시스템 개발팀 (이정민)
 * @since 2015.07.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("cmPromotionMonClsMapper")
public interface CmPromotionMonClsMapper {

	/** 시책 월마감 등록 */
	void registCmPromotionMonCls(CmPromotionMonClsVO vo) throws Exception;

	/** 시책 월마감 수정 */
	void modifyCmPromotionMonCls(CmPromotionMonClsVO vo) throws Exception;

	/** 시책 월마감 삭제 */
	void removeCmPromotionMonCls(CmPromotionMonClsVO vo) throws Exception;

	/** 시책 월마감 상세조회 */
	CmPromotionMonClsVO retrieveCmPromotionMonCls(CmPromotionMonClsVO vo) throws Exception;

	/** 시책 월마감 목록조회 */
	List<?> retrieveCmPromotionMonClsList(CmmDefaultVO searchVO) throws Exception;

	/** 시책 월마감 목록 건수 */
	int retrieveCmPromotionMonClsListCnt(CmmDefaultVO searchVO);

}
