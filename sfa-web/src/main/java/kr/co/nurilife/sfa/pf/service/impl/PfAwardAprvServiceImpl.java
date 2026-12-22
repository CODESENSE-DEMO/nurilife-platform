package kr.co.nurilife.sfa.pf.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.pf.service.PfAwardAprvService;
import kr.co.nurilife.sfa.pf.service.PfAwardAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PfAwardAprvServiceImpl.java
 * @Description : 시상 결재 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.23     김성훈         최초생성
 * @ 2017.06.04     윤태식         CSR-2017-0596 예외처리 보완
 * @ 2021.02.06     한승우         CSR-2021-0532 화면 항목 변경
 * @ 2022.07.14     이정민         CSR-2022-0297 예외처리 보완
 *
 * @author 누리생명 영업지원시스템 개발팀 (김성훈)
 * @since 2015.07.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("pfAwardAprvService")
public class PfAwardAprvServiceImpl extends EgovAbstractServiceImpl implements PfAwardAprvService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PfAwardAprvServiceImpl.class);

	/** PfAwardAprvMapper */
	@Resource(name = "pfAwardAprvMapper")
	private PfAwardAprvMapper pfAwardAprvMapper;

	/**
	 * 시상 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PfAwardAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPfAwardAprv(PfAwardAprvVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		pfAwardAprvMapper.registPfAwardAprv(vo);
		return vo.getAwardNo();
	}

	/**
	 * 시상 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PfAwardAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPfAwardAprv(PfAwardAprvVO vo) throws Exception {
		pfAwardAprvMapper.modifyPfAwardAprv(vo);
	}

	/**
	 * 시상 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PfAwardAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePfAwardAprv(PfAwardAprvVO vo) throws Exception {
		pfAwardAprvMapper.removePfAwardAprv(vo);
	}

	/**
	 * 시상 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfAwardAprvVO
	 * @return 조회한 시상 결재
	 * @exception Exception
	 */
	@Override
	public PfAwardAprvVO retrievePfAwardAprv(PfAwardAprvVO vo) throws Exception {
		PfAwardAprvVO resultVO = pfAwardAprvMapper.retrievePfAwardAprv(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 시상 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 시상 결재 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePfAwardAprvList(CmmDefaultVO searchVO) throws Exception {
		return pfAwardAprvMapper.retrievePfAwardAprvList(searchVO);
	}

	/**
	 * 시상 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 시상 결재 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePfAwardAprvListCnt(CmmDefaultVO searchVO) {
		return pfAwardAprvMapper.retrievePfAwardAprvListCnt(searchVO);
	}

}
