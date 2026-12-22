package kr.co.nurilife.ccs.ws.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.ws.service.WsWorkPlanHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : WsWorkPlanHistDAO.java
 * @Description : 근무계획 변경이력에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.17     박지영         최초생성
 * @ 2017.03.17     최동욱         CSR-2017-0255 상품 개정 반영
 * @ 2020.05.08     임재현         CSR-2020-0232 상품 개정 반영
 * @ 2020.07.12     윤태식         CSR-2020-0253 권한 체크 추가
 * @ 2024.06.08     정수진         CSR-2024-0777 페이징 오류 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (박지영)
 * @since 2013.09.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("wsWorkPlanHistDAO")
public class WsWorkPlanHistDAO extends EgovAbstractMapper {

	/**
	 * 근무계획 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 WsWorkPlanHistVO
	 * @exception Exception
	 */
	public void insertWsWorkPlanHist(WsWorkPlanHistVO vo) throws Exception {
		insert("wsWorkPlanHistDAO.insertWsWorkPlanHist", vo);
	}

	/**
	 * 근무계획 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 WsWorkPlanHistVO
	 * @exception Exception
	 */
	public void updateWsWorkPlanHist(WsWorkPlanHistVO vo) throws Exception {
		update("wsWorkPlanHistDAO.updateWsWorkPlanHist", vo);
	}

	/**
	 * 근무계획 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 WsWorkPlanHistVO
	 * @exception Exception
	 */
	public void deleteWsWorkPlanHist(WsWorkPlanHistVO vo) throws Exception {
		delete("wsWorkPlanHistDAO.deleteWsWorkPlanHist", vo);
	}

	/**
	 * 근무계획 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsWorkPlanHistVO
	 * @return 조회한 근무계획 변경이력
	 * @exception Exception
	 */
	public WsWorkPlanHistVO selectWsWorkPlanHist(WsWorkPlanHistVO vo) throws Exception {
		return (WsWorkPlanHistVO) selectOne("wsWorkPlanHistDAO.selectWsWorkPlanHist", vo);
	}

	/**
	 * 근무계획 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 근무계획 변경이력 목록
	 * @exception Exception
	 */
	public List<?> selectWsWorkPlanHistList(CmmDefaultVO searchVO) throws Exception {
		return selectList("wsWorkPlanHistDAO.selectWsWorkPlanHistList", searchVO);
	}

	/**
	 * 근무계획 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 근무계획 변경이력 총 갯수
	 * @exception
	 */
	public int selectWsWorkPlanHistListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("wsWorkPlanHistDAO.selectWsWorkPlanHistListTotCnt", searchVO);
	}

}
