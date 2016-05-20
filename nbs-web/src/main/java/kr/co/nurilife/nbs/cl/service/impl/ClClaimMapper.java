package kr.co.nurilife.nbs.cl.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.cl.service.ClClaimVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : ClClaimMapper.java
 * @Description : 보험금청구 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.20     최동욱         최초생성
 * @ 2019.05.10     한승우         CSR-2019-0482 예외처리 보완
 * @ 2022.04.25     임재현         CSR-2022-0660 운영 오류 수정
 * @ 2022.09.08     강민호         CSR-2022-0744 컬럼 추가에 따른 수정
 *
 * @author 누리생명 신계약시스템 구축 TF (최동욱)
 * @since 2016.05.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("clClaimMapper")
public interface ClClaimMapper {

	/** 보험금청구 등록 */
	void registClClaim(ClClaimVO vo) throws Exception;

	/** 보험금청구 수정 */
	void modifyClClaim(ClClaimVO vo) throws Exception;

	/** 보험금청구 삭제 */
	void removeClClaim(ClClaimVO vo) throws Exception;

	/** 보험금청구 상세조회 */
	ClClaimVO retrieveClClaim(ClClaimVO vo) throws Exception;

	/** 보험금청구 목록조회 */
	List<?> retrieveClClaimList(CmmDefaultVO searchVO) throws Exception;

	/** 보험금청구 목록 건수 */
	int retrieveClClaimListCnt(CmmDefaultVO searchVO);

}
