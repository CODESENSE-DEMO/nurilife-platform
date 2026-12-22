package kr.co.nurilife.dws.dm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.dm.service.DmDimProductCrctService;
import kr.co.nurilife.dws.dm.service.DmDimProductCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : DmDimProductCrctServiceImpl.java
 * @Description : 상품차원 정정 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.28     조은비         최초생성
 * @ 2019.09.16     박지영         CSR-2019-0093 불필요 로그 정리
 * @ 2023.10.18     강민호         CSR-2023-0729 개인정보 마스킹 적용
 *
 * @author 누리생명 정보계시스템 개발팀 (조은비)
 * @since 2017.01.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("dmDimProductCrctService")
public class DmDimProductCrctServiceImpl extends EgovAbstractServiceImpl implements DmDimProductCrctService {

	private static final Logger LOGGER = LoggerFactory.getLogger(DmDimProductCrctServiceImpl.class);

	/** DmDimProductCrctMapper */
	@Resource(name = "dmDimProductCrctMapper")
	private DmDimProductCrctMapper dmDimProductCrctMapper;

	/**
	 * 상품차원 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 DmDimProductCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registDmDimProductCrct(DmDimProductCrctVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		dmDimProductCrctMapper.registDmDimProductCrct(vo);
		return vo.getProdKey();
	}

	/**
	 * 상품차원 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 DmDimProductCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyDmDimProductCrct(DmDimProductCrctVO vo) throws Exception {
		dmDimProductCrctMapper.modifyDmDimProductCrct(vo);
	}

	/**
	 * 상품차원 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 DmDimProductCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeDmDimProductCrct(DmDimProductCrctVO vo) throws Exception {
		dmDimProductCrctMapper.removeDmDimProductCrct(vo);
	}

	/**
	 * 상품차원 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DmDimProductCrctVO
	 * @return 조회한 상품차원 정정
	 * @exception Exception
	 */
	@Override
	public DmDimProductCrctVO retrieveDmDimProductCrct(DmDimProductCrctVO vo) throws Exception {
		DmDimProductCrctVO resultVO = dmDimProductCrctMapper.retrieveDmDimProductCrct(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 상품차원 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상품차원 정정 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveDmDimProductCrctList(CmmDefaultVO searchVO) throws Exception {
		return dmDimProductCrctMapper.retrieveDmDimProductCrctList(searchVO);
	}

	/**
	 * 상품차원 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상품차원 정정 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveDmDimProductCrctListCnt(CmmDefaultVO searchVO) {
		return dmDimProductCrctMapper.retrieveDmDimProductCrctListCnt(searchVO);
	}

}
