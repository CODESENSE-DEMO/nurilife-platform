package kr.co.nurilife.nbs.pa.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.pa.service.PaMaturityVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PaMaturityMapper.java
 * @Description : 만기 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.22     조은비         최초생성
 * @ 2020.01.04     최동욱         CSR-2020-0240 금감원 지적사항 반영
 * @ 2020.09.15     이정민         CSR-2020-0343 운영 오류 수정
 * @ 2024.05.05     황보람         CSR-2024-0357 운영 오류 수정
 *
 * @author 누리생명 신계약시스템 구축 TF (조은비)
 * @since 2016.05.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("paMaturityMapper")
public interface PaMaturityMapper {

	/** 만기 등록 */
	void registPaMaturity(PaMaturityVO vo) throws Exception;

	/** 만기 수정 */
	void modifyPaMaturity(PaMaturityVO vo) throws Exception;

	/** 만기 삭제 */
	void removePaMaturity(PaMaturityVO vo) throws Exception;

	/** 만기 상세조회 */
	PaMaturityVO retrievePaMaturity(PaMaturityVO vo) throws Exception;

	/** 만기 목록조회 */
	List<?> retrievePaMaturityList(CmmDefaultVO searchVO) throws Exception;

	/** 만기 목록 건수 */
	int retrievePaMaturityListCnt(CmmDefaultVO searchVO);

}
