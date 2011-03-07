package kr.co.nurilife.nbs.cs.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.cs.service.CsCustAccountService;
import kr.co.nurilife.nbs.cs.service.CsCustAccountVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : CsCustAccountServiceImpl.java
 * @Description : 고객계좌 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.04     강민호         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (강민호)
 * @since 2011.03.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("csCustAccountService")
public class CsCustAccountServiceImpl extends EgovAbstractServiceImpl implements CsCustAccountService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CsCustAccountServiceImpl.class);

	/** CsCustAccountDAO */
	@Resource(name = "csCustAccountDAO")
	private CsCustAccountDAO csCustAccountDAO;

	/**
	 * 고객계좌을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CsCustAccountVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertCsCustAccount(CsCustAccountVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		csCustAccountDAO.insertCsCustAccount(vo);
		return vo.getCustNo();
	}

	/**
	 * 고객계좌을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CsCustAccountVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateCsCustAccount(CsCustAccountVO vo) throws Exception {
		csCustAccountDAO.updateCsCustAccount(vo);
	}

	/**
	 * 고객계좌을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CsCustAccountVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteCsCustAccount(CsCustAccountVO vo) throws Exception {
		csCustAccountDAO.deleteCsCustAccount(vo);
	}

	/**
	 * 고객계좌을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CsCustAccountVO
	 * @return 조회한 고객계좌
	 * @exception Exception
	 */
	@Override
	public CsCustAccountVO selectCsCustAccount(CsCustAccountVO vo) throws Exception {
		CsCustAccountVO resultVO = csCustAccountDAO.selectCsCustAccount(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 고객계좌 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객계좌 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectCsCustAccountList(CmmDefaultVO searchVO) throws Exception {
		return csCustAccountDAO.selectCsCustAccountList(searchVO);
	}

	/**
	 * 고객계좌 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객계좌 총 갯수
	 * @exception
	 */
	@Override
	public int selectCsCustAccountListTotCnt(CmmDefaultVO searchVO) {
		return csCustAccountDAO.selectCsCustAccountListTotCnt(searchVO);
	}

}
