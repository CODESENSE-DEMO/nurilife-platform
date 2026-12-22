package kr.co.nurilife.ccs.cb.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.cb.service.CbOutCallHistService;
import kr.co.nurilife.ccs.cb.service.CbOutCallHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : CbOutCallHistServiceImpl.java
 * @Description : 아웃바운드콜 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.26     윤태식         최초생성
 * @ 2017.07.01     강민호         CSR-2017-0148 성능 개선(인덱스 힌트 추가)
 * @ 2018.01.20     강민호         CSR-2018-0730 컬럼 추가에 따른 수정
 * @ 2018.10.04     이정민         CSR-2018-0506 컬럼 추가에 따른 수정
 * @ 2021.04.05     조은비         CSR-2021-0129 권한 체크 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (윤태식)
 * @since 2013.09.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("cbOutCallHistService")
public class CbOutCallHistServiceImpl extends EgovAbstractServiceImpl implements CbOutCallHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CbOutCallHistServiceImpl.class);

	/** CbOutCallHistDAO */
	@Resource(name = "cbOutCallHistDAO")
	private CbOutCallHistDAO cbOutCallHistDAO;

	/**
	 * 아웃바운드콜 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CbOutCallHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertCbOutCallHist(CbOutCallHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		cbOutCallHistDAO.insertCbOutCallHist(vo);
		return vo.getOutCallNo();
	}

	/**
	 * 아웃바운드콜 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CbOutCallHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateCbOutCallHist(CbOutCallHistVO vo) throws Exception {
		cbOutCallHistDAO.updateCbOutCallHist(vo);
	}

	/**
	 * 아웃바운드콜 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CbOutCallHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteCbOutCallHist(CbOutCallHistVO vo) throws Exception {
		cbOutCallHistDAO.deleteCbOutCallHist(vo);
	}

	/**
	 * 아웃바운드콜 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbOutCallHistVO
	 * @return 조회한 아웃바운드콜 변경이력
	 * @exception Exception
	 */
	@Override
	public CbOutCallHistVO selectCbOutCallHist(CbOutCallHistVO vo) throws Exception {
		CbOutCallHistVO resultVO = cbOutCallHistDAO.selectCbOutCallHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 아웃바운드콜 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 아웃바운드콜 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectCbOutCallHistList(CmmDefaultVO searchVO) throws Exception {
		return cbOutCallHistDAO.selectCbOutCallHistList(searchVO);
	}

	/**
	 * 아웃바운드콜 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 아웃바운드콜 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int selectCbOutCallHistListTotCnt(CmmDefaultVO searchVO) {
		return cbOutCallHistDAO.selectCbOutCallHistListTotCnt(searchVO);
	}

}
