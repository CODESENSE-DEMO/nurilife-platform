package kr.co.nurilife.fis.rs.service.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.fis.rs.service.RsDacCrctVO;
import kr.co.nurilife.fis.rs.service.RsDacFlow;
import kr.co.nurilife.fis.rs.service.RsDacHistVO;
import kr.co.nurilife.fis.rs.service.RsDacProcService;
import kr.co.nurilife.fis.rs.service.RsDacReconVO;
import kr.co.nurilife.fis.rs.service.RsDacVO;
import kr.co.nurilife.fis.rs.service.RsDacValidator;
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
 * @Class Name : RsDacProcServiceImpl.java
 * @Description : 이연신계약비 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.10     신미경         최초생성
 * @ 2020.01.01     신미경         CSR-2020-0163 컬럼 추가에 따른 수정
 * @ 2020.03.08     정수진         CSR-2020-0047 불필요 로그 정리
 * @ 2021.10.19     최동욱         CSR-2021-0228 정렬순서 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (신미경)
 * @since 2012.04.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rsDacProcService")
public class RsDacProcServiceImpl extends EgovAbstractServiceImpl implements RsDacProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RsDacProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 30;

	/** RsDacProcMapper */
	@Resource(name = "rsDacProcMapper")
	private RsDacProcMapper rsDacProcMapper;

	/** RsDacHistDAO */
	@Resource(name = "rsDacHistDAO")
	private RsDacHistDAO rsDacHistDAO;

	/** RsDacCrctDAO */
	@Resource(name = "rsDacCrctDAO")
	private RsDacCrctDAO rsDacCrctDAO;

	/** RsDacReconDAO */
	@Resource(name = "rsDacReconDAO")
	private RsDacReconDAO rsDacReconDAO;

	@Override
	public void requestAprv(String dacNo, LoginVO user, String reasonCn) throws Exception {
		RsDacVO vo = lock(dacNo);
		String aftStatCd = RsDacFlow.RULE.next("requestAprv", vo.getStatCd());
		RsDacValidator.check(vo);
		changeStatus(vo, "requestAprv", aftStatCd, user, reasonCn);
	}

	@Override
	public void approve(String dacNo, LoginVO user, String reasonCn) throws Exception {
		RsDacVO vo = lock(dacNo);
		String aftStatCd = RsDacFlow.RULE.next("approve", vo.getStatCd());
		if (user.getUserId().equals(vo.getProcUserId())) {
			throw new BizRuleException("본인이 승인요청한 건은 직접 승인할 수 없습니다.");
		}
		changeStatus(vo, "approve", aftStatCd, user, reasonCn);
	}

	@Override
	public void reject(String dacNo, LoginVO user, String reasonCn) throws Exception {
		RsDacVO vo = lock(dacNo);
		String aftStatCd = RsDacFlow.RULE.next("reject", vo.getStatCd());
		requireReason(reasonCn, "반려");
		changeStatus(vo, "reject", aftStatCd, user, reasonCn);
	}

	@Override
	public void post(String dacNo, LoginVO user, String reasonCn) throws Exception {
		RsDacVO vo = lock(dacNo);
		String aftStatCd = RsDacFlow.RULE.next("post", vo.getStatCd());
		checkMonthOpen(vo);
		changeStatus(vo, "post", aftStatCd, user, reasonCn);
	}

	@Override
	public void cancel(String dacNo, LoginVO user, String reasonCn) throws Exception {
		RsDacVO vo = lock(dacNo);
		String aftStatCd = RsDacFlow.RULE.next("cancel", vo.getStatCd());
		requireReason(reasonCn, "취소");
		changeStatus(vo, "cancel", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private RsDacVO lock(String dacNo) throws Exception {
		RsDacVO vo = rsDacProcMapper.selectForUpdate(dacNo);
		if (vo == null) {
			throw new BizRuleException("이연신계약비 정보가 없습니다. 번호: " + dacNo);
		}
		return vo;
	}

	private void changeStatus(RsDacVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("dacNo", vo.getDacNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (rsDacProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "이연신계약비", vo.getDacNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(RsDacVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		RsDacHistVO row = new RsDacHistVO();
		row.setDacNo(vo.getDacNo());
		row.setHistSeq(String.valueOf(rsDacProcMapper.selectNextHistSeq(vo.getDacNo())));
		row.setContYm(vo.getContYm());
		row.setDeferAmt(vo.getDeferAmt());
		row.setChgTypeCd(RsDacFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(RsDacFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(RsDacFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		rsDacHistDAO.insertRsDacHist(row);
	}

	@Override
	public List<?> retrieveHistory(String dacNo) throws Exception {
		return rsDacProcMapper.selectHistory(dacNo);
	}

	/** 마감된 월의 건은 확정할 수 없다. */
	private void checkMonthOpen(RsDacVO vo) throws Exception {
		String ym = vo.getStartDt().substring(0, 6);
		if (rsDacProcMapper.selectClosedCnt(ym) > 0) {
			throw new BizRuleException(ym + " 월은 이미 마감되었습니다.");
		}
	}

	@Override
	public int closeMonth(String closeYm, LoginVO user) throws Exception {
		if (!DtUtil.isYm(closeYm)) {
			throw new BizRuleException("마감년월이 올바르지 않습니다. " + closeYm);
		}
		if (rsDacProcMapper.selectClosedCnt(closeYm) > 0) {
			throw new BizRuleException(closeYm + " 월은 이미 마감되었습니다.");
		}
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("closeYm", closeYm);
		param.put("befYm", DtUtil.addYm(closeYm, -1));
		param.put("userId", user.getUserId());
		param.put("closeDt", DtUtil.today());
		param.put("reopenCnt", rsDacProcMapper.selectReopenCnt(closeYm));
		rsDacProcMapper.deleteMonCls(closeYm);
		return rsDacProcMapper.insertMonCls(param);
	}

	@Override
	public void reopenMonth(String closeYm, LoginVO user) throws Exception {
		if (rsDacProcMapper.selectClosedCnt(DtUtil.addYm(closeYm, 1)) > 0) {
			throw new BizRuleException("다음 월이 마감되어 있어 " + closeYm + " 월을 풀 수 없습니다.");
		}
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("closeYm", closeYm);
		param.put("userId", user.getUserId());
		if (rsDacProcMapper.updateMonClsReopen(param) == 0) {
			throw new BizRuleException(closeYm + " 월은 마감되지 않았습니다.");
		}
	}

	@Override
	public boolean reconcile(String stdDt, String srcSysCd, int srcCnt, BigDecimal srcAmt, LoginVO user) throws Exception {
		Map<String, Object> total = rsDacProcMapper.selectDayTotal(stdDt);
		BigDecimal tgtCnt = AmtUtil.toDec(String.valueOf(total.get("CNT")));
		BigDecimal tgtAmt = AmtUtil.toDec(String.valueOf(total.get("AMT")));
		BigDecimal diffCnt = BigDecimal.valueOf(srcCnt).subtract(tgtCnt);
		BigDecimal diffAmt = srcAmt.subtract(tgtAmt);
		boolean matched = diffCnt.signum() == 0 && diffAmt.signum() == 0;

		RsDacReconVO row = new RsDacReconVO();
		row.setReconDt(stdDt);
		row.setReconSeq(String.valueOf(rsDacProcMapper.selectNextReconSeq(stdDt)));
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
		rsDacReconDAO.insertRsDacRecon(row);
		return matched;
	}

	@Override
	public void correct(String dacNo, String aftValue, String reasonCn, LoginVO user) throws Exception {
		requireReason(reasonCn, "정정");
		RsDacVO vo = lock(dacNo);
		RsDacCrctVO row = new RsDacCrctVO();
		row.setDacNo(dacNo);
		row.setCrctSeq(String.valueOf(rsDacProcMapper.selectNextCrctSeq(dacNo)));
		row.setContYm(vo.getContYm());
		row.setDeferAmt(vo.getDeferAmt());
		row.setCrctTypeCd("01");
		row.setCrctItemNm("이연금액");
		row.setBefCrctAmt(vo.getDeferAmt());
		row.setAftCrctAmt(aftValue);
		row.setCrctReasonCn(reasonCn);
		row.setCrctUserId(user.getUserId());
		row.setCrctDt(DtUtil.today());
		row.setAprvYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());

		// 바꾼 값이 업무 규칙에 맞는지 확인한 뒤 반영
		vo.setDeferAmt(aftValue);
		RsDacValidator.check(vo);
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("dacNo", dacNo);
		param.put("aftValue", aftValue);
		param.put("userId", user.getUserId());
		rsDacProcMapper.updateCorrectValue(param);
		rsDacCrctDAO.insertRsDacCrct(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return rsDacProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<RsDacVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", RsDacFlow.openStates());
		return rsDacProcMapper.selectOverdue(param);
	}

	@Override
	public List<RsDacVO> retrieveForExport(String stdDt) throws Exception {
		return rsDacProcMapper.selectForExport(stdDt);
	}
}
