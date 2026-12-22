package kr.co.nurilife.fis.ap.service.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.fis.ap.service.ApPayReqAprvVO;
import kr.co.nurilife.fis.ap.service.ApPayReqFlow;
import kr.co.nurilife.fis.ap.service.ApPayReqHistVO;
import kr.co.nurilife.fis.ap.service.ApPayReqNotiVO;
import kr.co.nurilife.fis.ap.service.ApPayReqProcService;
import kr.co.nurilife.fis.ap.service.ApPayReqVO;
import kr.co.nurilife.fis.ap.service.ApPayReqValidator;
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
 * @Class Name : ApPayReqProcServiceImpl.java
 * @Description : 지급요청 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.07     한승우         최초생성
 * @ 2013.09.12     윤태식         CSR-2013-0328 권한 체크 추가
 *
 * @author 누리생명 회계·결산시스템 개발팀 (한승우)
 * @since 2012.04.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("apPayReqProcService")
public class ApPayReqProcServiceImpl extends EgovAbstractServiceImpl implements ApPayReqProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ApPayReqProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 30;

	/** ApPayReqProcMapper */
	@Resource(name = "apPayReqProcMapper")
	private ApPayReqProcMapper apPayReqProcMapper;

	/** ApPayReqHistDAO */
	@Resource(name = "apPayReqHistDAO")
	private ApPayReqHistDAO apPayReqHistDAO;

	/** ApPayReqAprvDAO */
	@Resource(name = "apPayReqAprvDAO")
	private ApPayReqAprvDAO apPayReqAprvDAO;

	/** ApPayReqNotiDAO */
	@Resource(name = "apPayReqNotiDAO")
	private ApPayReqNotiDAO apPayReqNotiDAO;

	@Override
	public void requestAprv(String payReqNo, LoginVO user, String reasonCn) throws Exception {
		ApPayReqVO vo = lock(payReqNo);
		String aftStatCd = ApPayReqFlow.RULE.next("requestAprv", vo.getStatCd());
		ApPayReqValidator.check(vo);
		changeStatus(vo, "requestAprv", aftStatCd, user, reasonCn);
		registApproval(vo, user, reasonCn);
	}

	@Override
	public void approve(String payReqNo, LoginVO user, String reasonCn) throws Exception {
		ApPayReqVO vo = lock(payReqNo);
		String aftStatCd = ApPayReqFlow.RULE.next("approve", vo.getStatCd());
		if (user.getUserId().equals(vo.getProcUserId())) {
			throw new BizRuleException("본인이 승인요청한 건은 직접 승인할 수 없습니다.");
		}
		changeStatus(vo, "approve", aftStatCd, user, reasonCn);
		decide(payReqNo, "02", user, reasonCn);
	}

	@Override
	public void reject(String payReqNo, LoginVO user, String reasonCn) throws Exception {
		ApPayReqVO vo = lock(payReqNo);
		String aftStatCd = ApPayReqFlow.RULE.next("reject", vo.getStatCd());
		requireReason(reasonCn, "반려");
		changeStatus(vo, "reject", aftStatCd, user, reasonCn);
		decide(payReqNo, "03", user, reasonCn);
	}

	@Override
	public void post(String payReqNo, LoginVO user, String reasonCn) throws Exception {
		ApPayReqVO vo = lock(payReqNo);
		String aftStatCd = ApPayReqFlow.RULE.next("post", vo.getStatCd());
		checkDetailSum(vo);
		changeStatus(vo, "post", aftStatCd, user, reasonCn);
	}

	@Override
	public void cancel(String payReqNo, LoginVO user, String reasonCn) throws Exception {
		ApPayReqVO vo = lock(payReqNo);
		String aftStatCd = ApPayReqFlow.RULE.next("cancel", vo.getStatCd());
		requireReason(reasonCn, "취소");
		changeStatus(vo, "cancel", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private ApPayReqVO lock(String payReqNo) throws Exception {
		ApPayReqVO vo = apPayReqProcMapper.selectForUpdate(payReqNo);
		if (vo == null) {
			throw new BizRuleException("지급요청 정보가 없습니다. 번호: " + payReqNo);
		}
		return vo;
	}

	private void changeStatus(ApPayReqVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("payReqNo", vo.getPayReqNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (apPayReqProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		registNotice(vo, action, aftStatCd, user);
		LOGGER.info("{} {} : {} -> {} by {}", "지급요청", vo.getPayReqNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(ApPayReqVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		ApPayReqHistVO row = new ApPayReqHistVO();
		row.setPayReqNo(vo.getPayReqNo());
		row.setHistSeq(String.valueOf(apPayReqProcMapper.selectNextHistSeq(vo.getPayReqNo())));
		row.setVendorNm(vo.getVendorNm());
		row.setSupplyAmt(vo.getSupplyAmt());
		row.setChgTypeCd(ApPayReqFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(ApPayReqFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(ApPayReqFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		apPayReqHistDAO.insertApPayReqHist(row);
	}

	@Override
	public List<?> retrieveHistory(String payReqNo) throws Exception {
		return apPayReqProcMapper.selectHistory(payReqNo);
	}

	/** 직전 처리자에게 결과를 알린다. 본인이 처리한 건은 보내지 않는다. */
	private void registNotice(ApPayReqVO vo, String action, String aftStatCd, LoginVO user) throws Exception {
		if (ValidUtil.isEmpty(vo.getProcUserId()) || vo.getProcUserId().equals(user.getUserId())) {
			return;
		}
		ApPayReqNotiVO row = new ApPayReqNotiVO();
		row.setPayReqNo(vo.getPayReqNo());
		row.setNotiSeq(String.valueOf(apPayReqProcMapper.selectNextNotiSeq(vo.getPayReqNo())));
		row.setVendorNm(vo.getVendorNm());
		row.setSupplyAmt(vo.getSupplyAmt());
		row.setNotiChannelCd("01");
		row.setNotiTypeCd(ApPayReqFlow.actionCode(action));
		row.setRecvUserId(vo.getProcUserId());
		row.setNotiTitleNm("[지급요청] " + ApPayReqFlow.actionName(action));
		row.setNotiCn(vo.getPayReqNo() + " 건이 " + ApPayReqFlow.RULE.stateName(aftStatCd) + " 상태로 바뀌었습니다.");
		row.setSendDt(DtUtil.now());
		row.setReadYn("N");
		row.setSendResultCd("01");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		apPayReqNotiDAO.insertApPayReqNoti(row);
	}

	private void registApproval(ApPayReqVO vo, LoginVO user, String opinionCn) throws Exception {
		ApPayReqAprvVO row = new ApPayReqAprvVO();
		row.setPayReqNo(vo.getPayReqNo());
		row.setAprvSeq(String.valueOf(apPayReqProcMapper.selectNextAprvSeq(vo.getPayReqNo())));
		row.setVendorNm(vo.getVendorNm());
		row.setSupplyAmt(vo.getSupplyAmt());
		row.setAprvStepCd("01");
		row.setReqUserId(user.getUserId());
		row.setReqDt(DtUtil.today());
		row.setAprvStatCd("01");
		row.setAprvOpinionCn(opinionCn);
		row.setDeputyYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		apPayReqAprvDAO.insertApPayReqAprv(row);
	}

	/** 대기 중인 결재를 승인(02)/반려(03)로 바꾼다. */
	private void decide(String payReqNo, String aprvStatCd, LoginVO user, String opinionCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("payReqNo", payReqNo);
		param.put("aprvStatCd", aprvStatCd);
		param.put("userId", user.getUserId());
		param.put("userNm", user.getUserNm());
		param.put("aprvDt", DtUtil.now());
		param.put("opinionCn", opinionCn);
		if (apPayReqProcMapper.updateApproval(param) == 0) {
			throw new BizRuleException("대기 중인 결재가 없습니다.");
		}
	}

	/** 상세가 등록된 건은 상세금액 합계가 공급가액과 같아야 한다. */
	private void checkDetailSum(ApPayReqVO vo) throws Exception {
		BigDecimal sum = apPayReqProcMapper.selectDetailSum(vo.getPayReqNo());
		if (sum != null && sum.compareTo(AmtUtil.toDec(vo.getSupplyAmt())) != 0) {
			throw new BizRuleException("상세금액 합계가 공급가액과 다릅니다. 상세 " + AmtUtil.format(sum.toPlainString()) + ", 공급가액 "
					+ AmtUtil.format(vo.getSupplyAmt()));
		}
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return apPayReqProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<ApPayReqVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", ApPayReqFlow.openStates());
		return apPayReqProcMapper.selectOverdue(param);
	}

	@Override
	public List<ApPayReqVO> retrieveForExport(String stdDt) throws Exception {
		return apPayReqProcMapper.selectForExport(stdDt);
	}
}
