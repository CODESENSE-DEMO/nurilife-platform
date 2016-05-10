package kr.co.nurilife.nbs.pa.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.pa.service.PaDividendVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PaDividendMapper.java
 * @Description : 배당 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.13     황보람         최초생성
 * @ 2021.11.18     서준호         CSR-2021-0086 신규 상품 대응
 *
 * @author 누리생명 신계약시스템 구축 TF (황보람)
 * @since 2016.05.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("paDividendMapper")
public interface PaDividendMapper {

	/** 배당 등록 */
	void registPaDividend(PaDividendVO vo) throws Exception;

	/** 배당 수정 */
	void modifyPaDividend(PaDividendVO vo) throws Exception;

	/** 배당 삭제 */
	void removePaDividend(PaDividendVO vo) throws Exception;

	/** 배당 상세조회 */
	PaDividendVO retrievePaDividend(PaDividendVO vo) throws Exception;

	/** 배당 목록조회 */
	List<?> retrievePaDividendList(CmmDefaultVO searchVO) throws Exception;

	/** 배당 목록 건수 */
	int retrievePaDividendListCnt(CmmDefaultVO searchVO);

}
