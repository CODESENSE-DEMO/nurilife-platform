package kr.co.nurilife.ccs.ws.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.ws.service.WsSkillGroupHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : WsSkillGroupHistDAO.java
 * @Description : 스킬그룹 변경이력에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.03     최동욱         최초생성
 * @ 2024.02.14     임재현         CSR-2024-0843 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 콜센터시스템 개발팀 (최동욱)
 * @since 2013.09.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("wsSkillGroupHistDAO")
public class WsSkillGroupHistDAO extends EgovAbstractMapper {

	/**
	 * 스킬그룹 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 WsSkillGroupHistVO
	 * @exception Exception
	 */
	public void insertWsSkillGroupHist(WsSkillGroupHistVO vo) throws Exception {
		insert("wsSkillGroupHistDAO.insertWsSkillGroupHist", vo);
	}

	/**
	 * 스킬그룹 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 WsSkillGroupHistVO
	 * @exception Exception
	 */
	public void updateWsSkillGroupHist(WsSkillGroupHistVO vo) throws Exception {
		update("wsSkillGroupHistDAO.updateWsSkillGroupHist", vo);
	}

	/**
	 * 스킬그룹 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 WsSkillGroupHistVO
	 * @exception Exception
	 */
	public void deleteWsSkillGroupHist(WsSkillGroupHistVO vo) throws Exception {
		delete("wsSkillGroupHistDAO.deleteWsSkillGroupHist", vo);
	}

	/**
	 * 스킬그룹 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsSkillGroupHistVO
	 * @return 조회한 스킬그룹 변경이력
	 * @exception Exception
	 */
	public WsSkillGroupHistVO selectWsSkillGroupHist(WsSkillGroupHistVO vo) throws Exception {
		return (WsSkillGroupHistVO) selectOne("wsSkillGroupHistDAO.selectWsSkillGroupHist", vo);
	}

	/**
	 * 스킬그룹 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 스킬그룹 변경이력 목록
	 * @exception Exception
	 */
	public List<?> selectWsSkillGroupHistList(CmmDefaultVO searchVO) throws Exception {
		return selectList("wsSkillGroupHistDAO.selectWsSkillGroupHistList", searchVO);
	}

	/**
	 * 스킬그룹 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 스킬그룹 변경이력 총 갯수
	 * @exception
	 */
	public int selectWsSkillGroupHistListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("wsSkillGroupHistDAO.selectWsSkillGroupHistListTotCnt", searchVO);
	}

}
