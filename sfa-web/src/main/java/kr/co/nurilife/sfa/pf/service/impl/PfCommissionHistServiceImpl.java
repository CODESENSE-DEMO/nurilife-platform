package kr.co.nurilife.sfa.pf.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.pf.service.PfCommissionHistService;
import kr.co.nurilife.sfa.pf.service.PfCommissionHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PfCommissionHistServiceImpl.java
 * @Description : 모집수수료 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.15     조은비         최초생성
 * @ 2017.04.19     강민호         CSR-2017-0627 운영 오류 수정
 * @ 2018.08.12     황보람         CSR-2018-0356 금감원 지적사항 반영
 * @ 2022.04.23     오지은         CSR-2022-0330 컬럼 추가에 따른 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (조은비)
 * @since 2015.07.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("pfCommissionHistService")
public class PfCommissionHistServiceImpl extends EgovAbstractServiceImpl implements PfCommissionHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PfCommissionHistServiceImpl.class);

	/** PfCommissionHistMapper */
	@Resource(name = "pfCommissionHistMapper")
	private PfCommissionHistMapper pfCommissionHistMapper;

	/**
	 * 모집수수료 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PfCommissionHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPfCommissionHist(PfCommissionHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		pfCommissionHistMapper.registPfCommissionHist(vo);
		return vo.getCommNo();
	}

	/**
	 * 모집수수료 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PfCommissionHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPfCommissionHist(PfCommissionHistVO vo) throws Exception {
		pfCommissionHistMapper.modifyPfCommissionHist(vo);
	}

	/**
	 * 모집수수료 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PfCommissionHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePfCommissionHist(PfCommissionHistVO vo) throws Exception {
		pfCommissionHistMapper.removePfCommissionHist(vo);
	}

	/**
	 * 모집수수료 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfCommissionHistVO
	 * @return 조회한 모집수수료 변경이력
	 * @exception Exception
	 */
	@Override
	public PfCommissionHistVO retrievePfCommissionHist(PfCommissionHistVO vo) throws Exception {
		PfCommissionHistVO resultVO = pfCommissionHistMapper.retrievePfCommissionHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 모집수수료 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 모집수수료 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePfCommissionHistList(CmmDefaultVO searchVO) throws Exception {
		return pfCommissionHistMapper.retrievePfCommissionHistList(searchVO);
	}

	/**
	 * 모집수수료 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 모집수수료 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePfCommissionHistListCnt(CmmDefaultVO searchVO) {
		return pfCommissionHistMapper.retrievePfCommissionHistListCnt(searchVO);
	}

}
