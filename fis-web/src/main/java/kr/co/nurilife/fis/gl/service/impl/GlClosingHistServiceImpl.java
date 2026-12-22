package kr.co.nurilife.fis.gl.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.gl.service.GlClosingHistService;
import kr.co.nurilife.fis.gl.service.GlClosingHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : GlClosingHistServiceImpl.java
 * @Description : 결산작업 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.23     오지은         최초생성
 * @ 2015.07.13     강민호         CSR-2015-0630 개인정보 마스킹 적용
 * @ 2017.07.17     이정민         CSR-2017-0233 성능 개선(인덱스 힌트 추가)
 * @ 2018.04.21     임재현         CSR-2018-0268 성능 개선(인덱스 힌트 추가)
 * @ 2023.02.27     조은비         CSR-2023-0698 검색조건 기본값 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (오지은)
 * @since 2012.04.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("glClosingHistService")
public class GlClosingHistServiceImpl extends EgovAbstractServiceImpl implements GlClosingHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(GlClosingHistServiceImpl.class);

	/** GlClosingHistDAO */
	@Resource(name = "glClosingHistDAO")
	private GlClosingHistDAO glClosingHistDAO;

	/**
	 * 결산작업 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlClosingHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertGlClosingHist(GlClosingHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		glClosingHistDAO.insertGlClosingHist(vo);
		return vo.getClosingNo();
	}

	/**
	 * 결산작업 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlClosingHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateGlClosingHist(GlClosingHistVO vo) throws Exception {
		glClosingHistDAO.updateGlClosingHist(vo);
	}

	/**
	 * 결산작업 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlClosingHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteGlClosingHist(GlClosingHistVO vo) throws Exception {
		glClosingHistDAO.deleteGlClosingHist(vo);
	}

	/**
	 * 결산작업 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlClosingHistVO
	 * @return 조회한 결산작업 변경이력
	 * @exception Exception
	 */
	@Override
	public GlClosingHistVO selectGlClosingHist(GlClosingHistVO vo) throws Exception {
		GlClosingHistVO resultVO = glClosingHistDAO.selectGlClosingHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 결산작업 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 결산작업 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectGlClosingHistList(CmmDefaultVO searchVO) throws Exception {
		return glClosingHistDAO.selectGlClosingHistList(searchVO);
	}

	/**
	 * 결산작업 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 결산작업 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int selectGlClosingHistListTotCnt(CmmDefaultVO searchVO) {
		return glClosingHistDAO.selectGlClosingHistListTotCnt(searchVO);
	}

}
