package kr.co.nurilife.fis.iv.service.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.fis.iv.service.IvFundFlow;
import kr.co.nurilife.fis.iv.service.IvFundHistVO;
import kr.co.nurilife.fis.iv.service.IvFundProcService;
import kr.co.nurilife.fis.iv.service.IvFundReconVO;
import kr.co.nurilife.fis.iv.service.IvFundVO;
import kr.co.nurilife.fis.iv.service.IvFundValidator;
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
 * @Class Name : IvFundProcServiceImpl.java
 * @Description : 수익증권 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.07     황보람         최초생성
 * @ 2013.12.15     박지영         CSR-2013-0653 성능 개선(인덱스 힌트 추가)
 * @ 2023.11.27     최동욱         CSR-2023-0817 상품 개정 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (황보람)
 * @since 2012.04.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ivFundProcService")
public class IvFundProcServiceImpl extends EgovAbstractServiceImpl implements IvFundProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(IvFundProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 30;

	/** IvFundProcMapper */
	@Resource(name = "ivFundProcMapper")
	private IvFundProcMapper ivFundProcMapper;

	/** IvFundHistDAO */
	@Resource(name = "ivFundHistDAO")
	private IvFundHistDAO ivFundHistDAO;

	/** IvFundReconDAO */
	@Resource(name = "ivFundReconDAO")
	private IvFundReconDAO ivFundReconDAO;

	@Override
	public void requestAprv(String fundNo, LoginVO user, String reasonCn) throws Exception {
		IvFundVO vo = lock(fundNo);
		String aftStatCd = IvFundFlow.RULE.next("requestAprv", vo.getStatCd());
		IvFundValidator.check(vo);
		changeStatus(vo, "requestAprv", aftStatCd, user, reasonCn);
	}

	@Override
	public void approve(String fundNo, LoginVO user, String reasonCn) throws Exception {
		IvFundVO vo = lock(fundNo);
		String aftStatCd = IvFundFlow.RULE.next("approve", vo.getStatCd());
		if (user.getUserId().equals(vo.getProcUserId())) {
			throw new BizRuleException("본인이 승인요청한 건은 직접 승인할 수 없습니다.");
		}
		changeStatus(vo, "approve", aftStatCd, user, reasonCn);
	}

	@Override
	public void reject(String fundNo, LoginVO user, String reasonCn) throws Exception {
		IvFundVO vo = lock(fundNo);
		String aftStatCd = IvFundFlow.RULE.next("reject", vo.getStatCd());
		requireReason(reasonCn, "반려");
		changeStatus(vo, "reject", aftStatCd, user, reasonCn);
	}

	@Override
	public void post(String fundNo, LoginVO user, String reasonCn) throws Exception {
		IvFundVO vo = lock(fundNo);
		String aftStatCd = IvFundFlow.RULE.next("post", vo.getStatCd());
		checkMonthOpen(vo);
		changeStatus(vo, "post", aftStatCd, user, reasonCn);
	}

	@Override
	public void cancel(String fundNo, LoginVO user, String reasonCn) throws Exception {
		IvFundVO vo = lock(fundNo);
		String aftStatCd = IvFundFlow.RULE.next("cancel", vo.getStatCd());
		requireReason(reasonCn, "취소");
		changeStatus(vo, "cancel", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private IvFundVO lock(String fundNo) throws Exception {
		IvFundVO vo = ivFundProcMapper.selectForUpdate(fundNo);
		if (vo == null) {
			throw new BizRuleException("수익증권 정보가 없습니다. 번호: " + fundNo);
		}
		return vo;
	}

	private void changeStatus(IvFundVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("fundNo", vo.getFundNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (ivFundProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "수익증권", vo.getFundNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(IvFundVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		IvFundHistVO row = new IvFundHistVO();
		row.setFundNo(vo.getFundNo());
		row.setHistSeq(String.valueOf(ivFundProcMapper.selectNextHistSeq(vo.getFundNo())));
		row.setFundNm(vo.getFundNm());
		row.setBuyAmt(vo.getBuyAmt());
		row.setChgTypeCd(IvFundFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(IvFundFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(IvFundFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		ivFundHistDAO.insertIvFundHist(row);
	}

	@Override
	public List<?> retrieveHistory(String fundNo) throws Exception {
		return ivFundProcMapper.selectHistory(fundNo);
	}

	@Override
	public int summarizeDaily(String stdDt, String jobRunNo) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("stdDt", stdDt);
		param.put("befDt", DtUtil.addDays(stdDt, -1));
		param.put("monthStartDt", stdDt.substring(0, 6) + "01");
		param.put("jobRunNo", jobRunNo);
		ivFundProcMapper.deleteDaySum(stdDt);
		return ivFundProcMapper.insertDaySum(param);
	}

	/** 마감된 월의 건은 확정할 수 없다. */
	private void checkMonthOpen(IvFundVO vo) throws Exception {
		String ym = vo.getBuyDt().substring(0, 6);
		if (ivFundProcMapper.selectClosedCnt(ym) > 0) {
			throw new BizRuleException(ym + " 월은 이미 마감되었습니다.");
		}
	}

	@Override
	public int closeMonth(String closeYm, LoginVO user) throws Exception {
		if (!DtUtil.isYm(closeYm)) {
			throw new BizRuleException("마감년월이 올바르지 않습니다. " + closeYm);
		}
		if (ivFundProcMapper.selectClosedCnt(closeYm) > 0) {
			throw new BizRuleException(closeYm + " 월은 이미 마감되었습니다.");
		}
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("closeYm", closeYm);
		param.put("befYm", DtUtil.addYm(closeYm, -1));
		param.put("userId", user.getUserId());
		param.put("closeDt", DtUtil.today());
		param.put("reopenCnt", ivFundProcMapper.selectReopenCnt(closeYm));
		ivFundProcMapper.deleteMonCls(closeYm);
		return ivFundProcMapper.insertMonCls(param);
	}

	@Override
	public void reopenMonth(String closeYm, LoginVO user) throws Exception {
		if (ivFundProcMapper.selectClosedCnt(DtUtil.addYm(closeYm, 1)) > 0) {
			throw new BizRuleException("다음 월이 마감되어 있어 " + closeYm + " 월을 풀 수 없습니다.");
		}
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("closeYm", closeYm);
		param.put("userId", user.getUserId());
		if (ivFundProcMapper.updateMonClsReopen(param) == 0) {
			throw new BizRuleException(closeYm + " 월은 마감되지 않았습니다.");
		}
	}

	@Override
	public boolean reconcile(String stdDt, String srcSysCd, int srcCnt, BigDecimal srcAmt, LoginVO user) throws Exception {
		Map<String, Object> total = ivFundProcMapper.selectDayTotal(stdDt);
		BigDecimal tgtCnt = AmtUtil.toDec(String.valueOf(total.get("CNT")));
		BigDecimal tgtAmt = AmtUtil.toDec(String.valueOf(total.get("AMT")));
		BigDecimal diffCnt = BigDecimal.valueOf(srcCnt).subtract(tgtCnt);
		BigDecimal diffAmt = srcAmt.subtract(tgtAmt);
		boolean matched = diffCnt.signum() == 0 && diffAmt.signum() == 0;

		IvFundReconVO row = new IvFundReconVO();
		row.setReconDt(stdDt);
		row.setReconSeq(String.valueOf(ivFundProcMapper.selectNextReconSeq(stdDt)));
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
		ivFundReconDAO.insertIvFundRecon(row);
		return matched;
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return ivFundProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<IvFundVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", IvFundFlow.openStates());
		return ivFundProcMapper.selectOverdue(param);
	}

	@Override
	public List<IvFundVO> retrieveForExport(String stdDt) throws Exception {
		return ivFundProcMapper.selectForExport(stdDt);
	}
}
