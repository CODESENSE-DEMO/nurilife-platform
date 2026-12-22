package kr.co.nurilife.dws.ft.service.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.dws.ft.service.FtFactContractFlow;
import kr.co.nurilife.dws.ft.service.FtFactContractHistVO;
import kr.co.nurilife.dws.ft.service.FtFactContractProcService;
import kr.co.nurilife.dws.ft.service.FtFactContractReconVO;
import kr.co.nurilife.dws.ft.service.FtFactContractVO;
import kr.co.nurilife.dws.ft.service.FtFactContractValidator;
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
 * @Class Name : FtFactContractProcServiceImpl.java
 * @Description : 계약팩트 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.26     이정민         최초생성
 * @ 2022.07.16     서준호         CSR-2022-0383 조회조건 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (이정민)
 * @since 2017.01.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ftFactContractProcService")
public class FtFactContractProcServiceImpl extends EgovAbstractServiceImpl implements FtFactContractProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(FtFactContractProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 2;

	/** FtFactContractProcMapper */
	@Resource(name = "ftFactContractProcMapper")
	private FtFactContractProcMapper ftFactContractProcMapper;

	/** FtFactContractHistMapper */
	@Resource(name = "ftFactContractHistMapper")
	private FtFactContractHistMapper ftFactContractHistMapper;

	/** FtFactContractReconMapper */
	@Resource(name = "ftFactContractReconMapper")
	private FtFactContractReconMapper ftFactContractReconMapper;

	@Override
	public void extract(String factContNo, LoginVO user, String reasonCn) throws Exception {
		FtFactContractVO vo = lock(factContNo);
		String aftStatCd = FtFactContractFlow.RULE.next("extract", vo.getStatCd());
		FtFactContractValidator.check(vo);
		changeStatus(vo, "extract", aftStatCd, user, reasonCn);
	}

	@Override
	public void cleanse(String factContNo, LoginVO user, String reasonCn) throws Exception {
		FtFactContractVO vo = lock(factContNo);
		String aftStatCd = FtFactContractFlow.RULE.next("cleanse", vo.getStatCd());
		changeStatus(vo, "cleanse", aftStatCd, user, reasonCn);
	}

	@Override
	public void load(String factContNo, LoginVO user, String reasonCn) throws Exception {
		FtFactContractVO vo = lock(factContNo);
		String aftStatCd = FtFactContractFlow.RULE.next("load", vo.getStatCd());
		changeStatus(vo, "load", aftStatCd, user, reasonCn);
	}

	@Override
	public void verify(String factContNo, LoginVO user, String reasonCn) throws Exception {
		FtFactContractVO vo = lock(factContNo);
		String aftStatCd = FtFactContractFlow.RULE.next("verify", vo.getStatCd());
		checkMonthOpen(vo);
		changeStatus(vo, "verify", aftStatCd, user, reasonCn);
	}

	@Override
	public void fail(String factContNo, LoginVO user, String reasonCn) throws Exception {
		FtFactContractVO vo = lock(factContNo);
		String aftStatCd = FtFactContractFlow.RULE.next("fail", vo.getStatCd());
		requireReason(reasonCn, "오류처리");
		changeStatus(vo, "fail", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private FtFactContractVO lock(String factContNo) throws Exception {
		FtFactContractVO vo = ftFactContractProcMapper.selectForUpdate(factContNo);
		if (vo == null) {
			throw new BizRuleException("계약팩트 정보가 없습니다. 번호: " + factContNo);
		}
		return vo;
	}

	private void changeStatus(FtFactContractVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("factContNo", vo.getFactContNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (ftFactContractProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "계약팩트", vo.getFactContNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(FtFactContractVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		FtFactContractHistVO row = new FtFactContractHistVO();
		row.setFactContNo(vo.getFactContNo());
		row.setHistSeq(String.valueOf(ftFactContractProcMapper.selectNextHistSeq(vo.getFactContNo())));
		row.setContNm(vo.getContNm());
		row.setPremAmt(vo.getPremAmt());
		row.setChgTypeCd(FtFactContractFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(FtFactContractFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(FtFactContractFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		ftFactContractHistMapper.registFtFactContractHist(row);
	}

	@Override
	public List<?> retrieveHistory(String factContNo) throws Exception {
		return ftFactContractProcMapper.selectHistory(factContNo);
	}

	@Override
	public int summarizeDaily(String stdDt, String jobRunNo) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("stdDt", stdDt);
		param.put("befDt", DtUtil.addDays(stdDt, -1));
		param.put("monthStartDt", stdDt.substring(0, 6) + "01");
		param.put("jobRunNo", jobRunNo);
		ftFactContractProcMapper.deleteDaySum(stdDt);
		return ftFactContractProcMapper.insertDaySum(param);
	}

	/** 마감된 월의 건은 확정할 수 없다. */
	private void checkMonthOpen(FtFactContractVO vo) throws Exception {
		String ym = vo.getBaseDt().substring(0, 6);
		if (ftFactContractProcMapper.selectClosedCnt(ym) > 0) {
			throw new BizRuleException(ym + " 월은 이미 마감되었습니다.");
		}
	}

	@Override
	public int closeMonth(String closeYm, LoginVO user) throws Exception {
		if (!DtUtil.isYm(closeYm)) {
			throw new BizRuleException("마감년월이 올바르지 않습니다. " + closeYm);
		}
		if (ftFactContractProcMapper.selectClosedCnt(closeYm) > 0) {
			throw new BizRuleException(closeYm + " 월은 이미 마감되었습니다.");
		}
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("closeYm", closeYm);
		param.put("befYm", DtUtil.addYm(closeYm, -1));
		param.put("userId", user.getUserId());
		param.put("closeDt", DtUtil.today());
		param.put("reopenCnt", ftFactContractProcMapper.selectReopenCnt(closeYm));
		ftFactContractProcMapper.deleteMonCls(closeYm);
		return ftFactContractProcMapper.insertMonCls(param);
	}

	@Override
	public void reopenMonth(String closeYm, LoginVO user) throws Exception {
		if (ftFactContractProcMapper.selectClosedCnt(DtUtil.addYm(closeYm, 1)) > 0) {
			throw new BizRuleException("다음 월이 마감되어 있어 " + closeYm + " 월을 풀 수 없습니다.");
		}
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("closeYm", closeYm);
		param.put("userId", user.getUserId());
		if (ftFactContractProcMapper.updateMonClsReopen(param) == 0) {
			throw new BizRuleException(closeYm + " 월은 마감되지 않았습니다.");
		}
	}

	@Override
	public boolean reconcile(String stdDt, String srcSysCd, int srcCnt, BigDecimal srcAmt, LoginVO user) throws Exception {
		Map<String, Object> total = ftFactContractProcMapper.selectDayTotal(stdDt);
		BigDecimal tgtCnt = AmtUtil.toDec(String.valueOf(total.get("CNT")));
		BigDecimal tgtAmt = AmtUtil.toDec(String.valueOf(total.get("AMT")));
		BigDecimal diffCnt = BigDecimal.valueOf(srcCnt).subtract(tgtCnt);
		BigDecimal diffAmt = srcAmt.subtract(tgtAmt);
		boolean matched = diffCnt.signum() == 0 && diffAmt.signum() == 0;

		FtFactContractReconVO row = new FtFactContractReconVO();
		row.setReconDt(stdDt);
		row.setReconSeq(String.valueOf(ftFactContractProcMapper.selectNextReconSeq(stdDt)));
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
		ftFactContractReconMapper.registFtFactContractRecon(row);
		return matched;
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return ftFactContractProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<FtFactContractVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", FtFactContractFlow.openStates());
		return ftFactContractProcMapper.selectOverdue(param);
	}

	@Override
	public List<FtFactContractVO> retrieveForExport(String stdDt) throws Exception {
		return ftFactContractProcMapper.selectForExport(stdDt);
	}
}
