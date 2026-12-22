package kr.co.nurilife.dws.rp.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RpSubscriptionDaySumService.java
 * @Description : 보고서구독 일집계 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.23     황보람         최초생성
 * @ 2018.08.13     황보람         CSR-2018-0397 성능 개선(인덱스 힌트 추가)
 * @ 2021.08.04     서준호         CSR-2021-0181 조회조건 추가
 * @ 2022.08.16     장혜린         CSR-2022-0265 신규 상품 대응
 * @ 2024.09.26     김성훈         CSR-2024-0879 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 정보계시스템 개발팀 (황보람)
 * @since 2017.01.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RpSubscriptionDaySumService {

	/**
	 * 보고서구독 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RpSubscriptionDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registRpSubscriptionDaySum(RpSubscriptionDaySumVO vo) throws Exception;

	/**
	 * 보고서구독 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RpSubscriptionDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyRpSubscriptionDaySum(RpSubscriptionDaySumVO vo) throws Exception;

	/**
	 * 보고서구독 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RpSubscriptionDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void removeRpSubscriptionDaySum(RpSubscriptionDaySumVO vo) throws Exception;

	/**
	 * 보고서구독 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RpSubscriptionDaySumVO
	 * @return 조회한 보고서구독 일집계
	 * @exception Exception
	 */
	RpSubscriptionDaySumVO retrieveRpSubscriptionDaySum(RpSubscriptionDaySumVO vo) throws Exception;

	/**
	 * 보고서구독 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보고서구독 일집계 목록
	 * @exception Exception
	 */
	List<?> retrieveRpSubscriptionDaySumList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 보고서구독 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보고서구독 일집계 총 갯수
	 * @exception
	 */
	int retrieveRpSubscriptionDaySumListCnt(CmmDefaultVO searchVO);

}
