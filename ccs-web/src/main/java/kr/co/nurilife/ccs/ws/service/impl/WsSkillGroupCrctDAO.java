package kr.co.nurilife.ccs.ws.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.ws.service.WsSkillGroupCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : WsSkillGroupCrctDAO.java
 * @Description : 스킬그룹 정정에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.10     장혜린         최초생성
 * @ 2016.02.16     조은비         CSR-2016-0676 예외처리 보완
 * @ 2019.02.12     강민호         CSR-2019-0194 운영 오류 수정
 * @ 2019.05.03     강민호         CSR-2019-0209 정렬순서 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (장혜린)
 * @since 2013.09.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("wsSkillGroupCrctDAO")
public class WsSkillGroupCrctDAO extends EgovAbstractMapper {

	/**
	 * 스킬그룹 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 WsSkillGroupCrctVO
	 * @exception Exception
	 */
	public void insertWsSkillGroupCrct(WsSkillGroupCrctVO vo) throws Exception {
		insert("wsSkillGroupCrctDAO.insertWsSkillGroupCrct", vo);
	}

	/**
	 * 스킬그룹 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 WsSkillGroupCrctVO
	 * @exception Exception
	 */
	public void updateWsSkillGroupCrct(WsSkillGroupCrctVO vo) throws Exception {
		update("wsSkillGroupCrctDAO.updateWsSkillGroupCrct", vo);
	}

	/**
	 * 스킬그룹 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 WsSkillGroupCrctVO
	 * @exception Exception
	 */
	public void deleteWsSkillGroupCrct(WsSkillGroupCrctVO vo) throws Exception {
		delete("wsSkillGroupCrctDAO.deleteWsSkillGroupCrct", vo);
	}

	/**
	 * 스킬그룹 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsSkillGroupCrctVO
	 * @return 조회한 스킬그룹 정정
	 * @exception Exception
	 */
	public WsSkillGroupCrctVO selectWsSkillGroupCrct(WsSkillGroupCrctVO vo) throws Exception {
		return (WsSkillGroupCrctVO) selectOne("wsSkillGroupCrctDAO.selectWsSkillGroupCrct", vo);
	}

	/**
	 * 스킬그룹 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 스킬그룹 정정 목록
	 * @exception Exception
	 */
	public List<?> selectWsSkillGroupCrctList(CmmDefaultVO searchVO) throws Exception {
		return selectList("wsSkillGroupCrctDAO.selectWsSkillGroupCrctList", searchVO);
	}

	/**
	 * 스킬그룹 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 스킬그룹 정정 총 갯수
	 * @exception
	 */
	public int selectWsSkillGroupCrctListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("wsSkillGroupCrctDAO.selectWsSkillGroupCrctListTotCnt", searchVO);
	}

}
