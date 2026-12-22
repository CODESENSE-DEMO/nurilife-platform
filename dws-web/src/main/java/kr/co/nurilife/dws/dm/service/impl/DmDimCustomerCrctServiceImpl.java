package kr.co.nurilife.dws.dm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.dm.service.DmDimCustomerCrctService;
import kr.co.nurilife.dws.dm.service.DmDimCustomerCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : DmDimCustomerCrctServiceImpl.java
 * @Description : 고객차원 정정 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.10     조은비         최초생성
 * @ 2018.01.27     황보람         CSR-2018-0211 화면 항목 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (조은비)
 * @since 2017.01.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("dmDimCustomerCrctService")
public class DmDimCustomerCrctServiceImpl extends EgovAbstractServiceImpl implements DmDimCustomerCrctService {

	private static final Logger LOGGER = LoggerFactory.getLogger(DmDimCustomerCrctServiceImpl.class);

	/** DmDimCustomerCrctMapper */
	@Resource(name = "dmDimCustomerCrctMapper")
	private DmDimCustomerCrctMapper dmDimCustomerCrctMapper;

	/**
	 * 고객차원 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 DmDimCustomerCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registDmDimCustomerCrct(DmDimCustomerCrctVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		dmDimCustomerCrctMapper.registDmDimCustomerCrct(vo);
		return vo.getCustKey();
	}

	/**
	 * 고객차원 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 DmDimCustomerCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyDmDimCustomerCrct(DmDimCustomerCrctVO vo) throws Exception {
		dmDimCustomerCrctMapper.modifyDmDimCustomerCrct(vo);
	}

	/**
	 * 고객차원 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 DmDimCustomerCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeDmDimCustomerCrct(DmDimCustomerCrctVO vo) throws Exception {
		dmDimCustomerCrctMapper.removeDmDimCustomerCrct(vo);
	}

	/**
	 * 고객차원 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DmDimCustomerCrctVO
	 * @return 조회한 고객차원 정정
	 * @exception Exception
	 */
	@Override
	public DmDimCustomerCrctVO retrieveDmDimCustomerCrct(DmDimCustomerCrctVO vo) throws Exception {
		DmDimCustomerCrctVO resultVO = dmDimCustomerCrctMapper.retrieveDmDimCustomerCrct(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 고객차원 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객차원 정정 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveDmDimCustomerCrctList(CmmDefaultVO searchVO) throws Exception {
		return dmDimCustomerCrctMapper.retrieveDmDimCustomerCrctList(searchVO);
	}

	/**
	 * 고객차원 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객차원 정정 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveDmDimCustomerCrctListCnt(CmmDefaultVO searchVO) {
		return dmDimCustomerCrctMapper.retrieveDmDimCustomerCrctListCnt(searchVO);
	}

}
