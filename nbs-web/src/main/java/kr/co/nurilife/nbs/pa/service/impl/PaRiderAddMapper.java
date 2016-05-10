package kr.co.nurilife.nbs.pa.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.pa.service.PaRiderAddVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PaRiderAddMapper.java
 * @Description : 특약중도부가 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.04     임재현         최초생성
 * @ 2023.12.16     장혜린         CSR-2023-0524 금감원 지적사항 반영
 *
 * @author 누리생명 신계약시스템 구축 TF (임재현)
 * @since 2016.05.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("paRiderAddMapper")
public interface PaRiderAddMapper {

	/** 특약중도부가 등록 */
	void registPaRiderAdd(PaRiderAddVO vo) throws Exception;

	/** 특약중도부가 수정 */
	void modifyPaRiderAdd(PaRiderAddVO vo) throws Exception;

	/** 특약중도부가 삭제 */
	void removePaRiderAdd(PaRiderAddVO vo) throws Exception;

	/** 특약중도부가 상세조회 */
	PaRiderAddVO retrievePaRiderAdd(PaRiderAddVO vo) throws Exception;

	/** 특약중도부가 목록조회 */
	List<?> retrievePaRiderAddList(CmmDefaultVO searchVO) throws Exception;

	/** 특약중도부가 목록 건수 */
	int retrievePaRiderAddListCnt(CmmDefaultVO searchVO);

}
