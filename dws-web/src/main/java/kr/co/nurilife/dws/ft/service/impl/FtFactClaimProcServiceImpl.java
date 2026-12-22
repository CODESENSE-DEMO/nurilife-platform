package kr.co.nurilife.dws.ft.service.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.dws.ft.service.FtFactClaimFlow;
import kr.co.nurilife.dws.ft.service.FtFactClaimHistVO;
import kr.co.nurilife.dws.ft.service.FtFactClaimProcService;
import kr.co.nurilife.dws.ft.service.FtFactClaimReconVO;
import kr.co.nurilife.dws.ft.service.FtFactClaimVO;
import kr.co.nurilife.dws.ft.service.FtFactClaimValidator;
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
 * @Class Name : FtFactClaimProcServiceImpl.java
 * @Description : 보험금팩트 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.01     서준호         최초생성
 * @ 2022.08.24     강민호         CSR-2022-0165 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 정보계시스템 개발팀 (서준호)
 * @since 2017.01.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ftFactClaimProcService")
public class FtFactClaimProcServiceImpl extends EgovAbstractServiceImpl implements FtFactClaimProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(FtFactClaimProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 2;

	/** FtFactClaimProcMapper */
	@Resource(name = "ftFactClaimProcMapper")
	private FtFactClaimProcMapper ftFactClaimProcMapper;

	/** FtFactClaimHistMapper */
	@Resource(name = "ftFactClaimHistMapper")
	private FtFactClaimHistMapper ftFactClaimHistMapper;

	/** FtFactClaimReconMapper */
	@Resource(name = "ftFactClaimReconMapper")
	private FtFactClaimReconMapper ftFactClaimReconMapper;

	@Override
	public void extract(String factClaimNo, LoginVO user, String reasonCn) throws Exception {
		FtFactClaimVO vo = lock(factClaimNo);
		String aftStatCd = FtFactClaimFlow.RULE.next("extract", vo.getStatCd());
		FtFactClaimValidator.check(vo);
		changeStatus(vo, "extract", aftStatCd, user, reasonCn);
	}

	@Override
	public void cleanse(String factClaimNo, LoginVO user, String reasonCn) throws Exception {
		FtFactClaimVO vo = lock(factClaimNo);
		String aftStatCd = FtFactClaimFlow.RULE.next("cleanse", vo.getStatCd());
		changeStatus(vo, "cleanse", aftStatCd, user, reasonCn);
	}

	@Override
	public void load(String factClaimNo, LoginVO user, String reasonCn) throws Exception {
		FtFactClaimVO vo = lock(factClaimNo);
		String aftStatCd = FtFactClaimFlow.RULE.next("load", vo.getStatCd());
		changeStatus(vo, "load", aftStatCd, user, reasonCn);
	}

	@Override
	public void verify(String factClaimNo, LoginVO user, String reasonCn) throws Exception {
		FtFactClaimVO vo = lock(factClaimNo);
		String aftStatCd = FtFactClaimFlow.RULE.next("verify", vo.getStatCd());
		checkMonthOpen(vo);
		changeStatus(vo, "verify", aftStatCd, user, reasonCn);
	}

	@Override
	public void fail(String factClaimNo, LoginVO user, String reasonCn) throws Exception {
		FtFactClaimVO vo = lock(factClaimNo);
		String aftStatCd = FtFactClaimFlow.RULE.next("fail", vo.getStatCd());
		requireReason(reasonCn, "오류처리");
		changeStatus(vo, "fail", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private FtFactClaimVO lock(String factClaimNo) throws Exception {
		FtFactClaimVO vo = ftFactClaimProcMapper.selectForUpdate(factClaimNo);
		if (vo == null) {
			throw new BizRuleException("보험금팩트 정보가 없습니다. 번호: " + factClaimNo);
		}
		return vo;
	}

	private void changeStatus(FtFactClaimVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("factClaimNo", vo.getFactClaimNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (ftFactClaimProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "보험금팩트", vo.getFactClaimNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(FtFactClaimVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		FtFactClaimHistVO row = new FtFactClaimHistVO();
		row.setFactClaimNo(vo.getFactClaimNo());
		row.setHistSeq(String.valueOf(ftFactClaimProcMapper.selectNextHistSeq(vo.getFactClaimNo())));
		row.setClaimNm(vo.getClaimNm());
		row.setClaimAmt(vo.getClaimAmt());
		row.setChgTypeCd(FtFactClaimFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(FtFactClaimFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(FtFactClaimFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		ftFactClaimHistMapper.registFtFactClaimHist(row);
	}

	@Override
	public List<?> retrieveHistory(String factClaimNo) throws Exception {
		return ftFactClaimProcMapper.selectHistory(factClaimNo);
	}

	@Override
	public int summarizeDaily(String stdDt, String jobRunNo) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("stdDt", stdDt);
		param.put("befDt", DtUtil.addDays(stdDt, -1));
		param.put("monthStartDt", stdDt.substring(0, 6) + "01");
		param.put("jobRunNo", jobRunNo);
		ftFactClaimProcMapper.deleteDaySum(stdDt);
		return ftFactClaimProcMapper.insertDaySum(param);
	}

	/** 마감된 월의 건은 확정할 수 없다. */
	private void checkMonthOpen(FtFactClaimVO vo) throws Exception {
		String ym = vo.getBaseDt().substring(0, 6);
		if (ftFactClaimProcMapper.selectClosedCnt(ym) > 0) {
			throw new BizRuleException(ym + " 월은 이미 마감되었습니다.");
		}
	}

	@Override
	public int closeMonth(String closeYm, LoginVO user) throws Exception {
		if (!DtUtil.isYm(closeYm)) {
			throw new BizRuleException("마감년월이 올바르지 않습니다. " + closeYm);
		}
		if (ftFactClaimProcMapper.selectClosedCnt(closeYm) > 0) {
			throw new BizRuleException(closeYm + " 월은 이미 마감되었습니다.");
		}
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("closeYm", closeYm);
		param.put("befYm", DtUtil.addYm(closeYm, -1));
		param.put("userId", user.getUserId());
		param.put("closeDt", DtUtil.today());
		param.put("reopenCnt", ftFactClaimProcMapper.selectReopenCnt(closeYm));
		ftFactClaimProcMapper.deleteMonCls(closeYm);
		return ftFactClaimProcMapper.insertMonCls(param);
	}

	@Override
	public void reopenMonth(String closeYm, LoginVO user) throws Exception {
		if (ftFactClaimProcMapper.selectClosedCnt(DtUtil.addYm(closeYm, 1)) > 0) {
			throw new BizRuleException("다음 월이 마감되어 있어 " + closeYm + " 월을 풀 수 없습니다.");
		}
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("closeYm", closeYm);
		param.put("userId", user.getUserId());
		if (ftFactClaimProcMapper.updateMonClsReopen(param) == 0) {
			throw new BizRuleException(closeYm + " 월은 마감되지 않았습니다.");
		}
	}

	@Override
	public boolean reconcile(String stdDt, String srcSysCd, int srcCnt, BigDecimal srcAmt, LoginVO user) throws Exception {
		Map<String, Object> total = ftFactClaimProcMapper.selectDayTotal(stdDt);
		BigDecimal tgtCnt = AmtUtil.toDec(String.valueOf(total.get("CNT")));
		BigDecimal tgtAmt = AmtUtil.toDec(String.valueOf(total.get("AMT")));
		BigDecimal diffCnt = BigDecimal.valueOf(srcCnt).subtract(tgtCnt);
		BigDecimal diffAmt = srcAmt.subtract(tgtAmt);
		boolean matched = diffCnt.signum() == 0 && diffAmt.signum() == 0;

		FtFactClaimReconVO row = new FtFactClaimReconVO();
		row.setReconDt(stdDt);
		row.setReconSeq(String.valueOf(ftFactClaimProcMapper.selectNextReconSeq(stdDt)));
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
		ftFactClaimReconMapper.registFtFactClaimRecon(row);
		return matched;
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return ftFactClaimProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<FtFactClaimVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", FtFactClaimFlow.openStates());
		return ftFactClaimProcMapper.selectOverdue(param);
	}

	@Override
	public List<FtFactClaimVO> retrieveForExport(String stdDt) throws Exception {
		return ftFactClaimProcMapper.selectForExport(stdDt);
	}
}
