package kr.co.nurilife.fis.gl.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.gl.service.GlClosingErrService;
import kr.co.nurilife.fis.gl.service.GlClosingErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : GlClosingErrServiceImpl.java
 * @Description : 결산작업 오류 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.01     한승우         최초생성
 * @ 2015.12.16     한승우         CSR-2015-0755 조회조건 추가
 * @ 2021.02.26     최동욱         CSR-2021-0589 상품 개정 반영
 * @ 2023.02.25     정수진         CSR-2023-0528 컬럼 추가에 따른 수정
 * @ 2023.05.09     이정민         CSR-2023-0214 컬럼 추가에 따른 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (한승우)
 * @since 2012.04.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("glClosingErrService")
public class GlClosingErrServiceImpl extends EgovAbstractServiceImpl implements GlClosingErrService {

	private static final Logger LOGGER = LoggerFactory.getLogger(GlClosingErrServiceImpl.class);

	/** GlClosingErrDAO */
	@Resource(name = "glClosingErrDAO")
	private GlClosingErrDAO glClosingErrDAO;

	/**
	 * 결산작업 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlClosingErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertGlClosingErr(GlClosingErrVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		glClosingErrDAO.insertGlClosingErr(vo);
		return vo.getClosingNo();
	}

	/**
	 * 결산작업 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlClosingErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateGlClosingErr(GlClosingErrVO vo) throws Exception {
		glClosingErrDAO.updateGlClosingErr(vo);
	}

	/**
	 * 결산작업 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlClosingErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteGlClosingErr(GlClosingErrVO vo) throws Exception {
		glClosingErrDAO.deleteGlClosingErr(vo);
	}

	/**
	 * 결산작업 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlClosingErrVO
	 * @return 조회한 결산작업 오류
	 * @exception Exception
	 */
	@Override
	public GlClosingErrVO selectGlClosingErr(GlClosingErrVO vo) throws Exception {
		GlClosingErrVO resultVO = glClosingErrDAO.selectGlClosingErr(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 결산작업 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 결산작업 오류 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectGlClosingErrList(CmmDefaultVO searchVO) throws Exception {
		return glClosingErrDAO.selectGlClosingErrList(searchVO);
	}

	/**
	 * 결산작업 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 결산작업 오류 총 갯수
	 * @exception
	 */
	@Override
	public int selectGlClosingErrListTotCnt(CmmDefaultVO searchVO) {
		return glClosingErrDAO.selectGlClosingErrListTotCnt(searchVO);
	}

}
