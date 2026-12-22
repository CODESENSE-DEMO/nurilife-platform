package kr.co.nurilife.sfa.cm.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.cm.service.CmPromotionVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : CmPromotionMapper.java
 * @Description : 시책 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.06     한승우         최초생성
 * @ 2016.04.06     장혜린         CSR-2016-0291 컬럼 추가에 따른 수정
 * @ 2017.11.23     한승우         CSR-2017-0223 화면 항목 변경
 * @ 2018.10.19     이정민         CSR-2018-0808 성능 개선(인덱스 힌트 추가)
 * @ 2024.10.22     윤태식         CSR-2024-0185 정렬순서 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (한승우)
 * @since 2015.07.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("cmPromotionMapper")
public interface CmPromotionMapper {

	/** 시책 등록 */
	void registCmPromotion(CmPromotionVO vo) throws Exception;

	/** 시책 수정 */
	void modifyCmPromotion(CmPromotionVO vo) throws Exception;

	/** 시책 삭제 */
	void removeCmPromotion(CmPromotionVO vo) throws Exception;

	/** 시책 상세조회 */
	CmPromotionVO retrieveCmPromotion(CmPromotionVO vo) throws Exception;

	/** 시책 목록조회 */
	List<?> retrieveCmPromotionList(CmmDefaultVO searchVO) throws Exception;

	/** 시책 목록 건수 */
	int retrieveCmPromotionListCnt(CmmDefaultVO searchVO);

}
