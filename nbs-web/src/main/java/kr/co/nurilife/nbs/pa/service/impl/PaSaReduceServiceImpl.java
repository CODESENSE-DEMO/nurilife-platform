package kr.co.nurilife.nbs.pa.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.pa.service.PaSaReduceService;
import kr.co.nurilife.nbs.pa.service.PaSaReduceVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PaSaReduceServiceImpl.java
 * @Description : 감액 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.04     강민호         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (강민호)
 * @since 2016.05.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("paSaReduceService")
public class PaSaReduceServiceImpl extends EgovAbstractServiceImpl implements PaSaReduceService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PaSaReduceServiceImpl.class);

	/** PaSaReduceMapper */
	@Resource(name = "paSaReduceMapper")
	private PaSaReduceMapper paSaReduceMapper;

	/**
	 * 감액을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PaSaReduceVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPaSaReduce(PaSaReduceVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		paSaReduceMapper.registPaSaReduce(vo);
		return vo.getContNo();
	}

	/**
	 * 감액을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PaSaReduceVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPaSaReduce(PaSaReduceVO vo) throws Exception {
		paSaReduceMapper.modifyPaSaReduce(vo);
	}

	/**
	 * 감액을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PaSaReduceVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePaSaReduce(PaSaReduceVO vo) throws Exception {
		paSaReduceMapper.removePaSaReduce(vo);
	}

	/**
	 * 감액을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PaSaReduceVO
	 * @return 조회한 감액
	 * @exception Exception
	 */
	@Override
	public PaSaReduceVO retrievePaSaReduce(PaSaReduceVO vo) throws Exception {
		PaSaReduceVO resultVO = paSaReduceMapper.retrievePaSaReduce(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 감액 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 감액 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePaSaReduceList(CmmDefaultVO searchVO) throws Exception {
		return paSaReduceMapper.retrievePaSaReduceList(searchVO);
	}

	/**
	 * 감액 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 감액 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePaSaReduceListCnt(CmmDefaultVO searchVO) {
		return paSaReduceMapper.retrievePaSaReduceListCnt(searchVO);
	}

}
