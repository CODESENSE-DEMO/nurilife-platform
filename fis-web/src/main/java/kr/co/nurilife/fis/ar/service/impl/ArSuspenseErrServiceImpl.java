package kr.co.nurilife.fis.ar.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.ar.service.ArSuspenseErrService;
import kr.co.nurilife.fis.ar.service.ArSuspenseErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : ArSuspenseErrServiceImpl.java
 * @Description : 가수금 오류 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.08     김성훈         최초생성
 * @ 2020.02.18     신미경         CSR-2020-0849 조회조건 추가
 * @ 2021.08.05     윤태식         CSR-2021-0769 개인정보 마스킹 적용
 * @ 2023.03.12     한승우         CSR-2023-0238 검색조건 기본값 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (김성훈)
 * @since 2012.04.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("arSuspenseErrService")
public class ArSuspenseErrServiceImpl extends EgovAbstractServiceImpl implements ArSuspenseErrService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ArSuspenseErrServiceImpl.class);

	/** ArSuspenseErrDAO */
	@Resource(name = "arSuspenseErrDAO")
	private ArSuspenseErrDAO arSuspenseErrDAO;

	/**
	 * 가수금 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ArSuspenseErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertArSuspenseErr(ArSuspenseErrVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		arSuspenseErrDAO.insertArSuspenseErr(vo);
		return vo.getSuspNo();
	}

	/**
	 * 가수금 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ArSuspenseErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateArSuspenseErr(ArSuspenseErrVO vo) throws Exception {
		arSuspenseErrDAO.updateArSuspenseErr(vo);
	}

	/**
	 * 가수금 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ArSuspenseErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteArSuspenseErr(ArSuspenseErrVO vo) throws Exception {
		arSuspenseErrDAO.deleteArSuspenseErr(vo);
	}

	/**
	 * 가수금 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ArSuspenseErrVO
	 * @return 조회한 가수금 오류
	 * @exception Exception
	 */
	@Override
	public ArSuspenseErrVO selectArSuspenseErr(ArSuspenseErrVO vo) throws Exception {
		ArSuspenseErrVO resultVO = arSuspenseErrDAO.selectArSuspenseErr(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 가수금 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가수금 오류 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectArSuspenseErrList(CmmDefaultVO searchVO) throws Exception {
		return arSuspenseErrDAO.selectArSuspenseErrList(searchVO);
	}

	/**
	 * 가수금 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가수금 오류 총 갯수
	 * @exception
	 */
	@Override
	public int selectArSuspenseErrListTotCnt(CmmDefaultVO searchVO) {
		return arSuspenseErrDAO.selectArSuspenseErrListTotCnt(searchVO);
	}

}
