package kr.co.nurilife.ccs.ws.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.ws.service.WsWorkPlanDtlVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : WsWorkPlanDtlDAO.java
 * @Description : 근무계획 상세에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.06     장혜린         최초생성
 * @ 2024.09.20     권혁진         CSR-2024-0759 신규 상품 대응
 *
 * @author 누리생명 콜센터시스템 개발팀 (장혜린)
 * @since 2013.09.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("wsWorkPlanDtlDAO")
public class WsWorkPlanDtlDAO extends EgovAbstractMapper {

	/**
	 * 근무계획 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 WsWorkPlanDtlVO
	 * @exception Exception
	 */
	public void insertWsWorkPlanDtl(WsWorkPlanDtlVO vo) throws Exception {
		insert("wsWorkPlanDtlDAO.insertWsWorkPlanDtl", vo);
	}

	/**
	 * 근무계획 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 WsWorkPlanDtlVO
	 * @exception Exception
	 */
	public void updateWsWorkPlanDtl(WsWorkPlanDtlVO vo) throws Exception {
		update("wsWorkPlanDtlDAO.updateWsWorkPlanDtl", vo);
	}

	/**
	 * 근무계획 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 WsWorkPlanDtlVO
	 * @exception Exception
	 */
	public void deleteWsWorkPlanDtl(WsWorkPlanDtlVO vo) throws Exception {
		delete("wsWorkPlanDtlDAO.deleteWsWorkPlanDtl", vo);
	}

	/**
	 * 근무계획 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsWorkPlanDtlVO
	 * @return 조회한 근무계획 상세
	 * @exception Exception
	 */
	public WsWorkPlanDtlVO selectWsWorkPlanDtl(WsWorkPlanDtlVO vo) throws Exception {
		return (WsWorkPlanDtlVO) selectOne("wsWorkPlanDtlDAO.selectWsWorkPlanDtl", vo);
	}

	/**
	 * 근무계획 상세 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 근무계획 상세 목록
	 * @exception Exception
	 */
	public List<?> selectWsWorkPlanDtlList(CmmDefaultVO searchVO) throws Exception {
		return selectList("wsWorkPlanDtlDAO.selectWsWorkPlanDtlList", searchVO);
	}

	/**
	 * 근무계획 상세 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 근무계획 상세 총 갯수
	 * @exception
	 */
	public int selectWsWorkPlanDtlListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("wsWorkPlanDtlDAO.selectWsWorkPlanDtlListTotCnt", searchVO);
	}

}
