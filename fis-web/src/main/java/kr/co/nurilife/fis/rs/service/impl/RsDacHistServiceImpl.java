package kr.co.nurilife.fis.rs.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.rs.service.RsDacHistService;
import kr.co.nurilife.fis.rs.service.RsDacHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RsDacHistServiceImpl.java
 * @Description : 이연신계약비 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.22     한승우         최초생성
 * @ 2014.05.15     이정민         CSR-2014-0060 금감원 지적사항 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (한승우)
 * @since 2012.04.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rsDacHistService")
public class RsDacHistServiceImpl extends EgovAbstractServiceImpl implements RsDacHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RsDacHistServiceImpl.class);

	/** RsDacHistDAO */
	@Resource(name = "rsDacHistDAO")
	private RsDacHistDAO rsDacHistDAO;

	/**
	 * 이연신계약비 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RsDacHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertRsDacHist(RsDacHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rsDacHistDAO.insertRsDacHist(vo);
		return vo.getDacNo();
	}

	/**
	 * 이연신계약비 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RsDacHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateRsDacHist(RsDacHistVO vo) throws Exception {
		rsDacHistDAO.updateRsDacHist(vo);
	}

	/**
	 * 이연신계약비 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RsDacHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteRsDacHist(RsDacHistVO vo) throws Exception {
		rsDacHistDAO.deleteRsDacHist(vo);
	}

	/**
	 * 이연신계약비 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsDacHistVO
	 * @return 조회한 이연신계약비 변경이력
	 * @exception Exception
	 */
	@Override
	public RsDacHistVO selectRsDacHist(RsDacHistVO vo) throws Exception {
		RsDacHistVO resultVO = rsDacHistDAO.selectRsDacHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 이연신계약비 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이연신계약비 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectRsDacHistList(CmmDefaultVO searchVO) throws Exception {
		return rsDacHistDAO.selectRsDacHistList(searchVO);
	}

	/**
	 * 이연신계약비 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이연신계약비 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int selectRsDacHistListTotCnt(CmmDefaultVO searchVO) {
		return rsDacHistDAO.selectRsDacHistListTotCnt(searchVO);
	}

}
