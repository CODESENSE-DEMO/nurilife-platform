package kr.co.nurilife.nbs.nb.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.nb.service.NbRiderService;
import kr.co.nurilife.nbs.nb.service.NbRiderVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : NbRiderServiceImpl.java
 * @Description : 청약특약 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.18     임재현         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (임재현)
 * @since 2011.03.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("nbRiderService")
public class NbRiderServiceImpl extends EgovAbstractServiceImpl implements NbRiderService {

	private static final Logger LOGGER = LoggerFactory.getLogger(NbRiderServiceImpl.class);

	/** NbRiderDAO */
	@Resource(name = "nbRiderDAO")
	private NbRiderDAO nbRiderDAO;

	/**
	 * 청약특약을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 NbRiderVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertNbRider(NbRiderVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		nbRiderDAO.insertNbRider(vo);
		return vo.getContNo();
	}

	/**
	 * 청약특약을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 NbRiderVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateNbRider(NbRiderVO vo) throws Exception {
		nbRiderDAO.updateNbRider(vo);
	}

	/**
	 * 청약특약을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 NbRiderVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteNbRider(NbRiderVO vo) throws Exception {
		nbRiderDAO.deleteNbRider(vo);
	}

	/**
	 * 청약특약을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 NbRiderVO
	 * @return 조회한 청약특약
	 * @exception Exception
	 */
	@Override
	public NbRiderVO selectNbRider(NbRiderVO vo) throws Exception {
		NbRiderVO resultVO = nbRiderDAO.selectNbRider(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 청약특약 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 청약특약 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectNbRiderList(CmmDefaultVO searchVO) throws Exception {
		return nbRiderDAO.selectNbRiderList(searchVO);
	}

	/**
	 * 청약특약 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 청약특약 총 갯수
	 * @exception
	 */
	@Override
	public int selectNbRiderListTotCnt(CmmDefaultVO searchVO) {
		return nbRiderDAO.selectNbRiderListTotCnt(searchVO);
	}

}
