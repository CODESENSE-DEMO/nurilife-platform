package kr.co.nurilife.cpt.my.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : MyCertIssueHistService.java
 * @Description : 증명서발급 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.14     서준호         최초생성
 * @ 2023.07.01     김성훈         CSR-2023-0371 상품 개정 반영
 *
 * @author 누리생명 고객포털 개발팀 (서준호)
 * @since 2018.03.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface MyCertIssueHistService {

	/**
	 * 증명서발급 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 MyCertIssueHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registMyCertIssueHist(MyCertIssueHistVO vo) throws Exception;

	/**
	 * 증명서발급 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 MyCertIssueHistVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyMyCertIssueHist(MyCertIssueHistVO vo) throws Exception;

	/**
	 * 증명서발급 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 MyCertIssueHistVO
	 * @return void형
	 * @exception Exception
	 */
	void removeMyCertIssueHist(MyCertIssueHistVO vo) throws Exception;

	/**
	 * 증명서발급 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MyCertIssueHistVO
	 * @return 조회한 증명서발급 변경이력
	 * @exception Exception
	 */
	MyCertIssueHistVO retrieveMyCertIssueHist(MyCertIssueHistVO vo) throws Exception;

	/**
	 * 증명서발급 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 증명서발급 변경이력 목록
	 * @exception Exception
	 */
	List<?> retrieveMyCertIssueHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 증명서발급 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 증명서발급 변경이력 총 갯수
	 * @exception
	 */
	int retrieveMyCertIssueHistListCnt(CmmDefaultVO searchVO);

}
