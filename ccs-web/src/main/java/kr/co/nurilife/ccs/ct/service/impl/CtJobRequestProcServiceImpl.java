package kr.co.nurilife.ccs.ct.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ct.service.CtJobRequestAprvVO;
import kr.co.nurilife.ccs.ct.service.CtJobRequestFlow;
import kr.co.nurilife.ccs.ct.service.CtJobRequestHistVO;
import kr.co.nurilife.ccs.ct.service.CtJobRequestNotiVO;
import kr.co.nurilife.ccs.ct.service.CtJobRequestProcService;
import kr.co.nurilife.ccs.ct.service.CtJobRequestTrgtVO;
import kr.co.nurilife.ccs.ct.service.CtJobRequestVO;
import kr.co.nurilife.ccs.ct.service.CtJobRequestValidator;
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
 * @Class Name : CtJobRequestProcServiceImpl.java
 * @Description : 업무의뢰 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.13     강민호         최초생성
 * @ 2014.04.17     김성훈         CSR-2014-0013 개인정보 마스킹 적용
 * @ 2016.01.28     서준호         CSR-2016-0085 검색조건 기본값 변경
 * @ 2020.06.13     장혜린         CSR-2020-0656 조회조건 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (강민호)
 * @since 2013.09.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ctJobRequestProcService")
