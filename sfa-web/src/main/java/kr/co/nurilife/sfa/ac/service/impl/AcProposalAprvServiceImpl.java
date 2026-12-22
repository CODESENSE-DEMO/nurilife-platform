package kr.co.nurilife.sfa.ac.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ac.service.AcProposalAprvService;
import kr.co.nurilife.sfa.ac.service.AcProposalAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : AcProposalAprvServiceImpl.java
 * @Description : 가입설계 결재 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.01     오지은         최초생성
 * @ 2018.09.09     권혁진         CSR-2018-0302 신규 상품 대응
 * @ 2020.06.13     황보람         CSR-2020-0014 예외처리 보완
 * @ 2022.01.03     강민호         CSR-2022-0777 컬럼 추가에 따른 수정
 * @ 2022.06.26     신미경         CSR-2022-0188 신규 상품 대응
 *
 * @author 누리생명 영업지원시스템 개발팀 (오지은)
 * @since 2015.07.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("acProposalAprvService")
public class AcProposalAprvServiceImpl extends EgovAbstractServiceImpl implements AcProposalAprvService {

	private static final Logger LOGGER = LoggerFactory.getLogger(AcProposalAprvServiceImpl.class);

	/** AcProposalAprvMapper */
	@Resource(name = "acProposalAprvMapper")
	private AcProposalAprvMapper acProposalAprvMapper;

	/**
	 * 가입설계 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 AcProposalAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registAcProposalAprv(AcProposalAprvVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		acProposalAprvMapper.registAcProposalAprv(vo);
		return vo.getProposalNo();
	}

	/**
	 * 가입설계 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 AcProposalAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyAcProposalAprv(AcProposalAprvVO vo) throws Exception {
		acProposalAprvMapper.modifyAcProposalAprv(vo);
	}

	/**
	 * 가입설계 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 AcProposalAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeAcProposalAprv(AcProposalAprvVO vo) throws Exception {
		acProposalAprvMapper.removeAcProposalAprv(vo);
	}

	/**
	 * 가입설계 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcProposalAprvVO
	 * @return 조회한 가입설계 결재
	 * @exception Exception
	 */
	@Override
	public AcProposalAprvVO retrieveAcProposalAprv(AcProposalAprvVO vo) throws Exception {
		AcProposalAprvVO resultVO = acProposalAprvMapper.retrieveAcProposalAprv(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 가입설계 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가입설계 결재 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveAcProposalAprvList(CmmDefaultVO searchVO) throws Exception {
		return acProposalAprvMapper.retrieveAcProposalAprvList(searchVO);
	}

	/**
	 * 가입설계 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가입설계 결재 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveAcProposalAprvListCnt(CmmDefaultVO searchVO) {
		return acProposalAprvMapper.retrieveAcProposalAprvListCnt(searchVO);
	}

}
