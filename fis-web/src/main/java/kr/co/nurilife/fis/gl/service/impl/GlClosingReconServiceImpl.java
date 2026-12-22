package kr.co.nurilife.fis.gl.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.gl.service.GlClosingReconService;
import kr.co.nurilife.fis.gl.service.GlClosingReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : GlClosingReconServiceImpl.java
 * @Description : 결산작업 대사 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.26     정수진         최초생성
 * @ 2014.09.16     신미경         CSR-2014-0189 금감원 지적사항 반영
 * @ 2018.01.08     최동욱         CSR-2018-0117 불필요 로그 정리
 * @ 2021.04.12     정수진         CSR-2021-0097 신규 상품 대응
 *
 * @author 누리생명 회계·결산시스템 개발팀 (정수진)
 * @since 2012.04.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("glClosingReconService")
public class GlClosingReconServiceImpl extends EgovAbstractServiceImpl implements GlClosingReconService {

	private static final Logger LOGGER = LoggerFactory.getLogger(GlClosingReconServiceImpl.class);

	/** GlClosingReconDAO */
	@Resource(name = "glClosingReconDAO")
	private GlClosingReconDAO glClosingReconDAO;

	/**
	 * 결산작업 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlClosingReconVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertGlClosingRecon(GlClosingReconVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		glClosingReconDAO.insertGlClosingRecon(vo);
		return vo.getReconDt();
	}

	/**
	 * 결산작업 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlClosingReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateGlClosingRecon(GlClosingReconVO vo) throws Exception {
		glClosingReconDAO.updateGlClosingRecon(vo);
	}

	/**
	 * 결산작업 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlClosingReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteGlClosingRecon(GlClosingReconVO vo) throws Exception {
		glClosingReconDAO.deleteGlClosingRecon(vo);
	}

	/**
	 * 결산작업 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlClosingReconVO
	 * @return 조회한 결산작업 대사
	 * @exception Exception
	 */
	@Override
	public GlClosingReconVO selectGlClosingRecon(GlClosingReconVO vo) throws Exception {
		GlClosingReconVO resultVO = glClosingReconDAO.selectGlClosingRecon(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 결산작업 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 결산작업 대사 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectGlClosingReconList(CmmDefaultVO searchVO) throws Exception {
		return glClosingReconDAO.selectGlClosingReconList(searchVO);
	}

	/**
	 * 결산작업 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 결산작업 대사 총 갯수
	 * @exception
	 */
	@Override
	public int selectGlClosingReconListTotCnt(CmmDefaultVO searchVO) {
		return glClosingReconDAO.selectGlClosingReconListTotCnt(searchVO);
	}

}
