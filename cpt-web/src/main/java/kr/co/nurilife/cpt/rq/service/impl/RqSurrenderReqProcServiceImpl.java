package kr.co.nurilife.cpt.rq.service.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.rq.service.RqSurrenderReqAprvVO;
import kr.co.nurilife.cpt.rq.service.RqSurrenderReqFlow;
import kr.co.nurilife.cpt.rq.service.RqSurrenderReqHistVO;
import kr.co.nurilife.cpt.rq.service.RqSurrenderReqNotiVO;
import kr.co.nurilife.cpt.rq.service.RqSurrenderReqProcService;
import kr.co.nurilife.cpt.rq.service.RqSurrenderReqVO;
import kr.co.nurilife.cpt.rq.service.RqSurrenderReqValidator;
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
 * @Class Name : RqSurrenderReqProcServiceImpl.java
 * @Description : 해약신청 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.01     임재현         최초생성
 * @ 2019.03.06     권혁진         CSR-2019-0030 신규 상품 대응
 * @ 2022.05.20     이정민         CSR-2022-0028 금감원 지적사항 반영
 * @ 2022.09.21     윤태식         CSR-2022-0153 차세대 전환 대응
 *
 * @author 누리생명 고객포털 개발팀 (임재현)
 * @since 2018.03.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rqSurrenderReqProcService")
