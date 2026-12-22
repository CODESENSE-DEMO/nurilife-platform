package kr.co.nurilife.dws.dm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.dm.service.DmDimCustomerService;
import kr.co.nurilife.dws.dm.service.DmDimCustomerVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.dws.dm.service.DmDimCustomerFlow;
import kr.co.nurilife.dws.dm.service.DmDimCustomerValidator;

/**
 * @Class Name : DmDimCustomerServiceImpl.java
 * @Description : 고객차원 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.26     박지영         최초생성
 * @ 2020.04.02     박지영         CSR-2020-0795 상품 개정 반영
 *
 * @author 누리생명 정보계시스템 개발팀 (박지영)
 * @since 2017.01.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("dmDimCustomerService")
public class DmDimCustomerServiceImpl extends EgovAbstractServiceImpl implements DmDimCustomerService {

	private static final Logger LOGGER = LoggerFactory.getLogger(DmDimCustomerServiceImpl.class);

	/** DmDimCustomerMapper */
	@Resource(name = "dmDimCustomerMapper")
	private DmDimCustomerMapper dmDimCustomerMapper;

	@Resource(name = "dmDimCustomerProcMapper")
	private DmDimCustomerProcMapper dmDimCustomerProcMapper;

	/**
	 * 고객차원을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 DmDimCustomerVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registDmDimCustomer(DmDimCustomerVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(DmDimCustomerFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		DmDimCustomerValidator.check(vo);
		dmDimCustomerMapper.registDmDimCustomer(vo);
		return vo.getCustKey();
	}

	/**
	 * 고객차원을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 DmDimCustomerVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyDmDimCustomer(DmDimCustomerVO vo) throws Exception {
		DmDimCustomerVO saved = lock(vo);
		if (!DmDimCustomerFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(DmDimCustomerFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		DmDimCustomerValidator.check(vo);
		dmDimCustomerMapper.modifyDmDimCustomer(vo);
	}

	/**
	 * 고객차원을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 DmDimCustomerVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeDmDimCustomer(DmDimCustomerVO vo) throws Exception {
		DmDimCustomerVO saved = lock(vo);
		if (!DmDimCustomerFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + DmDimCustomerFlow.RULE.stateName(saved.getStatCd()));
		}
		dmDimCustomerMapper.removeDmDimCustomer(vo);
	}

	/**
	 * 고객차원을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DmDimCustomerVO
	 * @return 조회한 고객차원
	 * @exception Exception
	 */
	@Override
	public DmDimCustomerVO retrieveDmDimCustomer(DmDimCustomerVO vo) throws Exception {
		DmDimCustomerVO resultVO = dmDimCustomerMapper.retrieveDmDimCustomer(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 고객차원 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객차원 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveDmDimCustomerList(CmmDefaultVO searchVO) throws Exception {
		return dmDimCustomerMapper.retrieveDmDimCustomerList(searchVO);
	}

	/**
	 * 고객차원 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객차원 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveDmDimCustomerListCnt(CmmDefaultVO searchVO) {
		return dmDimCustomerMapper.retrieveDmDimCustomerListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private DmDimCustomerVO lock(DmDimCustomerVO vo) throws Exception {
		DmDimCustomerVO saved = dmDimCustomerProcMapper.selectForUpdate(vo.getCustKey());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
