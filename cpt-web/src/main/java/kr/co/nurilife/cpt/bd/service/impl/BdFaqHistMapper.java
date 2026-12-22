package kr.co.nurilife.cpt.bd.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.bd.service.BdFaqHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : BdFaqHistMapper.java
 * @Description : 자주묻는질문 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.27     조은비         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (조은비)
 * @since 2018.03.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("bdFaqHistMapper")
public interface BdFaqHistMapper {

	/** 자주묻는질문 변경이력 등록 */
	void registBdFaqHist(BdFaqHistVO vo) throws Exception;

	/** 자주묻는질문 변경이력 수정 */
	void modifyBdFaqHist(BdFaqHistVO vo) throws Exception;

	/** 자주묻는질문 변경이력 삭제 */
	void removeBdFaqHist(BdFaqHistVO vo) throws Exception;

	/** 자주묻는질문 변경이력 상세조회 */
	BdFaqHistVO retrieveBdFaqHist(BdFaqHistVO vo) throws Exception;

	/** 자주묻는질문 변경이력 목록조회 */
	List<?> retrieveBdFaqHistList(CmmDefaultVO searchVO) throws Exception;

	/** 자주묻는질문 변경이력 목록 건수 */
	int retrieveBdFaqHistListCnt(CmmDefaultVO searchVO);

}
