package kr.co.nurilife.nbs.pa.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.pa.service.PaBenefChgService;
import kr.co.nurilife.nbs.pa.service.PaBenefChgVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PaBenefChgServiceImpl.java
 * @Description : 수익자변경 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.22     오지은         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (오지은)
 * @since 2016.05.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("paBenefChgService")
public class PaBenefChgServiceImpl extends EgovAbstractServiceImpl implements PaBenefChgService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PaBenefChgServiceImpl.class);

	/** PaBenefChgMapper */
	@Resource(name = "paBenefChgMapper")
	private PaBenefChgMapper paBenefChgMapper;

	/**
	 * 수익자변경을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PaBenefChgVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPaBenefChg(PaBenefChgVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		paBenefChgMapper.registPaBenefChg(vo);
		return vo.getContNo();
	}

	/**
	 * 수익자변경을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PaBenefChgVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPaBenefChg(PaBenefChgVO vo) throws Exception {
		paBenefChgMapper.modifyPaBenefChg(vo);
	}

	/**
	 * 수익자변경을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PaBenefChgVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePaBenefChg(PaBenefChgVO vo) throws Exception {
		paBenefChgMapper.removePaBenefChg(vo);
	}

	/**
	 * 수익자변경을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PaBenefChgVO
	 * @return 조회한 수익자변경
	 * @exception Exception
	 */
	@Override
	public PaBenefChgVO retrievePaBenefChg(PaBenefChgVO vo) throws Exception {
		PaBenefChgVO resultVO = paBenefChgMapper.retrievePaBenefChg(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 수익자변경 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수익자변경 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePaBenefChgList(CmmDefaultVO searchVO) throws Exception {
		return paBenefChgMapper.retrievePaBenefChgList(searchVO);
	}

	/**
	 * 수익자변경 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수익자변경 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePaBenefChgListCnt(CmmDefaultVO searchVO) {
		return paBenefChgMapper.retrievePaBenefChgListCnt(searchVO);
	}

}
