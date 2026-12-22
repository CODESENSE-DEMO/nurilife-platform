package kr.co.nurilife.sfa.cm.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.cm.service.CmCampaignAprvVO;
import kr.co.nurilife.sfa.cm.service.CmCampaignFlow;
import kr.co.nurilife.sfa.cm.service.CmCampaignHistVO;
import kr.co.nurilife.sfa.cm.service.CmCampaignProcService;
import kr.co.nurilife.sfa.cm.service.CmCampaignTrgtVO;
import kr.co.nurilife.sfa.cm.service.CmCampaignVO;
import kr.co.nurilife.sfa.cm.service.CmCampaignValidator;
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
 * @Class Name : CmCampaignProcServiceImpl.java
 * @Description : 캠페인 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.17     강민호         최초생성
 * @ 2019.04.15     임재현         CSR-2019-0263 불필요 로그 정리
 * @ 2022.02.02     김성훈         CSR-2022-0572 권한 체크 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (강민호)
 * @since 2015.07.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("cmCampaignProcService")
public class CmCampaignProcServiceImpl extends EgovAbstractServiceImpl implements CmCampaignProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CmCampaignProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 14;

	/** CmCampaignProcMapper */
	@Resource(name = "cmCampaignProcMapper")
	private CmCampaignProcMapper cmCampaignProcMapper;

	/** CmCampaignHistMapper */
	@Resource(name = "cmCampaignHistMapper")
	private CmCampaignHistMapper cmCampaignHistMapper;

	/** CmCampaignAprvMapper */
	@Resource(name = "cmCampaignAprvMapper")
	private CmCampaignAprvMapper cmCampaignAprvMapper;

	@Override
	public void assign(String campNo, LoginVO user, String reasonCn) throws Exception {
		CmCampaignVO vo = lock(campNo);
		String aftStatCd = CmCampaignFlow.RULE.next("assign", vo.getStatCd());
		CmCampaignValidator.check(vo);
		changeStatus(vo, "assign", aftStatCd, user, reasonCn);
	}

	@Override
	public void start(String campNo, LoginVO user, String reasonCn) throws Exception {
		CmCampaignVO vo = lock(campNo);
		String aftStatCd = CmCampaignFlow.RULE.next("start", vo.getStatCd());
		changeStatus(vo, "start", aftStatCd, user, reasonCn);
	}

	@Override
	public void hold(String campNo, LoginVO user, String reasonCn) throws Exception {
		CmCampaignVO vo = lock(campNo);
		String aftStatCd = CmCampaignFlow.RULE.next("hold", vo.getStatCd());
		requireReason(reasonCn, "보류");
		changeStatus(vo, "hold", aftStatCd, user, reasonCn);
	}

	@Override
	public void complete(String campNo, LoginVO user, String reasonCn) throws Exception {
		CmCampaignVO vo = lock(campNo);
		String aftStatCd = CmCampaignFlow.RULE.next("complete", vo.getStatCd());
		if (cmCampaignProcMapper.selectPendingAprvCnt(campNo) > 0) {
			throw new BizRuleException("결재가 끝나지 않은 건입니다.");
		}
		changeStatus(vo, "complete", aftStatCd, user, reasonCn);
	}

	@Override
	public void close(String campNo, LoginVO user, String reasonCn) throws Exception {
		CmCampaignVO vo = lock(campNo);
		String aftStatCd = CmCampaignFlow.RULE.next("close", vo.getStatCd());
		changeStatus(vo, "close", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private CmCampaignVO lock(String campNo) throws Exception {
		CmCampaignVO vo = cmCampaignProcMapper.selectForUpdate(campNo);
		if (vo == null) {
			throw new BizRuleException("캠페인 정보가 없습니다. 번호: " + campNo);
		}
		return vo;
	}

	private void changeStatus(CmCampaignVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("campNo", vo.getCampNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (cmCampaignProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "캠페인", vo.getCampNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(CmCampaignVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		CmCampaignHistVO row = new CmCampaignHistVO();
		row.setCampNo(vo.getCampNo());
		row.setHistSeq(String.valueOf(cmCampaignProcMapper.selectNextHistSeq(vo.getCampNo())));
		row.setCampNm(vo.getCampNm());
		row.setBudgetAmt(vo.getBudgetAmt());
		row.setChgTypeCd(CmCampaignFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(CmCampaignFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(CmCampaignFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		cmCampaignHistMapper.registCmCampaignHist(row);
	}

	@Override
	public List<?> retrieveHistory(String campNo) throws Exception {
		return cmCampaignProcMapper.selectHistory(campNo);
	}

	private void registApproval(CmCampaignVO vo, LoginVO user, String opinionCn) throws Exception {
		CmCampaignAprvVO row = new CmCampaignAprvVO();
		row.setCampNo(vo.getCampNo());
		row.setAprvSeq(String.valueOf(cmCampaignProcMapper.selectNextAprvSeq(vo.getCampNo())));
		row.setCampNm(vo.getCampNm());
		row.setBudgetAmt(vo.getBudgetAmt());
		row.setAprvStepCd("01");
		row.setReqUserId(user.getUserId());
		row.setReqDt(DtUtil.today());
		row.setAprvStatCd("01");
		row.setAprvOpinionCn(opinionCn);
		row.setDeputyYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		cmCampaignAprvMapper.registCmCampaignAprv(row);
	}

	/** 대기 중인 결재를 승인(02)/반려(03)로 바꾼다. */
	private void decide(String campNo, String aprvStatCd, LoginVO user, String opinionCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("campNo", campNo);
		param.put("aprvStatCd", aprvStatCd);
		param.put("userId", user.getUserId());
		param.put("userNm", user.getUserNm());
		param.put("aprvDt", DtUtil.now());
		param.put("opinionCn", opinionCn);
		if (cmCampaignProcMapper.updateApproval(param) == 0) {
			throw new BizRuleException("대기 중인 결재가 없습니다.");
		}
	}

	@Override
	public void requestApproval(String campNo, LoginVO user, String opinionCn) throws Exception {
		CmCampaignVO vo = lock(campNo);
		if (cmCampaignProcMapper.selectPendingAprvCnt(campNo) > 0) {
			throw new BizRuleException("이미 결재 진행 중입니다.");
		}
		registApproval(vo, user, opinionCn);
	}

	@Override
	public void decideApproval(String campNo, boolean approved, LoginVO user, String opinionCn) throws Exception {
		lock(campNo);
		if (user.getUserId().equals(cmCampaignProcMapper.selectAprvRequester(campNo))) {
			throw new BizRuleException("본인이 올린 결재는 직접 처리할 수 없습니다.");
		}
		if (!approved) {
			requireReason(opinionCn, "반려");
		}
		decide(campNo, approved ? "02" : "03", user, opinionCn);
	}

	@Override
	public int summarizeDaily(String stdDt, String jobRunNo) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("stdDt", stdDt);
		param.put("befDt", DtUtil.addDays(stdDt, -1));
		param.put("monthStartDt", stdDt.substring(0, 6) + "01");
		param.put("jobRunNo", jobRunNo);
		cmCampaignProcMapper.deleteDaySum(stdDt);
		return cmCampaignProcMapper.insertDaySum(param);
	}

	@Override
	public int extractTarget(String extrDt, LoginVO user) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("extrDt", extrDt);
		param.put("userId", user.getUserId());
		cmCampaignProcMapper.deleteOpenTrgt(extrDt);
		return cmCampaignProcMapper.insertTrgt(param);
	}

	@Override
	public List<CmCampaignTrgtVO> retrieveOpenTarget(String extrDt) throws Exception {
		return cmCampaignProcMapper.selectOpenTrgt(extrDt);
	}

	@Override
	public void recordTarget(CmCampaignTrgtVO target, String procResultCd, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("extrDt", target.getExtrDt());
		param.put("trgtSeq", target.getTrgtSeq());
		param.put("procYn", "01".equals(procResultCd) ? "Y" : "N");
		param.put("procDt", DtUtil.today());
		param.put("procResultCd", procResultCd);
		param.put("reasonCn", reasonCn);
		cmCampaignProcMapper.updateTrgtResult(param);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return cmCampaignProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<CmCampaignVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", CmCampaignFlow.openStates());
		return cmCampaignProcMapper.selectOverdue(param);
	}

	@Override
	public List<CmCampaignVO> retrieveForExport(String stdDt) throws Exception {
		return cmCampaignProcMapper.selectForExport(stdDt);
	}
}
