package kr.co.nurilife.cpt.sc.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.sc.service.ScOtpIssueService;
import kr.co.nurilife.cpt.sc.service.ScOtpIssueVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.cpt.sc.service.ScOtpIssueFlow;
import kr.co.nurilife.cpt.sc.service.ScOtpIssueValidator;

/**
 * @Class Name : ScOtpIssueServiceImpl.java
 * @Description : 인증번호발급 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.17     정수진         최초생성
 * @ 2021.02.28     이정민         CSR-2021-0427 정렬순서 변경
 * @ 2022.07.21     강민호         CSR-2022-0460 금감원 지적사항 반영
 * @ 2024.06.10     한승우         CSR-2024-0317 검색조건 기본값 변경
 *
 * @author 누리생명 고객포털 개발팀 (정수진)
 * @since 2018.03.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("scOtpIssueService")
public class ScOtpIssueServiceImpl extends EgovAbstractServiceImpl implements ScOtpIssueService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ScOtpIssueServiceImpl.class);

	/** ScOtpIssueMapper */
	@Resource(name = "scOtpIssueMapper")
	private ScOtpIssueMapper scOtpIssueMapper;

	@Resource(name = "scOtpIssueProcMapper")
	private ScOtpIssueProcMapper scOtpIssueProcMapper;

	/**
	 * 인증번호발급을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ScOtpIssueVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registScOtpIssue(ScOtpIssueVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(ScOtpIssueFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		ScOtpIssueValidator.check(vo);
		scOtpIssueMapper.registScOtpIssue(vo);
		return vo.getOtpNo();
	}

	/**
	 * 인증번호발급을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ScOtpIssueVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyScOtpIssue(ScOtpIssueVO vo) throws Exception {
		ScOtpIssueVO saved = lock(vo);
		if (!ScOtpIssueFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(ScOtpIssueFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		ScOtpIssueValidator.check(vo);
		scOtpIssueMapper.modifyScOtpIssue(vo);
	}

	/**
	 * 인증번호발급을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ScOtpIssueVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeScOtpIssue(ScOtpIssueVO vo) throws Exception {
		ScOtpIssueVO saved = lock(vo);
		if (!ScOtpIssueFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + ScOtpIssueFlow.RULE.stateName(saved.getStatCd()));
		}
		scOtpIssueMapper.removeScOtpIssue(vo);
	}

	/**
	 * 인증번호발급을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ScOtpIssueVO
	 * @return 조회한 인증번호발급
	 * @exception Exception
	 */
	@Override
	public ScOtpIssueVO retrieveScOtpIssue(ScOtpIssueVO vo) throws Exception {
		ScOtpIssueVO resultVO = scOtpIssueMapper.retrieveScOtpIssue(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 인증번호발급 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 인증번호발급 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveScOtpIssueList(CmmDefaultVO searchVO) throws Exception {
		return scOtpIssueMapper.retrieveScOtpIssueList(searchVO);
	}

	/**
	 * 인증번호발급 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 인증번호발급 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveScOtpIssueListCnt(CmmDefaultVO searchVO) {
		return scOtpIssueMapper.retrieveScOtpIssueListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private ScOtpIssueVO lock(ScOtpIssueVO vo) throws Exception {
		ScOtpIssueVO saved = scOtpIssueProcMapper.selectForUpdate(vo.getOtpNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
