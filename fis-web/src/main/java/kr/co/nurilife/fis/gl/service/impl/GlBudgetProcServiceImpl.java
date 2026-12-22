package kr.co.nurilife.fis.gl.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.fis.gl.service.GlBudgetAprvVO;
import kr.co.nurilife.fis.gl.service.GlBudgetCrctVO;
import kr.co.nurilife.fis.gl.service.GlBudgetFlow;
import kr.co.nurilife.fis.gl.service.GlBudgetHistVO;
import kr.co.nurilife.fis.gl.service.GlBudgetProcService;
import kr.co.nurilife.fis.gl.service.GlBudgetVO;
import kr.co.nurilife.fis.gl.service.GlBudgetValidator;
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
 * @Class Name : GlBudgetProcServiceImpl.java
 * @Description : 예산 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.17     최동욱         최초생성
 * @ 2017.11.03     임재현         CSR-2017-0892 운영 오류 수정
 * @ 2020.10.21     이정민         CSR-2020-0886 화면 항목 변경
 * @ 2023.05.10     권혁진         CSR-2023-0124 컬럼 추가에 따른 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (최동욱)
 * @since 2012.04.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("glBudgetProcService")
public class GlBudgetProcServiceImpl extends EgovAbstractServiceImpl implements GlBudgetProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(GlBudgetProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 30;

	/** GlBudgetProcMapper */
	@Resource(name = "glBudgetProcMapper")
	private GlBudgetProcMapper glBudgetProcMapper;

	/** GlBudgetHistDAO */
	@Resource(name = "glBudgetHistDAO")
	private GlBudgetHistDAO glBudgetHistDAO;

	/** GlBudgetAprvDAO */
	@Resource(name = "glBudgetAprvDAO")
	private GlBudgetAprvDAO glBudgetAprvDAO;

	/** GlBudgetCrctDAO */
	@Resource(name = "glBudgetCrctDAO")
	private GlBudgetCrctDAO glBudgetCrctDAO;

	@Override
	public void requestAprv(String budgetNo, LoginVO user, String reasonCn) throws Exception {
		GlBudgetVO vo = lock(budgetNo);
		String aftStatCd = GlBudgetFlow.RULE.next("requestAprv", vo.getStatCd());
		GlBudgetValidator.check(vo);
		changeStatus(vo, "requestAprv", aftStatCd, user, reasonCn);
		registApproval(vo, user, reasonCn);
	}

	@Override
	public void approve(String budgetNo, LoginVO user, String reasonCn) throws Exception {
		GlBudgetVO vo = lock(budgetNo);
		String aftStatCd = GlBudgetFlow.RULE.next("approve", vo.getStatCd());
		if (user.getUserId().equals(vo.getProcUserId())) {
			throw new BizRuleException("본인이 승인요청한 건은 직접 승인할 수 없습니다.");
		}
		changeStatus(vo, "approve", aftStatCd, user, reasonCn);
		decide(budgetNo, "02", user, reasonCn);
	}

	@Override
	public void reject(String budgetNo, LoginVO user, String reasonCn) throws Exception {
		GlBudgetVO vo = lock(budgetNo);
		String aftStatCd = GlBudgetFlow.RULE.next("reject", vo.getStatCd());
		requireReason(reasonCn, "반려");
		changeStatus(vo, "reject", aftStatCd, user, reasonCn);
		decide(budgetNo, "03", user, reasonCn);
	}

	@Override
	public void post(String budgetNo, LoginVO user, String reasonCn) throws Exception {
		GlBudgetVO vo = lock(budgetNo);
		String aftStatCd = GlBudgetFlow.RULE.next("post", vo.getStatCd());
		checkMonthOpen(vo);
		changeStatus(vo, "post", aftStatCd, user, reasonCn);
	}

	@Override
	public void cancel(String budgetNo, LoginVO user, String reasonCn) throws Exception {
		GlBudgetVO vo = lock(budgetNo);
		String aftStatCd = GlBudgetFlow.RULE.next("cancel", vo.getStatCd());
		requireReason(reasonCn, "취소");
		changeStatus(vo, "cancel", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private GlBudgetVO lock(String budgetNo) throws Exception {
		GlBudgetVO vo = glBudgetProcMapper.selectForUpdate(budgetNo);
		if (vo == null) {
			throw new BizRuleException("예산 정보가 없습니다. 번호: " + budgetNo);
		}
		return vo;
	}

	private void changeStatus(GlBudgetVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("budgetNo", vo.getBudgetNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (glBudgetProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "예산", vo.getBudgetNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(GlBudgetVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		GlBudgetHistVO row = new GlBudgetHistVO();
		row.setBudgetNo(vo.getBudgetNo());
		row.setHistSeq(String.valueOf(glBudgetProcMapper.selectNextHistSeq(vo.getBudgetNo())));
		row.setBudgetNm(vo.getBudgetNm());
		row.setOrgBudgetAmt(vo.getOrgBudgetAmt());
		row.setChgTypeCd(GlBudgetFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(GlBudgetFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(GlBudgetFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		glBudgetHistDAO.insertGlBudgetHist(row);
	}

	@Override
	public List<?> retrieveHistory(String budgetNo) throws Exception {
		return glBudgetProcMapper.selectHistory(budgetNo);
	}

	private void registApproval(GlBudgetVO vo, LoginVO user, String opinionCn) throws Exception {
		GlBudgetAprvVO row = new GlBudgetAprvVO();
		row.setBudgetNo(vo.getBudgetNo());
		row.setAprvSeq(String.valueOf(glBudgetProcMapper.selectNextAprvSeq(vo.getBudgetNo())));
		row.setBudgetNm(vo.getBudgetNm());
		row.setOrgBudgetAmt(vo.getOrgBudgetAmt());
		row.setAprvStepCd("01");
		row.setReqUserId(user.getUserId());
		row.setReqDt(DtUtil.today());
		row.setAprvStatCd("01");
		row.setAprvOpinionCn(opinionCn);
		row.setDeputyYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		glBudgetAprvDAO.insertGlBudgetAprv(row);
	}

	/** 대기 중인 결재를 승인(02)/반려(03)로 바꾼다. */
	private void decide(String budgetNo, String aprvStatCd, LoginVO user, String opinionCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("budgetNo", budgetNo);
		param.put("aprvStatCd", aprvStatCd);
		param.put("userId", user.getUserId());
		param.put("userNm", user.getUserNm());
		param.put("aprvDt", DtUtil.now());
		param.put("opinionCn", opinionCn);
		if (glBudgetProcMapper.updateApproval(param) == 0) {
			throw new BizRuleException("대기 중인 결재가 없습니다.");
		}
	}

	/** 마감된 월의 건은 확정할 수 없다. */
	private void checkMonthOpen(GlBudgetVO vo) throws Exception {
		String ym = vo.getApplyDt().substring(0, 6);
		if (glBudgetProcMapper.selectClosedCnt(ym) > 0) {
			throw new BizRuleException(ym + " 월은 이미 마감되었습니다.");
		}
	}

	@Override
	public int closeMonth(String closeYm, LoginVO user) throws Exception {
		if (!DtUtil.isYm(closeYm)) {
			throw new BizRuleException("마감년월이 올바르지 않습니다. " + closeYm);
		}
		if (glBudgetProcMapper.selectClosedCnt(closeYm) > 0) {
			throw new BizRuleException(closeYm + " 월은 이미 마감되었습니다.");
		}
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("closeYm", closeYm);
		param.put("befYm", DtUtil.addYm(closeYm, -1));
		param.put("userId", user.getUserId());
		param.put("closeDt", DtUtil.today());
		param.put("reopenCnt", glBudgetProcMapper.selectReopenCnt(closeYm));
		glBudgetProcMapper.deleteMonCls(closeYm);
		return glBudgetProcMapper.insertMonCls(param);
	}

	@Override
	public void reopenMonth(String closeYm, LoginVO user) throws Exception {
		if (glBudgetProcMapper.selectClosedCnt(DtUtil.addYm(closeYm, 1)) > 0) {
			throw new BizRuleException("다음 월이 마감되어 있어 " + closeYm + " 월을 풀 수 없습니다.");
		}
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("closeYm", closeYm);
		param.put("userId", user.getUserId());
		if (glBudgetProcMapper.updateMonClsReopen(param) == 0) {
			throw new BizRuleException(closeYm + " 월은 마감되지 않았습니다.");
		}
	}

	@Override
	public void correct(String budgetNo, String aftValue, String reasonCn, LoginVO user) throws Exception {
		requireReason(reasonCn, "정정");
		GlBudgetVO vo = lock(budgetNo);
		GlBudgetCrctVO row = new GlBudgetCrctVO();
		row.setBudgetNo(budgetNo);
		row.setCrctSeq(String.valueOf(glBudgetProcMapper.selectNextCrctSeq(budgetNo)));
		row.setBudgetNm(vo.getBudgetNm());
		row.setOrgBudgetAmt(vo.getOrgBudgetAmt());
		row.setCrctTypeCd("01");
		row.setCrctItemNm("최초예산액");
		row.setBefCrctAmt(vo.getOrgBudgetAmt());
		row.setAftCrctAmt(aftValue);
		row.setCrctReasonCn(reasonCn);
		row.setCrctUserId(user.getUserId());
		row.setCrctDt(DtUtil.today());
		row.setAprvYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());

		// 바꾼 값이 업무 규칙에 맞는지 확인한 뒤 반영
		vo.setOrgBudgetAmt(aftValue);
		GlBudgetValidator.check(vo);
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("budgetNo", budgetNo);
		param.put("aftValue", aftValue);
		param.put("userId", user.getUserId());
		glBudgetProcMapper.updateCorrectValue(param);
		glBudgetCrctDAO.insertGlBudgetCrct(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return glBudgetProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<GlBudgetVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", GlBudgetFlow.openStates());
		return glBudgetProcMapper.selectOverdue(param);
	}

	@Override
	public List<GlBudgetVO> retrieveForExport(String stdDt) throws Exception {
		return glBudgetProcMapper.selectForExport(stdDt);
	}
}
