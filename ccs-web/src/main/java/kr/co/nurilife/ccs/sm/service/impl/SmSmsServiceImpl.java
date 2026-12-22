package kr.co.nurilife.ccs.sm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.sm.service.SmSmsService;
import kr.co.nurilife.ccs.sm.service.SmSmsVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.ccs.sm.service.SmSmsFlow;
import kr.co.nurilife.ccs.sm.service.SmSmsValidator;

/**
 * @Class Name : SmSmsServiceImpl.java
 * @Description : 문자발송 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.19     황보람         최초생성
 * @ 2024.04.21     황보람         CSR-2024-0357 상품 개정 반영
 * @ 2024.05.10     이정민         CSR-2024-0348 차세대 전환 대응
 *
 * @author 누리생명 콜센터시스템 개발팀 (황보람)
 * @since 2013.09.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("smSmsService")
public class SmSmsServiceImpl extends EgovAbstractServiceImpl implements SmSmsService {

	private static final Logger LOGGER = LoggerFactory.getLogger(SmSmsServiceImpl.class);

	/** SmSmsDAO */
	@Resource(name = "smSmsDAO")
	private SmSmsDAO smSmsDAO;

	@Resource(name = "smSmsProcMapper")
	private SmSmsProcMapper smSmsProcMapper;

	/**
	 * 문자발송을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SmSmsVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertSmSms(SmSmsVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(SmSmsFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		SmSmsValidator.check(vo);
		smSmsDAO.insertSmSms(vo);
		return vo.getSmsNo();
	}

	/**
	 * 문자발송을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SmSmsVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateSmSms(SmSmsVO vo) throws Exception {
		SmSmsVO saved = lock(vo);
		if (!SmSmsFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(SmSmsFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		SmSmsValidator.check(vo);
		smSmsDAO.updateSmSms(vo);
	}

	/**
	 * 문자발송을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SmSmsVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteSmSms(SmSmsVO vo) throws Exception {
		SmSmsVO saved = lock(vo);
		if (!SmSmsFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + SmSmsFlow.RULE.stateName(saved.getStatCd()));
		}
		smSmsDAO.deleteSmSms(vo);
	}

	/**
	 * 문자발송을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmSmsVO
	 * @return 조회한 문자발송
	 * @exception Exception
	 */
	@Override
	public SmSmsVO selectSmSms(SmSmsVO vo) throws Exception {
		SmSmsVO resultVO = smSmsDAO.selectSmSms(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 문자발송 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 문자발송 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectSmSmsList(CmmDefaultVO searchVO) throws Exception {
		return smSmsDAO.selectSmSmsList(searchVO);
	}

	/**
	 * 문자발송 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 문자발송 총 갯수
	 * @exception
	 */
	@Override
	public int selectSmSmsListTotCnt(CmmDefaultVO searchVO) {
		return smSmsDAO.selectSmSmsListTotCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private SmSmsVO lock(SmSmsVO vo) throws Exception {
		SmSmsVO saved = smSmsProcMapper.selectForUpdate(vo.getSmsNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
