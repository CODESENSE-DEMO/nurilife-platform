package kr.co.nurilife.ccs.ws.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ws.service.WsSkillGroupHistService;
import kr.co.nurilife.ccs.ws.service.WsSkillGroupHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : WsSkillGroupHistServiceImpl.java
 * @Description : 스킬그룹 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.06     이정민         최초생성
 * @ 2019.03.21     신미경         CSR-2019-0297 금감원 지적사항 반영
 * @ 2021.12.06     황보람         CSR-2021-0628 불필요 로그 정리
 * @ 2022.05.27     조은비         CSR-2022-0037 운영 오류 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (이정민)
 * @since 2013.09.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("wsSkillGroupHistService")
public class WsSkillGroupHistServiceImpl extends EgovAbstractServiceImpl implements WsSkillGroupHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(WsSkillGroupHistServiceImpl.class);

	/** WsSkillGroupHistDAO */
	@Resource(name = "wsSkillGroupHistDAO")
	private WsSkillGroupHistDAO wsSkillGroupHistDAO;

	/**
	 * 스킬그룹 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 WsSkillGroupHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertWsSkillGroupHist(WsSkillGroupHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		wsSkillGroupHistDAO.insertWsSkillGroupHist(vo);
		return vo.getSkillNo();
	}

	/**
	 * 스킬그룹 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 WsSkillGroupHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateWsSkillGroupHist(WsSkillGroupHistVO vo) throws Exception {
		wsSkillGroupHistDAO.updateWsSkillGroupHist(vo);
	}

	/**
	 * 스킬그룹 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 WsSkillGroupHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteWsSkillGroupHist(WsSkillGroupHistVO vo) throws Exception {
		wsSkillGroupHistDAO.deleteWsSkillGroupHist(vo);
	}

	/**
	 * 스킬그룹 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsSkillGroupHistVO
	 * @return 조회한 스킬그룹 변경이력
	 * @exception Exception
	 */
	@Override
	public WsSkillGroupHistVO selectWsSkillGroupHist(WsSkillGroupHistVO vo) throws Exception {
		WsSkillGroupHistVO resultVO = wsSkillGroupHistDAO.selectWsSkillGroupHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 스킬그룹 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 스킬그룹 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectWsSkillGroupHistList(CmmDefaultVO searchVO) throws Exception {
		return wsSkillGroupHistDAO.selectWsSkillGroupHistList(searchVO);
	}

	/**
	 * 스킬그룹 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 스킬그룹 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int selectWsSkillGroupHistListTotCnt(CmmDefaultVO searchVO) {
		return wsSkillGroupHistDAO.selectWsSkillGroupHistListTotCnt(searchVO);
	}

}
