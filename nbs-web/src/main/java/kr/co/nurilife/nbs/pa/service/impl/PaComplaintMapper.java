package kr.co.nurilife.nbs.pa.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.pa.service.PaComplaintVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PaComplaintMapper.java
 * @Description : 민원 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.07     조은비         최초생성
 * @ 2017.07.22     한승우         CSR-2017-0759 개인정보 마스킹 적용
 *
 * @author 누리생명 신계약시스템 구축 TF (조은비)
 * @since 2016.05.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("paComplaintMapper")
public interface PaComplaintMapper {

	/** 민원 등록 */
	void registPaComplaint(PaComplaintVO vo) throws Exception;

	/** 민원 수정 */
	void modifyPaComplaint(PaComplaintVO vo) throws Exception;

	/** 민원 삭제 */
	void removePaComplaint(PaComplaintVO vo) throws Exception;

	/** 민원 상세조회 */
	PaComplaintVO retrievePaComplaint(PaComplaintVO vo) throws Exception;

	/** 민원 목록조회 */
	List<?> retrievePaComplaintList(CmmDefaultVO searchVO) throws Exception;

	/** 민원 목록 건수 */
	int retrievePaComplaintListCnt(CmmDefaultVO searchVO);

}
