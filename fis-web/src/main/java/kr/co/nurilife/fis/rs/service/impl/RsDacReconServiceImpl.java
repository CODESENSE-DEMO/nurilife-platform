package kr.co.nurilife.fis.rs.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.rs.service.RsDacReconService;
import kr.co.nurilife.fis.rs.service.RsDacReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RsDacReconServiceImpl.java
 * @Description : 이연신계약비 대사 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.02     강민호         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (강민호)
 * @since 2012.04.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rsDacReconService")
public class RsDacReconServiceImpl extends EgovAbstractServiceImpl implements RsDacReconService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RsDacReconServiceImpl.class);

	/** RsDacReconDAO */
	@Resource(name = "rsDacReconDAO")
	private RsDacReconDAO rsDacReconDAO;

	/**
	 * 이연신계약비 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RsDacReconVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertRsDacRecon(RsDacReconVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rsDacReconDAO.insertRsDacRecon(vo);
		return vo.getReconDt();
	}

	/**
	 * 이연신계약비 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RsDacReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateRsDacRecon(RsDacReconVO vo) throws Exception {
		rsDacReconDAO.updateRsDacRecon(vo);
	}

	/**
	 * 이연신계약비 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RsDacReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteRsDacRecon(RsDacReconVO vo) throws Exception {
		rsDacReconDAO.deleteRsDacRecon(vo);
	}

	/**
	 * 이연신계약비 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsDacReconVO
	 * @return 조회한 이연신계약비 대사
	 * @exception Exception
	 */
	@Override
	public RsDacReconVO selectRsDacRecon(RsDacReconVO vo) throws Exception {
		RsDacReconVO resultVO = rsDacReconDAO.selectRsDacRecon(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 이연신계약비 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이연신계약비 대사 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectRsDacReconList(CmmDefaultVO searchVO) throws Exception {
		return rsDacReconDAO.selectRsDacReconList(searchVO);
	}

	/**
	 * 이연신계약비 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이연신계약비 대사 총 갯수
	 * @exception
	 */
	@Override
	public int selectRsDacReconListTotCnt(CmmDefaultVO searchVO) {
		return rsDacReconDAO.selectRsDacReconListTotCnt(searchVO);
	}

}
