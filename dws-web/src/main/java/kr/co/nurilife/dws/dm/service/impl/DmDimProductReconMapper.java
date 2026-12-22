package kr.co.nurilife.dws.dm.service.impl;

import java.util.List;

import kr.co.nurilife.dws.dm.service.DmDimProductReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : DmDimProductReconMapper.java
 * @Description : 상품차원 대사 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.21     조은비         최초생성
 * @ 2022.05.21     조은비         CSR-2022-0338 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 정보계시스템 개발팀 (조은비)
 * @since 2017.01.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("dmDimProductReconMapper")
public interface DmDimProductReconMapper {

	/** 상품차원 대사 등록 */
	void registDmDimProductRecon(DmDimProductReconVO vo) throws Exception;

	/** 상품차원 대사 수정 */
	void modifyDmDimProductRecon(DmDimProductReconVO vo) throws Exception;

	/** 상품차원 대사 삭제 */
	void removeDmDimProductRecon(DmDimProductReconVO vo) throws Exception;

	/** 상품차원 대사 상세조회 */
	DmDimProductReconVO retrieveDmDimProductRecon(DmDimProductReconVO vo) throws Exception;

	/** 상품차원 대사 목록조회 */
	List<?> retrieveDmDimProductReconList(CmmDefaultVO searchVO) throws Exception;

	/** 상품차원 대사 목록 건수 */
	int retrieveDmDimProductReconListCnt(CmmDefaultVO searchVO);

}
