package kr.co.nurilife.nbs.pa.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.pa.service.PaDividendService;
import kr.co.nurilife.nbs.pa.service.PaDividendVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PaDividendServiceImpl.java
 * @Description : 배당 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.26     강민호         최초생성
 * @ 2023.03.04     조은비         CSR-2023-0395 화면 항목 변경
 * @ 2024.11.05     김성훈         CSR-2024-0460 조회조건 추가
 *
 * @author 누리생명 신계약시스템 구축 TF (강민호)
 * @since 2016.05.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("paDividendService")
public class PaDividendServiceImpl extends EgovAbstractServiceImpl implements PaDividendService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PaDividendServiceImpl.class);

	/** PaDividendMapper */
	@Resource(name = "paDividendMapper")
	private PaDividendMapper paDividendMapper;

	/**
	 * 배당을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PaDividendVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPaDividend(PaDividendVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		paDividendMapper.registPaDividend(vo);
		return vo.getContNo();
	}

	/**
	 * 배당을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PaDividendVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPaDividend(PaDividendVO vo) throws Exception {
		paDividendMapper.modifyPaDividend(vo);
	}

	/**
	 * 배당을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PaDividendVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePaDividend(PaDividendVO vo) throws Exception {
		paDividendMapper.removePaDividend(vo);
	}

	/**
	 * 배당을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PaDividendVO
	 * @return 조회한 배당
	 * @exception Exception
	 */
	@Override
	public PaDividendVO retrievePaDividend(PaDividendVO vo) throws Exception {
		PaDividendVO resultVO = paDividendMapper.retrievePaDividend(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 배당 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 배당 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePaDividendList(CmmDefaultVO searchVO) throws Exception {
		return paDividendMapper.retrievePaDividendList(searchVO);
	}

	/**
	 * 배당 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 배당 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePaDividendListCnt(CmmDefaultVO searchVO) {
		return paDividendMapper.retrievePaDividendListCnt(searchVO);
	}

}
