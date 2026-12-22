package kr.co.nurilife.cpt.bd.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.bd.service.BdFaqAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : BdFaqAprvMapper.java
 * @Description : 자주묻는질문 결재 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.15     임재현         최초생성
 * @ 2021.09.02     신미경         CSR-2021-0856 상품 개정 반영
 * @ 2022.01.02     조은비         CSR-2022-0520 개인정보 마스킹 적용
 *
 * @author 누리생명 고객포털 개발팀 (임재현)
 * @since 2018.03.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("bdFaqAprvMapper")
public interface BdFaqAprvMapper {

	/** 자주묻는질문 결재 등록 */
	void registBdFaqAprv(BdFaqAprvVO vo) throws Exception;

	/** 자주묻는질문 결재 수정 */
	void modifyBdFaqAprv(BdFaqAprvVO vo) throws Exception;

	/** 자주묻는질문 결재 삭제 */
	void removeBdFaqAprv(BdFaqAprvVO vo) throws Exception;

	/** 자주묻는질문 결재 상세조회 */
	BdFaqAprvVO retrieveBdFaqAprv(BdFaqAprvVO vo) throws Exception;

	/** 자주묻는질문 결재 목록조회 */
	List<?> retrieveBdFaqAprvList(CmmDefaultVO searchVO) throws Exception;

	/** 자주묻는질문 결재 목록 건수 */
	int retrieveBdFaqAprvListCnt(CmmDefaultVO searchVO);

}
