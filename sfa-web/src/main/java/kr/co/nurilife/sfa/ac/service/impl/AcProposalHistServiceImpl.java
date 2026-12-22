package kr.co.nurilife.sfa.ac.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ac.service.AcProposalHistService;
import kr.co.nurilife.sfa.ac.service.AcProposalHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : AcProposalHistServiceImpl.java
 * @Description : 가입설계 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.23     윤태식         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (윤태식)
 * @since 2015.07.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("acProposalHistService")
public class AcProposalHistServiceImpl extends EgovAbstractServiceImpl implements AcProposalHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(AcProposalHistServiceImpl.class);

	/** AcProposalHistMapper */
	@Resource(name = "acProposalHistMapper")
	private AcProposalHistMapper acProposalHistMapper;

	/**
	 * 가입설계 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 AcProposalHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registAcProposalHist(AcProposalHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		acProposalHistMapper.registAcProposalHist(vo);
		return vo.getProposalNo();
	}

	/**
	 * 가입설계 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 AcProposalHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyAcProposalHist(AcProposalHistVO vo) throws Exception {
		acProposalHistMapper.modifyAcProposalHist(vo);
	}

	/**
	 * 가입설계 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 AcProposalHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeAcProposalHist(AcProposalHistVO vo) throws Exception {
		acProposalHistMapper.removeAcProposalHist(vo);
	}

	/**
	 * 가입설계 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcProposalHistVO
	 * @return 조회한 가입설계 변경이력
	 * @exception Exception
	 */
	@Override
	public AcProposalHistVO retrieveAcProposalHist(AcProposalHistVO vo) throws Exception {
		AcProposalHistVO resultVO = acProposalHistMapper.retrieveAcProposalHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 가입설계 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가입설계 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveAcProposalHistList(CmmDefaultVO searchVO) throws Exception {
		return acProposalHistMapper.retrieveAcProposalHistList(searchVO);
	}

	/**
	 * 가입설계 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가입설계 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveAcProposalHistListCnt(CmmDefaultVO searchVO) {
		return acProposalHistMapper.retrieveAcProposalHistListCnt(searchVO);
	}

}
