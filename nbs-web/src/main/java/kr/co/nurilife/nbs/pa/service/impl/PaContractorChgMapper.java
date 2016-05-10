package kr.co.nurilife.nbs.pa.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.pa.service.PaContractorChgVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PaContractorChgMapper.java
 * @Description : 계약자변경 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.15     박지영         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (박지영)
 * @since 2016.05.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("paContractorChgMapper")
public interface PaContractorChgMapper {

	/** 계약자변경 등록 */
	void registPaContractorChg(PaContractorChgVO vo) throws Exception;

	/** 계약자변경 수정 */
	void modifyPaContractorChg(PaContractorChgVO vo) throws Exception;

	/** 계약자변경 삭제 */
	void removePaContractorChg(PaContractorChgVO vo) throws Exception;

	/** 계약자변경 상세조회 */
	PaContractorChgVO retrievePaContractorChg(PaContractorChgVO vo) throws Exception;

	/** 계약자변경 목록조회 */
	List<?> retrievePaContractorChgList(CmmDefaultVO searchVO) throws Exception;

	/** 계약자변경 목록 건수 */
	int retrievePaContractorChgListCnt(CmmDefaultVO searchVO);

}
