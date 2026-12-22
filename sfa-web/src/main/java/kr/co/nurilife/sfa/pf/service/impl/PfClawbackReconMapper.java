package kr.co.nurilife.sfa.pf.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.pf.service.PfClawbackReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PfClawbackReconMapper.java
 * @Description : 환수 대사 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.09     조은비         최초생성
 * @ 2018.03.09     윤태식         CSR-2018-0034 불필요 로그 정리
 * @ 2022.07.06     강민호         CSR-2022-0125 예외처리 보완
 * @ 2024.02.03     박지영         CSR-2024-0168 상품 개정 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (조은비)
 * @since 2015.07.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("pfClawbackReconMapper")
public interface PfClawbackReconMapper {

	/** 환수 대사 등록 */
	void registPfClawbackRecon(PfClawbackReconVO vo) throws Exception;

	/** 환수 대사 수정 */
	void modifyPfClawbackRecon(PfClawbackReconVO vo) throws Exception;

	/** 환수 대사 삭제 */
	void removePfClawbackRecon(PfClawbackReconVO vo) throws Exception;

	/** 환수 대사 상세조회 */
	PfClawbackReconVO retrievePfClawbackRecon(PfClawbackReconVO vo) throws Exception;

	/** 환수 대사 목록조회 */
	List<?> retrievePfClawbackReconList(CmmDefaultVO searchVO) throws Exception;

	/** 환수 대사 목록 건수 */
	int retrievePfClawbackReconListCnt(CmmDefaultVO searchVO);

}
