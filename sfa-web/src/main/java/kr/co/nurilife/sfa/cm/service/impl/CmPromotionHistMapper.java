package kr.co.nurilife.sfa.cm.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.cm.service.CmPromotionHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : CmPromotionHistMapper.java
 * @Description : 시책 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.09     장혜린         최초생성
 * @ 2018.12.12     이정민         CSR-2018-0443 신규 상품 대응
 * @ 2021.05.02     한승우         CSR-2021-0574 상품 개정 반영
 * @ 2021.11.24     권혁진         CSR-2021-0352 개인정보 마스킹 적용
 *
 * @author 누리생명 영업지원시스템 개발팀 (장혜린)
 * @since 2015.07.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("cmPromotionHistMapper")
public interface CmPromotionHistMapper {

	/** 시책 변경이력 등록 */
	void registCmPromotionHist(CmPromotionHistVO vo) throws Exception;

	/** 시책 변경이력 수정 */
	void modifyCmPromotionHist(CmPromotionHistVO vo) throws Exception;

	/** 시책 변경이력 삭제 */
	void removeCmPromotionHist(CmPromotionHistVO vo) throws Exception;

	/** 시책 변경이력 상세조회 */
	CmPromotionHistVO retrieveCmPromotionHist(CmPromotionHistVO vo) throws Exception;

	/** 시책 변경이력 목록조회 */
	List<?> retrieveCmPromotionHistList(CmmDefaultVO searchVO) throws Exception;

	/** 시책 변경이력 목록 건수 */
	int retrieveCmPromotionHistListCnt(CmmDefaultVO searchVO);

}
