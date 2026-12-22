package kr.co.nurilife.ccs.vc.service.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.vc.service.VcDisputeAprvVO;
import kr.co.nurilife.ccs.vc.service.VcDisputeFlow;
import kr.co.nurilife.ccs.vc.service.VcDisputeHistVO;
import kr.co.nurilife.ccs.vc.service.VcDisputeNotiVO;
import kr.co.nurilife.ccs.vc.service.VcDisputeProcService;
import kr.co.nurilife.ccs.vc.service.VcDisputeVO;
import kr.co.nurilife.ccs.vc.service.VcDisputeValidator;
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
 * @Class Name : VcDisputeProcServiceImpl.java
 * @Description : 분쟁조정 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.18     박지영         최초생성
 * @ 2021.08.18     신미경         CSR-2021-0349 검색조건 기본값 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (박지영)
 * @since 2013.09.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("vcDisputeProcService")
public class VcDisputeProcServiceImpl extends EgovAbstractServiceImpl implements VcDisputeProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(VcDisputeProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 7;

	/** 증빙 첨부가 필요한 기준금액 */
	private static final BigDecimal ATCH_REQUIRED_AMT = new BigDecimal("1000000");

	/** VcDisputeProcMapper */
	@Resource(name = "vcDisputeProcMapper")
	private VcDisputeProcMapper vcDisputeProcMapper;

	/** VcDisputeHistDAO */
	@Resource(name = "vcDisputeHistDAO")
	private VcDisputeHistDAO vcDisputeHistDAO;

	/** VcDisputeAprvDAO */
	@Resource(name = "vcDisputeAprvDAO")
	private VcDisputeAprvDAO vcDisputeAprvDAO;

	/** VcDisputeNotiDAO */
	@Resource(name = "vcDisputeNotiDAO")
	private VcDisputeNotiDAO vcDisputeNotiDAO;

	@Override
	public void allocate(String disputeNo, LoginVO user, String reasonCn) throws Exception {
		VcDisputeVO vo = lock(disputeNo);
		String aftStatCd = VcDisputeFlow.RULE.next("allocate", vo.getStatCd());
		VcDisputeValidator.check(vo);
		changeStatus(vo, "allocate", aftStatCd, user, reasonCn);
	}

	@Override
	public void begin(String disputeNo, LoginVO user, String reasonCn) throws Exception {
		VcDisputeVO vo = lock(disputeNo);
		String aftStatCd = VcDisputeFlow.RULE.next("begin", vo.getStatCd());
		changeStatus(vo, "begin", aftStatCd, user, reasonCn);
	}

	@Override
	public void transfer(String disputeNo, LoginVO user, String reasonCn) throws Exception {
		VcDisputeVO vo = lock(disputeNo);
		String aftStatCd = VcDisputeFlow.RULE.next("transfer", vo.getStatCd());
		requireReason(reasonCn, "이관");
		changeStatus(vo, "transfer", aftStatCd, user, reasonCn);
	}

	@Override
	public void finish(String disputeNo, LoginVO user, String reasonCn) throws Exception {
		VcDisputeVO vo = lock(disputeNo);
		String aftStatCd = VcDisputeFlow.RULE.next("finish", vo.getStatCd());
		checkAttachment(vo);
		if (vcDisputeProcMapper.selectPendingAprvCnt(disputeNo) > 0) {
			throw new BizRuleException("결재가 끝나지 않은 건입니다.");
		}
		changeStatus(vo, "finish", aftStatCd, user, reasonCn);
	}

	@Override
	public void terminate(String disputeNo, LoginVO user, String reasonCn) throws Exception {
		VcDisputeVO vo = lock(disputeNo);
		String aftStatCd = VcDisputeFlow.RULE.next("terminate", vo.getStatCd());
		changeStatus(vo, "terminate", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private VcDisputeVO lock(String disputeNo) throws Exception {
		VcDisputeVO vo = vcDisputeProcMapper.selectForUpdate(disputeNo);
		if (vo == null) {
			throw new BizRuleException("분쟁조정 정보가 없습니다. 번호: " + disputeNo);
		}
		return vo;
	}

	private void changeStatus(VcDisputeVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("disputeNo", vo.getDisputeNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (vcDisputeProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		registNotice(vo, action, aftStatCd, user);
		LOGGER.info("{} {} : {} -> {} by {}", "분쟁조정", vo.getDisputeNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(VcDisputeVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		VcDisputeHistVO row = new VcDisputeHistVO();
		row.setDisputeNo(vo.getDisputeNo());
		row.setHistSeq(String.valueOf(vcDisputeProcMapper.selectNextHistSeq(vo.getDisputeNo())));
		row.setApplicantNm(vo.getApplicantNm());
		row.setClaimAmt(vo.getClaimAmt());
		row.setChgTypeCd(VcDisputeFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(VcDisputeFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(VcDisputeFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		vcDisputeHistDAO.insertVcDisputeHist(row);
	}

	@Override
	public List<?> retrieveHistory(String disputeNo) throws Exception {
		return vcDisputeProcMapper.selectHistory(disputeNo);
	}

	/** 직전 처리자에게 결과를 알린다. 본인이 처리한 건은 보내지 않는다. */
	private void registNotice(VcDisputeVO vo, String action, String aftStatCd, LoginVO user) throws Exception {
		if (ValidUtil.isEmpty(vo.getProcUserId()) || vo.getProcUserId().equals(user.getUserId())) {
			return;
		}
		VcDisputeNotiVO row = new VcDisputeNotiVO();
		row.setDisputeNo(vo.getDisputeNo());
		row.setNotiSeq(String.valueOf(vcDisputeProcMapper.selectNextNotiSeq(vo.getDisputeNo())));
		row.setApplicantNm(vo.getApplicantNm());
		row.setClaimAmt(vo.getClaimAmt());
		row.setNotiChannelCd("01");
		row.setNotiTypeCd(VcDisputeFlow.actionCode(action));
		row.setRecvUserId(vo.getProcUserId());
		row.setNotiTitleNm("[분쟁조정] " + VcDisputeFlow.actionName(action));
		row.setNotiCn(vo.getDisputeNo() + " 건이 " + VcDisputeFlow.RULE.stateName(aftStatCd) + " 상태로 바뀌었습니다.");
		row.setSendDt(DtUtil.now());
		row.setReadYn("N");
		row.setSendResultCd("01");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		vcDisputeNotiDAO.insertVcDisputeNoti(row);
	}

	private void registApproval(VcDisputeVO vo, LoginVO user, String opinionCn) throws Exception {
		VcDisputeAprvVO row = new VcDisputeAprvVO();
		row.setDisputeNo(vo.getDisputeNo());
		row.setAprvSeq(String.valueOf(vcDisputeProcMapper.selectNextAprvSeq(vo.getDisputeNo())));
		row.setApplicantNm(vo.getApplicantNm());
		row.setClaimAmt(vo.getClaimAmt());
		row.setAprvStepCd("01");
		row.setReqUserId(user.getUserId());
		row.setReqDt(DtUtil.today());
		row.setAprvStatCd("01");
		row.setAprvOpinionCn(opinionCn);
		row.setDeputyYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		vcDisputeAprvDAO.insertVcDisputeAprv(row);
	}

	/** 대기 중인 결재를 승인(02)/반려(03)로 바꾼다. */
	private void decide(String disputeNo, String aprvStatCd, LoginVO user, String opinionCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("disputeNo", disputeNo);
		param.put("aprvStatCd", aprvStatCd);
		param.put("userId", user.getUserId());
		param.put("userNm", user.getUserNm());
		param.put("aprvDt", DtUtil.now());
		param.put("opinionCn", opinionCn);
		if (vcDisputeProcMapper.updateApproval(param) == 0) {
			throw new BizRuleException("대기 중인 결재가 없습니다.");
		}
	}

	@Override
	public void requestApproval(String disputeNo, LoginVO user, String opinionCn) throws Exception {
		VcDisputeVO vo = lock(disputeNo);
		if (vcDisputeProcMapper.selectPendingAprvCnt(disputeNo) > 0) {
			throw new BizRuleException("이미 결재 진행 중입니다.");
		}
		registApproval(vo, user, opinionCn);
	}

	@Override
	public void decideApproval(String disputeNo, boolean approved, LoginVO user, String opinionCn) throws Exception {
		lock(disputeNo);
		if (user.getUserId().equals(vcDisputeProcMapper.selectAprvRequester(disputeNo))) {
			throw new BizRuleException("본인이 올린 결재는 직접 처리할 수 없습니다.");
		}
		if (!approved) {
			requireReason(opinionCn, "반려");
		}
		decide(disputeNo, approved ? "02" : "03", user, opinionCn);
	}

	/** 기준금액 이상이면 증빙이 있어야 한다. */
	private void checkAttachment(VcDisputeVO vo) throws Exception {
		if (AmtUtil.toDec(vo.getClaimAmt()).compareTo(ATCH_REQUIRED_AMT) >= 0 && vcDisputeProcMapper.selectAtchCnt(vo.getDisputeNo()) == 0) {
			throw new BizRuleException("청구금액 " + AmtUtil.format(ATCH_REQUIRED_AMT.toPlainString()) + "원 이상은 증빙 첨부가 필요합니다.");
		}
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return vcDisputeProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<VcDisputeVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", VcDisputeFlow.openStates());
		return vcDisputeProcMapper.selectOverdue(param);
	}

	@Override
	public List<VcDisputeVO> retrieveForExport(String stdDt) throws Exception {
		return vcDisputeProcMapper.selectForExport(stdDt);
	}
}
