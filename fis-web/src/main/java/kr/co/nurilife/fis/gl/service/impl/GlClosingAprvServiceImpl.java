package kr.co.nurilife.fis.gl.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.gl.service.GlClosingAprvService;
import kr.co.nurilife.fis.gl.service.GlClosingAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : GlClosingAprvServiceImpl.java
 * @Description : 결산작업 결재 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.17     정수진         최초생성
 * @ 2013.06.23     강민호         CSR-2013-0579 신규 상품 대응
 * @ 2015.08.12     이정민         CSR-2015-0240 권한 체크 추가
 * @ 2017.04.27     윤태식         CSR-2017-0201 권한 체크 추가
 * @ 2024.03.02     윤태식         CSR-2024-0870 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 회계·결산시스템 개발팀 (정수진)
 * @since 2012.04.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("glClosingAprvService")
public class GlClosingAprvServiceImpl extends EgovAbstractServiceImpl implements GlClosingAprvService {

	private static final Logger LOGGER = LoggerFactory.getLogger(GlClosingAprvServiceImpl.class);

	/** GlClosingAprvDAO */
	@Resource(name = "glClosingAprvDAO")
	private GlClosingAprvDAO glClosingAprvDAO;

	/**
	 * 결산작업 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlClosingAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertGlClosingAprv(GlClosingAprvVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		glClosingAprvDAO.insertGlClosingAprv(vo);
		return vo.getClosingNo();
	}

	/**
	 * 결산작업 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlClosingAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateGlClosingAprv(GlClosingAprvVO vo) throws Exception {
		glClosingAprvDAO.updateGlClosingAprv(vo);
	}

	/**
	 * 결산작업 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlClosingAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteGlClosingAprv(GlClosingAprvVO vo) throws Exception {
		glClosingAprvDAO.deleteGlClosingAprv(vo);
	}

	/**
	 * 결산작업 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlClosingAprvVO
	 * @return 조회한 결산작업 결재
	 * @exception Exception
	 */
	@Override
	public GlClosingAprvVO selectGlClosingAprv(GlClosingAprvVO vo) throws Exception {
		GlClosingAprvVO resultVO = glClosingAprvDAO.selectGlClosingAprv(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 결산작업 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 결산작업 결재 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectGlClosingAprvList(CmmDefaultVO searchVO) throws Exception {
		return glClosingAprvDAO.selectGlClosingAprvList(searchVO);
	}

	/**
	 * 결산작업 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 결산작업 결재 총 갯수
	 * @exception
	 */
	@Override
	public int selectGlClosingAprvListTotCnt(CmmDefaultVO searchVO) {
		return glClosingAprvDAO.selectGlClosingAprvListTotCnt(searchVO);
	}

}
