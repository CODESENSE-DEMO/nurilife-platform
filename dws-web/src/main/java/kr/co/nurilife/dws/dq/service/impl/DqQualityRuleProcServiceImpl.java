package kr.co.nurilife.dws.dq.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.dws.dq.service.DqQualityRuleAprvVO;
import kr.co.nurilife.dws.dq.service.DqQualityRuleCrctVO;
import kr.co.nurilife.dws.dq.service.DqQualityRuleErrVO;
import kr.co.nurilife.dws.dq.service.DqQualityRuleFlow;
import kr.co.nurilife.dws.dq.service.DqQualityRuleHistVO;
import kr.co.nurilife.dws.dq.service.DqQualityRuleProcService;
import kr.co.nurilife.dws.dq.service.DqQualityRuleVO;
import kr.co.nurilife.dws.dq.service.DqQualityRuleValidator;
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
 * @Class Name : DqQualityRuleProcServiceImpl.java
 * @Description : 품질규칙 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.06     서준호         최초생성
 * @ 2018.01.05     장혜린         CSR-2018-0035 검색조건 기본값 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (서준호)
 * @since 2017.01.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("dqQualityRuleProcService")
public class DqQualityRuleProcServiceImpl extends EgovAbstractServiceImpl implements DqQualityRuleProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(DqQualityRuleProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 2;

	/** 오류내용 저장 최대 길이 (2000바이트, 한글 기준) */
	private static final int MAX_ERR_LEN = 1000;

	/** DqQualityRuleProcMapper */
	@Resource(name = "dqQualityRuleProcMapper")
	private DqQualityRuleProcMapper dqQualityRuleProcMapper;

	/** DqQualityRuleHistMapper */
	@Resource(name = "dqQualityRuleHistMapper")
	private DqQualityRuleHistMapper dqQualityRuleHistMapper;

	/** DqQualityRuleAprvMapper */
	@Resource(name = "dqQualityRuleAprvMapper")
	private DqQualityRuleAprvMapper dqQualityRuleAprvMapper;

	/** DqQualityRuleErrMapper */
	@Resource(name = "dqQualityRuleErrMapper")
	private DqQualityRuleErrMapper dqQualityRuleErrMapper;

	/** DqQualityRuleCrctMapper */
	@Resource(name = "dqQualityRuleCrctMapper")
	private DqQualityRuleCrctMapper dqQualityRuleCrctMapper;

	@Override
	public void extract(String dqRuleNo, LoginVO user, String reasonCn) throws Exception {
		DqQualityRuleVO vo = lock(dqRuleNo);
		String aftStatCd = DqQualityRuleFlow.RULE.next("extract", vo.getStatCd());
		DqQualityRuleValidator.check(vo);
		changeStatus(vo, "extract", aftStatCd, user, reasonCn);
	}

	@Override
	public void cleanse(String dqRuleNo, LoginVO user, String reasonCn) throws Exception {
		DqQualityRuleVO vo = lock(dqRuleNo);
		String aftStatCd = DqQualityRuleFlow.RULE.next("cleanse", vo.getStatCd());
		changeStatus(vo, "cleanse", aftStatCd, user, reasonCn);
	}

	@Override
	public void load(String dqRuleNo, LoginVO user, String reasonCn) throws Exception {
		DqQualityRuleVO vo = lock(dqRuleNo);
		String aftStatCd = DqQualityRuleFlow.RULE.next("load", vo.getStatCd());
		changeStatus(vo, "load", aftStatCd, user, reasonCn);
	}

	@Override
	public void verify(String dqRuleNo, LoginVO user, String reasonCn) throws Exception {
		DqQualityRuleVO vo = lock(dqRuleNo);
		String aftStatCd = DqQualityRuleFlow.RULE.next("verify", vo.getStatCd());
		if (dqQualityRuleProcMapper.selectPendingAprvCnt(dqRuleNo) > 0) {
			throw new BizRuleException("결재가 끝나지 않은 건입니다.");
		}
		changeStatus(vo, "verify", aftStatCd, user, reasonCn);
	}

	@Override
	public void fail(String dqRuleNo, LoginVO user, String reasonCn) throws Exception {
		DqQualityRuleVO vo = lock(dqRuleNo);
		String aftStatCd = DqQualityRuleFlow.RULE.next("fail", vo.getStatCd());
		requireReason(reasonCn, "오류처리");
		changeStatus(vo, "fail", aftStatCd, user, reasonCn);
		registError(vo, "FLOW", reasonCn, user);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private DqQualityRuleVO lock(String dqRuleNo) throws Exception {
		DqQualityRuleVO vo = dqQualityRuleProcMapper.selectForUpdate(dqRuleNo);
		if (vo == null) {
			throw new BizRuleException("품질규칙 정보가 없습니다. 번호: " + dqRuleNo);
		}
		return vo;
	}

	private void changeStatus(DqQualityRuleVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("dqRuleNo", vo.getDqRuleNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (dqQualityRuleProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "품질규칙", vo.getDqRuleNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(DqQualityRuleVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		DqQualityRuleHistVO row = new DqQualityRuleHistVO();
		row.setDqRuleNo(vo.getDqRuleNo());
		row.setHistSeq(String.valueOf(dqQualityRuleProcMapper.selectNextHistSeq(vo.getDqRuleNo())));
		row.setDqRuleNm(vo.getDqRuleNm());
		row.setApplyDt(vo.getApplyDt());
		row.setChgTypeCd(DqQualityRuleFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(DqQualityRuleFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(DqQualityRuleFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		dqQualityRuleHistMapper.registDqQualityRuleHist(row);
	}

	@Override
	public List<?> retrieveHistory(String dqRuleNo) throws Exception {
		return dqQualityRuleProcMapper.selectHistory(dqRuleNo);
	}

	private void registApproval(DqQualityRuleVO vo, LoginVO user, String opinionCn) throws Exception {
		DqQualityRuleAprvVO row = new DqQualityRuleAprvVO();
		row.setDqRuleNo(vo.getDqRuleNo());
		row.setAprvSeq(String.valueOf(dqQualityRuleProcMapper.selectNextAprvSeq(vo.getDqRuleNo())));
		row.setDqRuleNm(vo.getDqRuleNm());
		row.setApplyDt(vo.getApplyDt());
		row.setAprvStepCd("01");
		row.setReqUserId(user.getUserId());
		row.setReqDt(DtUtil.today());
		row.setAprvStatCd("01");
		row.setAprvOpinionCn(opinionCn);
		row.setDeputyYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		dqQualityRuleAprvMapper.registDqQualityRuleAprv(row);
	}

	/** 대기 중인 결재를 승인(02)/반려(03)로 바꾼다. */
	private void decide(String dqRuleNo, String aprvStatCd, LoginVO user, String opinionCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("dqRuleNo", dqRuleNo);
		param.put("aprvStatCd", aprvStatCd);
		param.put("userId", user.getUserId());
		param.put("userNm", user.getUserNm());
		param.put("aprvDt", DtUtil.now());
		param.put("opinionCn", opinionCn);
		if (dqQualityRuleProcMapper.updateApproval(param) == 0) {
			throw new BizRuleException("대기 중인 결재가 없습니다.");
		}
	}

	@Override
	public void requestApproval(String dqRuleNo, LoginVO user, String opinionCn) throws Exception {
		DqQualityRuleVO vo = lock(dqRuleNo);
		if (dqQualityRuleProcMapper.selectPendingAprvCnt(dqRuleNo) > 0) {
			throw new BizRuleException("이미 결재 진행 중입니다.");
		}
		registApproval(vo, user, opinionCn);
	}

	@Override
	public void decideApproval(String dqRuleNo, boolean approved, LoginVO user, String opinionCn) throws Exception {
		lock(dqRuleNo);
		if (user.getUserId().equals(dqQualityRuleProcMapper.selectAprvRequester(dqRuleNo))) {
			throw new BizRuleException("본인이 올린 결재는 직접 처리할 수 없습니다.");
		}
		if (!approved) {
			requireReason(opinionCn, "반려");
		}
		decide(dqRuleNo, approved ? "02" : "03", user, opinionCn);
	}

	@Override
	public void recordError(String dqRuleNo, String errCd, String errCn, LoginVO user) throws Exception {
		registError(lock(dqRuleNo), errCd, errCn, user);
	}

	private void registError(DqQualityRuleVO vo, String errCd, String errCn, LoginVO user) throws Exception {
		DqQualityRuleErrVO row = new DqQualityRuleErrVO();
		row.setDqRuleNo(vo.getDqRuleNo());
		row.setErrSeq(String.valueOf(dqQualityRuleProcMapper.selectNextErrSeq(vo.getDqRuleNo())));
		row.setDqRuleNm(vo.getDqRuleNm());
		row.setApplyDt(vo.getApplyDt());
		row.setErrCd(errCd);
		row.setErrStepCd(vo.getStatCd());
		row.setErrNm("품질규칙 처리 오류");
		row.setErrCn(errCn != null && errCn.length() > MAX_ERR_LEN ? errCn.substring(0, MAX_ERR_LEN) : errCn);
		row.setErrDt(DtUtil.now());
		row.setRetryCnt("0");
		row.setResolveYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		dqQualityRuleErrMapper.registDqQualityRuleErr(row);
	}

	@Override
	public void correct(String dqRuleNo, String aftValue, String reasonCn, LoginVO user) throws Exception {
		requireReason(reasonCn, "정정");
		DqQualityRuleVO vo = lock(dqRuleNo);
		DqQualityRuleCrctVO row = new DqQualityRuleCrctVO();
		row.setDqRuleNo(dqRuleNo);
		row.setCrctSeq(String.valueOf(dqQualityRuleProcMapper.selectNextCrctSeq(dqRuleNo)));
		row.setDqRuleNm(vo.getDqRuleNm());
		row.setApplyDt(vo.getApplyDt());
		row.setCrctTypeCd("01");
		row.setCrctItemNm("규칙명");
		row.setBefCrctCn(vo.getDqRuleNm());
		row.setAftCrctCn(aftValue);
		row.setCrctReasonCn(reasonCn);
		row.setCrctUserId(user.getUserId());
		row.setCrctDt(DtUtil.today());
		row.setAprvYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());

		// 바꾼 값이 업무 규칙에 맞는지 확인한 뒤 반영
		vo.setDqRuleNm(aftValue);
		DqQualityRuleValidator.check(vo);
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("dqRuleNo", dqRuleNo);
		param.put("aftValue", aftValue);
		param.put("userId", user.getUserId());
		dqQualityRuleProcMapper.updateCorrectValue(param);
		dqQualityRuleCrctMapper.registDqQualityRuleCrct(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return dqQualityRuleProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<DqQualityRuleVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", DqQualityRuleFlow.openStates());
		return dqQualityRuleProcMapper.selectOverdue(param);
	}

	@Override
	public List<DqQualityRuleVO> retrieveForExport(String stdDt) throws Exception {
		return dqQualityRuleProcMapper.selectForExport(stdDt);
	}
}
