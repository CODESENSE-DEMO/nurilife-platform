package kr.co.nurilife.nbs.bt.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.bt.service.BtJobMstVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : BtJobMstMapper.java
 * @Description : 배치작업 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.04     권혁진         최초생성
 * @ 2023.09.27     박지영         CSR-2023-0219 개인정보 마스킹 적용
 * @ 2024.11.24     정수진         CSR-2024-0658 권한 체크 추가
 *
 * @author 누리생명 신계약시스템 구축 TF (권혁진)
 * @since 2016.05.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("btJobMstMapper")
public interface BtJobMstMapper {

	/** 배치작업 등록 */
	void registBtJobMst(BtJobMstVO vo) throws Exception;

	/** 배치작업 수정 */
	void modifyBtJobMst(BtJobMstVO vo) throws Exception;

	/** 배치작업 삭제 */
	void removeBtJobMst(BtJobMstVO vo) throws Exception;

	/** 배치작업 상세조회 */
	BtJobMstVO retrieveBtJobMst(BtJobMstVO vo) throws Exception;

	/** 배치작업 목록조회 */
	List<?> retrieveBtJobMstList(CmmDefaultVO searchVO) throws Exception;

	/** 배치작업 목록 건수 */
	int retrieveBtJobMstListCnt(CmmDefaultVO searchVO);

}
