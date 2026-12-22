package kr.co.nurilife.sfa.rm.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.rm.service.RmContTransferVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RmContTransferMapper.java
 * @Description : 계약이관 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.06     임재현         최초생성
 * @ 2018.11.16     황보람         CSR-2018-0220 권한 체크 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (임재현)
 * @since 2015.07.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rmContTransferMapper")
public interface RmContTransferMapper {

	/** 계약이관 등록 */
	void registRmContTransfer(RmContTransferVO vo) throws Exception;

	/** 계약이관 수정 */
	void modifyRmContTransfer(RmContTransferVO vo) throws Exception;

	/** 계약이관 삭제 */
	void removeRmContTransfer(RmContTransferVO vo) throws Exception;

	/** 계약이관 상세조회 */
	RmContTransferVO retrieveRmContTransfer(RmContTransferVO vo) throws Exception;

	/** 계약이관 목록조회 */
	List<?> retrieveRmContTransferList(CmmDefaultVO searchVO) throws Exception;

	/** 계약이관 목록 건수 */
	int retrieveRmContTransferListCnt(CmmDefaultVO searchVO);

}
