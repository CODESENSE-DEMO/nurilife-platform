package kr.co.nurilife.sfa.cm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.cm.service.CmPromotionAprvService;
import kr.co.nurilife.sfa.cm.service.CmPromotionAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : CmPromotionAprvServiceImpl.java
 * @Description : 시책 결재 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.09     오지은         최초생성
 * @ 2021.02.13     김성훈         CSR-2021-0115 검색조건 기본값 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (오지은)
 * @since 2015.07.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("cmPromotionAprvService")
public class CmPromotionAprvServiceImpl extends EgovAbstractServiceImpl implements CmPromotionAprvService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CmPromotionAprvServiceImpl.class);

	/** CmPromotionAprvMapper */
	@Resource(name = "cmPromotionAprvMapper")
	private CmPromotionAprvMapper cmPromotionAprvMapper;

	/**
	 * 시책 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CmPromotionAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registCmPromotionAprv(CmPromotionAprvVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		cmPromotionAprvMapper.registCmPromotionAprv(vo);
		return vo.getPromoNo();
	}

	/**
	 * 시책 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CmPromotionAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyCmPromotionAprv(CmPromotionAprvVO vo) throws Exception {
		cmPromotionAprvMapper.modifyCmPromotionAprv(vo);
	}

	/**
	 * 시책 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CmPromotionAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeCmPromotionAprv(CmPromotionAprvVO vo) throws Exception {
		cmPromotionAprvMapper.removeCmPromotionAprv(vo);
	}

	/**
	 * 시책 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmPromotionAprvVO
	 * @return 조회한 시책 결재
	 * @exception Exception
	 */
	@Override
	public CmPromotionAprvVO retrieveCmPromotionAprv(CmPromotionAprvVO vo) throws Exception {
		CmPromotionAprvVO resultVO = cmPromotionAprvMapper.retrieveCmPromotionAprv(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 시책 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 시책 결재 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveCmPromotionAprvList(CmmDefaultVO searchVO) throws Exception {
		return cmPromotionAprvMapper.retrieveCmPromotionAprvList(searchVO);
	}

	/**
	 * 시책 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 시책 결재 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveCmPromotionAprvListCnt(CmmDefaultVO searchVO) {
		return cmPromotionAprvMapper.retrieveCmPromotionAprvListCnt(searchVO);
	}

}
