package kr.co.nurilife.ccs.sm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.sm.service.SmDmService;
import kr.co.nurilife.ccs.sm.service.SmDmVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.ccs.sm.service.SmDmFlow;
import kr.co.nurilife.ccs.sm.service.SmDmValidator;

/**
 * @Class Name : SmDmServiceImpl.java
 * @Description : 우편발송 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.18     오지은         최초생성
 * @ 2021.07.12     한승우         CSR-2021-0865 조회조건 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (오지은)
 * @since 2013.09.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("smDmService")
public class SmDmServiceImpl extends EgovAbstractServiceImpl implements SmDmService {

	private static final Logger LOGGER = LoggerFactory.getLogger(SmDmServiceImpl.class);

	/** SmDmDAO */
	@Resource(name = "smDmDAO")
	private SmDmDAO smDmDAO;

	@Resource(name = "smDmProcMapper")
	private SmDmProcMapper smDmProcMapper;

	/**
	 * 우편발송을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SmDmVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertSmDm(SmDmVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(SmDmFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		SmDmValidator.check(vo);
		smDmDAO.insertSmDm(vo);
		return vo.getDmNo();
	}

	/**
	 * 우편발송을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SmDmVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateSmDm(SmDmVO vo) throws Exception {
		SmDmVO saved = lock(vo);
		if (!SmDmFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(SmDmFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		SmDmValidator.check(vo);
		smDmDAO.updateSmDm(vo);
	}

	/**
	 * 우편발송을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SmDmVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteSmDm(SmDmVO vo) throws Exception {
		SmDmVO saved = lock(vo);
		if (!SmDmFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + SmDmFlow.RULE.stateName(saved.getStatCd()));
		}
		smDmDAO.deleteSmDm(vo);
	}

	/**
	 * 우편발송을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmDmVO
	 * @return 조회한 우편발송
	 * @exception Exception
	 */
	@Override
	public SmDmVO selectSmDm(SmDmVO vo) throws Exception {
		SmDmVO resultVO = smDmDAO.selectSmDm(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 우편발송 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 우편발송 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectSmDmList(CmmDefaultVO searchVO) throws Exception {
		return smDmDAO.selectSmDmList(searchVO);
	}

	/**
	 * 우편발송 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 우편발송 총 갯수
	 * @exception
	 */
	@Override
	public int selectSmDmListTotCnt(CmmDefaultVO searchVO) {
		return smDmDAO.selectSmDmListTotCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private SmDmVO lock(SmDmVO vo) throws Exception {
		SmDmVO saved = smDmProcMapper.selectForUpdate(vo.getDmNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
