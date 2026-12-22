package kr.co.nurilife.sfa.pf.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.pf.service.PfTargetAprvVO;
import kr.co.nurilife.sfa.pf.service.PfTargetFlow;
import kr.co.nurilife.sfa.pf.service.PfTargetHistVO;
import kr.co.nurilife.sfa.pf.service.PfTargetProcService;
import kr.co.nurilife.sfa.pf.service.PfTargetVO;
import kr.co.nurilife.sfa.pf.service.PfTargetValidator;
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
 * @Class Name : PfTargetProcServiceImpl.java
 * @Description : 영업목표 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.11     최동욱         최초생성
 * @ 2016.12.05     강민호         CSR-2016-0650 정렬순서 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (최동욱)
 * @since 2015.07.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("pfTargetProcService")
public class PfTargetProcServiceImpl extends EgovAbstractServiceImpl implements PfTargetProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PfTargetProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 14;

	/** PfTargetProcMapper */
	@Resource(name = "pfTargetProcMapper")
	private PfTargetProcMapper pfTargetProcMapper;

	/** PfTargetHistMapper */
	@Resource(name = "pfTargetHistMapper")
	private PfTargetHistMapper pfTargetHistMapper;

	/** PfTargetAprvMapper */
	@Resource(name = "pfTargetAprvMapper")
	private PfTargetAprvMapper pfTargetAprvMapper;

	@Override
	public void assign(String targetNo, LoginVO user, String reasonCn) throws Exception {
		PfTargetVO vo = lock(targetNo);
		String aftStatCd = PfTargetFlow.RULE.next("assign", vo.getStatCd());
		PfTargetValidator.check(vo);
		changeStatus(vo, "assign", aftStatCd, user, reasonCn);
	}

	@Override
	public void start(String targetNo, LoginVO user, String reasonCn) throws Exception {
		PfTargetVO vo = lock(targetNo);
		String aftStatCd = PfTargetFlow.RULE.next("start", vo.getStatCd());
		changeStatus(vo, "start", aftStatCd, user, reasonCn);
	}

	@Override
	public void hold(String targetNo, LoginVO user, String reasonCn) throws Exception {
		PfTargetVO vo = lock(targetNo);
		String aftStatCd = PfTargetFlow.RULE.next("hold", vo.getStatCd());
		requireReason(reasonCn, "보류");
		changeStatus(vo, "hold", aftStatCd, user, reasonCn);
	}

	@Override
	public void complete(String targetNo, LoginVO user, String reasonCn) throws Exception {
		PfTargetVO vo = lock(targetNo);
		String aftStatCd = PfTargetFlow.RULE.next("complete", vo.getStatCd());
		checkMonthOpen(vo);
		if (pfTargetProcMapper.selectPendingAprvCnt(targetNo) > 0) {
			throw new BizRuleException("결재가 끝나지 않은 건입니다.");
		}
		changeStatus(vo, "complete", aftStatCd, user, reasonCn);
	}

	@Override
	public void close(String targetNo, LoginVO user, String reasonCn) throws Exception {
		PfTargetVO vo = lock(targetNo);
		String aftStatCd = PfTargetFlow.RULE.next("close", vo.getStatCd());
		changeStatus(vo, "close", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private PfTargetVO lock(String targetNo) throws Exception {
		PfTargetVO vo = pfTargetProcMapper.selectForUpdate(targetNo);
		if (vo == null) {
			throw new BizRuleException("영업목표 정보가 없습니다. 번호: " + targetNo);
		}
		return vo;
	}

	private void changeStatus(PfTargetVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("targetNo", vo.getTargetNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (pfTargetProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "영업목표", vo.getTargetNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(PfTargetVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		PfTargetHistVO row = new PfTargetHistVO();
		row.setTargetNo(vo.getTargetNo());
		row.setHistSeq(String.valueOf(pfTargetProcMapper.selectNextHistSeq(vo.getTargetNo())));
		row.setOrgNm(vo.getOrgNm());
		row.setTargetAmt(vo.getTargetAmt());
		row.setChgTypeCd(PfTargetFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(PfTargetFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(PfTargetFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		pfTargetHistMapper.registPfTargetHist(row);
	}

	@Override
	public List<?> retrieveHistory(String targetNo) throws Exception {
		return pfTargetProcMapper.selectHistory(targetNo);
	}

	private void registApproval(PfTargetVO vo, LoginVO user, String opinionCn) throws Exception {
		PfTargetAprvVO row = new PfTargetAprvVO();
		row.setTargetNo(vo.getTargetNo());
		row.setAprvSeq(String.valueOf(pfTargetProcMapper.selectNextAprvSeq(vo.getTargetNo())));
		row.setOrgNm(vo.getOrgNm());
		row.setTargetAmt(vo.getTargetAmt());
		row.setAprvStepCd("01");
		row.setReqUserId(user.getUserId());
		row.setReqDt(DtUtil.today());
		row.setAprvStatCd("01");
		row.setAprvOpinionCn(opinionCn);
		row.setDeputyYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		pfTargetAprvMapper.registPfTargetAprv(row);
	}

	/** 대기 중인 결재를 승인(02)/반려(03)로 바꾼다. */
	private void decide(String targetNo, String aprvStatCd, LoginVO user, String opinionCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("targetNo", targetNo);
		param.put("aprvStatCd", aprvStatCd);
		param.put("userId", user.getUserId());
		param.put("userNm", user.getUserNm());
		param.put("aprvDt", DtUtil.now());
		param.put("opinionCn", opinionCn);
		if (pfTargetProcMapper.updateApproval(param) == 0) {
			throw new BizRuleException("대기 중인 결재가 없습니다.");
		}
	}

	@Override
	public void requestApproval(String targetNo, LoginVO user, String opinionCn) throws Exception {
		PfTargetVO vo = lock(targetNo);
		if (pfTargetProcMapper.selectPendingAprvCnt(targetNo) > 0) {
			throw new BizRuleException("이미 결재 진행 중입니다.");
		}
		registApproval(vo, user, opinionCn);
	}

	@Override
	public void decideApproval(String targetNo, boolean approved, LoginVO user, String opinionCn) throws Exception {
		lock(targetNo);
		if (user.getUserId().equals(pfTargetProcMapper.selectAprvRequester(targetNo))) {
			throw new BizRuleException("본인이 올린 결재는 직접 처리할 수 없습니다.");
		}
		if (!approved) {
			requireReason(opinionCn, "반려");
		}
		decide(targetNo, approved ? "02" : "03", user, opinionCn);
	}

	@Override
	public int summarizeDaily(String stdDt, String jobRunNo) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("stdDt", stdDt);
		param.put("befDt", DtUtil.addDays(stdDt, -1));
		param.put("monthStartDt", stdDt.substring(0, 6) + "01");
		param.put("jobRunNo", jobRunNo);
		pfTargetProcMapper.deleteDaySum(stdDt);
		return pfTargetProcMapper.insertDaySum(param);
	}

	/** 마감된 월의 건은 확정할 수 없다. */
	private void checkMonthOpen(PfTargetVO vo) throws Exception {
		String ym = vo.getBaseDt().substring(0, 6);
		if (pfTargetProcMapper.selectClosedCnt(ym) > 0) {
			throw new BizRuleException(ym + " 월은 이미 마감되었습니다.");
		}
	}

	@Override
	public int closeMonth(String closeYm, LoginVO user) throws Exception {
		if (!DtUtil.isYm(closeYm)) {
			throw new BizRuleException("마감년월이 올바르지 않습니다. " + closeYm);
		}
		if (pfTargetProcMapper.selectClosedCnt(closeYm) > 0) {
			throw new BizRuleException(closeYm + " 월은 이미 마감되었습니다.");
		}
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("closeYm", closeYm);
		param.put("befYm", DtUtil.addYm(closeYm, -1));
		param.put("userId", user.getUserId());
		param.put("closeDt", DtUtil.today());
		param.put("reopenCnt", pfTargetProcMapper.selectReopenCnt(closeYm));
		pfTargetProcMapper.deleteMonCls(closeYm);
		return pfTargetProcMapper.insertMonCls(param);
	}

	@Override
	public void reopenMonth(String closeYm, LoginVO user) throws Exception {
		if (pfTargetProcMapper.selectClosedCnt(DtUtil.addYm(closeYm, 1)) > 0) {
			throw new BizRuleException("다음 월이 마감되어 있어 " + closeYm + " 월을 풀 수 없습니다.");
		}
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("closeYm", closeYm);
		param.put("userId", user.getUserId());
		if (pfTargetProcMapper.updateMonClsReopen(param) == 0) {
			throw new BizRuleException(closeYm + " 월은 마감되지 않았습니다.");
		}
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return pfTargetProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<PfTargetVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", PfTargetFlow.openStates());
		return pfTargetProcMapper.selectOverdue(param);
	}

	@Override
	public List<PfTargetVO> retrieveForExport(String stdDt) throws Exception {
		return pfTargetProcMapper.selectForExport(stdDt);
	}
}
