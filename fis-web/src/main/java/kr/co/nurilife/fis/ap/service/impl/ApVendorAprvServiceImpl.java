package kr.co.nurilife.fis.ap.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.ap.service.ApVendorAprvService;
import kr.co.nurilife.fis.ap.service.ApVendorAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : ApVendorAprvServiceImpl.java
 * @Description : 거래처 결재 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.22     최동욱         최초생성
 * @ 2013.02.08     임재현         CSR-2013-0310 금감원 지적사항 반영
 * @ 2013.12.13     오지은         CSR-2013-0453 화면 항목 변경
 * @ 2016.08.11     조은비         CSR-2016-0178 개인정보 마스킹 적용
 * @ 2021.10.13     한승우         CSR-2021-0502 권한 체크 추가
 *
 * @author 누리생명 회계·결산시스템 개발팀 (최동욱)
 * @since 2012.04.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("apVendorAprvService")
public class ApVendorAprvServiceImpl extends EgovAbstractServiceImpl implements ApVendorAprvService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ApVendorAprvServiceImpl.class);

	/** ApVendorAprvDAO */
	@Resource(name = "apVendorAprvDAO")
	private ApVendorAprvDAO apVendorAprvDAO;

	/**
	 * 거래처 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ApVendorAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertApVendorAprv(ApVendorAprvVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		apVendorAprvDAO.insertApVendorAprv(vo);
		return vo.getVendorCd();
	}

	/**
	 * 거래처 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ApVendorAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateApVendorAprv(ApVendorAprvVO vo) throws Exception {
		apVendorAprvDAO.updateApVendorAprv(vo);
	}

	/**
	 * 거래처 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ApVendorAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteApVendorAprv(ApVendorAprvVO vo) throws Exception {
		apVendorAprvDAO.deleteApVendorAprv(vo);
	}

	/**
	 * 거래처 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApVendorAprvVO
	 * @return 조회한 거래처 결재
	 * @exception Exception
	 */
	@Override
	public ApVendorAprvVO selectApVendorAprv(ApVendorAprvVO vo) throws Exception {
		ApVendorAprvVO resultVO = apVendorAprvDAO.selectApVendorAprv(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 거래처 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 거래처 결재 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectApVendorAprvList(CmmDefaultVO searchVO) throws Exception {
		return apVendorAprvDAO.selectApVendorAprvList(searchVO);
	}

	/**
	 * 거래처 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 거래처 결재 총 갯수
	 * @exception
	 */
	@Override
	public int selectApVendorAprvListTotCnt(CmmDefaultVO searchVO) {
		return apVendorAprvDAO.selectApVendorAprvListTotCnt(searchVO);
	}

}
