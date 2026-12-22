package kr.co.nurilife.fis.ap.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.ap.service.ApVendorHistService;
import kr.co.nurilife.fis.ap.service.ApVendorHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : ApVendorHistServiceImpl.java
 * @Description : 거래처 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.08     임재현         최초생성
 * @ 2015.02.23     윤태식         CSR-2015-0227 금감원 지적사항 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (임재현)
 * @since 2012.04.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("apVendorHistService")
public class ApVendorHistServiceImpl extends EgovAbstractServiceImpl implements ApVendorHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ApVendorHistServiceImpl.class);

	/** ApVendorHistDAO */
	@Resource(name = "apVendorHistDAO")
	private ApVendorHistDAO apVendorHistDAO;

	/**
	 * 거래처 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ApVendorHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertApVendorHist(ApVendorHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		apVendorHistDAO.insertApVendorHist(vo);
		return vo.getVendorCd();
	}

	/**
	 * 거래처 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ApVendorHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateApVendorHist(ApVendorHistVO vo) throws Exception {
		apVendorHistDAO.updateApVendorHist(vo);
	}

	/**
	 * 거래처 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ApVendorHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteApVendorHist(ApVendorHistVO vo) throws Exception {
		apVendorHistDAO.deleteApVendorHist(vo);
	}

	/**
	 * 거래처 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApVendorHistVO
	 * @return 조회한 거래처 변경이력
	 * @exception Exception
	 */
	@Override
	public ApVendorHistVO selectApVendorHist(ApVendorHistVO vo) throws Exception {
		ApVendorHistVO resultVO = apVendorHistDAO.selectApVendorHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 거래처 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 거래처 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectApVendorHistList(CmmDefaultVO searchVO) throws Exception {
		return apVendorHistDAO.selectApVendorHistList(searchVO);
	}

	/**
	 * 거래처 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 거래처 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int selectApVendorHistListTotCnt(CmmDefaultVO searchVO) {
		return apVendorHistDAO.selectApVendorHistListTotCnt(searchVO);
	}

}
