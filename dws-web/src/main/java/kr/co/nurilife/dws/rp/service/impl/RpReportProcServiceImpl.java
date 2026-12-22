package kr.co.nurilife.dws.rp.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.dws.rp.service.RpReportAprvVO;
import kr.co.nurilife.dws.rp.service.RpReportFlow;
import kr.co.nurilife.dws.rp.service.RpReportHistVO;
import kr.co.nurilife.dws.rp.service.RpReportProcService;
import kr.co.nurilife.dws.rp.service.RpReportVO;
import kr.co.nurilife.dws.rp.service.RpReportValidator;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : RpReportProcServiceImpl.java
 * @Description : 정형보고서 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.22     박지영         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (박지영)
 * @since 2017.01.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rpReportProcService")
public class RpReportProcServiceImpl extends EgovAbstractServiceImpl implements RpReportProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RpReportProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 2;

	/** RpReportProcMapper */
	@Resource(name = "rpReportProcMapper")
	private RpReportProcMapper rpReportProcMapper;

	/** RpReportHistMapper */
	@Resource(name = "rpReportHistMapper")
	private RpReportHistMapper rpReportHistMapper;

	/** RpReportAprvMapper */
	@Resource(name = "rpReportAprvMapper")
	private RpReportAprvMapper rpReportAprvMapper;

	@Override
	public void extract(String reportNo, LoginVO user, String reasonCn) throws Exception {
		RpReportVO vo = lock(reportNo);
		String aftStatCd = RpReportFlow.RULE.next("extract", vo.getStatCd());
		RpReportValidator.check(vo);
		changeStatus(vo, "extract", aftStatCd, user, reasonCn);
	}

	@Override
	public void cleanse(String reportNo, LoginVO user, String reasonCn) throws Exception {
		RpReportVO vo = lock(reportNo);
		String aftStatCd = RpReportFlow.RULE.next("cleanse", vo.getStatCd());
		changeStatus(vo, "cleanse", aftStatCd, user, reasonCn);
	}

	@Override
	public void load(String reportNo, LoginVO user, String reasonCn) throws Exception {
		RpReportVO vo = lock(reportNo);
		String aftStatCd = RpReportFlow.RULE.next("load", vo.getStatCd());
		changeStatus(vo, "load", aftStatCd, user, reasonCn);
	}

	@Override
	public void verify(String reportNo, LoginVO user, String reasonCn) throws Exception {
		RpReportVO vo = lock(reportNo);
		String aftStatCd = RpReportFlow.RULE.next("verify", vo.getStatCd());
		if (rpReportProcMapper.selectPendingAprvCnt(reportNo) > 0) {
			throw new BizRuleException("결재가 끝나지 않은 건입니다.");
		}
		changeStatus(vo, "verify", aftStatCd, user, reasonCn);
	}

	@Override
	public void fail(String reportNo, LoginVO user, String reasonCn) throws Exception {
		RpReportVO vo = lock(reportNo);
		String aftStatCd = RpReportFlow.RULE.next("fail", vo.getStatCd());
		requireReason(reasonCn, "오류처리");
		changeStatus(vo, "fail", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private RpReportVO lock(String reportNo) throws Exception {
		RpReportVO vo = rpReportProcMapper.selectForUpdate(reportNo);
		if (vo == null) {
			throw new BizRuleException("정형보고서 정보가 없습니다. 번호: " + reportNo);
		}
		return vo;
	}

	private void changeStatus(RpReportVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("reportNo", vo.getReportNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (rpReportProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "정형보고서", vo.getReportNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(RpReportVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		RpReportHistVO row = new RpReportHistVO();
		row.setReportNo(vo.getReportNo());
		row.setHistSeq(String.valueOf(rpReportProcMapper.selectNextHistSeq(vo.getReportNo())));
		row.setReportNm(vo.getReportNm());
		row.setPublishDt(vo.getPublishDt());
		row.setChgTypeCd(RpReportFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(RpReportFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(RpReportFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		rpReportHistMapper.registRpReportHist(row);
	}

	@Override
	public List<?> retrieveHistory(String reportNo) throws Exception {
		return rpReportProcMapper.selectHistory(reportNo);
	}

	private void registApproval(RpReportVO vo, LoginVO user, String opinionCn) throws Exception {
		RpReportAprvVO row = new RpReportAprvVO();
		row.setReportNo(vo.getReportNo());
		row.setAprvSeq(String.valueOf(rpReportProcMapper.selectNextAprvSeq(vo.getReportNo())));
		row.setReportNm(vo.getReportNm());
		row.setPublishDt(vo.getPublishDt());
		row.setAprvStepCd("01");
		row.setReqUserId(user.getUserId());
		row.setReqDt(DtUtil.today());
		row.setAprvStatCd("01");
		row.setAprvOpinionCn(opinionCn);
		row.setDeputyYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		rpReportAprvMapper.registRpReportAprv(row);
	}

	/** 대기 중인 결재를 승인(02)/반려(03)로 바꾼다. */
	private void decide(String reportNo, String aprvStatCd, LoginVO user, String opinionCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("reportNo", reportNo);
		param.put("aprvStatCd", aprvStatCd);
		param.put("userId", user.getUserId());
		param.put("userNm", user.getUserNm());
		param.put("aprvDt", DtUtil.now());
		param.put("opinionCn", opinionCn);
		if (rpReportProcMapper.updateApproval(param) == 0) {
			throw new BizRuleException("대기 중인 결재가 없습니다.");
		}
	}

	@Override
	public void requestApproval(String reportNo, LoginVO user, String opinionCn) throws Exception {
		RpReportVO vo = lock(reportNo);
		if (rpReportProcMapper.selectPendingAprvCnt(reportNo) > 0) {
			throw new BizRuleException("이미 결재 진행 중입니다.");
		}
		registApproval(vo, user, opinionCn);
	}

	@Override
	public void decideApproval(String reportNo, boolean approved, LoginVO user, String opinionCn) throws Exception {
		lock(reportNo);
		if (user.getUserId().equals(rpReportProcMapper.selectAprvRequester(reportNo))) {
			throw new BizRuleException("본인이 올린 결재는 직접 처리할 수 없습니다.");
		}
		if (!approved) {
			requireReason(opinionCn, "반려");
		}
		decide(reportNo, approved ? "02" : "03", user, opinionCn);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return rpReportProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<RpReportVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", RpReportFlow.openStates());
		return rpReportProcMapper.selectOverdue(param);
	}

	@Override
	public List<RpReportVO> retrieveForExport(String stdDt) throws Exception {
		return rpReportProcMapper.selectForExport(stdDt);
	}
}
