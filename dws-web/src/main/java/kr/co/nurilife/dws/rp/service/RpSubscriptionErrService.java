package kr.co.nurilife.dws.rp.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RpSubscriptionErrService.java
 * @Description : 보고서구독 오류 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.19     정수진         최초생성
 * @ 2020.10.26     신미경         CSR-2020-0304 금감원 지적사항 반영
 * @ 2021.03.18     최동욱         CSR-2021-0223 신규 상품 대응
 *
 * @author 누리생명 정보계시스템 개발팀 (정수진)
 * @since 2017.01.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RpSubscriptionErrService {

	/**
	 * 보고서구독 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RpSubscriptionErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registRpSubscriptionErr(RpSubscriptionErrVO vo) throws Exception;

	/**
	 * 보고서구독 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RpSubscriptionErrVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyRpSubscriptionErr(RpSubscriptionErrVO vo) throws Exception;

	/**
	 * 보고서구독 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RpSubscriptionErrVO
	 * @return void형
	 * @exception Exception
	 */
	void removeRpSubscriptionErr(RpSubscriptionErrVO vo) throws Exception;

	/**
	 * 보고서구독 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RpSubscriptionErrVO
	 * @return 조회한 보고서구독 오류
	 * @exception Exception
	 */
	RpSubscriptionErrVO retrieveRpSubscriptionErr(RpSubscriptionErrVO vo) throws Exception;

	/**
	 * 보고서구독 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보고서구독 오류 목록
	 * @exception Exception
	 */
	List<?> retrieveRpSubscriptionErrList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 보고서구독 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보고서구독 오류 총 갯수
	 * @exception
	 */
	int retrieveRpSubscriptionErrListCnt(CmmDefaultVO searchVO);

}
