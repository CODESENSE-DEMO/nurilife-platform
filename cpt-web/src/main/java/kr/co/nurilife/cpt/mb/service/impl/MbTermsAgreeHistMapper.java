package kr.co.nurilife.cpt.mb.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.mb.service.MbTermsAgreeHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : MbTermsAgreeHistMapper.java
 * @Description : 약관동의 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.12     황보람         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (황보람)
 * @since 2018.03.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("mbTermsAgreeHistMapper")
public interface MbTermsAgreeHistMapper {

	/** 약관동의 변경이력 등록 */
	void registMbTermsAgreeHist(MbTermsAgreeHistVO vo) throws Exception;

	/** 약관동의 변경이력 수정 */
	void modifyMbTermsAgreeHist(MbTermsAgreeHistVO vo) throws Exception;

	/** 약관동의 변경이력 삭제 */
	void removeMbTermsAgreeHist(MbTermsAgreeHistVO vo) throws Exception;

	/** 약관동의 변경이력 상세조회 */
	MbTermsAgreeHistVO retrieveMbTermsAgreeHist(MbTermsAgreeHistVO vo) throws Exception;

	/** 약관동의 변경이력 목록조회 */
	List<?> retrieveMbTermsAgreeHistList(CmmDefaultVO searchVO) throws Exception;

	/** 약관동의 변경이력 목록 건수 */
	int retrieveMbTermsAgreeHistListCnt(CmmDefaultVO searchVO);

}
