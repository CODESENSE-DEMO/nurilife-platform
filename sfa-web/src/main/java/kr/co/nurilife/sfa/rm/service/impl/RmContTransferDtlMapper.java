package kr.co.nurilife.sfa.rm.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.rm.service.RmContTransferDtlVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RmContTransferDtlMapper.java
 * @Description : 계약이관 상세 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.03     신미경         최초생성
 * @ 2018.05.22     강민호         CSR-2018-0618 운영 오류 수정
 * @ 2018.08.27     황보람         CSR-2018-0060 컬럼 추가에 따른 수정
 * @ 2024.10.18     조은비         CSR-2024-0307 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 영업지원시스템 개발팀 (신미경)
 * @since 2015.07.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rmContTransferDtlMapper")
public interface RmContTransferDtlMapper {

	/** 계약이관 상세 등록 */
	void registRmContTransferDtl(RmContTransferDtlVO vo) throws Exception;

	/** 계약이관 상세 수정 */
	void modifyRmContTransferDtl(RmContTransferDtlVO vo) throws Exception;

	/** 계약이관 상세 삭제 */
	void removeRmContTransferDtl(RmContTransferDtlVO vo) throws Exception;

	/** 계약이관 상세 상세조회 */
	RmContTransferDtlVO retrieveRmContTransferDtl(RmContTransferDtlVO vo) throws Exception;

	/** 계약이관 상세 목록조회 */
	List<?> retrieveRmContTransferDtlList(CmmDefaultVO searchVO) throws Exception;

	/** 계약이관 상세 목록 건수 */
	int retrieveRmContTransferDtlListCnt(CmmDefaultVO searchVO);

}
