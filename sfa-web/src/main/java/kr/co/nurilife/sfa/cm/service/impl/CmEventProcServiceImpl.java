package kr.co.nurilife.sfa.cm.service.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.cm.service.CmEventFlow;
import kr.co.nurilife.sfa.cm.service.CmEventHistVO;
import kr.co.nurilife.sfa.cm.service.CmEventNotiVO;
import kr.co.nurilife.sfa.cm.service.CmEventProcService;
import kr.co.nurilife.sfa.cm.service.CmEventTrgtVO;
import kr.co.nurilife.sfa.cm.service.CmEventVO;
import kr.co.nurilife.sfa.cm.service.CmEventValidator;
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
 * @Class Name : CmEventProcServiceImpl.java
 * @Description : 고객이벤트 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.04     강민호         최초생성
 * @ 2020.10.06     이정민         CSR-2020-0648 불필요 로그 정리
 *
 * @author 누리생명 영업지원시스템 개발팀 (강민호)
 * @since 2015.07.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("cmEventProcService")
public class CmEventProcServiceImpl extends EgovAbstractServiceImpl implements CmEventProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CmEventProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 14;

	/** 증빙 첨부가 필요한 기준금액 */
	private static final BigDecimal ATCH_REQUIRED_AMT = new BigDecimal("3000000");

	/** CmEventProcMapper */
	@Resource(name = "cmEventProcMapper")
	private CmEventProcMapper cmEventProcMapper;

	/** CmEventHistMapper */
	@Resource(name = "cmEventHistMapper")
	private CmEventHistMapper cmEventHistMapper;

	/** CmEventNotiMapper */
	@Resource(name = "cmEventNotiMapper")
	private CmEventNotiMapper cmEventNotiMapper;

	@Override
	public void assign(String eventNo, LoginVO user, String reasonCn) throws Exception {
		CmEventVO vo = lock(eventNo);
		String aftStatCd = CmEventFlow.RULE.next("assign", vo.getStatCd());
		CmEventValidator.check(vo);
		changeStatus(vo, "assign", aftStatCd, user, reasonCn);
	}

	@Override
	public void start(String eventNo, LoginVO user, String reasonCn) throws Exception {
		CmEventVO vo = lock(eventNo);
		String aftStatCd = CmEventFlow.RULE.next("start", vo.getStatCd());
		changeStatus(vo, "start", aftStatCd, user, reasonCn);
	}

	@Override
	public void hold(String eventNo, LoginVO user, String reasonCn) throws Exception {
		CmEventVO vo = lock(eventNo);
		String aftStatCd = CmEventFlow.RULE.next("hold", vo.getStatCd());
		requireReason(reasonCn, "보류");
		changeStatus(vo, "hold", aftStatCd, user, reasonCn);
	}

	@Override
	public void complete(String eventNo, LoginVO user, String reasonCn) throws Exception {
		CmEventVO vo = lock(eventNo);
		String aftStatCd = CmEventFlow.RULE.next("complete", vo.getStatCd());
		checkAttachment(vo);
		changeStatus(vo, "complete", aftStatCd, user, reasonCn);
	}

	@Override
	public void close(String eventNo, LoginVO user, String reasonCn) throws Exception {
		CmEventVO vo = lock(eventNo);
		String aftStatCd = CmEventFlow.RULE.next("close", vo.getStatCd());
		changeStatus(vo, "close", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private CmEventVO lock(String eventNo) throws Exception {
		CmEventVO vo = cmEventProcMapper.selectForUpdate(eventNo);
		if (vo == null) {
			throw new BizRuleException("고객이벤트 정보가 없습니다. 번호: " + eventNo);
		}
		return vo;
	}

	private void changeStatus(CmEventVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("eventNo", vo.getEventNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (cmEventProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		registNotice(vo, action, aftStatCd, user);
		LOGGER.info("{} {} : {} -> {} by {}", "고객이벤트", vo.getEventNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(CmEventVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		CmEventHistVO row = new CmEventHistVO();
		row.setEventNo(vo.getEventNo());
		row.setHistSeq(String.valueOf(cmEventProcMapper.selectNextHistSeq(vo.getEventNo())));
		row.setEventNm(vo.getEventNm());
		row.setGiftAmt(vo.getGiftAmt());
		row.setChgTypeCd(CmEventFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(CmEventFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(CmEventFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		cmEventHistMapper.registCmEventHist(row);
	}

	@Override
	public List<?> retrieveHistory(String eventNo) throws Exception {
		return cmEventProcMapper.selectHistory(eventNo);
	}

	/** 직전 처리자에게 결과를 알린다. 본인이 처리한 건은 보내지 않는다. */
	private void registNotice(CmEventVO vo, String action, String aftStatCd, LoginVO user) throws Exception {
		if (ValidUtil.isEmpty(vo.getProcUserId()) || vo.getProcUserId().equals(user.getUserId())) {
			return;
		}
		CmEventNotiVO row = new CmEventNotiVO();
		row.setEventNo(vo.getEventNo());
		row.setNotiSeq(String.valueOf(cmEventProcMapper.selectNextNotiSeq(vo.getEventNo())));
		row.setEventNm(vo.getEventNm());
		row.setGiftAmt(vo.getGiftAmt());
		row.setNotiChannelCd("01");
		row.setNotiTypeCd(CmEventFlow.actionCode(action));
		row.setRecvUserId(vo.getProcUserId());
		row.setNotiTitleNm("[고객이벤트] " + CmEventFlow.actionName(action));
		row.setNotiCn(vo.getEventNo() + " 건이 " + CmEventFlow.RULE.stateName(aftStatCd) + " 상태로 바뀌었습니다.");
		row.setSendDt(DtUtil.now());
		row.setReadYn("N");
		row.setSendResultCd("01");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		cmEventNotiMapper.registCmEventNoti(row);
	}

	/** 기준금액 이상이면 증빙이 있어야 한다. */
	private void checkAttachment(CmEventVO vo) throws Exception {
		if (AmtUtil.toDec(vo.getGiftAmt()).compareTo(ATCH_REQUIRED_AMT) >= 0 && cmEventProcMapper.selectAtchCnt(vo.getEventNo()) == 0) {
			throw new BizRuleException("경품금액 " + AmtUtil.format(ATCH_REQUIRED_AMT.toPlainString()) + "원 이상은 증빙 첨부가 필요합니다.");
		}
	}

	@Override
	public int extractTarget(String extrDt, LoginVO user) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("extrDt", extrDt);
		param.put("userId", user.getUserId());
		cmEventProcMapper.deleteOpenTrgt(extrDt);
		return cmEventProcMapper.insertTrgt(param);
	}

	@Override
	public List<CmEventTrgtVO> retrieveOpenTarget(String extrDt) throws Exception {
		return cmEventProcMapper.selectOpenTrgt(extrDt);
	}

	@Override
	public void recordTarget(CmEventTrgtVO target, String procResultCd, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("extrDt", target.getExtrDt());
		param.put("trgtSeq", target.getTrgtSeq());
		param.put("procYn", "01".equals(procResultCd) ? "Y" : "N");
		param.put("procDt", DtUtil.today());
		param.put("procResultCd", procResultCd);
		param.put("reasonCn", reasonCn);
		cmEventProcMapper.updateTrgtResult(param);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return cmEventProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<CmEventVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", CmEventFlow.openStates());
		return cmEventProcMapper.selectOverdue(param);
	}

	@Override
	public List<CmEventVO> retrieveForExport(String stdDt) throws Exception {
		return cmEventProcMapper.selectForExport(stdDt);
	}
}
