package kr.co.nurilife.fis.ar.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.ar.service.ArReceivableCrctService;
import kr.co.nurilife.fis.ar.service.ArReceivableCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : ArReceivableCrctServiceImpl.java
 * @Description : 미수채권 정정 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.22     윤태식         최초생성
 * @ 2020.05.07     조은비         CSR-2020-0500 검색조건 기본값 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (윤태식)
 * @since 2012.04.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("arReceivableCrctService")
public class ArReceivableCrctServiceImpl extends EgovAbstractServiceImpl implements ArReceivableCrctService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ArReceivableCrctServiceImpl.class);

	/** ArReceivableCrctDAO */
	@Resource(name = "arReceivableCrctDAO")
	private ArReceivableCrctDAO arReceivableCrctDAO;

	/**
	 * 미수채권 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ArReceivableCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertArReceivableCrct(ArReceivableCrctVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		arReceivableCrctDAO.insertArReceivableCrct(vo);
		return vo.getRecvNo();
	}

	/**
	 * 미수채권 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ArReceivableCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateArReceivableCrct(ArReceivableCrctVO vo) throws Exception {
		arReceivableCrctDAO.updateArReceivableCrct(vo);
	}

	/**
	 * 미수채권 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ArReceivableCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteArReceivableCrct(ArReceivableCrctVO vo) throws Exception {
		arReceivableCrctDAO.deleteArReceivableCrct(vo);
	}

	/**
	 * 미수채권 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ArReceivableCrctVO
	 * @return 조회한 미수채권 정정
	 * @exception Exception
	 */
	@Override
	public ArReceivableCrctVO selectArReceivableCrct(ArReceivableCrctVO vo) throws Exception {
		ArReceivableCrctVO resultVO = arReceivableCrctDAO.selectArReceivableCrct(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 미수채권 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미수채권 정정 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectArReceivableCrctList(CmmDefaultVO searchVO) throws Exception {
		return arReceivableCrctDAO.selectArReceivableCrctList(searchVO);
	}

	/**
	 * 미수채권 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미수채권 정정 총 갯수
	 * @exception
	 */
	@Override
	public int selectArReceivableCrctListTotCnt(CmmDefaultVO searchVO) {
		return arReceivableCrctDAO.selectArReceivableCrctListTotCnt(searchVO);
	}

}
