package kr.co.nurilife.sfa.rm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.rm.service.RmContTransferErrService;
import kr.co.nurilife.sfa.rm.service.RmContTransferErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RmContTransferErrServiceImpl.java
 * @Description : 계약이관 오류 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.14     이정민         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (이정민)
 * @since 2015.07.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rmContTransferErrService")
public class RmContTransferErrServiceImpl extends EgovAbstractServiceImpl implements RmContTransferErrService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RmContTransferErrServiceImpl.class);

	/** RmContTransferErrMapper */
	@Resource(name = "rmContTransferErrMapper")
	private RmContTransferErrMapper rmContTransferErrMapper;

	/**
	 * 계약이관 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RmContTransferErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRmContTransferErr(RmContTransferErrVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rmContTransferErrMapper.registRmContTransferErr(vo);
		return vo.getContTransferNo();
	}

	/**
	 * 계약이관 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RmContTransferErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRmContTransferErr(RmContTransferErrVO vo) throws Exception {
		rmContTransferErrMapper.modifyRmContTransferErr(vo);
	}

	/**
	 * 계약이관 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RmContTransferErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRmContTransferErr(RmContTransferErrVO vo) throws Exception {
		rmContTransferErrMapper.removeRmContTransferErr(vo);
	}

	/**
	 * 계약이관 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RmContTransferErrVO
	 * @return 조회한 계약이관 오류
	 * @exception Exception
	 */
	@Override
	public RmContTransferErrVO retrieveRmContTransferErr(RmContTransferErrVO vo) throws Exception {
		RmContTransferErrVO resultVO = rmContTransferErrMapper.retrieveRmContTransferErr(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 계약이관 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약이관 오류 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRmContTransferErrList(CmmDefaultVO searchVO) throws Exception {
		return rmContTransferErrMapper.retrieveRmContTransferErrList(searchVO);
	}

	/**
	 * 계약이관 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약이관 오류 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRmContTransferErrListCnt(CmmDefaultVO searchVO) {
		return rmContTransferErrMapper.retrieveRmContTransferErrListCnt(searchVO);
	}

}
