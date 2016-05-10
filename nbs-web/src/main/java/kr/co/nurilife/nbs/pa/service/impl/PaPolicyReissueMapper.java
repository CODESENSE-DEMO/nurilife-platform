package kr.co.nurilife.nbs.pa.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.pa.service.PaPolicyReissueVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PaPolicyReissueMapper.java
 * @Description : 증권재발행 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.27     오지은         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (오지은)
 * @since 2016.05.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("paPolicyReissueMapper")
public interface PaPolicyReissueMapper {

	/** 증권재발행 등록 */
	void registPaPolicyReissue(PaPolicyReissueVO vo) throws Exception;

	/** 증권재발행 수정 */
	void modifyPaPolicyReissue(PaPolicyReissueVO vo) throws Exception;

	/** 증권재발행 삭제 */
	void removePaPolicyReissue(PaPolicyReissueVO vo) throws Exception;

	/** 증권재발행 상세조회 */
	PaPolicyReissueVO retrievePaPolicyReissue(PaPolicyReissueVO vo) throws Exception;

	/** 증권재발행 목록조회 */
	List<?> retrievePaPolicyReissueList(CmmDefaultVO searchVO) throws Exception;

	/** 증권재발행 목록 건수 */
	int retrievePaPolicyReissueListCnt(CmmDefaultVO searchVO);

}
