package kr.co.nurilife.nbs.cl.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.cl.service.ClInvestigationService;
import kr.co.nurilife.nbs.cl.service.ClInvestigationVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : ClInvestigationServiceImpl.java
 * @Description : 보험금조사 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.12     서준호         최초생성
 * @ 2019.03.25     정수진         CSR-2019-0055 금감원 지적사항 반영
 * @ 2021.11.04     이정민         CSR-2021-0162 차세대 전환 대응
 * @ 2021.12.17     이정민         CSR-2021-0837 신규 상품 대응
 *
 * @author 누리생명 신계약시스템 구축 TF (서준호)
 * @since 2016.05.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("clInvestigationService")
public class ClInvestigationServiceImpl extends EgovAbstractServiceImpl implements ClInvestigationService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ClInvestigationServiceImpl.class);

	/** ClInvestigationMapper */
	@Resource(name = "clInvestigationMapper")
	private ClInvestigationMapper clInvestigationMapper;

	/**
	 * 보험금조사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ClInvestigationVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registClInvestigation(ClInvestigationVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		clInvestigationMapper.registClInvestigation(vo);
		return vo.getClaimNo();
	}

	/**
	 * 보험금조사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ClInvestigationVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyClInvestigation(ClInvestigationVO vo) throws Exception {
		clInvestigationMapper.modifyClInvestigation(vo);
	}

	/**
	 * 보험금조사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ClInvestigationVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeClInvestigation(ClInvestigationVO vo) throws Exception {
		clInvestigationMapper.removeClInvestigation(vo);
	}

	/**
	 * 보험금조사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ClInvestigationVO
	 * @return 조회한 보험금조사
	 * @exception Exception
	 */
	@Override
	public ClInvestigationVO retrieveClInvestigation(ClInvestigationVO vo) throws Exception {
		ClInvestigationVO resultVO = clInvestigationMapper.retrieveClInvestigation(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 보험금조사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험금조사 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveClInvestigationList(CmmDefaultVO searchVO) throws Exception {
		return clInvestigationMapper.retrieveClInvestigationList(searchVO);
	}

	/**
	 * 보험금조사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험금조사 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveClInvestigationListCnt(CmmDefaultVO searchVO) {
		return clInvestigationMapper.retrieveClInvestigationListCnt(searchVO);
	}

}
