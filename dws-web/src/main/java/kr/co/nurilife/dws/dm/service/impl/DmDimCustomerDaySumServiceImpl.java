package kr.co.nurilife.dws.dm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.dm.service.DmDimCustomerDaySumService;
import kr.co.nurilife.dws.dm.service.DmDimCustomerDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : DmDimCustomerDaySumServiceImpl.java
 * @Description : 고객차원 일집계 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.01     김성훈         최초생성
 * @ 2021.04.18     최동욱         CSR-2021-0409 운영 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (김성훈)
 * @since 2017.01.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("dmDimCustomerDaySumService")
public class DmDimCustomerDaySumServiceImpl extends EgovAbstractServiceImpl implements DmDimCustomerDaySumService {

	private static final Logger LOGGER = LoggerFactory.getLogger(DmDimCustomerDaySumServiceImpl.class);

	/** DmDimCustomerDaySumMapper */
	@Resource(name = "dmDimCustomerDaySumMapper")
	private DmDimCustomerDaySumMapper dmDimCustomerDaySumMapper;

	/**
	 * 고객차원 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 DmDimCustomerDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registDmDimCustomerDaySum(DmDimCustomerDaySumVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		dmDimCustomerDaySumMapper.registDmDimCustomerDaySum(vo);
		return vo.getSumDt();
	}

	/**
	 * 고객차원 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 DmDimCustomerDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyDmDimCustomerDaySum(DmDimCustomerDaySumVO vo) throws Exception {
		dmDimCustomerDaySumMapper.modifyDmDimCustomerDaySum(vo);
	}

	/**
	 * 고객차원 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 DmDimCustomerDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeDmDimCustomerDaySum(DmDimCustomerDaySumVO vo) throws Exception {
		dmDimCustomerDaySumMapper.removeDmDimCustomerDaySum(vo);
	}

	/**
	 * 고객차원 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DmDimCustomerDaySumVO
	 * @return 조회한 고객차원 일집계
	 * @exception Exception
	 */
	@Override
	public DmDimCustomerDaySumVO retrieveDmDimCustomerDaySum(DmDimCustomerDaySumVO vo) throws Exception {
		DmDimCustomerDaySumVO resultVO = dmDimCustomerDaySumMapper.retrieveDmDimCustomerDaySum(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 고객차원 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객차원 일집계 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveDmDimCustomerDaySumList(CmmDefaultVO searchVO) throws Exception {
		return dmDimCustomerDaySumMapper.retrieveDmDimCustomerDaySumList(searchVO);
	}

	/**
	 * 고객차원 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객차원 일집계 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveDmDimCustomerDaySumListCnt(CmmDefaultVO searchVO) {
		return dmDimCustomerDaySumMapper.retrieveDmDimCustomerDaySumListCnt(searchVO);
	}

}
