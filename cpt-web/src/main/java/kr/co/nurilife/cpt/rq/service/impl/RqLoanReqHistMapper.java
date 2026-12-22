package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.rq.service.RqLoanReqHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RqLoanReqHistMapper.java
 * @Description : 보험계약대출신청 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.04     권혁진         최초생성
 * @ 2023.10.14     오지은         CSR-2023-0701 권한 체크 추가
 *
 * @author 누리생명 고객포털 개발팀 (권혁진)
 * @since 2018.03.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rqLoanReqHistMapper")
public interface RqLoanReqHistMapper {

	/** 보험계약대출신청 변경이력 등록 */
	void registRqLoanReqHist(RqLoanReqHistVO vo) throws Exception;

	/** 보험계약대출신청 변경이력 수정 */
	void modifyRqLoanReqHist(RqLoanReqHistVO vo) throws Exception;

	/** 보험계약대출신청 변경이력 삭제 */
	void removeRqLoanReqHist(RqLoanReqHistVO vo) throws Exception;

	/** 보험계약대출신청 변경이력 상세조회 */
	RqLoanReqHistVO retrieveRqLoanReqHist(RqLoanReqHistVO vo) throws Exception;

	/** 보험계약대출신청 변경이력 목록조회 */
	List<?> retrieveRqLoanReqHistList(CmmDefaultVO searchVO) throws Exception;

	/** 보험계약대출신청 변경이력 목록 건수 */
	int retrieveRqLoanReqHistListCnt(CmmDefaultVO searchVO);

}
