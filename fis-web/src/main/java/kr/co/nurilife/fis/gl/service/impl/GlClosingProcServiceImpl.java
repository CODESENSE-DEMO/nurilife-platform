package kr.co.nurilife.fis.gl.service.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.fis.gl.service.GlClosingAprvVO;
import kr.co.nurilife.fis.gl.service.GlClosingErrVO;
import kr.co.nurilife.fis.gl.service.GlClosingFlow;
import kr.co.nurilife.fis.gl.service.GlClosingHistVO;
import kr.co.nurilife.fis.gl.service.GlClosingProcService;
import kr.co.nurilife.fis.gl.service.GlClosingReconVO;
import kr.co.nurilife.fis.gl.service.GlClosingVO;
import kr.co.nurilife.fis.gl.service.GlClosingValidator;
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
 * @Class Name : GlClosingProcServiceImpl.java
 * @Description : 결산작업 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.25     최동욱         최초생성
 * @ 2020.07.06     박지영         CSR-2020-0255 개인정보 마스킹 적용
 * @ 2022.05.25     오지은         CSR-2022-0181 차세대 전환 대응
 * @ 2022.12.19     권혁진         CSR-2022-0139 검색조건 기본값 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (최동욱)
 * @since 2012.04.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("glClosingProcService")
public class GlClosingProcServiceImpl extends EgovAbstractServiceImpl implements GlClosingProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(GlClosingProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 30;

	/** 오류내용 저장 최대 길이 (2000바이트, 한글 기준) */
	private static final int MAX_ERR_LEN = 1000;

	/** GlClosingProcMapper */
	@Resource(name = "glClosingProcMapper")
	private GlClosingProcMapper glClosingProcMapper;

	/** GlClosingHistDAO */
	@Resource(name = "glClosingHistDAO")
	private GlClosingHistDAO glClosingHistDAO;

	/** GlClosingAprvDAO */
	@Resource(name = "glClosingAprvDAO")
	private GlClosingAprvDAO glClosingAprvDAO;

	/** GlClosingErrDAO */
	@Resource(name = "glClosingErrDAO")
	private GlClosingErrDAO glClosingErrDAO;

	/** GlClosingReconDAO */
	@Resource(name = "glClosingReconDAO")
	private GlClosingReconDAO glClosingReconDAO;

	@Override
	public void requestAprv(String closingNo, LoginVO user, String reasonCn) throws Exception {
		GlClosingVO vo = lock(closingNo);
		String aftStatCd = GlClosingFlow.RULE.next("requestAprv", vo.getStatCd());
		GlClosingValidator.check(vo);
		changeStatus(vo, "requestAprv", aftStatCd, user, reasonCn);
		registApproval(vo, user, reasonCn);
	}

	@Override
	public void approve(String closingNo, LoginVO user, String reasonCn) throws Exception {
		GlClosingVO vo = lock(closingNo);
		String aftStatCd = GlClosingFlow.RULE.next("approve", vo.getStatCd());
		if (user.getUserId().equals(vo.getProcUserId())) {
			throw new BizRuleException("본인이 승인요청한 건은 직접 승인할 수 없습니다.");
		}
		changeStatus(vo, "approve", aftStatCd, user, reasonCn);
		decide(closingNo, "02", user, reasonCn);
	}

	@Override
	public void reject(String closingNo, LoginVO user, String reasonCn) throws Exception {
		GlClosingVO vo = lock(closingNo);
		String aftStatCd = GlClosingFlow.RULE.next("reject", vo.getStatCd());
		requireReason(reasonCn, "반려");
		changeStatus(vo, "reject", aftStatCd, user, reasonCn);
		decide(closingNo, "03", user, reasonCn);
	}

	@Override
	public void post(String closingNo, LoginVO user, String reasonCn) throws Exception {
		GlClosingVO vo = lock(closingNo);
		String aftStatCd = GlClosingFlow.RULE.next("post", vo.getStatCd());
		changeStatus(vo, "post", aftStatCd, user, reasonCn);
	}

	@Override
	public void cancel(String closingNo, LoginVO user, String reasonCn) throws Exception {
		GlClosingVO vo = lock(closingNo);
		String aftStatCd = GlClosingFlow.RULE.next("cancel", vo.getStatCd());
		requireReason(reasonCn, "취소");
		changeStatus(vo, "cancel", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private GlClosingVO lock(String closingNo) throws Exception {
		GlClosingVO vo = glClosingProcMapper.selectForUpdate(closingNo);
		if (vo == null) {
			throw new BizRuleException("결산작업 정보가 없습니다. 번호: " + closingNo);
		}
		return vo;
	}

	private void changeStatus(GlClosingVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("closingNo", vo.getClosingNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (glClosingProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "결산작업", vo.getClosingNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(GlClosingVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		GlClosingHistVO row = new GlClosingHistVO();
		row.setClosingNo(vo.getClosingNo());
		row.setHistSeq(String.valueOf(glClosingProcMapper.selectNextHistSeq(vo.getClosingNo())));
		row.setClosingNm(vo.getClosingNm());
		row.setProfitAmt(vo.getProfitAmt());
		row.setChgTypeCd(GlClosingFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(GlClosingFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(GlClosingFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		glClosingHistDAO.insertGlClosingHist(row);
	}

	@Override
	public List<?> retrieveHistory(String closingNo) throws Exception {
		return glClosingProcMapper.selectHistory(closingNo);
	}

	private void registApproval(GlClosingVO vo, LoginVO user, String opinionCn) throws Exception {
		GlClosingAprvVO row = new GlClosingAprvVO();
		row.setClosingNo(vo.getClosingNo());
		row.setAprvSeq(String.valueOf(glClosingProcMapper.selectNextAprvSeq(vo.getClosingNo())));
		row.setClosingNm(vo.getClosingNm());
		row.setProfitAmt(vo.getProfitAmt());
		row.setAprvStepCd("01");
		row.setReqUserId(user.getUserId());
		row.setReqDt(DtUtil.today());
		row.setAprvStatCd("01");
		row.setAprvOpinionCn(opinionCn);
		row.setDeputyYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		glClosingAprvDAO.insertGlClosingAprv(row);
	}

	/** 대기 중인 결재를 승인(02)/반려(03)로 바꾼다. */
	private void decide(String closingNo, String aprvStatCd, LoginVO user, String opinionCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("closingNo", closingNo);
		param.put("aprvStatCd", aprvStatCd);
		param.put("userId", user.getUserId());
		param.put("userNm", user.getUserNm());
		param.put("aprvDt", DtUtil.now());
		param.put("opinionCn", opinionCn);
		if (glClosingProcMapper.updateApproval(param) == 0) {
			throw new BizRuleException("대기 중인 결재가 없습니다.");
		}
	}

	@Override
	public boolean reconcile(String stdDt, String srcSysCd, int srcCnt, BigDecimal srcAmt, LoginVO user) throws Exception {
		Map<String, Object> total = glClosingProcMapper.selectDayTotal(stdDt);
		BigDecimal tgtCnt = AmtUtil.toDec(String.valueOf(total.get("CNT")));
		BigDecimal tgtAmt = AmtUtil.toDec(String.valueOf(total.get("AMT")));
		BigDecimal diffCnt = BigDecimal.valueOf(srcCnt).subtract(tgtCnt);
		BigDecimal diffAmt = srcAmt.subtract(tgtAmt);
		boolean matched = diffCnt.signum() == 0 && diffAmt.signum() == 0;

		GlClosingReconVO row = new GlClosingReconVO();
		row.setReconDt(stdDt);
		row.setReconSeq(String.valueOf(glClosingProcMapper.selectNextReconSeq(stdDt)));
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
		glClosingReconDAO.insertGlClosingRecon(row);
		return matched;
	}

	@Override
	public void recordError(String closingNo, String errCd, String errCn, LoginVO user) throws Exception {
		registError(lock(closingNo), errCd, errCn, user);
	}

	private void registError(GlClosingVO vo, String errCd, String errCn, LoginVO user) throws Exception {
		GlClosingErrVO row = new GlClosingErrVO();
		row.setClosingNo(vo.getClosingNo());
		row.setErrSeq(String.valueOf(glClosingProcMapper.selectNextErrSeq(vo.getClosingNo())));
		row.setClosingNm(vo.getClosingNm());
		row.setProfitAmt(vo.getProfitAmt());
		row.setErrCd(errCd);
		row.setErrStepCd(vo.getStatCd());
		row.setErrNm("결산작업 처리 오류");
		row.setErrCn(errCn != null && errCn.length() > MAX_ERR_LEN ? errCn.substring(0, MAX_ERR_LEN) : errCn);
		row.setErrDt(DtUtil.now());
		row.setRetryCnt("0");
		row.setResolveYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		glClosingErrDAO.insertGlClosingErr(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return glClosingProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<GlClosingVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", GlClosingFlow.openStates());
		return glClosingProcMapper.selectOverdue(param);
	}

	@Override
	public List<GlClosingVO> retrieveForExport(String stdDt) throws Exception {
		return glClosingProcMapper.selectForExport(stdDt);
	}
}
