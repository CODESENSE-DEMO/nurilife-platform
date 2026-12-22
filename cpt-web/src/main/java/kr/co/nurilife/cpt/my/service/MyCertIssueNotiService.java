package kr.co.nurilife.cpt.my.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : MyCertIssueNotiService.java
 * @Description : 증명서발급 통지 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.03     서준호         최초생성
 * @ 2019.12.07     임재현         CSR-2019-0613 운영 오류 수정
 * @ 2021.07.17     신미경         CSR-2021-0797 금감원 지적사항 반영
 * @ 2021.07.20     한승우         CSR-2021-0525 운영 오류 수정
 *
 * @author 누리생명 고객포털 개발팀 (서준호)
 * @since 2018.03.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface MyCertIssueNotiService {

	/**
	 * 증명서발급 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 MyCertIssueNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registMyCertIssueNoti(MyCertIssueNotiVO vo) throws Exception;

	/**
	 * 증명서발급 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 MyCertIssueNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyMyCertIssueNoti(MyCertIssueNotiVO vo) throws Exception;

	/**
	 * 증명서발급 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 MyCertIssueNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void removeMyCertIssueNoti(MyCertIssueNotiVO vo) throws Exception;

	/**
	 * 증명서발급 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MyCertIssueNotiVO
	 * @return 조회한 증명서발급 통지
	 * @exception Exception
	 */
	MyCertIssueNotiVO retrieveMyCertIssueNoti(MyCertIssueNotiVO vo) throws Exception;

	/**
	 * 증명서발급 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 증명서발급 통지 목록
	 * @exception Exception
	 */
	List<?> retrieveMyCertIssueNotiList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 증명서발급 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 증명서발급 통지 총 갯수
	 * @exception
	 */
	int retrieveMyCertIssueNotiListCnt(CmmDefaultVO searchVO);

}
