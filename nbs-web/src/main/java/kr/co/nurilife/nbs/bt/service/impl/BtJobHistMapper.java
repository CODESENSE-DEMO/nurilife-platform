package kr.co.nurilife.nbs.bt.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.bt.service.BtJobHistVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : BtJobHistMapper.java
 * @Description : 배치이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.26     최동욱         최초생성
 * @ 2023.12.13     정수진         CSR-2023-0048 예외처리 보완
 *
 * @author 누리생명 신계약시스템 구축 TF (최동욱)
 * @since 2016.05.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("btJobHistMapper")
public interface BtJobHistMapper {

	/** 배치이력 등록 */
	void registBtJobHist(BtJobHistVO vo) throws Exception;

	/** 배치이력 수정 */
	void modifyBtJobHist(BtJobHistVO vo) throws Exception;

	/** 배치이력 삭제 */
	void removeBtJobHist(BtJobHistVO vo) throws Exception;

	/** 배치이력 상세조회 */
	BtJobHistVO retrieveBtJobHist(BtJobHistVO vo) throws Exception;

	/** 배치이력 목록조회 */
	List<?> retrieveBtJobHistList(CmmDefaultVO searchVO) throws Exception;

	/** 배치이력 목록 건수 */
	int retrieveBtJobHistListCnt(CmmDefaultVO searchVO);

}
