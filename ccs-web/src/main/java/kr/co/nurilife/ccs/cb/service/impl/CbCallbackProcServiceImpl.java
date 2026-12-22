package kr.co.nurilife.ccs.cb.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.cb.service.CbCallbackFlow;
import kr.co.nurilife.ccs.cb.service.CbCallbackHistVO;
import kr.co.nurilife.ccs.cb.service.CbCallbackNotiVO;
import kr.co.nurilife.ccs.cb.service.CbCallbackProcService;
import kr.co.nurilife.ccs.cb.service.CbCallbackTrgtVO;
import kr.co.nurilife.ccs.cb.service.CbCallbackVO;
import kr.co.nurilife.ccs.cb.service.CbCallbackValidator;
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
 * @Class Name : CbCallbackProcServiceImpl.java
 * @Description : 콜백 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.09     한승우         최초생성
 * @ 2015.02.06     정수진         CSR-2015-0809 상품 개정 반영
 * @ 2018.11.01     박지영         CSR-2018-0700 금감원 지적사항 반영
 * @ 2020.05.21     장혜린         CSR-2020-0310 권한 체크 추가
 * @ 2024.10.26     오지은         CSR-2024-0355 상품 개정 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (한승우)
 * @since 2013.09.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("cbCallbackProcService")
