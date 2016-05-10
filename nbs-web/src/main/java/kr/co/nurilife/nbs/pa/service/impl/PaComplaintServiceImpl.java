package kr.co.nurilife.nbs.pa.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.pa.service.PaComplaintService;
import kr.co.nurilife.nbs.pa.service.PaComplaintVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PaComplaintServiceImpl.java
 * @Description : 민원 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.24     정수진         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (정수진)
 * @since 2016.05.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("paComplaintService")
public class PaComplaintServiceImpl extends EgovAbstractServiceImpl implements PaComplaintService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PaComplaintServiceImpl.class);

	/** PaComplaintMapper */
	@Resource(name = "paComplaintMapper")
	private PaComplaintMapper paComplaintMapper;

	/**
	 * 민원을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PaComplaintVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPaComplaint(PaComplaintVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		paComplaintMapper.registPaComplaint(vo);
		return vo.getComplaintNo();
	}

	/**
	 * 민원을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PaComplaintVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPaComplaint(PaComplaintVO vo) throws Exception {
		paComplaintMapper.modifyPaComplaint(vo);
	}

	/**
	 * 민원을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PaComplaintVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePaComplaint(PaComplaintVO vo) throws Exception {
		paComplaintMapper.removePaComplaint(vo);
	}

	/**
	 * 민원을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PaComplaintVO
	 * @return 조회한 민원
	 * @exception Exception
	 */
	@Override
	public PaComplaintVO retrievePaComplaint(PaComplaintVO vo) throws Exception {
		PaComplaintVO resultVO = paComplaintMapper.retrievePaComplaint(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 민원 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 민원 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePaComplaintList(CmmDefaultVO searchVO) throws Exception {
		return paComplaintMapper.retrievePaComplaintList(searchVO);
	}

	/**
	 * 민원 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 민원 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePaComplaintListCnt(CmmDefaultVO searchVO) {
		return paComplaintMapper.retrievePaComplaintListCnt(searchVO);
	}

}
