package kr.co.nurilife.ccs.ws.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ws.service.WsSkillGroupDtlService;
import kr.co.nurilife.ccs.ws.service.WsSkillGroupDtlVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : WsSkillGroupDtlServiceImpl.java
 * @Description : 스킬그룹 상세 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.25     권혁진         최초생성
 * @ 2023.03.10     임재현         CSR-2023-0024 예외처리 보완
 *
 * @author 누리생명 콜센터시스템 개발팀 (권혁진)
 * @since 2013.09.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("wsSkillGroupDtlService")
public class WsSkillGroupDtlServiceImpl extends EgovAbstractServiceImpl implements WsSkillGroupDtlService {

	private static final Logger LOGGER = LoggerFactory.getLogger(WsSkillGroupDtlServiceImpl.class);

	/** WsSkillGroupDtlDAO */
	@Resource(name = "wsSkillGroupDtlDAO")
	private WsSkillGroupDtlDAO wsSkillGroupDtlDAO;

	/**
	 * 스킬그룹 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 WsSkillGroupDtlVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertWsSkillGroupDtl(WsSkillGroupDtlVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		wsSkillGroupDtlDAO.insertWsSkillGroupDtl(vo);
		return vo.getSkillNo();
	}

	/**
	 * 스킬그룹 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 WsSkillGroupDtlVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateWsSkillGroupDtl(WsSkillGroupDtlVO vo) throws Exception {
		wsSkillGroupDtlDAO.updateWsSkillGroupDtl(vo);
	}

	/**
	 * 스킬그룹 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 WsSkillGroupDtlVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteWsSkillGroupDtl(WsSkillGroupDtlVO vo) throws Exception {
		wsSkillGroupDtlDAO.deleteWsSkillGroupDtl(vo);
	}

	/**
	 * 스킬그룹 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsSkillGroupDtlVO
	 * @return 조회한 스킬그룹 상세
	 * @exception Exception
	 */
	@Override
	public WsSkillGroupDtlVO selectWsSkillGroupDtl(WsSkillGroupDtlVO vo) throws Exception {
		WsSkillGroupDtlVO resultVO = wsSkillGroupDtlDAO.selectWsSkillGroupDtl(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 스킬그룹 상세 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 스킬그룹 상세 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectWsSkillGroupDtlList(CmmDefaultVO searchVO) throws Exception {
		return wsSkillGroupDtlDAO.selectWsSkillGroupDtlList(searchVO);
	}

	/**
	 * 스킬그룹 상세 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 스킬그룹 상세 총 갯수
	 * @exception
	 */
	@Override
	public int selectWsSkillGroupDtlListTotCnt(CmmDefaultVO searchVO) {
		return wsSkillGroupDtlDAO.selectWsSkillGroupDtlListTotCnt(searchVO);
	}

}
