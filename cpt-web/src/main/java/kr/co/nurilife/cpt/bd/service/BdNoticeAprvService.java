package kr.co.nurilife.cpt.bd.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : BdNoticeAprvService.java
 * @Description : 공지사항 결재 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.11     강민호         최초생성
 * @ 2020.02.07     윤태식         CSR-2020-0247 검색조건 기본값 변경
 * @ 2020.08.03     정수진         CSR-2020-0097 차세대 전환 대응
 * @ 2022.11.16     윤태식         CSR-2022-0292 차세대 전환 대응
 *
 * @author 누리생명 고객포털 개발팀 (강민호)
 * @since 2018.03.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface BdNoticeAprvService {

	/**
	 * 공지사항 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 BdNoticeAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registBdNoticeAprv(BdNoticeAprvVO vo) throws Exception;

	/**
	 * 공지사항 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 BdNoticeAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyBdNoticeAprv(BdNoticeAprvVO vo) throws Exception;

	/**
	 * 공지사항 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 BdNoticeAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void removeBdNoticeAprv(BdNoticeAprvVO vo) throws Exception;

	/**
	 * 공지사항 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 BdNoticeAprvVO
	 * @return 조회한 공지사항 결재
	 * @exception Exception
	 */
	BdNoticeAprvVO retrieveBdNoticeAprv(BdNoticeAprvVO vo) throws Exception;

	/**
	 * 공지사항 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 공지사항 결재 목록
	 * @exception Exception
	 */
	List<?> retrieveBdNoticeAprvList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 공지사항 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 공지사항 결재 총 갯수
	 * @exception
	 */
	int retrieveBdNoticeAprvListCnt(CmmDefaultVO searchVO);

}
