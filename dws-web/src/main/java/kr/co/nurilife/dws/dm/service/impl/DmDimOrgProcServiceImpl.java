package kr.co.nurilife.dws.dm.service.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.dws.dm.service.DmDimOrgCrctVO;
import kr.co.nurilife.dws.dm.service.DmDimOrgFlow;
import kr.co.nurilife.dws.dm.service.DmDimOrgHistVO;
import kr.co.nurilife.dws.dm.service.DmDimOrgProcService;
import kr.co.nurilife.dws.dm.service.DmDimOrgReconVO;
import kr.co.nurilife.dws.dm.service.DmDimOrgVO;
import kr.co.nurilife.dws.dm.service.DmDimOrgValidator;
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
 * @Class Name : DmDimOrgProcServiceImpl.java
 * @Description : 조직차원 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.14     임재현         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (임재현)
 * @since 2017.01.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("dmDimOrgProcService")
public class DmDimOrgProcServiceImpl extends EgovAbstractServiceImpl implements DmDimOrgProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(DmDimOrgProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 2;

	/** DmDimOrgProcMapper */
	@Resource(name = "dmDimOrgProcMapper")
	private DmDimOrgProcMapper dmDimOrgProcMapper;

	/** DmDimOrgHistMapper */
	@Resource(name = "dmDimOrgHistMapper")
	private DmDimOrgHistMapper dmDimOrgHistMapper;

	/** DmDimOrgCrctMapper */
	@Resource(name = "dmDimOrgCrctMapper")
	private DmDimOrgCrctMapper dmDimOrgCrctMapper;

	/** DmDimOrgReconMapper */
	@Resource(name = "dmDimOrgReconMapper")
	private DmDimOrgReconMapper dmDimOrgReconMapper;

	@Override
	public void extract(String orgKey, LoginVO user, String reasonCn) throws Exception {
		DmDimOrgVO vo = lock(orgKey);
		String aftStatCd = DmDimOrgFlow.RULE.next("extract", vo.getStatCd());
		DmDimOrgValidator.check(vo);
		changeStatus(vo, "extract", aftStatCd, user, reasonCn);
	}

	@Override
	public void cleanse(String orgKey, LoginVO user, String reasonCn) throws Exception {
		DmDimOrgVO vo = lock(orgKey);
		String aftStatCd = DmDimOrgFlow.RULE.next("cleanse", vo.getStatCd());
		changeStatus(vo, "cleanse", aftStatCd, user, reasonCn);
	}

	@Override
	public void load(String orgKey, LoginVO user, String reasonCn) throws Exception {
		DmDimOrgVO vo = lock(orgKey);
		String aftStatCd = DmDimOrgFlow.RULE.next("load", vo.getStatCd());
		changeStatus(vo, "load", aftStatCd, user, reasonCn);
	}

	@Override
	public void verify(String orgKey, LoginVO user, String reasonCn) throws Exception {
		DmDimOrgVO vo = lock(orgKey);
		String aftStatCd = DmDimOrgFlow.RULE.next("verify", vo.getStatCd());
		checkMonthOpen(vo);
		changeStatus(vo, "verify", aftStatCd, user, reasonCn);
	}

	@Override
	public void fail(String orgKey, LoginVO user, String reasonCn) throws Exception {
		DmDimOrgVO vo = lock(orgKey);
		String aftStatCd = DmDimOrgFlow.RULE.next("fail", vo.getStatCd());
		requireReason(reasonCn, "오류처리");
		changeStatus(vo, "fail", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private DmDimOrgVO lock(String orgKey) throws Exception {
		DmDimOrgVO vo = dmDimOrgProcMapper.selectForUpdate(orgKey);
		if (vo == null) {
			throw new BizRuleException("조직차원 정보가 없습니다. 번호: " + orgKey);
		}
		return vo;
	}

	private void changeStatus(DmDimOrgVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("orgKey", vo.getOrgKey());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (dmDimOrgProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "조직차원", vo.getOrgKey(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(DmDimOrgVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		DmDimOrgHistVO row = new DmDimOrgHistVO();
		row.setOrgKey(vo.getOrgKey());
		row.setHistSeq(String.valueOf(dmDimOrgProcMapper.selectNextHistSeq(vo.getOrgKey())));
		row.setOrgNm(vo.getOrgNm());
		row.setValidStartDt(vo.getValidStartDt());
		row.setChgTypeCd(DmDimOrgFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(DmDimOrgFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(DmDimOrgFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		dmDimOrgHistMapper.registDmDimOrgHist(row);
	}

	@Override
	public List<?> retrieveHistory(String orgKey) throws Exception {
		return dmDimOrgProcMapper.selectHistory(orgKey);
	}

	/** 마감된 월의 건은 확정할 수 없다. */
	private void checkMonthOpen(DmDimOrgVO vo) throws Exception {
		String ym = vo.getValidStartDt().substring(0, 6);
		if (dmDimOrgProcMapper.selectClosedCnt(ym) > 0) {
			throw new BizRuleException(ym + " 월은 이미 마감되었습니다.");
		}
	}

	@Override
	public int closeMonth(String closeYm, LoginVO user) throws Exception {
		if (!DtUtil.isYm(closeYm)) {
			throw new BizRuleException("마감년월이 올바르지 않습니다. " + closeYm);
		}
		if (dmDimOrgProcMapper.selectClosedCnt(closeYm) > 0) {
			throw new BizRuleException(closeYm + " 월은 이미 마감되었습니다.");
		}
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("closeYm", closeYm);
		param.put("befYm", DtUtil.addYm(closeYm, -1));
		param.put("userId", user.getUserId());
		param.put("closeDt", DtUtil.today());
		param.put("reopenCnt", dmDimOrgProcMapper.selectReopenCnt(closeYm));
		dmDimOrgProcMapper.deleteMonCls(closeYm);
		return dmDimOrgProcMapper.insertMonCls(param);
	}

	@Override
	public void reopenMonth(String closeYm, LoginVO user) throws Exception {
		if (dmDimOrgProcMapper.selectClosedCnt(DtUtil.addYm(closeYm, 1)) > 0) {
			throw new BizRuleException("다음 월이 마감되어 있어 " + closeYm + " 월을 풀 수 없습니다.");
		}
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("closeYm", closeYm);
		param.put("userId", user.getUserId());
		if (dmDimOrgProcMapper.updateMonClsReopen(param) == 0) {
			throw new BizRuleException(closeYm + " 월은 마감되지 않았습니다.");
		}
	}

	@Override
	public boolean reconcile(String stdDt, String srcSysCd, int srcCnt, BigDecimal srcAmt, LoginVO user) throws Exception {
		Map<String, Object> total = dmDimOrgProcMapper.selectDayTotal(stdDt);
		BigDecimal tgtCnt = AmtUtil.toDec(String.valueOf(total.get("CNT")));
		BigDecimal tgtAmt = AmtUtil.toDec(String.valueOf(total.get("AMT")));
		BigDecimal diffCnt = BigDecimal.valueOf(srcCnt).subtract(tgtCnt);
		BigDecimal diffAmt = srcAmt.subtract(tgtAmt);
		boolean matched = diffCnt.signum() == 0 && diffAmt.signum() == 0;

		DmDimOrgReconVO row = new DmDimOrgReconVO();
		row.setReconDt(stdDt);
		row.setReconSeq(String.valueOf(dmDimOrgProcMapper.selectNextReconSeq(stdDt)));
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
		dmDimOrgReconMapper.registDmDimOrgRecon(row);
		return matched;
	}

	@Override
	public void correct(String orgKey, String aftValue, String reasonCn, LoginVO user) throws Exception {
		requireReason(reasonCn, "정정");
		DmDimOrgVO vo = lock(orgKey);
		DmDimOrgCrctVO row = new DmDimOrgCrctVO();
		row.setOrgKey(orgKey);
		row.setCrctSeq(String.valueOf(dmDimOrgProcMapper.selectNextCrctSeq(orgKey)));
		row.setOrgNm(vo.getOrgNm());
		row.setValidStartDt(vo.getValidStartDt());
		row.setCrctTypeCd("01");
		row.setCrctItemNm("조직명");
		row.setBefCrctCn(vo.getOrgNm());
		row.setAftCrctCn(aftValue);
		row.setCrctReasonCn(reasonCn);
		row.setCrctUserId(user.getUserId());
		row.setCrctDt(DtUtil.today());
		row.setAprvYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());

		// 바꾼 값이 업무 규칙에 맞는지 확인한 뒤 반영
		vo.setOrgNm(aftValue);
		DmDimOrgValidator.check(vo);
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("orgKey", orgKey);
		param.put("aftValue", aftValue);
		param.put("userId", user.getUserId());
		dmDimOrgProcMapper.updateCorrectValue(param);
		dmDimOrgCrctMapper.registDmDimOrgCrct(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return dmDimOrgProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<DmDimOrgVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", DmDimOrgFlow.openStates());
		return dmDimOrgProcMapper.selectOverdue(param);
	}

	@Override
	public List<DmDimOrgVO> retrieveForExport(String stdDt) throws Exception {
		return dmDimOrgProcMapper.selectForExport(stdDt);
	}
}
