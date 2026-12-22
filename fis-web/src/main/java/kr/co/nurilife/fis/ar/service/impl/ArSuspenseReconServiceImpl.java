package kr.co.nurilife.fis.ar.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.ar.service.ArSuspenseReconService;
import kr.co.nurilife.fis.ar.service.ArSuspenseReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : ArSuspenseReconServiceImpl.java
 * @Description : 가수금 대사 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.18     신미경         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (신미경)
 * @since 2012.04.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("arSuspenseReconService")
public class ArSuspenseReconServiceImpl extends EgovAbstractServiceImpl implements ArSuspenseReconService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ArSuspenseReconServiceImpl.class);

	/** ArSuspenseReconDAO */
	@Resource(name = "arSuspenseReconDAO")
	private ArSuspenseReconDAO arSuspenseReconDAO;

	/**
	 * 가수금 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ArSuspenseReconVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertArSuspenseRecon(ArSuspenseReconVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		arSuspenseReconDAO.insertArSuspenseRecon(vo);
		return vo.getReconDt();
	}

	/**
	 * 가수금 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ArSuspenseReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateArSuspenseRecon(ArSuspenseReconVO vo) throws Exception {
		arSuspenseReconDAO.updateArSuspenseRecon(vo);
	}

	/**
	 * 가수금 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ArSuspenseReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteArSuspenseRecon(ArSuspenseReconVO vo) throws Exception {
		arSuspenseReconDAO.deleteArSuspenseRecon(vo);
	}

	/**
	 * 가수금 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ArSuspenseReconVO
	 * @return 조회한 가수금 대사
	 * @exception Exception
	 */
	@Override
	public ArSuspenseReconVO selectArSuspenseRecon(ArSuspenseReconVO vo) throws Exception {
		ArSuspenseReconVO resultVO = arSuspenseReconDAO.selectArSuspenseRecon(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 가수금 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가수금 대사 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectArSuspenseReconList(CmmDefaultVO searchVO) throws Exception {
		return arSuspenseReconDAO.selectArSuspenseReconList(searchVO);
	}

	/**
	 * 가수금 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가수금 대사 총 갯수
	 * @exception
	 */
	@Override
	public int selectArSuspenseReconListTotCnt(CmmDefaultVO searchVO) {
		return arSuspenseReconDAO.selectArSuspenseReconListTotCnt(searchVO);
	}

}
