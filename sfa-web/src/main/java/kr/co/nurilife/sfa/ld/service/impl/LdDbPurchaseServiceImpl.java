package kr.co.nurilife.sfa.ld.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ld.service.LdDbPurchaseService;
import kr.co.nurilife.sfa.ld.service.LdDbPurchaseVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.sfa.ld.service.LdDbPurchaseFlow;
import kr.co.nurilife.sfa.ld.service.LdDbPurchaseValidator;

/**
 * @Class Name : LdDbPurchaseServiceImpl.java
 * @Description : DB구매 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.13     한승우         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (한승우)
 * @since 2015.07.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ldDbPurchaseService")
public class LdDbPurchaseServiceImpl extends EgovAbstractServiceImpl implements LdDbPurchaseService {

	private static final Logger LOGGER = LoggerFactory.getLogger(LdDbPurchaseServiceImpl.class);

	/** LdDbPurchaseMapper */
	@Resource(name = "ldDbPurchaseMapper")
	private LdDbPurchaseMapper ldDbPurchaseMapper;

	@Resource(name = "ldDbPurchaseProcMapper")
	private LdDbPurchaseProcMapper ldDbPurchaseProcMapper;

	/**
	 * DB구매을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 LdDbPurchaseVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registLdDbPurchase(LdDbPurchaseVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(LdDbPurchaseFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		LdDbPurchaseValidator.check(vo);
		ldDbPurchaseMapper.registLdDbPurchase(vo);
		return vo.getPurchaseNo();
	}

	/**
	 * DB구매을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 LdDbPurchaseVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyLdDbPurchase(LdDbPurchaseVO vo) throws Exception {
		LdDbPurchaseVO saved = lock(vo);
		if (!LdDbPurchaseFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(LdDbPurchaseFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		LdDbPurchaseValidator.check(vo);
		ldDbPurchaseMapper.modifyLdDbPurchase(vo);
	}

	/**
	 * DB구매을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 LdDbPurchaseVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeLdDbPurchase(LdDbPurchaseVO vo) throws Exception {
		LdDbPurchaseVO saved = lock(vo);
		if (!LdDbPurchaseFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + LdDbPurchaseFlow.RULE.stateName(saved.getStatCd()));
		}
		ldDbPurchaseMapper.removeLdDbPurchase(vo);
	}

	/**
	 * DB구매을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 LdDbPurchaseVO
	 * @return 조회한 DB구매
	 * @exception Exception
	 */
	@Override
	public LdDbPurchaseVO retrieveLdDbPurchase(LdDbPurchaseVO vo) throws Exception {
		LdDbPurchaseVO resultVO = ldDbPurchaseMapper.retrieveLdDbPurchase(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * DB구매 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return DB구매 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveLdDbPurchaseList(CmmDefaultVO searchVO) throws Exception {
		return ldDbPurchaseMapper.retrieveLdDbPurchaseList(searchVO);
	}

	/**
	 * DB구매 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return DB구매 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveLdDbPurchaseListCnt(CmmDefaultVO searchVO) {
		return ldDbPurchaseMapper.retrieveLdDbPurchaseListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private LdDbPurchaseVO lock(LdDbPurchaseVO vo) throws Exception {
		LdDbPurchaseVO saved = ldDbPurchaseProcMapper.selectForUpdate(vo.getPurchaseNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
