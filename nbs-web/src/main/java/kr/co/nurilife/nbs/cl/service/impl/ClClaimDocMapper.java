package kr.co.nurilife.nbs.cl.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.cl.service.ClClaimDocVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : ClClaimDocMapper.java
 * @Description : 청구서류 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.14     윤태식         최초생성
 * @ 2020.02.07     한승우         CSR-2020-0695 차세대 전환 대응
 * @ 2022.01.05     이정민         CSR-2022-0117 검색조건 기본값 변경
 * @ 2023.12.24     신미경         CSR-2023-0095 불필요 로그 정리
 *
 * @author 누리생명 신계약시스템 구축 TF (윤태식)
 * @since 2016.05.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("clClaimDocMapper")
public interface ClClaimDocMapper {

	/** 청구서류 등록 */
	void registClClaimDoc(ClClaimDocVO vo) throws Exception;

	/** 청구서류 수정 */
	void modifyClClaimDoc(ClClaimDocVO vo) throws Exception;

	/** 청구서류 삭제 */
	void removeClClaimDoc(ClClaimDocVO vo) throws Exception;

	/** 청구서류 상세조회 */
	ClClaimDocVO retrieveClClaimDoc(ClClaimDocVO vo) throws Exception;

	/** 청구서류 목록조회 */
	List<?> retrieveClClaimDocList(CmmDefaultVO searchVO) throws Exception;

	/** 청구서류 목록 건수 */
	int retrieveClClaimDocListCnt(CmmDefaultVO searchVO);

}
