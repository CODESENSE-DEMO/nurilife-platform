package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.rq.service.RqLoanReqService;
import kr.co.nurilife.cpt.rq.service.RqLoanReqVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.cpt.rq.service.RqLoanReqFlow;
import kr.co.nurilife.cpt.rq.service.RqLoanReqValidator;

/**
 * @Class Name : RqLoanReqServiceImpl.java
 * @Description : 보험계약대출신청 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.01     이정민         최초생성
 * @ 2020.02.19     강민호         CSR-2020-0036 예외처리 보완
 * @ 2023.01.03     이정민         CSR-2023-0476 권한 체크 추가
 * @ 2024.05.13     최동욱         CSR-2024-0352 페이징 오류 수정
 * @ 2024.11.21     최동욱         CSR-2024-0675 운영 오류 수정
 *
 * @author 누리생명 고객포털 개발팀 (이정민)
 * @since 2018.03.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rqLoanReqService")
public class RqLoanReqServiceImpl extends EgovAbstractServiceImpl implements RqLoanReqService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqLoanReqServiceImpl.class);

	/** RqLoanReqMapper */
	@Resource(name = "rqLoanReqMapper")
	private RqLoanReqMapper rqLoanReqMapper;

	@Resource(name = "rqLoanReqProcMapper")
	private RqLoanReqProcMapper rqLoanReqProcMapper;

	/**
	 * 보험계약대출신청을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RqLoanReqVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRqLoanReq(RqLoanReqVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(RqLoanReqFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		RqLoanReqValidator.check(vo);
		rqLoanReqMapper.registRqLoanReq(vo);
		return vo.getLoanReqNo();
	}

	/**
	 * 보험계약대출신청을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RqLoanReqVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRqLoanReq(RqLoanReqVO vo) throws Exception {
		RqLoanReqVO saved = lock(vo);
		if (!RqLoanReqFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(RqLoanReqFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		RqLoanReqValidator.check(vo);
		rqLoanReqMapper.modifyRqLoanReq(vo);
	}

	/**
	 * 보험계약대출신청을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RqLoanReqVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRqLoanReq(RqLoanReqVO vo) throws Exception {
		RqLoanReqVO saved = lock(vo);
		if (!RqLoanReqFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + RqLoanReqFlow.RULE.stateName(saved.getStatCd()));
		}
		rqLoanReqMapper.removeRqLoanReq(vo);
	}

	/**
	 * 보험계약대출신청을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqLoanReqVO
	 * @return 조회한 보험계약대출신청
	 * @exception Exception
	 */
	@Override
	public RqLoanReqVO retrieveRqLoanReq(RqLoanReqVO vo) throws Exception {
		RqLoanReqVO resultVO = rqLoanReqMapper.retrieveRqLoanReq(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 보험계약대출신청 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험계약대출신청 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRqLoanReqList(CmmDefaultVO searchVO) throws Exception {
		return rqLoanReqMapper.retrieveRqLoanReqList(searchVO);
	}

	/**
	 * 보험계약대출신청 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험계약대출신청 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRqLoanReqListCnt(CmmDefaultVO searchVO) {
		return rqLoanReqMapper.retrieveRqLoanReqListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private RqLoanReqVO lock(RqLoanReqVO vo) throws Exception {
		RqLoanReqVO saved = rqLoanReqProcMapper.selectForUpdate(vo.getLoanReqNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
