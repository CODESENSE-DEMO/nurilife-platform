package kr.co.nurilife.sfa.pf.service.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.pf.service.PfClawbackCrctVO;
import kr.co.nurilife.sfa.pf.service.PfClawbackFlow;
import kr.co.nurilife.sfa.pf.service.PfClawbackHistVO;
import kr.co.nurilife.sfa.pf.service.PfClawbackNotiVO;
import kr.co.nurilife.sfa.pf.service.PfClawbackProcService;
import kr.co.nurilife.sfa.pf.service.PfClawbackReconVO;
import kr.co.nurilife.sfa.pf.service.PfClawbackVO;
import kr.co.nurilife.sfa.pf.service.PfClawbackValidator;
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
 * @Class Name : PfClawbackProcServiceImpl.java
 * @Description : 환수 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.01     신미경         최초생성
 * @ 2016.04.02     조은비         CSR-2016-0517 예외처리 보완
 * @ 2022.09.11     강민호         CSR-2022-0374 검색조건 기본값 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (신미경)
 * @since 2015.07.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("pfClawbackProcService")
public class PfClawbackProcServiceImpl extends EgovAbstractServiceImpl implements PfClawbackProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PfClawbackProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 14;

	/** PfClawbackProcMapper */
	@Resource(name = "pfClawbackProcMapper")
	private PfClawbackProcMapper pfClawbackProcMapper;

	/** PfClawbackHistMapper */
	@Resource(name = "pfClawbackHistMapper")
	private PfClawbackHistMapper pfClawbackHistMapper;

	/** PfClawbackCrctMapper */
	@Resource(name = "pfClawbackCrctMapper")
	private PfClawbackCrctMapper pfClawbackCrctMapper;

	/** PfClawbackNotiMapper */
	@Resource(name = "pfClawbackNotiMapper")
	private PfClawbackNotiMapper pfClawbackNotiMapper;

	/** PfClawbackReconMapper */
	@Resource(name = "pfClawbackReconMapper")
	private PfClawbackReconMapper pfClawbackReconMapper;

	@Override
	public void assign(String clawbackNo, LoginVO user, String reasonCn) throws Exception {
		PfClawbackVO vo = lock(clawbackNo);
		String aftStatCd = PfClawbackFlow.RULE.next("assign", vo.getStatCd());
		PfClawbackValidator.check(vo);
		changeStatus(vo, "assign", aftStatCd, user, reasonCn);
	}

	@Override
	public void start(String clawbackNo, LoginVO user, String reasonCn) throws Exception {
		PfClawbackVO vo = lock(clawbackNo);
		String aftStatCd = PfClawbackFlow.RULE.next("start", vo.getStatCd());
		changeStatus(vo, "start", aftStatCd, user, reasonCn);
	}

	@Override
	public void hold(String clawbackNo, LoginVO user, String reasonCn) throws Exception {
		PfClawbackVO vo = lock(clawbackNo);
		String aftStatCd = PfClawbackFlow.RULE.next("hold", vo.getStatCd());
		requireReason(reasonCn, "보류");
		changeStatus(vo, "hold", aftStatCd, user, reasonCn);
	}

	@Override
	public void complete(String clawbackNo, LoginVO user, String reasonCn) throws Exception {
		PfClawbackVO vo = lock(clawbackNo);
		String aftStatCd = PfClawbackFlow.RULE.next("complete", vo.getStatCd());
		changeStatus(vo, "complete", aftStatCd, user, reasonCn);
	}

	@Override
	public void close(String clawbackNo, LoginVO user, String reasonCn) throws Exception {
		PfClawbackVO vo = lock(clawbackNo);
		String aftStatCd = PfClawbackFlow.RULE.next("close", vo.getStatCd());
		changeStatus(vo, "close", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private PfClawbackVO lock(String clawbackNo) throws Exception {
		PfClawbackVO vo = pfClawbackProcMapper.selectForUpdate(clawbackNo);
		if (vo == null) {
			throw new BizRuleException("환수 정보가 없습니다. 번호: " + clawbackNo);
		}
		return vo;
	}

	private void changeStatus(PfClawbackVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("clawbackNo", vo.getClawbackNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (pfClawbackProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		registNotice(vo, action, aftStatCd, user);
		LOGGER.info("{} {} : {} -> {} by {}", "환수", vo.getClawbackNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(PfClawbackVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		PfClawbackHistVO row = new PfClawbackHistVO();
		row.setClawbackNo(vo.getClawbackNo());
		row.setHistSeq(String.valueOf(pfClawbackProcMapper.selectNextHistSeq(vo.getClawbackNo())));
		row.setAgentNm(vo.getAgentNm());
		row.setPaidCommAmt(vo.getPaidCommAmt());
		row.setChgTypeCd(PfClawbackFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(PfClawbackFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(PfClawbackFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		pfClawbackHistMapper.registPfClawbackHist(row);
	}

	@Override
	public List<?> retrieveHistory(String clawbackNo) throws Exception {
		return pfClawbackProcMapper.selectHistory(clawbackNo);
	}

	/** 직전 처리자에게 결과를 알린다. 본인이 처리한 건은 보내지 않는다. */
	private void registNotice(PfClawbackVO vo, String action, String aftStatCd, LoginVO user) throws Exception {
		if (ValidUtil.isEmpty(vo.getProcUserId()) || vo.getProcUserId().equals(user.getUserId())) {
			return;
		}
		PfClawbackNotiVO row = new PfClawbackNotiVO();
		row.setClawbackNo(vo.getClawbackNo());
		row.setNotiSeq(String.valueOf(pfClawbackProcMapper.selectNextNotiSeq(vo.getClawbackNo())));
		row.setAgentNm(vo.getAgentNm());
		row.setPaidCommAmt(vo.getPaidCommAmt());
		row.setNotiChannelCd("01");
		row.setNotiTypeCd(PfClawbackFlow.actionCode(action));
		row.setRecvUserId(vo.getProcUserId());
		row.setNotiTitleNm("[환수] " + PfClawbackFlow.actionName(action));
		row.setNotiCn(vo.getClawbackNo() + " 건이 " + PfClawbackFlow.RULE.stateName(aftStatCd) + " 상태로 바뀌었습니다.");
		row.setSendDt(DtUtil.now());
		row.setReadYn("N");
		row.setSendResultCd("01");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		pfClawbackNotiMapper.registPfClawbackNoti(row);
	}

	@Override
	public boolean reconcile(String stdDt, String srcSysCd, int srcCnt, BigDecimal srcAmt, LoginVO user) throws Exception {
		Map<String, Object> total = pfClawbackProcMapper.selectDayTotal(stdDt);
		BigDecimal tgtCnt = AmtUtil.toDec(String.valueOf(total.get("CNT")));
		BigDecimal tgtAmt = AmtUtil.toDec(String.valueOf(total.get("AMT")));
		BigDecimal diffCnt = BigDecimal.valueOf(srcCnt).subtract(tgtCnt);
		BigDecimal diffAmt = srcAmt.subtract(tgtAmt);
		boolean matched = diffCnt.signum() == 0 && diffAmt.signum() == 0;

		PfClawbackReconVO row = new PfClawbackReconVO();
		row.setReconDt(stdDt);
		row.setReconSeq(String.valueOf(pfClawbackProcMapper.selectNextReconSeq(stdDt)));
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
		pfClawbackReconMapper.registPfClawbackRecon(row);
		return matched;
	}

	@Override
	public void correct(String clawbackNo, String aftValue, String reasonCn, LoginVO user) throws Exception {
		requireReason(reasonCn, "정정");
		PfClawbackVO vo = lock(clawbackNo);
		PfClawbackCrctVO row = new PfClawbackCrctVO();
		row.setClawbackNo(clawbackNo);
		row.setCrctSeq(String.valueOf(pfClawbackProcMapper.selectNextCrctSeq(clawbackNo)));
		row.setAgentNm(vo.getAgentNm());
		row.setPaidCommAmt(vo.getPaidCommAmt());
		row.setCrctTypeCd("01");
		row.setCrctItemNm("기지급수수료금액");
		row.setBefCrctAmt(vo.getPaidCommAmt());
		row.setAftCrctAmt(aftValue);
		row.setCrctReasonCn(reasonCn);
		row.setCrctUserId(user.getUserId());
		row.setCrctDt(DtUtil.today());
		row.setAprvYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());

		// 바꾼 값이 업무 규칙에 맞는지 확인한 뒤 반영
		vo.setPaidCommAmt(aftValue);
		PfClawbackValidator.check(vo);
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("clawbackNo", clawbackNo);
		param.put("aftValue", aftValue);
		param.put("userId", user.getUserId());
		pfClawbackProcMapper.updateCorrectValue(param);
		pfClawbackCrctMapper.registPfClawbackCrct(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return pfClawbackProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<PfClawbackVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", PfClawbackFlow.openStates());
		return pfClawbackProcMapper.selectOverdue(param);
	}

	@Override
	public List<PfClawbackVO> retrieveForExport(String stdDt) throws Exception {
		return pfClawbackProcMapper.selectForExport(stdDt);
	}
}
