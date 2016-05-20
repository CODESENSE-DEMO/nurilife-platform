package kr.co.nurilife.nbs.cl.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.cl.service.ClClaimService;
import kr.co.nurilife.nbs.cl.service.ClClaimVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : ClClaimServiceImpl.java
 * @Description : 보험금청구 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.16     조은비         최초생성
 * @ 2018.10.16     신미경         CSR-2018-0640 불필요 로그 정리
 * @ 2020.06.06     조은비         CSR-2020-0257 조회조건 추가
 * @ 2022.06.01     이정민         CSR-2022-0535 금감원 지적사항 반영
 * @ 2024.04.13     김성훈         CSR-2024-0091 상품 개정 반영
 *
 * @author 누리생명 신계약시스템 구축 TF (조은비)
 * @since 2016.05.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("clClaimService")
public class ClClaimServiceImpl extends EgovAbstractServiceImpl implements ClClaimService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ClClaimServiceImpl.class);

	/** ClClaimMapper */
	@Resource(name = "clClaimMapper")
	private ClClaimMapper clClaimMapper;

	/**
	 * 보험금청구을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ClClaimVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registClClaim(ClClaimVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		clClaimMapper.registClClaim(vo);
		return vo.getClaimNo();
	}

	/**
	 * 보험금청구을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ClClaimVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyClClaim(ClClaimVO vo) throws Exception {
		clClaimMapper.modifyClClaim(vo);
	}

	/**
	 * 보험금청구을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ClClaimVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeClClaim(ClClaimVO vo) throws Exception {
		clClaimMapper.removeClClaim(vo);
	}

	/**
	 * 보험금청구을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ClClaimVO
	 * @return 조회한 보험금청구
	 * @exception Exception
	 */
	@Override
	public ClClaimVO retrieveClClaim(ClClaimVO vo) throws Exception {
		ClClaimVO resultVO = clClaimMapper.retrieveClClaim(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 보험금청구 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험금청구 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveClClaimList(CmmDefaultVO searchVO) throws Exception {
		return clClaimMapper.retrieveClClaimList(searchVO);
	}

	/**
	 * 보험금청구 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험금청구 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveClClaimListCnt(CmmDefaultVO searchVO) {
		return clClaimMapper.retrieveClClaimListCnt(searchVO);
	}

}
