package kr.co.nurilife.nbs.nb.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.nb.service.NbInsuredService;
import kr.co.nurilife.nbs.nb.service.NbInsuredVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : NbInsuredServiceImpl.java
 * @Description : 피보험자 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.17     최동욱         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (최동욱)
 * @since 2011.03.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("nbInsuredService")
public class NbInsuredServiceImpl extends EgovAbstractServiceImpl implements NbInsuredService {

	private static final Logger LOGGER = LoggerFactory.getLogger(NbInsuredServiceImpl.class);

	/** NbInsuredDAO */
	@Resource(name = "nbInsuredDAO")
	private NbInsuredDAO nbInsuredDAO;

	/**
	 * 피보험자을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 NbInsuredVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertNbInsured(NbInsuredVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		nbInsuredDAO.insertNbInsured(vo);
		return vo.getContNo();
	}

	/**
	 * 피보험자을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 NbInsuredVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateNbInsured(NbInsuredVO vo) throws Exception {
		nbInsuredDAO.updateNbInsured(vo);
	}

	/**
	 * 피보험자을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 NbInsuredVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteNbInsured(NbInsuredVO vo) throws Exception {
		nbInsuredDAO.deleteNbInsured(vo);
	}

	/**
	 * 피보험자을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 NbInsuredVO
	 * @return 조회한 피보험자
	 * @exception Exception
	 */
	@Override
	public NbInsuredVO selectNbInsured(NbInsuredVO vo) throws Exception {
		NbInsuredVO resultVO = nbInsuredDAO.selectNbInsured(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 피보험자 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 피보험자 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectNbInsuredList(CmmDefaultVO searchVO) throws Exception {
		return nbInsuredDAO.selectNbInsuredList(searchVO);
	}

	/**
	 * 피보험자 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 피보험자 총 갯수
	 * @exception
	 */
	@Override
	public int selectNbInsuredListTotCnt(CmmDefaultVO searchVO) {
		return nbInsuredDAO.selectNbInsuredListTotCnt(searchVO);
	}

}
