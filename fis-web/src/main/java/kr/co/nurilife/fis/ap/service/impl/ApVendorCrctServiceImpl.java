package kr.co.nurilife.fis.ap.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.ap.service.ApVendorCrctService;
import kr.co.nurilife.fis.ap.service.ApVendorCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : ApVendorCrctServiceImpl.java
 * @Description : 거래처 정정 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.04     이정민         최초생성
 * @ 2016.03.15     김성훈         CSR-2016-0203 개인정보 마스킹 적용
 * @ 2017.08.02     황보람         CSR-2017-0095 개인정보 마스킹 적용
 * @ 2019.11.23     조은비         CSR-2019-0839 차세대 전환 대응
 *
 * @author 누리생명 회계·결산시스템 개발팀 (이정민)
 * @since 2012.04.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("apVendorCrctService")
public class ApVendorCrctServiceImpl extends EgovAbstractServiceImpl implements ApVendorCrctService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ApVendorCrctServiceImpl.class);

	/** ApVendorCrctDAO */
	@Resource(name = "apVendorCrctDAO")
	private ApVendorCrctDAO apVendorCrctDAO;

	/**
	 * 거래처 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ApVendorCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertApVendorCrct(ApVendorCrctVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		apVendorCrctDAO.insertApVendorCrct(vo);
		return vo.getVendorCd();
	}

	/**
	 * 거래처 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ApVendorCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateApVendorCrct(ApVendorCrctVO vo) throws Exception {
		apVendorCrctDAO.updateApVendorCrct(vo);
	}

	/**
	 * 거래처 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ApVendorCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteApVendorCrct(ApVendorCrctVO vo) throws Exception {
		apVendorCrctDAO.deleteApVendorCrct(vo);
	}

	/**
	 * 거래처 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApVendorCrctVO
	 * @return 조회한 거래처 정정
	 * @exception Exception
	 */
	@Override
	public ApVendorCrctVO selectApVendorCrct(ApVendorCrctVO vo) throws Exception {
		ApVendorCrctVO resultVO = apVendorCrctDAO.selectApVendorCrct(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 거래처 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 거래처 정정 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectApVendorCrctList(CmmDefaultVO searchVO) throws Exception {
		return apVendorCrctDAO.selectApVendorCrctList(searchVO);
	}

	/**
	 * 거래처 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 거래처 정정 총 갯수
	 * @exception
	 */
	@Override
	public int selectApVendorCrctListTotCnt(CmmDefaultVO searchVO) {
		return apVendorCrctDAO.selectApVendorCrctListTotCnt(searchVO);
	}

}
