package kr.co.nurilife.ccs.sm.service.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.sm.service.SmDmFlow;
import kr.co.nurilife.ccs.sm.service.SmDmHistVO;
import kr.co.nurilife.ccs.sm.service.SmDmProcService;
import kr.co.nurilife.ccs.sm.service.SmDmReconVO;
import kr.co.nurilife.ccs.sm.service.SmDmTrgtVO;
import kr.co.nurilife.ccs.sm.service.SmDmVO;
import kr.co.nurilife.ccs.sm.service.SmDmValidator;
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
 * @Class Name : SmDmProcServiceImpl.java
 * @Description : 우편발송 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.28     정수진         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (정수진)
 * @since 2013.09.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("smDmProcService")
public class SmDmProcServiceImpl extends EgovAbstractServiceImpl implements SmDmProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(SmDmProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 7;

	/** SmDmProcMapper */
	@Resource(name = "smDmProcMapper")
	private SmDmProcMapper smDmProcMapper;

	/** SmDmHistDAO */
	@Resource(name = "smDmHistDAO")
	private SmDmHistDAO smDmHistDAO;

	/** SmDmReconDAO */
	@Resource(name = "smDmReconDAO")
	private SmDmReconDAO smDmReconDAO;

	@Override
	public void allocate(String dmNo, LoginVO user, String reasonCn) throws Exception {
		SmDmVO vo = lock(dmNo);
		String aftStatCd = SmDmFlow.RULE.next("allocate", vo.getStatCd());
		SmDmValidator.check(vo);
		changeStatus(vo, "allocate", aftStatCd, user, reasonCn);
	}

	@Override
	public void begin(String dmNo, LoginVO user, String reasonCn) throws Exception {
		SmDmVO vo = lock(dmNo);
		String aftStatCd = SmDmFlow.RULE.next("begin", vo.getStatCd());
		changeStatus(vo, "begin", aftStatCd, user, reasonCn);
	}

	@Override
	public void transfer(String dmNo, LoginVO user, String reasonCn) throws Exception {
		SmDmVO vo = lock(dmNo);
		String aftStatCd = SmDmFlow.RULE.next("transfer", vo.getStatCd());
		requireReason(reasonCn, "이관");
		changeStatus(vo, "transfer", aftStatCd, user, reasonCn);
	}

	@Override
	public void finish(String dmNo, LoginVO user, String reasonCn) throws Exception {
		SmDmVO vo = lock(dmNo);
		String aftStatCd = SmDmFlow.RULE.next("finish", vo.getStatCd());
		changeStatus(vo, "finish", aftStatCd, user, reasonCn);
	}

	@Override
	public void terminate(String dmNo, LoginVO user, String reasonCn) throws Exception {
		SmDmVO vo = lock(dmNo);
		String aftStatCd = SmDmFlow.RULE.next("terminate", vo.getStatCd());
		changeStatus(vo, "terminate", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private SmDmVO lock(String dmNo) throws Exception {
		SmDmVO vo = smDmProcMapper.selectForUpdate(dmNo);
		if (vo == null) {
			throw new BizRuleException("우편발송 정보가 없습니다. 번호: " + dmNo);
		}
		return vo;
	}

	private void changeStatus(SmDmVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("dmNo", vo.getDmNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (smDmProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "우편발송", vo.getDmNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(SmDmVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		SmDmHistVO row = new SmDmHistVO();
		row.setDmNo(vo.getDmNo());
		row.setHistSeq(String.valueOf(smDmProcMapper.selectNextHistSeq(vo.getDmNo())));
		row.setRecvNm(vo.getRecvNm());
		row.setPostageAmt(vo.getPostageAmt());
		row.setChgTypeCd(SmDmFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(SmDmFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(SmDmFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		smDmHistDAO.insertSmDmHist(row);
	}

	@Override
	public List<?> retrieveHistory(String dmNo) throws Exception {
		return smDmProcMapper.selectHistory(dmNo);
	}

	@Override
	public int summarizeDaily(String stdDt, String jobRunNo) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("stdDt", stdDt);
		param.put("befDt", DtUtil.addDays(stdDt, -1));
		param.put("monthStartDt", stdDt.substring(0, 6) + "01");
		param.put("jobRunNo", jobRunNo);
		smDmProcMapper.deleteDaySum(stdDt);
		return smDmProcMapper.insertDaySum(param);
	}

	@Override
	public boolean reconcile(String stdDt, String srcSysCd, int srcCnt, BigDecimal srcAmt, LoginVO user) throws Exception {
		Map<String, Object> total = smDmProcMapper.selectDayTotal(stdDt);
		BigDecimal tgtCnt = AmtUtil.toDec(String.valueOf(total.get("CNT")));
		BigDecimal tgtAmt = AmtUtil.toDec(String.valueOf(total.get("AMT")));
		BigDecimal diffCnt = BigDecimal.valueOf(srcCnt).subtract(tgtCnt);
		BigDecimal diffAmt = srcAmt.subtract(tgtAmt);
		boolean matched = diffCnt.signum() == 0 && diffAmt.signum() == 0;

		SmDmReconVO row = new SmDmReconVO();
		row.setReconDt(stdDt);
		row.setReconSeq(String.valueOf(smDmProcMapper.selectNextReconSeq(stdDt)));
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
		smDmReconDAO.insertSmDmRecon(row);
		return matched;
	}

	@Override
	public int extractTarget(String extrDt, LoginVO user) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("extrDt", extrDt);
		param.put("userId", user.getUserId());
		smDmProcMapper.deleteOpenTrgt(extrDt);
		return smDmProcMapper.insertTrgt(param);
	}

	@Override
	public List<SmDmTrgtVO> retrieveOpenTarget(String extrDt) throws Exception {
		return smDmProcMapper.selectOpenTrgt(extrDt);
	}

	@Override
	public void recordTarget(SmDmTrgtVO target, String procResultCd, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("extrDt", target.getExtrDt());
		param.put("trgtSeq", target.getTrgtSeq());
		param.put("procYn", "01".equals(procResultCd) ? "Y" : "N");
		param.put("procDt", DtUtil.today());
		param.put("procResultCd", procResultCd);
		param.put("reasonCn", reasonCn);
		smDmProcMapper.updateTrgtResult(param);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return smDmProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<SmDmVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", SmDmFlow.openStates());
		return smDmProcMapper.selectOverdue(param);
	}

	@Override
	public List<SmDmVO> retrieveForExport(String stdDt) throws Exception {
		return smDmProcMapper.selectForExport(stdDt);
	}
}
