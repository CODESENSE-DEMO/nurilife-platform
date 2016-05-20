package kr.co.nurilife.nbs.cl.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.cl.service.ClPaymentVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : ClPaymentMapper.java
 * @Description : 보험금지급 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.22     최동욱         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (최동욱)
 * @since 2016.05.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("clPaymentMapper")
public interface ClPaymentMapper {

	/** 보험금지급 등록 */
	void registClPayment(ClPaymentVO vo) throws Exception;

	/** 보험금지급 수정 */
	void modifyClPayment(ClPaymentVO vo) throws Exception;

	/** 보험금지급 삭제 */
	void removeClPayment(ClPaymentVO vo) throws Exception;

	/** 보험금지급 상세조회 */
	ClPaymentVO retrieveClPayment(ClPaymentVO vo) throws Exception;

	/** 보험금지급 목록조회 */
	List<?> retrieveClPaymentList(CmmDefaultVO searchVO) throws Exception;

	/** 보험금지급 목록 건수 */
	int retrieveClPaymentListCnt(CmmDefaultVO searchVO);

}
