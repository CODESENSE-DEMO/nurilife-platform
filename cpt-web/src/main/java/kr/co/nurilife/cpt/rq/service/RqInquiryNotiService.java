package kr.co.nurilife.cpt.rq.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RqInquiryNotiService.java
 * @Description : 온라인문의 통지 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.07     이정민         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (이정민)
 * @since 2018.03.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RqInquiryNotiService {

	/**
	 * 온라인문의 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RqInquiryNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registRqInquiryNoti(RqInquiryNotiVO vo) throws Exception;

	/**
	 * 온라인문의 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RqInquiryNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyRqInquiryNoti(RqInquiryNotiVO vo) throws Exception;

	/**
	 * 온라인문의 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RqInquiryNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void removeRqInquiryNoti(RqInquiryNotiVO vo) throws Exception;

	/**
	 * 온라인문의 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqInquiryNotiVO
	 * @return 조회한 온라인문의 통지
	 * @exception Exception
	 */
	RqInquiryNotiVO retrieveRqInquiryNoti(RqInquiryNotiVO vo) throws Exception;

	/**
	 * 온라인문의 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 온라인문의 통지 목록
	 * @exception Exception
	 */
	List<?> retrieveRqInquiryNotiList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 온라인문의 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 온라인문의 통지 총 갯수
	 * @exception
	 */
	int retrieveRqInquiryNotiListCnt(CmmDefaultVO searchVO);

}
