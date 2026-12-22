package kr.co.nurilife.sfa.rm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.rm.service.RmContTransferDtlService;
import kr.co.nurilife.sfa.rm.service.RmContTransferDtlVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RmContTransferDtlServiceImpl.java
 * @Description : 계약이관 상세 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.07     오지은         최초생성
 * @ 2023.01.04     최동욱         CSR-2023-0106 화면 항목 변경
 * @ 2023.04.14     윤태식         CSR-2023-0046 상품 개정 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (오지은)
 * @since 2015.07.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rmContTransferDtlService")
public class RmContTransferDtlServiceImpl extends EgovAbstractServiceImpl implements RmContTransferDtlService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RmContTransferDtlServiceImpl.class);

	/** RmContTransferDtlMapper */
	@Resource(name = "rmContTransferDtlMapper")
	private RmContTransferDtlMapper rmContTransferDtlMapper;

	/**
	 * 계약이관 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RmContTransferDtlVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRmContTransferDtl(RmContTransferDtlVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rmContTransferDtlMapper.registRmContTransferDtl(vo);
		return vo.getContTransferNo();
	}

	/**
	 * 계약이관 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RmContTransferDtlVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRmContTransferDtl(RmContTransferDtlVO vo) throws Exception {
		rmContTransferDtlMapper.modifyRmContTransferDtl(vo);
	}

	/**
	 * 계약이관 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RmContTransferDtlVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRmContTransferDtl(RmContTransferDtlVO vo) throws Exception {
		rmContTransferDtlMapper.removeRmContTransferDtl(vo);
	}

	/**
	 * 계약이관 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RmContTransferDtlVO
	 * @return 조회한 계약이관 상세
	 * @exception Exception
	 */
	@Override
	public RmContTransferDtlVO retrieveRmContTransferDtl(RmContTransferDtlVO vo) throws Exception {
		RmContTransferDtlVO resultVO = rmContTransferDtlMapper.retrieveRmContTransferDtl(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 계약이관 상세 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약이관 상세 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRmContTransferDtlList(CmmDefaultVO searchVO) throws Exception {
		return rmContTransferDtlMapper.retrieveRmContTransferDtlList(searchVO);
	}

	/**
	 * 계약이관 상세 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약이관 상세 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRmContTransferDtlListCnt(CmmDefaultVO searchVO) {
		return rmContTransferDtlMapper.retrieveRmContTransferDtlListCnt(searchVO);
	}

}
