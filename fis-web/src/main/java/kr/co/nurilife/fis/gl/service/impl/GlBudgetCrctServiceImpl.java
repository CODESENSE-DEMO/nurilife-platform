package kr.co.nurilife.fis.gl.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.gl.service.GlBudgetCrctService;
import kr.co.nurilife.fis.gl.service.GlBudgetCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : GlBudgetCrctServiceImpl.java
 * @Description : 예산 정정 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.22     강민호         최초생성
 * @ 2015.09.27     임재현         CSR-2015-0184 금감원 지적사항 반영
 * @ 2023.07.14     서준호         CSR-2023-0451 상품 개정 반영
 * @ 2024.04.23     서준호         CSR-2024-0109 정렬순서 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (강민호)
 * @since 2012.04.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("glBudgetCrctService")
public class GlBudgetCrctServiceImpl extends EgovAbstractServiceImpl implements GlBudgetCrctService {

	private static final Logger LOGGER = LoggerFactory.getLogger(GlBudgetCrctServiceImpl.class);

	/** GlBudgetCrctDAO */
	@Resource(name = "glBudgetCrctDAO")
	private GlBudgetCrctDAO glBudgetCrctDAO;

	/**
	 * 예산 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlBudgetCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertGlBudgetCrct(GlBudgetCrctVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		glBudgetCrctDAO.insertGlBudgetCrct(vo);
		return vo.getBudgetNo();
	}

	/**
	 * 예산 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlBudgetCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateGlBudgetCrct(GlBudgetCrctVO vo) throws Exception {
		glBudgetCrctDAO.updateGlBudgetCrct(vo);
	}

	/**
	 * 예산 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlBudgetCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteGlBudgetCrct(GlBudgetCrctVO vo) throws Exception {
		glBudgetCrctDAO.deleteGlBudgetCrct(vo);
	}

	/**
	 * 예산 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlBudgetCrctVO
	 * @return 조회한 예산 정정
	 * @exception Exception
	 */
	@Override
	public GlBudgetCrctVO selectGlBudgetCrct(GlBudgetCrctVO vo) throws Exception {
		GlBudgetCrctVO resultVO = glBudgetCrctDAO.selectGlBudgetCrct(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 예산 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 예산 정정 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectGlBudgetCrctList(CmmDefaultVO searchVO) throws Exception {
		return glBudgetCrctDAO.selectGlBudgetCrctList(searchVO);
	}

	/**
	 * 예산 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 예산 정정 총 갯수
	 * @exception
	 */
	@Override
	public int selectGlBudgetCrctListTotCnt(CmmDefaultVO searchVO) {
		return glBudgetCrctDAO.selectGlBudgetCrctListTotCnt(searchVO);
	}

}
