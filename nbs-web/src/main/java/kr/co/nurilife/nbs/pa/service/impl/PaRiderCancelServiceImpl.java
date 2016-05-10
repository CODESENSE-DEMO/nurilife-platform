package kr.co.nurilife.nbs.pa.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.pa.service.PaRiderCancelService;
import kr.co.nurilife.nbs.pa.service.PaRiderCancelVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PaRiderCancelServiceImpl.java
 * @Description : 특약해지 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.24     오지은         최초생성
 * @ 2019.07.13     오지은         CSR-2019-0690 차세대 전환 대응
 *
 * @author 누리생명 신계약시스템 구축 TF (오지은)
 * @since 2016.05.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("paRiderCancelService")
public class PaRiderCancelServiceImpl extends EgovAbstractServiceImpl implements PaRiderCancelService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PaRiderCancelServiceImpl.class);

	/** PaRiderCancelMapper */
	@Resource(name = "paRiderCancelMapper")
	private PaRiderCancelMapper paRiderCancelMapper;

	/**
	 * 특약해지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PaRiderCancelVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPaRiderCancel(PaRiderCancelVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		paRiderCancelMapper.registPaRiderCancel(vo);
		return vo.getContNo();
	}

	/**
	 * 특약해지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PaRiderCancelVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPaRiderCancel(PaRiderCancelVO vo) throws Exception {
		paRiderCancelMapper.modifyPaRiderCancel(vo);
	}

	/**
	 * 특약해지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PaRiderCancelVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePaRiderCancel(PaRiderCancelVO vo) throws Exception {
		paRiderCancelMapper.removePaRiderCancel(vo);
	}

	/**
	 * 특약해지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PaRiderCancelVO
	 * @return 조회한 특약해지
	 * @exception Exception
	 */
	@Override
	public PaRiderCancelVO retrievePaRiderCancel(PaRiderCancelVO vo) throws Exception {
		PaRiderCancelVO resultVO = paRiderCancelMapper.retrievePaRiderCancel(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 특약해지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 특약해지 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePaRiderCancelList(CmmDefaultVO searchVO) throws Exception {
		return paRiderCancelMapper.retrievePaRiderCancelList(searchVO);
	}

	/**
	 * 특약해지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 특약해지 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePaRiderCancelListCnt(CmmDefaultVO searchVO) {
		return paRiderCancelMapper.retrievePaRiderCancelListCnt(searchVO);
	}

}
