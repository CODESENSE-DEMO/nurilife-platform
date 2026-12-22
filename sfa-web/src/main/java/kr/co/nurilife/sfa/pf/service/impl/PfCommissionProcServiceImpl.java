package kr.co.nurilife.sfa.pf.service.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.pf.service.PfCommissionFlow;
import kr.co.nurilife.sfa.pf.service.PfCommissionHistVO;
import kr.co.nurilife.sfa.pf.service.PfCommissionProcService;
import kr.co.nurilife.sfa.pf.service.PfCommissionReconVO;
import kr.co.nurilife.sfa.pf.service.PfCommissionVO;
import kr.co.nurilife.sfa.pf.service.PfCommissionValidator;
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
 * @Class Name : PfCommissionProcServiceImpl.java
 * @Description : 모집수수료 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.18     한승우         최초생성
 * @ 2018.03.21     임재현         CSR-2018-0092 화면 항목 변경
 * @ 2019.05.28     윤태식         CSR-2019-0288 정렬순서 변경
 * @ 2024.06.09     권혁진         CSR-2024-0237 차세대 전환 대응
 *
 * @author 누리생명 영업지원시스템 개발팀 (한승우)
 * @since 2015.07.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("pfCommissionProcService")
public class PfCommissionProcServiceImpl extends EgovAbstractServiceImpl implements PfCommissionProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PfCommissionProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 14;

	/** PfCommissionProcMapper */
	@Resource(name = "pfCommissionProcMapper")
	private PfCommissionProcMapper pfCommissionProcMapper;

	/** PfCommissionHistMapper */
	@Resource(name = "pfCommissionHistMapper")
	private PfCommissionHistMapper pfCommissionHistMapper;

	/** PfCommissionReconMapper */
	@Resource(name = "pfCommissionReconMapper")
	private PfCommissionReconMapper pfCommissionReconMapper;

	@Override
	public void assign(String commNo, LoginVO user, String reasonCn) throws Exception {
		PfCommissionVO vo = lock(commNo);
		String aftStatCd = PfCommissionFlow.RULE.next("assign", vo.getStatCd());
		PfCommissionValidator.check(vo);
		changeStatus(vo, "assign", aftStatCd, user, reasonCn);
	}

	@Override
	public void start(String commNo, LoginVO user, String reasonCn) throws Exception {
		PfCommissionVO vo = lock(commNo);
		String aftStatCd = PfCommissionFlow.RULE.next("start", vo.getStatCd());
		changeStatus(vo, "start", aftStatCd, user, reasonCn);
	}

	@Override
	public void hold(String commNo, LoginVO user, String reasonCn) throws Exception {
		PfCommissionVO vo = lock(commNo);
		String aftStatCd = PfCommissionFlow.RULE.next("hold", vo.getStatCd());
		requireReason(reasonCn, "보류");
		changeStatus(vo, "hold", aftStatCd, user, reasonCn);
	}

	@Override
	public void complete(String commNo, LoginVO user, String reasonCn) throws Exception {
		PfCommissionVO vo = lock(commNo);
		String aftStatCd = PfCommissionFlow.RULE.next("complete", vo.getStatCd());
		checkDetailSum(vo);
		checkMonthOpen(vo);
		changeStatus(vo, "complete", aftStatCd, user, reasonCn);
	}

	@Override
	public void close(String commNo, LoginVO user, String reasonCn) throws Exception {
		PfCommissionVO vo = lock(commNo);
		String aftStatCd = PfCommissionFlow.RULE.next("close", vo.getStatCd());
		changeStatus(vo, "close", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private PfCommissionVO lock(String commNo) throws Exception {
		PfCommissionVO vo = pfCommissionProcMapper.selectForUpdate(commNo);
		if (vo == null) {
			throw new BizRuleException("모집수수료 정보가 없습니다. 번호: " + commNo);
		}
		return vo;
	}

	private void changeStatus(PfCommissionVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("commNo", vo.getCommNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (pfCommissionProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "모집수수료", vo.getCommNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(PfCommissionVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		PfCommissionHistVO row = new PfCommissionHistVO();
		row.setCommNo(vo.getCommNo());
		row.setHistSeq(String.valueOf(pfCommissionProcMapper.selectNextHistSeq(vo.getCommNo())));
		row.setAgentNm(vo.getAgentNm());
		row.setBasePremAmt(vo.getBasePremAmt());
		row.setChgTypeCd(PfCommissionFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(PfCommissionFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(PfCommissionFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		pfCommissionHistMapper.registPfCommissionHist(row);
	}

	@Override
	public List<?> retrieveHistory(String commNo) throws Exception {
		return pfCommissionProcMapper.selectHistory(commNo);
	}

	/** 상세가 등록된 건은 상세금액 합계가 기준보험료금액과 같아야 한다. */
	private void checkDetailSum(PfCommissionVO vo) throws Exception {
		BigDecimal sum = pfCommissionProcMapper.selectDetailSum(vo.getCommNo());
		if (sum != null && sum.compareTo(AmtUtil.toDec(vo.getBasePremAmt())) != 0) {
			throw new BizRuleException("상세금액 합계가 기준보험료금액과 다릅니다. 상세 " + AmtUtil.format(sum.toPlainString()) + ", 기준보험료금액 "
					+ AmtUtil.format(vo.getBasePremAmt()));
		}
	}

	/** 마감된 월의 건은 확정할 수 없다. */
	private void checkMonthOpen(PfCommissionVO vo) throws Exception {
		String ym = vo.getPayDt().substring(0, 6);
		if (pfCommissionProcMapper.selectClosedCnt(ym) > 0) {
			throw new BizRuleException(ym + " 월은 이미 마감되었습니다.");
		}
	}

	@Override
	public int closeMonth(String closeYm, LoginVO user) throws Exception {
		if (!DtUtil.isYm(closeYm)) {
			throw new BizRuleException("마감년월이 올바르지 않습니다. " + closeYm);
		}
		if (pfCommissionProcMapper.selectClosedCnt(closeYm) > 0) {
			throw new BizRuleException(closeYm + " 월은 이미 마감되었습니다.");
		}
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("closeYm", closeYm);
		param.put("befYm", DtUtil.addYm(closeYm, -1));
		param.put("userId", user.getUserId());
		param.put("closeDt", DtUtil.today());
		param.put("reopenCnt", pfCommissionProcMapper.selectReopenCnt(closeYm));
		pfCommissionProcMapper.deleteMonCls(closeYm);
		return pfCommissionProcMapper.insertMonCls(param);
	}

	@Override
	public void reopenMonth(String closeYm, LoginVO user) throws Exception {
		if (pfCommissionProcMapper.selectClosedCnt(DtUtil.addYm(closeYm, 1)) > 0) {
			throw new BizRuleException("다음 월이 마감되어 있어 " + closeYm + " 월을 풀 수 없습니다.");
		}
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("closeYm", closeYm);
		param.put("userId", user.getUserId());
		if (pfCommissionProcMapper.updateMonClsReopen(param) == 0) {
			throw new BizRuleException(closeYm + " 월은 마감되지 않았습니다.");
		}
	}

	@Override
	public boolean reconcile(String stdDt, String srcSysCd, int srcCnt, BigDecimal srcAmt, LoginVO user) throws Exception {
		Map<String, Object> total = pfCommissionProcMapper.selectDayTotal(stdDt);
		BigDecimal tgtCnt = AmtUtil.toDec(String.valueOf(total.get("CNT")));
		BigDecimal tgtAmt = AmtUtil.toDec(String.valueOf(total.get("AMT")));
		BigDecimal diffCnt = BigDecimal.valueOf(srcCnt).subtract(tgtCnt);
		BigDecimal diffAmt = srcAmt.subtract(tgtAmt);
		boolean matched = diffCnt.signum() == 0 && diffAmt.signum() == 0;

		PfCommissionReconVO row = new PfCommissionReconVO();
		row.setReconDt(stdDt);
		row.setReconSeq(String.valueOf(pfCommissionProcMapper.selectNextReconSeq(stdDt)));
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
		pfCommissionReconMapper.registPfCommissionRecon(row);
		return matched;
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return pfCommissionProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<PfCommissionVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", PfCommissionFlow.openStates());
		return pfCommissionProcMapper.selectOverdue(param);
	}

	@Override
	public List<PfCommissionVO> retrieveForExport(String stdDt) throws Exception {
		return pfCommissionProcMapper.selectForExport(stdDt);
	}
}
