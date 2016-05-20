package kr.co.nurilife.nbs.rc.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.rc.service.RcReceiptVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RcReceiptMapper.java
 * @Description : 수납 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.26     권혁진         최초생성
 * @ 2019.01.22     권혁진         CSR-2019-0623 화면 항목 변경
 *
 * @author 누리생명 신계약시스템 구축 TF (권혁진)
 * @since 2016.05.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rcReceiptMapper")
public interface RcReceiptMapper {

	/** 수납 등록 */
	void registRcReceipt(RcReceiptVO vo) throws Exception;

	/** 수납 수정 */
	void modifyRcReceipt(RcReceiptVO vo) throws Exception;

	/** 수납 삭제 */
	void removeRcReceipt(RcReceiptVO vo) throws Exception;

	/** 수납 상세조회 */
	RcReceiptVO retrieveRcReceipt(RcReceiptVO vo) throws Exception;

	/** 수납 목록조회 */
	List<?> retrieveRcReceiptList(CmmDefaultVO searchVO) throws Exception;

	/** 수납 목록 건수 */
	int retrieveRcReceiptListCnt(CmmDefaultVO searchVO);

}
