package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.rq.service.RqLoanReqVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RqLoanReqMapper.java
 * @Description : 보험계약대출신청 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.24     최동욱         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (최동욱)
 * @since 2018.03.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rqLoanReqMapper")
public interface RqLoanReqMapper {

	/** 보험계약대출신청 등록 */
	void registRqLoanReq(RqLoanReqVO vo) throws Exception;

	/** 보험계약대출신청 수정 */
	void modifyRqLoanReq(RqLoanReqVO vo) throws Exception;

	/** 보험계약대출신청 삭제 */
	void removeRqLoanReq(RqLoanReqVO vo) throws Exception;

	/** 보험계약대출신청 상세조회 */
	RqLoanReqVO retrieveRqLoanReq(RqLoanReqVO vo) throws Exception;

	/** 보험계약대출신청 목록조회 */
	List<?> retrieveRqLoanReqList(CmmDefaultVO searchVO) throws Exception;

	/** 보험계약대출신청 목록 건수 */
	int retrieveRqLoanReqListCnt(CmmDefaultVO searchVO);

}
