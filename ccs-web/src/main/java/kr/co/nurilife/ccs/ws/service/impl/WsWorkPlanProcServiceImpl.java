package kr.co.nurilife.ccs.ws.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ws.service.WsWorkPlanAprvVO;
import kr.co.nurilife.ccs.ws.service.WsWorkPlanFlow;
import kr.co.nurilife.ccs.ws.service.WsWorkPlanHistVO;
import kr.co.nurilife.ccs.ws.service.WsWorkPlanProcService;
import kr.co.nurilife.ccs.ws.service.WsWorkPlanVO;
import kr.co.nurilife.ccs.ws.service.WsWorkPlanValidator;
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
 * @Class Name : WsWorkPlanProcServiceImpl.java
 * @Description : 근무계획 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.25     조은비         최초생성
 * @ 2014.07.20     서준호         CSR-2014-0167 신규 상품 대응
 * @ 2016.04.05     오지은         CSR-2016-0445 검색조건 기본값 변경
 * @ 2021.01.24     권혁진         CSR-2021-0038 컬럼 추가에 따른 수정
 * @ 2022.04.21     장혜린         CSR-2022-0082 신규 상품 대응
 *
 * @author 누리생명 콜센터시스템 개발팀 (조은비)
 * @since 2013.09.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("wsWorkPlanProcService")
