package kr.co.nurilife.dws.dq.service.impl;

import java.util.List;

import kr.co.nurilife.dws.dq.service.DqQualityRuleErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : DqQualityRuleErrMapper.java
 * @Description : 품질규칙 오류 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.15     조은비         최초생성
 * @ 2021.07.26     신미경         CSR-2021-0601 차세대 전환 대응
 * @ 2022.07.26     한승우         CSR-2022-0523 신규 상품 대응
 *
 * @author 누리생명 정보계시스템 개발팀 (조은비)
 * @since 2017.01.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("dqQualityRuleErrMapper")
public interface DqQualityRuleErrMapper {

	/** 품질규칙 오류 등록 */
	void registDqQualityRuleErr(DqQualityRuleErrVO vo) throws Exception;

	/** 품질규칙 오류 수정 */
	void modifyDqQualityRuleErr(DqQualityRuleErrVO vo) throws Exception;

	/** 품질규칙 오류 삭제 */
	void removeDqQualityRuleErr(DqQualityRuleErrVO vo) throws Exception;

	/** 품질규칙 오류 상세조회 */
	DqQualityRuleErrVO retrieveDqQualityRuleErr(DqQualityRuleErrVO vo) throws Exception;

	/** 품질규칙 오류 목록조회 */
	List<?> retrieveDqQualityRuleErrList(CmmDefaultVO searchVO) throws Exception;

	/** 품질규칙 오류 목록 건수 */
	int retrieveDqQualityRuleErrListCnt(CmmDefaultVO searchVO);

}
