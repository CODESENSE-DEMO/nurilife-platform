package kr.co.nurilife.ccs.ws.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ws.service.WsSkillGroupDaySumService;
import kr.co.nurilife.ccs.ws.service.WsSkillGroupDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : WsSkillGroupDaySumServiceImpl.java
 * @Description : 스킬그룹 일집계 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.12     황보람         최초생성
 * @ 2021.11.22     오지은         CSR-2021-0524 신규 상품 대응
 *
 * @author 누리생명 콜센터시스템 개발팀 (황보람)
 * @since 2013.09.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("wsSkillGroupDaySumService")
public class WsSkillGroupDaySumServiceImpl extends EgovAbstractServiceImpl implements WsSkillGroupDaySumService {

	private static final Logger LOGGER = LoggerFactory.getLogger(WsSkillGroupDaySumServiceImpl.class);

	/** WsSkillGroupDaySumDAO */
	@Resource(name = "wsSkillGroupDaySumDAO")
	private WsSkillGroupDaySumDAO wsSkillGroupDaySumDAO;

	/**
	 * 스킬그룹 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 WsSkillGroupDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertWsSkillGroupDaySum(WsSkillGroupDaySumVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		wsSkillGroupDaySumDAO.insertWsSkillGroupDaySum(vo);
		return vo.getSumDt();
	}

	/**
	 * 스킬그룹 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 WsSkillGroupDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateWsSkillGroupDaySum(WsSkillGroupDaySumVO vo) throws Exception {
		wsSkillGroupDaySumDAO.updateWsSkillGroupDaySum(vo);
	}

	/**
	 * 스킬그룹 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 WsSkillGroupDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteWsSkillGroupDaySum(WsSkillGroupDaySumVO vo) throws Exception {
		wsSkillGroupDaySumDAO.deleteWsSkillGroupDaySum(vo);
	}

	/**
	 * 스킬그룹 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsSkillGroupDaySumVO
	 * @return 조회한 스킬그룹 일집계
	 * @exception Exception
	 */
	@Override
	public WsSkillGroupDaySumVO selectWsSkillGroupDaySum(WsSkillGroupDaySumVO vo) throws Exception {
		WsSkillGroupDaySumVO resultVO = wsSkillGroupDaySumDAO.selectWsSkillGroupDaySum(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 스킬그룹 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 스킬그룹 일집계 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectWsSkillGroupDaySumList(CmmDefaultVO searchVO) throws Exception {
		return wsSkillGroupDaySumDAO.selectWsSkillGroupDaySumList(searchVO);
	}

	/**
	 * 스킬그룹 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 스킬그룹 일집계 총 갯수
	 * @exception
	 */
	@Override
	public int selectWsSkillGroupDaySumListTotCnt(CmmDefaultVO searchVO) {
		return wsSkillGroupDaySumDAO.selectWsSkillGroupDaySumListTotCnt(searchVO);
	}

}