public class WsWorkPlanProcServiceImpl extends EgovAbstractServiceImpl implements WsWorkPlanProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(WsWorkPlanProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 7;

	/** WsWorkPlanProcMapper */
	@Resource(name = "wsWorkPlanProcMapper")
	private WsWorkPlanProcMapper wsWorkPlanProcMapper;

	/** WsWorkPlanHistDAO */
	@Resource(name = "wsWorkPlanHistDAO")
	private WsWorkPlanHistDAO wsWorkPlanHistDAO;

	/** WsWorkPlanAprvDAO */
	@Resource(name = "wsWorkPlanAprvDAO")
	private WsWorkPlanAprvDAO wsWorkPlanAprvDAO;

	@Override
	public void allocate(String workPlanNo, LoginVO user, String reasonCn) throws Exception {
		WsWorkPlanVO vo = lock(workPlanNo);
		String aftStatCd = WsWorkPlanFlow.RULE.next("allocate", vo.getStatCd());
		WsWorkPlanValidator.check(vo);
		changeStatus(vo, "allocate", aftStatCd, user, reasonCn);
	}

	@Override
	public void begin(String workPlanNo, LoginVO user, String reasonCn) throws Exception {
		WsWorkPlanVO vo = lock(workPlanNo);
		String aftStatCd = WsWorkPlanFlow.RULE.next("begin", vo.getStatCd());
		changeStatus(vo, "begin", aftStatCd, user, reasonCn);
	}

	@Override
	public void transfer(String workPlanNo, LoginVO user, String reasonCn) throws Exception {
		WsWorkPlanVO vo = lock(workPlanNo);
		String aftStatCd = WsWorkPlanFlow.RULE.next("transfer", vo.getStatCd());
		requireReason(reasonCn, "이관");
		changeStatus(vo, "transfer", aftStatCd, user, reasonCn);
	}

	@Override
	public void finish(String workPlanNo, LoginVO user, String reasonCn) throws Exception {
		WsWorkPlanVO vo = lock(workPlanNo);
		String aftStatCd = WsWorkPlanFlow.RULE.next("finish", vo.getStatCd());
		if (wsWorkPlanProcMapper.selectPendingAprvCnt(workPlanNo) > 0) {
			throw new BizRuleException("결재가 끝나지 않은 건입니다.");
		}
		changeStatus(vo, "finish", aftStatCd, user, reasonCn);
	}

	@Override
	public void terminate(String workPlanNo, LoginVO user, String reasonCn) throws Exception {
		WsWorkPlanVO vo = lock(workPlanNo);
		String aftStatCd = WsWorkPlanFlow.RULE.next("terminate", vo.getStatCd());
		changeStatus(vo, "terminate", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private WsWorkPlanVO lock(String workPlanNo) throws Exception {
		WsWorkPlanVO vo = wsWorkPlanProcMapper.selectForUpdate(workPlanNo);
		if (vo == null) {
			throw new BizRuleException("근무계획 정보가 없습니다. 번호: " + workPlanNo);
		}
		return vo;
	}

	private void changeStatus(WsWorkPlanVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("workPlanNo", vo.getWorkPlanNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (wsWorkPlanProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "근무계획", vo.getWorkPlanNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(WsWorkPlanVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		WsWorkPlanHistVO row = new WsWorkPlanHistVO();
		row.setWorkPlanNo(vo.getWorkPlanNo());
		row.setHistSeq(String.valueOf(wsWorkPlanProcMapper.selectNextHistSeq(vo.getWorkPlanNo())));
		row.setAgentNm(vo.getAgentNm());
		row.setWorkDt(vo.getWorkDt());
		row.setChgTypeCd(WsWorkPlanFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(WsWorkPlanFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(WsWorkPlanFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		wsWorkPlanHistDAO.insertWsWorkPlanHist(row);
	}

	@Override
	public List<?> retrieveHistory(String workPlanNo) throws Exception {
		return wsWorkPlanProcMapper.selectHistory(workPlanNo);
	}

	private void registApproval(WsWorkPlanVO vo, LoginVO user, String opinionCn) throws Exception {
		WsWorkPlanAprvVO row = new WsWorkPlanAprvVO();
		row.setWorkPlanNo(vo.getWorkPlanNo());
		row.setAprvSeq(String.valueOf(wsWorkPlanProcMapper.selectNextAprvSeq(vo.getWorkPlanNo())));
		row.setAgentNm(vo.getAgentNm());
		row.setWorkDt(vo.getWorkDt());
		row.setAprvStepCd("01");
		row.setReqUserId(user.getUserId());
		row.setReqDt(DtUtil.today());
		row.setAprvStatCd("01");
		row.setAprvOpinionCn(opinionCn);
		row.setDeputyYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		wsWorkPlanAprvDAO.insertWsWorkPlanAprv(row);
	}

	/** 대기 중인 결재를 승인(02)/반려(03)로 바꾼다. */
	private void decide(String workPlanNo, String aprvStatCd, LoginVO user, String opinionCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("workPlanNo", workPlanNo);
		param.put("aprvStatCd", aprvStatCd);
		param.put("userId", user.getUserId());
		param.put("userNm", user.getUserNm());
		param.put("aprvDt", DtUtil.now());
		param.put("opinionCn", opinionCn);
		if (wsWorkPlanProcMapper.updateApproval(param) == 0) {
			throw new BizRuleException("대기 중인 결재가 없습니다.");
		}
	}

	@Override
	public void requestApproval(String workPlanNo, LoginVO user, String opinionCn) throws Exception {
		WsWorkPlanVO vo = lock(workPlanNo);
		if (wsWorkPlanProcMapper.selectPendingAprvCnt(workPlanNo) > 0) {
			throw new BizRuleException("이미 결재 진행 중입니다.");
		}
		registApproval(vo, user, opinionCn);
	}

	@Override
	public void decideApproval(String workPlanNo, boolean approved, LoginVO user, String opinionCn) throws Exception {
		lock(workPlanNo);
		if (user.getUserId().equals(wsWorkPlanProcMapper.selectAprvRequester(workPlanNo))) {
			throw new BizRuleException("본인이 올린 결재는 직접 처리할 수 없습니다.");
		}
		if (!approved) {
			requireReason(opinionCn, "반려");
		}
		decide(workPlanNo, approved ? "02" : "03", user, opinionCn);
	}

	@Override
	public int summarizeDaily(String stdDt, String jobRunNo) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("stdDt", stdDt);
		param.put("befDt", DtUtil.addDays(stdDt, -1));
		param.put("monthStartDt", stdDt.substring(0, 6) + "01");
		param.put("jobRunNo", jobRunNo);
		wsWorkPlanProcMapper.deleteDaySum(stdDt);
		return wsWorkPlanProcMapper.insertDaySum(param);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return wsWorkPlanProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<WsWorkPlanVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", WsWorkPlanFlow.openStates());
		return wsWorkPlanProcMapper.selectOverdue(param);
	}

	@Override
	public List<WsWorkPlanVO> retrieveForExport(String stdDt) throws Exception {
		return wsWorkPlanProcMapper.selectForExport(stdDt);
	}
}
