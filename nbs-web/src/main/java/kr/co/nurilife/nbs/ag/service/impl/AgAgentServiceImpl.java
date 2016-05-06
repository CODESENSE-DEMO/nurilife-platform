package kr.co.nurilife.nbs.ag.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.ag.service.AgAgentService;
import kr.co.nurilife.nbs.ag.service.AgAgentVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.nbs.cmm.util.CmmUtil;

/**
 * @Class Name : AgAgentServiceImpl.java
 * @Description : 설계사 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.02     윤태식         최초생성
 * @ 2017.10.22     조은비         CSR-2017-0784 컬럼 추가에 따른 수정
 * @ 2019.11.09     이정민         CSR-2019-0220 검색조건 기본값 변경
 * @ 2021.05.21     조은비         CSR-2021-0271 화면 항목 변경
 * @ 2024.08.07     오지은         CSR-2024-0254 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 신계약시스템 구축 TF (윤태식)
 * @since 2016.05.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("agAgentService")
public class AgAgentServiceImpl extends EgovAbstractServiceImpl implements AgAgentService {

	private static final Logger LOGGER = LoggerFactory.getLogger(AgAgentServiceImpl.class);

	/** AgAgentMapper */
	@Resource(name = "agAgentMapper")
	private AgAgentMapper agAgentMapper;

	/**
	 * 설계사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 AgAgentVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registAgAgent(AgAgentVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		agAgentMapper.registAgAgent(vo);
		return vo.getAgentCd();
	}

	/**
	 * 설계사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 AgAgentVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyAgAgent(AgAgentVO vo) throws Exception {
		agAgentMapper.modifyAgAgent(vo);
	}

	/**
	 * 설계사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 AgAgentVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeAgAgent(AgAgentVO vo) throws Exception {
		agAgentMapper.removeAgAgent(vo);
	}

	/**
	 * 설계사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AgAgentVO
	 * @return 조회한 설계사
	 * @exception Exception
	 */
	@Override
	public AgAgentVO retrieveAgAgent(AgAgentVO vo) throws Exception {
		AgAgentVO resultVO = agAgentMapper.retrieveAgAgent(vo);
		// 2019.05 해촉일 경과 설계사는 상태를 해촉(09)으로 표시
		if (resultVO.getRetireDt() != null && resultVO.getRetireDt().compareTo(CmmUtil.getToday()) <= 0) {
			resultVO.setStatCd("09");
		}
		return resultVO;
	}

	/**
	 * 설계사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 설계사 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveAgAgentList(CmmDefaultVO searchVO) throws Exception {
		searchVO.setSortColumn(CmmUtil.checkSortColumn(searchVO.getSortColumn(), "AGENT_CD"));
		searchVO.setSortOrder(CmmUtil.checkSortOrder(searchVO.getSortOrder()));
		return agAgentMapper.retrieveAgAgentList(searchVO);
	}

	/**
	 * 설계사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 설계사 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveAgAgentListCnt(CmmDefaultVO searchVO) {
		return agAgentMapper.retrieveAgAgentListCnt(searchVO);
	}

}
