package kr.co.nurilife.dws.rp.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.dws.rp.service.RpSubscriptionErrVO;
import kr.co.nurilife.dws.rp.service.RpSubscriptionFlow;
import kr.co.nurilife.dws.rp.service.RpSubscriptionHistVO;
import kr.co.nurilife.dws.rp.service.RpSubscriptionNotiVO;
import kr.co.nurilife.dws.rp.service.RpSubscriptionProcService;
import kr.co.nurilife.dws.rp.service.RpSubscriptionVO;
import kr.co.nurilife.dws.rp.service.RpSubscriptionValidator;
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
 * @Class Name : RpSubscriptionProcServiceImpl.java
 * @Description : 보고서구독 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.20     장혜린         최초생성
 * @ 2018.06.08     오지은         CSR-2018-0801 신규 상품 대응
 * @ 2020.07.20     박지영         CSR-2020-0858 개인정보 마스킹 적용
 * @ 2020.07.25     한승우         CSR-2020-0029 화면 항목 변경
 * @ 2020.11.23     박지영         CSR-2020-0658 권한 체크 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (장혜린)
 * @since 2017.01.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rpSubscriptionProcService")
public class RpSubscriptionProcServiceImpl extends EgovAbstractServiceImpl implements RpSubscriptionProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RpSubscriptionProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 2;

	/** 오류내용 저장 최대 길이 (2000바이트, 한글 기준) */
	private static final int MAX_ERR_LEN = 1000;

	/** RpSubscriptionProcMapper */
	@Resource(name = "rpSubscriptionProcMapper")
	private RpSubscriptionProcMapper rpSubscriptionProcMapper;

	/** RpSubscriptionHistMapper */
	@Resource(name = "rpSubscriptionHistMapper")
	private RpSubscriptionHistMapper rpSubscriptionHistMapper;

	/** RpSubscriptionNotiMapper */
	@Resource(name = "rpSubscriptionNotiMapper")
	private RpSubscriptionNotiMapper rpSubscriptionNotiMapper;

	/** RpSubscriptionErrMapper */
	@Resource(name = "rpSubscriptionErrMapper")
	private RpSubscriptionErrMapper rpSubscriptionErrMapper;

	@Override
	public void extract(String subscNo, LoginVO user, String reasonCn) throws Exception {
		RpSubscriptionVO vo = lock(subscNo);
		String aftStatCd = RpSubscriptionFlow.RULE.next("extract", vo.getStatCd());
		RpSubscriptionValidator.check(vo);
		changeStatus(vo, "extract", aftStatCd, user, reasonCn);
	}

	@Override
	public void cleanse(String subscNo, LoginVO user, String reasonCn) throws Exception {
		RpSubscriptionVO vo = lock(subscNo);
		String aftStatCd = RpSubscriptionFlow.RULE.next("cleanse", vo.getStatCd());
		changeStatus(vo, "cleanse", aftStatCd, user, reasonCn);
	}

	@Override
	public void load(String subscNo, LoginVO user, String reasonCn) throws Exception {
		RpSubscriptionVO vo = lock(subscNo);
		String aftStatCd = RpSubscriptionFlow.RULE.next("load", vo.getStatCd());
		changeStatus(vo, "load", aftStatCd, user, reasonCn);
	}

	@Override
	public void verify(String subscNo, LoginVO user, String reasonCn) throws Exception {
		RpSubscriptionVO vo = lock(subscNo);
		String aftStatCd = RpSubscriptionFlow.RULE.next("verify", vo.getStatCd());
		changeStatus(vo, "verify", aftStatCd, user, reasonCn);
	}

	@Override
	public void fail(String subscNo, LoginVO user, String reasonCn) throws Exception {
		RpSubscriptionVO vo = lock(subscNo);
		String aftStatCd = RpSubscriptionFlow.RULE.next("fail", vo.getStatCd());
		requireReason(reasonCn, "오류처리");
		changeStatus(vo, "fail", aftStatCd, user, reasonCn);
		registError(vo, "FLOW", reasonCn, user);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private RpSubscriptionVO lock(String subscNo) throws Exception {
		RpSubscriptionVO vo = rpSubscriptionProcMapper.selectForUpdate(subscNo);
		if (vo == null) {
			throw new BizRuleException("보고서구독 정보가 없습니다. 번호: " + subscNo);
		}
		return vo;
	}

	private void changeStatus(RpSubscriptionVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("subscNo", vo.getSubscNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (rpSubscriptionProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		registNotice(vo, action, aftStatCd, user);
		LOGGER.info("{} {} : {} -> {} by {}", "보고서구독", vo.getSubscNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(RpSubscriptionVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		RpSubscriptionHistVO row = new RpSubscriptionHistVO();
		row.setSubscNo(vo.getSubscNo());
		row.setHistSeq(String.valueOf(rpSubscriptionProcMapper.selectNextHistSeq(vo.getSubscNo())));
		row.setUserNm(vo.getUserNm());
		row.setStartDt(vo.getStartDt());
		row.setChgTypeCd(RpSubscriptionFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(RpSubscriptionFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(RpSubscriptionFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		rpSubscriptionHistMapper.registRpSubscriptionHist(row);
	}

	@Override
	public List<?> retrieveHistory(String subscNo) throws Exception {
		return rpSubscriptionProcMapper.selectHistory(subscNo);
	}

	/** 직전 처리자에게 결과를 알린다. 본인이 처리한 건은 보내지 않는다. */
	private void registNotice(RpSubscriptionVO vo, String action, String aftStatCd, LoginVO user) throws Exception {
		if (ValidUtil.isEmpty(vo.getProcUserId()) || vo.getProcUserId().equals(user.getUserId())) {
			return;
		}
		RpSubscriptionNotiVO row = new RpSubscriptionNotiVO();
		row.setSubscNo(vo.getSubscNo());
		row.setNotiSeq(String.valueOf(rpSubscriptionProcMapper.selectNextNotiSeq(vo.getSubscNo())));
		row.setUserNm(vo.getUserNm());
		row.setStartDt(vo.getStartDt());
		row.setNotiChannelCd("01");
		row.setNotiTypeCd(RpSubscriptionFlow.actionCode(action));
		row.setRecvUserId(vo.getProcUserId());
		row.setNotiTitleNm("[보고서구독] " + RpSubscriptionFlow.actionName(action));
		row.setNotiCn(vo.getSubscNo() + " 건이 " + RpSubscriptionFlow.RULE.stateName(aftStatCd) + " 상태로 바뀌었습니다.");
		row.setSendDt(DtUtil.now());
		row.setReadYn("N");
		row.setSendResultCd("01");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		rpSubscriptionNotiMapper.registRpSubscriptionNoti(row);
	}

	@Override
	public int summarizeDaily(String stdDt, String jobRunNo) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("stdDt", stdDt);
		param.put("befDt", DtUtil.addDays(stdDt, -1));
		param.put("monthStartDt", stdDt.substring(0, 6) + "01");
		param.put("jobRunNo", jobRunNo);
		rpSubscriptionProcMapper.deleteDaySum(stdDt);
		return rpSubscriptionProcMapper.insertDaySum(param);
	}

	@Override
	public void recordError(String subscNo, String errCd, String errCn, LoginVO user) throws Exception {
		registError(lock(subscNo), errCd, errCn, user);
	}

	private void registError(RpSubscriptionVO vo, String errCd, String errCn, LoginVO user) throws Exception {
		RpSubscriptionErrVO row = new RpSubscriptionErrVO();
		row.setSubscNo(vo.getSubscNo());
		row.setErrSeq(String.valueOf(rpSubscriptionProcMapper.selectNextErrSeq(vo.getSubscNo())));
		row.setUserNm(vo.getUserNm());
		row.setStartDt(vo.getStartDt());
		row.setErrCd(errCd);
		row.setErrStepCd(vo.getStatCd());
		row.setErrNm("보고서구독 처리 오류");
		row.setErrCn(errCn != null && errCn.length() > MAX_ERR_LEN ? errCn.substring(0, MAX_ERR_LEN) : errCn);
		row.setErrDt(DtUtil.now());
		row.setRetryCnt("0");
		row.setResolveYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		rpSubscriptionErrMapper.registRpSubscriptionErr(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return rpSubscriptionProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<RpSubscriptionVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", RpSubscriptionFlow.openStates());
		return rpSubscriptionProcMapper.selectOverdue(param);
	}

	@Override
	public List<RpSubscriptionVO> retrieveForExport(String stdDt) throws Exception {
		return rpSubscriptionProcMapper.selectForExport(stdDt);
	}
}
