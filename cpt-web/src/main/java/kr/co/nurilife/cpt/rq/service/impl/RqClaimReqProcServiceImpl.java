package kr.co.nurilife.cpt.rq.service.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.rq.service.RqClaimReqAprvVO;
import kr.co.nurilife.cpt.rq.service.RqClaimReqFlow;
import kr.co.nurilife.cpt.rq.service.RqClaimReqHistVO;
import kr.co.nurilife.cpt.rq.service.RqClaimReqNotiVO;
import kr.co.nurilife.cpt.rq.service.RqClaimReqProcService;
import kr.co.nurilife.cpt.rq.service.RqClaimReqVO;
import kr.co.nurilife.cpt.rq.service.RqClaimReqValidator;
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
 * @Class Name : RqClaimReqProcServiceImpl.java
 * @Description : 보험금청구 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.05     오지은         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (오지은)
 * @since 2018.03.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rqClaimReqProcService")
public class RqClaimReqProcServiceImpl extends EgovAbstractServiceImpl implements RqClaimReqProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqClaimReqProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 10;

	/** 증빙 첨부가 필요한 기준금액 */
	private static final BigDecimal ATCH_REQUIRED_AMT = new BigDecimal("2000000");

	/** RqClaimReqProcMapper */
	@Resource(name = "rqClaimReqProcMapper")
	private RqClaimReqProcMapper rqClaimReqProcMapper;

	/** RqClaimReqHistMapper */
	@Resource(name = "rqClaimReqHistMapper")
	private RqClaimReqHistMapper rqClaimReqHistMapper;

	/** RqClaimReqNotiMapper */
	@Resource(name = "rqClaimReqNotiMapper")
	private RqClaimReqNotiMapper rqClaimReqNotiMapper;

	/** RqClaimReqAprvMapper */
	@Resource(name = "rqClaimReqAprvMapper")
	private RqClaimReqAprvMapper rqClaimReqAprvMapper;

	@Override
	public void verify(String claimReqNo, LoginVO user, String reasonCn) throws Exception {
		RqClaimReqVO vo = lock(claimReqNo);
		String aftStatCd = RqClaimReqFlow.RULE.next("verify", vo.getStatCd());
		RqClaimReqValidator.check(vo);
		changeStatus(vo, "verify", aftStatCd, user, reasonCn);
	}

	@Override
	public void receive(String claimReqNo, LoginVO user, String reasonCn) throws Exception {
		RqClaimReqVO vo = lock(claimReqNo);
		String aftStatCd = RqClaimReqFlow.RULE.next("receive", vo.getStatCd());
		changeStatus(vo, "receive", aftStatCd, user, reasonCn);
	}

	@Override
	public void supplement(String claimReqNo, LoginVO user, String reasonCn) throws Exception {
		RqClaimReqVO vo = lock(claimReqNo);
		String aftStatCd = RqClaimReqFlow.RULE.next("supplement", vo.getStatCd());
		requireReason(reasonCn, "보완요청");
		changeStatus(vo, "supplement", aftStatCd, user, reasonCn);
	}

	@Override
	public void complete(String claimReqNo, LoginVO user, String reasonCn) throws Exception {
		RqClaimReqVO vo = lock(claimReqNo);
		String aftStatCd = RqClaimReqFlow.RULE.next("complete", vo.getStatCd());
		checkAttachment(vo);
		if (rqClaimReqProcMapper.selectPendingAprvCnt(claimReqNo) > 0) {
			throw new BizRuleException("결재가 끝나지 않은 건입니다.");
		}
		changeStatus(vo, "complete", aftStatCd, user, reasonCn);
	}

	@Override
	public void withdraw(String claimReqNo, LoginVO user, String reasonCn) throws Exception {
		RqClaimReqVO vo = lock(claimReqNo);
		String aftStatCd = RqClaimReqFlow.RULE.next("withdraw", vo.getStatCd());
		requireReason(reasonCn, "신청취소");
		changeStatus(vo, "withdraw", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private RqClaimReqVO lock(String claimReqNo) throws Exception {
		RqClaimReqVO vo = rqClaimReqProcMapper.selectForUpdate(claimReqNo);
		if (vo == null) {
			throw new BizRuleException("보험금청구 정보가 없습니다. 번호: " + claimReqNo);
		}
		return vo;
	}

	private void changeStatus(RqClaimReqVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("claimReqNo", vo.getClaimReqNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (rqClaimReqProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		registNotice(vo, action, aftStatCd, user);
		LOGGER.info("{} {} : {} -> {} by {}", "보험금청구", vo.getClaimReqNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(RqClaimReqVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		RqClaimReqHistVO row = new RqClaimReqHistVO();
		row.setClaimReqNo(vo.getClaimReqNo());
		row.setHistSeq(String.valueOf(rqClaimReqProcMapper.selectNextHistSeq(vo.getClaimReqNo())));
		row.setInsuredNm(vo.getInsuredNm());
		row.setClaimAmt(vo.getClaimAmt());
		row.setChgTypeCd(RqClaimReqFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(RqClaimReqFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(RqClaimReqFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		rqClaimReqHistMapper.registRqClaimReqHist(row);
	}

	@Override
	public List<?> retrieveHistory(String claimReqNo) throws Exception {
		return rqClaimReqProcMapper.selectHistory(claimReqNo);
	}

	/** 직전 처리자에게 결과를 알린다. 본인이 처리한 건은 보내지 않는다. */
	private void registNotice(RqClaimReqVO vo, String action, String aftStatCd, LoginVO user) throws Exception {
		if (ValidUtil.isEmpty(vo.getProcUserId()) || vo.getProcUserId().equals(user.getUserId())) {
			return;
		}
		RqClaimReqNotiVO row = new RqClaimReqNotiVO();
		row.setClaimReqNo(vo.getClaimReqNo());
		row.setNotiSeq(String.valueOf(rqClaimReqProcMapper.selectNextNotiSeq(vo.getClaimReqNo())));
		row.setInsuredNm(vo.getInsuredNm());
		row.setClaimAmt(vo.getClaimAmt());
		row.setNotiChannelCd("01");
		row.setNotiTypeCd(RqClaimReqFlow.actionCode(action));
		row.setRecvUserId(vo.getProcUserId());
		row.setNotiTitleNm("[보험금청구] " + RqClaimReqFlow.actionName(action));
		row.setNotiCn(vo.getClaimReqNo() + " 건이 " + RqClaimReqFlow.RULE.stateName(aftStatCd) + " 상태로 바뀌었습니다.");
		row.setSendDt(DtUtil.now());
		row.setReadYn("N");
		row.setSendResultCd("01");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		rqClaimReqNotiMapper.registRqClaimReqNoti(row);
	}

	private void registApproval(RqClaimReqVO vo, LoginVO user, String opinionCn) throws Exception {
		RqClaimReqAprvVO row = new RqClaimReqAprvVO();
		row.setClaimReqNo(vo.getClaimReqNo());
		row.setAprvSeq(String.valueOf(rqClaimReqProcMapper.selectNextAprvSeq(vo.getClaimReqNo())));
		row.setInsuredNm(vo.getInsuredNm());
		row.setClaimAmt(vo.getClaimAmt());
		row.setAprvStepCd("01");
		row.setReqUserId(user.getUserId());
		row.setReqDt(DtUtil.today());
		row.setAprvStatCd("01");
		row.setAprvOpinionCn(opinionCn);
		row.setDeputyYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		rqClaimReqAprvMapper.registRqClaimReqAprv(row);
	}

	/** 대기 중인 결재를 승인(02)/반려(03)로 바꾼다. */
	private void decide(String claimReqNo, String aprvStatCd, LoginVO user, String opinionCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("claimReqNo", claimReqNo);
		param.put("aprvStatCd", aprvStatCd);
		param.put("userId", user.getUserId());
		param.put("userNm", user.getUserNm());
		param.put("aprvDt", DtUtil.now());
		param.put("opinionCn", opinionCn);
		if (rqClaimReqProcMapper.updateApproval(param) == 0) {
			throw new BizRuleException("대기 중인 결재가 없습니다.");
		}
	}

	@Override
	public void requestApproval(String claimReqNo, LoginVO user, String opinionCn) throws Exception {
		RqClaimReqVO vo = lock(claimReqNo);
		if (rqClaimReqProcMapper.selectPendingAprvCnt(claimReqNo) > 0) {
			throw new BizRuleException("이미 결재 진행 중입니다.");
		}
		registApproval(vo, user, opinionCn);
	}

	@Override
	public void decideApproval(String claimReqNo, boolean approved, LoginVO user, String opinionCn) throws Exception {
		lock(claimReqNo);
		if (user.getUserId().equals(rqClaimReqProcMapper.selectAprvRequester(claimReqNo))) {
			throw new BizRuleException("본인이 올린 결재는 직접 처리할 수 없습니다.");
		}
		if (!approved) {
			requireReason(opinionCn, "반려");
		}
		decide(claimReqNo, approved ? "02" : "03", user, opinionCn);
	}

	/** 기준금액 이상이면 증빙이 있어야 한다. */
	private void checkAttachment(RqClaimReqVO vo) throws Exception {
		if (AmtUtil.toDec(vo.getClaimAmt()).compareTo(ATCH_REQUIRED_AMT) >= 0 && rqClaimReqProcMapper.selectAtchCnt(vo.getClaimReqNo()) == 0) {
			throw new BizRuleException("청구금액 " + AmtUtil.format(ATCH_REQUIRED_AMT.toPlainString()) + "원 이상은 증빙 첨부가 필요합니다.");
		}
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return rqClaimReqProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<RqClaimReqVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", RqClaimReqFlow.openStates());
		return rqClaimReqProcMapper.selectOverdue(param);
	}

	@Override
	public List<RqClaimReqVO> retrieveForExport(String stdDt) throws Exception {
		return rqClaimReqProcMapper.selectForExport(stdDt);
	}
}
