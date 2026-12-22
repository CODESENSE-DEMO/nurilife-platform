package kr.co.nurilife.fis.rs.service.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.fis.rs.service.RsReserveAprvVO;
import kr.co.nurilife.fis.rs.service.RsReserveFlow;
import kr.co.nurilife.fis.rs.service.RsReserveHistVO;
import kr.co.nurilife.fis.rs.service.RsReserveProcService;
import kr.co.nurilife.fis.rs.service.RsReserveReconVO;
import kr.co.nurilife.fis.rs.service.RsReserveVO;
import kr.co.nurilife.fis.rs.service.RsReserveValidator;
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
 * @Class Name : RsReserveProcServiceImpl.java
 * @Description : 책임준비금 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.13     최동욱         최초생성
 * @ 2021.01.17     박지영         CSR-2021-0156 금감원 지적사항 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (최동욱)
 * @since 2012.04.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rsReserveProcService")
public class RsReserveProcServiceImpl extends EgovAbstractServiceImpl implements RsReserveProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RsReserveProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 30;

	/** RsReserveProcMapper */
	@Resource(name = "rsReserveProcMapper")
	private RsReserveProcMapper rsReserveProcMapper;

	/** RsReserveHistDAO */
	@Resource(name = "rsReserveHistDAO")
	private RsReserveHistDAO rsReserveHistDAO;

	/** RsReserveAprvDAO */
	@Resource(name = "rsReserveAprvDAO")
	private RsReserveAprvDAO rsReserveAprvDAO;

	/** RsReserveReconDAO */
	@Resource(name = "rsReserveReconDAO")
	private RsReserveReconDAO rsReserveReconDAO;

	@Override
	public void requestAprv(String reserveNo, LoginVO user, String reasonCn) throws Exception {
		RsReserveVO vo = lock(reserveNo);
		String aftStatCd = RsReserveFlow.RULE.next("requestAprv", vo.getStatCd());
		RsReserveValidator.check(vo);
		changeStatus(vo, "requestAprv", aftStatCd, user, reasonCn);
		registApproval(vo, user, reasonCn);
	}

	@Override
	public void approve(String reserveNo, LoginVO user, String reasonCn) throws Exception {
		RsReserveVO vo = lock(reserveNo);
		String aftStatCd = RsReserveFlow.RULE.next("approve", vo.getStatCd());
		if (user.getUserId().equals(vo.getProcUserId())) {
			throw new BizRuleException("본인이 승인요청한 건은 직접 승인할 수 없습니다.");
		}
		changeStatus(vo, "approve", aftStatCd, user, reasonCn);
		decide(reserveNo, "02", user, reasonCn);
	}

	@Override
	public void reject(String reserveNo, LoginVO user, String reasonCn) throws Exception {
		RsReserveVO vo = lock(reserveNo);
		String aftStatCd = RsReserveFlow.RULE.next("reject", vo.getStatCd());
		requireReason(reasonCn, "반려");
		changeStatus(vo, "reject", aftStatCd, user, reasonCn);
		decide(reserveNo, "03", user, reasonCn);
	}

	@Override
	public void post(String reserveNo, LoginVO user, String reasonCn) throws Exception {
		RsReserveVO vo = lock(reserveNo);
		String aftStatCd = RsReserveFlow.RULE.next("post", vo.getStatCd());
		checkMonthOpen(vo);
		changeStatus(vo, "post", aftStatCd, user, reasonCn);
	}

	@Override
	public void cancel(String reserveNo, LoginVO user, String reasonCn) throws Exception {
		RsReserveVO vo = lock(reserveNo);
		String aftStatCd = RsReserveFlow.RULE.next("cancel", vo.getStatCd());
		requireReason(reasonCn, "취소");
		changeStatus(vo, "cancel", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private RsReserveVO lock(String reserveNo) throws Exception {
		RsReserveVO vo = rsReserveProcMapper.selectForUpdate(reserveNo);
		if (vo == null) {
			throw new BizRuleException("책임준비금 정보가 없습니다. 번호: " + reserveNo);
		}
		return vo;
	}

	private void changeStatus(RsReserveVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("reserveNo", vo.getReserveNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (rsReserveProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "책임준비금", vo.getReserveNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(RsReserveVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		RsReserveHistVO row = new RsReserveHistVO();
		row.setReserveNo(vo.getReserveNo());
		row.setHistSeq(String.valueOf(rsReserveProcMapper.selectNextHistSeq(vo.getReserveNo())));
		row.setBaseDt(vo.getBaseDt());
		row.setNetPremAmt(vo.getNetPremAmt());
		row.setChgTypeCd(RsReserveFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(RsReserveFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(RsReserveFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		rsReserveHistDAO.insertRsReserveHist(row);
	}

	@Override
	public List<?> retrieveHistory(String reserveNo) throws Exception {
		return rsReserveProcMapper.selectHistory(reserveNo);
	}

	private void registApproval(RsReserveVO vo, LoginVO user, String opinionCn) throws Exception {
		RsReserveAprvVO row = new RsReserveAprvVO();
		row.setReserveNo(vo.getReserveNo());
		row.setAprvSeq(String.valueOf(rsReserveProcMapper.selectNextAprvSeq(vo.getReserveNo())));
		row.setBaseDt(vo.getBaseDt());
		row.setNetPremAmt(vo.getNetPremAmt());
		row.setAprvStepCd("01");
		row.setReqUserId(user.getUserId());
		row.setReqDt(DtUtil.today());
		row.setAprvStatCd("01");
		row.setAprvOpinionCn(opinionCn);
		row.setDeputyYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		rsReserveAprvDAO.insertRsReserveAprv(row);
	}

	/** 대기 중인 결재를 승인(02)/반려(03)로 바꾼다. */
	private void decide(String reserveNo, String aprvStatCd, LoginVO user, String opinionCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("reserveNo", reserveNo);
		param.put("aprvStatCd", aprvStatCd);
		param.put("userId", user.getUserId());
		param.put("userNm", user.getUserNm());
		param.put("aprvDt", DtUtil.now());
		param.put("opinionCn", opinionCn);
		if (rsReserveProcMapper.updateApproval(param) == 0) {
			throw new BizRuleException("대기 중인 결재가 없습니다.");
		}
	}

	/** 마감된 월의 건은 확정할 수 없다. */
	private void checkMonthOpen(RsReserveVO vo) throws Exception {
		String ym = vo.getBaseDt().substring(0, 6);
		if (rsReserveProcMapper.selectClosedCnt(ym) > 0) {
			throw new BizRuleException(ym + " 월은 이미 마감되었습니다.");
		}
	}

	@Override
	public int closeMonth(String closeYm, LoginVO user) throws Exception {
		if (!DtUtil.isYm(closeYm)) {
			throw new BizRuleException("마감년월이 올바르지 않습니다. " + closeYm);
		}
		if (rsReserveProcMapper.selectClosedCnt(closeYm) > 0) {
			throw new BizRuleException(closeYm + " 월은 이미 마감되었습니다.");
		}
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("closeYm", closeYm);
		param.put("befYm", DtUtil.addYm(closeYm, -1));
		param.put("userId", user.getUserId());
		param.put("closeDt", DtUtil.today());
		param.put("reopenCnt", rsReserveProcMapper.selectReopenCnt(closeYm));
		rsReserveProcMapper.deleteMonCls(closeYm);
		return rsReserveProcMapper.insertMonCls(param);
	}

	@Override
	public void reopenMonth(String closeYm, LoginVO user) throws Exception {
		if (rsReserveProcMapper.selectClosedCnt(DtUtil.addYm(closeYm, 1)) > 0) {
			throw new BizRuleException("다음 월이 마감되어 있어 " + closeYm + " 월을 풀 수 없습니다.");
		}
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("closeYm", closeYm);
		param.put("userId", user.getUserId());
		if (rsReserveProcMapper.updateMonClsReopen(param) == 0) {
			throw new BizRuleException(closeYm + " 월은 마감되지 않았습니다.");
		}
	}

	@Override
	public boolean reconcile(String stdDt, String srcSysCd, int srcCnt, BigDecimal srcAmt, LoginVO user) throws Exception {
		Map<String, Object> total = rsReserveProcMapper.selectDayTotal(stdDt);
		BigDecimal tgtCnt = AmtUtil.toDec(String.valueOf(total.get("CNT")));
		BigDecimal tgtAmt = AmtUtil.toDec(String.valueOf(total.get("AMT")));
		BigDecimal diffCnt = BigDecimal.valueOf(srcCnt).subtract(tgtCnt);
		BigDecimal diffAmt = srcAmt.subtract(tgtAmt);
		boolean matched = diffCnt.signum() == 0 && diffAmt.signum() == 0;

		RsReserveReconVO row = new RsReserveReconVO();
		row.setReconDt(stdDt);
		row.setReconSeq(String.valueOf(rsReserveProcMapper.selectNextReconSeq(stdDt)));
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
		rsReserveReconDAO.insertRsReserveRecon(row);
		return matched;
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return rsReserveProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<RsReserveVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", RsReserveFlow.openStates());
		return rsReserveProcMapper.selectOverdue(param);
	}

	@Override
	public List<RsReserveVO> retrieveForExport(String stdDt) throws Exception {
		return rsReserveProcMapper.selectForExport(stdDt);
	}
}
