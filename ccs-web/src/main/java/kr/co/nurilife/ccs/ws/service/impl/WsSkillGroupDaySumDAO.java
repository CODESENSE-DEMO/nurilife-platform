package kr.co.nurilife.ccs.ws.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.ws.service.WsSkillGroupDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : WsSkillGroupDaySumDAO.java
 * @Description : 스킬그룹 일집계에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.10     오지은         최초생성
 * @ 2014.02.23     김성훈         CSR-2014-0099 페이징 오류 수정
 * @ 2020.09.08     한승우         CSR-2020-0520 신규 상품 대응
 *
 * @author 누리생명 콜센터시스템 개발팀 (오지은)
 * @since 2013.09.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("wsSkillGroupDaySumDAO")
public class WsSkillGroupDaySumDAO extends EgovAbstractMapper {

	/**
	 * 스킬그룹 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 WsSkillGroupDaySumVO
	 * @exception Exception
	 */
	public void insertWsSkillGroupDaySum(WsSkillGroupDaySumVO vo) throws Exception {
		insert("wsSkillGroupDaySumDAO.insertWsSkillGroupDaySum", vo);
	}

	/**
	 * 스킬그룹 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 WsSkillGroupDaySumVO
	 * @exception Exception
	 */
	public void updateWsSkillGroupDaySum(WsSkillGroupDaySumVO vo) throws Exception {
		update("wsSkillGroupDaySumDAO.updateWsSkillGroupDaySum", vo);
	}

	/**
	 * 스킬그룹 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 WsSkillGroupDaySumVO
	 * @exception Exception
	 */
	public void deleteWsSkillGroupDaySum(WsSkillGroupDaySumVO vo) throws Exception {
		delete("wsSkillGroupDaySumDAO.deleteWsSkillGroupDaySum", vo);
	}

	/**
	 * 스킬그룹 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsSkillGroupDaySumVO
	 * @return 조회한 스킬그룹 일집계
	 * @exception Exception
	 */
	public WsSkillGroupDaySumVO selectWsSkillGroupDaySum(WsSkillGroupDaySumVO vo) throws Exception {
		return (WsSkillGroupDaySumVO) selectOne("wsSkillGroupDaySumDAO.selectWsSkillGroupDaySum", vo);
	}

	/**
	 * 스킬그룹 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 스킬그룹 일집계 목록
	 * @exception Exception
	 */
	public List<?> selectWsSkillGroupDaySumList(CmmDefaultVO searchVO) throws Exception {
		return selectList("wsSkillGroupDaySumDAO.selectWsSkillGroupDaySumList", searchVO);
	}

	/**
	 * 스킬그룹 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 스킬그룹 일집계 총 갯수
	 * @exception
	 */
	public int selectWsSkillGroupDaySumListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("wsSkillGroupDaySumDAO.selectWsSkillGroupDaySumListTotCnt", searchVO);
	}

}
