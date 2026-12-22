package kr.co.nurilife.fis.gl.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.gl.service.GlSlipAprvService;
import kr.co.nurilife.fis.gl.service.GlSlipAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : GlSlipAprvServiceImpl.java
 * @Description : 회계전표 결재 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.09     최동욱         최초생성
 * @ 2014.03.27     이정민         CSR-2014-0291 권한 체크 추가
 *
 * @author 누리생명 회계·결산시스템 개발팀 (최동욱)
 * @since 2012.04.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("glSlipAprvService")
public class GlSlipAprvServiceImpl extends EgovAbstractServiceImpl implements GlSlipAprvService {

	private static final Logger LOGGER = LoggerFactory.getLogger(GlSlipAprvServiceImpl.class);

	/** GlSlipAprvDAO */
	@Resource(name = "glSlipAprvDAO")
	private GlSlipAprvDAO glSlipAprvDAO;

	/**
	 * 회계전표 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlSlipAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertGlSlipAprv(GlSlipAprvVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		glSlipAprvDAO.insertGlSlipAprv(vo);
		return vo.getSlipNo();
	}

	/**
	 * 회계전표 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlSlipAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateGlSlipAprv(GlSlipAprvVO vo) throws Exception {
		glSlipAprvDAO.updateGlSlipAprv(vo);
	}

	/**
	 * 회계전표 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlSlipAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteGlSlipAprv(GlSlipAprvVO vo) throws Exception {
		glSlipAprvDAO.deleteGlSlipAprv(vo);
	}

	/**
	 * 회계전표 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlSlipAprvVO
	 * @return 조회한 회계전표 결재
	 * @exception Exception
	 */
	@Override
	public GlSlipAprvVO selectGlSlipAprv(GlSlipAprvVO vo) throws Exception {
		GlSlipAprvVO resultVO = glSlipAprvDAO.selectGlSlipAprv(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 회계전표 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 회계전표 결재 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectGlSlipAprvList(CmmDefaultVO searchVO) throws Exception {
		return glSlipAprvDAO.selectGlSlipAprvList(searchVO);
	}

	/**
	 * 회계전표 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 회계전표 결재 총 갯수
	 * @exception
	 */
	@Override
	public int selectGlSlipAprvListTotCnt(CmmDefaultVO searchVO) {
		return glSlipAprvDAO.selectGlSlipAprvListTotCnt(searchVO);
	}

}
