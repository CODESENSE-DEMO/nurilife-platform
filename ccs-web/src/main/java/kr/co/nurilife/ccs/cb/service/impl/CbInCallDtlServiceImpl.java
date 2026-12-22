package kr.co.nurilife.ccs.cb.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.cb.service.CbInCallDtlService;
import kr.co.nurilife.ccs.cb.service.CbInCallDtlVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : CbInCallDtlServiceImpl.java
 * @Description : 인바운드콜 상세 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.11     임재현         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (임재현)
 * @since 2013.09.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("cbInCallDtlService")
public class CbInCallDtlServiceImpl extends EgovAbstractServiceImpl implements CbInCallDtlService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CbInCallDtlServiceImpl.class);

	/** CbInCallDtlDAO */
	@Resource(name = "cbInCallDtlDAO")
	private CbInCallDtlDAO cbInCallDtlDAO;

	/**
	 * 인바운드콜 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CbInCallDtlVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertCbInCallDtl(CbInCallDtlVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		cbInCallDtlDAO.insertCbInCallDtl(vo);
		return vo.getCallNo();
	}

	/**
	 * 인바운드콜 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CbInCallDtlVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateCbInCallDtl(CbInCallDtlVO vo) throws Exception {
		cbInCallDtlDAO.updateCbInCallDtl(vo);
	}

	/**
	 * 인바운드콜 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CbInCallDtlVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteCbInCallDtl(CbInCallDtlVO vo) throws Exception {
		cbInCallDtlDAO.deleteCbInCallDtl(vo);
	}

	/**
	 * 인바운드콜 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbInCallDtlVO
	 * @return 조회한 인바운드콜 상세
	 * @exception Exception
	 */
	@Override
	public CbInCallDtlVO selectCbInCallDtl(CbInCallDtlVO vo) throws Exception {
		CbInCallDtlVO resultVO = cbInCallDtlDAO.selectCbInCallDtl(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 인바운드콜 상세 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 인바운드콜 상세 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectCbInCallDtlList(CmmDefaultVO searchVO) throws Exception {
		return cbInCallDtlDAO.selectCbInCallDtlList(searchVO);
	}

	/**
	 * 인바운드콜 상세 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 인바운드콜 상세 총 갯수
	 * @exception
	 */
	@Override
	public int selectCbInCallDtlListTotCnt(CmmDefaultVO searchVO) {
		return cbInCallDtlDAO.selectCbInCallDtlListTotCnt(searchVO);
	}

}
