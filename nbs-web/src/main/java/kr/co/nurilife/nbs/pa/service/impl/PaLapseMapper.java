package kr.co.nurilife.nbs.pa.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.pa.service.PaLapseVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PaLapseMapper.java
 * @Description : 실효 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.21     서준호         최초생성
 * @ 2017.11.05     신미경         CSR-2017-0792 컬럼 추가에 따른 수정
 *
 * @author 누리생명 신계약시스템 구축 TF (서준호)
 * @since 2016.05.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("paLapseMapper")
public interface PaLapseMapper {

	/** 실효 등록 */
	void registPaLapse(PaLapseVO vo) throws Exception;

	/** 실효 수정 */
	void modifyPaLapse(PaLapseVO vo) throws Exception;

	/** 실효 삭제 */
	void removePaLapse(PaLapseVO vo) throws Exception;

	/** 실효 상세조회 */
	PaLapseVO retrievePaLapse(PaLapseVO vo) throws Exception;

	/** 실효 목록조회 */
	List<?> retrievePaLapseList(CmmDefaultVO searchVO) throws Exception;

	/** 실효 목록 건수 */
	int retrievePaLapseListCnt(CmmDefaultVO searchVO);

}
