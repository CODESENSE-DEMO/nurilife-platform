package kr.co.nurilife.fis.iv.service.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.fis.iv.service.IvBondFlow;
import kr.co.nurilife.fis.iv.service.IvBondHistVO;
import kr.co.nurilife.fis.iv.service.IvBondProcService;
import kr.co.nurilife.fis.iv.service.IvBondReconVO;
import kr.co.nurilife.fis.iv.service.IvBondVO;
import kr.co.nurilife.fis.iv.service.IvBondValidator;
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
 * @Class Name : IvBondProcServiceImpl.java
 * @Description : 채권투자 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.20     박지영         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (박지영)
 * @since 2012.04.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ivBondProcService")
public class IvBondProcServiceImpl extends EgovAbstractServiceImpl implements IvBondProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(IvBondProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 30;

	/** IvBondProcMapper */
	@Resource(name = "ivBondProcMapper")
	private IvBondProcMapper ivBondProcMapper;

	/** IvBondHistDAO */
	@Resource(name = "ivBondHistDAO")
	private IvBondHistDAO ivBondHistDAO;

	/** IvBondReconDAO */
	@Resource(name = "ivBondReconDAO")
	private IvBondReconDAO ivBondReconDAO;

	@Override
	public void requestAprv(String bondNo, LoginVO user, String reasonCn) throws Exception {
		IvBondVO vo = lock(bondNo);
		String aftStatCd = IvBondFlow.RULE.next("requestAprv", vo.getStatCd());
		IvBondValidator.check(vo);
		changeStatus(vo, "requestAprv", aftStatCd, user, reasonCn);
	}

	@Override
	public void approve(String bondNo, LoginVO user, String reasonCn) throws Exception {
		IvBondVO vo = lock(bondNo);
		String aftStatCd = IvBondFlow.RULE.next("approve", vo.getStatCd());
		if (user.getUserId().equals(vo.getProcUserId())) {
			throw new BizRuleException("본인이 승인요청한 건은 직접 승인할 수 없습니다.");
		}
		changeStatus(vo, "approve", aftStatCd, user, reasonCn);
	}

	@Override
	public void reject(String bondNo, LoginVO user, String reasonCn) throws Exception {
		IvBondVO vo = lock(bondNo);
		String aftStatCd = IvBondFlow.RULE.next("reject", vo.getStatCd());
		requireReason(reasonCn, "반려");
		changeStatus(vo, "reject", aftStatCd, user, reasonCn);
	}

	@Override
	public void post(String bondNo, LoginVO user, String reasonCn) throws Exception {
		IvBondVO vo = lock(bondNo);
		String aftStatCd = IvBondFlow.RULE.next("post", vo.getStatCd());
		checkMonthOpen(vo);
		changeStatus(vo, "post", aftStatCd, user, reasonCn);
	}

	@Override
	public void cancel(String bondNo, LoginVO user, String reasonCn) throws Exception {
		IvBondVO vo = lock(bondNo);
		String aftStatCd = IvBondFlow.RULE.next("cancel", vo.getStatCd());
		requireReason(reasonCn, "취소");
		changeStatus(vo, "cancel", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private IvBondVO lock(String bondNo) throws Exception {
		IvBondVO vo = ivBondProcMapper.selectForUpdate(bondNo);
		if (vo == null) {
			throw new BizRuleException("채권투자 정보가 없습니다. 번호: " + bondNo);
		}
		return vo;
	}

	private void changeStatus(IvBondVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("bondNo", vo.getBondNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (ivBondProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "채권투자", vo.getBondNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(IvBondVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		IvBondHistVO row = new IvBondHistVO();
		row.setBondNo(vo.getBondNo());
		row.setHistSeq(String.valueOf(ivBondProcMapper.selectNextHistSeq(vo.getBondNo())));
		row.setBondNm(vo.getBondNm());
		row.setFaceAmt(vo.getFaceAmt());
		row.setChgTypeCd(IvBondFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(IvBondFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(IvBondFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		ivBondHistDAO.insertIvBondHist(row);
	}

	@Override
	public List<?> retrieveHistory(String bondNo) throws Exception {
		return ivBondProcMapper.selectHistory(bondNo);
	}

	@Override
	public int summarizeDaily(String stdDt, String jobRunNo) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("stdDt", stdDt);
		param.put("befDt", DtUtil.addDays(stdDt, -1));
		param.put("monthStartDt", stdDt.substring(0, 6) + "01");
		param.put("jobRunNo", jobRunNo);
		ivBondProcMapper.deleteDaySum(stdDt);
		return ivBondProcMapper.insertDaySum(param);
	}

	/** 마감된 월의 건은 확정할 수 없다. */
	private void checkMonthOpen(IvBondVO vo) throws Exception {
		String ym = vo.getIssueDt().substring(0, 6);
		if (ivBondProcMapper.selectClosedCnt(ym) > 0) {
			throw new BizRuleException(ym + " 월은 이미 마감되었습니다.");
		}
	}

	@Override
	public int closeMonth(String closeYm, LoginVO user) throws Exception {
		if (!DtUtil.isYm(closeYm)) {
			throw new BizRuleException("마감년월이 올바르지 않습니다. " + closeYm);
		}
		if (ivBondProcMapper.selectClosedCnt(closeYm) > 0) {
			throw new BizRuleException(closeYm + " 월은 이미 마감되었습니다.");
		}
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("closeYm", closeYm);
		param.put("befYm", DtUtil.addYm(closeYm, -1));
		param.put("userId", user.getUserId());
		param.put("closeDt", DtUtil.today());
		param.put("reopenCnt", ivBondProcMapper.selectReopenCnt(closeYm));
		ivBondProcMapper.deleteMonCls(closeYm);
		return ivBondProcMapper.insertMonCls(param);
	}

	@Override
	public void reopenMonth(String closeYm, LoginVO user) throws Exception {
		if (ivBondProcMapper.selectClosedCnt(DtUtil.addYm(closeYm, 1)) > 0) {
			throw new BizRuleException("다음 월이 마감되어 있어 " + closeYm + " 월을 풀 수 없습니다.");
		}
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("closeYm", closeYm);
		param.put("userId", user.getUserId());
		if (ivBondProcMapper.updateMonClsReopen(param) == 0) {
			throw new BizRuleException(closeYm + " 월은 마감되지 않았습니다.");
		}
	}

	@Override
	public boolean reconcile(String stdDt, String srcSysCd, int srcCnt, BigDecimal srcAmt, LoginVO user) throws Exception {
		Map<String, Object> total = ivBondProcMapper.selectDayTotal(stdDt);
		BigDecimal tgtCnt = AmtUtil.toDec(String.valueOf(total.get("CNT")));
		BigDecimal tgtAmt = AmtUtil.toDec(String.valueOf(total.get("AMT")));
		BigDecimal diffCnt = BigDecimal.valueOf(srcCnt).subtract(tgtCnt);
		BigDecimal diffAmt = srcAmt.subtract(tgtAmt);
		boolean matched = diffCnt.signum() == 0 && diffAmt.signum() == 0;

		IvBondReconVO row = new IvBondReconVO();
		row.setReconDt(stdDt);
		row.setReconSeq(String.valueOf(ivBondProcMapper.selectNextReconSeq(stdDt)));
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
		ivBondReconDAO.insertIvBondRecon(row);
		return matched;
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return ivBondProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<IvBondVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", IvBondFlow.openStates());
		return ivBondProcMapper.selectOverdue(param);
	}

	@Override
	public List<IvBondVO> retrieveForExport(String stdDt) throws Exception {
		return ivBondProcMapper.selectForExport(stdDt);
	}
}
