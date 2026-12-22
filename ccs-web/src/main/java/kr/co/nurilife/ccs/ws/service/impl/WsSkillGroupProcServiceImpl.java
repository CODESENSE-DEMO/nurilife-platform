package kr.co.nurilife.ccs.ws.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ws.service.WsSkillGroupCrctVO;
import kr.co.nurilife.ccs.ws.service.WsSkillGroupFlow;
import kr.co.nurilife.ccs.ws.service.WsSkillGroupHistVO;
import kr.co.nurilife.ccs.ws.service.WsSkillGroupProcService;
import kr.co.nurilife.ccs.ws.service.WsSkillGroupVO;
import kr.co.nurilife.ccs.ws.service.WsSkillGroupValidator;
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
 * @Class Name : WsSkillGroupProcServiceImpl.java
 * @Description : 스킬그룹 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.16     장혜린         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (장혜린)
 * @since 2013.09.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("wsSkillGroupProcService")
public class WsSkillGroupProcServiceImpl extends EgovAbstractServiceImpl implements WsSkillGroupProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(WsSkillGroupProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 7;

	/** WsSkillGroupProcMapper */
	@Resource(name = "wsSkillGroupProcMapper")
	private WsSkillGroupProcMapper wsSkillGroupProcMapper;

	/** WsSkillGroupHistDAO */
	@Resource(name = "wsSkillGroupHistDAO")
	private WsSkillGroupHistDAO wsSkillGroupHistDAO;

	/** WsSkillGroupCrctDAO */
	@Resource(name = "wsSkillGroupCrctDAO")
	private WsSkillGroupCrctDAO wsSkillGroupCrctDAO;

	@Override
	public void allocate(String skillNo, LoginVO user, String reasonCn) throws Exception {
		WsSkillGroupVO vo = lock(skillNo);
		String aftStatCd = WsSkillGroupFlow.RULE.next("allocate", vo.getStatCd());
		WsSkillGroupValidator.check(vo);
		changeStatus(vo, "allocate", aftStatCd, user, reasonCn);
	}

	@Override
	public void begin(String skillNo, LoginVO user, String reasonCn) throws Exception {
		WsSkillGroupVO vo = lock(skillNo);
		String aftStatCd = WsSkillGroupFlow.RULE.next("begin", vo.getStatCd());
		changeStatus(vo, "begin", aftStatCd, user, reasonCn);
	}

	@Override
	public void transfer(String skillNo, LoginVO user, String reasonCn) throws Exception {
		WsSkillGroupVO vo = lock(skillNo);
		String aftStatCd = WsSkillGroupFlow.RULE.next("transfer", vo.getStatCd());
		requireReason(reasonCn, "이관");
		changeStatus(vo, "transfer", aftStatCd, user, reasonCn);
	}

	@Override
	public void finish(String skillNo, LoginVO user, String reasonCn) throws Exception {
		WsSkillGroupVO vo = lock(skillNo);
		String aftStatCd = WsSkillGroupFlow.RULE.next("finish", vo.getStatCd());
		changeStatus(vo, "finish", aftStatCd, user, reasonCn);
	}

	@Override
	public void terminate(String skillNo, LoginVO user, String reasonCn) throws Exception {
		WsSkillGroupVO vo = lock(skillNo);
		String aftStatCd = WsSkillGroupFlow.RULE.next("terminate", vo.getStatCd());
		changeStatus(vo, "terminate", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private WsSkillGroupVO lock(String skillNo) throws Exception {
		WsSkillGroupVO vo = wsSkillGroupProcMapper.selectForUpdate(skillNo);
		if (vo == null) {
			throw new BizRuleException("스킬그룹 정보가 없습니다. 번호: " + skillNo);
		}
		return vo;
	}

	private void changeStatus(WsSkillGroupVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("skillNo", vo.getSkillNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (wsSkillGroupProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "스킬그룹", vo.getSkillNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(WsSkillGroupVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		WsSkillGroupHistVO row = new WsSkillGroupHistVO();
		row.setSkillNo(vo.getSkillNo());
		row.setHistSeq(String.valueOf(wsSkillGroupProcMapper.selectNextHistSeq(vo.getSkillNo())));
		row.setSkillNm(vo.getSkillNm());
		row.setApplyDt(vo.getApplyDt());
		row.setChgTypeCd(WsSkillGroupFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(WsSkillGroupFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(WsSkillGroupFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		wsSkillGroupHistDAO.insertWsSkillGroupHist(row);
	}

	@Override
	public List<?> retrieveHistory(String skillNo) throws Exception {
		return wsSkillGroupProcMapper.selectHistory(skillNo);
	}

	@Override
	public int summarizeDaily(String stdDt, String jobRunNo) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("stdDt", stdDt);
		param.put("befDt", DtUtil.addDays(stdDt, -1));
		param.put("monthStartDt", stdDt.substring(0, 6) + "01");
		param.put("jobRunNo", jobRunNo);
		wsSkillGroupProcMapper.deleteDaySum(stdDt);
		return wsSkillGroupProcMapper.insertDaySum(param);
	}

	@Override
	public void correct(String skillNo, String aftValue, String reasonCn, LoginVO user) throws Exception {
		requireReason(reasonCn, "정정");
		WsSkillGroupVO vo = lock(skillNo);
		WsSkillGroupCrctVO row = new WsSkillGroupCrctVO();
		row.setSkillNo(skillNo);
		row.setCrctSeq(String.valueOf(wsSkillGroupProcMapper.selectNextCrctSeq(skillNo)));
		row.setSkillNm(vo.getSkillNm());
		row.setApplyDt(vo.getApplyDt());
		row.setCrctTypeCd("01");
		row.setCrctItemNm("스킬명");
		row.setBefCrctCn(vo.getSkillNm());
		row.setAftCrctCn(aftValue);
		row.setCrctReasonCn(reasonCn);
		row.setCrctUserId(user.getUserId());
		row.setCrctDt(DtUtil.today());
		row.setAprvYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());

		// 바꾼 값이 업무 규칙에 맞는지 확인한 뒤 반영
		vo.setSkillNm(aftValue);
		WsSkillGroupValidator.check(vo);
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("skillNo", skillNo);
		param.put("aftValue", aftValue);
		param.put("userId", user.getUserId());
		wsSkillGroupProcMapper.updateCorrectValue(param);
		wsSkillGroupCrctDAO.insertWsSkillGroupCrct(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return wsSkillGroupProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<WsSkillGroupVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", WsSkillGroupFlow.openStates());
		return wsSkillGroupProcMapper.selectOverdue(param);
	}

	@Override
	public List<WsSkillGroupVO> retrieveForExport(String stdDt) throws Exception {
		return wsSkillGroupProcMapper.selectForExport(stdDt);
	}
}
