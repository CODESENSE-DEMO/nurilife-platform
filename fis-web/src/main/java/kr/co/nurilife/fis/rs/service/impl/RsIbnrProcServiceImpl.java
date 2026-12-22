package kr.co.nurilife.fis.rs.service.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.fis.rs.service.RsIbnrAprvVO;
import kr.co.nurilife.fis.rs.service.RsIbnrCrctVO;
import kr.co.nurilife.fis.rs.service.RsIbnrFlow;
import kr.co.nurilife.fis.rs.service.RsIbnrHistVO;
import kr.co.nurilife.fis.rs.service.RsIbnrProcService;
import kr.co.nurilife.fis.rs.service.RsIbnrReconVO;
import kr.co.nurilife.fis.rs.service.RsIbnrVO;
import kr.co.nurilife.fis.rs.service.RsIbnrValidator;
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
 * @Class Name : RsIbnrProcServiceImpl.java
 * @Description : 미보고발생손해액 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.18     정수진         최초생성
 * @ 2024.10.05     오지은         CSR-2024-0636 정렬순서 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (정수진)
 * @since 2012.04.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rsIbnrProcService")
public class RsIbnrProcServiceImpl extends EgovAbstractServiceImpl implements RsIbnrProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RsIbnrProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 30;

	/** RsIbnrProcMapper */
	@Resource(name = "rsIbnrProcMapper")
	private RsIbnrProcMapper rsIbnrProcMapper;

	/** RsIbnrHistDAO */
	@Resource(name = "rsIbnrHistDAO")
	private RsIbnrHistDAO rsIbnrHistDAO;

	/** RsIbnrAprvDAO */
	@Resource(name = "rsIbnrAprvDAO")
	private RsIbnrAprvDAO rsIbnrAprvDAO;

	/** RsIbnrCrctDAO */
	@Resource(name = "rsIbnrCrctDAO")
	private RsIbnrCrctDAO rsIbnrCrctDAO;

	/** RsIbnrReconDAO */
	@Resource(name = "rsIbnrReconDAO")
	private RsIbnrReconDAO rsIbnrReconDAO;

	@Override
	public void requestAprv(String ibnrNo, LoginVO user, String reasonCn) throws Exception {
		RsIbnrVO vo = lock(ibnrNo);
		String aftStatCd = RsIbnrFlow.RULE.next("requestAprv", vo.getStatCd());
		RsIbnrValidator.check(vo);
		changeStatus(vo, "requestAprv", aftStatCd, user, reasonCn);
		registApproval(vo, user, reasonCn);
	}

	@Override
	public void approve(String ibnrNo, LoginVO user, String reasonCn) throws Exception {
		RsIbnrVO vo = lock(ibnrNo);
		String aftStatCd = RsIbnrFlow.RULE.next("approve", vo.getStatCd());
		if (user.getUserId().equals(vo.getProcUserId())) {
			throw new BizRuleException("본인이 승인요청한 건은 직접 승인할 수 없습니다.");
		}
		changeStatus(vo, "approve", aftStatCd, user, reasonCn);
		decide(ibnrNo, "02", user, reasonCn);
	}

	@Override
	public void reject(String ibnrNo, LoginVO user, String reasonCn) throws Exception {
		RsIbnrVO vo = lock(ibnrNo);
		String aftStatCd = RsIbnrFlow.RULE.next("reject", vo.getStatCd());
		requireReason(reasonCn, "반려");
		changeStatus(vo, "reject", aftStatCd, user, reasonCn);
		decide(ibnrNo, "03", user, reasonCn);
	}

	@Override
	public void post(String ibnrNo, LoginVO user, String reasonCn) throws Exception {
		RsIbnrVO vo = lock(ibnrNo);
		String aftStatCd = RsIbnrFlow.RULE.next("post", vo.getStatCd());
		changeStatus(vo, "post", aftStatCd, user, reasonCn);
	}

	@Override
	public void cancel(String ibnrNo, LoginVO user, String reasonCn) throws Exception {
		RsIbnrVO vo = lock(ibnrNo);
		String aftStatCd = RsIbnrFlow.RULE.next("cancel", vo.getStatCd());
		requireReason(reasonCn, "취소");
		changeStatus(vo, "cancel", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private RsIbnrVO lock(String ibnrNo) throws Exception {
		RsIbnrVO vo = rsIbnrProcMapper.selectForUpdate(ibnrNo);
		if (vo == null) {
			throw new BizRuleException("미보고발생손해액 정보가 없습니다. 번호: " + ibnrNo);
		}
		return vo;
	}

	private void changeStatus(RsIbnrVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("ibnrNo", vo.getIbnrNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (rsIbnrProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "미보고발생손해액", vo.getIbnrNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(RsIbnrVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		RsIbnrHistVO row = new RsIbnrHistVO();
		row.setIbnrNo(vo.getIbnrNo());
		row.setHistSeq(String.valueOf(rsIbnrProcMapper.selectNextHistSeq(vo.getIbnrNo())));
		row.setBaseDt(vo.getBaseDt());
		row.setPaidAmt(vo.getPaidAmt());
		row.setChgTypeCd(RsIbnrFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(RsIbnrFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(RsIbnrFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		rsIbnrHistDAO.insertRsIbnrHist(row);
	}

	@Override
	public List<?> retrieveHistory(String ibnrNo) throws Exception {
		return rsIbnrProcMapper.selectHistory(ibnrNo);
	}

	private void registApproval(RsIbnrVO vo, LoginVO user, String opinionCn) throws Exception {
		RsIbnrAprvVO row = new RsIbnrAprvVO();
		row.setIbnrNo(vo.getIbnrNo());
		row.setAprvSeq(String.valueOf(rsIbnrProcMapper.selectNextAprvSeq(vo.getIbnrNo())));
		row.setBaseDt(vo.getBaseDt());
		row.setPaidAmt(vo.getPaidAmt());
		row.setAprvStepCd("01");
		row.setReqUserId(user.getUserId());
		row.setReqDt(DtUtil.today());
		row.setAprvStatCd("01");
		row.setAprvOpinionCn(opinionCn);
		row.setDeputyYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		rsIbnrAprvDAO.insertRsIbnrAprv(row);
	}

	/** 대기 중인 결재를 승인(02)/반려(03)로 바꾼다. */
	private void decide(String ibnrNo, String aprvStatCd, LoginVO user, String opinionCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("ibnrNo", ibnrNo);
		param.put("aprvStatCd", aprvStatCd);
		param.put("userId", user.getUserId());
		param.put("userNm", user.getUserNm());
		param.put("aprvDt", DtUtil.now());
		param.put("opinionCn", opinionCn);
		if (rsIbnrProcMapper.updateApproval(param) == 0) {
			throw new BizRuleException("대기 중인 결재가 없습니다.");
		}
	}

	@Override
	public boolean reconcile(String stdDt, String srcSysCd, int srcCnt, BigDecimal srcAmt, LoginVO user) throws Exception {
		Map<String, Object> total = rsIbnrProcMapper.selectDayTotal(stdDt);
		BigDecimal tgtCnt = AmtUtil.toDec(String.valueOf(total.get("CNT")));
		BigDecimal tgtAmt = AmtUtil.toDec(String.valueOf(total.get("AMT")));
		BigDecimal diffCnt = BigDecimal.valueOf(srcCnt).subtract(tgtCnt);
		BigDecimal diffAmt = srcAmt.subtract(tgtAmt);
		boolean matched = diffCnt.signum() == 0 && diffAmt.signum() == 0;

		RsIbnrReconVO row = new RsIbnrReconVO();
		row.setReconDt(stdDt);
		row.setReconSeq(String.valueOf(rsIbnrProcMapper.selectNextReconSeq(stdDt)));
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
		rsIbnrReconDAO.insertRsIbnrRecon(row);
		return matched;
	}

	@Override
	public void correct(String ibnrNo, String aftValue, String reasonCn, LoginVO user) throws Exception {
		requireReason(reasonCn, "정정");
		RsIbnrVO vo = lock(ibnrNo);
		RsIbnrCrctVO row = new RsIbnrCrctVO();
		row.setIbnrNo(ibnrNo);
		row.setCrctSeq(String.valueOf(rsIbnrProcMapper.selectNextCrctSeq(ibnrNo)));
		row.setBaseDt(vo.getBaseDt());
		row.setPaidAmt(vo.getPaidAmt());
		row.setCrctTypeCd("01");
		row.setCrctItemNm("지급보험금액");
		row.setBefCrctAmt(vo.getPaidAmt());
		row.setAftCrctAmt(aftValue);
		row.setCrctReasonCn(reasonCn);
		row.setCrctUserId(user.getUserId());
		row.setCrctDt(DtUtil.today());
		row.setAprvYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());

		// 바꾼 값이 업무 규칙에 맞는지 확인한 뒤 반영
		vo.setPaidAmt(aftValue);
		RsIbnrValidator.check(vo);
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("ibnrNo", ibnrNo);
		param.put("aftValue", aftValue);
		param.put("userId", user.getUserId());
		rsIbnrProcMapper.updateCorrectValue(param);
		rsIbnrCrctDAO.insertRsIbnrCrct(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return rsIbnrProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<RsIbnrVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", RsIbnrFlow.openStates());
		return rsIbnrProcMapper.selectOverdue(param);
	}

	@Override
	public List<RsIbnrVO> retrieveForExport(String stdDt) throws Exception {
		return rsIbnrProcMapper.selectForExport(stdDt);
	}
}
