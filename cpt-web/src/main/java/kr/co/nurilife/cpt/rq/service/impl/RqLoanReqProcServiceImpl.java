package kr.co.nurilife.cpt.rq.service.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.rq.service.RqLoanReqAprvVO;
import kr.co.nurilife.cpt.rq.service.RqLoanReqFlow;
import kr.co.nurilife.cpt.rq.service.RqLoanReqHistVO;
import kr.co.nurilife.cpt.rq.service.RqLoanReqNotiVO;
import kr.co.nurilife.cpt.rq.service.RqLoanReqProcService;
import kr.co.nurilife.cpt.rq.service.RqLoanReqVO;
import kr.co.nurilife.cpt.rq.service.RqLoanReqValidator;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.AmtUtil;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RqLoanReqProcServiceImpl.java
 * @Description : 보험계약대출신청 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.03     최동욱         최초생성
 * @ 2020.02.10     한승우         CSR-2020-0664 검색조건 기본값 변경
 * @ 2021.07.16     한승우         CSR-2021-0235 정렬순서 변경
 * @ 2022.07.25     신미경         CSR-2022-0762 컬럼 추가에 따른 수정
 * @ 2024.06.27     윤태식         CSR-2024-0127 정렬순서 변경
 *
 * @author 누리생명 고객포털 개발팀 (최동욱)
 * @since 2018.03.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rqLoanReqProcService")
