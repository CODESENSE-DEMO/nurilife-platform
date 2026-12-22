package kr.co.nurilife.cpt.rq.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.rq.service.RqReservationErrVO;
import kr.co.nurilife.cpt.rq.service.RqReservationFlow;
import kr.co.nurilife.cpt.rq.service.RqReservationHistVO;
import kr.co.nurilife.cpt.rq.service.RqReservationNotiVO;
import kr.co.nurilife.cpt.rq.service.RqReservationProcService;
import kr.co.nurilife.cpt.rq.service.RqReservationVO;
import kr.co.nurilife.cpt.rq.service.RqReservationValidator;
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
 * @Class Name : RqReservationProcServiceImpl.java
 * @Description : 상담예약 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.07     권혁진         최초생성
 * @ 2022.07.05     서준호         CSR-2022-0345 조회조건 추가
 * @ 2024.09.09     정수진         CSR-2024-0035 정렬순서 변경
 *
 * @author 누리생명 고객포털 개발팀 (권혁진)
 * @since 2018.03.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rqReservationProcService")
public class RqReservationProcServiceImpl extends EgovAbstractServiceImpl implements RqReservationProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqReservationProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 10;

	/** 오류내용 저장 최대 길이 (2000바이트, 한글 기준) */
	private static final int MAX_ERR_LEN = 1000;

	/** RqReservationProcMapper */
	@Resource(name = "rqReservationProcMapper")
	private RqReservationProcMapper rqReservationProcMapper;

	/** RqReservationHistMapper */
	@Resource(name = "rqReservationHistMapper")
	private RqReservationHistMapper rqReservationHistMapper;

	/** RqReservationNotiMapper */
	@Resource(name = "rqReservationNotiMapper")
	private RqReservationNotiMapper rqReservationNotiMapper;

	/** RqReservationErrMapper */
	@Resource(name = "rqReservationErrMapper")
	private RqReservationErrMapper rqReservationErrMapper;

	@Override
	public void verify(String reserveNo, LoginVO user, String reasonCn) throws Exception {
		RqReservationVO vo = lock(reserveNo);
		String aftStatCd = RqReservationFlow.RULE.next("verify", vo.getStatCd());
		RqReservationValidator.check(vo);
		changeStatus(vo, "verify", aftStatCd, user, reasonCn);
	}

	@Override
	public void receive(String reserveNo, LoginVO user, String reasonCn) throws Exception {
		RqReservationVO vo = lock(reserveNo);
		String aftStatCd = RqReservationFlow.RULE.next("receive", vo.getStatCd());
		changeStatus(vo, "receive", aftStatCd, user, reasonCn);
	}

	@Override
	public void supplement(String reserveNo, LoginVO user, String reasonCn) throws Exception {
		RqReservationVO vo = lock(reserveNo);
		String aftStatCd = RqReservationFlow.RULE.next("supplement", vo.getStatCd());
		requireReason(reasonCn, "보완요청");
		changeStatus(vo, "supplement", aftStatCd, user, reasonCn);
	}

	@Override
	public void complete(String reserveNo, LoginVO user, String reasonCn) throws Exception {
		RqReservationVO vo = lock(reserveNo);
		String aftStatCd = RqReservationFlow.RULE.next("complete", vo.getStatCd());
		changeStatus(vo, "complete", aftStatCd, user, reasonCn);
	}

	@Override
	public void withdraw(String reserveNo, LoginVO user, String reasonCn) throws Exception {
		RqReservationVO vo = lock(reserveNo);
		String aftStatCd = RqReservationFlow.RULE.next("withdraw", vo.getStatCd());
		requireReason(reasonCn, "신청취소");
		changeStatus(vo, "withdraw", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private RqReservationVO lock(String reserveNo) throws Exception {
		RqReservationVO vo = rqReservationProcMapper.selectForUpdate(reserveNo);
		if (vo == null) {
			throw new BizRuleException("상담예약 정보가 없습니다. 번호: " + reserveNo);
		}
		return vo;
	}

	private void changeStatus(RqReservationVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("reserveNo", vo.getReserveNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (rqReservationProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		registNotice(vo, action, aftStatCd, user);
		LOGGER.info("{} {} : {} -> {} by {}", "상담예약", vo.getReserveNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(RqReservationVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		RqReservationHistVO row = new RqReservationHistVO();
		row.setReserveNo(vo.getReserveNo());
		row.setHistSeq(String.valueOf(rqReservationProcMapper.selectNextHistSeq(vo.getReserveNo())));
		row.setMemberNm(vo.getMemberNm());
		row.setReserveDt(vo.getReserveDt());
		row.setChgTypeCd(RqReservationFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(RqReservationFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(RqReservationFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		rqReservationHistMapper.registRqReservationHist(row);
	}

	@Override
	public List<?> retrieveHistory(String reserveNo) throws Exception {
		return rqReservationProcMapper.selectHistory(reserveNo);
	}

	/** 직전 처리자에게 결과를 알린다. 본인이 처리한 건은 보내지 않는다. */
	private void registNotice(RqReservationVO vo, String action, String aftStatCd, LoginVO user) throws Exception {
		if (ValidUtil.isEmpty(vo.getProcUserId()) || vo.getProcUserId().equals(user.getUserId())) {
			return;
		}
		RqReservationNotiVO row = new RqReservationNotiVO();
		row.setReserveNo(vo.getReserveNo());
		row.setNotiSeq(String.valueOf(rqReservationProcMapper.selectNextNotiSeq(vo.getReserveNo())));
		row.setMemberNm(vo.getMemberNm());
		row.setReserveDt(vo.getReserveDt());
		row.setNotiChannelCd("01");
		row.setNotiTypeCd(RqReservationFlow.actionCode(action));
		row.setRecvUserId(vo.getProcUserId());
		row.setNotiTitleNm("[상담예약] " + RqReservationFlow.actionName(action));
		row.setNotiCn(vo.getReserveNo() + " 건이 " + RqReservationFlow.RULE.stateName(aftStatCd) + " 상태로 바뀌었습니다.");
		row.setSendDt(DtUtil.now());
		row.setReadYn("N");
		row.setSendResultCd("01");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		rqReservationNotiMapper.registRqReservationNoti(row);
	}

	@Override
	public int summarizeDaily(String stdDt, String jobRunNo) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("stdDt", stdDt);
		param.put("befDt", DtUtil.addDays(stdDt, -1));
		param.put("monthStartDt", stdDt.substring(0, 6) + "01");
		param.put("jobRunNo", jobRunNo);
		rqReservationProcMapper.deleteDaySum(stdDt);
		return rqReservationProcMapper.insertDaySum(param);
	}

	@Override
	public void recordError(String reserveNo, String errCd, String errCn, LoginVO user) throws Exception {
		registError(lock(reserveNo), errCd, errCn, user);
	}

	private void registError(RqReservationVO vo, String errCd, String errCn, LoginVO user) throws Exception {
		RqReservationErrVO row = new RqReservationErrVO();
		row.setReserveNo(vo.getReserveNo());
		row.setErrSeq(String.valueOf(rqReservationProcMapper.selectNextErrSeq(vo.getReserveNo())));
		row.setMemberNm(vo.getMemberNm());
		row.setReserveDt(vo.getReserveDt());
		row.setErrCd(errCd);
		row.setErrStepCd(vo.getStatCd());
		row.setErrNm("상담예약 처리 오류");
		row.setErrCn(errCn != null && errCn.length() > MAX_ERR_LEN ? errCn.substring(0, MAX_ERR_LEN) : errCn);
		row.setErrDt(DtUtil.now());
		row.setRetryCnt("0");
		row.setResolveYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		rqReservationErrMapper.registRqReservationErr(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return rqReservationProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<RqReservationVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", RqReservationFlow.openStates());
		return rqReservationProcMapper.selectOverdue(param);
	}

	@Override
	public List<RqReservationVO> retrieveForExport(String stdDt) throws Exception {
		return rqReservationProcMapper.selectForExport(stdDt);
	}
}
