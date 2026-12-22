package kr.co.nurilife.dws.ft.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.ft.service.FtFactAgentDaySumService;
import kr.co.nurilife.dws.ft.service.FtFactAgentDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : FtFactAgentDaySumServiceImpl.java
 * @Description : 설계사실적팩트 일집계 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.15     조은비         최초생성
 * @ 2021.07.10     오지은         CSR-2021-0194 운영 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (조은비)
 * @since 2017.01.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ftFactAgentDaySumService")
public class FtFactAgentDaySumServiceImpl extends EgovAbstractServiceImpl implements FtFactAgentDaySumService {

	private static final Logger LOGGER = LoggerFactory.getLogger(FtFactAgentDaySumServiceImpl.class);

	/** FtFactAgentDaySumMapper */
	@Resource(name = "ftFactAgentDaySumMapper")
	private FtFactAgentDaySumMapper ftFactAgentDaySumMapper;

	/**
	 * 설계사실적팩트 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FtFactAgentDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registFtFactAgentDaySum(FtFactAgentDaySumVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		ftFactAgentDaySumMapper.registFtFactAgentDaySum(vo);
		return vo.getSumDt();
	}

	/**
	 * 설계사실적팩트 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FtFactAgentDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyFtFactAgentDaySum(FtFactAgentDaySumVO vo) throws Exception {
		ftFactAgentDaySumMapper.modifyFtFactAgentDaySum(vo);
	}

	/**
	 * 설계사실적팩트 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FtFactAgentDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeFtFactAgentDaySum(FtFactAgentDaySumVO vo) throws Exception {
		ftFactAgentDaySumMapper.removeFtFactAgentDaySum(vo);
	}

	/**
	 * 설계사실적팩트 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactAgentDaySumVO
	 * @return 조회한 설계사실적팩트 일집계
	 * @exception Exception
	 */
	@Override
	public FtFactAgentDaySumVO retrieveFtFactAgentDaySum(FtFactAgentDaySumVO vo) throws Exception {
		FtFactAgentDaySumVO resultVO = ftFactAgentDaySumMapper.retrieveFtFactAgentDaySum(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 설계사실적팩트 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 설계사실적팩트 일집계 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveFtFactAgentDaySumList(CmmDefaultVO searchVO) throws Exception {
		return ftFactAgentDaySumMapper.retrieveFtFactAgentDaySumList(searchVO);
	}

	/**
	 * 설계사실적팩트 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 설계사실적팩트 일집계 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveFtFactAgentDaySumListCnt(CmmDefaultVO searchVO) {
		return ftFactAgentDaySumMapper.retrieveFtFactAgentDaySumListCnt(searchVO);
	}

}
