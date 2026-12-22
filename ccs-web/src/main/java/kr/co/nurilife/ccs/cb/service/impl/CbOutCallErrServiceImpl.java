package kr.co.nurilife.ccs.cb.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.cb.service.CbOutCallErrService;
import kr.co.nurilife.ccs.cb.service.CbOutCallErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : CbOutCallErrServiceImpl.java
 * @Description : 아웃바운드콜 오류 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.04     이정민         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (이정민)
 * @since 2013.09.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("cbOutCallErrService")
public class CbOutCallErrServiceImpl extends EgovAbstractServiceImpl implements CbOutCallErrService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CbOutCallErrServiceImpl.class);

	/** CbOutCallErrDAO */
	@Resource(name = "cbOutCallErrDAO")
	private CbOutCallErrDAO cbOutCallErrDAO;

	/**
	 * 아웃바운드콜 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CbOutCallErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertCbOutCallErr(CbOutCallErrVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		cbOutCallErrDAO.insertCbOutCallErr(vo);
		return vo.getOutCallNo();
	}

	/**
	 * 아웃바운드콜 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CbOutCallErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateCbOutCallErr(CbOutCallErrVO vo) throws Exception {
		cbOutCallErrDAO.updateCbOutCallErr(vo);
	}

	/**
	 * 아웃바운드콜 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CbOutCallErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteCbOutCallErr(CbOutCallErrVO vo) throws Exception {
		cbOutCallErrDAO.deleteCbOutCallErr(vo);
	}

	/**
	 * 아웃바운드콜 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbOutCallErrVO
	 * @return 조회한 아웃바운드콜 오류
	 * @exception Exception
	 */
	@Override
	public CbOutCallErrVO selectCbOutCallErr(CbOutCallErrVO vo) throws Exception {
		CbOutCallErrVO resultVO = cbOutCallErrDAO.selectCbOutCallErr(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 아웃바운드콜 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 아웃바운드콜 오류 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectCbOutCallErrList(CmmDefaultVO searchVO) throws Exception {
		return cbOutCallErrDAO.selectCbOutCallErrList(searchVO);
	}

	/**
	 * 아웃바운드콜 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 아웃바운드콜 오류 총 갯수
	 * @exception
	 */
	@Override
	public int selectCbOutCallErrListTotCnt(CmmDefaultVO searchVO) {
		return cbOutCallErrDAO.selectCbOutCallErrListTotCnt(searchVO);
	}

}
