package kr.co.nurilife.dws.ft.service.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.dws.ft.service.FtFactPremiumFlow;
import kr.co.nurilife.dws.ft.service.FtFactPremiumHistVO;
import kr.co.nurilife.dws.ft.service.FtFactPremiumProcService;
import kr.co.nurilife.dws.ft.service.FtFactPremiumReconVO;
import kr.co.nurilife.dws.ft.service.FtFactPremiumVO;
import kr.co.nurilife.dws.ft.service.FtFactPremiumValidator;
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
 * @Class Name : FtFactPremiumProcServiceImpl.java
 * @Description : 수입보험료팩트 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.22     서준호         최초생성
 * @ 2020.07.15     오지은         CSR-2020-0103 페이징 오류 수정
 * @ 2024.09.07     최동욱         CSR-2024-0608 예외처리 보완
 *
 * @author 누리생명 정보계시스템 개발팀 (서준호)
 * @since 2017.01.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ftFactPremiumProcService")
public class FtFactPremiumProcServiceImpl extends EgovAbstractServiceImpl implements FtFactPremiumProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(FtFactPremiumProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 2;

	/** FtFactPremiumProcMapper */
	@Resource(name = "ftFactPremiumProcMapper")
	private FtFactPremiumProcMapper ftFactPremiumProcMapper;

	/** FtFactPremiumHistMapper */
	@Resource(name = "ftFactPremiumHistMapper")
	private FtFactPremiumHistMapper ftFactPremiumHistMapper;

	/** FtFactPremiumReconMapper */
	@Resource(name = "ftFactPremiumReconMapper")
	private FtFactPremiumReconMapper ftFactPremiumReconMapper;

	@Override
	public void extract(String factPremNo, LoginVO user, String reasonCn) throws Exception {
		FtFactPremiumVO vo = lock(factPremNo);
		String aftStatCd = FtFactPremiumFlow.RULE.next("extract", vo.getStatCd());
		FtFactPremiumValidator.check(vo);
		changeStatus(vo, "extract", aftStatCd, user, reasonCn);
	}

	@Override
	public void cleanse(String factPremNo, LoginVO user, String reasonCn) throws Exception {
		FtFactPremiumVO vo = lock(factPremNo);
		String aftStatCd = FtFactPremiumFlow.RULE.next("cleanse", vo.getStatCd());
		changeStatus(vo, "cleanse", aftStatCd, user, reasonCn);
	}

	@Override
	public void load(String factPremNo, LoginVO user, String reasonCn) throws Exception {
		FtFactPremiumVO vo = lock(factPremNo);
		String aftStatCd = FtFactPremiumFlow.RULE.next("load", vo.getStatCd());
		changeStatus(vo, "load", aftStatCd, user, reasonCn);
	}

	@Override
	public void verify(String factPremNo, LoginVO user, String reasonCn) throws Exception {
		FtFactPremiumVO vo = lock(factPremNo);
		String aftStatCd = FtFactPremiumFlow.RULE.next("verify", vo.getStatCd());
		checkMonthOpen(vo);
		changeStatus(vo, "verify", aftStatCd, user, reasonCn);
	}

	@Override
	public void fail(String factPremNo, LoginVO user, String reasonCn) throws Exception {
		FtFactPremiumVO vo = lock(factPremNo);
		String aftStatCd = FtFactPremiumFlow.RULE.next("fail", vo.getStatCd());
		requireReason(reasonCn, "오류처리");
		changeStatus(vo, "fail", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private FtFactPremiumVO lock(String factPremNo) throws Exception {
		FtFactPremiumVO vo = ftFactPremiumProcMapper.selectForUpdate(factPremNo);
		if (vo == null) {
			throw new BizRuleException("수입보험료팩트 정보가 없습니다. 번호: " + factPremNo);
		}
		return vo;
	}

	private void changeStatus(FtFactPremiumVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("factPremNo", vo.getFactPremNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (ftFactPremiumProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "수입보험료팩트", vo.getFactPremNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(FtFactPremiumVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		FtFactPremiumHistVO row = new FtFactPremiumHistVO();
		row.setFactPremNo(vo.getFactPremNo());
		row.setHistSeq(String.valueOf(ftFactPremiumProcMapper.selectNextHistSeq(vo.getFactPremNo())));
		row.setPremNm(vo.getPremNm());
		row.setFirstPremAmt(vo.getFirstPremAmt());
		row.setChgTypeCd(FtFactPremiumFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(FtFactPremiumFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(FtFactPremiumFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		ftFactPremiumHistMapper.registFtFactPremiumHist(row);
	}

	@Override
	public List<?> retrieveHistory(String factPremNo) throws Exception {
		return ftFactPremiumProcMapper.selectHistory(factPremNo);
	}

	@Override
	public int summarizeDaily(String stdDt, String jobRunNo) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("stdDt", stdDt);
		param.put("befDt", DtUtil.addDays(stdDt, -1));
		param.put("monthStartDt", stdDt.substring(0, 6) + "01");
		param.put("jobRunNo", jobRunNo);
		ftFactPremiumProcMapper.deleteDaySum(stdDt);
		return ftFactPremiumProcMapper.insertDaySum(param);
	}

	/** 마감된 월의 건은 확정할 수 없다. */
	private void checkMonthOpen(FtFactPremiumVO vo) throws Exception {
		String ym = vo.getBaseDt().substring(0, 6);
		if (ftFactPremiumProcMapper.selectClosedCnt(ym) > 0) {
			throw new BizRuleException(ym + " 월은 이미 마감되었습니다.");
		}
	}

	@Override
	public int closeMonth(String closeYm, LoginVO user) throws Exception {
		if (!DtUtil.isYm(closeYm)) {
			throw new BizRuleException("마감년월이 올바르지 않습니다. " + closeYm);
		}
		if (ftFactPremiumProcMapper.selectClosedCnt(closeYm) > 0) {
			throw new BizRuleException(closeYm + " 월은 이미 마감되었습니다.");
		}
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("closeYm", closeYm);
		param.put("befYm", DtUtil.addYm(closeYm, -1));
		param.put("userId", user.getUserId());
		param.put("closeDt", DtUtil.today());
		param.put("reopenCnt", ftFactPremiumProcMapper.selectReopenCnt(closeYm));
		ftFactPremiumProcMapper.deleteMonCls(closeYm);
		return ftFactPremiumProcMapper.insertMonCls(param);
	}

	@Override
	public void reopenMonth(String closeYm, LoginVO user) throws Exception {
		if (ftFactPremiumProcMapper.selectClosedCnt(DtUtil.addYm(closeYm, 1)) > 0) {
			throw new BizRuleException("다음 월이 마감되어 있어 " + closeYm + " 월을 풀 수 없습니다.");
		}
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("closeYm", closeYm);
		param.put("userId", user.getUserId());
		if (ftFactPremiumProcMapper.updateMonClsReopen(param) == 0) {
			throw new BizRuleException(closeYm + " 월은 마감되지 않았습니다.");
		}
	}

	@Override
	public boolean reconcile(String stdDt, String srcSysCd, int srcCnt, BigDecimal srcAmt, LoginVO user) throws Exception {
		Map<String, Object> total = ftFactPremiumProcMapper.selectDayTotal(stdDt);
		BigDecimal tgtCnt = AmtUtil.toDec(String.valueOf(total.get("CNT")));
		BigDecimal tgtAmt = AmtUtil.toDec(String.valueOf(total.get("AMT")));
		BigDecimal diffCnt = BigDecimal.valueOf(srcCnt).subtract(tgtCnt);
		BigDecimal diffAmt = srcAmt.subtract(tgtAmt);
		boolean matched = diffCnt.signum() == 0 && diffAmt.signum() == 0;

		FtFactPremiumReconVO row = new FtFactPremiumReconVO();
		row.setReconDt(stdDt);
		row.setReconSeq(String.valueOf(ftFactPremiumProcMapper.selectNextReconSeq(stdDt)));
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
		ftFactPremiumReconMapper.registFtFactPremiumRecon(row);
		return matched;
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return ftFactPremiumProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<FtFactPremiumVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", FtFactPremiumFlow.openStates());
		return ftFactPremiumProcMapper.selectOverdue(param);
	}

	@Override
	public List<FtFactPremiumVO> retrieveForExport(String stdDt) throws Exception {
		return ftFactPremiumProcMapper.selectForExport(stdDt);
	}
}
