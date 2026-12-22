package kr.co.nurilife.dws.rp.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RpSubscriptionNotiService.java
 * @Description : 보고서구독 통지 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.24     신미경         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (신미경)
 * @since 2017.01.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RpSubscriptionNotiService {

	/**
	 * 보고서구독 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RpSubscriptionNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registRpSubscriptionNoti(RpSubscriptionNotiVO vo) throws Exception;

	/**
	 * 보고서구독 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RpSubscriptionNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyRpSubscriptionNoti(RpSubscriptionNotiVO vo) throws Exception;

	/**
	 * 보고서구독 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RpSubscriptionNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void removeRpSubscriptionNoti(RpSubscriptionNotiVO vo) throws Exception;

	/**
	 * 보고서구독 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RpSubscriptionNotiVO
	 * @return 조회한 보고서구독 통지
	 * @exception Exception
	 */
	RpSubscriptionNotiVO retrieveRpSubscriptionNoti(RpSubscriptionNotiVO vo) throws Exception;

	/**
	 * 보고서구독 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보고서구독 통지 목록
	 * @exception Exception
	 */
	List<?> retrieveRpSubscriptionNotiList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 보고서구독 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보고서구독 통지 총 갯수
	 * @exception
	 */
	int retrieveRpSubscriptionNotiListCnt(CmmDefaultVO searchVO);

}
