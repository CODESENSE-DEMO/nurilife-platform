package kr.co.nurilife.fis.ap.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.ap.service.ApPayReqAprvService;
import kr.co.nurilife.fis.ap.service.ApPayReqAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : ApPayReqAprvServiceImpl.java
 * @Description : 지급요청 결재 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.21     이정민         최초생성
 * @ 2016.10.03     오지은         CSR-2016-0449 검색조건 기본값 변경
 * @ 2017.04.24     한승우         CSR-2017-0237 신규 상품 대응
 * @ 2022.11.19     윤태식         CSR-2022-0670 신규 상품 대응
 *
 * @author 누리생명 회계·결산시스템 개발팀 (이정민)
 * @since 2012.04.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("apPayReqAprvService")
public class ApPayReqAprvServiceImpl extends EgovAbstractServiceImpl implements ApPayReqAprvService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ApPayReqAprvServiceImpl.class);

	/** ApPayReqAprvDAO */
	@Resource(name = "apPayReqAprvDAO")
	private ApPayReqAprvDAO apPayReqAprvDAO;

	/**
	 * 지급요청 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ApPayReqAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertApPayReqAprv(ApPayReqAprvVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		apPayReqAprvDAO.insertApPayReqAprv(vo);
		return vo.getPayReqNo();
	}

	/**
	 * 지급요청 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ApPayReqAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateApPayReqAprv(ApPayReqAprvVO vo) throws Exception {
		apPayReqAprvDAO.updateApPayReqAprv(vo);
	}

	/**
	 * 지급요청 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ApPayReqAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteApPayReqAprv(ApPayReqAprvVO vo) throws Exception {
		apPayReqAprvDAO.deleteApPayReqAprv(vo);
	}

	/**
	 * 지급요청 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApPayReqAprvVO
	 * @return 조회한 지급요청 결재
	 * @exception Exception
	 */
	@Override
	public ApPayReqAprvVO selectApPayReqAprv(ApPayReqAprvVO vo) throws Exception {
		ApPayReqAprvVO resultVO = apPayReqAprvDAO.selectApPayReqAprv(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 지급요청 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지급요청 결재 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectApPayReqAprvList(CmmDefaultVO searchVO) throws Exception {
		return apPayReqAprvDAO.selectApPayReqAprvList(searchVO);
	}

	/**
	 * 지급요청 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지급요청 결재 총 갯수
	 * @exception
	 */
	@Override
	public int selectApPayReqAprvListTotCnt(CmmDefaultVO searchVO) {
		return apPayReqAprvDAO.selectApPayReqAprvListTotCnt(searchVO);
	}

}
