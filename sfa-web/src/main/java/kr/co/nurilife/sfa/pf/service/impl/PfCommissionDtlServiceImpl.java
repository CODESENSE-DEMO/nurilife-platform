package kr.co.nurilife.sfa.pf.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.pf.service.PfCommissionDtlService;
import kr.co.nurilife.sfa.pf.service.PfCommissionDtlVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PfCommissionDtlServiceImpl.java
 * @Description : 모집수수료 상세 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.04     조은비         최초생성
 * @ 2020.04.21     박지영         CSR-2020-0296 화면 항목 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (조은비)
 * @since 2015.07.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("pfCommissionDtlService")
public class PfCommissionDtlServiceImpl extends EgovAbstractServiceImpl implements PfCommissionDtlService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PfCommissionDtlServiceImpl.class);

	/** PfCommissionDtlMapper */
	@Resource(name = "pfCommissionDtlMapper")
	private PfCommissionDtlMapper pfCommissionDtlMapper;

	/**
	 * 모집수수료 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PfCommissionDtlVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPfCommissionDtl(PfCommissionDtlVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		pfCommissionDtlMapper.registPfCommissionDtl(vo);
		return vo.getCommNo();
	}

	/**
	 * 모집수수료 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PfCommissionDtlVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPfCommissionDtl(PfCommissionDtlVO vo) throws Exception {
		pfCommissionDtlMapper.modifyPfCommissionDtl(vo);
	}

	/**
	 * 모집수수료 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PfCommissionDtlVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePfCommissionDtl(PfCommissionDtlVO vo) throws Exception {
		pfCommissionDtlMapper.removePfCommissionDtl(vo);
	}

	/**
	 * 모집수수료 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfCommissionDtlVO
	 * @return 조회한 모집수수료 상세
	 * @exception Exception
	 */
	@Override
	public PfCommissionDtlVO retrievePfCommissionDtl(PfCommissionDtlVO vo) throws Exception {
		PfCommissionDtlVO resultVO = pfCommissionDtlMapper.retrievePfCommissionDtl(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 모집수수료 상세 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 모집수수료 상세 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePfCommissionDtlList(CmmDefaultVO searchVO) throws Exception {
		return pfCommissionDtlMapper.retrievePfCommissionDtlList(searchVO);
	}

	/**
	 * 모집수수료 상세 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 모집수수료 상세 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePfCommissionDtlListCnt(CmmDefaultVO searchVO) {
		return pfCommissionDtlMapper.retrievePfCommissionDtlListCnt(searchVO);
	}

}
