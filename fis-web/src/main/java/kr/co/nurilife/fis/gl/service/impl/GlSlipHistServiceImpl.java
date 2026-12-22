package kr.co.nurilife.fis.gl.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.gl.service.GlSlipHistService;
import kr.co.nurilife.fis.gl.service.GlSlipHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : GlSlipHistServiceImpl.java
 * @Description : 회계전표 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.14     김성훈         최초생성
 * @ 2017.04.21     조은비         CSR-2017-0795 예외처리 보완
 *
 * @author 누리생명 회계·결산시스템 개발팀 (김성훈)
 * @since 2012.04.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("glSlipHistService")
public class GlSlipHistServiceImpl extends EgovAbstractServiceImpl implements GlSlipHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(GlSlipHistServiceImpl.class);

	/** GlSlipHistDAO */
	@Resource(name = "glSlipHistDAO")
	private GlSlipHistDAO glSlipHistDAO;

	/**
	 * 회계전표 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlSlipHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertGlSlipHist(GlSlipHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		glSlipHistDAO.insertGlSlipHist(vo);
		return vo.getSlipNo();
	}

	/**
	 * 회계전표 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlSlipHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateGlSlipHist(GlSlipHistVO vo) throws Exception {
		glSlipHistDAO.updateGlSlipHist(vo);
	}

	/**
	 * 회계전표 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlSlipHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteGlSlipHist(GlSlipHistVO vo) throws Exception {
		glSlipHistDAO.deleteGlSlipHist(vo);
	}

	/**
	 * 회계전표 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlSlipHistVO
	 * @return 조회한 회계전표 변경이력
	 * @exception Exception
	 */
	@Override
	public GlSlipHistVO selectGlSlipHist(GlSlipHistVO vo) throws Exception {
		GlSlipHistVO resultVO = glSlipHistDAO.selectGlSlipHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 회계전표 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 회계전표 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectGlSlipHistList(CmmDefaultVO searchVO) throws Exception {
		return glSlipHistDAO.selectGlSlipHistList(searchVO);
	}

	/**
	 * 회계전표 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 회계전표 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int selectGlSlipHistListTotCnt(CmmDefaultVO searchVO) {
		return glSlipHistDAO.selectGlSlipHistListTotCnt(searchVO);
	}

}
