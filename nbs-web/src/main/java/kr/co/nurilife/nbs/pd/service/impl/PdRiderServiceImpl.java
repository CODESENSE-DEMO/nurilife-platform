package kr.co.nurilife.nbs.pd.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.pd.service.PdRiderService;
import kr.co.nurilife.nbs.pd.service.PdRiderVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PdRiderServiceImpl.java
 * @Description : 특약 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.07     오지은         최초생성
 * @ 2016.07.13     최동욱         CSR-2016-0083 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 신계약시스템 구축 TF (오지은)
 * @since 2011.03.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("pdRiderService")
public class PdRiderServiceImpl extends EgovAbstractServiceImpl implements PdRiderService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PdRiderServiceImpl.class);

	/** PdRiderDAO */
	@Resource(name = "pdRiderDAO")
	private PdRiderDAO pdRiderDAO;

	/**
	 * 특약을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PdRiderVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertPdRider(PdRiderVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		pdRiderDAO.insertPdRider(vo);
		return vo.getRiderCd();
	}

	/**
	 * 특약을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PdRiderVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updatePdRider(PdRiderVO vo) throws Exception {
		pdRiderDAO.updatePdRider(vo);
	}

	/**
	 * 특약을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PdRiderVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deletePdRider(PdRiderVO vo) throws Exception {
		pdRiderDAO.deletePdRider(vo);
	}

	/**
	 * 특약을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PdRiderVO
	 * @return 조회한 특약
	 * @exception Exception
	 */
	@Override
	public PdRiderVO selectPdRider(PdRiderVO vo) throws Exception {
		PdRiderVO resultVO = pdRiderDAO.selectPdRider(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 특약 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 특약 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectPdRiderList(CmmDefaultVO searchVO) throws Exception {
		return pdRiderDAO.selectPdRiderList(searchVO);
	}

	/**
	 * 특약 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 특약 총 갯수
	 * @exception
	 */
	@Override
	public int selectPdRiderListTotCnt(CmmDefaultVO searchVO) {
		return pdRiderDAO.selectPdRiderListTotCnt(searchVO);
	}

}
