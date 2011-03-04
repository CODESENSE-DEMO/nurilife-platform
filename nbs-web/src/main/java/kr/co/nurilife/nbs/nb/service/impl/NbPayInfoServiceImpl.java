package kr.co.nurilife.nbs.nb.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.nb.service.NbPayInfoService;
import kr.co.nurilife.nbs.nb.service.NbPayInfoVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : NbPayInfoServiceImpl.java
 * @Description : 초회보험료납입 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.20     윤태식         최초생성
 * @ 2020.05.24     정수진         CSR-2020-0001 상품 개정 반영
 *
 * @author 누리생명 신계약시스템 구축 TF (윤태식)
 * @since 2011.03.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("nbPayInfoService")
public class NbPayInfoServiceImpl extends EgovAbstractServiceImpl implements NbPayInfoService {

	private static final Logger LOGGER = LoggerFactory.getLogger(NbPayInfoServiceImpl.class);

	/** NbPayInfoDAO */
	@Resource(name = "nbPayInfoDAO")
	private NbPayInfoDAO nbPayInfoDAO;

	/**
	 * 초회보험료납입을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 NbPayInfoVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertNbPayInfo(NbPayInfoVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		nbPayInfoDAO.insertNbPayInfo(vo);
		return vo.getContNo();
	}

	/**
	 * 초회보험료납입을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 NbPayInfoVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateNbPayInfo(NbPayInfoVO vo) throws Exception {
		nbPayInfoDAO.updateNbPayInfo(vo);
	}

	/**
	 * 초회보험료납입을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 NbPayInfoVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteNbPayInfo(NbPayInfoVO vo) throws Exception {
		nbPayInfoDAO.deleteNbPayInfo(vo);
	}

	/**
	 * 초회보험료납입을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 NbPayInfoVO
	 * @return 조회한 초회보험료납입
	 * @exception Exception
	 */
	@Override
	public NbPayInfoVO selectNbPayInfo(NbPayInfoVO vo) throws Exception {
		NbPayInfoVO resultVO = nbPayInfoDAO.selectNbPayInfo(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 초회보험료납입 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 초회보험료납입 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectNbPayInfoList(CmmDefaultVO searchVO) throws Exception {
		return nbPayInfoDAO.selectNbPayInfoList(searchVO);
	}

	/**
	 * 초회보험료납입 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 초회보험료납입 총 갯수
	 * @exception
	 */
	@Override
	public int selectNbPayInfoListTotCnt(CmmDefaultVO searchVO) {
		return nbPayInfoDAO.selectNbPayInfoListTotCnt(searchVO);
	}

}
