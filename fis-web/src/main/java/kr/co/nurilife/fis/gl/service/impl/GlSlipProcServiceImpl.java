package kr.co.nurilife.fis.gl.service.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.fis.gl.service.GlSlipAprvVO;
import kr.co.nurilife.fis.gl.service.GlSlipFlow;
import kr.co.nurilife.fis.gl.service.GlSlipHistVO;
import kr.co.nurilife.fis.gl.service.GlSlipProcService;
import kr.co.nurilife.fis.gl.service.GlSlipVO;
import kr.co.nurilife.fis.gl.service.GlSlipValidator;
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
 * @Class Name : GlSlipProcServiceImpl.java
 * @Description : 회계전표 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.27     신미경         최초생성
 * @ 2013.01.09     서준호         CSR-2013-0577 정렬순서 변경
 * @ 2013.08.09     이정민         CSR-2013-0847 정렬순서 변경
 * @ 2018.02.22     신미경         CSR-2018-0222 정렬순서 변경
 * @ 2022.12.11     이정민         CSR-2022-0304 금감원 지적사항 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (신미경)
 * @since 2012.04.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("glSlipProcService")
public class GlSlipProcServiceImpl extends EgovAbstractServiceImpl implements GlSlipProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(GlSlipProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 30;

	/** GlSlipProcMapper */
	@Resource(name = "glSlipProcMapper")
	private GlSlipProcMapper glSlipProcMapper;

	/** GlSlipHistDAO */
	@Resource(name = "glSlipHistDAO")
	private GlSlipHistDAO glSlipHistDAO;

	/** GlSlipAprvDAO */
	@Resource(name = "glSlipAprvDAO")
	private GlSlipAprvDAO glSlipAprvDAO;

	@Override
	public void requestAprv(String slipNo, LoginVO user, String reasonCn) throws Exception {
		GlSlipVO vo = lock(slipNo);
		String aftStatCd = GlSlipFlow.RULE.next("requestAprv", vo.getStatCd());
		GlSlipValidator.check(vo);
		changeStatus(vo, "requestAprv", aftStatCd, user, reasonCn);
		registApproval(vo, user, reasonCn);
	}

	@Override
	public void approve(String slipNo, LoginVO user, String reasonCn) throws Exception {
		GlSlipVO vo = lock(slipNo);
		String aftStatCd = GlSlipFlow.RULE.next("approve", vo.getStatCd());
		if (user.getUserId().equals(vo.getProcUserId())) {
			throw new BizRuleException("본인이 승인요청한 건은 직접 승인할 수 없습니다.");
		}
		changeStatus(vo, "approve", aftStatCd, user, reasonCn);
		decide(slipNo, "02", user, reasonCn);
	}

	@Override
	public void reject(String slipNo, LoginVO user, String reasonCn) throws Exception {
		GlSlipVO vo = lock(slipNo);
		String aftStatCd = GlSlipFlow.RULE.next("reject", vo.getStatCd());
		requireReason(reasonCn, "반려");
		changeStatus(vo, "reject", aftStatCd, user, reasonCn);
		decide(slipNo, "03", user, reasonCn);
	}

	@Override
	public void post(String slipNo, LoginVO user, String reasonCn) throws Exception {
		GlSlipVO vo = lock(slipNo);
		String aftStatCd = GlSlipFlow.RULE.next("post", vo.getStatCd());
		checkDetailSum(vo);
		changeStatus(vo, "post", aftStatCd, user, reasonCn);
	}

	@Override
	public void cancel(String slipNo, LoginVO user, String reasonCn) throws Exception {
		GlSlipVO vo = lock(slipNo);
		String aftStatCd = GlSlipFlow.RULE.next("cancel", vo.getStatCd());
		requireReason(reasonCn, "취소");
		changeStatus(vo, "cancel", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private GlSlipVO lock(String slipNo) throws Exception {
		GlSlipVO vo = glSlipProcMapper.selectForUpdate(slipNo);
		if (vo == null) {
			throw new BizRuleException("회계전표 정보가 없습니다. 번호: " + slipNo);
		}
		return vo;
	}

	private void changeStatus(GlSlipVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("slipNo", vo.getSlipNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (glSlipProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "회계전표", vo.getSlipNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(GlSlipVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		GlSlipHistVO row = new GlSlipHistVO();
		row.setSlipNo(vo.getSlipNo());
		row.setHistSeq(String.valueOf(glSlipProcMapper.selectNextHistSeq(vo.getSlipNo())));
		row.setSlipNm(vo.getSlipNm());
		row.setDebitAmt(vo.getDebitAmt());
		row.setChgTypeCd(GlSlipFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(GlSlipFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(GlSlipFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		glSlipHistDAO.insertGlSlipHist(row);
	}

	@Override
	public List<?> retrieveHistory(String slipNo) throws Exception {
		return glSlipProcMapper.selectHistory(slipNo);
	}

	private void registApproval(GlSlipVO vo, LoginVO user, String opinionCn) throws Exception {
		GlSlipAprvVO row = new GlSlipAprvVO();
		row.setSlipNo(vo.getSlipNo());
		row.setAprvSeq(String.valueOf(glSlipProcMapper.selectNextAprvSeq(vo.getSlipNo())));
		row.setSlipNm(vo.getSlipNm());
		row.setDebitAmt(vo.getDebitAmt());
		row.setAprvStepCd("01");
		row.setReqUserId(user.getUserId());
		row.setReqDt(DtUtil.today());
		row.setAprvStatCd("01");
		row.setAprvOpinionCn(opinionCn);
		row.setDeputyYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		glSlipAprvDAO.insertGlSlipAprv(row);
	}

	/** 대기 중인 결재를 승인(02)/반려(03)로 바꾼다. */
	private void decide(String slipNo, String aprvStatCd, LoginVO user, String opinionCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("slipNo", slipNo);
		param.put("aprvStatCd", aprvStatCd);
		param.put("userId", user.getUserId());
		param.put("userNm", user.getUserNm());
		param.put("aprvDt", DtUtil.now());
		param.put("opinionCn", opinionCn);
		if (glSlipProcMapper.updateApproval(param) == 0) {
			throw new BizRuleException("대기 중인 결재가 없습니다.");
		}
	}

	/** 상세가 등록된 건은 상세금액 합계가 차변금액과 같아야 한다. */
	private void checkDetailSum(GlSlipVO vo) throws Exception {
		BigDecimal sum = glSlipProcMapper.selectDetailSum(vo.getSlipNo());
		if (sum != null && sum.compareTo(AmtUtil.toDec(vo.getDebitAmt())) != 0) {
			throw new BizRuleException("상세금액 합계가 차변금액과 다릅니다. 상세 " + AmtUtil.format(sum.toPlainString()) + ", 차변금액 "
					+ AmtUtil.format(vo.getDebitAmt()));
		}
	}

	@Override
	public int summarizeDaily(String stdDt, String jobRunNo) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("stdDt", stdDt);
		param.put("befDt", DtUtil.addDays(stdDt, -1));
		param.put("monthStartDt", stdDt.substring(0, 6) + "01");
		param.put("jobRunNo", jobRunNo);
		glSlipProcMapper.deleteDaySum(stdDt);
		return glSlipProcMapper.insertDaySum(param);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return glSlipProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<GlSlipVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", GlSlipFlow.openStates());
		return glSlipProcMapper.selectOverdue(param);
	}

	@Override
	public List<GlSlipVO> retrieveForExport(String stdDt) throws Exception {
		return glSlipProcMapper.selectForExport(stdDt);
	}
}
