package kr.co.nurilife.sfa.ld.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ld.service.LdReferralCrctVO;
import kr.co.nurilife.sfa.ld.service.LdReferralFlow;
import kr.co.nurilife.sfa.ld.service.LdReferralHistVO;
import kr.co.nurilife.sfa.ld.service.LdReferralNotiVO;
import kr.co.nurilife.sfa.ld.service.LdReferralProcService;
import kr.co.nurilife.sfa.ld.service.LdReferralVO;
import kr.co.nurilife.sfa.ld.service.LdReferralValidator;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.util.ValidUtil;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : LdReferralProcServiceImpl.java
 * @Description : 소개 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.07     서준호         최초생성
 * @ 2024.08.09     강민호         CSR-2024-0614 불필요 로그 정리
 * @ 2024.11.27     강민호         CSR-2024-0552 신규 상품 대응
 *
 * @author 누리생명 영업지원시스템 개발팀 (서준호)
 * @since 2015.07.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ldReferralProcService")
public class LdReferralProcServiceImpl extends EgovAbstractServiceImpl implements LdReferralProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(LdReferralProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 14;

	/** LdReferralProcMapper */
	@Resource(name = "ldReferralProcMapper")
	private LdReferralProcMapper ldReferralProcMapper;

	/** LdReferralHistMapper */
	@Resource(name = "ldReferralHistMapper")
	private LdReferralHistMapper ldReferralHistMapper;

	/** LdReferralNotiMapper */
	@Resource(name = "ldReferralNotiMapper")
	private LdReferralNotiMapper ldReferralNotiMapper;

	/** LdReferralCrctMapper */
	@Resource(name = "ldReferralCrctMapper")
	private LdReferralCrctMapper ldReferralCrctMapper;

	@Override
	public void assign(String referNo, LoginVO user, String reasonCn) throws Exception {
		LdReferralVO vo = lock(referNo);
		String aftStatCd = LdReferralFlow.RULE.next("assign", vo.getStatCd());
		LdReferralValidator.check(vo);
		changeStatus(vo, "assign", aftStatCd, user, reasonCn);
	}

	@Override
	public void start(String referNo, LoginVO user, String reasonCn) throws Exception {
		LdReferralVO vo = lock(referNo);
		String aftStatCd = LdReferralFlow.RULE.next("start", vo.getStatCd());
		changeStatus(vo, "start", aftStatCd, user, reasonCn);
	}

	@Override
	public void hold(String referNo, LoginVO user, String reasonCn) throws Exception {
		LdReferralVO vo = lock(referNo);
		String aftStatCd = LdReferralFlow.RULE.next("hold", vo.getStatCd());
		requireReason(reasonCn, "보류");
		changeStatus(vo, "hold", aftStatCd, user, reasonCn);
	}

	@Override
	public void complete(String referNo, LoginVO user, String reasonCn) throws Exception {
		LdReferralVO vo = lock(referNo);
		String aftStatCd = LdReferralFlow.RULE.next("complete", vo.getStatCd());
		changeStatus(vo, "complete", aftStatCd, user, reasonCn);
	}

	@Override
	public void close(String referNo, LoginVO user, String reasonCn) throws Exception {
		LdReferralVO vo = lock(referNo);
		String aftStatCd = LdReferralFlow.RULE.next("close", vo.getStatCd());
		changeStatus(vo, "close", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private LdReferralVO lock(String referNo) throws Exception {
		LdReferralVO vo = ldReferralProcMapper.selectForUpdate(referNo);
		if (vo == null) {
			throw new BizRuleException("소개 정보가 없습니다. 번호: " + referNo);
		}
		return vo;
	}

	private void changeStatus(LdReferralVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("referNo", vo.getReferNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (ldReferralProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		registNotice(vo, action, aftStatCd, user);
		LOGGER.info("{} {} : {} -> {} by {}", "소개", vo.getReferNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(LdReferralVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		LdReferralHistVO row = new LdReferralHistVO();
		row.setReferNo(vo.getReferNo());
		row.setHistSeq(String.valueOf(ldReferralProcMapper.selectNextHistSeq(vo.getReferNo())));
		row.setReferrerNm(vo.getReferrerNm());
		row.setRewardAmt(vo.getRewardAmt());
		row.setChgTypeCd(LdReferralFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(LdReferralFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(LdReferralFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		ldReferralHistMapper.registLdReferralHist(row);
	}

	@Override
	public List<?> retrieveHistory(String referNo) throws Exception {
		return ldReferralProcMapper.selectHistory(referNo);
	}

	/** 직전 처리자에게 결과를 알린다. 본인이 처리한 건은 보내지 않는다. */
	private void registNotice(LdReferralVO vo, String action, String aftStatCd, LoginVO user) throws Exception {
		if (ValidUtil.isEmpty(vo.getProcUserId()) || vo.getProcUserId().equals(user.getUserId())) {
			return;
		}
		LdReferralNotiVO row = new LdReferralNotiVO();
		row.setReferNo(vo.getReferNo());
		row.setNotiSeq(String.valueOf(ldReferralProcMapper.selectNextNotiSeq(vo.getReferNo())));
		row.setReferrerNm(vo.getReferrerNm());
		row.setRewardAmt(vo.getRewardAmt());
		row.setNotiChannelCd("01");
		row.setNotiTypeCd(LdReferralFlow.actionCode(action));
		row.setRecvUserId(vo.getProcUserId());
		row.setNotiTitleNm("[소개] " + LdReferralFlow.actionName(action));
		row.setNotiCn(vo.getReferNo() + " 건이 " + LdReferralFlow.RULE.stateName(aftStatCd) + " 상태로 바뀌었습니다.");
		row.setSendDt(DtUtil.now());
		row.setReadYn("N");
		row.setSendResultCd("01");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		ldReferralNotiMapper.registLdReferralNoti(row);
	}

	@Override
	public int summarizeDaily(String stdDt, String jobRunNo) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("stdDt", stdDt);
		param.put("befDt", DtUtil.addDays(stdDt, -1));
		param.put("monthStartDt", stdDt.substring(0, 6) + "01");
		param.put("jobRunNo", jobRunNo);
		ldReferralProcMapper.deleteDaySum(stdDt);
		return ldReferralProcMapper.insertDaySum(param);
	}

	@Override
	public void correct(String referNo, String aftValue, String reasonCn, LoginVO user) throws Exception {
		requireReason(reasonCn, "정정");
		LdReferralVO vo = lock(referNo);
		LdReferralCrctVO row = new LdReferralCrctVO();
		row.setReferNo(referNo);
		row.setCrctSeq(String.valueOf(ldReferralProcMapper.selectNextCrctSeq(referNo)));
		row.setReferrerNm(vo.getReferrerNm());
		row.setRewardAmt(vo.getRewardAmt());
		row.setCrctTypeCd("01");
		row.setCrctItemNm("사례금액");
		row.setBefCrctAmt(vo.getRewardAmt());
		row.setAftCrctAmt(aftValue);
		row.setCrctReasonCn(reasonCn);
		row.setCrctUserId(user.getUserId());
		row.setCrctDt(DtUtil.today());
		row.setAprvYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());

		// 바꾼 값이 업무 규칙에 맞는지 확인한 뒤 반영
		vo.setRewardAmt(aftValue);
		LdReferralValidator.check(vo);
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("referNo", referNo);
		param.put("aftValue", aftValue);
		param.put("userId", user.getUserId());
		ldReferralProcMapper.updateCorrectValue(param);
		ldReferralCrctMapper.registLdReferralCrct(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return ldReferralProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<LdReferralVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", LdReferralFlow.openStates());
		return ldReferralProcMapper.selectOverdue(param);
	}

	@Override
	public List<LdReferralVO> retrieveForExport(String stdDt) throws Exception {
		return ldReferralProcMapper.selectForExport(stdDt);
	}
}
