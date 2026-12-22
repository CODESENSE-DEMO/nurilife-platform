package kr.co.nurilife.dws.kp.service.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.dws.kp.service.KpPersistencyFlow;
import kr.co.nurilife.dws.kp.service.KpPersistencyHistVO;
import kr.co.nurilife.dws.kp.service.KpPersistencyProcService;
import kr.co.nurilife.dws.kp.service.KpPersistencyReconVO;
import kr.co.nurilife.dws.kp.service.KpPersistencyVO;
import kr.co.nurilife.dws.kp.service.KpPersistencyValidator;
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
 * @Class Name : KpPersistencyProcServiceImpl.java
 * @Description : 유지율지표 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.10     오지은         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (오지은)
 * @since 2017.01.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("kpPersistencyProcService")
public class KpPersistencyProcServiceImpl extends EgovAbstractServiceImpl implements KpPersistencyProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(KpPersistencyProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 2;

	/** KpPersistencyProcMapper */
	@Resource(name = "kpPersistencyProcMapper")
	private KpPersistencyProcMapper kpPersistencyProcMapper;

	/** KpPersistencyHistMapper */
	@Resource(name = "kpPersistencyHistMapper")
	private KpPersistencyHistMapper kpPersistencyHistMapper;

	/** KpPersistencyReconMapper */
	@Resource(name = "kpPersistencyReconMapper")
	private KpPersistencyReconMapper kpPersistencyReconMapper;

	@Override
	public void extract(String persistNo, LoginVO user, String reasonCn) throws Exception {
		KpPersistencyVO vo = lock(persistNo);
		String aftStatCd = KpPersistencyFlow.RULE.next("extract", vo.getStatCd());
		KpPersistencyValidator.check(vo);
		changeStatus(vo, "extract", aftStatCd, user, reasonCn);
	}

	@Override
	public void cleanse(String persistNo, LoginVO user, String reasonCn) throws Exception {
		KpPersistencyVO vo = lock(persistNo);
		String aftStatCd = KpPersistencyFlow.RULE.next("cleanse", vo.getStatCd());
		changeStatus(vo, "cleanse", aftStatCd, user, reasonCn);
	}

	@Override
	public void load(String persistNo, LoginVO user, String reasonCn) throws Exception {
		KpPersistencyVO vo = lock(persistNo);
		String aftStatCd = KpPersistencyFlow.RULE.next("load", vo.getStatCd());
		changeStatus(vo, "load", aftStatCd, user, reasonCn);
	}

	@Override
	public void verify(String persistNo, LoginVO user, String reasonCn) throws Exception {
		KpPersistencyVO vo = lock(persistNo);
		String aftStatCd = KpPersistencyFlow.RULE.next("verify", vo.getStatCd());
		checkMonthOpen(vo);
		changeStatus(vo, "verify", aftStatCd, user, reasonCn);
	}

	@Override
	public void fail(String persistNo, LoginVO user, String reasonCn) throws Exception {
		KpPersistencyVO vo = lock(persistNo);
		String aftStatCd = KpPersistencyFlow.RULE.next("fail", vo.getStatCd());
		requireReason(reasonCn, "오류처리");
		changeStatus(vo, "fail", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private KpPersistencyVO lock(String persistNo) throws Exception {
		KpPersistencyVO vo = kpPersistencyProcMapper.selectForUpdate(persistNo);
		if (vo == null) {
			throw new BizRuleException("유지율지표 정보가 없습니다. 번호: " + persistNo);
		}
		return vo;
	}

	private void changeStatus(KpPersistencyVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("persistNo", vo.getPersistNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (kpPersistencyProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "유지율지표", vo.getPersistNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(KpPersistencyVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		KpPersistencyHistVO row = new KpPersistencyHistVO();
		row.setPersistNo(vo.getPersistNo());
		row.setHistSeq(String.valueOf(kpPersistencyProcMapper.selectNextHistSeq(vo.getPersistNo())));
		row.setPersistNm(vo.getPersistNm());
		row.setStartAmt(vo.getStartAmt());
		row.setChgTypeCd(KpPersistencyFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(KpPersistencyFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(KpPersistencyFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		kpPersistencyHistMapper.registKpPersistencyHist(row);
	}

	@Override
	public List<?> retrieveHistory(String persistNo) throws Exception {
		return kpPersistencyProcMapper.selectHistory(persistNo);
	}

	@Override
	public int summarizeDaily(String stdDt, String jobRunNo) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("stdDt", stdDt);
		param.put("befDt", DtUtil.addDays(stdDt, -1));
		param.put("monthStartDt", stdDt.substring(0, 6) + "01");
		param.put("jobRunNo", jobRunNo);
		kpPersistencyProcMapper.deleteDaySum(stdDt);
		return kpPersistencyProcMapper.insertDaySum(param);
	}

	/** 마감된 월의 건은 확정할 수 없다. */
	private void checkMonthOpen(KpPersistencyVO vo) throws Exception {
		String ym = vo.getBaseDt().substring(0, 6);
		if (kpPersistencyProcMapper.selectClosedCnt(ym) > 0) {
			throw new BizRuleException(ym + " 월은 이미 마감되었습니다.");
		}
	}

	@Override
	public int closeMonth(String closeYm, LoginVO user) throws Exception {
		if (!DtUtil.isYm(closeYm)) {
			throw new BizRuleException("마감년월이 올바르지 않습니다. " + closeYm);
		}
		if (kpPersistencyProcMapper.selectClosedCnt(closeYm) > 0) {
			throw new BizRuleException(closeYm + " 월은 이미 마감되었습니다.");
		}
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("closeYm", closeYm);
		param.put("befYm", DtUtil.addYm(closeYm, -1));
		param.put("userId", user.getUserId());
		param.put("closeDt", DtUtil.today());
		param.put("reopenCnt", kpPersistencyProcMapper.selectReopenCnt(closeYm));
		kpPersistencyProcMapper.deleteMonCls(closeYm);
		return kpPersistencyProcMapper.insertMonCls(param);
	}

	@Override
	public void reopenMonth(String closeYm, LoginVO user) throws Exception {
		if (kpPersistencyProcMapper.selectClosedCnt(DtUtil.addYm(closeYm, 1)) > 0) {
			throw new BizRuleException("다음 월이 마감되어 있어 " + closeYm + " 월을 풀 수 없습니다.");
		}
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("closeYm", closeYm);
		param.put("userId", user.getUserId());
		if (kpPersistencyProcMapper.updateMonClsReopen(param) == 0) {
			throw new BizRuleException(closeYm + " 월은 마감되지 않았습니다.");
		}
	}

	@Override
	public boolean reconcile(String stdDt, String srcSysCd, int srcCnt, BigDecimal srcAmt, LoginVO user) throws Exception {
		Map<String, Object> total = kpPersistencyProcMapper.selectDayTotal(stdDt);
		BigDecimal tgtCnt = AmtUtil.toDec(String.valueOf(total.get("CNT")));
		BigDecimal tgtAmt = AmtUtil.toDec(String.valueOf(total.get("AMT")));
		BigDecimal diffCnt = BigDecimal.valueOf(srcCnt).subtract(tgtCnt);
		BigDecimal diffAmt = srcAmt.subtract(tgtAmt);
		boolean matched = diffCnt.signum() == 0 && diffAmt.signum() == 0;

		KpPersistencyReconVO row = new KpPersistencyReconVO();
		row.setReconDt(stdDt);
		row.setReconSeq(String.valueOf(kpPersistencyProcMapper.selectNextReconSeq(stdDt)));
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
		kpPersistencyReconMapper.registKpPersistencyRecon(row);
		return matched;
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return kpPersistencyProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<KpPersistencyVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", KpPersistencyFlow.openStates());
		return kpPersistencyProcMapper.selectOverdue(param);
	}

	@Override
	public List<KpPersistencyVO> retrieveForExport(String stdDt) throws Exception {
		return kpPersistencyProcMapper.selectForExport(stdDt);
	}
}
