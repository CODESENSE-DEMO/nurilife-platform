package kr.co.nurilife.nbs.pa.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.pa.service.PaBenefChgVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PaBenefChgMapper.java
 * @Description : 수익자변경 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.17     장혜린         최초생성
 * @ 2020.01.27     서준호         CSR-2020-0161 상품 개정 반영
 * @ 2023.03.18     장혜린         CSR-2023-0784 예외처리 보완
 *
 * @author 누리생명 신계약시스템 구축 TF (장혜린)
 * @since 2016.05.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("paBenefChgMapper")
public interface PaBenefChgMapper {

	/** 수익자변경 등록 */
	void registPaBenefChg(PaBenefChgVO vo) throws Exception;

	/** 수익자변경 수정 */
	void modifyPaBenefChg(PaBenefChgVO vo) throws Exception;

	/** 수익자변경 삭제 */
	void removePaBenefChg(PaBenefChgVO vo) throws Exception;

	/** 수익자변경 상세조회 */
	PaBenefChgVO retrievePaBenefChg(PaBenefChgVO vo) throws Exception;

	/** 수익자변경 목록조회 */
	List<?> retrievePaBenefChgList(CmmDefaultVO searchVO) throws Exception;

	/** 수익자변경 목록 건수 */
	int retrievePaBenefChgListCnt(CmmDefaultVO searchVO);

}
