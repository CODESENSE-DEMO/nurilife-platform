package kr.co.nurilife.fis.ar.service.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.fis.ar.service.ArSuspenseErrVO;
import kr.co.nurilife.fis.ar.service.ArSuspenseFlow;
import kr.co.nurilife.fis.ar.service.ArSuspenseHistVO;
import kr.co.nurilife.fis.ar.service.ArSuspenseProcService;
import kr.co.nurilife.fis.ar.service.ArSuspenseReconVO;
import kr.co.nurilife.fis.ar.service.ArSuspenseTrgtVO;
import kr.co.nurilife.fis.ar.service.ArSuspenseVO;
import kr.co.nurilife.fis.ar.service.ArSuspenseValidator;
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
 * @Class Name : ArSuspenseProcServiceImpl.java
 * @Description : 가수금 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.23     조은비         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (조은비)
 * @since 2012.04.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("arSuspenseProcService")
public class ArSuspenseProcServiceImpl extends EgovAbstractServiceImpl implements ArSuspenseProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ArSuspenseProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 30;

	/** 오류내용 저장 최대 길이 (2000바이트, 한글 기준) */
	private static final int MAX_ERR_LEN = 1000;

	/** ArSuspenseProcMapper */
	@Resource(name = "arSuspenseProcMapper")
	private ArSuspenseProcMapper arSuspenseProcMapper;

	/** ArSuspenseHistDAO */
	@Resource(name = "arSuspenseHistDAO")
	private ArSuspenseHistDAO arSuspenseHistDAO;

	/** ArSuspenseErrDAO */
	@Resource(name = "arSuspenseErrDAO")
	private ArSuspenseErrDAO arSuspenseErrDAO;

	/** ArSuspenseReconDAO */
	@Resource(name = "arSuspenseReconDAO")
	private ArSuspenseReconDAO arSuspenseReconDAO;

	@Override
	public void requestAprv(String suspNo, LoginVO user, String reasonCn) throws Exception {
		ArSuspenseVO vo = lock(suspNo);
		String aftStatCd = ArSuspenseFlow.RULE.next("requestAprv", vo.getStatCd());
		ArSuspenseValidator.check(vo);
		changeStatus(vo, "requestAprv", aftStatCd, user, reasonCn);
	}

	@Override
	public void approve(String suspNo, LoginVO user, String reasonCn) throws Exception {
		ArSuspenseVO vo = lock(suspNo);
		String aftStatCd = ArSuspenseFlow.RULE.next("approve", vo.getStatCd());
		if (user.getUserId().equals(vo.getProcUserId())) {
			throw new BizRuleException("본인이 승인요청한 건은 직접 승인할 수 없습니다.");
		}
		changeStatus(vo, "approve", aftStatCd, user, reasonCn);
	}

	@Override
	public void reject(String suspNo, LoginVO user, String reasonCn) throws Exception {
		ArSuspenseVO vo = lock(suspNo);
		String aftStatCd = ArSuspenseFlow.RULE.next("reject", vo.getStatCd());
		requireReason(reasonCn, "반려");
		changeStatus(vo, "reject", aftStatCd, user, reasonCn);
	}

	@Override
	public void post(String suspNo, LoginVO user, String reasonCn) throws Exception {
		ArSuspenseVO vo = lock(suspNo);
		String aftStatCd = ArSuspenseFlow.RULE.next("post", vo.getStatCd());
		changeStatus(vo, "post", aftStatCd, user, reasonCn);
	}

	@Override
	public void cancel(String suspNo, LoginVO user, String reasonCn) throws Exception {
		ArSuspenseVO vo = lock(suspNo);
		String aftStatCd = ArSuspenseFlow.RULE.next("cancel", vo.getStatCd());
		requireReason(reasonCn, "취소");
		changeStatus(vo, "cancel", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private ArSuspenseVO lock(String suspNo) throws Exception {
		ArSuspenseVO vo = arSuspenseProcMapper.selectForUpdate(suspNo);
		if (vo == null) {
			throw new BizRuleException("가수금 정보가 없습니다. 번호: " + suspNo);
		}
		return vo;
	}

	private void changeStatus(ArSuspenseVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("suspNo", vo.getSuspNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (arSuspenseProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "가수금", vo.getSuspNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(ArSuspenseVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		ArSuspenseHistVO row = new ArSuspenseHistVO();
		row.setSuspNo(vo.getSuspNo());
		row.setHistSeq(String.valueOf(arSuspenseProcMapper.selectNextHistSeq(vo.getSuspNo())));
		row.setDepositorNm(vo.getDepositorNm());
		row.setDepositAmt(vo.getDepositAmt());
		row.setChgTypeCd(ArSuspenseFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(ArSuspenseFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(ArSuspenseFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		arSuspenseHistDAO.insertArSuspenseHist(row);
	}

	@Override
	public List<?> retrieveHistory(String suspNo) throws Exception {
		return arSuspenseProcMapper.selectHistory(suspNo);
	}

	@Override
	public boolean reconcile(String stdDt, String srcSysCd, int srcCnt, BigDecimal srcAmt, LoginVO user) throws Exception {
		Map<String, Object> total = arSuspenseProcMapper.selectDayTotal(stdDt);
		BigDecimal tgtCnt = AmtUtil.toDec(String.valueOf(total.get("CNT")));
		BigDecimal tgtAmt = AmtUtil.toDec(String.valueOf(total.get("AMT")));
		BigDecimal diffCnt = BigDecimal.valueOf(srcCnt).subtract(tgtCnt);
		BigDecimal diffAmt = srcAmt.subtract(tgtAmt);
		boolean matched = diffCnt.signum() == 0 && diffAmt.signum() == 0;

		ArSuspenseReconVO row = new ArSuspenseReconVO();
		row.setReconDt(stdDt);
		row.setReconSeq(String.valueOf(arSuspenseProcMapper.selectNextReconSeq(stdDt)));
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
		arSuspenseReconDAO.insertArSuspenseRecon(row);
		return matched;
	}

	@Override
	public int extractTarget(String extrDt, LoginVO user) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("extrDt", extrDt);
		param.put("userId", user.getUserId());
		arSuspenseProcMapper.deleteOpenTrgt(extrDt);
		return arSuspenseProcMapper.insertTrgt(param);
	}

	@Override
	public List<ArSuspenseTrgtVO> retrieveOpenTarget(String extrDt) throws Exception {
		return arSuspenseProcMapper.selectOpenTrgt(extrDt);
	}

	@Override
	public void recordTarget(ArSuspenseTrgtVO target, String procResultCd, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("extrDt", target.getExtrDt());
		param.put("trgtSeq", target.getTrgtSeq());
		param.put("procYn", "01".equals(procResultCd) ? "Y" : "N");
		param.put("procDt", DtUtil.today());
		param.put("procResultCd", procResultCd);
		param.put("reasonCn", reasonCn);
		arSuspenseProcMapper.updateTrgtResult(param);
	}

	@Override
	public void recordError(String suspNo, String errCd, String errCn, LoginVO user) throws Exception {
		registError(lock(suspNo), errCd, errCn, user);
	}

	private void registError(ArSuspenseVO vo, String errCd, String errCn, LoginVO user) throws Exception {
		ArSuspenseErrVO row = new ArSuspenseErrVO();
		row.setSuspNo(vo.getSuspNo());
		row.setErrSeq(String.valueOf(arSuspenseProcMapper.selectNextErrSeq(vo.getSuspNo())));
		row.setDepositorNm(vo.getDepositorNm());
		row.setDepositAmt(vo.getDepositAmt());
		row.setErrCd(errCd);
		row.setErrStepCd(vo.getStatCd());
		row.setErrNm("가수금 처리 오류");
		row.setErrCn(errCn != null && errCn.length() > MAX_ERR_LEN ? errCn.substring(0, MAX_ERR_LEN) : errCn);
		row.setErrDt(DtUtil.now());
		row.setRetryCnt("0");
		row.setResolveYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		arSuspenseErrDAO.insertArSuspenseErr(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return arSuspenseProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<ArSuspenseVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", ArSuspenseFlow.openStates());
		return arSuspenseProcMapper.selectOverdue(param);
	}

	@Override
	public List<ArSuspenseVO> retrieveForExport(String stdDt) throws Exception {
		return arSuspenseProcMapper.selectForExport(stdDt);
	}
}
