package kr.co.nurilife.sfa.ac.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ac.service.AcProposalDtlService;
import kr.co.nurilife.sfa.ac.service.AcProposalDtlVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : AcProposalDtlServiceImpl.java
 * @Description : 가입설계 상세 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.05     이정민         최초생성
 * @ 2018.07.17     신미경         CSR-2018-0861 화면 항목 변경
 * @ 2022.08.07     윤태식         CSR-2022-0016 화면 항목 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (이정민)
 * @since 2015.07.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("acProposalDtlService")
public class AcProposalDtlServiceImpl extends EgovAbstractServiceImpl implements AcProposalDtlService {

	private static final Logger LOGGER = LoggerFactory.getLogger(AcProposalDtlServiceImpl.class);

	/** AcProposalDtlMapper */
	@Resource(name = "acProposalDtlMapper")
	private AcProposalDtlMapper acProposalDtlMapper;

	/**
	 * 가입설계 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 AcProposalDtlVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registAcProposalDtl(AcProposalDtlVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		acProposalDtlMapper.registAcProposalDtl(vo);
		return vo.getProposalNo();
	}

	/**
	 * 가입설계 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 AcProposalDtlVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyAcProposalDtl(AcProposalDtlVO vo) throws Exception {
		acProposalDtlMapper.modifyAcProposalDtl(vo);
	}

	/**
	 * 가입설계 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 AcProposalDtlVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeAcProposalDtl(AcProposalDtlVO vo) throws Exception {
		acProposalDtlMapper.removeAcProposalDtl(vo);
	}

	/**
	 * 가입설계 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcProposalDtlVO
	 * @return 조회한 가입설계 상세
	 * @exception Exception
	 */
	@Override
	public AcProposalDtlVO retrieveAcProposalDtl(AcProposalDtlVO vo) throws Exception {
		AcProposalDtlVO resultVO = acProposalDtlMapper.retrieveAcProposalDtl(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 가입설계 상세 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가입설계 상세 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveAcProposalDtlList(CmmDefaultVO searchVO) throws Exception {
		return acProposalDtlMapper.retrieveAcProposalDtlList(searchVO);
	}

	/**
	 * 가입설계 상세 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가입설계 상세 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveAcProposalDtlListCnt(CmmDefaultVO searchVO) {
		return acProposalDtlMapper.retrieveAcProposalDtlListCnt(searchVO);
	}

}
