package kr.co.nurilife.nbs.pa.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.pa.service.PaPayCycleChgService;
import kr.co.nurilife.nbs.pa.service.PaPayCycleChgVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PaPayCycleChgServiceImpl.java
 * @Description : 납입주기변경 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.03     한승우         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (한승우)
 * @since 2016.05.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("paPayCycleChgService")
public class PaPayCycleChgServiceImpl extends EgovAbstractServiceImpl implements PaPayCycleChgService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PaPayCycleChgServiceImpl.class);

	/** PaPayCycleChgMapper */
	@Resource(name = "paPayCycleChgMapper")
	private PaPayCycleChgMapper paPayCycleChgMapper;

	/**
	 * 납입주기변경을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PaPayCycleChgVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPaPayCycleChg(PaPayCycleChgVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		paPayCycleChgMapper.registPaPayCycleChg(vo);
		return vo.getContNo();
	}

	/**
	 * 납입주기변경을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PaPayCycleChgVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPaPayCycleChg(PaPayCycleChgVO vo) throws Exception {
		paPayCycleChgMapper.modifyPaPayCycleChg(vo);
	}

	/**
	 * 납입주기변경을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PaPayCycleChgVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePaPayCycleChg(PaPayCycleChgVO vo) throws Exception {
		paPayCycleChgMapper.removePaPayCycleChg(vo);
	}

	/**
	 * 납입주기변경을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PaPayCycleChgVO
	 * @return 조회한 납입주기변경
	 * @exception Exception
	 */
	@Override
	public PaPayCycleChgVO retrievePaPayCycleChg(PaPayCycleChgVO vo) throws Exception {
		PaPayCycleChgVO resultVO = paPayCycleChgMapper.retrievePaPayCycleChg(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 납입주기변경 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 납입주기변경 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePaPayCycleChgList(CmmDefaultVO searchVO) throws Exception {
		return paPayCycleChgMapper.retrievePaPayCycleChgList(searchVO);
	}

	/**
	 * 납입주기변경 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 납입주기변경 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePaPayCycleChgListCnt(CmmDefaultVO searchVO) {
		return paPayCycleChgMapper.retrievePaPayCycleChgListCnt(searchVO);
	}

}
