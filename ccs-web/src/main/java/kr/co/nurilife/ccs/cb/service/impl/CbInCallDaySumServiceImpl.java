package kr.co.nurilife.ccs.cb.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.cb.service.CbInCallDaySumService;
import kr.co.nurilife.ccs.cb.service.CbInCallDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : CbInCallDaySumServiceImpl.java
 * @Description : 인바운드콜 일집계 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.14     한승우         최초생성
 * @ 2014.11.28     권혁진         CSR-2014-0413 페이징 오류 수정
 * @ 2022.03.03     이정민         CSR-2022-0813 권한 체크 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (한승우)
 * @since 2013.09.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("cbInCallDaySumService")
public class CbInCallDaySumServiceImpl extends EgovAbstractServiceImpl implements CbInCallDaySumService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CbInCallDaySumServiceImpl.class);

	/** CbInCallDaySumDAO */
	@Resource(name = "cbInCallDaySumDAO")
	private CbInCallDaySumDAO cbInCallDaySumDAO;

	/**
	 * 인바운드콜 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CbInCallDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertCbInCallDaySum(CbInCallDaySumVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		cbInCallDaySumDAO.insertCbInCallDaySum(vo);
		return vo.getSumDt();
	}

	/**
	 * 인바운드콜 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CbInCallDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateCbInCallDaySum(CbInCallDaySumVO vo) throws Exception {
		cbInCallDaySumDAO.updateCbInCallDaySum(vo);
	}

	/**
	 * 인바운드콜 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CbInCallDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteCbInCallDaySum(CbInCallDaySumVO vo) throws Exception {
		cbInCallDaySumDAO.deleteCbInCallDaySum(vo);
	}

	/**
	 * 인바운드콜 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbInCallDaySumVO
	 * @return 조회한 인바운드콜 일집계
	 * @exception Exception
	 */
	@Override
	public CbInCallDaySumVO selectCbInCallDaySum(CbInCallDaySumVO vo) throws Exception {
		CbInCallDaySumVO resultVO = cbInCallDaySumDAO.selectCbInCallDaySum(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 인바운드콜 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 인바운드콜 일집계 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectCbInCallDaySumList(CmmDefaultVO searchVO) throws Exception {
		return cbInCallDaySumDAO.selectCbInCallDaySumList(searchVO);
	}

	/**
	 * 인바운드콜 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 인바운드콜 일집계 총 갯수
	 * @exception
	 */
	@Override
	public int selectCbInCallDaySumListTotCnt(CmmDefaultVO searchVO) {
		return cbInCallDaySumDAO.selectCbInCallDaySumListTotCnt(searchVO);
	}

}
