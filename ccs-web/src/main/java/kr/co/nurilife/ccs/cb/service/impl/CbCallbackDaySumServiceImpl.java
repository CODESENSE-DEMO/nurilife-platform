package kr.co.nurilife.ccs.cb.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.cb.service.CbCallbackDaySumService;
import kr.co.nurilife.ccs.cb.service.CbCallbackDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : CbCallbackDaySumServiceImpl.java
 * @Description : 콜백 일집계 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.11     정수진         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (정수진)
 * @since 2013.09.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("cbCallbackDaySumService")
public class CbCallbackDaySumServiceImpl extends EgovAbstractServiceImpl implements CbCallbackDaySumService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CbCallbackDaySumServiceImpl.class);

	/** CbCallbackDaySumDAO */
	@Resource(name = "cbCallbackDaySumDAO")
	private CbCallbackDaySumDAO cbCallbackDaySumDAO;

	/**
	 * 콜백 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CbCallbackDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertCbCallbackDaySum(CbCallbackDaySumVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		cbCallbackDaySumDAO.insertCbCallbackDaySum(vo);
		return vo.getSumDt();
	}

	/**
	 * 콜백 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CbCallbackDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateCbCallbackDaySum(CbCallbackDaySumVO vo) throws Exception {
		cbCallbackDaySumDAO.updateCbCallbackDaySum(vo);
	}

	/**
	 * 콜백 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CbCallbackDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteCbCallbackDaySum(CbCallbackDaySumVO vo) throws Exception {
		cbCallbackDaySumDAO.deleteCbCallbackDaySum(vo);
	}

	/**
	 * 콜백 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbCallbackDaySumVO
	 * @return 조회한 콜백 일집계
	 * @exception Exception
	 */
	@Override
	public CbCallbackDaySumVO selectCbCallbackDaySum(CbCallbackDaySumVO vo) throws Exception {
		CbCallbackDaySumVO resultVO = cbCallbackDaySumDAO.selectCbCallbackDaySum(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 콜백 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜백 일집계 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectCbCallbackDaySumList(CmmDefaultVO searchVO) throws Exception {
		return cbCallbackDaySumDAO.selectCbCallbackDaySumList(searchVO);
	}

	/**
	 * 콜백 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜백 일집계 총 갯수
	 * @exception
	 */
	@Override
	public int selectCbCallbackDaySumListTotCnt(CmmDefaultVO searchVO) {
		return cbCallbackDaySumDAO.selectCbCallbackDaySumListTotCnt(searchVO);
	}

}
