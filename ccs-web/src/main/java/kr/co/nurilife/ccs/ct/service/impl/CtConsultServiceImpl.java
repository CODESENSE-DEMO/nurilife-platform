package kr.co.nurilife.ccs.ct.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ct.service.CtConsultService;
import kr.co.nurilife.ccs.ct.service.CtConsultVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.ccs.ct.service.CtConsultFlow;
import kr.co.nurilife.ccs.ct.service.CtConsultValidator;

/**
 * @Class Name : CtConsultServiceImpl.java
 * @Description : 상담이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.01     장혜린         최초생성
 * @ 2018.01.05     윤태식         CSR-2018-0884 조회조건 추가
 * @ 2022.08.03     황보람         CSR-2022-0197 페이징 오류 수정
 * @ 2024.08.03     강민호         CSR-2024-0046 권한 체크 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (장혜린)
 * @since 2013.09.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ctConsultService")
public class CtConsultServiceImpl extends EgovAbstractServiceImpl implements CtConsultService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CtConsultServiceImpl.class);

	/** CtConsultDAO */
	@Resource(name = "ctConsultDAO")
	private CtConsultDAO ctConsultDAO;

	@Resource(name = "ctConsultProcMapper")
	private CtConsultProcMapper ctConsultProcMapper;

	/**
	 * 상담이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtConsultVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertCtConsult(CtConsultVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(CtConsultFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		CtConsultValidator.check(vo);
		ctConsultDAO.insertCtConsult(vo);
		return vo.getConsultNo();
	}

	/**
	 * 상담이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtConsultVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateCtConsult(CtConsultVO vo) throws Exception {
		CtConsultVO saved = lock(vo);
		if (!CtConsultFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(CtConsultFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		CtConsultValidator.check(vo);
		ctConsultDAO.updateCtConsult(vo);
	}

	/**
	 * 상담이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtConsultVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteCtConsult(CtConsultVO vo) throws Exception {
		CtConsultVO saved = lock(vo);
		if (!CtConsultFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + CtConsultFlow.RULE.stateName(saved.getStatCd()));
		}
		ctConsultDAO.deleteCtConsult(vo);
	}

	/**
	 * 상담이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtConsultVO
	 * @return 조회한 상담이력
	 * @exception Exception
	 */
	@Override
	public CtConsultVO selectCtConsult(CtConsultVO vo) throws Exception {
		CtConsultVO resultVO = ctConsultDAO.selectCtConsult(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 상담이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectCtConsultList(CmmDefaultVO searchVO) throws Exception {
		return ctConsultDAO.selectCtConsultList(searchVO);
	}

	/**
	 * 상담이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담이력 총 갯수
	 * @exception
	 */
	@Override
	public int selectCtConsultListTotCnt(CmmDefaultVO searchVO) {
		return ctConsultDAO.selectCtConsultListTotCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private CtConsultVO lock(CtConsultVO vo) throws Exception {
		CtConsultVO saved = ctConsultProcMapper.selectForUpdate(vo.getConsultNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