public class RqSurrenderReqProcServiceImpl extends EgovAbstractServiceImpl implements RqSurrenderReqProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqSurrenderReqProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 10;

	/** 증빙 첨부가 필요한 기준금액 */
	private static final BigDecimal ATCH_REQUIRED_AMT = new BigDecimal("2000000");

	/** RqSurrenderReqProcMapper */
	@Resource(name = "rqSurrenderReqProcMapper")
	private RqSurrenderReqProcMapper rqSurrenderReqProcMapper;

	/** RqSurrenderReqHistMapper */
	@Resource(name = "rqSurrenderReqHistMapper")
	private RqSurrenderReqHistMapper rqSurrenderReqHistMapper;

	/** RqSurrenderReqNotiMapper */
	@Resource(name = "rqSurrenderReqNotiMapper")
	private RqSurrenderReqNotiMapper rqSurrenderReqNotiMapper;

	/** RqSurrenderReqAprvMapper */
	@Resource(name = "rqSurrenderReqAprvMapper")
	private RqSurrenderReqAprvMapper rqSurrenderReqAprvMapper;

	@Override
	public void verify(String surrReqNo, LoginVO user, String reasonCn) throws Exception {
		RqSurrenderReqVO vo = lock(surrReqNo);
		String aftStatCd = RqSurrenderReqFlow.RULE.next("verify", vo.getStatCd());
		RqSurrenderReqValidator.check(vo);
		changeStatus(vo, "verify", aftStatCd, user, reasonCn);
	}

	@Override
	public void receive(String surrReqNo, LoginVO user, String reasonCn) throws Exception {
		RqSurrenderReqVO vo = lock(surrReqNo);
		String aftStatCd = RqSurrenderReqFlow.RULE.next("receive", vo.getStatCd());
		changeStatus(vo, "receive", aftStatCd, user, reasonCn);
	}

	@Override
	public void supplement(String surrReqNo, LoginVO user, String reasonCn) throws Exception {
		RqSurrenderReqVO vo = lock(surrReqNo);
		String aftStatCd = RqSurrenderReqFlow.RULE.next("supplement", vo.getStatCd());
		requireReason(reasonCn, "보완요청");
		changeStatus(vo, "supplement", aftStatCd, user, reasonCn);
	}

	@Override
	public void complete(String surrReqNo, LoginVO user, String reasonCn) throws Exception {
		RqSurrenderReqVO vo = lock(surrReqNo);
		String aftStatCd = RqSurrenderReqFlow.RULE.next("complete", vo.getStatCd());
		checkAttachment(vo);
		if (rqSurrenderReqProcMapper.selectPendingAprvCnt(surrReqNo) > 0) {
			throw new BizRuleException("결재가 끝나지 않은 건입니다.");
		}
		changeStatus(vo, "complete", aftStatCd, user, reasonCn);
	}

	@Override
	public void withdraw(String surrReqNo, LoginVO user, String reasonCn) throws Exception {
		RqSurrenderReqVO vo = lock(surrReqNo);
		String aftStatCd = RqSurrenderReqFlow.RULE.next("withdraw", vo.getStatCd());
		requireReason(reasonCn, "신청취소");
		changeStatus(vo, "withdraw", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private RqSurrenderReqVO lock(String surrReqNo) throws Exception {
		RqSurrenderReqVO vo = rqSurrenderReqProcMapper.selectForUpdate(surrReqNo);
		if (vo == null) {
			throw new BizRuleException("해약신청 정보가 없습니다. 번호: " + surrReqNo);
		}
		return vo;
	}

	private void changeStatus(RqSurrenderReqVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("surrReqNo", vo.getSurrReqNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (rqSurrenderReqProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		registNotice(vo, action, aftStatCd, user);
		LOGGER.info("{} {} : {} -> {} by {}", "해약신청", vo.getSurrReqNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(RqSurrenderReqVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		RqSurrenderReqHistVO row = new RqSurrenderReqHistVO();
		row.setSurrReqNo(vo.getSurrReqNo());
		row.setHistSeq(String.valueOf(rqSurrenderReqProcMapper.selectNextHistSeq(vo.getSurrReqNo())));
		row.setMemberNm(vo.getMemberNm());
		row.setSurrenderAmt(vo.getSurrenderAmt());
		row.setChgTypeCd(RqSurrenderReqFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(RqSurrenderReqFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(RqSurrenderReqFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		rqSurrenderReqHistMapper.registRqSurrenderReqHist(row);
	}

	@Override
	public List<?> retrieveHistory(String surrReqNo) throws Exception {
		return rqSurrenderReqProcMapper.selectHistory(surrReqNo);
	}

	/** 직전 처리자에게 결과를 알린다. 본인이 처리한 건은 보내지 않는다. */
	private void registNotice(RqSurrenderReqVO vo, String action, String aftStatCd, LoginVO user) throws Exception {
		if (ValidUtil.isEmpty(vo.getProcUserId()) || vo.getProcUserId().equals(user.getUserId())) {
			return;
		}
		RqSurrenderReqNotiVO row = new RqSurrenderReqNotiVO();
		row.setSurrReqNo(vo.getSurrReqNo());
		row.setNotiSeq(String.valueOf(rqSurrenderReqProcMapper.selectNextNotiSeq(vo.getSurrReqNo())));
		row.setMemberNm(vo.getMemberNm());
		row.setSurrenderAmt(vo.getSurrenderAmt());
		row.setNotiChannelCd("01");
		row.setNotiTypeCd(RqSurrenderReqFlow.actionCode(action));
		row.setRecvUserId(vo.getProcUserId());
		row.setNotiTitleNm("[해약신청] " + RqSurrenderReqFlow.actionName(action));
		row.setNotiCn(vo.getSurrReqNo() + " 건이 " + RqSurrenderReqFlow.RULE.stateName(aftStatCd) + " 상태로 바뀌었습니다.");
		row.setSendDt(DtUtil.now());
		row.setReadYn("N");
		row.setSendResultCd("01");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		rqSurrenderReqNotiMapper.registRqSurrenderReqNoti(row);
	}

	private void registApproval(RqSurrenderReqVO vo, LoginVO user, String opinionCn) throws Exception {
		RqSurrenderReqAprvVO row = new RqSurrenderReqAprvVO();
		row.setSurrReqNo(vo.getSurrReqNo());
		row.setAprvSeq(String.valueOf(rqSurrenderReqProcMapper.selectNextAprvSeq(vo.getSurrReqNo())));
		row.setMemberNm(vo.getMemberNm());
		row.setSurrenderAmt(vo.getSurrenderAmt());
		row.setAprvStepCd("01");
		row.setReqUserId(user.getUserId());
		row.setReqDt(DtUtil.today());
		row.setAprvStatCd("01");
		row.setAprvOpinionCn(opinionCn);
		row.setDeputyYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		rqSurrenderReqAprvMapper.registRqSurrenderReqAprv(row);
	}

	/** 대기 중인 결재를 승인(02)/반려(03)로 바꾼다. */
	private void decide(String surrReqNo, String aprvStatCd, LoginVO user, String opinionCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("surrReqNo", surrReqNo);
		param.put("aprvStatCd", aprvStatCd);
		param.put("userId", user.getUserId());
		param.put("userNm", user.getUserNm());
		param.put("aprvDt", DtUtil.now());
		param.put("opinionCn", opinionCn);
		if (rqSurrenderReqProcMapper.updateApproval(param) == 0) {
			throw new BizRuleException("대기 중인 결재가 없습니다.");
		}
	}

	@Override
	public void requestApproval(String surrReqNo, LoginVO user, String opinionCn) throws Exception {
		RqSurrenderReqVO vo = lock(surrReqNo);
		if (rqSurrenderReqProcMapper.selectPendingAprvCnt(surrReqNo) > 0) {
			throw new BizRuleException("이미 결재 진행 중입니다.");
		}
		registApproval(vo, user, opinionCn);
	}

	@Override
	public void decideApproval(String surrReqNo, boolean approved, LoginVO user, String opinionCn) throws Exception {
		lock(surrReqNo);
		if (user.getUserId().equals(rqSurrenderReqProcMapper.selectAprvRequester(surrReqNo))) {
			throw new BizRuleException("본인이 올린 결재는 직접 처리할 수 없습니다.");
		}
		if (!approved) {
			requireReason(opinionCn, "반려");
		}
		decide(surrReqNo, approved ? "02" : "03", user, opinionCn);
	}

	/** 기준금액 이상이면 증빙이 있어야 한다. */
	private void checkAttachment(RqSurrenderReqVO vo) throws Exception {
		if (AmtUtil.toDec(vo.getSurrenderAmt()).compareTo(ATCH_REQUIRED_AMT) >= 0 && rqSurrenderReqProcMapper.selectAtchCnt(vo.getSurrReqNo()) == 0) {
			throw new BizRuleException("환급금액 " + AmtUtil.format(ATCH_REQUIRED_AMT.toPlainString()) + "원 이상은 증빙 첨부가 필요합니다.");
		}
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return rqSurrenderReqProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<RqSurrenderReqVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", RqSurrenderReqFlow.openStates());
		return rqSurrenderReqProcMapper.selectOverdue(param);
	}

	@Override
	public List<RqSurrenderReqVO> retrieveForExport(String stdDt) throws Exception {
		return rqSurrenderReqProcMapper.selectForExport(stdDt);
	}
}
