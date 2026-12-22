package kr.co.nurilife.fis.ap.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.ap.service.ApVendorService;
import kr.co.nurilife.fis.ap.service.ApVendorVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.fis.ap.service.ApVendorFlow;
import kr.co.nurilife.fis.ap.service.ApVendorValidator;

/**
 * @Class Name : ApVendorServiceImpl.java
 * @Description : 거래처 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.18     최동욱         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (최동욱)
 * @since 2012.04.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("apVendorService")
public class ApVendorServiceImpl extends EgovAbstractServiceImpl implements ApVendorService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ApVendorServiceImpl.class);

	/** ApVendorDAO */
	@Resource(name = "apVendorDAO")
	private ApVendorDAO apVendorDAO;

	@Resource(name = "apVendorProcMapper")
	private ApVendorProcMapper apVendorProcMapper;

	/**
	 * 거래처을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ApVendorVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertApVendor(ApVendorVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(ApVendorFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		ApVendorValidator.check(vo);
		apVendorDAO.insertApVendor(vo);
		return vo.getVendorCd();
	}

	/**
	 * 거래처을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ApVendorVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateApVendor(ApVendorVO vo) throws Exception {
		ApVendorVO saved = lock(vo);
		if (!ApVendorFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(ApVendorFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		ApVendorValidator.check(vo);
		apVendorDAO.updateApVendor(vo);
	}

	/**
	 * 거래처을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ApVendorVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteApVendor(ApVendorVO vo) throws Exception {
		ApVendorVO saved = lock(vo);
		if (!ApVendorFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + ApVendorFlow.RULE.stateName(saved.getStatCd()));
		}
		apVendorDAO.deleteApVendor(vo);
	}

	/**
	 * 거래처을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApVendorVO
	 * @return 조회한 거래처
	 * @exception Exception
	 */
	@Override
	public ApVendorVO selectApVendor(ApVendorVO vo) throws Exception {
		ApVendorVO resultVO = apVendorDAO.selectApVendor(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 거래처 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 거래처 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectApVendorList(CmmDefaultVO searchVO) throws Exception {
		return apVendorDAO.selectApVendorList(searchVO);
	}

	/**
	 * 거래처 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 거래처 총 갯수
	 * @exception
	 */
	@Override
	public int selectApVendorListTotCnt(CmmDefaultVO searchVO) {
		return apVendorDAO.selectApVendorListTotCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private ApVendorVO lock(ApVendorVO vo) throws Exception {
		ApVendorVO saved = apVendorProcMapper.selectForUpdate(vo.getVendorCd());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
