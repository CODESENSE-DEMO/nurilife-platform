package kr.co.nurilife.fis.ar.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.ar.service.ArSuspenseHistService;
import kr.co.nurilife.fis.ar.service.ArSuspenseHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : ArSuspenseHistServiceImpl.java
 * @Description : 가수금 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.17     김성훈         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (김성훈)
 * @since 2012.04.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("arSuspenseHistService")
public class ArSuspenseHistServiceImpl extends EgovAbstractServiceImpl implements ArSuspenseHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ArSuspenseHistServiceImpl.class);

	/** ArSuspenseHistDAO */
	@Resource(name = "arSuspenseHistDAO")
	private ArSuspenseHistDAO arSuspenseHistDAO;

	/**
	 * 가수금 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ArSuspenseHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertArSuspenseHist(ArSuspenseHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		arSuspenseHistDAO.insertArSuspenseHist(vo);
		return vo.getSuspNo();
	}

	/**
	 * 가수금 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ArSuspenseHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateArSuspenseHist(ArSuspenseHistVO vo) throws Exception {
		arSuspenseHistDAO.updateArSuspenseHist(vo);
	}

	/**
	 * 가수금 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ArSuspenseHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteArSuspenseHist(ArSuspenseHistVO vo) throws Exception {
		arSuspenseHistDAO.deleteArSuspenseHist(vo);
	}

	/**
	 * 가수금 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ArSuspenseHistVO
	 * @return 조회한 가수금 변경이력
	 * @exception Exception
	 */
	@Override
	public ArSuspenseHistVO selectArSuspenseHist(ArSuspenseHistVO vo) throws Exception {
		ArSuspenseHistVO resultVO = arSuspenseHistDAO.selectArSuspenseHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 가수금 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가수금 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectArSuspenseHistList(CmmDefaultVO searchVO) throws Exception {
		return arSuspenseHistDAO.selectArSuspenseHistList(searchVO);
	}

	/**
	 * 가수금 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가수금 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int selectArSuspenseHistListTotCnt(CmmDefaultVO searchVO) {
		return arSuspenseHistDAO.selectArSuspenseHistListTotCnt(searchVO);
	}

}
