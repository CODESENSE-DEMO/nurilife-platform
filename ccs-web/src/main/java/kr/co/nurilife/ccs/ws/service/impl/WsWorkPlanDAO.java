package kr.co.nurilife.ccs.ws.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.ws.service.WsWorkPlanVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : WsWorkPlanDAO.java
 * @Description : 근무계획에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.12     김성훈         최초생성
 * @ 2016.12.24     서준호         CSR-2016-0121 예외처리 보완
 * @ 2018.08.08     이정민         CSR-2018-0084 화면 항목 변경
 * @ 2018.10.05     박지영         CSR-2018-0337 페이징 오류 수정
 * @ 2023.12.22     임재현         CSR-2023-0259 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 콜센터시스템 개발팀 (김성훈)
 * @since 2013.09.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("wsWorkPlanDAO")
public class WsWorkPlanDAO extends EgovAbstractMapper {

	/**
	 * 근무계획을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 WsWorkPlanVO
	 * @exception Exception
	 */
	public void insertWsWorkPlan(WsWorkPlanVO vo) throws Exception {
		insert("wsWorkPlanDAO.insertWsWorkPlan", vo);
	}

	/**
	 * 근무계획을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 WsWorkPlanVO
	 * @exception Exception
	 */
	public void updateWsWorkPlan(WsWorkPlanVO vo) throws Exception {
		update("wsWorkPlanDAO.updateWsWorkPlan", vo);
	}

	/**
	 * 근무계획을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 WsWorkPlanVO
	 * @exception Exception
	 */
	public void deleteWsWorkPlan(WsWorkPlanVO vo) throws Exception {
		delete("wsWorkPlanDAO.deleteWsWorkPlan", vo);
	}

	/**
	 * 근무계획을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsWorkPlanVO
	 * @return 조회한 근무계획
	 * @exception Exception
	 */
	public WsWorkPlanVO selectWsWorkPlan(WsWorkPlanVO vo) throws Exception {
		return (WsWorkPlanVO) selectOne("wsWorkPlanDAO.selectWsWorkPlan", vo);
	}

	/**
	 * 근무계획 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 근무계획 목록
	 * @exception Exception
	 */
	public List<?> selectWsWorkPlanList(CmmDefaultVO searchVO) throws Exception {
		return selectList("wsWorkPlanDAO.selectWsWorkPlanList", searchVO);
	}

	/**
	 * 근무계획 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 근무계획 총 갯수
	 * @exception
	 */
	public int selectWsWorkPlanListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("wsWorkPlanDAO.selectWsWorkPlanListTotCnt", searchVO);
	}

}
