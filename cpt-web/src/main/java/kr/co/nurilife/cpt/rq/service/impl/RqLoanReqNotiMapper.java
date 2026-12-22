package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.rq.service.RqLoanReqNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RqLoanReqNotiMapper.java
 * @Description : 보험계약대출신청 통지 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.08     신미경         최초생성
 * @ 2023.04.23     이정민         CSR-2023-0297 예외처리 보완
 * @ 2023.09.06     조은비         CSR-2023-0861 불필요 로그 정리
 *
 * @author 누리생명 고객포털 개발팀 (신미경)
 * @since 2018.03.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rqLoanReqNotiMapper")
public interface RqLoanReqNotiMapper {

	/** 보험계약대출신청 통지 등록 */
	void registRqLoanReqNoti(RqLoanReqNotiVO vo) throws Exception;

	/** 보험계약대출신청 통지 수정 */
	void modifyRqLoanReqNoti(RqLoanReqNotiVO vo) throws Exception;

	/** 보험계약대출신청 통지 삭제 */
	void removeRqLoanReqNoti(RqLoanReqNotiVO vo) throws Exception;

	/** 보험계약대출신청 통지 상세조회 */
	RqLoanReqNotiVO retrieveRqLoanReqNoti(RqLoanReqNotiVO vo) throws Exception;

	/** 보험계약대출신청 통지 목록조회 */
	List<?> retrieveRqLoanReqNotiList(CmmDefaultVO searchVO) throws Exception;

	/** 보험계약대출신청 통지 목록 건수 */
	int retrieveRqLoanReqNotiListCnt(CmmDefaultVO searchVO);

}
