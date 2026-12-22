package kr.co.nurilife.cpt.bd.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : BdFaqCrctService.java
 * @Description : 자주묻는질문 정정 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.20     박지영         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (박지영)
 * @since 2018.03.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface BdFaqCrctService {

	/**
	 * 자주묻는질문 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 BdFaqCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registBdFaqCrct(BdFaqCrctVO vo) throws Exception;

	/**
	 * 자주묻는질문 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 BdFaqCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyBdFaqCrct(BdFaqCrctVO vo) throws Exception;

	/**
	 * 자주묻는질문 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 BdFaqCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void removeBdFaqCrct(BdFaqCrctVO vo) throws Exception;

	/**
	 * 자주묻는질문 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 BdFaqCrctVO
	 * @return 조회한 자주묻는질문 정정
	 * @exception Exception
	 */
	BdFaqCrctVO retrieveBdFaqCrct(BdFaqCrctVO vo) throws Exception;

	/**
	 * 자주묻는질문 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자주묻는질문 정정 목록
	 * @exception Exception
	 */
	List<?> retrieveBdFaqCrctList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 자주묻는질문 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자주묻는질문 정정 총 갯수
	 * @exception
	 */
	int retrieveBdFaqCrctListCnt(CmmDefaultVO searchVO);

}
