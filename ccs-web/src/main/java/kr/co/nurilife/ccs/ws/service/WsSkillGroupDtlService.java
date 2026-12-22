package kr.co.nurilife.ccs.ws.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : WsSkillGroupDtlService.java
 * @Description : 스킬그룹 상세 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.25     장혜린         최초생성
 * @ 2015.03.15     김성훈         CSR-2015-0582 컬럼 추가에 따른 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (장혜린)
 * @since 2013.09.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface WsSkillGroupDtlService {

	/**
	 * 스킬그룹 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 WsSkillGroupDtlVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertWsSkillGroupDtl(WsSkillGroupDtlVO vo) throws Exception;

	/**
	 * 스킬그룹 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 WsSkillGroupDtlVO
	 * @return void형
	 * @exception Exception
	 */
	void updateWsSkillGroupDtl(WsSkillGroupDtlVO vo) throws Exception;

	/**
	 * 스킬그룹 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 WsSkillGroupDtlVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteWsSkillGroupDtl(WsSkillGroupDtlVO vo) throws Exception;

	/**
	 * 스킬그룹 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsSkillGroupDtlVO
	 * @return 조회한 스킬그룹 상세
	 * @exception Exception
	 */
	WsSkillGroupDtlVO selectWsSkillGroupDtl(WsSkillGroupDtlVO vo) throws Exception;

	/**
	 * 스킬그룹 상세 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 스킬그룹 상세 목록
	 * @exception Exception
	 */
	List<?> selectWsSkillGroupDtlList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 스킬그룹 상세 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 스킬그룹 상세 총 갯수
	 * @exception
	 */
	int selectWsSkillGroupDtlListTotCnt(CmmDefaultVO searchVO);

}
