package kr.co.nurilife.cpt.bd.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.bd.service.BdFaqCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : BdFaqCrctMapper.java
 * @Description : 자주묻는질문 정정 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.18     김성훈         최초생성
 * @ 2020.09.19     한승우         CSR-2020-0173 차세대 전환 대응
 * @ 2024.11.05     이정민         CSR-2024-0031 예외처리 보완
 *
 * @author 누리생명 고객포털 개발팀 (김성훈)
 * @since 2018.03.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("bdFaqCrctMapper")
public interface BdFaqCrctMapper {

	/** 자주묻는질문 정정 등록 */
	void registBdFaqCrct(BdFaqCrctVO vo) throws Exception;

	/** 자주묻는질문 정정 수정 */
	void modifyBdFaqCrct(BdFaqCrctVO vo) throws Exception;

	/** 자주묻는질문 정정 삭제 */
	void removeBdFaqCrct(BdFaqCrctVO vo) throws Exception;

	/** 자주묻는질문 정정 상세조회 */
	BdFaqCrctVO retrieveBdFaqCrct(BdFaqCrctVO vo) throws Exception;

	/** 자주묻는질문 정정 목록조회 */
	List<?> retrieveBdFaqCrctList(CmmDefaultVO searchVO) throws Exception;

	/** 자주묻는질문 정정 목록 건수 */
	int retrieveBdFaqCrctListCnt(CmmDefaultVO searchVO);

}
