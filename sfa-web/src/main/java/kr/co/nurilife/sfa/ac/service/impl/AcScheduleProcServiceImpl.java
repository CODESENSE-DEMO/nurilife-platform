package kr.co.nurilife.sfa.ac.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ac.service.AcScheduleErrVO;
import kr.co.nurilife.sfa.ac.service.AcScheduleFlow;
import kr.co.nurilife.sfa.ac.service.AcScheduleHistVO;
import kr.co.nurilife.sfa.ac.service.AcScheduleNotiVO;
import kr.co.nurilife.sfa.ac.service.AcScheduleProcService;
import kr.co.nurilife.sfa.ac.service.AcScheduleVO;
import kr.co.nurilife.sfa.ac.service.AcScheduleValidator;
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
 * @Class Name : AcScheduleProcServiceImpl.java
 * @Description : 영업일정 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.11     윤태식         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (윤태식)
 * @since 2015.07.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("acScheduleProcService")
public class AcScheduleProcServiceImpl extends EgovAbstractServiceImpl implements AcScheduleProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(AcScheduleProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 14;

	/** 오류내용 저장 최대 길이 (2000바이트, 한글 기준) */
	private static final int MAX_ERR_LEN = 1000;

	/** AcScheduleProcMapper */
	@Resource(name = "acScheduleProcMapper")
	private AcScheduleProcMapper acScheduleProcMapper;

	/** AcScheduleHistMapper */
	@Resource(name = "acScheduleHistMapper")
	private AcScheduleHistMapper acScheduleHistMapper;

	/** AcScheduleNotiMapper */
	@Resource(name = "acScheduleNotiMapper")
	private AcScheduleNotiMapper acScheduleNotiMapper;

	/** AcScheduleErrMapper */
	@Resource(name = "acScheduleErrMapper")
	private AcScheduleErrMapper acScheduleErrMapper;

	@Override
	public void assign(String scheduleNo, LoginVO user, String reasonCn) throws Exception {
		AcScheduleVO vo = lock(scheduleNo);
		String aftStatCd = AcScheduleFlow.RULE.next("assign", vo.getStatCd());
		AcScheduleValidator.check(vo);
		changeStatus(vo, "assign", aftStatCd, user, reasonCn);
	}

	@Override
	public void start(String scheduleNo, LoginVO user, String reasonCn) throws Exception {
		AcScheduleVO vo = lock(scheduleNo);
		String aftStatCd = AcScheduleFlow.RULE.next("start", vo.getStatCd());
		changeStatus(vo, "start", aftStatCd, user, reasonCn);
	}

	@Override
	public void hold(String scheduleNo, LoginVO user, String reasonCn) throws Exception {
		AcScheduleVO vo = lock(scheduleNo);
		String aftStatCd = AcScheduleFlow.RULE.next("hold", vo.getStatCd());
		requireReason(reasonCn, "보류");
		changeStatus(vo, "hold", aftStatCd, user, reasonCn);
	}

	@Override
	public void complete(String scheduleNo, LoginVO user, String reasonCn) throws Exception {
		AcScheduleVO vo = lock(scheduleNo);
		String aftStatCd = AcScheduleFlow.RULE.next("complete", vo.getStatCd());
		changeStatus(vo, "complete", aftStatCd, user, reasonCn);
	}

	@Override
	public void close(String scheduleNo, LoginVO user, String reasonCn) throws Exception {
		AcScheduleVO vo = lock(scheduleNo);
		String aftStatCd = AcScheduleFlow.RULE.next("close", vo.getStatCd());
		changeStatus(vo, "close", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private AcScheduleVO lock(String scheduleNo) throws Exception {
		AcScheduleVO vo = acScheduleProcMapper.selectForUpdate(scheduleNo);
		if (vo == null) {
			throw new BizRuleException("영업일정 정보가 없습니다. 번호: " + scheduleNo);
		}
		return vo;
	}

	private void changeStatus(AcScheduleVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("scheduleNo", vo.getScheduleNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (acScheduleProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		registNotice(vo, action, aftStatCd, user);
		LOGGER.info("{} {} : {} -> {} by {}", "영업일정", vo.getScheduleNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(AcScheduleVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		AcScheduleHistVO row = new AcScheduleHistVO();
		row.setScheduleNo(vo.getScheduleNo());
		row.setHistSeq(String.valueOf(acScheduleProcMapper.selectNextHistSeq(vo.getScheduleNo())));
		row.setScheduleNm(vo.getScheduleNm());
		row.setStartDt(vo.getStartDt());
		row.setChgTypeCd(AcScheduleFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(AcScheduleFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(AcScheduleFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		acScheduleHistMapper.registAcScheduleHist(row);
	}

	@Override
	public List<?> retrieveHistory(String scheduleNo) throws Exception {
		return acScheduleProcMapper.selectHistory(scheduleNo);
	}

	/** 직전 처리자에게 결과를 알린다. 본인이 처리한 건은 보내지 않는다. */
	private void registNotice(AcScheduleVO vo, String action, String aftStatCd, LoginVO user) throws Exception {
		if (ValidUtil.isEmpty(vo.getProcUserId()) || vo.getProcUserId().equals(user.getUserId())) {
			return;
		}
		AcScheduleNotiVO row = new AcScheduleNotiVO();
		row.setScheduleNo(vo.getScheduleNo());
		row.setNotiSeq(String.valueOf(acScheduleProcMapper.selectNextNotiSeq(vo.getScheduleNo())));
		row.setScheduleNm(vo.getScheduleNm());
		row.setStartDt(vo.getStartDt());
		row.setNotiChannelCd("01");
		row.setNotiTypeCd(AcScheduleFlow.actionCode(action));
		row.setRecvUserId(vo.getProcUserId());
		row.setNotiTitleNm("[영업일정] " + AcScheduleFlow.actionName(action));
		row.setNotiCn(vo.getScheduleNo() + " 건이 " + AcScheduleFlow.RULE.stateName(aftStatCd) + " 상태로 바뀌었습니다.");
		row.setSendDt(DtUtil.now());
		row.setReadYn("N");
		row.setSendResultCd("01");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		acScheduleNotiMapper.registAcScheduleNoti(row);
	}

	@Override
	public int summarizeDaily(String stdDt, String jobRunNo) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("stdDt", stdDt);
		param.put("befDt", DtUtil.addDays(stdDt, -1));
		param.put("monthStartDt", stdDt.substring(0, 6) + "01");
		param.put("jobRunNo", jobRunNo);
		acScheduleProcMapper.deleteDaySum(stdDt);
		return acScheduleProcMapper.insertDaySum(param);
	}

	@Override
	public void recordError(String scheduleNo, String errCd, String errCn, LoginVO user) throws Exception {
		registError(lock(scheduleNo), errCd, errCn, user);
	}

	private void registError(AcScheduleVO vo, String errCd, String errCn, LoginVO user) throws Exception {
		AcScheduleErrVO row = new AcScheduleErrVO();
		row.setScheduleNo(vo.getScheduleNo());
		row.setErrSeq(String.valueOf(acScheduleProcMapper.selectNextErrSeq(vo.getScheduleNo())));
		row.setScheduleNm(vo.getScheduleNm());
		row.setStartDt(vo.getStartDt());
		row.setErrCd(errCd);
		row.setErrStepCd(vo.getStatCd());
		row.setErrNm("영업일정 처리 오류");
		row.setErrCn(errCn != null && errCn.length() > MAX_ERR_LEN ? errCn.substring(0, MAX_ERR_LEN) : errCn);
		row.setErrDt(DtUtil.now());
		row.setRetryCnt("0");
		row.setResolveYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		acScheduleErrMapper.registAcScheduleErr(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return acScheduleProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<AcScheduleVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", AcScheduleFlow.openStates());
		return acScheduleProcMapper.selectOverdue(param);
	}

	@Override
	public List<AcScheduleVO> retrieveForExport(String stdDt) throws Exception {
		return acScheduleProcMapper.selectForExport(stdDt);
	}
}
