package kr.co.nurilife.sfa.pf.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.pf.service.PfCommissionReconService;
import kr.co.nurilife.sfa.pf.service.PfCommissionReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PfCommissionReconServiceImpl.java
 * @Description : 모집수수료 대사 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.06     이정민         최초생성
 * @ 2018.02.04     정수진         CSR-2018-0712 운영 오류 수정
 * @ 2020.06.08     최동욱         CSR-2020-0227 화면 항목 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (이정민)
 * @since 2015.07.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("pfCommissionReconService")
public class PfCommissionReconServiceImpl extends EgovAbstractServiceImpl implements PfCommissionReconService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PfCommissionReconServiceImpl.class);

	/** PfCommissionReconMapper */
	@Resource(name = "pfCommissionReconMapper")
	private PfCommissionReconMapper pfCommissionReconMapper;

	/**
	 * 모집수수료 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PfCommissionReconVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPfCommissionRecon(PfCommissionReconVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		pfCommissionReconMapper.registPfCommissionRecon(vo);
		return vo.getReconDt();
	}

	/**
	 * 모집수수료 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PfCommissionReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPfCommissionRecon(PfCommissionReconVO vo) throws Exception {
		pfCommissionReconMapper.modifyPfCommissionRecon(vo);
	}

	/**
	 * 모집수수료 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PfCommissionReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePfCommissionRecon(PfCommissionReconVO vo) throws Exception {
		pfCommissionReconMapper.removePfCommissionRecon(vo);
	}

	/**
	 * 모집수수료 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfCommissionReconVO
	 * @return 조회한 모집수수료 대사
	 * @exception Exception
	 */
	@Override
	public PfCommissionReconVO retrievePfCommissionRecon(PfCommissionReconVO vo) throws Exception {
		PfCommissionReconVO resultVO = pfCommissionReconMapper.retrievePfCommissionRecon(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 모집수수료 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 모집수수료 대사 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePfCommissionReconList(CmmDefaultVO searchVO) throws Exception {
		return pfCommissionReconMapper.retrievePfCommissionReconList(searchVO);
	}

	/**
	 * 모집수수료 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 모집수수료 대사 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePfCommissionReconListCnt(CmmDefaultVO searchVO) {
		return pfCommissionReconMapper.retrievePfCommissionReconListCnt(searchVO);
	}

}
