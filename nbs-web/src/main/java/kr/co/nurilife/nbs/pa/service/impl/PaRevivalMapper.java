package kr.co.nurilife.nbs.pa.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.pa.service.PaRevivalVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PaRevivalMapper.java
 * @Description : 부활 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.26     장혜린         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (장혜린)
 * @since 2016.05.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("paRevivalMapper")
public interface PaRevivalMapper {

	/** 부활 등록 */
	void registPaRevival(PaRevivalVO vo) throws Exception;

	/** 부활 수정 */
	void modifyPaRevival(PaRevivalVO vo) throws Exception;

	/** 부활 삭제 */
	void removePaRevival(PaRevivalVO vo) throws Exception;

	/** 부활 상세조회 */
	PaRevivalVO retrievePaRevival(PaRevivalVO vo) throws Exception;

	/** 부활 목록조회 */
	List<?> retrievePaRevivalList(CmmDefaultVO searchVO) throws Exception;

	/** 부활 목록 건수 */
	int retrievePaRevivalListCnt(CmmDefaultVO searchVO);

}
