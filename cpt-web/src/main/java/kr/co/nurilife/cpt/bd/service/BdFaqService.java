package kr.co.nurilife.cpt.bd.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : BdFaqService.java
 * @Description : 자주묻는질문 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.15     서준호         최초생성
 * @ 2020.05.25     황보람         CSR-2020-0064 금감원 지적사항 반영
 *
 * @author 누리생명 고객포털 개발팀 (서준호)
 * @since 2018.03.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface BdFaqService {

	/**
	 * 자주묻는질문을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 BdFaqVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registBdFaq(BdFaqVO vo) throws Exception;

	/**
	 * 자주묻는질문을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 BdFaqVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyBdFaq(BdFaqVO vo) throws Exception;

	/**
	 * 자주묻는질문을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 BdFaqVO
	 * @return void형
	 * @exception Exception
	 */
	void removeBdFaq(BdFaqVO vo) throws Exception;

	/**
	 * 자주묻는질문을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 BdFaqVO
	 * @return 조회한 자주묻는질문
	 * @exception Exception
	 */
	BdFaqVO retrieveBdFaq(BdFaqVO vo) throws Exception;

	/**
	 * 자주묻는질문 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자주묻는질문 목록
	 * @exception Exception
	 */
	List<?> retrieveBdFaqList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 자주묻는질문 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자주묻는질문 총 갯수
	 * @exception
	 */
	int retrieveBdFaqListCnt(CmmDefaultVO searchVO);

}
