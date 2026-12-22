package kr.co.nurilife.sfa.cm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.cm.service.CmPromotionHistService;
import kr.co.nurilife.sfa.cm.service.CmPromotionHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : CmPromotionHistServiceImpl.java
 * @Description : 시책 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.04     이정민         최초생성
 * @ 2021.01.08     최동욱         CSR-2021-0745 예외처리 보완
 * @ 2023.03.04     강민호         CSR-2023-0281 금감원 지적사항 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (이정민)
 * @since 2015.07.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("cmPromotionHistService")
public class CmPromotionHistServiceImpl extends EgovAbstractServiceImpl implements CmPromotionHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CmPromotionHistServiceImpl.class);

	/** CmPromotionHistMapper */
	@Resource(name = "cmPromotionHistMapper")
	private CmPromotionHistMapper cmPromotionHistMapper;

	/**
	 * 시책 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CmPromotionHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registCmPromotionHist(CmPromotionHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		cmPromotionHistMapper.registCmPromotionHist(vo);
		return vo.getPromoNo();
	}

	/**
	 * 시책 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CmPromotionHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyCmPromotionHist(CmPromotionHistVO vo) throws Exception {
		cmPromotionHistMapper.modifyCmPromotionHist(vo);
	}

	/**
	 * 시책 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CmPromotionHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeCmPromotionHist(CmPromotionHistVO vo) throws Exception {
		cmPromotionHistMapper.removeCmPromotionHist(vo);
	}

	/**
	 * 시책 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmPromotionHistVO
	 * @return 조회한 시책 변경이력
	 * @exception Exception
	 */
	@Override
	public CmPromotionHistVO retrieveCmPromotionHist(CmPromotionHistVO vo) throws Exception {
		CmPromotionHistVO resultVO = cmPromotionHistMapper.retrieveCmPromotionHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 시책 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 시책 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveCmPromotionHistList(CmmDefaultVO searchVO) throws Exception {
		return cmPromotionHistMapper.retrieveCmPromotionHistList(searchVO);
	}

	/**
	 * 시책 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 시책 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveCmPromotionHistListCnt(CmmDefaultVO searchVO) {
		return cmPromotionHistMapper.retrieveCmPromotionHistListCnt(searchVO);
	}

}
