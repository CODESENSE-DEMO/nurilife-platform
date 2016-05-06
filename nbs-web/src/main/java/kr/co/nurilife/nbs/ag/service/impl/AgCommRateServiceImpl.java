package kr.co.nurilife.nbs.ag.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.ag.service.AgCommRateService;
import kr.co.nurilife.nbs.ag.service.AgCommRateVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : AgCommRateServiceImpl.java
 * @Description : 수수료율 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.20     황보람         최초생성
 * @ 2021.04.24     박지영         CSR-2021-0856 성능 개선(인덱스 힌트 추가)
 * @ 2022.10.17     장혜린         CSR-2022-0285 운영 오류 수정
 *
 * @author 누리생명 신계약시스템 구축 TF (황보람)
 * @since 2016.05.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("agCommRateService")
public class AgCommRateServiceImpl extends EgovAbstractServiceImpl implements AgCommRateService {

	private static final Logger LOGGER = LoggerFactory.getLogger(AgCommRateServiceImpl.class);

	/** AgCommRateMapper */
	@Resource(name = "agCommRateMapper")
	private AgCommRateMapper agCommRateMapper;

	/**
	 * 수수료율을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 AgCommRateVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registAgCommRate(AgCommRateVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		agCommRateMapper.registAgCommRate(vo);
		return vo.getProdCatCd();
	}

	/**
	 * 수수료율을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 AgCommRateVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyAgCommRate(AgCommRateVO vo) throws Exception {
		agCommRateMapper.modifyAgCommRate(vo);
	}

	/**
	 * 수수료율을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 AgCommRateVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeAgCommRate(AgCommRateVO vo) throws Exception {
		agCommRateMapper.removeAgCommRate(vo);
	}

	/**
	 * 수수료율을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AgCommRateVO
	 * @return 조회한 수수료율
	 * @exception Exception
	 */
	@Override
	public AgCommRateVO retrieveAgCommRate(AgCommRateVO vo) throws Exception {
		AgCommRateVO resultVO = agCommRateMapper.retrieveAgCommRate(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 수수료율 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수수료율 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveAgCommRateList(CmmDefaultVO searchVO) throws Exception {
		return agCommRateMapper.retrieveAgCommRateList(searchVO);
	}

	/**
	 * 수수료율 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수수료율 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveAgCommRateListCnt(CmmDefaultVO searchVO) {
		return agCommRateMapper.retrieveAgCommRateListCnt(searchVO);
	}

}
