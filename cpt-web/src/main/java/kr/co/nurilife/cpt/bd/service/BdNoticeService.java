package kr.co.nurilife.cpt.bd.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : BdNoticeService.java
 * @Description : 공지사항 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.22     박지영         최초생성
 * @ 2020.06.17     신미경         CSR-2020-0833 금감원 지적사항 반영
 * @ 2022.05.08     박지영         CSR-2022-0851 조회조건 추가
 * @ 2022.07.28     신미경         CSR-2022-0023 차세대 전환 대응
 * @ 2024.06.26     권혁진         CSR-2024-0201 조회조건 추가
 *
 * @author 누리생명 고객포털 개발팀 (박지영)
 * @since 2018.03.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface BdNoticeService {

	/**
	 * 공지사항을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 BdNoticeVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registBdNotice(BdNoticeVO vo) throws Exception;

	/**
	 * 공지사항을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 BdNoticeVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyBdNotice(BdNoticeVO vo) throws Exception;

	/**
	 * 공지사항을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 BdNoticeVO
	 * @return void형
	 * @exception Exception
	 */
	void removeBdNotice(BdNoticeVO vo) throws Exception;

	/**
	 * 공지사항을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 BdNoticeVO
	 * @return 조회한 공지사항
	 * @exception Exception
	 */
	BdNoticeVO retrieveBdNotice(BdNoticeVO vo) throws Exception;

	/**
	 * 공지사항 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 공지사항 목록
	 * @exception Exception
	 */
	List<?> retrieveBdNoticeList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 공지사항 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 공지사항 총 갯수
	 * @exception
	 */
	int retrieveBdNoticeListCnt(CmmDefaultVO searchVO);

}
