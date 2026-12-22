package kr.co.nurilife.dws.dm.service.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.dws.dm.service.DmDimCustomerCrctVO;
import kr.co.nurilife.dws.dm.service.DmDimCustomerFlow;
import kr.co.nurilife.dws.dm.service.DmDimCustomerHistVO;
import kr.co.nurilife.dws.dm.service.DmDimCustomerProcService;
import kr.co.nurilife.dws.dm.service.DmDimCustomerReconVO;
import kr.co.nurilife.dws.dm.service.DmDimCustomerVO;
import kr.co.nurilife.dws.dm.service.DmDimCustomerValidator;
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
 * @Class Name : DmDimCustomerProcServiceImpl.java
 * @Description : 고객차원 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.23     한승우         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (한승우)
 * @since 2017.01.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("dmDimCustomerProcService")
public class DmDimCustomerProcServiceImpl extends EgovAbstractServiceImpl implements DmDimCustomerProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(DmDimCustomerProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 2;

	/** DmDimCustomerProcMapper */
	@Resource(name = "dmDimCustomerProcMapper")
	private DmDimCustomerProcMapper dmDimCustomerProcMapper;

	/** DmDimCustomerHistMapper */
	@Resource(name = "dmDimCustomerHistMapper")
	private DmDimCustomerHistMapper dmDimCustomerHistMapper;

	/** DmDimCustomerCrctMapper */
	@Resource(name = "dmDimCustomerCrctMapper")
	private DmDimCustomerCrctMapper dmDimCustomerCrctMapper;

	/** DmDimCustomerReconMapper */
	@Resource(name = "dmDimCustomerReconMapper")
	private DmDimCustomerReconMapper dmDimCustomerReconMapper;

	@Override
	public void extract(String custKey, LoginVO user, String reasonCn) throws Exception {
		DmDimCustomerVO vo = lock(custKey);
		String aftStatCd = DmDimCustomerFlow.RULE.next("extract", vo.getStatCd());
		DmDimCustomerValidator.check(vo);
		changeStatus(vo, "extract", aftStatCd, user, reasonCn);
	}

	@Override
	public void cleanse(String custKey, LoginVO user, String reasonCn) throws Exception {
		DmDimCustomerVO vo = lock(custKey);
		String aftStatCd = DmDimCustomerFlow.RULE.next("cleanse", vo.getStatCd());
		changeStatus(vo, "cleanse", aftStatCd, user, reasonCn);
	}

	@Override
	public void load(String custKey, LoginVO user, String reasonCn) throws Exception {
		DmDimCustomerVO vo = lock(custKey);
		String aftStatCd = DmDimCustomerFlow.RULE.next("load", vo.getStatCd());
		changeStatus(vo, "load", aftStatCd, user, reasonCn);
	}

	@Override
	public void verify(String custKey, LoginVO user, String reasonCn) throws Exception {
		DmDimCustomerVO vo = lock(custKey);
		String aftStatCd = DmDimCustomerFlow.RULE.next("verify", vo.getStatCd());
		changeStatus(vo, "verify", aftStatCd, user, reasonCn);
	}

	@Override
	public void fail(String custKey, LoginVO user, String reasonCn) throws Exception {
		DmDimCustomerVO vo = lock(custKey);
		String aftStatCd = DmDimCustomerFlow.RULE.next("fail", vo.getStatCd());
		requireReason(reasonCn, "오류처리");
		changeStatus(vo, "fail", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private DmDimCustomerVO lock(String custKey) throws Exception {
		DmDimCustomerVO vo = dmDimCustomerProcMapper.selectForUpdate(custKey);
		if (vo == null) {
			throw new BizRuleException("고객차원 정보가 없습니다. 번호: " + custKey);
		}
		return vo;
	}

	private void changeStatus(DmDimCustomerVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("custKey", vo.getCustKey());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (dmDimCustomerProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "고객차원", vo.getCustKey(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(DmDimCustomerVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		DmDimCustomerHistVO row = new DmDimCustomerHistVO();
		row.setCustKey(vo.getCustKey());
		row.setHistSeq(String.valueOf(dmDimCustomerProcMapper.selectNextHistSeq(vo.getCustKey())));
		row.setCustNm(vo.getCustNm());
		row.setIncomeAmt(vo.getIncomeAmt());
		row.setChgTypeCd(DmDimCustomerFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(DmDimCustomerFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(DmDimCustomerFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		dmDimCustomerHistMapper.registDmDimCustomerHist(row);
	}

	@Override
	public List<?> retrieveHistory(String custKey) throws Exception {
		return dmDimCustomerProcMapper.selectHistory(custKey);
	}

	@Override
	public int summarizeDaily(String stdDt, String jobRunNo) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("stdDt", stdDt);
		param.put("befDt", DtUtil.addDays(stdDt, -1));
		param.put("monthStartDt", stdDt.substring(0, 6) + "01");
		param.put("jobRunNo", jobRunNo);
		dmDimCustomerProcMapper.deleteDaySum(stdDt);
		return dmDimCustomerProcMapper.insertDaySum(param);
	}

	@Override
	public boolean reconcile(String stdDt, String srcSysCd, int srcCnt, BigDecimal srcAmt, LoginVO user) throws Exception {
		Map<String, Object> total = dmDimCustomerProcMapper.selectDayTotal(stdDt);
		BigDecimal tgtCnt = AmtUtil.toDec(String.valueOf(total.get("CNT")));
		BigDecimal tgtAmt = AmtUtil.toDec(String.valueOf(total.get("AMT")));
		BigDecimal diffCnt = BigDecimal.valueOf(srcCnt).subtract(tgtCnt);
		BigDecimal diffAmt = srcAmt.subtract(tgtAmt);
		boolean matched = diffCnt.signum() == 0 && diffAmt.signum() == 0;

		DmDimCustomerReconVO row = new DmDimCustomerReconVO();
		row.setReconDt(stdDt);
		row.setReconSeq(String.valueOf(dmDimCustomerProcMapper.selectNextReconSeq(stdDt)));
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
		dmDimCustomerReconMapper.registDmDimCustomerRecon(row);
		return matched;
	}

	@Override
	public void correct(String custKey, String aftValue, String reasonCn, LoginVO user) throws Exception {
		requireReason(reasonCn, "정정");
		DmDimCustomerVO vo = lock(custKey);
		DmDimCustomerCrctVO row = new DmDimCustomerCrctVO();
		row.setCustKey(custKey);
		row.setCrctSeq(String.valueOf(dmDimCustomerProcMapper.selectNextCrctSeq(custKey)));
		row.setCustNm(vo.getCustNm());
		row.setIncomeAmt(vo.getIncomeAmt());
		row.setCrctTypeCd("01");
		row.setCrctItemNm("연소득금액");
		row.setBefCrctAmt(vo.getIncomeAmt());
		row.setAftCrctAmt(aftValue);
		row.setCrctReasonCn(reasonCn);
		row.setCrctUserId(user.getUserId());
		row.setCrctDt(DtUtil.today());
		row.setAprvYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());

		// 바꾼 값이 업무 규칙에 맞는지 확인한 뒤 반영
		vo.setIncomeAmt(aftValue);
		DmDimCustomerValidator.check(vo);
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("custKey", custKey);
		param.put("aftValue", aftValue);
		param.put("userId", user.getUserId());
		dmDimCustomerProcMapper.updateCorrectValue(param);
		dmDimCustomerCrctMapper.registDmDimCustomerCrct(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return dmDimCustomerProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<DmDimCustomerVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", DmDimCustomerFlow.openStates());
		return dmDimCustomerProcMapper.selectOverdue(param);
	}

	@Override
	public List<DmDimCustomerVO> retrieveForExport(String stdDt) throws Exception {
		return dmDimCustomerProcMapper.selectForExport(stdDt);
	}
}
