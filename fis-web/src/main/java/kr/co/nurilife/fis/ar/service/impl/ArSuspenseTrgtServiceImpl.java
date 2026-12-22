package kr.co.nurilife.fis.ar.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.ar.service.ArSuspenseTrgtService;
import kr.co.nurilife.fis.ar.service.ArSuspenseTrgtVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : ArSuspenseTrgtServiceImpl.java
 * @Description : 가수금 처리대상 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.09     윤태식         최초생성
 * @ 2021.05.04     윤태식         CSR-2021-0704 상품 개정 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (윤태식)
 * @since 2012.04.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("arSuspenseTrgtService")
public class ArSuspenseTrgtServiceImpl extends EgovAbstractServiceImpl implements ArSuspenseTrgtService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ArSuspenseTrgtServiceImpl.class);

	/** ArSuspenseTrgtDAO */
	@Resource(name = "arSuspenseTrgtDAO")
	private ArSuspenseTrgtDAO arSuspenseTrgtDAO;

	/**
	 * 가수금 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ArSuspenseTrgtVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertArSuspenseTrgt(ArSuspenseTrgtVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		arSuspenseTrgtDAO.insertArSuspenseTrgt(vo);
		return vo.getExtrDt();
	}

	/**
	 * 가수금 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ArSuspenseTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateArSuspenseTrgt(ArSuspenseTrgtVO vo) throws Exception {
		arSuspenseTrgtDAO.updateArSuspenseTrgt(vo);
	}

	/**
	 * 가수금 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ArSuspenseTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteArSuspenseTrgt(ArSuspenseTrgtVO vo) throws Exception {
		arSuspenseTrgtDAO.deleteArSuspenseTrgt(vo);
	}

	/**
	 * 가수금 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ArSuspenseTrgtVO
	 * @return 조회한 가수금 처리대상
	 * @exception Exception
	 */
	@Override
	public ArSuspenseTrgtVO selectArSuspenseTrgt(ArSuspenseTrgtVO vo) throws Exception {
		ArSuspenseTrgtVO resultVO = arSuspenseTrgtDAO.selectArSuspenseTrgt(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 가수금 처리대상 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가수금 처리대상 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectArSuspenseTrgtList(CmmDefaultVO searchVO) throws Exception {
		return arSuspenseTrgtDAO.selectArSuspenseTrgtList(searchVO);
	}

	/**
	 * 가수금 처리대상 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가수금 처리대상 총 갯수
	 * @exception
	 */
	@Override
	public int selectArSuspenseTrgtListTotCnt(CmmDefaultVO searchVO) {
		return arSuspenseTrgtDAO.selectArSuspenseTrgtListTotCnt(searchVO);
	}

}
