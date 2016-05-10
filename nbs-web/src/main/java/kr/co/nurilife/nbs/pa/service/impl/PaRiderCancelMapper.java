package kr.co.nurilife.nbs.pa.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.pa.service.PaRiderCancelVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PaRiderCancelMapper.java
 * @Description : 특약해지 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.03     박지영         최초생성
 * @ 2022.09.02     김성훈         CSR-2022-0203 페이징 오류 수정
 *
 * @author 누리생명 신계약시스템 구축 TF (박지영)
 * @since 2016.05.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("paRiderCancelMapper")
public interface PaRiderCancelMapper {

	/** 특약해지 등록 */
	void registPaRiderCancel(PaRiderCancelVO vo) throws Exception;

	/** 특약해지 수정 */
	void modifyPaRiderCancel(PaRiderCancelVO vo) throws Exception;

	/** 특약해지 삭제 */
	void removePaRiderCancel(PaRiderCancelVO vo) throws Exception;

	/** 특약해지 상세조회 */
	PaRiderCancelVO retrievePaRiderCancel(PaRiderCancelVO vo) throws Exception;

	/** 특약해지 목록조회 */
	List<?> retrievePaRiderCancelList(CmmDefaultVO searchVO) throws Exception;

	/** 특약해지 목록 건수 */
	int retrievePaRiderCancelListCnt(CmmDefaultVO searchVO);

}
