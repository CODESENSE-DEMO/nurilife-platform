package kr.co.nurilife.nbs.ag.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.ag.service.AgCommissionService;
import kr.co.nurilife.nbs.ag.service.AgCommissionVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : AgCommissionServiceImpl.java
 * @Description : 수수료 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.23     오지은         최초생성
 * @ 2017.05.10     권혁진         CSR-2017-0676 컬럼 추가에 따른 수정
 * @ 2019.01.03     오지은         CSR-2019-0524 성능 개선(인덱스 힌트 추가)
 * @ 2024.12.20     강민호         CSR-2024-0027 차세대 전환 대응
 *
 * @author 누리생명 신계약시스템 구축 TF (오지은)
 * @since 2016.05.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("agCommissionService")
public class AgCommissionServiceImpl extends EgovAbstractServiceImpl implements AgCommissionService {

	private static final Logger LOGGER = LoggerFactory.getLogger(AgCommissionServiceImpl.class);

	/** AgCommissionMapper */
	@Resource(name = "agCommissionMapper")
	private AgCommissionMapper agCommissionMapper;

	/**
	 * 수수료을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 AgCommissionVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registAgCommission(AgCommissionVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		agCommissionMapper.registAgCommission(vo);
		return vo.getAgentCd();
	}

	/**
	 * 수수료을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 AgCommissionVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyAgCommission(AgCommissionVO vo) throws Exception {
		agCommissionMapper.modifyAgCommission(vo);
	}

	/**
	 * 수수료을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 AgCommissionVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeAgCommission(AgCommissionVO vo) throws Exception {
		agCommissionMapper.removeAgCommission(vo);
	}

	/**
	 * 수수료을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AgCommissionVO
	 * @return 조회한 수수료
	 * @exception Exception
	 */
	@Override
	public AgCommissionVO retrieveAgCommission(AgCommissionVO vo) throws Exception {
		AgCommissionVO resultVO = agCommissionMapper.retrieveAgCommission(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 수수료 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수수료 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveAgCommissionList(CmmDefaultVO searchVO) throws Exception {
		return agCommissionMapper.retrieveAgCommissionList(searchVO);
	}

	/**
	 * 수수료 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수수료 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveAgCommissionListCnt(CmmDefaultVO searchVO) {
		return agCommissionMapper.retrieveAgCommissionListCnt(searchVO);
	}

}
