package kr.co.nurilife.ccs.ws.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : WsWorkPlanDaySumService.java
 * @Description : 근무계획 일집계 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.11     최동욱         최초생성
 * @ 2016.03.11     황보람         CSR-2016-0030 성능 개선(인덱스 힌트 추가)
 * @ 2016.07.07     박지영         CSR-2016-0582 검색조건 기본값 변경
 * @ 2018.01.12     김성훈         CSR-2018-0572 신규 상품 대응
 * @ 2022.12.02     권혁진         CSR-2022-0724 개인정보 마스킹 적용
 *
 * @author 누리생명 콜센터시스템 개발팀 (최동욱)
 * @since 2013.09.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface WsWorkPlanDaySumService {

	/**
	 * 근무계획 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 WsWorkPlanDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertWsWorkPlanDaySum(WsWorkPlanDaySumVO vo) throws Exception;

	/**
	 * 근무계획 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 WsWorkPlanDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void updateWsWorkPlanDaySum(WsWorkPlanDaySumVO vo) throws Exception;

	/**
	 * 근무계획 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 WsWorkPlanDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteWsWorkPlanDaySum(WsWorkPlanDaySumVO vo) throws Exception;

	/**
	 * 근무계획 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsWorkPlanDaySumVO
	 * @return 조회한 근무계획 일집계
	 * @exception Exception
	 */
	WsWorkPlanDaySumVO selectWsWorkPlanDaySum(WsWorkPlanDaySumVO vo) throws Exception;

	/**
	 * 근무계획 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 근무계획 일집계 목록
	 * @exception Exception
	 */
	List<?> selectWsWorkPlanDaySumList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 근무계획 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 근무계획 일집계 총 갯수
	 * @exception
	 */
	int selectWsWorkPlanDaySumListTotCnt(CmmDefaultVO searchVO);

}
