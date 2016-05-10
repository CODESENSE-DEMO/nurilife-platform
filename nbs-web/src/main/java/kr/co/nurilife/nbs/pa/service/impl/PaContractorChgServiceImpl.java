package kr.co.nurilife.nbs.pa.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.pa.service.PaContractorChgService;
import kr.co.nurilife.nbs.pa.service.PaContractorChgVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PaContractorChgServiceImpl.java
 * @Description : 계약자변경 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.20     장혜린         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (장혜린)
 * @since 2016.05.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("paContractorChgService")
public class PaContractorChgServiceImpl extends EgovAbstractServiceImpl implements PaContractorChgService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PaContractorChgServiceImpl.class);

	/** PaContractorChgMapper */
	@Resource(name = "paContractorChgMapper")
	private PaContractorChgMapper paContractorChgMapper;

	/**
	 * 계약자변경을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PaContractorChgVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPaContractorChg(PaContractorChgVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		paContractorChgMapper.registPaContractorChg(vo);
		return vo.getContNo();
	}

	/**
	 * 계약자변경을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PaContractorChgVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPaContractorChg(PaContractorChgVO vo) throws Exception {
		paContractorChgMapper.modifyPaContractorChg(vo);
	}

	/**
	 * 계약자변경을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PaContractorChgVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePaContractorChg(PaContractorChgVO vo) throws Exception {
		paContractorChgMapper.removePaContractorChg(vo);
	}

	/**
	 * 계약자변경을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PaContractorChgVO
	 * @return 조회한 계약자변경
	 * @exception Exception
	 */
	@Override
	public PaContractorChgVO retrievePaContractorChg(PaContractorChgVO vo) throws Exception {
		PaContractorChgVO resultVO = paContractorChgMapper.retrievePaContractorChg(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 계약자변경 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약자변경 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePaContractorChgList(CmmDefaultVO searchVO) throws Exception {
		return paContractorChgMapper.retrievePaContractorChgList(searchVO);
	}

	/**
	 * 계약자변경 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약자변경 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePaContractorChgListCnt(CmmDefaultVO searchVO) {
		return paContractorChgMapper.retrievePaContractorChgListCnt(searchVO);
	}

}
