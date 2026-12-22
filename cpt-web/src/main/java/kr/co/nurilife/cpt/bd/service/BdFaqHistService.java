package kr.co.nurilife.cpt.bd.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : BdFaqHistService.java
 * @Description : 자주묻는질문 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.24     임재현         최초생성
 * @ 2020.11.07     서준호         CSR-2020-0194 화면 항목 변경
 *
 * @author 누리생명 고객포털 개발팀 (임재현)
 * @since 2018.03.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface BdFaqHistService {

	/**
	 * 자주묻는질문 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 BdFaqHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registBdFaqHist(BdFaqHistVO vo) throws Exception;

	/**
	 * 자주묻는질문 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 BdFaqHistVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyBdFaqHist(BdFaqHistVO vo) throws Exception;

	/**
	 * 자주묻는질문 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 BdFaqHistVO
	 * @return void형
	 * @exception Exception
	 */
	void removeBdFaqHist(BdFaqHistVO vo) throws Exception;

	/**
	 * 자주묻는질문 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 BdFaqHistVO
	 * @return 조회한 자주묻는질문 변경이력
	 * @exception Exception
	 */
	BdFaqHistVO retrieveBdFaqHist(BdFaqHistVO vo) throws Exception;

	/**
	 * 자주묻는질문 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자주묻는질문 변경이력 목록
	 * @exception Exception
	 */
	List<?> retrieveBdFaqHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 자주묻는질문 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자주묻는질문 변경이력 총 갯수
	 * @exception
	 */
	int retrieveBdFaqHistListCnt(CmmDefaultVO searchVO);

}
