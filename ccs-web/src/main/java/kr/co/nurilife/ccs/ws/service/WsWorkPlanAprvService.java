package kr.co.nurilife.ccs.ws.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : WsWorkPlanAprvService.java
 * @Description : 근무계획 결재 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.25     장혜린         최초생성
 * @ 2019.02.20     최동욱         CSR-2019-0028 예외처리 보완
 * @ 2019.07.17     황보람         CSR-2019-0628 화면 항목 변경
 * @ 2022.02.02     김성훈         CSR-2022-0738 페이징 오류 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (장혜린)
 * @since 2013.09.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface WsWorkPlanAprvService {

	/**
	 * 근무계획 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 WsWorkPlanAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertWsWorkPlanAprv(WsWorkPlanAprvVO vo) throws Exception;

	/**
	 * 근무계획 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 WsWorkPlanAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void updateWsWorkPlanAprv(WsWorkPlanAprvVO vo) throws Exception;

	/**
	 * 근무계획 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 WsWorkPlanAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteWsWorkPlanAprv(WsWorkPlanAprvVO vo) throws Exception;

	/**
	 * 근무계획 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsWorkPlanAprvVO
	 * @return 조회한 근무계획 결재
	 * @exception Exception
	 */
	WsWorkPlanAprvVO selectWsWorkPlanAprv(WsWorkPlanAprvVO vo) throws Exception;

	/**
	 * 근무계획 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 근무계획 결재 목록
	 * @exception Exception
	 */
	List<?> selectWsWorkPlanAprvList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 근무계획 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 근무계획 결재 총 갯수
	 * @exception
	 */
	int selectWsWorkPlanAprvListTotCnt(CmmDefaultVO searchVO);

}
