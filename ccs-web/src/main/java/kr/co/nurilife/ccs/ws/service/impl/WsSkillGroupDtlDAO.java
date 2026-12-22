package kr.co.nurilife.ccs.ws.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.ws.service.WsSkillGroupDtlVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : WsSkillGroupDtlDAO.java
 * @Description : 스킬그룹 상세에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.21     강민호         최초생성
 * @ 2015.06.14     한승우         CSR-2015-0394 조회조건 추가
 * @ 2020.08.17     조은비         CSR-2020-0402 권한 체크 추가
 * @ 2021.11.04     신미경         CSR-2021-0199 불필요 로그 정리
 * @ 2022.04.05     서준호         CSR-2022-0390 권한 체크 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (강민호)
 * @since 2013.09.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("wsSkillGroupDtlDAO")
public class WsSkillGroupDtlDAO extends EgovAbstractMapper {

	/**
	 * 스킬그룹 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 WsSkillGroupDtlVO
	 * @exception Exception
	 */
	public void insertWsSkillGroupDtl(WsSkillGroupDtlVO vo) throws Exception {
		insert("wsSkillGroupDtlDAO.insertWsSkillGroupDtl", vo);
	}

	/**
	 * 스킬그룹 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 WsSkillGroupDtlVO
	 * @exception Exception
	 */
	public void updateWsSkillGroupDtl(WsSkillGroupDtlVO vo) throws Exception {
		update("wsSkillGroupDtlDAO.updateWsSkillGroupDtl", vo);
	}

	/**
	 * 스킬그룹 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 WsSkillGroupDtlVO
	 * @exception Exception
	 */
	public void deleteWsSkillGroupDtl(WsSkillGroupDtlVO vo) throws Exception {
		delete("wsSkillGroupDtlDAO.deleteWsSkillGroupDtl", vo);
	}

	/**
	 * 스킬그룹 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsSkillGroupDtlVO
	 * @return 조회한 스킬그룹 상세
	 * @exception Exception
	 */
	public WsSkillGroupDtlVO selectWsSkillGroupDtl(WsSkillGroupDtlVO vo) throws Exception {
		return (WsSkillGroupDtlVO) selectOne("wsSkillGroupDtlDAO.selectWsSkillGroupDtl", vo);
	}

	/**
	 * 스킬그룹 상세 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 스킬그룹 상세 목록
	 * @exception Exception
	 */
	public List<?> selectWsSkillGroupDtlList(CmmDefaultVO searchVO) throws Exception {
		return selectList("wsSkillGroupDtlDAO.selectWsSkillGroupDtlList", searchVO);
	}

	/**
	 * 스킬그룹 상세 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 스킬그룹 상세 총 갯수
	 * @exception
	 */
	public int selectWsSkillGroupDtlListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("wsSkillGroupDtlDAO.selectWsSkillGroupDtlListTotCnt", searchVO);
	}

}
