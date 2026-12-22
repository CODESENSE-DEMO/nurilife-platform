package kr.co.nurilife.ccs.ws.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ws.service.WsWorkPlanDtlService;
import kr.co.nurilife.ccs.ws.service.WsWorkPlanDtlVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : WsWorkPlanDtlServiceImpl.java
 * @Description : 근무계획 상세 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.19     박지영         최초생성
 * @ 2014.11.24     정수진         CSR-2014-0701 조회조건 추가
 * @ 2016.07.11     박지영         CSR-2016-0052 불필요 로그 정리
 * @ 2022.01.10     김성훈         CSR-2022-0796 운영 오류 수정
 * @ 2022.01.24     오지은         CSR-2022-0535 개인정보 마스킹 적용
 *
 * @author 누리생명 콜센터시스템 개발팀 (박지영)
 * @since 2013.09.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("wsWorkPlanDtlService")
public class WsWorkPlanDtlServiceImpl extends EgovAbstractServiceImpl implements WsWorkPlanDtlService {

	private static final Logger LOGGER = LoggerFactory.getLogger(WsWorkPlanDtlServiceImpl.class);

	/** WsWorkPlanDtlDAO */
	@Resource(name = "wsWorkPlanDtlDAO")
	private WsWorkPlanDtlDAO wsWorkPlanDtlDAO;

	/**
	 * 근무계획 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 WsWorkPlanDtlVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertWsWorkPlanDtl(WsWorkPlanDtlVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		wsWorkPlanDtlDAO.insertWsWorkPlanDtl(vo);
		return vo.getWorkPlanNo();
	}

	/**
	 * 근무계획 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 WsWorkPlanDtlVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateWsWorkPlanDtl(WsWorkPlanDtlVO vo) throws Exception {
		wsWorkPlanDtlDAO.updateWsWorkPlanDtl(vo);
	}

	/**
	 * 근무계획 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 WsWorkPlanDtlVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteWsWorkPlanDtl(WsWorkPlanDtlVO vo) throws Exception {
		wsWorkPlanDtlDAO.deleteWsWorkPlanDtl(vo);
	}

	/**
	 * 근무계획 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsWorkPlanDtlVO
	 * @return 조회한 근무계획 상세
	 * @exception Exception
	 */
	@Override
	public WsWorkPlanDtlVO selectWsWorkPlanDtl(WsWorkPlanDtlVO vo) throws Exception {
		WsWorkPlanDtlVO resultVO = wsWorkPlanDtlDAO.selectWsWorkPlanDtl(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 근무계획 상세 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 근무계획 상세 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectWsWorkPlanDtlList(CmmDefaultVO searchVO) throws Exception {
		return wsWorkPlanDtlDAO.selectWsWorkPlanDtlList(searchVO);
	}

	/**
	 * 근무계획 상세 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 근무계획 상세 총 갯수
	 * @exception
	 */
	@Override
	public int selectWsWorkPlanDtlListTotCnt(CmmDefaultVO searchVO) {
		return wsWorkPlanDtlDAO.selectWsWorkPlanDtlListTotCnt(searchVO);
	}

}
