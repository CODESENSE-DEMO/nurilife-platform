package kr.co.nurilife.sfa.ac.service.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ac.service.AcProposalAprvVO;
import kr.co.nurilife.sfa.ac.service.AcProposalFlow;
import kr.co.nurilife.sfa.ac.service.AcProposalHistVO;
import kr.co.nurilife.sfa.ac.service.AcProposalProcService;
import kr.co.nurilife.sfa.ac.service.AcProposalVO;
import kr.co.nurilife.sfa.ac.service.AcProposalValidator;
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
 * @Class Name : AcProposalProcServiceImpl.java
 * @Description : 가입설계 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.17     서준호         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (서준호)
 * @since 2015.07.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("acProposalProcService")
public class AcProposalProcServiceImpl extends EgovAbstractServiceImpl implements AcProposalProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(AcProposalProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 14;

	/** 증빙 첨부가 필요한 기준금액 */
	private static final BigDecimal ATCH_REQUIRED_AMT = new BigDecimal("3000000");

	/** AcProposalProcMapper */
	@Resource(name = "acProposalProcMapper")
	private AcProposalProcMapper acProposalProcMapper;

	/** AcProposalHistMapper */
	@Resource(name = "acProposalHistMapper")
	private AcProposalHistMapper acProposalHistMapper;

	/** AcProposalAprvMapper */
	@Resource(name = "acProposalAprvMapper")
	private AcProposalAprvMapper acProposalAprvMapper;

	@Override
	public void assign(String proposalNo, LoginVO user, String reasonCn) throws Exception {
		AcProposalVO vo = lock(proposalNo);
		String aftStatCd = AcProposalFlow.RULE.next("assign", vo.getStatCd());
		AcProposalValidator.check(vo);
		changeStatus(vo, "assign", aftStatCd, user, reasonCn);
	}

	@Override
	public void start(String proposalNo, LoginVO user, String reasonCn) throws Exception {
		AcProposalVO vo = lock(proposalNo);
		String aftStatCd = AcProposalFlow.RULE.next("start", vo.getStatCd());
		changeStatus(vo, "start", aftStatCd, user, reasonCn);
	}

	@Override
	public void hold(String proposalNo, LoginVO user, String reasonCn) throws Exception {
		AcProposalVO vo = lock(proposalNo);
		String aftStatCd = AcProposalFlow.RULE.next("hold", vo.getStatCd());
		requireReason(reasonCn, "보류");
		changeStatus(vo, "hold", aftStatCd, user, reasonCn);
	}

	@Override
	public void complete(String proposalNo, LoginVO user, String reasonCn) throws Exception {
		AcProposalVO vo = lock(proposalNo);
		String aftStatCd = AcProposalFlow.RULE.next("complete", vo.getStatCd());
		checkDetailSum(vo);
		checkAttachment(vo);
		if (acProposalProcMapper.selectPendingAprvCnt(proposalNo) > 0) {
			throw new BizRuleException("결재가 끝나지 않은 건입니다.");
		}
		changeStatus(vo, "complete", aftStatCd, user, reasonCn);
	}

	@Override
	public void close(String proposalNo, LoginVO user, String reasonCn) throws Exception {
		AcProposalVO vo = lock(proposalNo);
		String aftStatCd = AcProposalFlow.RULE.next("close", vo.getStatCd());
		changeStatus(vo, "close", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private AcProposalVO lock(String proposalNo) throws Exception {
		AcProposalVO vo = acProposalProcMapper.selectForUpdate(proposalNo);
		if (vo == null) {
			throw new BizRuleException("가입설계 정보가 없습니다. 번호: " + proposalNo);
		}
		return vo;
	}

	private void changeStatus(AcProposalVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("proposalNo", vo.getProposalNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (acProposalProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "가입설계", vo.getProposalNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(AcProposalVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		AcProposalHistVO row = new AcProposalHistVO();
		row.setProposalNo(vo.getProposalNo());
		row.setHistSeq(String.valueOf(acProposalProcMapper.selectNextHistSeq(vo.getProposalNo())));
		row.setCustNm(vo.getCustNm());
		row.setSumAssuredAmt(vo.getSumAssuredAmt());
		row.setChgTypeCd(AcProposalFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(AcProposalFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(AcProposalFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		acProposalHistMapper.registAcProposalHist(row);
	}

	@Override
	public List<?> retrieveHistory(String proposalNo) throws Exception {
		return acProposalProcMapper.selectHistory(proposalNo);
	}

	private void registApproval(AcProposalVO vo, LoginVO user, String opinionCn) throws Exception {
		AcProposalAprvVO row = new AcProposalAprvVO();
		row.setProposalNo(vo.getProposalNo());
		row.setAprvSeq(String.valueOf(acProposalProcMapper.selectNextAprvSeq(vo.getProposalNo())));
		row.setCustNm(vo.getCustNm());
		row.setSumAssuredAmt(vo.getSumAssuredAmt());
		row.setAprvStepCd("01");
		row.setReqUserId(user.getUserId());
		row.setReqDt(DtUtil.today());
		row.setAprvStatCd("01");
		row.setAprvOpinionCn(opinionCn);
		row.setDeputyYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		acProposalAprvMapper.registAcProposalAprv(row);
	}

	/** 대기 중인 결재를 승인(02)/반려(03)로 바꾼다. */
	private void decide(String proposalNo, String aprvStatCd, LoginVO user, String opinionCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("proposalNo", proposalNo);
		param.put("aprvStatCd", aprvStatCd);
		param.put("userId", user.getUserId());
		param.put("userNm", user.getUserNm());
		param.put("aprvDt", DtUtil.now());
		param.put("opinionCn", opinionCn);
		if (acProposalProcMapper.updateApproval(param) == 0) {
			throw new BizRuleException("대기 중인 결재가 없습니다.");
		}
	}

	@Override
	public void requestApproval(String proposalNo, LoginVO user, String opinionCn) throws Exception {
		AcProposalVO vo = lock(proposalNo);
		if (acProposalProcMapper.selectPendingAprvCnt(proposalNo) > 0) {
			throw new BizRuleException("이미 결재 진행 중입니다.");
		}
		registApproval(vo, user, opinionCn);
	}

	@Override
	public void decideApproval(String proposalNo, boolean approved, LoginVO user, String opinionCn) throws Exception {
		lock(proposalNo);
		if (user.getUserId().equals(acProposalProcMapper.selectAprvRequester(proposalNo))) {
			throw new BizRuleException("본인이 올린 결재는 직접 처리할 수 없습니다.");
		}
		if (!approved) {
			requireReason(opinionCn, "반려");
		}
		decide(proposalNo, approved ? "02" : "03", user, opinionCn);
	}

	/** 상세가 등록된 건은 상세금액 합계가 가입금액과 같아야 한다. */
	private void checkDetailSum(AcProposalVO vo) throws Exception {
		BigDecimal sum = acProposalProcMapper.selectDetailSum(vo.getProposalNo());
		if (sum != null && sum.compareTo(AmtUtil.toDec(vo.getSumAssuredAmt())) != 0) {
			throw new BizRuleException("상세금액 합계가 가입금액과 다릅니다. 상세 " + AmtUtil.format(sum.toPlainString()) + ", 가입금액 "
					+ AmtUtil.format(vo.getSumAssuredAmt()));
		}
	}

	/** 기준금액 이상이면 증빙이 있어야 한다. */
	private void checkAttachment(AcProposalVO vo) throws Exception {
		if (AmtUtil.toDec(vo.getSumAssuredAmt()).compareTo(ATCH_REQUIRED_AMT) >= 0 && acProposalProcMapper.selectAtchCnt(vo.getProposalNo()) == 0) {
			throw new BizRuleException("가입금액 " + AmtUtil.format(ATCH_REQUIRED_AMT.toPlainString()) + "원 이상은 증빙 첨부가 필요합니다.");
		}
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return acProposalProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<AcProposalVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", AcProposalFlow.openStates());
		return acProposalProcMapper.selectOverdue(param);
	}

	@Override
	public List<AcProposalVO> retrieveForExport(String stdDt) throws Exception {
		return acProposalProcMapper.selectForExport(stdDt);
	}
}
