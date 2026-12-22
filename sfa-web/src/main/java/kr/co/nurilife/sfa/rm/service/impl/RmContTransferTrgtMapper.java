package kr.co.nurilife.sfa.rm.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.rm.service.RmContTransferTrgtVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RmContTransferTrgtMapper.java
 * @Description : 계약이관 처리대상 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.08     정수진         최초생성
 * @ 2020.02.05     장혜린         CSR-2020-0097 조회조건 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (정수진)
 * @since 2015.07.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rmContTransferTrgtMapper")
public interface RmContTransferTrgtMapper {

	/** 계약이관 처리대상 등록 */
	void registRmContTransferTrgt(RmContTransferTrgtVO vo) throws Exception;

	/** 계약이관 처리대상 수정 */
	void modifyRmContTransferTrgt(RmContTransferTrgtVO vo) throws Exception;

	/** 계약이관 처리대상 삭제 */
	void removeRmContTransferTrgt(RmContTransferTrgtVO vo) throws Exception;

	/** 계약이관 처리대상 상세조회 */
	RmContTransferTrgtVO retrieveRmContTransferTrgt(RmContTransferTrgtVO vo) throws Exception;

	/** 계약이관 처리대상 목록조회 */
	List<?> retrieveRmContTransferTrgtList(CmmDefaultVO searchVO) throws Exception;

	/** 계약이관 처리대상 목록 건수 */
	int retrieveRmContTransferTrgtListCnt(CmmDefaultVO searchVO);

}
