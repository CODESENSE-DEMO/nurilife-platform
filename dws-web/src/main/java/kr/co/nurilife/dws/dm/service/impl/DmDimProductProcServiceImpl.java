package kr.co.nurilife.dws.dm.service.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.dws.dm.service.DmDimProductCrctVO;
import kr.co.nurilife.dws.dm.service.DmDimProductFlow;
import kr.co.nurilife.dws.dm.service.DmDimProductHistVO;
import kr.co.nurilife.dws.dm.service.DmDimProductProcService;
import kr.co.nurilife.dws.dm.service.DmDimProductReconVO;
import kr.co.nurilife.dws.dm.service.DmDimProductVO;
import kr.co.nurilife.dws.dm.service.DmDimProductValidator;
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
 * @Class Name : DmDimProductProcServiceImpl.java
 * @Description : 상품차원 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.24     조은비         최초생성
 * @ 2019.05.13     임재현         CSR-2019-0098 정렬순서 변경
 * @ 2024.05.28     정수진         CSR-2024-0763 개인정보 마스킹 적용
 *
 * @author 누리생명 정보계시스템 개발팀 (조은비)
 * @since 2017.01.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("dmDimProductProcService")
public class DmDimProductProcServiceImpl extends EgovAbstractServiceImpl implements DmDimProductProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(DmDimProductProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 2;

	/** DmDimProductProcMapper */
	@Resource(name = "dmDimProductProcMapper")
	private DmDimProductProcMapper dmDimProductProcMapper;

	/** DmDimProductHistMapper */
	@Resource(name = "dmDimProductHistMapper")
	private DmDimProductHistMapper dmDimProductHistMapper;

	/** DmDimProductCrctMapper */
	@Resource(name = "dmDimProductCrctMapper")
	private DmDimProductCrctMapper dmDimProductCrctMapper;

	/** DmDimProductReconMapper */
	@Resource(name = "dmDimProductReconMapper")
	private DmDimProductReconMapper dmDimProductReconMapper;

	@Override
	public void extract(String prodKey, LoginVO user, String reasonCn) throws Exception {
		DmDimProductVO vo = lock(prodKey);
		String aftStatCd = DmDimProductFlow.RULE.next("extract", vo.getStatCd());
		DmDimProductValidator.check(vo);
		changeStatus(vo, "extract", aftStatCd, user, reasonCn);
	}

	@Override
	public void cleanse(String prodKey, LoginVO user, String reasonCn) throws Exception {
		DmDimProductVO vo = lock(prodKey);
		String aftStatCd = DmDimProductFlow.RULE.next("cleanse", vo.getStatCd());
		changeStatus(vo, "cleanse", aftStatCd, user, reasonCn);
	}

	@Override
	public void load(String prodKey, LoginVO user, String reasonCn) throws Exception {
		DmDimProductVO vo = lock(prodKey);
		String aftStatCd = DmDimProductFlow.RULE.next("load", vo.getStatCd());
		changeStatus(vo, "load", aftStatCd, user, reasonCn);
	}

	@Override
	public void verify(String prodKey, LoginVO user, String reasonCn) throws Exception {
		DmDimProductVO vo = lock(prodKey);
		String aftStatCd = DmDimProductFlow.RULE.next("verify", vo.getStatCd());
		changeStatus(vo, "verify", aftStatCd, user, reasonCn);
	}

	@Override
	public void fail(String prodKey, LoginVO user, String reasonCn) throws Exception {
		DmDimProductVO vo = lock(prodKey);
		String aftStatCd = DmDimProductFlow.RULE.next("fail", vo.getStatCd());
		requireReason(reasonCn, "오류처리");
		changeStatus(vo, "fail", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private DmDimProductVO lock(String prodKey) throws Exception {
		DmDimProductVO vo = dmDimProductProcMapper.selectForUpdate(prodKey);
		if (vo == null) {
			throw new BizRuleException("상품차원 정보가 없습니다. 번호: " + prodKey);
		}
		return vo;
	}

	private void changeStatus(DmDimProductVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("prodKey", vo.getProdKey());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (dmDimProductProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "상품차원", vo.getProdKey(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(DmDimProductVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		DmDimProductHistVO row = new DmDimProductHistVO();
		row.setProdKey(vo.getProdKey());
		row.setHistSeq(String.valueOf(dmDimProductProcMapper.selectNextHistSeq(vo.getProdKey())));
		row.setProdNm(vo.getProdNm());
		row.setBasePremAmt(vo.getBasePremAmt());
		row.setChgTypeCd(DmDimProductFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(DmDimProductFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(DmDimProductFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		dmDimProductHistMapper.registDmDimProductHist(row);
	}

	@Override
	public List<?> retrieveHistory(String prodKey) throws Exception {
		return dmDimProductProcMapper.selectHistory(prodKey);
	}

	@Override
	public int summarizeDaily(String stdDt, String jobRunNo) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("stdDt", stdDt);
		param.put("befDt", DtUtil.addDays(stdDt, -1));
		param.put("monthStartDt", stdDt.substring(0, 6) + "01");
		param.put("jobRunNo", jobRunNo);
		dmDimProductProcMapper.deleteDaySum(stdDt);
		return dmDimProductProcMapper.insertDaySum(param);
	}

	@Override
	public boolean reconcile(String stdDt, String srcSysCd, int srcCnt, BigDecimal srcAmt, LoginVO user) throws Exception {
		Map<String, Object> total = dmDimProductProcMapper.selectDayTotal(stdDt);
		BigDecimal tgtCnt = AmtUtil.toDec(String.valueOf(total.get("CNT")));
		BigDecimal tgtAmt = AmtUtil.toDec(String.valueOf(total.get("AMT")));
		BigDecimal diffCnt = BigDecimal.valueOf(srcCnt).subtract(tgtCnt);
		BigDecimal diffAmt = srcAmt.subtract(tgtAmt);
		boolean matched = diffCnt.signum() == 0 && diffAmt.signum() == 0;

		DmDimProductReconVO row = new DmDimProductReconVO();
		row.setReconDt(stdDt);
		row.setReconSeq(String.valueOf(dmDimProductProcMapper.selectNextReconSeq(stdDt)));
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
		dmDimProductReconMapper.registDmDimProductRecon(row);
		return matched;
	}

	@Override
	public void correct(String prodKey, String aftValue, String reasonCn, LoginVO user) throws Exception {
		requireReason(reasonCn, "정정");
		DmDimProductVO vo = lock(prodKey);
		DmDimProductCrctVO row = new DmDimProductCrctVO();
		row.setProdKey(prodKey);
		row.setCrctSeq(String.valueOf(dmDimProductProcMapper.selectNextCrctSeq(prodKey)));
		row.setProdNm(vo.getProdNm());
		row.setBasePremAmt(vo.getBasePremAmt());
		row.setCrctTypeCd("01");
		row.setCrctItemNm("기준보험료금액");
		row.setBefCrctAmt(vo.getBasePremAmt());
		row.setAftCrctAmt(aftValue);
		row.setCrctReasonCn(reasonCn);
		row.setCrctUserId(user.getUserId());
		row.setCrctDt(DtUtil.today());
		row.setAprvYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());

		// 바꾼 값이 업무 규칙에 맞는지 확인한 뒤 반영
		vo.setBasePremAmt(aftValue);
		DmDimProductValidator.check(vo);
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("prodKey", prodKey);
		param.put("aftValue", aftValue);
		param.put("userId", user.getUserId());
		dmDimProductProcMapper.updateCorrectValue(param);
		dmDimProductCrctMapper.registDmDimProductCrct(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return dmDimProductProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<DmDimProductVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", DmDimProductFlow.openStates());
		return dmDimProductProcMapper.selectOverdue(param);
	}

	@Override
	public List<DmDimProductVO> retrieveForExport(String stdDt) throws Exception {
		return dmDimProductProcMapper.selectForExport(stdDt);
	}
}
