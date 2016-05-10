package kr.co.nurilife.nbs.pa.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.pa.service.PaSaReduceVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PaSaReduceMapper.java
 * @Description : 감액 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.05     박지영         최초생성
 * @ 2021.11.27     황보람         CSR-2021-0489 상품 개정 반영
 *
 * @author 누리생명 신계약시스템 구축 TF (박지영)
 * @since 2016.05.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("paSaReduceMapper")
public interface PaSaReduceMapper {

	/** 감액 등록 */
	void registPaSaReduce(PaSaReduceVO vo) throws Exception;

	/** 감액 수정 */
	void modifyPaSaReduce(PaSaReduceVO vo) throws Exception;

	/** 감액 삭제 */
	void removePaSaReduce(PaSaReduceVO vo) throws Exception;

	/** 감액 상세조회 */
	PaSaReduceVO retrievePaSaReduce(PaSaReduceVO vo) throws Exception;

	/** 감액 목록조회 */
	List<?> retrievePaSaReduceList(CmmDefaultVO searchVO) throws Exception;

	/** 감액 목록 건수 */
	int retrievePaSaReduceListCnt(CmmDefaultVO searchVO);

}
