package kr.co.nurilife.ccs.ws.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : WsSkillGroupService.java
 * @Description : 스킬그룹 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.28     박지영         최초생성
 * @ 2017.03.03     황보람         CSR-2017-0829 신규 상품 대응
 *
 * @author 누리생명 콜센터시스템 개발팀 (박지영)
 * @since 2013.09.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface WsSkillGroupService {

	/**
	 * 스킬그룹을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 WsSkillGroupVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertWsSkillGroup(WsSkillGroupVO vo) throws Exception;

	/**
	 * 스킬그룹을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 WsSkillGroupVO
	 * @return void형
	 * @exception Exception
	 */
	void updateWsSkillGroup(WsSkillGroupVO vo) throws Exception;

	/**
	 * 스킬그룹을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 WsSkillGroupVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteWsSkillGroup(WsSkillGroupVO vo) throws Exception;

	/**
	 * 스킬그룹을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsSkillGroupVO
	 * @return 조회한 스킬그룹
	 * @exception Exception
	 */
	WsSkillGroupVO selectWsSkillGroup(WsSkillGroupVO vo) throws Exception;

	/**
	 * 스킬그룹 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 스킬그룹 목록
	 * @exception Exception
	 */
	List<?> selectWsSkillGroupList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 스킬그룹 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 스킬그룹 총 갯수
	 * @exception
	 */
	int selectWsSkillGroupListTotCnt(CmmDefaultVO searchVO);

}
