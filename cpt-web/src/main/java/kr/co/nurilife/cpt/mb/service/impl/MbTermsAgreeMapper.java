package kr.co.nurilife.cpt.mb.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.mb.service.MbTermsAgreeVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : MbTermsAgreeMapper.java
 * @Description : 약관동의 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.04     신미경         최초생성
 * @ 2020.05.21     이정민         CSR-2020-0246 컬럼 추가에 따른 수정
 * @ 2024.04.12     정수진         CSR-2024-0575 컬럼 추가에 따른 수정
 *
 * @author 누리생명 고객포털 개발팀 (신미경)
 * @since 2018.03.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("mbTermsAgreeMapper")
public interface MbTermsAgreeMapper {

	/** 약관동의 등록 */
	void registMbTermsAgree(MbTermsAgreeVO vo) throws Exception;

	/** 약관동의 수정 */
	void modifyMbTermsAgree(MbTermsAgreeVO vo) throws Exception;

	/** 약관동의 삭제 */
	void removeMbTermsAgree(MbTermsAgreeVO vo) throws Exception;

	/** 약관동의 상세조회 */
	MbTermsAgreeVO retrieveMbTermsAgree(MbTermsAgreeVO vo) throws Exception;

	/** 약관동의 목록조회 */
	List<?> retrieveMbTermsAgreeList(CmmDefaultVO searchVO) throws Exception;

	/** 약관동의 목록 건수 */
	int retrieveMbTermsAgreeListCnt(CmmDefaultVO searchVO);

}
