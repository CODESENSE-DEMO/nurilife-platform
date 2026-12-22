package kr.co.nurilife.dws.rp.service.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.dws.rp.service.RpRegulatoryAprvVO;
import kr.co.nurilife.dws.rp.service.RpRegulatoryErrVO;
import kr.co.nurilife.dws.rp.service.RpRegulatoryFlow;
import kr.co.nurilife.dws.rp.service.RpRegulatoryHistVO;
import kr.co.nurilife.dws.rp.service.RpRegulatoryProcService;
import kr.co.nurilife.dws.rp.service.RpRegulatoryReconVO;
import kr.co.nurilife.dws.rp.service.RpRegulatoryVO;
import kr.co.nurilife.dws.rp.service.RpRegulatoryValidator;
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
 * @Class Name : RpRegulatoryProcServiceImpl.java
 * @Description : 감독보고 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.09     조은비         최초생성
 * @ 2020.05.06     강민호         CSR-2020-0831 화면 항목 변경
 * @ 2020.09.28     윤태식         CSR-2020-0338 불필요 로그 정리
 * @ 2024.08.08     황보람         CSR-2024-0359 예외처리 보완
 *
 * @author 누리생명 정보계시스템 개발팀 (조은비)
 * @since 2017.01.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rpRegulatoryProcService")
