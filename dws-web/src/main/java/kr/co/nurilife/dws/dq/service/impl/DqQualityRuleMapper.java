package kr.co.nurilife.dws.dq.service.impl;

import java.util.List;

import kr.co.nurilife.dws.dq.service.DqQualityRuleVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : DqQualityRuleMapper.java
 * @Description : 품질규칙 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.21     한승우         최초생성
 * @ 2019.07.25     박지영         CSR-2019-0219 성능 개선(인덱스 힌트 추가)
 * @ 2019.08.27     임재현         CSR-2019-0280 검색조건 기본값 변경
 * @ 2022.03.03     오지은         CSR-2022-0602 예외처리 보완
 *
 * @author 누리생명 정보계시스템 개발팀 (한승우)
 * @since 2017.01.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("dqQualityRuleMapper")
public interface DqQualityRuleMapper {

	/** 품질규칙 등록 */
	void registDqQualityRule(DqQualityRuleVO vo) throws Exception;

	/** 품질규칙 수정 */
	void modifyDqQualityRule(DqQualityRuleVO vo) throws Exception;

	/** 품질규칙 삭제 */
	void removeDqQualityRule(DqQualityRuleVO vo) throws Exception;

	/** 품질규칙 상세조회 */
	DqQualityRuleVO retrieveDqQualityRule(DqQualityRuleVO vo) throws Exception;

	/** 품질규칙 목록조회 */
	List<?> retrieveDqQualityRuleList(CmmDefaultVO searchVO) throws Exception;

	/** 품질규칙 목록 건수 */
	int retrieveDqQualityRuleListCnt(CmmDefaultVO searchVO);

}
