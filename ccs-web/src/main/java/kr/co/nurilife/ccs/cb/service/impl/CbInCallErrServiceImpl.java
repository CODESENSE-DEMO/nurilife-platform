package kr.co.nurilife.ccs.cb.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.cb.service.CbInCallErrService;
import kr.co.nurilife.ccs.cb.service.CbInCallErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : CbInCallErrServiceImpl.java
 * @Description : 인바운드콜 오류 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.09     서준호         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (서준호)
 * @since 2013.09.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("cbInCallErrService")
public class CbInCallErrServiceImpl extends EgovAbstractServiceImpl implements CbInCallErrService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CbInCallErrServiceImpl.class);

	/** CbInCallErrDAO */
	@Resource(name = "cbInCallErrDAO")
	private CbInCallErrDAO cbInCallErrDAO;

	/**
	 * 인바운드콜 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CbInCallErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertCbInCallErr(CbInCallErrVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		cbInCallErrDAO.insertCbInCallErr(vo);
		return vo.getCallNo();
	}

	/**
	 * 인바운드콜 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CbInCallErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateCbInCallErr(CbInCallErrVO vo) throws Exception {
		cbInCallErrDAO.updateCbInCallErr(vo);
	}

	/**
	 * 인바운드콜 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CbInCallErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteCbInCallErr(CbInCallErrVO vo) throws Exception {
		cbInCallErrDAO.deleteCbInCallErr(vo);
	}

	/**
	 * 인바운드콜 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbInCallErrVO
	 * @return 조회한 인바운드콜 오류
	 * @exception Exception
	 */
	@Override
	public CbInCallErrVO selectCbInCallErr(CbInCallErrVO vo) throws Exception {
		CbInCallErrVO resultVO = cbInCallErrDAO.selectCbInCallErr(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 인바운드콜 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 인바운드콜 오류 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectCbInCallErrList(CmmDefaultVO searchVO) throws Exception {
		return cbInCallErrDAO.selectCbInCallErrList(searchVO);
	}

	/**
	 * 인바운드콜 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 인바운드콜 오류 총 갯수
	 * @exception
	 */
	@Override
	public int selectCbInCallErrListTotCnt(CmmDefaultVO searchVO) {
		return cbInCallErrDAO.selectCbInCallErrListTotCnt(searchVO);
	}

}
