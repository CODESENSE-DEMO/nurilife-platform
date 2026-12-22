package kr.co.nurilife.fis.ar.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.ar.service.ArReceivableReconService;
import kr.co.nurilife.fis.ar.service.ArReceivableReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : ArReceivableReconServiceImpl.java
 * @Description : 미수채권 대사 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.20     서준호         최초생성
 * @ 2017.08.17     황보람         CSR-2017-0581 차세대 전환 대응
 *
 * @author 누리생명 회계·결산시스템 개발팀 (서준호)
 * @since 2012.04.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("arReceivableReconService")
public class ArReceivableReconServiceImpl extends EgovAbstractServiceImpl implements ArReceivableReconService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ArReceivableReconServiceImpl.class);

	/** ArReceivableReconDAO */
	@Resource(name = "arReceivableReconDAO")
	private ArReceivableReconDAO arReceivableReconDAO;

	/**
	 * 미수채권 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ArReceivableReconVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertArReceivableRecon(ArReceivableReconVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		arReceivableReconDAO.insertArReceivableRecon(vo);
		return vo.getReconDt();
	}

	/**
	 * 미수채권 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ArReceivableReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateArReceivableRecon(ArReceivableReconVO vo) throws Exception {
		arReceivableReconDAO.updateArReceivableRecon(vo);
	}

	/**
	 * 미수채권 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ArReceivableReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteArReceivableRecon(ArReceivableReconVO vo) throws Exception {
		arReceivableReconDAO.deleteArReceivableRecon(vo);
	}

	/**
	 * 미수채권 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ArReceivableReconVO
	 * @return 조회한 미수채권 대사
	 * @exception Exception
	 */
	@Override
	public ArReceivableReconVO selectArReceivableRecon(ArReceivableReconVO vo) throws Exception {
		ArReceivableReconVO resultVO = arReceivableReconDAO.selectArReceivableRecon(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 미수채권 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미수채권 대사 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectArReceivableReconList(CmmDefaultVO searchVO) throws Exception {
		return arReceivableReconDAO.selectArReceivableReconList(searchVO);
	}

	/**
	 * 미수채권 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미수채권 대사 총 갯수
	 * @exception
	 */
	@Override
	public int selectArReceivableReconListTotCnt(CmmDefaultVO searchVO) {
		return arReceivableReconDAO.selectArReceivableReconListTotCnt(searchVO);
	}

}
