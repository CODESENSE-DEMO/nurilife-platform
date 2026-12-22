package kr.co.nurilife.dws.ft.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.ft.service.FtFactContractDaySumService;
import kr.co.nurilife.dws.ft.service.FtFactContractDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : FtFactContractDaySumServiceImpl.java
 * @Description : 계약팩트 일집계 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.13     이정민         최초생성
 * @ 2018.10.23     오지은         CSR-2018-0243 예외처리 보완
 * @ 2021.02.16     권혁진         CSR-2021-0101 조회조건 추가
 * @ 2023.10.02     오지은         CSR-2023-0826 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 정보계시스템 개발팀 (이정민)
 * @since 2017.01.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ftFactContractDaySumService")
public class FtFactContractDaySumServiceImpl extends EgovAbstractServiceImpl implements FtFactContractDaySumService {

	private static final Logger LOGGER = LoggerFactory.getLogger(FtFactContractDaySumServiceImpl.class);

	/** FtFactContractDaySumMapper */
	@Resource(name = "ftFactContractDaySumMapper")
	private FtFactContractDaySumMapper ftFactContractDaySumMapper;

	/**
	 * 계약팩트 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FtFactContractDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registFtFactContractDaySum(FtFactContractDaySumVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ftFactContractDaySumMapper.registFtFactContractDaySum(vo);
		return vo.getSumDt();
	}

	/**
	 * 계약팩트 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FtFactContractDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyFtFactContractDaySum(FtFactContractDaySumVO vo) throws Exception {
		ftFactContractDaySumMapper.modifyFtFactContractDaySum(vo);
	}

	/**
	 * 계약팩트 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FtFactContractDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeFtFactContractDaySum(FtFactContractDaySumVO vo) throws Exception {
		ftFactContractDaySumMapper.removeFtFactContractDaySum(vo);
	}

	/**
	 * 계약팩트 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactContractDaySumVO
	 * @return 조회한 계약팩트 일집계
	 * @exception Exception
	 */
	@Override
	public FtFactContractDaySumVO retrieveFtFactContractDaySum(FtFactContractDaySumVO vo) throws Exception {
		FtFactContractDaySumVO resultVO = ftFactContractDaySumMapper.retrieveFtFactContractDaySum(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 계약팩트 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약팩트 일집계 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveFtFactContractDaySumList(CmmDefaultVO searchVO) throws Exception {
		return ftFactContractDaySumMapper.retrieveFtFactContractDaySumList(searchVO);
	}

	/**
	 * 계약팩트 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약팩트 일집계 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveFtFactContractDaySumListCnt(CmmDefaultVO searchVO) {
		return ftFactContractDaySumMapper.retrieveFtFactContractDaySumListCnt(searchVO);
	}

}
