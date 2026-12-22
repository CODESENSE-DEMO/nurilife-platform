package kr.co.nurilife.ccs.ws.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.ws.service.WsSkillGroupVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : WsSkillGroupDAO.java
 * @Description : 스킬그룹에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.11     이정민         최초생성
 * @ 2015.07.12     조은비         CSR-2015-0878 운영 오류 수정
 * @ 2016.10.09     임재현         CSR-2016-0098 정렬순서 변경
 * @ 2021.09.20     서준호         CSR-2021-0032 페이징 오류 수정
 * @ 2022.04.11     정수진         CSR-2022-0505 권한 체크 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (이정민)
 * @since 2013.09.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("wsSkillGroupDAO")
public class WsSkillGroupDAO extends EgovAbstractMapper {

	/**
	 * 스킬그룹을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 WsSkillGroupVO
	 * @exception Exception
	 */
	public void insertWsSkillGroup(WsSkillGroupVO vo) throws Exception {
		insert("wsSkillGroupDAO.insertWsSkillGroup", vo);
	}

	/**
	 * 스킬그룹을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 WsSkillGroupVO
	 * @exception Exception
	 */
	public void updateWsSkillGroup(WsSkillGroupVO vo) throws Exception {
		update("wsSkillGroupDAO.updateWsSkillGroup", vo);
	}

	/**
	 * 스킬그룹을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 WsSkillGroupVO
	 * @exception Exception
	 */
	public void deleteWsSkillGroup(WsSkillGroupVO vo) throws Exception {
		delete("wsSkillGroupDAO.deleteWsSkillGroup", vo);
	}

	/**
	 * 스킬그룹을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsSkillGroupVO
	 * @return 조회한 스킬그룹
	 * @exception Exception
	 */
	public WsSkillGroupVO selectWsSkillGroup(WsSkillGroupVO vo) throws Exception {
		return (WsSkillGroupVO) selectOne("wsSkillGroupDAO.selectWsSkillGroup", vo);
	}

	/**
	 * 스킬그룹 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 스킬그룹 목록
	 * @exception Exception
	 */
	public List<?> selectWsSkillGroupList(CmmDefaultVO searchVO) throws Exception {
		return selectList("wsSkillGroupDAO.selectWsSkillGroupList", searchVO);
	}

	/**
	 * 스킬그룹 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 스킬그룹 총 갯수
	 * @exception
	 */
	public int selectWsSkillGroupListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("wsSkillGroupDAO.selectWsSkillGroupListTotCnt", searchVO);
	}

}
