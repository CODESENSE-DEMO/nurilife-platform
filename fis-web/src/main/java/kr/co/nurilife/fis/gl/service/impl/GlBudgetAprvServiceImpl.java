package kr.co.nurilife.fis.gl.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.gl.service.GlBudgetAprvService;
import kr.co.nurilife.fis.gl.service.GlBudgetAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : GlBudgetAprvServiceImpl.java
 * @Description : 예산 결재 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.21     황보람         최초생성
 * @ 2015.01.07     강민호         CSR-2015-0802 신규 상품 대응
 * @ 2019.04.14     오지은         CSR-2019-0089 신규 상품 대응
 * @ 2021.09.25     조은비         CSR-2021-0371 정렬순서 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (황보람)
 * @since 2012.04.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("glBudgetAprvService")
public class GlBudgetAprvServiceImpl extends EgovAbstractServiceImpl implements GlBudgetAprvService {

	private static final Logger LOGGER = LoggerFactory.getLogger(GlBudgetAprvServiceImpl.class);

	/** GlBudgetAprvDAO */
	@Resource(name = "glBudgetAprvDAO")
	private GlBudgetAprvDAO glBudgetAprvDAO;

	/**
	 * 예산 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlBudgetAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertGlBudgetAprv(GlBudgetAprvVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		glBudgetAprvDAO.insertGlBudgetAprv(vo);
		return vo.getBudgetNo();
	}

	/**
	 * 예산 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlBudgetAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateGlBudgetAprv(GlBudgetAprvVO vo) throws Exception {
		glBudgetAprvDAO.updateGlBudgetAprv(vo);
	}

	/**
	 * 예산 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlBudgetAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteGlBudgetAprv(GlBudgetAprvVO vo) throws Exception {
		glBudgetAprvDAO.deleteGlBudgetAprv(vo);
	}

	/**
	 * 예산 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlBudgetAprvVO
	 * @return 조회한 예산 결재
	 * @exception Exception
	 */
	@Override
	public GlBudgetAprvVO selectGlBudgetAprv(GlBudgetAprvVO vo) throws Exception {
		GlBudgetAprvVO resultVO = glBudgetAprvDAO.selectGlBudgetAprv(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 예산 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 예산 결재 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectGlBudgetAprvList(CmmDefaultVO searchVO) throws Exception {
		return glBudgetAprvDAO.selectGlBudgetAprvList(searchVO);
	}

	/**
	 * 예산 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 예산 결재 총 갯수
	 * @exception
	 */
	@Override
	public int selectGlBudgetAprvListTotCnt(CmmDefaultVO searchVO) {
		return glBudgetAprvDAO.selectGlBudgetAprvListTotCnt(searchVO);
	}

}
