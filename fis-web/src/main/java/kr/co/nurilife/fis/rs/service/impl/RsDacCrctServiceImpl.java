package kr.co.nurilife.fis.rs.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.rs.service.RsDacCrctService;
import kr.co.nurilife.fis.rs.service.RsDacCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RsDacCrctServiceImpl.java
 * @Description : 이연신계약비 정정 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.14     강민호         최초생성
 * @ 2016.03.11     최동욱         CSR-2016-0707 권한 체크 추가
 * @ 2018.06.06     윤태식         CSR-2018-0600 금감원 지적사항 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (강민호)
 * @since 2012.04.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rsDacCrctService")
public class RsDacCrctServiceImpl extends EgovAbstractServiceImpl implements RsDacCrctService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RsDacCrctServiceImpl.class);

	/** RsDacCrctDAO */
	@Resource(name = "rsDacCrctDAO")
	private RsDacCrctDAO rsDacCrctDAO;

	/**
	 * 이연신계약비 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RsDacCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertRsDacCrct(RsDacCrctVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		rsDacCrctDAO.insertRsDacCrct(vo);
		return vo.getDacNo();
	}

	/**
	 * 이연신계약비 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RsDacCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateRsDacCrct(RsDacCrctVO vo) throws Exception {
		rsDacCrctDAO.updateRsDacCrct(vo);
	}

	/**
	 * 이연신계약비 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RsDacCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteRsDacCrct(RsDacCrctVO vo) throws Exception {
		rsDacCrctDAO.deleteRsDacCrct(vo);
	}

	/**
	 * 이연신계약비 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsDacCrctVO
	 * @return 조회한 이연신계약비 정정
	 * @exception Exception
	 */
	@Override
	public RsDacCrctVO selectRsDacCrct(RsDacCrctVO vo) throws Exception {
		RsDacCrctVO resultVO = rsDacCrctDAO.selectRsDacCrct(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 이연신계약비 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이연신계약비 정정 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectRsDacCrctList(CmmDefaultVO searchVO) throws Exception {
		return rsDacCrctDAO.selectRsDacCrctList(searchVO);
	}

	/**
	 * 이연신계약비 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이연신계약비 정정 총 갯수
	 * @exception
	 */
	@Override
	public int selectRsDacCrctListTotCnt(CmmDefaultVO searchVO) {
		return rsDacCrctDAO.selectRsDacCrctListTotCnt(searchVO);
	}

}
