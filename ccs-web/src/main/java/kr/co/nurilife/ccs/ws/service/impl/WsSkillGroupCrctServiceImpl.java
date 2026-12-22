package kr.co.nurilife.ccs.ws.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ws.service.WsSkillGroupCrctService;
import kr.co.nurilife.ccs.ws.service.WsSkillGroupCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : WsSkillGroupCrctServiceImpl.java
 * @Description : 스킬그룹 정정 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.07     윤태식         최초생성
 * @ 2015.10.01     장혜린         CSR-2015-0395 검색조건 기본값 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (윤태식)
 * @since 2013.09.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("wsSkillGroupCrctService")
public class WsSkillGroupCrctServiceImpl extends EgovAbstractServiceImpl implements WsSkillGroupCrctService {

	private static final Logger LOGGER = LoggerFactory.getLogger(WsSkillGroupCrctServiceImpl.class);

	/** WsSkillGroupCrctDAO */
	@Resource(name = "wsSkillGroupCrctDAO")
	private WsSkillGroupCrctDAO wsSkillGroupCrctDAO;

	/**
	 * 스킬그룹 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 WsSkillGroupCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertWsSkillGroupCrct(WsSkillGroupCrctVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		wsSkillGroupCrctDAO.insertWsSkillGroupCrct(vo);
		return vo.getSkillNo();
	}

	/**
	 * 스킬그룹 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 WsSkillGroupCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateWsSkillGroupCrct(WsSkillGroupCrctVO vo) throws Exception {
		wsSkillGroupCrctDAO.updateWsSkillGroupCrct(vo);
	}

	/**
	 * 스킬그룹 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 WsSkillGroupCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteWsSkillGroupCrct(WsSkillGroupCrctVO vo) throws Exception {
		wsSkillGroupCrctDAO.deleteWsSkillGroupCrct(vo);
	}

	/**
	 * 스킬그룹 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsSkillGroupCrctVO
	 * @return 조회한 스킬그룹 정정
	 * @exception Exception
	 */
	@Override
	public WsSkillGroupCrctVO selectWsSkillGroupCrct(WsSkillGroupCrctVO vo) throws Exception {
		WsSkillGroupCrctVO resultVO = wsSkillGroupCrctDAO.selectWsSkillGroupCrct(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 스킬그룹 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 스킬그룹 정정 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectWsSkillGroupCrctList(CmmDefaultVO searchVO) throws Exception {
		return wsSkillGroupCrctDAO.selectWsSkillGroupCrctList(searchVO);
	}

	/**
	 * 스킬그룹 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 스킬그룹 정정 총 갯수
	 * @exception
	 */
	@Override
	public int selectWsSkillGroupCrctListTotCnt(CmmDefaultVO searchVO) {
		return wsSkillGroupCrctDAO.selectWsSkillGroupCrctListTotCnt(searchVO);
	}

}
