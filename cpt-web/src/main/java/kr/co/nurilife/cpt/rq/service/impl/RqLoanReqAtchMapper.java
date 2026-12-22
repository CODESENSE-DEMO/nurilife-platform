package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.rq.service.RqLoanReqAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RqLoanReqAtchMapper.java
 * @Description : 보험계약대출신청 첨부 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.06     오지은         최초생성
 * @ 2019.06.26     이정민         CSR-2019-0178 예외처리 보완
 * @ 2022.06.04     서준호         CSR-2022-0129 차세대 전환 대응
 * @ 2024.01.26     임재현         CSR-2024-0429 불필요 로그 정리
 *
 * @author 누리생명 고객포털 개발팀 (오지은)
 * @since 2018.03.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rqLoanReqAtchMapper")
public interface RqLoanReqAtchMapper {

	/** 보험계약대출신청 첨부 등록 */
	void registRqLoanReqAtch(RqLoanReqAtchVO vo) throws Exception;

	/** 보험계약대출신청 첨부 수정 */
	void modifyRqLoanReqAtch(RqLoanReqAtchVO vo) throws Exception;

	/** 보험계약대출신청 첨부 삭제 */
	void removeRqLoanReqAtch(RqLoanReqAtchVO vo) throws Exception;

	/** 보험계약대출신청 첨부 상세조회 */
	RqLoanReqAtchVO retrieveRqLoanReqAtch(RqLoanReqAtchVO vo) throws Exception;

	/** 보험계약대출신청 첨부 목록조회 */
	List<?> retrieveRqLoanReqAtchList(CmmDefaultVO searchVO) throws Exception;

	/** 보험계약대출신청 첨부 목록 건수 */
	int retrieveRqLoanReqAtchListCnt(CmmDefaultVO searchVO);

}