public class RqLoanReqProcServiceImpl extends EgovAbstractServiceImpl implements RqLoanReqProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqLoanReqProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 10;

	/** 증빙 첨부가 필요한 기준금액 */
	private static final BigDecimal ATCH_REQUIRED_AMT = new BigDecimal("2000000");

	/** RqLoanReqProcMapper */
	@Resource(name = "rqLoanReqProcMapper")
	private RqLoanReqProcMapper rqLoanReqProcMapper;

	/** RqLoanReqHistMapper */
	@Resource(name = "rqLoanReqHistMapper")
	private RqLoanReqHistMapper rqLoanReqHistMapper;

	/** RqLoanReqNotiMapper */
	@Resource(name = "rqLoanReqNotiMapper")
	private RqLoanReqNotiMapper rqLoanReqNotiMapper;

	/** RqLoanReqAprvMapper */
	@Resource(name = "rqLoanReqAprvMapper")
	private RqLoanReqAprvMapper rqLoanReqAprvMapper;

	@Override
	public void verify(String loanReqNo, LoginVO user, String reasonCn) throws Exception {
		RqLoanReqVO vo = lock(loanReqNo);
		String aftStatCd = RqLoanReqFlow.RULE.next("verify", vo.getStatCd());
		RqLoanReqValidator.check(vo);
		changeStatus(vo, "verify", aftStatCd, user, reasonCn);
	}

	@Override
	public void receive(String loanReqNo, LoginVO user, String reasonCn) throws Exception {
		RqLoanReqVO vo = lock(loanReqNo);
		String aftStatCd = RqLoanReqFlow.RULE.next("receive", vo.getStatCd());
		changeStatus(vo, "receive", aftStatCd, user, reasonCn);
	}

	@Override
	public void supplement(String loanReqNo, LoginVO user, String reasonCn) throws Exception {
		RqLoanReqVO vo = lock(loanReqNo);
		String aftStatCd = RqLoanReqFlow.RULE.next("supplement", vo.getStatCd());
		requireReason(reasonCn, "보완요청");
		changeStatus(vo, "supplement", aftStatCd, user, reasonCn);
	}

	@Override
	public void complete(String loanReqNo, LoginVO user, String reasonCn) throws Exception {
		RqLoanReqVO vo = lock(loanReqNo);
		String aftStatCd = RqLoanReqFlow.RULE.next("complete", vo.getStatCd());
		checkAttachment(vo);
		if (rqLoanReqProcMapper.selectPendingAprvCnt(loanReqNo) > 0) {
			throw new BizRuleException("결재가 끝나지 않은 건입니다.");
		}
		changeStatus(vo, "complete", aftStatCd, user, reasonCn);
	}

	@Override
	public void withdraw(String loanReqNo, LoginVO user, String reasonCn) throws Exception {
		RqLoanReqVO vo = lock(loanReqNo);
		String aftStatCd = RqLoanReqFlow.RULE.next("withdraw", vo.getStatCd());
		requireReason(reasonCn, "신청취소");
		changeStatus(vo, "withdraw", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private RqLoanReqVO lock(String loanReqNo) throws Exception {
		RqLoanReqVO vo = rqLoanReqProcMapper.selectForUpdate(loanReqNo);
		if (vo == null) {
			throw new BizRuleException("보험계약대출신청 정보가 없습니다. 번호: " + loanReqNo);
		}
		return vo;
	}

	private void changeStatus(RqLoanReqVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("loanReqNo", vo.getLoanReqNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (rqLoanReqProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		registNotice(vo, action, aftStatCd, user);
		LOGGER.info("{} {} : {} -> {} by {}", "보험계약대출신청", vo.getLoanReqNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(RqLoanReqVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		RqLoanReqHistVO row = new RqLoanReqHistVO();
		row.setLoanReqNo(vo.getLoanReqNo());
		row.setHistSeq(String.valueOf(rqLoanReqProcMapper.selectNextHistSeq(vo.getLoanReqNo())));
		row.setMemberNm(vo.getMemberNm());
		row.setLimitAmt(vo.getLimitAmt());
		row.setChgTypeCd(RqLoanReqFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(RqLoanReqFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(RqLoanReqFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		rqLoanReqHistMapper.registRqLoanReqHist(row);
	}

	@Override
	public List<?> retrieveHistory(String loanReqNo) throws Exception {
		return rqLoanReqProcMapper.selectHistory(loanReqNo);
	}

	/** 직전 처리자에게 결과를 알린다. 본인이 처리한 건은 보내지 않는다. */
	private void registNotice(RqLoanReqVO vo, String action, String aftStatCd, LoginVO user) throws Exception {
		if (ValidUtil.isEmpty(vo.getProcUserId()) || vo.getProcUserId().equals(user.getUserId())) {
			return;
		}
		RqLoanReqNotiVO row = new RqLoanReqNotiVO();
		row.setLoanReqNo(vo.getLoanReqNo());
		row.setNotiSeq(String.valueOf(rqLoanReqProcMapper.selectNextNotiSeq(vo.getLoanReqNo())));
		row.setMemberNm(vo.getMemberNm());
		row.setLimitAmt(vo.getLimitAmt());
		row.setNotiChannelCd("01");
		row.setNotiTypeCd(RqLoanReqFlow.actionCode(action));
		row.setRecvUserId(vo.getProcUserId());
		row.setNotiTitleNm("[보험계약대출신청] " + RqLoanReqFlow.actionName(action));
		row.setNotiCn(vo.getLoanReqNo() + " 건이 " + RqLoanReqFlow.RULE.stateName(aftStatCd) + " 상태로 바뀌었습니다.");
		row.setSendDt(DtUtil.now());
		row.setReadYn("N");
		row.setSendResultCd("01");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		rqLoanReqNotiMapper.registRqLoanReqNoti(row);
	}

	private void registApproval(RqLoanReqVO vo, LoginVO user, String opinionCn) throws Exception {
		RqLoanReqAprvVO row = new RqLoanReqAprvVO();
		row.setLoanReqNo(vo.getLoanReqNo());
		row.setAprvSeq(String.valueOf(rqLoanReqProcMapper.selectNextAprvSeq(vo.getLoanReqNo())));
		row.setMemberNm(vo.getMemberNm());
		row.setLimitAmt(vo.getLimitAmt());
		row.setAprvStepCd("01");
		row.setReqUserId(user.getUserId());
		row.setReqDt(DtUtil.today());
		row.setAprvStatCd("01");
		row.setAprvOpinionCn(opinionCn);
		row.setDeputyYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		rqLoanReqAprvMapper.registRqLoanReqAprv(row);
	}

	/** 대기 중인 결재를 승인(02)/반려(03)로 바꾼다. */
	private void decide(String loanReqNo, String aprvStatCd, LoginVO user, String opinionCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("loanReqNo", loanReqNo);
		param.put("aprvStatCd", aprvStatCd);
		param.put("userId", user.getUserId());
		param.put("userNm", user.getUserNm());
		param.put("aprvDt", DtUtil.now());
		param.put("opinionCn", opinionCn);
		if (rqLoanReqProcMapper.updateApproval(param) == 0) {
			throw new BizRuleException("대기 중인 결재가 없습니다.");
		}
	}

	@Override
	public void requestApproval(String loanReqNo, LoginVO user, String opinionCn) throws Exception {
		RqLoanReqVO vo = lock(loanReqNo);
		if (rqLoanReqProcMapper.selectPendingAprvCnt(loanReqNo) > 0) {
			throw new BizRuleException("이미 결재 진행 중입니다.");
		}
		registApproval(vo, user, opinionCn);
	}

	@Override
	public void decideApproval(String loanReqNo, boolean approved, LoginVO user, String opinionCn) throws Exception {
		lock(loanReqNo);
		if (user.getUserId().equals(rqLoanReqProcMapper.selectAprvRequester(loanReqNo))) {
			throw new BizRuleException("본인이 올린 결재는 직접 처리할 수 없습니다.");
		}
		if (!approved) {
			requireReason(opinionCn, "반려");
		}
		decide(loanReqNo, approved ? "02" : "03", user, opinionCn);
	}

	/** 기준금액 이상이면 증빙이 있어야 한다. */
	private void checkAttachment(RqLoanReqVO vo) throws Exception {
		if (AmtUtil.toDec(vo.getLimitAmt()).compareTo(ATCH_REQUIRED_AMT) >= 0 && rqLoanReqProcMapper.selectAtchCnt(vo.getLoanReqNo()) == 0) {
			throw new BizRuleException("대출가능금액 " + AmtUtil.format(ATCH_REQUIRED_AMT.toPlainString()) + "원 이상은 증빙 첨부가 필요합니다.");
		}
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return rqLoanReqProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<RqLoanReqVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", RqLoanReqFlow.openStates());
		return rqLoanReqProcMapper.selectOverdue(param);
	}

	@Override
	public List<RqLoanReqVO> retrieveForExport(String stdDt) throws Exception {
		return rqLoanReqProcMapper.selectForExport(stdDt);
	}
}
