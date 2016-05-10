package kr.co.nurilife.nbs.pa.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.pa.service.PaLoanRepayVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PaLoanRepayMapper.java
 * @Description : 대출상환 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.08     임재현         최초생성
 * @ 2017.03.11     강민호         CSR-2017-0258 개인정보 마스킹 적용
 * @ 2022.04.16     강민호         CSR-2022-0212 금감원 지적사항 반영
 * @ 2023.09.19     서준호         CSR-2023-0784 검색조건 기본값 변경
 * @ 2024.08.07     조은비         CSR-2024-0306 차세대 전환 대응
 *
 * @author 누리생명 신계약시스템 구축 TF (임재현)
 * @since 2016.05.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("paLoanRepayMapper")
public interface PaLoanRepayMapper {

	/** 대출상환 등록 */
	void registPaLoanRepay(PaLoanRepayVO vo) throws Exception;

	/** 대출상환 수정 */
	void modifyPaLoanRepay(PaLoanRepayVO vo) throws Exception;

	/** 대출상환 삭제 */
	void removePaLoanRepay(PaLoanRepayVO vo) throws Exception;

	/** 대출상환 상세조회 */
	PaLoanRepayVO retrievePaLoanRepay(PaLoanRepayVO vo) throws Exception;

	/** 대출상환 목록조회 */
	List<?> retrievePaLoanRepayList(CmmDefaultVO searchVO) throws Exception;

	/** 대출상환 목록 건수 */
	int retrievePaLoanRepayListCnt(CmmDefaultVO searchVO);

}
