package kr.co.nurilife.fis.gl.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.gl.service.GlBudgetMonClsService;
import kr.co.nurilife.fis.gl.service.GlBudgetMonClsVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : GlBudgetMonClsServiceImpl.java
 * @Description : 예산 월마감 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.07     이정민         최초생성
 * @ 2018.06.04     조은비         CSR-2018-0372 예외처리 보완
 *
 * @author 누리생명 회계·결산시스템 개발팀 (이정민)
 * @since 2012.04.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("glBudgetMonClsService")
public class GlBudgetMonClsServiceImpl extends EgovAbstractServiceImpl implements GlBudgetMonClsService {

	private static final Logger LOGGER = LoggerFactory.getLogger(GlBudgetMonClsServiceImpl.class);

	/** GlBudgetMonClsDAO */
	@Resource(name = "glBudgetMonClsDAO")
	private GlBudgetMonClsDAO glBudgetMonClsDAO;

	/**
	 * 예산 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlBudgetMonClsVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertGlBudgetMonCls(GlBudgetMonClsVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		glBudgetMonClsDAO.insertGlBudgetMonCls(vo);
		return vo.getCloseYm();
	}

	/**
	 * 예산 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlBudgetMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateGlBudgetMonCls(GlBudgetMonClsVO vo) throws Exception {
		glBudgetMonClsDAO.updateGlBudgetMonCls(vo);
	}

	/**
	 * 예산 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlBudgetMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteGlBudgetMonCls(GlBudgetMonClsVO vo) throws Exception {
		glBudgetMonClsDAO.deleteGlBudgetMonCls(vo);
	}

	/**
	 * 예산 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlBudgetMonClsVO
	 * @return 조회한 예산 월마감
	 * @exception Exception
	 */
	@Override
	public GlBudgetMonClsVO selectGlBudgetMonCls(GlBudgetMonClsVO vo) throws Exception {
		GlBudgetMonClsVO resultVO = glBudgetMonClsDAO.selectGlBudgetMonCls(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 예산 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 예산 월마감 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectGlBudgetMonClsList(CmmDefaultVO searchVO) throws Exception {
		return glBudgetMonClsDAO.selectGlBudgetMonClsList(searchVO);
	}

	/**
	 * 예산 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 예산 월마감 총 갯수
	 * @exception
	 */
	@Override
	public int selectGlBudgetMonClsListTotCnt(CmmDefaultVO searchVO) {
		return glBudgetMonClsDAO.selectGlBudgetMonClsListTotCnt(searchVO);
	}

}
