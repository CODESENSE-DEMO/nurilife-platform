package kr.co.nurilife.sfa.pf.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.pf.service.PfAwardAtchService;
import kr.co.nurilife.sfa.pf.service.PfAwardAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PfAwardAtchServiceImpl.java
 * @Description : 시상 첨부 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.20     정수진         최초생성
 * @ 2019.10.25     강민호         CSR-2019-0696 화면 항목 변경
 * @ 2023.11.23     윤태식         CSR-2023-0444 조회조건 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (정수진)
 * @since 2015.07.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("pfAwardAtchService")
public class PfAwardAtchServiceImpl extends EgovAbstractServiceImpl implements PfAwardAtchService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PfAwardAtchServiceImpl.class);

	/** PfAwardAtchMapper */
	@Resource(name = "pfAwardAtchMapper")
	private PfAwardAtchMapper pfAwardAtchMapper;

	/**
	 * 시상 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PfAwardAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPfAwardAtch(PfAwardAtchVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		pfAwardAtchMapper.registPfAwardAtch(vo);
		return vo.getAwardNo();
	}

	/**
	 * 시상 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PfAwardAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPfAwardAtch(PfAwardAtchVO vo) throws Exception {
		pfAwardAtchMapper.modifyPfAwardAtch(vo);
	}

	/**
	 * 시상 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PfAwardAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePfAwardAtch(PfAwardAtchVO vo) throws Exception {
		pfAwardAtchMapper.removePfAwardAtch(vo);
	}

	/**
	 * 시상 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfAwardAtchVO
	 * @return 조회한 시상 첨부
	 * @exception Exception
	 */
	@Override
	public PfAwardAtchVO retrievePfAwardAtch(PfAwardAtchVO vo) throws Exception {
		PfAwardAtchVO resultVO = pfAwardAtchMapper.retrievePfAwardAtch(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 시상 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 시상 첨부 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePfAwardAtchList(CmmDefaultVO searchVO) throws Exception {
		return pfAwardAtchMapper.retrievePfAwardAtchList(searchVO);
	}

	/**
	 * 시상 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 시상 첨부 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePfAwardAtchListCnt(CmmDefaultVO searchVO) {
		return pfAwardAtchMapper.retrievePfAwardAtchListCnt(searchVO);
	}

}
