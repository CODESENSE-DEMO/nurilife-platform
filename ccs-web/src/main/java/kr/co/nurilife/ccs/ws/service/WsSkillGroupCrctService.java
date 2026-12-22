package kr.co.nurilife.ccs.ws.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : WsSkillGroupCrctService.java
 * @Description : 스킬그룹 정정 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.17     오지은         최초생성
 * @ 2015.10.08     황보람         CSR-2015-0507 권한 체크 추가
 * @ 2021.05.24     조은비         CSR-2021-0044 신규 상품 대응
 * @ 2021.09.05     서준호         CSR-2021-0825 컬럼 추가에 따른 수정
 * @ 2023.07.11     최동욱         CSR-2023-0709 권한 체크 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (오지은)
 * @since 2013.09.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface WsSkillGroupCrctService {

	/**
	 * 스킬그룹 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 WsSkillGroupCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertWsSkillGroupCrct(WsSkillGroupCrctVO vo) throws Exception;

	/**
	 * 스킬그룹 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 WsSkillGroupCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void updateWsSkillGroupCrct(WsSkillGroupCrctVO vo) throws Exception;

	/**
	 * 스킬그룹 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 WsSkillGroupCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteWsSkillGroupCrct(WsSkillGroupCrctVO vo) throws Exception;

	/**
	 * 스킬그룹 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsSkillGroupCrctVO
	 * @return 조회한 스킬그룹 정정
	 * @exception Exception
	 */
	WsSkillGroupCrctVO selectWsSkillGroupCrct(WsSkillGroupCrctVO vo) throws Exception;

	/**
	 * 스킬그룹 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 스킬그룹 정정 목록
	 * @exception Exception
	 */
	List<?> selectWsSkillGroupCrctList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 스킬그룹 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 스킬그룹 정정 총 갯수
	 * @exception
	 */
	int selectWsSkillGroupCrctListTotCnt(CmmDefaultVO searchVO);

}
