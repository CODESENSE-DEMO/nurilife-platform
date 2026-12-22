package kr.co.nurilife.sfa.ac.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ac.service.AcProposalAtchService;
import kr.co.nurilife.sfa.ac.service.AcProposalAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : AcProposalAtchServiceImpl.java
 * @Description : 가입설계 첨부 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.12     서준호         최초생성
 * @ 2023.01.07     임재현         CSR-2023-0446 권한 체크 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (서준호)
 * @since 2015.07.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("acProposalAtchService")
public class AcProposalAtchServiceImpl extends EgovAbstractServiceImpl implements AcProposalAtchService {

	private static final Logger LOGGER = LoggerFactory.getLogger(AcProposalAtchServiceImpl.class);

	/** AcProposalAtchMapper */
	@Resource(name = "acProposalAtchMapper")
	private AcProposalAtchMapper acProposalAtchMapper;

	/**
	 * 가입설계 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 AcProposalAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registAcProposalAtch(AcProposalAtchVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		acProposalAtchMapper.registAcProposalAtch(vo);
		return vo.getProposalNo();
	}

	/**
	 * 가입설계 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 AcProposalAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyAcProposalAtch(AcProposalAtchVO vo) throws Exception {
		acProposalAtchMapper.modifyAcProposalAtch(vo);
	}

	/**
	 * 가입설계 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 AcProposalAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeAcProposalAtch(AcProposalAtchVO vo) throws Exception {
		acProposalAtchMapper.removeAcProposalAtch(vo);
	}

	/**
	 * 가입설계 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcProposalAtchVO
	 * @return 조회한 가입설계 첨부
	 * @exception Exception
	 */
	@Override
	public AcProposalAtchVO retrieveAcProposalAtch(AcProposalAtchVO vo) throws Exception {
		AcProposalAtchVO resultVO = acProposalAtchMapper.retrieveAcProposalAtch(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 가입설계 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가입설계 첨부 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveAcProposalAtchList(CmmDefaultVO searchVO) throws Exception {
		return acProposalAtchMapper.retrieveAcProposalAtchList(searchVO);
	}

	/**
	 * 가입설계 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가입설계 첨부 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveAcProposalAtchListCnt(CmmDefaultVO searchVO) {
		return acProposalAtchMapper.retrieveAcProposalAtchListCnt(searchVO);
	}

}
