package kr.co.nurilife.dws.dm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.dm.service.DmDimCustomerReconService;
import kr.co.nurilife.dws.dm.service.DmDimCustomerReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : DmDimCustomerReconServiceImpl.java
 * @Description : 고객차원 대사 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.10     장혜린         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (장혜린)
 * @since 2017.01.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("dmDimCustomerReconService")
public class DmDimCustomerReconServiceImpl extends EgovAbstractServiceImpl implements DmDimCustomerReconService {

	private static final Logger LOGGER = LoggerFactory.getLogger(DmDimCustomerReconServiceImpl.class);

	/** DmDimCustomerReconMapper */
	@Resource(name = "dmDimCustomerReconMapper")
	private DmDimCustomerReconMapper dmDimCustomerReconMapper;

	/**
	 * 고객차원 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 DmDimCustomerReconVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registDmDimCustomerRecon(DmDimCustomerReconVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		dmDimCustomerReconMapper.registDmDimCustomerRecon(vo);
		return vo.getReconDt();
	}

	/**
	 * 고객차원 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 DmDimCustomerReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyDmDimCustomerRecon(DmDimCustomerReconVO vo) throws Exception {
		dmDimCustomerReconMapper.modifyDmDimCustomerRecon(vo);
	}

	/**
	 * 고객차원 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 DmDimCustomerReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeDmDimCustomerRecon(DmDimCustomerReconVO vo) throws Exception {
		dmDimCustomerReconMapper.removeDmDimCustomerRecon(vo);
	}

	/**
	 * 고객차원 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DmDimCustomerReconVO
	 * @return 조회한 고객차원 대사
	 * @exception Exception
	 */
	@Override
	public DmDimCustomerReconVO retrieveDmDimCustomerRecon(DmDimCustomerReconVO vo) throws Exception {
		DmDimCustomerReconVO resultVO = dmDimCustomerReconMapper.retrieveDmDimCustomerRecon(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 고객차원 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객차원 대사 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveDmDimCustomerReconList(CmmDefaultVO searchVO) throws Exception {
		return dmDimCustomerReconMapper.retrieveDmDimCustomerReconList(searchVO);
	}

	/**
	 * 고객차원 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객차원 대사 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveDmDimCustomerReconListCnt(CmmDefaultVO searchVO) {
		return dmDimCustomerReconMapper.retrieveDmDimCustomerReconListCnt(searchVO);
	}

}
