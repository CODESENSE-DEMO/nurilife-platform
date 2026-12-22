package kr.co.nurilife.dws.ft.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.ft.service.FtFactPremiumDaySumService;
import kr.co.nurilife.dws.ft.service.FtFactPremiumDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : FtFactPremiumDaySumServiceImpl.java
 * @Description : 수입보험료팩트 일집계 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.26     황보람         최초생성
 * @ 2021.11.22     오지은         CSR-2021-0006 운영 오류 수정
 * @ 2024.02.21     윤태식         CSR-2024-0559 금감원 지적사항 반영
 * @ 2024.03.22     권혁진         CSR-2024-0844 신규 상품 대응
 *
 * @author 누리생명 정보계시스템 개발팀 (황보람)
 * @since 2017.01.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ftFactPremiumDaySumService")
public class FtFactPremiumDaySumServiceImpl extends EgovAbstractServiceImpl implements FtFactPremiumDaySumService {

	private static final Logger LOGGER = LoggerFactory.getLogger(FtFactPremiumDaySumServiceImpl.class);

	/** FtFactPremiumDaySumMapper */
	@Resource(name = "ftFactPremiumDaySumMapper")
	private FtFactPremiumDaySumMapper ftFactPremiumDaySumMapper;

	/**
	 * 수입보험료팩트 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FtFactPremiumDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registFtFactPremiumDaySum(FtFactPremiumDaySumVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ftFactPremiumDaySumMapper.registFtFactPremiumDaySum(vo);
		return vo.getSumDt();
	}

	/**
	 * 수입보험료팩트 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FtFactPremiumDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyFtFactPremiumDaySum(FtFactPremiumDaySumVO vo) throws Exception {
		ftFactPremiumDaySumMapper.modifyFtFactPremiumDaySum(vo);
	}

	/**
	 * 수입보험료팩트 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FtFactPremiumDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeFtFactPremiumDaySum(FtFactPremiumDaySumVO vo) throws Exception {
		ftFactPremiumDaySumMapper.removeFtFactPremiumDaySum(vo);
	}

	/**
	 * 수입보험료팩트 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactPremiumDaySumVO
	 * @return 조회한 수입보험료팩트 일집계
	 * @exception Exception
	 */
	@Override
	public FtFactPremiumDaySumVO retrieveFtFactPremiumDaySum(FtFactPremiumDaySumVO vo) throws Exception {
		FtFactPremiumDaySumVO resultVO = ftFactPremiumDaySumMapper.retrieveFtFactPremiumDaySum(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 수입보험료팩트 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수입보험료팩트 일집계 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveFtFactPremiumDaySumList(CmmDefaultVO searchVO) throws Exception {
		return ftFactPremiumDaySumMapper.retrieveFtFactPremiumDaySumList(searchVO);
	}

	/**
	 * 수입보험료팩트 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수입보험료팩트 일집계 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveFtFactPremiumDaySumListCnt(CmmDefaultVO searchVO) {
		return ftFactPremiumDaySumMapper.retrieveFtFactPremiumDaySumListCnt(searchVO);
	}

}
