package kr.co.nurilife.fis.fa.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.fa.service.FaAssetAprvService;
import kr.co.nurilife.fis.fa.service.FaAssetAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : FaAssetAprvServiceImpl.java
 * @Description : 고정자산 결재 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.05     이정민         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (이정민)
 * @since 2012.04.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("faAssetAprvService")
public class FaAssetAprvServiceImpl extends EgovAbstractServiceImpl implements FaAssetAprvService {

	private static final Logger LOGGER = LoggerFactory.getLogger(FaAssetAprvServiceImpl.class);

	/** FaAssetAprvDAO */
	@Resource(name = "faAssetAprvDAO")
	private FaAssetAprvDAO faAssetAprvDAO;

	/**
	 * 고정자산 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FaAssetAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertFaAssetAprv(FaAssetAprvVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		faAssetAprvDAO.insertFaAssetAprv(vo);
		return vo.getAssetNo();
	}

	/**
	 * 고정자산 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FaAssetAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateFaAssetAprv(FaAssetAprvVO vo) throws Exception {
		faAssetAprvDAO.updateFaAssetAprv(vo);
	}

	/**
	 * 고정자산 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FaAssetAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteFaAssetAprv(FaAssetAprvVO vo) throws Exception {
		faAssetAprvDAO.deleteFaAssetAprv(vo);
	}

	/**
	 * 고정자산 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FaAssetAprvVO
	 * @return 조회한 고정자산 결재
	 * @exception Exception
	 */
	@Override
	public FaAssetAprvVO selectFaAssetAprv(FaAssetAprvVO vo) throws Exception {
		FaAssetAprvVO resultVO = faAssetAprvDAO.selectFaAssetAprv(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 고정자산 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고정자산 결재 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectFaAssetAprvList(CmmDefaultVO searchVO) throws Exception {
		return faAssetAprvDAO.selectFaAssetAprvList(searchVO);
	}

	/**
	 * 고정자산 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고정자산 결재 총 갯수
	 * @exception
	 */
	@Override
	public int selectFaAssetAprvListTotCnt(CmmDefaultVO searchVO) {
		return faAssetAprvDAO.selectFaAssetAprvListTotCnt(searchVO);
	}

}
