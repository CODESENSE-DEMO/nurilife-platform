package kr.co.nurilife.cpt.mb.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.mb.service.MbTermsAgreeCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : MbTermsAgreeCrctMapper.java
 * @Description : 약관동의 정정 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.18     신미경         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (신미경)
 * @since 2018.03.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("mbTermsAgreeCrctMapper")
public interface MbTermsAgreeCrctMapper {

	/** 약관동의 정정 등록 */
	void registMbTermsAgreeCrct(MbTermsAgreeCrctVO vo) throws Exception;

	/** 약관동의 정정 수정 */
	void modifyMbTermsAgreeCrct(MbTermsAgreeCrctVO vo) throws Exception;

	/** 약관동의 정정 삭제 */
	void removeMbTermsAgreeCrct(MbTermsAgreeCrctVO vo) throws Exception;

	/** 약관동의 정정 상세조회 */
	MbTermsAgreeCrctVO retrieveMbTermsAgreeCrct(MbTermsAgreeCrctVO vo) throws Exception;

	/** 약관동의 정정 목록조회 */
	List<?> retrieveMbTermsAgreeCrctList(CmmDefaultVO searchVO) throws Exception;

	/** 약관동의 정정 목록 건수 */
	int retrieveMbTermsAgreeCrctListCnt(CmmDefaultVO searchVO);

}
