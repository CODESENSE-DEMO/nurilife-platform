package kr.co.nurilife.nbs.sy.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : SyNoticeService.java
 * @Description : 공지사항 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.19     이정민         최초생성
 * @ 2013.06.17     박지영         CSR-2013-0375 권한 체크 추가
 * @ 2013.11.14     한승우         CSR-2013-0228 검색조건 기본값 변경
 * @ 2021.02.09     박지영         CSR-2021-0839 페이징 오류 수정
 * @ 2021.11.24     신미경         CSR-2021-0070 차세대 전환 대응
 *
 * @author 누리생명 신계약시스템 구축 TF (이정민)
 * @since 2011.03.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface SyNoticeService {

	/**
	 * 공지사항을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SyNoticeVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertSyNotice(SyNoticeVO vo) throws Exception;

	/**
	 * 공지사항을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SyNoticeVO
	 * @return void형
	 * @exception Exception
	 */
	void updateSyNotice(SyNoticeVO vo) throws Exception;

	/**
	 * 공지사항을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SyNoticeVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteSyNotice(SyNoticeVO vo) throws Exception;

	/**
	 * 공지사항을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SyNoticeVO
	 * @return 조회한 공지사항
	 * @exception Exception
	 */
	SyNoticeVO selectSyNotice(SyNoticeVO vo) throws Exception;

	/**
	 * 공지사항 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 공지사항 목록
	 * @exception Exception
	 */
	List<?> selectSyNoticeList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 공지사항 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 공지사항 총 갯수
	 * @exception
	 */
	int selectSyNoticeListTotCnt(CmmDefaultVO searchVO);

}
