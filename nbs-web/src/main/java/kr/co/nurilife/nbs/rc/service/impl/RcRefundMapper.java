package kr.co.nurilife.nbs.rc.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.rc.service.RcRefundVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RcRefundMapper.java
 * @Description : 환급 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.08     서준호         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (서준호)
 * @since 2016.05.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rcRefundMapper")
public interface RcRefundMapper {

	/** 환급 등록 */
	void registRcRefund(RcRefundVO vo) throws Exception;

	/** 환급 수정 */
	void modifyRcRefund(RcRefundVO vo) throws Exception;

	/** 환급 삭제 */
	void removeRcRefund(RcRefundVO vo) throws Exception;

	/** 환급 상세조회 */
	RcRefundVO retrieveRcRefund(RcRefundVO vo) throws Exception;

	/** 환급 목록조회 */
	List<?> retrieveRcRefundList(CmmDefaultVO searchVO) throws Exception;

	/** 환급 목록 건수 */
	int retrieveRcRefundListCnt(CmmDefaultVO searchVO);

}
