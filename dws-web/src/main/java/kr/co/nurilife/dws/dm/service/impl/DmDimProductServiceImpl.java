package kr.co.nurilife.dws.dm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.dm.service.DmDimProductService;
import kr.co.nurilife.dws.dm.service.DmDimProductVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.dws.dm.service.DmDimProductFlow;
import kr.co.nurilife.dws.dm.service.DmDimProductValidator;

/**
 * @Class Name : DmDimProductServiceImpl.java
 * @Description : 상품차원 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.23     이정민         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (이정민)
 * @since 2017.01.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("dmDimProductService")
public class DmDimProductServiceImpl extends EgovAbstractServiceImpl implements DmDimProductService {

	private static final Logger LOGGER = LoggerFactory.getLogger(DmDimProductServiceImpl.class);

	/** DmDimProductMapper */
	@Resource(name = "dmDimProductMapper")
	private DmDimProductMapper dmDimProductMapper;

	@Resource(name = "dmDimProductProcMapper")
	private DmDimProductProcMapper dmDimProductProcMapper;

	/**
	 * 상품차원을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 DmDimProductVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registDmDimProduct(DmDimProductVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(DmDimProductFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		DmDimProductValidator.check(vo);
		dmDimProductMapper.registDmDimProduct(vo);
		return vo.getProdKey();
	}

	/**
	 * 상품차원을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 DmDimProductVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyDmDimProduct(DmDimProductVO vo) throws Exception {
		DmDimProductVO saved = lock(vo);
		if (!DmDimProductFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(DmDimProductFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		DmDimProductValidator.check(vo);
		dmDimProductMapper.modifyDmDimProduct(vo);
	}

	/**
	 * 상품차원을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 DmDimProductVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeDmDimProduct(DmDimProductVO vo) throws Exception {
		DmDimProductVO saved = lock(vo);
		if (!DmDimProductFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + DmDimProductFlow.RULE.stateName(saved.getStatCd()));
		}
		dmDimProductMapper.removeDmDimProduct(vo);
	}

	/**
	 * 상품차원을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DmDimProductVO
	 * @return 조회한 상품차원
	 * @exception Exception
	 */
	@Override
	public DmDimProductVO retrieveDmDimProduct(DmDimProductVO vo) throws Exception {
		DmDimProductVO resultVO = dmDimProductMapper.retrieveDmDimProduct(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 상품차원 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상품차원 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveDmDimProductList(CmmDefaultVO searchVO) throws Exception {
		return dmDimProductMapper.retrieveDmDimProductList(searchVO);
	}

	/**
	 * 상품차원 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상품차원 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveDmDimProductListCnt(CmmDefaultVO searchVO) {
		return dmDimProductMapper.retrieveDmDimProductListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private DmDimProductVO lock(DmDimProductVO vo) throws Exception {
		DmDimProductVO saved = dmDimProductProcMapper.selectForUpdate(vo.getProdKey());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
