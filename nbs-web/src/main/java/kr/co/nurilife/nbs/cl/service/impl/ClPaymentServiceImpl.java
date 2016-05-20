package kr.co.nurilife.nbs.cl.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.cl.service.ClPaymentService;
import kr.co.nurilife.nbs.cl.service.ClPaymentVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : ClPaymentServiceImpl.java
 * @Description : 보험금지급 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.19     권혁진         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (권혁진)
 * @since 2016.05.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("clPaymentService")
public class ClPaymentServiceImpl extends EgovAbstractServiceImpl implements ClPaymentService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ClPaymentServiceImpl.class);

	/** ClPaymentMapper */
	@Resource(name = "clPaymentMapper")
	private ClPaymentMapper clPaymentMapper;

	/**
	 * 보험금지급을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ClPaymentVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registClPayment(ClPaymentVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		clPaymentMapper.registClPayment(vo);
		return vo.getClaimNo();
	}

	/**
	 * 보험금지급을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ClPaymentVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyClPayment(ClPaymentVO vo) throws Exception {
		clPaymentMapper.modifyClPayment(vo);
	}

	/**
	 * 보험금지급을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ClPaymentVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeClPayment(ClPaymentVO vo) throws Exception {
		clPaymentMapper.removeClPayment(vo);
	}

	/**
	 * 보험금지급을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ClPaymentVO
	 * @return 조회한 보험금지급
	 * @exception Exception
	 */
	@Override
	public ClPaymentVO retrieveClPayment(ClPaymentVO vo) throws Exception {
		ClPaymentVO resultVO = clPaymentMapper.retrieveClPayment(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 보험금지급 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험금지급 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveClPaymentList(CmmDefaultVO searchVO) throws Exception {
		return clPaymentMapper.retrieveClPaymentList(searchVO);
	}

	/**
	 * 보험금지급 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험금지급 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveClPaymentListCnt(CmmDefaultVO searchVO) {
		return clPaymentMapper.retrieveClPaymentListCnt(searchVO);
	}

}
