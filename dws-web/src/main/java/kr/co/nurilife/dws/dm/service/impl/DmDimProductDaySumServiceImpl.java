package kr.co.nurilife.dws.dm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.dm.service.DmDimProductDaySumService;
import kr.co.nurilife.dws.dm.service.DmDimProductDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : DmDimProductDaySumServiceImpl.java
 * @Description : 상품차원 일집계 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.18     황보람         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (황보람)
 * @since 2017.01.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("dmDimProductDaySumService")
public class DmDimProductDaySumServiceImpl extends EgovAbstractServiceImpl implements DmDimProductDaySumService {

	private static final Logger LOGGER = LoggerFactory.getLogger(DmDimProductDaySumServiceImpl.class);

	/** DmDimProductDaySumMapper */
	@Resource(name = "dmDimProductDaySumMapper")
	private DmDimProductDaySumMapper dmDimProductDaySumMapper;

	/**
	 * 상품차원 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 DmDimProductDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registDmDimProductDaySum(DmDimProductDaySumVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		dmDimProductDaySumMapper.registDmDimProductDaySum(vo);
		return vo.getSumDt();
	}

	/**
	 * 상품차원 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 DmDimProductDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyDmDimProductDaySum(DmDimProductDaySumVO vo) throws Exception {
		dmDimProductDaySumMapper.modifyDmDimProductDaySum(vo);
	}

	/**
	 * 상품차원 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 DmDimProductDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeDmDimProductDaySum(DmDimProductDaySumVO vo) throws Exception {
		dmDimProductDaySumMapper.removeDmDimProductDaySum(vo);
	}

	/**
	 * 상품차원 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DmDimProductDaySumVO
	 * @return 조회한 상품차원 일집계
	 * @exception Exception
	 */
	@Override
	public DmDimProductDaySumVO retrieveDmDimProductDaySum(DmDimProductDaySumVO vo) throws Exception {
		DmDimProductDaySumVO resultVO = dmDimProductDaySumMapper.retrieveDmDimProductDaySum(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 상품차원 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상품차원 일집계 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveDmDimProductDaySumList(CmmDefaultVO searchVO) throws Exception {
		return dmDimProductDaySumMapper.retrieveDmDimProductDaySumList(searchVO);
	}

	/**
	 * 상품차원 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상품차원 일집계 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveDmDimProductDaySumListCnt(CmmDefaultVO searchVO) {
		return dmDimProductDaySumMapper.retrieveDmDimProductDaySumListCnt(searchVO);
	}

}
