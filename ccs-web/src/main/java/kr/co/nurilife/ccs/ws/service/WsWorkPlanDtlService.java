package kr.co.nurilife.ccs.ws.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : WsWorkPlanDtlService.java
 * @Description : 근무계획 상세 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.27     최동욱         최초생성
 * @ 2014.08.15     윤태식         CSR-2014-0116 컬럼 추가에 따른 수정
 * @ 2016.04.09     신미경         CSR-2016-0237 페이징 오류 수정
 * @ 2023.08.26     황보람         CSR-2023-0274 운영 오류 수정
 * @ 2024.03.14     정수진         CSR-2024-0228 개인정보 마스킹 적용
 *
 * @author 누리생명 콜센터시스템 개발팀 (최동욱)
 * @since 2013.09.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface WsWorkPlanDtlService {

	/**
	 * 근무계획 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 WsWorkPlanDtlVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertWsWorkPlanDtl(WsWorkPlanDtlVO vo) throws Exception;

	/**
	 * 근무계획 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 WsWorkPlanDtlVO
	 * @return void형
	 * @exception Exception
	 */
	void updateWsWorkPlanDtl(WsWorkPlanDtlVO vo) throws Exception;

	/**
	 * 근무계획 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 WsWorkPlanDtlVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteWsWorkPlanDtl(WsWorkPlanDtlVO vo) throws Exception;

	/**
	 * 근무계획 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsWorkPlanDtlVO
	 * @return 조회한 근무계획 상세
	 * @exception Exception
	 */
	WsWorkPlanDtlVO selectWsWorkPlanDtl(WsWorkPlanDtlVO vo) throws Exception;

	/**
	 * 근무계획 상세 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 근무계획 상세 목록
	 * @exception Exception
	 */
	List<?> selectWsWorkPlanDtlList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 근무계획 상세 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 근무계획 상세 총 갯수
	 * @exception
	 */
	int selectWsWorkPlanDtlListTotCnt(CmmDefaultVO searchVO);

}
