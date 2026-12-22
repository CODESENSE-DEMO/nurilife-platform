package kr.co.nurilife.sfa.pf.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.pf.service.PfClawbackReconService;
import kr.co.nurilife.sfa.pf.service.PfClawbackReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PfClawbackReconServiceImpl.java
 * @Description : 환수 대사 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.02     박지영         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (박지영)
 * @since 2015.07.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("pfClawbackReconService")
public class PfClawbackReconServiceImpl extends EgovAbstractServiceImpl implements PfClawbackReconService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PfClawbackReconServiceImpl.class);

	/** PfClawbackReconMapper */
	@Resource(name = "pfClawbackReconMapper")
	private PfClawbackReconMapper pfClawbackReconMapper;

	/**
	 * 환수 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PfClawbackReconVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPfClawbackRecon(PfClawbackReconVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		pfClawbackReconMapper.registPfClawbackRecon(vo);
		return vo.getReconDt();
	}

	/**
	 * 환수 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PfClawbackReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPfClawbackRecon(PfClawbackReconVO vo) throws Exception {
		pfClawbackReconMapper.modifyPfClawbackRecon(vo);
	}

	/**
	 * 환수 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PfClawbackReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePfClawbackRecon(PfClawbackReconVO vo) throws Exception {
		pfClawbackReconMapper.removePfClawbackRecon(vo);
	}

	/**
	 * 환수 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfClawbackReconVO
	 * @return 조회한 환수 대사
	 * @exception Exception
	 */
	@Override
	public PfClawbackReconVO retrievePfClawbackRecon(PfClawbackReconVO vo) throws Exception {
		PfClawbackReconVO resultVO = pfClawbackReconMapper.retrievePfClawbackRecon(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 환수 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 환수 대사 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePfClawbackReconList(CmmDefaultVO searchVO) throws Exception {
		return pfClawbackReconMapper.retrievePfClawbackReconList(searchVO);
	}

	/**
	 * 환수 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 환수 대사 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePfClawbackReconListCnt(CmmDefaultVO searchVO) {
		return pfClawbackReconMapper.retrievePfClawbackReconListCnt(searchVO);
	}

}
