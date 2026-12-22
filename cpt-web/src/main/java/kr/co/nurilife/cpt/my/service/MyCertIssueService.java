package kr.co.nurilife.cpt.my.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : MyCertIssueService.java
 * @Description : 증명서발급 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.18     임재현         최초생성
 * @ 2020.01.25     임재현         CSR-2020-0563 컬럼 추가에 따른 수정
 * @ 2020.01.26     조은비         CSR-2020-0751 개인정보 마스킹 적용
 *
 * @author 누리생명 고객포털 개발팀 (임재현)
 * @since 2018.03.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface MyCertIssueService {

	/**
	 * 증명서발급을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 MyCertIssueVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registMyCertIssue(MyCertIssueVO vo) throws Exception;

	/**
	 * 증명서발급을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 MyCertIssueVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyMyCertIssue(MyCertIssueVO vo) throws Exception;

	/**
	 * 증명서발급을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 MyCertIssueVO
	 * @return void형
	 * @exception Exception
	 */
	void removeMyCertIssue(MyCertIssueVO vo) throws Exception;

	/**
	 * 증명서발급을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MyCertIssueVO
	 * @return 조회한 증명서발급
	 * @exception Exception
	 */
	MyCertIssueVO retrieveMyCertIssue(MyCertIssueVO vo) throws Exception;

	/**
	 * 증명서발급 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 증명서발급 목록
	 * @exception Exception
	 */
	List<?> retrieveMyCertIssueList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 증명서발급 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 증명서발급 총 갯수
	 * @exception
	 */
	int retrieveMyCertIssueListCnt(CmmDefaultVO searchVO);

}
