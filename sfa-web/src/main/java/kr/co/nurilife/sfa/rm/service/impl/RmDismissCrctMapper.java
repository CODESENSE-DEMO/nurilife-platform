package kr.co.nurilife.sfa.rm.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.rm.service.RmDismissCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RmDismissCrctMapper.java
 * @Description : 해촉 정정 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.22     오지은         최초생성
 * @ 2017.10.05     권혁진         CSR-2017-0731 상품 개정 반영
 * @ 2023.10.06     조은비         CSR-2023-0710 조회조건 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (오지은)
 * @since 2015.07.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rmDismissCrctMapper")
public interface RmDismissCrctMapper {

	/** 해촉 정정 등록 */
	void registRmDismissCrct(RmDismissCrctVO vo) throws Exception;

	/** 해촉 정정 수정 */
	void modifyRmDismissCrct(RmDismissCrctVO vo) throws Exception;

	/** 해촉 정정 삭제 */
	void removeRmDismissCrct(RmDismissCrctVO vo) throws Exception;

	/** 해촉 정정 상세조회 */
	RmDismissCrctVO retrieveRmDismissCrct(RmDismissCrctVO vo) throws Exception;

	/** 해촉 정정 목록조회 */
	List<?> retrieveRmDismissCrctList(CmmDefaultVO searchVO) throws Exception;

	/** 해촉 정정 목록 건수 */
	int retrieveRmDismissCrctListCnt(CmmDefaultVO searchVO);

}
