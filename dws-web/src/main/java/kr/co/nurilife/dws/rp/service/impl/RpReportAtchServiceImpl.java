package kr.co.nurilife.dws.rp.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.rp.service.RpReportAtchService;
import kr.co.nurilife.dws.rp.service.RpReportAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RpReportAtchServiceImpl.java
 * @Description : 정형보고서 첨부 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.22     최동욱         최초생성
 * @ 2019.02.23     이정민         CSR-2019-0434 개인정보 마스킹 적용
 * @ 2021.03.04     김성훈         CSR-2021-0774 정렬순서 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (최동욱)
 * @since 2017.01.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rpReportAtchService")
public class RpReportAtchServiceImpl extends EgovAbstractServiceImpl implements RpReportAtchService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RpReportAtchServiceImpl.class);

	/** RpReportAtchMapper */
	@Resource(name = "rpReportAtchMapper")
	private RpReportAtchMapper rpReportAtchMapper;

	/**
	 * 정형보고서 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RpReportAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRpReportAtch(RpReportAtchVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rpReportAtchMapper.registRpReportAtch(vo);
		return vo.getReportNo();
	}

	/**
	 * 정형보고서 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RpReportAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRpReportAtch(RpReportAtchVO vo) throws Exception {
		rpReportAtchMapper.modifyRpReportAtch(vo);
	}

	/**
	 * 정형보고서 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RpReportAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRpReportAtch(RpReportAtchVO vo) throws Exception {
		rpReportAtchMapper.removeRpReportAtch(vo);
	}

	/**
	 * 정형보고서 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RpReportAtchVO
	 * @return 조회한 정형보고서 첨부
	 * @exception Exception
	 */
	@Override
	public RpReportAtchVO retrieveRpReportAtch(RpReportAtchVO vo) throws Exception {
		RpReportAtchVO resultVO = rpReportAtchMapper.retrieveRpReportAtch(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 정형보고서 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 정형보고서 첨부 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRpReportAtchList(CmmDefaultVO searchVO) throws Exception {
		return rpReportAtchMapper.retrieveRpReportAtchList(searchVO);
	}

	/**
	 * 정형보고서 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 정형보고서 첨부 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRpReportAtchListCnt(CmmDefaultVO searchVO) {
		return rpReportAtchMapper.retrieveRpReportAtchListCnt(searchVO);
	}

}
