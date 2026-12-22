package kr.co.nurilife.fis.gl.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.fis.gl.service.GlAccountAprvVO;
import kr.co.nurilife.fis.gl.service.GlAccountCrctVO;
import kr.co.nurilife.fis.gl.service.GlAccountFlow;
import kr.co.nurilife.fis.gl.service.GlAccountHistVO;
import kr.co.nurilife.fis.gl.service.GlAccountProcService;
import kr.co.nurilife.fis.gl.service.GlAccountVO;
import kr.co.nurilife.fis.gl.service.GlAccountValidator;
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
 * @Class Name : GlAccountProcServiceImpl.java
 * @Description : 계정과목 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.08     오지은         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (오지은)
 * @since 2012.04.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("glAccountProcService")
public class GlAccountProcServiceImpl extends EgovAbstractServiceImpl implements GlAccountProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(GlAccountProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 30;

	/** GlAccountProcMapper */
	@Resource(name = "glAccountProcMapper")
	private GlAccountProcMapper glAccountProcMapper;

	/** GlAccountHistDAO */
	@Resource(name = "glAccountHistDAO")
	private GlAccountHistDAO glAccountHistDAO;

	/** GlAccountAprvDAO */
	@Resource(name = "glAccountAprvDAO")
	private GlAccountAprvDAO glAccountAprvDAO;

	/** GlAccountCrctDAO */
	@Resource(name = "glAccountCrctDAO")
	private GlAccountCrctDAO glAccountCrctDAO;

	@Override
	public void requestAprv(String acctCd, LoginVO user, String reasonCn) throws Exception {
		GlAccountVO vo = lock(acctCd);
		String aftStatCd = GlAccountFlow.RULE.next("requestAprv", vo.getStatCd());
		GlAccountValidator.check(vo);
		changeStatus(vo, "requestAprv", aftStatCd, user, reasonCn);
		registApproval(vo, user, reasonCn);
	}

	@Override
	public void approve(String acctCd, LoginVO user, String reasonCn) throws Exception {
		GlAccountVO vo = lock(acctCd);
		String aftStatCd = GlAccountFlow.RULE.next("approve", vo.getStatCd());
		if (user.getUserId().equals(vo.getProcUserId())) {
			throw new BizRuleException("본인이 승인요청한 건은 직접 승인할 수 없습니다.");
		}
		changeStatus(vo, "approve", aftStatCd, user, reasonCn);
		decide(acctCd, "02", user, reasonCn);
	}

	@Override
	public void reject(String acctCd, LoginVO user, String reasonCn) throws Exception {
		GlAccountVO vo = lock(acctCd);
		String aftStatCd = GlAccountFlow.RULE.next("reject", vo.getStatCd());
		requireReason(reasonCn, "반려");
		changeStatus(vo, "reject", aftStatCd, user, reasonCn);
		decide(acctCd, "03", user, reasonCn);
	}

	@Override
	public void post(String acctCd, LoginVO user, String reasonCn) throws Exception {
		GlAccountVO vo = lock(acctCd);
		String aftStatCd = GlAccountFlow.RULE.next("post", vo.getStatCd());
		checkMonthOpen(vo);
		changeStatus(vo, "post", aftStatCd, user, reasonCn);
	}

	@Override
	public void cancel(String acctCd, LoginVO user, String reasonCn) throws Exception {
		GlAccountVO vo = lock(acctCd);
		String aftStatCd = GlAccountFlow.RULE.next("cancel", vo.getStatCd());
		requireReason(reasonCn, "취소");
		changeStatus(vo, "cancel", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private GlAccountVO lock(String acctCd) throws Exception {
		GlAccountVO vo = glAccountProcMapper.selectForUpdate(acctCd);
		if (vo == null) {
			throw new BizRuleException("계정과목 정보가 없습니다. 번호: " + acctCd);
		}
		return vo;
	}

	private void changeStatus(GlAccountVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("acctCd", vo.getAcctCd());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (glAccountProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "계정과목", vo.getAcctCd(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(GlAccountVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		GlAccountHistVO row = new GlAccountHistVO();
		row.setAcctCd(vo.getAcctCd());
		row.setHistSeq(String.valueOf(glAccountProcMapper.selectNextHistSeq(vo.getAcctCd())));
		row.setAcctNm(vo.getAcctNm());
		row.setUseStartDt(vo.getUseStartDt());
		row.setChgTypeCd(GlAccountFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(GlAccountFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(GlAccountFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		glAccountHistDAO.insertGlAccountHist(row);
	}

	@Override
	public List<?> retrieveHistory(String acctCd) throws Exception {
		return glAccountProcMapper.selectHistory(acctCd);
	}

	private void registApproval(GlAccountVO vo, LoginVO user, String opinionCn) throws Exception {
		GlAccountAprvVO row = new GlAccountAprvVO();
		row.setAcctCd(vo.getAcctCd());
		row.setAprvSeq(String.valueOf(glAccountProcMapper.selectNextAprvSeq(vo.getAcctCd())));
		row.setAcctNm(vo.getAcctNm());
		row.setUseStartDt(vo.getUseStartDt());
		row.setAprvStepCd("01");
		row.setReqUserId(user.getUserId());
		row.setReqDt(DtUtil.today());
		row.setAprvStatCd("01");
		row.setAprvOpinionCn(opinionCn);
		row.setDeputyYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		glAccountAprvDAO.insertGlAccountAprv(row);
	}

	/** 대기 중인 결재를 승인(02)/반려(03)로 바꾼다. */
	private void decide(String acctCd, String aprvStatCd, LoginVO user, String opinionCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("acctCd", acctCd);
		param.put("aprvStatCd", aprvStatCd);
		param.put("userId", user.getUserId());
		param.put("userNm", user.getUserNm());
		param.put("aprvDt", DtUtil.now());
		param.put("opinionCn", opinionCn);
		if (glAccountProcMapper.updateApproval(param) == 0) {
			throw new BizRuleException("대기 중인 결재가 없습니다.");
		}
	}

	/** 마감된 월의 건은 확정할 수 없다. */
	private void checkMonthOpen(GlAccountVO vo) throws Exception {
		String ym = vo.getUseStartDt().substring(0, 6);
		if (glAccountProcMapper.selectClosedCnt(ym) > 0) {
			throw new BizRuleException(ym + " 월은 이미 마감되었습니다.");
		}
	}

	@Override
	public int closeMonth(String closeYm, LoginVO user) throws Exception {
		if (!DtUtil.isYm(closeYm)) {
			throw new BizRuleException("마감년월이 올바르지 않습니다. " + closeYm);
		}
		if (glAccountProcMapper.selectClosedCnt(closeYm) > 0) {
			throw new BizRuleException(closeYm + " 월은 이미 마감되었습니다.");
		}
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("closeYm", closeYm);
		param.put("befYm", DtUtil.addYm(closeYm, -1));
		param.put("userId", user.getUserId());
		param.put("closeDt", DtUtil.today());
		param.put("reopenCnt", glAccountProcMapper.selectReopenCnt(closeYm));
		glAccountProcMapper.deleteMonCls(closeYm);
		return glAccountProcMapper.insertMonCls(param);
	}

	@Override
	public void reopenMonth(String closeYm, LoginVO user) throws Exception {
		if (glAccountProcMapper.selectClosedCnt(DtUtil.addYm(closeYm, 1)) > 0) {
			throw new BizRuleException("다음 월이 마감되어 있어 " + closeYm + " 월을 풀 수 없습니다.");
		}
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("closeYm", closeYm);
		param.put("userId", user.getUserId());
		if (glAccountProcMapper.updateMonClsReopen(param) == 0) {
			throw new BizRuleException(closeYm + " 월은 마감되지 않았습니다.");
		}
	}

	@Override
	public void correct(String acctCd, String aftValue, String reasonCn, LoginVO user) throws Exception {
		requireReason(reasonCn, "정정");
		GlAccountVO vo = lock(acctCd);
		GlAccountCrctVO row = new GlAccountCrctVO();
		row.setAcctCd(acctCd);
		row.setCrctSeq(String.valueOf(glAccountProcMapper.selectNextCrctSeq(acctCd)));
		row.setAcctNm(vo.getAcctNm());
		row.setUseStartDt(vo.getUseStartDt());
		row.setCrctTypeCd("01");
		row.setCrctItemNm("계정명");
		row.setBefCrctCn(vo.getAcctNm());
		row.setAftCrctCn(aftValue);
		row.setCrctReasonCn(reasonCn);
		row.setCrctUserId(user.getUserId());
		row.setCrctDt(DtUtil.today());
		row.setAprvYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());

		// 바꾼 값이 업무 규칙에 맞는지 확인한 뒤 반영
		vo.setAcctNm(aftValue);
		GlAccountValidator.check(vo);
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("acctCd", acctCd);
		param.put("aftValue", aftValue);
		param.put("userId", user.getUserId());
		glAccountProcMapper.updateCorrectValue(param);
		glAccountCrctDAO.insertGlAccountCrct(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return glAccountProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<GlAccountVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", GlAccountFlow.openStates());
		return glAccountProcMapper.selectOverdue(param);
	}

	@Override
	public List<GlAccountVO> retrieveForExport(String stdDt) throws Exception {
		return glAccountProcMapper.selectForExport(stdDt);
	}
}
