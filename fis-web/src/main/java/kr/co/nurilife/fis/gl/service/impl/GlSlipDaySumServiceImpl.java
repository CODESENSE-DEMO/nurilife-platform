package kr.co.nurilife.fis.gl.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.gl.service.GlSlipDaySumService;
import kr.co.nurilife.fis.gl.service.GlSlipDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : GlSlipDaySumServiceImpl.java
 * @Description : 회계전표 일집계 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.23     서준호         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (서준호)
 * @since 2012.04.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("glSlipDaySumService")
public class GlSlipDaySumServiceImpl extends EgovAbstractServiceImpl implements GlSlipDaySumService {

	private static final Logger LOGGER = LoggerFactory.getLogger(GlSlipDaySumServiceImpl.class);

	/** GlSlipDaySumDAO */
	@Resource(name = "glSlipDaySumDAO")
	private GlSlipDaySumDAO glSlipDaySumDAO;

	/**
	 * 회계전표 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlSlipDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertGlSlipDaySum(GlSlipDaySumVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		glSlipDaySumDAO.insertGlSlipDaySum(vo);
		return vo.getSumDt();
	}

	/**
	 * 회계전표 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlSlipDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateGlSlipDaySum(GlSlipDaySumVO vo) throws Exception {
		glSlipDaySumDAO.updateGlSlipDaySum(vo);
	}

	/**
	 * 회계전표 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlSlipDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteGlSlipDaySum(GlSlipDaySumVO vo) throws Exception {
		glSlipDaySumDAO.deleteGlSlipDaySum(vo);
	}

	/**
	 * 회계전표 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlSlipDaySumVO
	 * @return 조회한 회계전표 일집계
	 * @exception Exception
	 */
	@Override
	public GlSlipDaySumVO selectGlSlipDaySum(GlSlipDaySumVO vo) throws Exception {
		GlSlipDaySumVO resultVO = glSlipDaySumDAO.selectGlSlipDaySum(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 회계전표 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 회계전표 일집계 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectGlSlipDaySumList(CmmDefaultVO searchVO) throws Exception {
		return glSlipDaySumDAO.selectGlSlipDaySumList(searchVO);
	}

	/**
	 * 회계전표 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 회계전표 일집계 총 갯수
	 * @exception
	 */
	@Override
	public int selectGlSlipDaySumListTotCnt(CmmDefaultVO searchVO) {
		return glSlipDaySumDAO.selectGlSlipDaySumListTotCnt(searchVO);
	}

}
