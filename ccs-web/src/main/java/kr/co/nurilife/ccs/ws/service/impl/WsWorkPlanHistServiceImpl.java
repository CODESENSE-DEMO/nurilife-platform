package kr.co.nurilife.ccs.ws.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ws.service.WsWorkPlanHistService;
import kr.co.nurilife.ccs.ws.service.WsWorkPlanHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : WsWorkPlanHistServiceImpl.java
 * @Description : 근무계획 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.09     권혁진         최초생성
 * @ 2016.02.01     서준호         CSR-2016-0854 페이징 오류 수정
 * @ 2018.01.09     서준호         CSR-2018-0537 신규 상품 대응
 * @ 2022.12.17     강민호         CSR-2022-0031 차세대 전환 대응
 *
 * @author 누리생명 콜센터시스템 개발팀 (권혁진)
 * @since 2013.09.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("wsWorkPlanHistService")
public class WsWorkPlanHistServiceImpl extends EgovAbstractServiceImpl implements WsWorkPlanHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(WsWorkPlanHistServiceImpl.class);

	/** WsWorkPlanHistDAO */
	@Resource(name = "wsWorkPlanHistDAO")
	private WsWorkPlanHistDAO wsWorkPlanHistDAO;

	/**
	 * 근무계획 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 WsWorkPlanHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertWsWorkPlanHist(WsWorkPlanHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		wsWorkPlanHistDAO.insertWsWorkPlanHist(vo);
		return vo.getWorkPlanNo();
	}

	/**
	 * 근무계획 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 WsWorkPlanHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateWsWorkPlanHist(WsWorkPlanHistVO vo) throws Exception {
		wsWorkPlanHistDAO.updateWsWorkPlanHist(vo);
	}

	/**
	 * 근무계획 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 WsWorkPlanHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteWsWorkPlanHist(WsWorkPlanHistVO vo) throws Exception {
		wsWorkPlanHistDAO.deleteWsWorkPlanHist(vo);
	}

	/**
	 * 근무계획 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsWorkPlanHistVO
	 * @return 조회한 근무계획 변경이력
	 * @exception Exception
	 */
	@Override
	public WsWorkPlanHistVO selectWsWorkPlanHist(WsWorkPlanHistVO vo) throws Exception {
		WsWorkPlanHistVO resultVO = wsWorkPlanHistDAO.selectWsWorkPlanHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 근무계획 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 근무계획 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectWsWorkPlanHistList(CmmDefaultVO searchVO) throws Exception {
		return wsWorkPlanHistDAO.selectWsWorkPlanHistList(searchVO);
	}

	/**
	 * 근무계획 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 근무계획 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int selectWsWorkPlanHistListTotCnt(CmmDefaultVO searchVO) {
		return wsWorkPlanHistDAO.selectWsWorkPlanHistListTotCnt(searchVO);
	}

}
