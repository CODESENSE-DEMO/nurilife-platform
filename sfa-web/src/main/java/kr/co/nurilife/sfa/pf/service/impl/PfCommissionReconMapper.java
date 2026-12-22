package kr.co.nurilife.sfa.pf.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.pf.service.PfCommissionReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PfCommissionReconMapper.java
 * @Description : 모집수수료 대사 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.17     황보람         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (황보람)
 * @since 2015.07.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("pfCommissionReconMapper")
public interface PfCommissionReconMapper {

	/** 모집수수료 대사 등록 */
	void registPfCommissionRecon(PfCommissionReconVO vo) throws Exception;

	/** 모집수수료 대사 수정 */
	void modifyPfCommissionRecon(PfCommissionReconVO vo) throws Exception;

	/** 모집수수료 대사 삭제 */
	void removePfCommissionRecon(PfCommissionReconVO vo) throws Exception;

	/** 모집수수료 대사 상세조회 */
	PfCommissionReconVO retrievePfCommissionRecon(PfCommissionReconVO vo) throws Exception;

	/** 모집수수료 대사 목록조회 */
	List<?> retrievePfCommissionReconList(CmmDefaultVO searchVO) throws Exception;

	/** 모집수수료 대사 목록 건수 */
	int retrievePfCommissionReconListCnt(CmmDefaultVO searchVO);

}
