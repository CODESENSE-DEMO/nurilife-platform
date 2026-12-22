package kr.co.nurilife.fis.gl.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.gl.service.GlBudgetHistService;
import kr.co.nurilife.fis.gl.service.GlBudgetHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : GlBudgetHistServiceImpl.java
 * @Description : 예산 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.18     정수진         최초생성
 * @ 2018.03.10     김성훈         CSR-2018-0260 정렬순서 변경
 * @ 2020.04.26     한승우         CSR-2020-0148 운영 오류 수정
 * @ 2024.01.11     김성훈         CSR-2024-0560 운영 오류 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (정수진)
 * @since 2012.04.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("glBudgetHistService")
public class GlBudgetHistServiceImpl extends EgovAbstractServiceImpl implements GlBudgetHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(GlBudgetHistServiceImpl.class);

	/** GlBudgetHistDAO */
	@Resource(name = "glBudgetHistDAO")
	private GlBudgetHistDAO glBudgetHistDAO;

	/**
	 * 예산 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlBudgetHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertGlBudgetHist(GlBudgetHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		glBudgetHistDAO.insertGlBudgetHist(vo);
		return vo.getBudgetNo();
	}

	/**
	 * 예산 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlBudgetHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateGlBudgetHist(GlBudgetHistVO vo) throws Exception {
		glBudgetHistDAO.updateGlBudgetHist(vo);
	}

	/**
	 * 예산 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlBudgetHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteGlBudgetHist(GlBudgetHistVO vo) throws Exception {
		glBudgetHistDAO.deleteGlBudgetHist(vo);
	}

	/**
	 * 예산 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlBudgetHistVO
	 * @return 조회한 예산 변경이력
	 * @exception Exception
	 */
	@Override
	public GlBudgetHistVO selectGlBudgetHist(GlBudgetHistVO vo) throws Exception {
		GlBudgetHistVO resultVO = glBudgetHistDAO.selectGlBudgetHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 예산 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 예산 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectGlBudgetHistList(CmmDefaultVO searchVO) throws Exception {
		return glBudgetHistDAO.selectGlBudgetHistList(searchVO);
	}

	/**
	 * 예산 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 예산 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int selectGlBudgetHistListTotCnt(CmmDefaultVO searchVO) {
		return glBudgetHistDAO.selectGlBudgetHistListTotCnt(searchVO);
	}

}
