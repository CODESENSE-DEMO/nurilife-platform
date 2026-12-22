package kr.co.nurilife.sfa.rm.service.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.rm.service.RmDismissAprvVO;
import kr.co.nurilife.sfa.rm.service.RmDismissCrctVO;
import kr.co.nurilife.sfa.rm.service.RmDismissFlow;
import kr.co.nurilife.sfa.rm.service.RmDismissHistVO;
import kr.co.nurilife.sfa.rm.service.RmDismissProcService;
import kr.co.nurilife.sfa.rm.service.RmDismissReconVO;
import kr.co.nurilife.sfa.rm.service.RmDismissVO;
import kr.co.nurilife.sfa.rm.service.RmDismissValidator;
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
 * @Class Name : RmDismissProcServiceImpl.java
 * @Description : 해촉 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.25     조은비         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (조은비)
 * @since 2015.07.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rmDismissProcService")
public class RmDismissProcServiceImpl extends EgovAbstractServiceImpl implements RmDismissProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RmDismissProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 14;

	/** RmDismissProcMapper */
	@Resource(name = "rmDismissProcMapper")
	private RmDismissProcMapper rmDismissProcMapper;

	/** RmDismissHistMapper */
	@Resource(name = "rmDismissHistMapper")
	private RmDismissHistMapper rmDismissHistMapper;

	/** RmDismissAprvMapper */
	@Resource(name = "rmDismissAprvMapper")
	private RmDismissAprvMapper rmDismissAprvMapper;

	/** RmDismissCrctMapper */
	@Resource(name = "rmDismissCrctMapper")
	private RmDismissCrctMapper rmDismissCrctMapper;

	/** RmDismissReconMapper */
	@Resource(name = "rmDismissReconMapper")
	private RmDismissReconMapper rmDismissReconMapper;

	@Override
	public void assign(String dismissNo, LoginVO user, String reasonCn) throws Exception {
		RmDismissVO vo = lock(dismissNo);
		String aftStatCd = RmDismissFlow.RULE.next("assign", vo.getStatCd());
		RmDismissValidator.check(vo);
		changeStatus(vo, "assign", aftStatCd, user, reasonCn);
	}

	@Override
	public void start(String dismissNo, LoginVO user, String reasonCn) throws Exception {
		RmDismissVO vo = lock(dismissNo);
		String aftStatCd = RmDismissFlow.RULE.next("start", vo.getStatCd());
		changeStatus(vo, "start", aftStatCd, user, reasonCn);
	}

	@Override
	public void hold(String dismissNo, LoginVO user, String reasonCn) throws Exception {
		RmDismissVO vo = lock(dismissNo);
		String aftStatCd = RmDismissFlow.RULE.next("hold", vo.getStatCd());
		requireReason(reasonCn, "보류");
		changeStatus(vo, "hold", aftStatCd, user, reasonCn);
	}

	@Override
	public void complete(String dismissNo, LoginVO user, String reasonCn) throws Exception {
		RmDismissVO vo = lock(dismissNo);
		String aftStatCd = RmDismissFlow.RULE.next("complete", vo.getStatCd());
		if (rmDismissProcMapper.selectPendingAprvCnt(dismissNo) > 0) {
			throw new BizRuleException("결재가 끝나지 않은 건입니다.");
		}
		changeStatus(vo, "complete", aftStatCd, user, reasonCn);
	}

	@Override
	public void close(String dismissNo, LoginVO user, String reasonCn) throws Exception {
		RmDismissVO vo = lock(dismissNo);
		String aftStatCd = RmDismissFlow.RULE.next("close", vo.getStatCd());
		changeStatus(vo, "close", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private RmDismissVO lock(String dismissNo) throws Exception {
		RmDismissVO vo = rmDismissProcMapper.selectForUpdate(dismissNo);
		if (vo == null) {
			throw new BizRuleException("해촉 정보가 없습니다. 번호: " + dismissNo);
		}
		return vo;
	}

	private void changeStatus(RmDismissVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("dismissNo", vo.getDismissNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (rmDismissProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "해촉", vo.getDismissNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(RmDismissVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		RmDismissHistVO row = new RmDismissHistVO();
		row.setDismissNo(vo.getDismissNo());
		row.setHistSeq(String.valueOf(rmDismissProcMapper.selectNextHistSeq(vo.getDismissNo())));
		row.setAgentNm(vo.getAgentNm());
		row.setUnpaidCommAmt(vo.getUnpaidCommAmt());
		row.setChgTypeCd(RmDismissFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(RmDismissFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(RmDismissFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		rmDismissHistMapper.registRmDismissHist(row);
	}

	@Override
	public List<?> retrieveHistory(String dismissNo) throws Exception {
		return rmDismissProcMapper.selectHistory(dismissNo);
	}

	private void registApproval(RmDismissVO vo, LoginVO user, String opinionCn) throws Exception {
		RmDismissAprvVO row = new RmDismissAprvVO();
		row.setDismissNo(vo.getDismissNo());
		row.setAprvSeq(String.valueOf(rmDismissProcMapper.selectNextAprvSeq(vo.getDismissNo())));
		row.setAgentNm(vo.getAgentNm());
		row.setUnpaidCommAmt(vo.getUnpaidCommAmt());
		row.setAprvStepCd("01");
		row.setReqUserId(user.getUserId());
		row.setReqDt(DtUtil.today());
		row.setAprvStatCd("01");
		row.setAprvOpinionCn(opinionCn);
		row.setDeputyYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		rmDismissAprvMapper.registRmDismissAprv(row);
	}

	/** 대기 중인 결재를 승인(02)/반려(03)로 바꾼다. */
	private void decide(String dismissNo, String aprvStatCd, LoginVO user, String opinionCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("dismissNo", dismissNo);
		param.put("aprvStatCd", aprvStatCd);
		param.put("userId", user.getUserId());
		param.put("userNm", user.getUserNm());
		param.put("aprvDt", DtUtil.now());
		param.put("opinionCn", opinionCn);
		if (rmDismissProcMapper.updateApproval(param) == 0) {
			throw new BizRuleException("대기 중인 결재가 없습니다.");
		}
	}

	@Override
	public void requestApproval(String dismissNo, LoginVO user, String opinionCn) throws Exception {
		RmDismissVO vo = lock(dismissNo);
		if (rmDismissProcMapper.selectPendingAprvCnt(dismissNo) > 0) {
			throw new BizRuleException("이미 결재 진행 중입니다.");
		}
		registApproval(vo, user, opinionCn);
	}

	@Override
	public void decideApproval(String dismissNo, boolean approved, LoginVO user, String opinionCn) throws Exception {
		lock(dismissNo);
		if (user.getUserId().equals(rmDismissProcMapper.selectAprvRequester(dismissNo))) {
			throw new BizRuleException("본인이 올린 결재는 직접 처리할 수 없습니다.");
		}
		if (!approved) {
			requireReason(opinionCn, "반려");
		}
		decide(dismissNo, approved ? "02" : "03", user, opinionCn);
	}

	@Override
	public boolean reconcile(String stdDt, String srcSysCd, int srcCnt, BigDecimal srcAmt, LoginVO user) throws Exception {
		Map<String, Object> total = rmDismissProcMapper.selectDayTotal(stdDt);
		BigDecimal tgtCnt = AmtUtil.toDec(String.valueOf(total.get("CNT")));
		BigDecimal tgtAmt = AmtUtil.toDec(String.valueOf(total.get("AMT")));
		BigDecimal diffCnt = BigDecimal.valueOf(srcCnt).subtract(tgtCnt);
		BigDecimal diffAmt = srcAmt.subtract(tgtAmt);
		boolean matched = diffCnt.signum() == 0 && diffAmt.signum() == 0;

		RmDismissReconVO row = new RmDismissReconVO();
		row.setReconDt(stdDt);
		row.setReconSeq(String.valueOf(rmDismissProcMapper.selectNextReconSeq(stdDt)));
		row.setSrcSysCd(srcSysCd);
		row.setSrcCnt(String.valueOf(srcCnt));
		row.setSrcAmt(AmtUtil.toStr(srcAmt));
		row.setTgtCnt(AmtUtil.toStr(tgtCnt));
		row.setTgtAmt(AmtUtil.toStr(tgtAmt));
		row.setDiffCnt(AmtUtil.toStr(diffCnt));
		row.setDiffAmt(AmtUtil.toStr(diffAmt));
		row.setReconStatCd(matched ? "01" : "02");
		row.setReconUserId(user.getUserId());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		rmDismissReconMapper.registRmDismissRecon(row);
		return matched;
	}

	@Override
	public void correct(String dismissNo, String aftValue, String reasonCn, LoginVO user) throws Exception {
		requireReason(reasonCn, "정정");
		RmDismissVO vo = lock(dismissNo);
		RmDismissCrctVO row = new RmDismissCrctVO();
		row.setDismissNo(dismissNo);
		row.setCrctSeq(String.valueOf(rmDismissProcMapper.selectNextCrctSeq(dismissNo)));
		row.setAgentNm(vo.getAgentNm());
		row.setUnpaidCommAmt(vo.getUnpaidCommAmt());
		row.setCrctTypeCd("01");
		row.setCrctItemNm("미지급수수료금액");
		row.setBefCrctAmt(vo.getUnpaidCommAmt());
		row.setAftCrctAmt(aftValue);
		row.setCrctReasonCn(reasonCn);
		row.setCrctUserId(user.getUserId());
		row.setCrctDt(DtUtil.today());
		row.setAprvYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());

		// 바꾼 값이 업무 규칙에 맞는지 확인한 뒤 반영
		vo.setUnpaidCommAmt(aftValue);
		RmDismissValidator.check(vo);
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("dismissNo", dismissNo);
		param.put("aftValue", aftValue);
		param.put("userId", user.getUserId());
		rmDismissProcMapper.updateCorrectValue(param);
		rmDismissCrctMapper.registRmDismissCrct(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return rmDismissProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<RmDismissVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", RmDismissFlow.openStates());
		return rmDismissProcMapper.selectOverdue(param);
	}

	@Override
	public List<RmDismissVO> retrieveForExport(String stdDt) throws Exception {
		return rmDismissProcMapper.selectForExport(stdDt);
	}
}
