package kr.co.nurilife.nbs.rc.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.rc.service.RcRefundService;
import kr.co.nurilife.nbs.rc.service.RcRefundVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RcRefundServiceImpl.java
 * @Description : 환급 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.02     이정민         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (이정민)
 * @since 2016.05.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rcRefundService")
public class RcRefundServiceImpl extends EgovAbstractServiceImpl implements RcRefundService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RcRefundServiceImpl.class);

	/** RcRefundMapper */
	@Resource(name = "rcRefundMapper")
	private RcRefundMapper rcRefundMapper;

	/**
	 * 환급을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RcRefundVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRcRefund(RcRefundVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		rcRefundMapper.registRcRefund(vo);
		return vo.getContNo();
	}

	/**
	 * 환급을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RcRefundVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRcRefund(RcRefundVO vo) throws Exception {
		rcRefundMapper.modifyRcRefund(vo);
	}

	/**
	 * 환급을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RcRefundVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRcRefund(RcRefundVO vo) throws Exception {
		rcRefundMapper.removeRcRefund(vo);
	}

	/**
	 * 환급을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RcRefundVO
	 * @return 조회한 환급
	 * @exception Exception
	 */
	@Override
	public RcRefundVO retrieveRcRefund(RcRefundVO vo) throws Exception {
		RcRefundVO resultVO = rcRefundMapper.retrieveRcRefund(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 환급 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 환급 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRcRefundList(CmmDefaultVO searchVO) throws Exception {
		return rcRefundMapper.retrieveRcRefundList(searchVO);
	}

	/**
	 * 환급 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 환급 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRcRefundListCnt(CmmDefaultVO searchVO) {
		return rcRefundMapper.retrieveRcRefundListCnt(searchVO);
	}

}
