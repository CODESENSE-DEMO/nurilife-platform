package kr.co.nurilife.cpt.mb.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.mb.service.MbTermsAgreeNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : MbTermsAgreeNotiMapper.java
 * @Description : 약관동의 통지 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.10     윤태식         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (윤태식)
 * @since 2018.03.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("mbTermsAgreeNotiMapper")
public interface MbTermsAgreeNotiMapper {

	/** 약관동의 통지 등록 */
	void registMbTermsAgreeNoti(MbTermsAgreeNotiVO vo) throws Exception;

	/** 약관동의 통지 수정 */
	void modifyMbTermsAgreeNoti(MbTermsAgreeNotiVO vo) throws Exception;

	/** 약관동의 통지 삭제 */
	void removeMbTermsAgreeNoti(MbTermsAgreeNotiVO vo) throws Exception;

	/** 약관동의 통지 상세조회 */
	MbTermsAgreeNotiVO retrieveMbTermsAgreeNoti(MbTermsAgreeNotiVO vo) throws Exception;

	/** 약관동의 통지 목록조회 */
	List<?> retrieveMbTermsAgreeNotiList(CmmDefaultVO searchVO) throws Exception;

	/** 약관동의 통지 목록 건수 */
	int retrieveMbTermsAgreeNotiListCnt(CmmDefaultVO searchVO);

}
