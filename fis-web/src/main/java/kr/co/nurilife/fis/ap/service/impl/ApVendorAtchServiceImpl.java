package kr.co.nurilife.fis.ap.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.ap.service.ApVendorAtchService;
import kr.co.nurilife.fis.ap.service.ApVendorAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : ApVendorAtchServiceImpl.java
 * @Description : 거래처 첨부 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.14     김성훈         최초생성
 * @ 2016.11.12     장혜린         CSR-2016-0677 개인정보 마스킹 적용
 *
 * @author 누리생명 회계·결산시스템 개발팀 (김성훈)
 * @since 2012.04.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("apVendorAtchService")
public class ApVendorAtchServiceImpl extends EgovAbstractServiceImpl implements ApVendorAtchService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ApVendorAtchServiceImpl.class);

	/** ApVendorAtchDAO */
	@Resource(name = "apVendorAtchDAO")
	private ApVendorAtchDAO apVendorAtchDAO;

	/**
	 * 거래처 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ApVendorAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertApVendorAtch(ApVendorAtchVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		apVendorAtchDAO.insertApVendorAtch(vo);
		return vo.getVendorCd();
	}

	/**
	 * 거래처 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ApVendorAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateApVendorAtch(ApVendorAtchVO vo) throws Exception {
		apVendorAtchDAO.updateApVendorAtch(vo);
	}

	/**
	 * 거래처 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ApVendorAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteApVendorAtch(ApVendorAtchVO vo) throws Exception {
		apVendorAtchDAO.deleteApVendorAtch(vo);
	}

	/**
	 * 거래처 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApVendorAtchVO
	 * @return 조회한 거래처 첨부
	 * @exception Exception
	 */
	@Override
	public ApVendorAtchVO selectApVendorAtch(ApVendorAtchVO vo) throws Exception {
		ApVendorAtchVO resultVO = apVendorAtchDAO.selectApVendorAtch(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 거래처 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 거래처 첨부 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectApVendorAtchList(CmmDefaultVO searchVO) throws Exception {
		return apVendorAtchDAO.selectApVendorAtchList(searchVO);
	}

	/**
	 * 거래처 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 거래처 첨부 총 갯수
	 * @exception
	 */
	@Override
	public int selectApVendorAtchListTotCnt(CmmDefaultVO searchVO) {
		return apVendorAtchDAO.selectApVendorAtchListTotCnt(searchVO);
	}

}
