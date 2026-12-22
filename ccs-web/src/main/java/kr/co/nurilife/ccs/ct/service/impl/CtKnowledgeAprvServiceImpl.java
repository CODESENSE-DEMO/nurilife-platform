package kr.co.nurilife.ccs.ct.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ct.service.CtKnowledgeAprvService;
import kr.co.nurilife.ccs.ct.service.CtKnowledgeAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : CtKnowledgeAprvServiceImpl.java
 * @Description : 지식정보 결재 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.11     이정민         최초생성
 * @ 2018.06.14     신미경         CSR-2018-0762 검색조건 기본값 변경
 * @ 2019.06.17     이정민         CSR-2019-0287 개인정보 마스킹 적용
 * @ 2023.05.09     오지은         CSR-2023-0512 검색조건 기본값 변경
 * @ 2024.12.16     박지영         CSR-2024-0670 개인정보 마스킹 적용
 *
 * @author 누리생명 콜센터시스템 개발팀 (이정민)
 * @since 2013.09.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ctKnowledgeAprvService")
public class CtKnowledgeAprvServiceImpl extends EgovAbstractServiceImpl implements CtKnowledgeAprvService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CtKnowledgeAprvServiceImpl.class);

	/** CtKnowledgeAprvDAO */
	@Resource(name = "ctKnowledgeAprvDAO")
	private CtKnowledgeAprvDAO ctKnowledgeAprvDAO;

	/**
	 * 지식정보 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtKnowledgeAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertCtKnowledgeAprv(CtKnowledgeAprvVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ctKnowledgeAprvDAO.insertCtKnowledgeAprv(vo);
		return vo.getKnowNo();
	}

	/**
	 * 지식정보 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtKnowledgeAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateCtKnowledgeAprv(CtKnowledgeAprvVO vo) throws Exception {
		ctKnowledgeAprvDAO.updateCtKnowledgeAprv(vo);
	}

	/**
	 * 지식정보 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtKnowledgeAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteCtKnowledgeAprv(CtKnowledgeAprvVO vo) throws Exception {
		ctKnowledgeAprvDAO.deleteCtKnowledgeAprv(vo);
	}

	/**
	 * 지식정보 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtKnowledgeAprvVO
	 * @return 조회한 지식정보 결재
	 * @exception Exception
	 */
	@Override
	public CtKnowledgeAprvVO selectCtKnowledgeAprv(CtKnowledgeAprvVO vo) throws Exception {
		CtKnowledgeAprvVO resultVO = ctKnowledgeAprvDAO.selectCtKnowledgeAprv(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 지식정보 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지식정보 결재 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectCtKnowledgeAprvList(CmmDefaultVO searchVO) throws Exception {
		return ctKnowledgeAprvDAO.selectCtKnowledgeAprvList(searchVO);
	}

	/**
	 * 지식정보 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지식정보 결재 총 갯수
	 * @exception
	 */
	@Override
	public int selectCtKnowledgeAprvListTotCnt(CmmDefaultVO searchVO) {
		return ctKnowledgeAprvDAO.selectCtKnowledgeAprvListTotCnt(searchVO);
	}

}
