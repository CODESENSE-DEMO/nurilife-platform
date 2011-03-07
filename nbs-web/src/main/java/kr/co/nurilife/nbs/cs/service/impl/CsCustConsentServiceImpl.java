package kr.co.nurilife.nbs.cs.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.cs.service.CsCustConsentService;
import kr.co.nurilife.nbs.cs.service.CsCustConsentVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : CsCustConsentServiceImpl.java
 * @Description : 고객동의 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.11     박지영         최초생성
 * @ 2015.08.08     신미경         CSR-2015-0204 불필요 로그 정리
 * @ 2022.02.18     황보람         CSR-2022-0387 조회조건 추가
 *
 * @author 누리생명 신계약시스템 구축 TF (박지영)
 * @since 2011.03.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("csCustConsentService")
public class CsCustConsentServiceImpl extends EgovAbstractServiceImpl implements CsCustConsentService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CsCustConsentServiceImpl.class);

	/** CsCustConsentDAO */
	@Resource(name = "csCustConsentDAO")
	private CsCustConsentDAO csCustConsentDAO;

	/**
	 * 고객동의을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CsCustConsentVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertCsCustConsent(CsCustConsentVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		csCustConsentDAO.insertCsCustConsent(vo);
		return vo.getCustNo();
	}

	/**
	 * 고객동의을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CsCustConsentVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateCsCustConsent(CsCustConsentVO vo) throws Exception {
		csCustConsentDAO.updateCsCustConsent(vo);
	}

	/**
	 * 고객동의을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CsCustConsentVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteCsCustConsent(CsCustConsentVO vo) throws Exception {
		csCustConsentDAO.deleteCsCustConsent(vo);
	}

	/**
	 * 고객동의을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CsCustConsentVO
	 * @return 조회한 고객동의
	 * @exception Exception
	 */
	@Override
	public CsCustConsentVO selectCsCustConsent(CsCustConsentVO vo) throws Exception {
		CsCustConsentVO resultVO = csCustConsentDAO.selectCsCustConsent(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 고객동의 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객동의 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectCsCustConsentList(CmmDefaultVO searchVO) throws Exception {
		return csCustConsentDAO.selectCsCustConsentList(searchVO);
	}

	/**
	 * 고객동의 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객동의 총 갯수
	 * @exception
	 */
	@Override
	public int selectCsCustConsentListTotCnt(CmmDefaultVO searchVO) {
		return csCustConsentDAO.selectCsCustConsentListTotCnt(searchVO);
	}

}