public class CbCallbackProcServiceImpl extends EgovAbstractServiceImpl implements CbCallbackProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CbCallbackProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 7;

	/** CbCallbackProcMapper */
	@Resource(name = "cbCallbackProcMapper")
	private CbCallbackProcMapper cbCallbackProcMapper;

	/** CbCallbackHistDAO */
	@Resource(name = "cbCallbackHistDAO")
	private CbCallbackHistDAO cbCallbackHistDAO;

	/** CbCallbackNotiDAO */
	@Resource(name = "cbCallbackNotiDAO")
	private CbCallbackNotiDAO cbCallbackNotiDAO;

	@Override
	public void allocate(String callbackNo, LoginVO user, String reasonCn) throws Exception {
		CbCallbackVO vo = lock(callbackNo);
		String aftStatCd = CbCallbackFlow.RULE.next("allocate", vo.getStatCd());
		CbCallbackValidator.check(vo);
		changeStatus(vo, "allocate", aftStatCd, user, reasonCn);
	}

	@Override
	public void begin(String callbackNo, LoginVO user, String reasonCn) throws Exception {
		CbCallbackVO vo = lock(callbackNo);
		String aftStatCd = CbCallbackFlow.RULE.next("begin", vo.getStatCd());
		changeStatus(vo, "begin", aftStatCd, user, reasonCn);
	}

	@Override
	public void transfer(String callbackNo, LoginVO user, String reasonCn) throws Exception {
		CbCallbackVO vo = lock(callbackNo);
		String aftStatCd = CbCallbackFlow.RULE.next("transfer", vo.getStatCd());
		requireReason(reasonCn, "이관");
		changeStatus(vo, "transfer", aftStatCd, user, reasonCn);
	}

	@Override
	public void finish(String callbackNo, LoginVO user, String reasonCn) throws Exception {
		CbCallbackVO vo = lock(callbackNo);
		String aftStatCd = CbCallbackFlow.RULE.next("finish", vo.getStatCd());
		changeStatus(vo, "finish", aftStatCd, user, reasonCn);
	}

	@Override
	public void terminate(String callbackNo, LoginVO user, String reasonCn) throws Exception {
		CbCallbackVO vo = lock(callbackNo);
		String aftStatCd = CbCallbackFlow.RULE.next("terminate", vo.getStatCd());
		changeStatus(vo, "terminate", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private CbCallbackVO lock(String callbackNo) throws Exception {
		CbCallbackVO vo = cbCallbackProcMapper.selectForUpdate(callbackNo);
		if (vo == null) {
			throw new BizRuleException("콜백 정보가 없습니다. 번호: " + callbackNo);
		}
		return vo;
	}

	private void changeStatus(CbCallbackVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("callbackNo", vo.getCallbackNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (cbCallbackProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		registNotice(vo, action, aftStatCd, user);
		LOGGER.info("{} {} : {} -> {} by {}", "콜백", vo.getCallbackNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(CbCallbackVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		CbCallbackHistVO row = new CbCallbackHistVO();
		row.setCallbackNo(vo.getCallbackNo());
		row.setHistSeq(String.valueOf(cbCallbackProcMapper.selectNextHistSeq(vo.getCallbackNo())));
		row.setCustNm(vo.getCustNm());
		row.setReqDt(vo.getReqDt());
		row.setChgTypeCd(CbCallbackFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(CbCallbackFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(CbCallbackFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		cbCallbackHistDAO.insertCbCallbackHist(row);
	}

	@Override
	public List<?> retrieveHistory(String callbackNo) throws Exception {
		return cbCallbackProcMapper.selectHistory(callbackNo);
	}

	/** 직전 처리자에게 결과를 알린다. 본인이 처리한 건은 보내지 않는다. */
	private void registNotice(CbCallbackVO vo, String action, String aftStatCd, LoginVO user) throws Exception {
		if (ValidUtil.isEmpty(vo.getProcUserId()) || vo.getProcUserId().equals(user.getUserId())) {
			return;
		}
		CbCallbackNotiVO row = new CbCallbackNotiVO();
		row.setCallbackNo(vo.getCallbackNo());
		row.setNotiSeq(String.valueOf(cbCallbackProcMapper.selectNextNotiSeq(vo.getCallbackNo())));
		row.setCustNm(vo.getCustNm());
		row.setReqDt(vo.getReqDt());
		row.setNotiChannelCd("01");
		row.setNotiTypeCd(CbCallbackFlow.actionCode(action));
		row.setRecvUserId(vo.getProcUserId());
		row.setNotiTitleNm("[콜백] " + CbCallbackFlow.actionName(action));
		row.setNotiCn(vo.getCallbackNo() + " 건이 " + CbCallbackFlow.RULE.stateName(aftStatCd) + " 상태로 바뀌었습니다.");
		row.setSendDt(DtUtil.now());
		row.setReadYn("N");
		row.setSendResultCd("01");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		cbCallbackNotiDAO.insertCbCallbackNoti(row);
	}

	@Override
	public int summarizeDaily(String stdDt, String jobRunNo) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("stdDt", stdDt);
		param.put("befDt", DtUtil.addDays(stdDt, -1));
		param.put("monthStartDt", stdDt.substring(0, 6) + "01");
		param.put("jobRunNo", jobRunNo);
		cbCallbackProcMapper.deleteDaySum(stdDt);
		return cbCallbackProcMapper.insertDaySum(param);
	}

	@Override
	public int extractTarget(String extrDt, LoginVO user) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("extrDt", extrDt);
		param.put("userId", user.getUserId());
		cbCallbackProcMapper.deleteOpenTrgt(extrDt);
		return cbCallbackProcMapper.insertTrgt(param);
	}

	@Override
	public List<CbCallbackTrgtVO> retrieveOpenTarget(String extrDt) throws Exception {
		return cbCallbackProcMapper.selectOpenTrgt(extrDt);
	}

	@Override
	public void recordTarget(CbCallbackTrgtVO target, String procResultCd, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("extrDt", target.getExtrDt());
		param.put("trgtSeq", target.getTrgtSeq());
		param.put("procYn", "01".equals(procResultCd) ? "Y" : "N");
		param.put("procDt", DtUtil.today());
		param.put("procResultCd", procResultCd);
		param.put("reasonCn", reasonCn);
		cbCallbackProcMapper.updateTrgtResult(param);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return cbCallbackProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<CbCallbackVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", CbCallbackFlow.openStates());
		return cbCallbackProcMapper.selectOverdue(param);
	}

	@Override
	public List<CbCallbackVO> retrieveForExport(String stdDt) throws Exception {
		return cbCallbackProcMapper.selectForExport(stdDt);
	}
}
