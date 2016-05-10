package kr.co.nurilife.nbs.pa.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.pa.service.PaLoanVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PaLoanMapper.java
 * @Description : 약관대출 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.25     박지영         최초생성
 * @ 2018.12.07     권혁진         CSR-2018-0388 정렬순서 변경
 * @ 2020.01.10     강민호         CSR-2020-0073 개인정보 마스킹 적용
 * @ 2020.01.16     이정민         CSR-2020-0308 조회조건 추가
 * @ 2020.07.11     정수진         CSR-2020-0299 조회조건 추가
 *
 * @author 누리생명 신계약시스템 구축 TF (박지영)
 * @since 2016.05.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("paLoanMapper")
public interface PaLoanMapper {

	/** 약관대출 등록 */
	void registPaLoan(PaLoanVO vo) throws Exception;

	/** 약관대출 수정 */
	void modifyPaLoan(PaLoanVO vo) throws Exception;

	/** 약관대출 삭제 */
	void removePaLoan(PaLoanVO vo) throws Exception;

	/** 약관대출 상세조회 */
	PaLoanVO retrievePaLoan(PaLoanVO vo) throws Exception;

	/** 약관대출 목록조회 */
	List<?> retrievePaLoanList(CmmDefaultVO searchVO) throws Exception;

	/** 약관대출 목록 건수 */
	int retrievePaLoanListCnt(CmmDefaultVO searchVO);

}
