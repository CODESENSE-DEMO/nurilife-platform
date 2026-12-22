package kr.co.nurilife.dws.dq.service.impl;

import java.util.List;

import kr.co.nurilife.dws.dq.service.DqQualityRuleCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : DqQualityRuleCrctMapper.java
 * @Description : 품질규칙 정정 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.21     강민호         최초생성
 * @ 2020.01.15     김성훈         CSR-2020-0501 컬럼 추가에 따른 수정
 * @ 2020.02.23     한승우         CSR-2020-0474 개인정보 마스킹 적용
 * @ 2021.03.10     김성훈         CSR-2021-0112 예외처리 보완
 *
 * @author 누리생명 정보계시스템 개발팀 (강민호)
 * @since 2017.01.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("dqQualityRuleCrctMapper")
public interface DqQualityRuleCrctMapper {

	/** 품질규칙 정정 등록 */
	void registDqQualityRuleCrct(DqQualityRuleCrctVO vo) throws Exception;

	/** 품질규칙 정정 수정 */
	void modifyDqQualityRuleCrct(DqQualityRuleCrctVO vo) throws Exception;

	/** 품질규칙 정정 삭제 */
	void removeDqQualityRuleCrct(DqQualityRuleCrctVO vo) throws Exception;

	/** 품질규칙 정정 상세조회 */
	DqQualityRuleCrctVO retrieveDqQualityRuleCrct(DqQualityRuleCrctVO vo) throws Exception;

	/** 품질규칙 정정 목록조회 */
	List<?> retrieveDqQualityRuleCrctList(CmmDefaultVO searchVO) throws Exception;

	/** 품질규칙 정정 목록 건수 */
	int retrieveDqQualityRuleCrctListCnt(CmmDefaultVO searchVO);

}
