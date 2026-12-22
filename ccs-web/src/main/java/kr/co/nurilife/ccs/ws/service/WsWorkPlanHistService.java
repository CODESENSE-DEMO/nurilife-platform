package kr.co.nurilife.ccs.ws.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : WsWorkPlanHistService.java
 * @Description : 근무계획 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.01     김성훈         최초생성
 * @ 2018.12.13     박지영         CSR-2018-0378 권한 체크 추가
 * @ 2019.03.04     권혁진         CSR-2019-0269 화면 항목 변경
 * @ 2020.05.16     한승우         CSR-2020-0225 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 콜센터시스템 개발팀 (김성훈)
 * @since 2013.09.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface WsWorkPlanHistService {

	/**
	 * 근무계획 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 WsWorkPlanHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertWsWorkPlanHist(WsWorkPlanHistVO vo) throws Exception;

	/**
	 * 근무계획 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 WsWorkPlanHistVO
	 * @return void형
	 * @exception Exception
	 */
	void updateWsWorkPlanHist(WsWorkPlanHistVO vo) throws Exception;

	/**
	 * 근무계획 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 WsWorkPlanHistVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteWsWorkPlanHist(WsWorkPlanHistVO vo) throws Exception;

	/**
	 * 근무계획 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsWorkPlanHistVO
	 * @return 조회한 근무계획 변경이력
	 * @exception Exception
	 */
	WsWorkPlanHistVO selectWsWorkPlanHist(WsWorkPlanHistVO vo) throws Exception;

	/**
	 * 근무계획 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 근무계획 변경이력 목록
	 * @exception Exception
	 */
	List<?> selectWsWorkPlanHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 근무계획 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 근무계획 변경이력 총 갯수
	 * @exception
	 */
	int selectWsWorkPlanHistListTotCnt(CmmDefaultVO searchVO);

}
