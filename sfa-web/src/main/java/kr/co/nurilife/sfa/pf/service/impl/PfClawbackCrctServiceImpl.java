package kr.co.nurilife.sfa.pf.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.pf.service.PfClawbackCrctService;
import kr.co.nurilife.sfa.pf.service.PfClawbackCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PfClawbackCrctServiceImpl.java
 * @Description : 환수 정정 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.09     조은비         최초생성
 * @ 2016.12.07     이정민         CSR-2016-0239 화면 항목 변경
 * @ 2018.12.20     조은비         CSR-2018-0050 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 영업지원시스템 개발팀 (조은비)
 * @since 2015.07.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("pfClawbackCrctService")
public class PfClawbackCrctServiceImpl extends EgovAbstractServiceImpl implements PfClawbackCrctService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PfClawbackCrctServiceImpl.class);

	/** PfClawbackCrctMapper */
	@Resource(name = "pfClawbackCrctMapper")
	private PfClawbackCrctMapper pfClawbackCrctMapper;

	/**
	 * 환수 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PfClawbackCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPfClawbackCrct(PfClawbackCrctVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		pfClawbackCrctMapper.registPfClawbackCrct(vo);
		return vo.getClawbackNo();
	}

	/**
	 * 환수 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PfClawbackCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPfClawbackCrct(PfClawbackCrctVO vo) throws Exception {
		pfClawbackCrctMapper.modifyPfClawbackCrct(vo);
	}

	/**
	 * 환수 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PfClawbackCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePfClawbackCrct(PfClawbackCrctVO vo) throws Exception {
		pfClawbackCrctMapper.removePfClawbackCrct(vo);
	}

	/**
	 * 환수 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfClawbackCrctVO
	 * @return 조회한 환수 정정
	 * @exception Exception
	 */
	@Override
	public PfClawbackCrctVO retrievePfClawbackCrct(PfClawbackCrctVO vo) throws Exception {
		PfClawbackCrctVO resultVO = pfClawbackCrctMapper.retrievePfClawbackCrct(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 환수 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 환수 정정 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePfClawbackCrctList(CmmDefaultVO searchVO) throws Exception {
		return pfClawbackCrctMapper.retrievePfClawbackCrctList(searchVO);
	}

	/**
	 * 환수 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 환수 정정 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePfClawbackCrctListCnt(CmmDefaultVO searchVO) {
		return pfClawbackCrctMapper.retrievePfClawbackCrctListCnt(searchVO);
	}

}