public class CtJobRequestProcServiceImpl extends EgovAbstractServiceImpl implements CtJobRequestProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CtJobRequestProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 7;

	/** CtJobRequestProcMapper */
	@Resource(name = "ctJobRequestProcMapper")
	private CtJobRequestProcMapper ctJobRequestProcMapper;

	/** CtJobRequestHistDAO */
	@Resource(name = "ctJobRequestHistDAO")
	private CtJobRequestHistDAO ctJobRequestHistDAO;

	/** CtJobRequestAprvDAO */
	@Resource(name = "ctJobRequestAprvDAO")
	private CtJobRequestAprvDAO ctJobRequestAprvDAO;

	/** CtJobRequestNotiDAO */
	@Resource(name = "ctJobRequestNotiDAO")
	private CtJobRequestNotiDAO ctJobRequestNotiDAO;

	@Override
	public void allocate(String jobReqNo, LoginVO user, String reasonCn) throws Exception {
		CtJobRequestVO vo = lock(jobReqNo);
		String aftStatCd = CtJobRequestFlow.RULE.next("allocate", vo.getStatCd());
		CtJobRequestValidator.check(vo);
		changeStatus(vo, "allocate", aftStatCd, user, reasonCn);
	}

	@Override
	public void begin(String jobReqNo, LoginVO user, String reasonCn) throws Exception {
		CtJobRequestVO vo = lock(jobReqNo);
		String aftStatCd = CtJobRequestFlow.RULE.next("begin", vo.getStatCd());
		changeStatus(vo, "begin", aftStatCd, user, reasonCn);
	}

	@Override
	public void transfer(String jobReqNo, LoginVO user, String reasonCn) throws Exception {
		CtJobRequestVO vo = lock(jobReqNo);
		String aftStatCd = CtJobRequestFlow.RULE.next("transfer", vo.getStatCd());
		requireReason(reasonCn, "이관");
		changeStatus(vo, "transfer", aftStatCd, user, reasonCn);
	}

	@Override
	public void finish(String jobReqNo, LoginVO user, String reasonCn) throws Exception {
		CtJobRequestVO vo = lock(jobReqNo);
		String aftStatCd = CtJobRequestFlow.RULE.next("finish", vo.getStatCd());
		if (ctJobRequestProcMapper.selectPendingAprvCnt(jobReqNo) > 0) {
			throw new BizRuleException("결재가 끝나지 않은 건입니다.");
		}
		changeStatus(vo, "finish", aftStatCd, user, reasonCn);
	}

	@Override
	public void terminate(String jobReqNo, LoginVO user, String reasonCn) throws Exception {
		CtJobRequestVO vo = lock(jobReqNo);
		String aftStatCd = CtJobRequestFlow.RULE.next("terminate", vo.getStatCd());
		changeStatus(vo, "terminate", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private CtJobRequestVO lock(String jobReqNo) throws Exception {
		CtJobRequestVO vo = ctJobRequestProcMapper.selectForUpdate(jobReqNo);
		if (vo == null) {
			throw new BizRuleException("업무의뢰 정보가 없습니다. 번호: " + jobReqNo);
		}
		return vo;
	}

	private void changeStatus(CtJobRequestVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("jobReqNo", vo.getJobReqNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (ctJobRequestProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		registNotice(vo, action, aftStatCd, user);
		LOGGER.info("{} {} : {} -> {} by {}", "업무의뢰", vo.getJobReqNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(CtJobRequestVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		CtJobRequestHistVO row = new CtJobRequestHistVO();
		row.setJobReqNo(vo.getJobReqNo());
		row.setHistSeq(String.valueOf(ctJobRequestProcMapper.selectNextHistSeq(vo.getJobReqNo())));
		row.setJobReqNm(vo.getJobReqNm());
		row.setReqDt(vo.getReqDt());
		row.setChgTypeCd(CtJobRequestFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(CtJobRequestFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(CtJobRequestFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		ctJobRequestHistDAO.insertCtJobRequestHist(row);
	}

	@Override
	public List<?> retrieveHistory(String jobReqNo) throws Exception {
		return ctJobRequestProcMapper.selectHistory(jobReqNo);
	}

	/** 직전 처리자에게 결과를 알린다. 본인이 처리한 건은 보내지 않는다. */
	private void registNotice(CtJobRequestVO vo, String action, String aftStatCd, LoginVO user) throws Exception {
		if (ValidUtil.isEmpty(vo.getProcUserId()) || vo.getProcUserId().equals(user.getUserId())) {
			return;
		}
		CtJobRequestNotiVO row = new CtJobRequestNotiVO();
		row.setJobReqNo(vo.getJobReqNo());
		row.setNotiSeq(String.valueOf(ctJobRequestProcMapper.selectNextNotiSeq(vo.getJobReqNo())));
		row.setJobReqNm(vo.getJobReqNm());
		row.setReqDt(vo.getReqDt());
		row.setNotiChannelCd("01");
		row.setNotiTypeCd(CtJobRequestFlow.actionCode(action));
		row.setRecvUserId(vo.getProcUserId());
		row.setNotiTitleNm("[업무의뢰] " + CtJobRequestFlow.actionName(action));
		row.setNotiCn(vo.getJobReqNo() + " 건이 " + CtJobRequestFlow.RULE.stateName(aftStatCd) + " 상태로 바뀌었습니다.");
		row.setSendDt(DtUtil.now());
		row.setReadYn("N");
		row.setSendResultCd("01");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		ctJobRequestNotiDAO.insertCtJobRequestNoti(row);
	}

	private void registApproval(CtJobRequestVO vo, LoginVO user, String opinionCn) throws Exception {
		CtJobRequestAprvVO row = new CtJobRequestAprvVO();
		row.setJobReqNo(vo.getJobReqNo());
		row.setAprvSeq(String.valueOf(ctJobRequestProcMapper.selectNextAprvSeq(vo.getJobReqNo())));
		row.setJobReqNm(vo.getJobReqNm());
		row.setAprvStepCd("01");
		row.setReqUserId(user.getUserId());
		row.setReqDt(DtUtil.today());
		row.setAprvStatCd("01");
		row.setAprvOpinionCn(opinionCn);
		row.setDeputyYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		ctJobRequestAprvDAO.insertCtJobRequestAprv(row);
	}

	/** 대기 중인 결재를 승인(02)/반려(03)로 바꾼다. */
	private void decide(String jobReqNo, String aprvStatCd, LoginVO user, String opinionCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("jobReqNo", jobReqNo);
		param.put("aprvStatCd", aprvStatCd);
		param.put("userId", user.getUserId());
		param.put("userNm", user.getUserNm());
		param.put("aprvDt", DtUtil.now());
		param.put("opinionCn", opinionCn);
		if (ctJobRequestProcMapper.updateApproval(param) == 0) {
			throw new BizRuleException("대기 중인 결재가 없습니다.");
		}
	}

	@Override
	public void requestApproval(String jobReqNo, LoginVO user, String opinionCn) throws Exception {
		CtJobRequestVO vo = lock(jobReqNo);
		if (ctJobRequestProcMapper.selectPendingAprvCnt(jobReqNo) > 0) {
			throw new BizRuleException("이미 결재 진행 중입니다.");
		}
		registApproval(vo, user, opinionCn);
	}

	@Override
	public void decideApproval(String jobReqNo, boolean approved, LoginVO user, String opinionCn) throws Exception {
		lock(jobReqNo);
		if (user.getUserId().equals(ctJobRequestProcMapper.selectAprvRequester(jobReqNo))) {
			throw new BizRuleException("본인이 올린 결재는 직접 처리할 수 없습니다.");
		}
		if (!approved) {
			requireReason(opinionCn, "반려");
		}
		decide(jobReqNo, approved ? "02" : "03", user, opinionCn);
	}

	@Override
	public int extractTarget(String extrDt, LoginVO user) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("extrDt", extrDt);
		param.put("userId", user.getUserId());
		ctJobRequestProcMapper.deleteOpenTrgt(extrDt);
		return ctJobRequestProcMapper.insertTrgt(param);
	}

	@Override
	public List<CtJobRequestTrgtVO> retrieveOpenTarget(String extrDt) throws Exception {
		return ctJobRequestProcMapper.selectOpenTrgt(extrDt);
	}

	@Override
	public void recordTarget(CtJobRequestTrgtVO target, String procResultCd, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("extrDt", target.getExtrDt());
		param.put("trgtSeq", target.getTrgtSeq());
		param.put("procYn", "01".equals(procResultCd) ? "Y" : "N");
		param.put("procDt", DtUtil.today());
		param.put("procResultCd", procResultCd);
		param.put("reasonCn", reasonCn);
		ctJobRequestProcMapper.updateTrgtResult(param);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return ctJobRequestProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<CtJobRequestVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", CtJobRequestFlow.openStates());
		return ctJobRequestProcMapper.selectOverdue(param);
	}

	@Override
	public List<CtJobRequestVO> retrieveForExport(String stdDt) throws Exception {
		return ctJobRequestProcMapper.selectForExport(stdDt);
	}
}
