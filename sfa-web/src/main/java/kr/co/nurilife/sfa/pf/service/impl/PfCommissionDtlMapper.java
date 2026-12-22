package kr.co.nurilife.sfa.pf.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.pf.service.PfCommissionDtlVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PfCommissionDtlMapper.java
 * @Description : 모집수수료 상세 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.26     장혜린         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (장혜린)
 * @since 2015.07.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("pfCommissionDtlMapper")
public interface PfCommissionDtlMapper {

	/** 모집수수료 상세 등록 */
	void registPfCommissionDtl(PfCommissionDtlVO vo) throws Exception;

	/** 모집수수료 상세 수정 */
	void modifyPfCommissionDtl(PfCommissionDtlVO vo) throws Exception;

	/** 모집수수료 상세 삭제 */
	void removePfCommissionDtl(PfCommissionDtlVO vo) throws Exception;

	/** 모집수수료 상세 상세조회 */
	PfCommissionDtlVO retrievePfCommissionDtl(PfCommissionDtlVO vo) throws Exception;

	/** 모집수수료 상세 목록조회 */
	List<?> retrievePfCommissionDtlList(CmmDefaultVO searchVO) throws Exception;

	/** 모집수수료 상세 목록 건수 */
	int retrievePfCommissionDtlListCnt(CmmDefaultVO searchVO);

}
