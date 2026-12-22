package kr.co.nurilife.sfa.rm.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.rm.service.RmContTransferErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RmContTransferErrMapper.java
 * @Description : 계약이관 오류 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.06     박지영         최초생성
 * @ 2018.04.15     박지영         CSR-2018-0818 운영 오류 수정
 * @ 2020.07.21     이정민         CSR-2020-0851 검색조건 기본값 변경
 * @ 2022.02.22     조은비         CSR-2022-0767 검색조건 기본값 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (박지영)
 * @since 2015.07.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rmContTransferErrMapper")
public interface RmContTransferErrMapper {

	/** 계약이관 오류 등록 */
	void registRmContTransferErr(RmContTransferErrVO vo) throws Exception;

	/** 계약이관 오류 수정 */
	void modifyRmContTransferErr(RmContTransferErrVO vo) throws Exception;

	/** 계약이관 오류 삭제 */
	void removeRmContTransferErr(RmContTransferErrVO vo) throws Exception;

	/** 계약이관 오류 상세조회 */
	RmContTransferErrVO retrieveRmContTransferErr(RmContTransferErrVO vo) throws Exception;

	/** 계약이관 오류 목록조회 */
	List<?> retrieveRmContTransferErrList(CmmDefaultVO searchVO) throws Exception;

	/** 계약이관 오류 목록 건수 */
	int retrieveRmContTransferErrListCnt(CmmDefaultVO searchVO);

}