public class RpRegulatoryProcServiceImpl extends EgovAbstractServiceImpl implements RpRegulatoryProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RpRegulatoryProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 2;

	/** 오류내용 저장 최대 길이 (2000바이트, 한글 기준) */
	private static final int MAX_ERR_LEN = 1000;

	/** RpRegulatoryProcMapper */
	@Resource(name = "rpRegulatoryProcMapper")
	private RpRegulatoryProcMapper rpRegulatoryProcMapper;

	/** RpRegulatoryHistMapper */
	@Resource(name = "rpRegulatoryHistMapper")
	private RpRegulatoryHistMapper rpRegulatoryHistMapper;

	/** RpRegulatoryAprvMapper */
	@Resource(name = "rpRegulatoryAprvMapper")
	private RpRegulatoryAprvMapper rpRegulatoryAprvMapper;

	/** RpRegulatoryErrMapper */
	@Resource(name = "rpRegulatoryErrMapper")
	private RpRegulatoryErrMapper rpRegulatoryErrMapper;

	/** RpRegulatoryReconMapper */
	@Resource(name = "rpRegulatoryReconMapper")
	private RpRegulatoryReconMapper rpRegulatoryReconMapper;

	@Override
	public void extract(String regReportNo, LoginVO user, String reasonCn) throws Exception {
		RpRegulatoryVO vo = lock(regReportNo);
		String aftStatCd = RpRegulatoryFlow.RULE.next("extract", vo.getStatCd());
		RpRegulatoryValidator.check(vo);
		changeStatus(vo, "extract", aftStatCd, user, reasonCn);
	}

	@Override
	public void cleanse(String regReportNo, LoginVO user, String reasonCn) throws Exception {
		RpRegulatoryVO vo = lock(regReportNo);
		String aftStatCd = RpRegulatoryFlow.RULE.next("cleanse", vo.getStatCd());
		changeStatus(vo, "cleanse", aftStatCd, user, reasonCn);
	}

	@Override
	public void load(String regReportNo, LoginVO user, String reasonCn) throws Exception {
		RpRegulatoryVO vo = lock(regReportNo);
		String aftStatCd = RpRegulatoryFlow.RULE.next("load", vo.getStatCd());
		changeStatus(vo, "load", aftStatCd, user, reasonCn);
	}

	@Override
	public void verify(String regReportNo, LoginVO user, String reasonCn) throws Exception {
		RpRegulatoryVO vo = lock(regReportNo);
		String aftStatCd = RpRegulatoryFlow.RULE.next("verify", vo.getStatCd());
		if (rpRegulatoryProcMapper.selectPendingAprvCnt(regReportNo) > 0) {
			throw new BizRuleException("결재가 끝나지 않은 건입니다.");
		}
		changeStatus(vo, "verify", aftStatCd, user, reasonCn);
	}

	@Override
	public void fail(String regReportNo, LoginVO user, String reasonCn) throws Exception {
		RpRegulatoryVO vo = lock(regReportNo);
		String aftStatCd = RpRegulatoryFlow.RULE.next("fail", vo.getStatCd());
		requireReason(reasonCn, "오류처리");
		changeStatus(vo, "fail", aftStatCd, user, reasonCn);
		registError(vo, "FLOW", reasonCn, user);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private RpRegulatoryVO lock(String regReportNo) throws Exception {
		RpRegulatoryVO vo = rpRegulatoryProcMapper.selectForUpdate(regReportNo);
		if (vo == null) {
			throw new BizRuleException("감독보고 정보가 없습니다. 번호: " + regReportNo);
		}
		return vo;
	}

	private void changeStatus(RpRegulatoryVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("regReportNo", vo.getRegReportNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (rpRegulatoryProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "감독보고", vo.getRegReportNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(RpRegulatoryVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		RpRegulatoryHistVO row = new RpRegulatoryHistVO();
		row.setRegReportNo(vo.getRegReportNo());
		row.setHistSeq(String.valueOf(rpRegulatoryProcMapper.selectNextHistSeq(vo.getRegReportNo())));
		row.setRegReportNm(vo.getRegReportNm());
		row.setTotAmt(vo.getTotAmt());
		row.setChgTypeCd(RpRegulatoryFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(RpRegulatoryFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(RpRegulatoryFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		rpRegulatoryHistMapper.registRpRegulatoryHist(row);
	}

	@Override
	public List<?> retrieveHistory(String regReportNo) throws Exception {
		return rpRegulatoryProcMapper.selectHistory(regReportNo);
	}

	private void registApproval(RpRegulatoryVO vo, LoginVO user, String opinionCn) throws Exception {
		RpRegulatoryAprvVO row = new RpRegulatoryAprvVO();
		row.setRegReportNo(vo.getRegReportNo());
		row.setAprvSeq(String.valueOf(rpRegulatoryProcMapper.selectNextAprvSeq(vo.getRegReportNo())));
		row.setRegReportNm(vo.getRegReportNm());
		row.setTotAmt(vo.getTotAmt());
		row.setAprvStepCd("01");
		row.setReqUserId(user.getUserId());
		row.setReqDt(DtUtil.today());
		row.setAprvStatCd("01");
		row.setAprvOpinionCn(opinionCn);
		row.setDeputyYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		rpRegulatoryAprvMapper.registRpRegulatoryAprv(row);
	}

	/** 대기 중인 결재를 승인(02)/반려(03)로 바꾼다. */
	private void decide(String regReportNo, String aprvStatCd, LoginVO user, String opinionCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("regReportNo", regReportNo);
		param.put("aprvStatCd", aprvStatCd);
		param.put("userId", user.getUserId());
		param.put("userNm", user.getUserNm());
		param.put("aprvDt", DtUtil.now());
		param.put("opinionCn", opinionCn);
		if (rpRegulatoryProcMapper.updateApproval(param) == 0) {
			throw new BizRuleException("대기 중인 결재가 없습니다.");
		}
	}

	@Override
	public void requestApproval(String regReportNo, LoginVO user, String opinionCn) throws Exception {
		RpRegulatoryVO vo = lock(regReportNo);
		if (rpRegulatoryProcMapper.selectPendingAprvCnt(regReportNo) > 0) {
			throw new BizRuleException("이미 결재 진행 중입니다.");
		}
		registApproval(vo, user, opinionCn);
	}

	@Override
	public void decideApproval(String regReportNo, boolean approved, LoginVO user, String opinionCn) throws Exception {
		lock(regReportNo);
		if (user.getUserId().equals(rpRegulatoryProcMapper.selectAprvRequester(regReportNo))) {
			throw new BizRuleException("본인이 올린 결재는 직접 처리할 수 없습니다.");
		}
		if (!approved) {
			requireReason(opinionCn, "반려");
		}
		decide(regReportNo, approved ? "02" : "03", user, opinionCn);
	}

	@Override
	public boolean reconcile(String stdDt, String srcSysCd, int srcCnt, BigDecimal srcAmt, LoginVO user) throws Exception {
		Map<String, Object> total = rpRegulatoryProcMapper.selectDayTotal(stdDt);
		BigDecimal tgtCnt = AmtUtil.toDec(String.valueOf(total.get("CNT")));
		BigDecimal tgtAmt = AmtUtil.toDec(String.valueOf(total.get("AMT")));
		BigDecimal diffCnt = BigDecimal.valueOf(srcCnt).subtract(tgtCnt);
		BigDecimal diffAmt = srcAmt.subtract(tgtAmt);
		boolean matched = diffCnt.signum() == 0 && diffAmt.signum() == 0;

		RpRegulatoryReconVO row = new RpRegulatoryReconVO();
		row.setReconDt(stdDt);
		row.setReconSeq(String.valueOf(rpRegulatoryProcMapper.selectNextReconSeq(stdDt)));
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
		rpRegulatoryReconMapper.registRpRegulatoryRecon(row);
		return matched;
	}

	@Override
	public void recordError(String regReportNo, String errCd, String errCn, LoginVO user) throws Exception {
		registError(lock(regReportNo), errCd, errCn, user);
	}

	private void registError(RpRegulatoryVO vo, String errCd, String errCn, LoginVO user) throws Exception {
		RpRegulatoryErrVO row = new RpRegulatoryErrVO();
		row.setRegReportNo(vo.getRegReportNo());
		row.setErrSeq(String.valueOf(rpRegulatoryProcMapper.selectNextErrSeq(vo.getRegReportNo())));
		row.setRegReportNm(vo.getRegReportNm());
		row.setTotAmt(vo.getTotAmt());
		row.setErrCd(errCd);
		row.setErrStepCd(vo.getStatCd());
		row.setErrNm("감독보고 처리 오류");
		row.setErrCn(errCn != null && errCn.length() > MAX_ERR_LEN ? errCn.substring(0, MAX_ERR_LEN) : errCn);
		row.setErrDt(DtUtil.now());
		row.setRetryCnt("0");
		row.setResolveYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		rpRegulatoryErrMapper.registRpRegulatoryErr(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return rpRegulatoryProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<RpRegulatoryVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", RpRegulatoryFlow.openStates());
		return rpRegulatoryProcMapper.selectOverdue(param);
	}

	@Override
	public List<RpRegulatoryVO> retrieveForExport(String stdDt) throws Exception {
		return rpRegulatoryProcMapper.selectForExport(stdDt);
	}
}
