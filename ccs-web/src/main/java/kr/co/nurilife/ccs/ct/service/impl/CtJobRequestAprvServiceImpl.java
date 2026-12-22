package kr.co.nurilife.ccs.ct.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ct.service.CtJobRequestAprvService;
import kr.co.nurilife.ccs.ct.service.CtJobRequestAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : CtJobRequestAprvServiceImpl.java
 * @Description : 업무의뢰 결재 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.25     한승우         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (한승우)
 * @since 2013.09.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ctJobRequestAprvService")
public class CtJobRequestAprvServiceImpl extends EgovAbstractServiceImpl implements CtJobRequestAprvService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CtJobRequestAprvServiceImpl.class);

	/** CtJobRequestAprvDAO */
	@Resource(name = "ctJobRequestAprvDAO")
	private CtJobRequestAprvDAO ctJobRequestAprvDAO;

	/**
	 * 업무의뢰 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtJobRequestAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertCtJobRequestAprv(CtJobRequestAprvVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ctJobRequestAprvDAO.insertCtJobRequestAprv(vo);
		return vo.getJobReqNo();
	}

	/**
	 * 업무의뢰 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtJobRequestAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateCtJobRequestAprv(CtJobRequestAprvVO vo) throws Exception {
		ctJobRequestAprvDAO.updateCtJobRequestAprv(vo);
	}

	/**
	 * 업무의뢰 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtJobRequestAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteCtJobRequestAprv(CtJobRequestAprvVO vo) throws Exception {
		ctJobRequestAprvDAO.deleteCtJobRequestAprv(vo);
	}

	/**
	 * 업무의뢰 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtJobRequestAprvVO
	 * @return 조회한 업무의뢰 결재
	 * @exception Exception
	 */
	@Override
	public CtJobRequestAprvVO selectCtJobRequestAprv(CtJobRequestAprvVO vo) throws Exception {
		CtJobRequestAprvVO resultVO = ctJobRequestAprvDAO.selectCtJobRequestAprv(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 업무의뢰 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 업무의뢰 결재 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectCtJobRequestAprvList(CmmDefaultVO searchVO) throws Exception {
		return ctJobRequestAprvDAO.selectCtJobRequestAprvList(searchVO);
	}

	/**
	 * 업무의뢰 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 업무의뢰 결재 총 갯수
	 * @exception
	 */
	@Override
	public int selectCtJobRequestAprvListTotCnt(CmmDefaultVO searchVO) {
		return ctJobRequestAprvDAO.selectCtJobRequestAprvListTotCnt(searchVO);
	}

}
