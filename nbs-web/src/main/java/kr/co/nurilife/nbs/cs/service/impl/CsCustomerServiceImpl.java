package kr.co.nurilife.nbs.cs.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.cs.service.CsCustomerService;
import kr.co.nurilife.nbs.cs.service.CsCustomerVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : CsCustomerServiceImpl.java
 * @Description : 고객 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.26     장혜린         최초생성
 * @ 2014.08.04     최동욱         CSR-2014-0448 페이징 오류 수정
 * @ 2019.08.06     박지영         CSR-2019-0850 불필요 로그 정리
 * @ 2023.01.25     박지영         CSR-2023-0778 검색조건 기본값 변경
 * @ 2023.07.18     임재현         CSR-2023-0173 검색조건 기본값 변경
 *
 * @author 누리생명 신계약시스템 구축 TF (장혜린)
 * @since 2011.03.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("csCustomerService")
public class CsCustomerServiceImpl extends EgovAbstractServiceImpl implements CsCustomerService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CsCustomerServiceImpl.class);

	/** CsCustomerDAO */
	@Resource(name = "csCustomerDAO")
	private CsCustomerDAO csCustomerDAO;

	/**
	 * 고객을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CsCustomerVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertCsCustomer(CsCustomerVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		csCustomerDAO.insertCsCustomer(vo);
		return vo.getCustNo();
	}

	/**
	 * 고객을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CsCustomerVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateCsCustomer(CsCustomerVO vo) throws Exception {
		csCustomerDAO.updateCsCustomer(vo);
	}

	/**
	 * 고객을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CsCustomerVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteCsCustomer(CsCustomerVO vo) throws Exception {
		csCustomerDAO.deleteCsCustomer(vo);
	}

	/**
	 * 고객을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CsCustomerVO
	 * @return 조회한 고객
	 * @exception Exception
	 */
	@Override
	public CsCustomerVO selectCsCustomer(CsCustomerVO vo) throws Exception {
		CsCustomerVO resultVO = csCustomerDAO.selectCsCustomer(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 고객 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectCsCustomerList(CmmDefaultVO searchVO) throws Exception {
		return csCustomerDAO.selectCsCustomerList(searchVO);
	}

	/**
	 * 고객 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객 총 갯수
	 * @exception
	 */
	@Override
	public int selectCsCustomerListTotCnt(CmmDefaultVO searchVO) {
		return csCustomerDAO.selectCsCustomerListTotCnt(searchVO);
	}

}
