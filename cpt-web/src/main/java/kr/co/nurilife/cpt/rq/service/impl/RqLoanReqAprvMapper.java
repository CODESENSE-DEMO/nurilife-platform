package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.rq.service.RqLoanReqAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RqLoanReqAprvMapper.java
 * @Description : 보험계약대출신청 결재 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.15     오지은         최초생성
 * @ 2019.12.15     한승우         CSR-2019-0424 차세대 전환 대응
 * @ 2021.05.21     서준호         CSR-2021-0659 정렬순서 변경
 * @ 2021.09.06     권혁진         CSR-2021-0114 화면 항목 변경
 *
 * @author 누리생명 고객포털 개발팀 (오지은)
 * @since 2018.03.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rqLoanReqAprvMapper")
public interface RqLoanReqAprvMapper {

	/** 보험계약대출신청 결재 등록 */
	void registRqLoanReqAprv(RqLoanReqAprvVO vo) throws Exception;

	/** 보험계약대출신청 결재 수정 */
	void modifyRqLoanReqAprv(RqLoanReqAprvVO vo) throws Exception;

	/** 보험계약대출신청 결재 삭제 */
	void removeRqLoanReqAprv(RqLoanReqAprvVO vo) throws Exception;

	/** 보험계약대출신청 결재 상세조회 */
	RqLoanReqAprvVO retrieveRqLoanReqAprv(RqLoanReqAprvVO vo) throws Exception;

	/** 보험계약대출신청 결재 목록조회 */
	List<?> retrieveRqLoanReqAprvList(CmmDefaultVO searchVO) throws Exception;

	/** 보험계약대출신청 결재 목록 건수 */
	int retrieveRqLoanReqAprvListCnt(CmmDefaultVO searchVO);

}
