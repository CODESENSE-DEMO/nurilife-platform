package kr.co.nurilife.dws.dq.service.impl;

import java.util.List;

import kr.co.nurilife.dws.dq.service.DqQualityRuleAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : DqQualityRuleAprvMapper.java
 * @Description : 품질규칙 결재 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.26     박지영         최초생성
 * @ 2018.02.23     권혁진         CSR-2018-0057 화면 항목 변경
 * @ 2023.06.21     윤태식         CSR-2023-0137 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 정보계시스템 개발팀 (박지영)
 * @since 2017.01.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("dqQualityRuleAprvMapper")
public interface DqQualityRuleAprvMapper {

	/** 품질규칙 결재 등록 */
	void registDqQualityRuleAprv(DqQualityRuleAprvVO vo) throws Exception;

	/** 품질규칙 결재 수정 */
	void modifyDqQualityRuleAprv(DqQualityRuleAprvVO vo) throws Exception;

	/** 품질규칙 결재 삭제 */
	void removeDqQualityRuleAprv(DqQualityRuleAprvVO vo) throws Exception;

	/** 품질규칙 결재 상세조회 */
	DqQualityRuleAprvVO retrieveDqQualityRuleAprv(DqQualityRuleAprvVO vo) throws Exception;

	/** 품질규칙 결재 목록조회 */
	List<?> retrieveDqQualityRuleAprvList(CmmDefaultVO searchVO) throws Exception;

	/** 품질규칙 결재 목록 건수 */
	int retrieveDqQualityRuleAprvListCnt(CmmDefaultVO searchVO);

}
