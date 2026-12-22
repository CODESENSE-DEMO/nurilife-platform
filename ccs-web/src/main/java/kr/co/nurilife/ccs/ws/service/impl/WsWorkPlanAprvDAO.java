package kr.co.nurilife.ccs.ws.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.ws.service.WsWorkPlanAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : WsWorkPlanAprvDAO.java
 * @Description : 근무계획 결재에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.24     서준호         최초생성
 * @ 2016.02.18     정수진         CSR-2016-0693 화면 항목 변경
 * @ 2024.10.10     신미경         CSR-2024-0690 금감원 지적사항 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (서준호)
 * @since 2013.09.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("wsWorkPlanAprvDAO")
public class WsWorkPlanAprvDAO extends EgovAbstractMapper {

	/**
	 * 근무계획 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 WsWorkPlanAprvVO
	 * @exception Exception
	 */
	public void insertWsWorkPlanAprv(WsWorkPlanAprvVO vo) throws Exception {
		insert("wsWorkPlanAprvDAO.insertWsWorkPlanAprv", vo);
	}

	/**
	 * 근무계획 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 WsWorkPlanAprvVO
	 * @exception Exception
	 */
	public void updateWsWorkPlanAprv(WsWorkPlanAprvVO vo) throws Exception {
		update("wsWorkPlanAprvDAO.updateWsWorkPlanAprv", vo);
	}

	/**
	 * 근무계획 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 WsWorkPlanAprvVO
	 * @exception Exception
	 */
	public void deleteWsWorkPlanAprv(WsWorkPlanAprvVO vo) throws Exception {
		delete("wsWorkPlanAprvDAO.deleteWsWorkPlanAprv", vo);
	}

	/**
	 * 근무계획 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsWorkPlanAprvVO
	 * @return 조회한 근무계획 결재
	 * @exception Exception
	 */
	public WsWorkPlanAprvVO selectWsWorkPlanAprv(WsWorkPlanAprvVO vo) throws Exception {
		return (WsWorkPlanAprvVO) selectOne("wsWorkPlanAprvDAO.selectWsWorkPlanAprv", vo);
	}

	/**
	 * 근무계획 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 근무계획 결재 목록
	 * @exception Exception
	 */
	public List<?> selectWsWorkPlanAprvList(CmmDefaultVO searchVO) throws Exception {
		return selectList("wsWorkPlanAprvDAO.selectWsWorkPlanAprvList", searchVO);
	}

	/**
	 * 근무계획 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 근무계획 결재 총 갯수
	 * @exception
	 */
	public int selectWsWorkPlanAprvListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("wsWorkPlanAprvDAO.selectWsWorkPlanAprvListTotCnt", searchVO);
	}

}
