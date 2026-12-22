package kr.co.nurilife.dws.ft.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.ft.service.FtFactClaimDaySumService;
import kr.co.nurilife.dws.ft.service.FtFactClaimDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : FtFactClaimDaySumServiceImpl.java
 * @Description : 보험금팩트 일집계 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.06     이정민         최초생성
 * @ 2020.02.21     한승우         CSR-2020-0600 운영 오류 수정
 * @ 2022.02.12     한승우         CSR-2022-0276 예외처리 보완
 * @ 2022.08.23     강민호         CSR-2022-0752 화면 항목 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (이정민)
 * @since 2017.01.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ftFactClaimDaySumService")
public class FtFactClaimDaySumServiceImpl extends EgovAbstractServiceImpl implements FtFactClaimDaySumService {

	private static final Logger LOGGER = LoggerFactory.getLogger(FtFactClaimDaySumServiceImpl.class);

	/** FtFactClaimDaySumMapper */
	@Resource(name = "ftFactClaimDaySumMapper")
	private FtFactClaimDaySumMapper ftFactClaimDaySumMapper;

	/**
	 * 보험금팩트 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FtFactClaimDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registFtFactClaimDaySum(FtFactClaimDaySumVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ftFactClaimDaySumMapper.registFtFactClaimDaySum(vo);
		return vo.getSumDt();
	}

	/**
	 * 보험금팩트 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FtFactClaimDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyFtFactClaimDaySum(FtFactClaimDaySumVO vo) throws Exception {
		ftFactClaimDaySumMapper.modifyFtFactClaimDaySum(vo);
	}

	/**
	 * 보험금팩트 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FtFactClaimDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeFtFactClaimDaySum(FtFactClaimDaySumVO vo) throws Exception {
		ftFactClaimDaySumMapper.removeFtFactClaimDaySum(vo);
	}

	/**
	 * 보험금팩트 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactClaimDaySumVO
	 * @return 조회한 보험금팩트 일집계
	 * @exception Exception
	 */
	@Override
	public FtFactClaimDaySumVO retrieveFtFactClaimDaySum(FtFactClaimDaySumVO vo) throws Exception {
		FtFactClaimDaySumVO resultVO = ftFactClaimDaySumMapper.retrieveFtFactClaimDaySum(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 보험금팩트 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험금팩트 일집계 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveFtFactClaimDaySumList(CmmDefaultVO searchVO) throws Exception {
		return ftFactClaimDaySumMapper.retrieveFtFactClaimDaySumList(searchVO);
	}

	/**
	 * 보험금팩트 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험금팩트 일집계 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveFtFactClaimDaySumListCnt(CmmDefaultVO searchVO) {
		return ftFactClaimDaySumMapper.retrieveFtFactClaimDaySumListCnt(searchVO);
	}

}
