package kr.co.nurilife.ccs.ws.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.ws.service.WsWorkPlanDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : WsWorkPlanDaySumDAO.java
 * @Description : 근무계획 일집계에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.10     장혜린         최초생성
 * @ 2015.08.03     윤태식         CSR-2015-0192 운영 오류 수정
 * @ 2016.12.25     이정민         CSR-2016-0032 상품 개정 반영
 * @ 2023.05.21     최동욱         CSR-2023-0292 차세대 전환 대응
 * @ 2023.10.12     박지영         CSR-2023-0168 금감원 지적사항 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (장혜린)
 * @since 2013.09.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("wsWorkPlanDaySumDAO")
public class WsWorkPlanDaySumDAO extends EgovAbstractMapper {

	/**
	 * 근무계획 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 WsWorkPlanDaySumVO
	 * @exception Exception
	 */
	public void insertWsWorkPlanDaySum(WsWorkPlanDaySumVO vo) throws Exception {
		insert("wsWorkPlanDaySumDAO.insertWsWorkPlanDaySum", vo);
	}

	/**
	 * 근무계획 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 WsWorkPlanDaySumVO
	 * @exception Exception
	 */
	public void updateWsWorkPlanDaySum(WsWorkPlanDaySumVO vo) throws Exception {
		update("wsWorkPlanDaySumDAO.updateWsWorkPlanDaySum", vo);
	}

	/**
	 * 근무계획 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 WsWorkPlanDaySumVO
	 * @exception Exception
	 */
	public void deleteWsWorkPlanDaySum(WsWorkPlanDaySumVO vo) throws Exception {
		delete("wsWorkPlanDaySumDAO.deleteWsWorkPlanDaySum", vo);
	}

	/**
	 * 근무계획 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsWorkPlanDaySumVO
	 * @return 조회한 근무계획 일집계
	 * @exception Exception
	 */
	public WsWorkPlanDaySumVO selectWsWorkPlanDaySum(WsWorkPlanDaySumVO vo) throws Exception {
		return (WsWorkPlanDaySumVO) selectOne("wsWorkPlanDaySumDAO.selectWsWorkPlanDaySum", vo);
	}

	/**
	 * 근무계획 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 근무계획 일집계 목록
	 * @exception Exception
	 */
	public List<?> selectWsWorkPlanDaySumList(CmmDefaultVO searchVO) throws Exception {
		return selectList("wsWorkPlanDaySumDAO.selectWsWorkPlanDaySumList", searchVO);
	}

	/**
	 * 근무계획 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 근무계획 일집계 총 갯수
	 * @exception
	 */
	public int selectWsWorkPlanDaySumListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("wsWorkPlanDaySumDAO.selectWsWorkPlanDaySumListTotCnt", searchVO);
	}

}
