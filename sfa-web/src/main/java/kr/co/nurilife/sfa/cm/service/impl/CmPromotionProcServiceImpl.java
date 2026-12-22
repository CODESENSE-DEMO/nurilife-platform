package kr.co.nurilife.sfa.cm.service.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.cm.service.CmPromotionAprvVO;
import kr.co.nurilife.sfa.cm.service.CmPromotionFlow;
import kr.co.nurilife.sfa.cm.service.CmPromotionHistVO;
import kr.co.nurilife.sfa.cm.service.CmPromotionProcService;
import kr.co.nurilife.sfa.cm.service.CmPromotionVO;
import kr.co.nurilife.sfa.cm.service.CmPromotionValidator;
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
 * @Class Name : CmPromotionProcServiceImpl.java
 * @Description : 시책 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.05     장혜린         최초생성
 * @ 2019.03.10     정수진         CSR-2019-0415 차세대 전환 대응
 *
 * @author 누리생명 영업지원시스템 개발팀 (장혜린)
 * @since 2015.07.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("cmPromotionProcService")
public class CmPromotionProcServiceImpl extends EgovAbstractServiceImpl implements CmPromotionProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CmPromotionProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 14;

	/** CmPromotionProcMapper */
	@Resource(name = "cmPromotionProcMapper")
	private CmPromotionProcMapper cmPromotionProcMapper;

	/** CmPromotionHistMapper */
	@Resource(name = "cmPromotionHistMapper")
	private CmPromotionHistMapper cmPromotionHistMapper;

	/** CmPromotionAprvMapper */
	@Resource(name = "cmPromotionAprvMapper")
	private CmPromotionAprvMapper cmPromotionAprvMapper;

	@Override
	public void assign(String promoNo, LoginVO user, String reasonCn) throws Exception {
		CmPromotionVO vo = lock(promoNo);
		String aftStatCd = CmPromotionFlow.RULE.next("assign", vo.getStatCd());
		CmPromotionValidator.check(vo);
		changeStatus(vo, "assign", aftStatCd, user, reasonCn);
	}

	@Override
	public void start(String promoNo, LoginVO user, String reasonCn) throws Exception {
		CmPromotionVO vo = lock(promoNo);
		String aftStatCd = CmPromotionFlow.RULE.next("start", vo.getStatCd());
		changeStatus(vo, "start", aftStatCd, user, reasonCn);
	}

	@Override
	public void hold(String promoNo, LoginVO user, String reasonCn) throws Exception {
		CmPromotionVO vo = lock(promoNo);
		String aftStatCd = CmPromotionFlow.RULE.next("hold", vo.getStatCd());
		requireReason(reasonCn, "보류");
		changeStatus(vo, "hold", aftStatCd, user, reasonCn);
	}

	@Override
	public void complete(String promoNo, LoginVO user, String reasonCn) throws Exception {
		CmPromotionVO vo = lock(promoNo);
		String aftStatCd = CmPromotionFlow.RULE.next("complete", vo.getStatCd());
		checkDetailSum(vo);
		checkMonthOpen(vo);
		if (cmPromotionProcMapper.selectPendingAprvCnt(promoNo) > 0) {
			throw new BizRuleException("결재가 끝나지 않은 건입니다.");
		}
		changeStatus(vo, "complete", aftStatCd, user, reasonCn);
	}

	@Override
	public void close(String promoNo, LoginVO user, String reasonCn) throws Exception {
		CmPromotionVO vo = lock(promoNo);
		String aftStatCd = CmPromotionFlow.RULE.next("close", vo.getStatCd());
		changeStatus(vo, "close", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private CmPromotionVO lock(String promoNo) throws Exception {
		CmPromotionVO vo = cmPromotionProcMapper.selectForUpdate(promoNo);
		if (vo == null) {
			throw new BizRuleException("시책 정보가 없습니다. 번호: " + promoNo);
		}
		return vo;
	}

	private void changeStatus(CmPromotionVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("promoNo", vo.getPromoNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (cmPromotionProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "시책", vo.getPromoNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(CmPromotionVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		CmPromotionHistVO row = new CmPromotionHistVO();
		row.setPromoNo(vo.getPromoNo());
		row.setHistSeq(String.valueOf(cmPromotionProcMapper.selectNextHistSeq(vo.getPromoNo())));
		row.setPromoNm(vo.getPromoNm());
		row.setMinPremAmt(vo.getMinPremAmt());
		row.setChgTypeCd(CmPromotionFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(CmPromotionFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(CmPromotionFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		cmPromotionHistMapper.registCmPromotionHist(row);
	}

	@Override
	public List<?> retrieveHistory(String promoNo) throws Exception {
		return cmPromotionProcMapper.selectHistory(promoNo);
	}

	private void registApproval(CmPromotionVO vo, LoginVO user, String opinionCn) throws Exception {
		CmPromotionAprvVO row = new CmPromotionAprvVO();
		row.setPromoNo(vo.getPromoNo());
		row.setAprvSeq(String.valueOf(cmPromotionProcMapper.selectNextAprvSeq(vo.getPromoNo())));
		row.setPromoNm(vo.getPromoNm());
		row.setMinPremAmt(vo.getMinPremAmt());
		row.setAprvStepCd("01");
		row.setReqUserId(user.getUserId());
		row.setReqDt(DtUtil.today());
		row.setAprvStatCd("01");
		row.setAprvOpinionCn(opinionCn);
		row.setDeputyYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		cmPromotionAprvMapper.registCmPromotionAprv(row);
	}

	/** 대기 중인 결재를 승인(02)/반려(03)로 바꾼다. */
	private void decide(String promoNo, String aprvStatCd, LoginVO user, String opinionCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("promoNo", promoNo);
		param.put("aprvStatCd", aprvStatCd);
		param.put("userId", user.getUserId());
		param.put("userNm", user.getUserNm());
		param.put("aprvDt", DtUtil.now());
		param.put("opinionCn", opinionCn);
		if (cmPromotionProcMapper.updateApproval(param) == 0) {
			throw new BizRuleException("대기 중인 결재가 없습니다.");
		}
	}

	@Override
	public void requestApproval(String promoNo, LoginVO user, String opinionCn) throws Exception {
		CmPromotionVO vo = lock(promoNo);
		if (cmPromotionProcMapper.selectPendingAprvCnt(promoNo) > 0) {
			throw new BizRuleException("이미 결재 진행 중입니다.");
		}
		registApproval(vo, user, opinionCn);
	}

	@Override
	public void decideApproval(String promoNo, boolean approved, LoginVO user, String opinionCn) throws Exception {
		lock(promoNo);
		if (user.getUserId().equals(cmPromotionProcMapper.selectAprvRequester(promoNo))) {
			throw new BizRuleException("본인이 올린 결재는 직접 처리할 수 없습니다.");
		}
		if (!approved) {
			requireReason(opinionCn, "반려");
		}
		decide(promoNo, approved ? "02" : "03", user, opinionCn);
	}

	/** 상세가 등록된 건은 상세금액 합계가 최소보험료금액과 같아야 한다. */
	private void checkDetailSum(CmPromotionVO vo) throws Exception {
		BigDecimal sum = cmPromotionProcMapper.selectDetailSum(vo.getPromoNo());
		if (sum != null && sum.compareTo(AmtUtil.toDec(vo.getMinPremAmt())) != 0) {
			throw new BizRuleException("상세금액 합계가 최소보험료금액과 다릅니다. 상세 " + AmtUtil.format(sum.toPlainString()) + ", 최소보험료금액 "
					+ AmtUtil.format(vo.getMinPremAmt()));
		}
	}

	/** 마감된 월의 건은 확정할 수 없다. */
	private void checkMonthOpen(CmPromotionVO vo) throws Exception {
		String ym = vo.getApplyStartDt().substring(0, 6);
		if (cmPromotionProcMapper.selectClosedCnt(ym) > 0) {
			throw new BizRuleException(ym + " 월은 이미 마감되었습니다.");
		}
	}

	@Override
	public int closeMonth(String closeYm, LoginVO user) throws Exception {
		if (!DtUtil.isYm(closeYm)) {
			throw new BizRuleException("마감년월이 올바르지 않습니다. " + closeYm);
		}
		if (cmPromotionProcMapper.selectClosedCnt(closeYm) > 0) {
			throw new BizRuleException(closeYm + " 월은 이미 마감되었습니다.");
		}
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("closeYm", closeYm);
		param.put("befYm", DtUtil.addYm(closeYm, -1));
		param.put("userId", user.getUserId());
		param.put("closeDt", DtUtil.today());
		param.put("reopenCnt", cmPromotionProcMapper.selectReopenCnt(closeYm));
		cmPromotionProcMapper.deleteMonCls(closeYm);
		return cmPromotionProcMapper.insertMonCls(param);
	}

	@Override
	public void reopenMonth(String closeYm, LoginVO user) throws Exception {
		if (cmPromotionProcMapper.selectClosedCnt(DtUtil.addYm(closeYm, 1)) > 0) {
			throw new BizRuleException("다음 월이 마감되어 있어 " + closeYm + " 월을 풀 수 없습니다.");
		}
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("closeYm", closeYm);
		param.put("userId", user.getUserId());
		if (cmPromotionProcMapper.updateMonClsReopen(param) == 0) {
			throw new BizRuleException(closeYm + " 월은 마감되지 않았습니다.");
		}
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return cmPromotionProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<CmPromotionVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", CmPromotionFlow.openStates());
		return cmPromotionProcMapper.selectOverdue(param);
	}

	@Override
	public List<CmPromotionVO> retrieveForExport(String stdDt) throws Exception {
		return cmPromotionProcMapper.selectForExport(stdDt);
	}
}
