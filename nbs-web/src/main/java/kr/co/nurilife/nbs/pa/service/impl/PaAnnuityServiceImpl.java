package kr.co.nurilife.nbs.pa.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.pa.service.PaAnnuityService;
import kr.co.nurilife.nbs.pa.service.PaAnnuityVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PaAnnuityServiceImpl.java
 * @Description : 연금지급 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.22     오지은         최초생성
 * @ 2017.10.19     강민호         CSR-2017-0482 조회조건 추가
 * @ 2024.12.01     오지은         CSR-2024-0211 조회조건 추가
 *
 * @author 누리생명 신계약시스템 구축 TF (오지은)
 * @since 2016.05.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("paAnnuityService")
public class PaAnnuityServiceImpl extends EgovAbstractServiceImpl implements PaAnnuityService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PaAnnuityServiceImpl.class);

	/** PaAnnuityMapper */
	@Resource(name = "paAnnuityMapper")
	private PaAnnuityMapper paAnnuityMapper;

	/**
	 * 연금지급을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PaAnnuityVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPaAnnuity(PaAnnuityVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		paAnnuityMapper.registPaAnnuity(vo);
		return vo.getContNo();
	}

	/**
	 * 연금지급을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PaAnnuityVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPaAnnuity(PaAnnuityVO vo) throws Exception {
		paAnnuityMapper.modifyPaAnnuity(vo);
	}

	/**
	 * 연금지급을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PaAnnuityVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePaAnnuity(PaAnnuityVO vo) throws Exception {
		paAnnuityMapper.removePaAnnuity(vo);
	}

	/**
	 * 연금지급을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PaAnnuityVO
	 * @return 조회한 연금지급
	 * @exception Exception
	 */
	@Override
	public PaAnnuityVO retrievePaAnnuity(PaAnnuityVO vo) throws Exception {
		PaAnnuityVO resultVO = paAnnuityMapper.retrievePaAnnuity(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 연금지급 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 연금지급 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePaAnnuityList(CmmDefaultVO searchVO) throws Exception {
		return paAnnuityMapper.retrievePaAnnuityList(searchVO);
	}

	/**
	 * 연금지급 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 연금지급 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePaAnnuityListCnt(CmmDefaultVO searchVO) {
		return paAnnuityMapper.retrievePaAnnuityListCnt(searchVO);
	}

}
