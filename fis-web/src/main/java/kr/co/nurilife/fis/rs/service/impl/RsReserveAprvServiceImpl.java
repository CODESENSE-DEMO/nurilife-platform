package kr.co.nurilife.fis.rs.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.rs.service.RsReserveAprvService;
import kr.co.nurilife.fis.rs.service.RsReserveAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RsReserveAprvServiceImpl.java
 * @Description : 책임준비금 결재 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.08     황보람         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (황보람)
 * @since 2012.04.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rsReserveAprvService")
public class RsReserveAprvServiceImpl extends EgovAbstractServiceImpl implements RsReserveAprvService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RsReserveAprvServiceImpl.class);

	/** RsReserveAprvDAO */
	@Resource(name = "rsReserveAprvDAO")
	private RsReserveAprvDAO rsReserveAprvDAO;

	/**
	 * 책임준비금 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RsReserveAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertRsReserveAprv(RsReserveAprvVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rsReserveAprvDAO.insertRsReserveAprv(vo);
		return vo.getReserveNo();
	}

	/**
	 * 책임준비금 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RsReserveAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateRsReserveAprv(RsReserveAprvVO vo) throws Exception {
		rsReserveAprvDAO.updateRsReserveAprv(vo);
	}

	/**
	 * 책임준비금 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RsReserveAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteRsReserveAprv(RsReserveAprvVO vo) throws Exception {
		rsReserveAprvDAO.deleteRsReserveAprv(vo);
	}

	/**
	 * 책임준비금 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsReserveAprvVO
	 * @return 조회한 책임준비금 결재
	 * @exception Exception
	 */
	@Override
	public RsReserveAprvVO selectRsReserveAprv(RsReserveAprvVO vo) throws Exception {
		RsReserveAprvVO resultVO = rsReserveAprvDAO.selectRsReserveAprv(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 책임준비금 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 책임준비금 결재 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectRsReserveAprvList(CmmDefaultVO searchVO) throws Exception {
		return rsReserveAprvDAO.selectRsReserveAprvList(searchVO);
	}

	/**
	 * 책임준비금 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 책임준비금 결재 총 갯수
	 * @exception
	 */
	@Override
	public int selectRsReserveAprvListTotCnt(CmmDefaultVO searchVO) {
		return rsReserveAprvDAO.selectRsReserveAprvListTotCnt(searchVO);
	}

}
