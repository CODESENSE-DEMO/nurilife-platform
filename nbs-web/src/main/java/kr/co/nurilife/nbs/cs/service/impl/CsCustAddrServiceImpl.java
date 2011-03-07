package kr.co.nurilife.nbs.cs.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.cs.service.CsCustAddrService;
import kr.co.nurilife.nbs.cs.service.CsCustAddrVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : CsCustAddrServiceImpl.java
 * @Description : 고객주소 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.21     오지은         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (오지은)
 * @since 2011.03.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("csCustAddrService")
public class CsCustAddrServiceImpl extends EgovAbstractServiceImpl implements CsCustAddrService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CsCustAddrServiceImpl.class);

	/** CsCustAddrDAO */
	@Resource(name = "csCustAddrDAO")
	private CsCustAddrDAO csCustAddrDAO;

	/**
	 * 고객주소을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CsCustAddrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertCsCustAddr(CsCustAddrVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		csCustAddrDAO.insertCsCustAddr(vo);
		return vo.getCustNo();
	}

	/**
	 * 고객주소을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CsCustAddrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateCsCustAddr(CsCustAddrVO vo) throws Exception {
		csCustAddrDAO.updateCsCustAddr(vo);
	}

	/**
	 * 고객주소을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CsCustAddrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteCsCustAddr(CsCustAddrVO vo) throws Exception {
		csCustAddrDAO.deleteCsCustAddr(vo);
	}

	/**
	 * 고객주소을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CsCustAddrVO
	 * @return 조회한 고객주소
	 * @exception Exception
	 */
	@Override
	public CsCustAddrVO selectCsCustAddr(CsCustAddrVO vo) throws Exception {
		CsCustAddrVO resultVO = csCustAddrDAO.selectCsCustAddr(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 고객주소 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객주소 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectCsCustAddrList(CmmDefaultVO searchVO) throws Exception {
		return csCustAddrDAO.selectCsCustAddrList(searchVO);
	}

	/**
	 * 고객주소 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객주소 총 갯수
	 * @exception
	 */
	@Override
	public int selectCsCustAddrListTotCnt(CmmDefaultVO searchVO) {
		return csCustAddrDAO.selectCsCustAddrListTotCnt(searchVO);
	}

}
