package kr.co.nurilife.ccs.vc.service.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.vc.service.VcRemedyAprvVO;
import kr.co.nurilife.ccs.vc.service.VcRemedyFlow;
import kr.co.nurilife.ccs.vc.service.VcRemedyHistVO;
import kr.co.nurilife.ccs.vc.service.VcRemedyProcService;
import kr.co.nurilife.ccs.vc.service.VcRemedyVO;
import kr.co.nurilife.ccs.vc.service.VcRemedyValidator;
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
 * @Class Name : VcRemedyProcServiceImpl.java
 * @Description : 개선과제 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.09     정수진         최초생성
 * @ 2014.12.16     이정민         CSR-2014-0720 금감원 지적사항 반영
 * @ 2022.10.04     이정민         CSR-2022-0543 예외처리 보완
 *
 * @author 누리생명 콜센터시스템 개발팀 (정수진)
 * @since 2013.09.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("vcRemedyProcService")
public class VcRemedyProcServiceImpl extends EgovAbstractServiceImpl implements VcRemedyProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(VcRemedyProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 7;

	/** 증빙 첨부가 필요한 기준금액 */
	private static final BigDecimal ATCH_REQUIRED_AMT = new BigDecimal("1000000");

	/** VcRemedyProcMapper */
	@Resource(name = "vcRemedyProcMapper")
	private VcRemedyProcMapper vcRemedyProcMapper;

	/** VcRemedyHistDAO */
	@Resource(name = "vcRemedyHistDAO")
	private VcRemedyHistDAO vcRemedyHistDAO;

	/** VcRemedyAprvDAO */
	@Resource(name = "vcRemedyAprvDAO")
	private VcRemedyAprvDAO vcRemedyAprvDAO;

	@Override
	public void allocate(String remedyNo, LoginVO user, String reasonCn) throws Exception {
		VcRemedyVO vo = lock(remedyNo);
		String aftStatCd = VcRemedyFlow.RULE.next("allocate", vo.getStatCd());
		VcRemedyValidator.check(vo);
		changeStatus(vo, "allocate", aftStatCd, user, reasonCn);
	}

	@Override
	public void begin(String remedyNo, LoginVO user, String reasonCn) throws Exception {
		VcRemedyVO vo = lock(remedyNo);
		String aftStatCd = VcRemedyFlow.RULE.next("begin", vo.getStatCd());
		changeStatus(vo, "begin", aftStatCd, user, reasonCn);
	}

	@Override
	public void transfer(String remedyNo, LoginVO user, String reasonCn) throws Exception {
		VcRemedyVO vo = lock(remedyNo);
		String aftStatCd = VcRemedyFlow.RULE.next("transfer", vo.getStatCd());
		requireReason(reasonCn, "이관");
		changeStatus(vo, "transfer", aftStatCd, user, reasonCn);
	}

	@Override
	public void finish(String remedyNo, LoginVO user, String reasonCn) throws Exception {
		VcRemedyVO vo = lock(remedyNo);
		String aftStatCd = VcRemedyFlow.RULE.next("finish", vo.getStatCd());
		checkAttachment(vo);
		checkMonthOpen(vo);
		if (vcRemedyProcMapper.selectPendingAprvCnt(remedyNo) > 0) {
			throw new BizRuleException("결재가 끝나지 않은 건입니다.");
		}
		changeStatus(vo, "finish", aftStatCd, user, reasonCn);
	}

	@Override
	public void terminate(String remedyNo, LoginVO user, String reasonCn) throws Exception {
		VcRemedyVO vo = lock(remedyNo);
		String aftStatCd = VcRemedyFlow.RULE.next("terminate", vo.getStatCd());
		changeStatus(vo, "terminate", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private VcRemedyVO lock(String remedyNo) throws Exception {
		VcRemedyVO vo = vcRemedyProcMapper.selectForUpdate(remedyNo);
		if (vo == null) {
			throw new BizRuleException("개선과제 정보가 없습니다. 번호: " + remedyNo);
		}
		return vo;
	}

	private void changeStatus(VcRemedyVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("remedyNo", vo.getRemedyNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (vcRemedyProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "개선과제", vo.getRemedyNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(VcRemedyVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		VcRemedyHistVO row = new VcRemedyHistVO();
		row.setRemedyNo(vo.getRemedyNo());
		row.setHistSeq(String.valueOf(vcRemedyProcMapper.selectNextHistSeq(vo.getRemedyNo())));
		row.setRemedyNm(vo.getRemedyNm());
		row.setCostAmt(vo.getCostAmt());
		row.setChgTypeCd(VcRemedyFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(VcRemedyFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(VcRemedyFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		vcRemedyHistDAO.insertVcRemedyHist(row);
	}

	@Override
	public List<?> retrieveHistory(String remedyNo) throws Exception {
		return vcRemedyProcMapper.selectHistory(remedyNo);
	}

	private void registApproval(VcRemedyVO vo, LoginVO user, String opinionCn) throws Exception {
		VcRemedyAprvVO row = new VcRemedyAprvVO();
		row.setRemedyNo(vo.getRemedyNo());
		row.setAprvSeq(String.valueOf(vcRemedyProcMapper.selectNextAprvSeq(vo.getRemedyNo())));
		row.setRemedyNm(vo.getRemedyNm());
		row.setCostAmt(vo.getCostAmt());
		row.setAprvStepCd("01");
		row.setReqUserId(user.getUserId());
		row.setReqDt(DtUtil.today());
		row.setAprvStatCd("01");
		row.setAprvOpinionCn(opinionCn);
		row.setDeputyYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		vcRemedyAprvDAO.insertVcRemedyAprv(row);
	}

	/** 대기 중인 결재를 승인(02)/반려(03)로 바꾼다. */
	private void decide(String remedyNo, String aprvStatCd, LoginVO user, String opinionCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("remedyNo", remedyNo);
		param.put("aprvStatCd", aprvStatCd);
		param.put("userId", user.getUserId());
		param.put("userNm", user.getUserNm());
		param.put("aprvDt", DtUtil.now());
		param.put("opinionCn", opinionCn);
		if (vcRemedyProcMapper.updateApproval(param) == 0) {
			throw new BizRuleException("대기 중인 결재가 없습니다.");
		}
	}

	@Override
	public void requestApproval(String remedyNo, LoginVO user, String opinionCn) throws Exception {
		VcRemedyVO vo = lock(remedyNo);
		if (vcRemedyProcMapper.selectPendingAprvCnt(remedyNo) > 0) {
			throw new BizRuleException("이미 결재 진행 중입니다.");
		}
		registApproval(vo, user, opinionCn);
	}

	@Override
	public void decideApproval(String remedyNo, boolean approved, LoginVO user, String opinionCn) throws Exception {
		lock(remedyNo);
		if (user.getUserId().equals(vcRemedyProcMapper.selectAprvRequester(remedyNo))) {
			throw new BizRuleException("본인이 올린 결재는 직접 처리할 수 없습니다.");
		}
		if (!approved) {
			requireReason(opinionCn, "반려");
		}
		decide(remedyNo, approved ? "02" : "03", user, opinionCn);
	}

	/** 기준금액 이상이면 증빙이 있어야 한다. */
	private void checkAttachment(VcRemedyVO vo) throws Exception {
		if (AmtUtil.toDec(vo.getCostAmt()).compareTo(ATCH_REQUIRED_AMT) >= 0 && vcRemedyProcMapper.selectAtchCnt(vo.getRemedyNo()) == 0) {
			throw new BizRuleException("소요비용금액 " + AmtUtil.format(ATCH_REQUIRED_AMT.toPlainString()) + "원 이상은 증빙 첨부가 필요합니다.");
		}
	}

	/** 마감된 월의 건은 확정할 수 없다. */
	private void checkMonthOpen(VcRemedyVO vo) throws Exception {
		String ym = vo.getPlanStartDt().substring(0, 6);
		if (vcRemedyProcMapper.selectClosedCnt(ym) > 0) {
			throw new BizRuleException(ym + " 월은 이미 마감되었습니다.");
		}
	}

	@Override
	public int closeMonth(String closeYm, LoginVO user) throws Exception {
		if (!DtUtil.isYm(closeYm)) {
			throw new BizRuleException("마감년월이 올바르지 않습니다. " + closeYm);
		}
		if (vcRemedyProcMapper.selectClosedCnt(closeYm) > 0) {
			throw new BizRuleException(closeYm + " 월은 이미 마감되었습니다.");
		}
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("closeYm", closeYm);
		param.put("befYm", DtUtil.addYm(closeYm, -1));
		param.put("userId", user.getUserId());
		param.put("closeDt", DtUtil.today());
		param.put("reopenCnt", vcRemedyProcMapper.selectReopenCnt(closeYm));
		vcRemedyProcMapper.deleteMonCls(closeYm);
		return vcRemedyProcMapper.insertMonCls(param);
	}

	@Override
	public void reopenMonth(String closeYm, LoginVO user) throws Exception {
		if (vcRemedyProcMapper.selectClosedCnt(DtUtil.addYm(closeYm, 1)) > 0) {
			throw new BizRuleException("다음 월이 마감되어 있어 " + closeYm + " 월을 풀 수 없습니다.");
		}
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("closeYm", closeYm);
		param.put("userId", user.getUserId());
		if (vcRemedyProcMapper.updateMonClsReopen(param) == 0) {
			throw new BizRuleException(closeYm + " 월은 마감되지 않았습니다.");
		}
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return vcRemedyProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<VcRemedyVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", VcRemedyFlow.openStates());
		return vcRemedyProcMapper.selectOverdue(param);
	}

	@Override
	public List<VcRemedyVO> retrieveForExport(String stdDt) throws Exception {
		return vcRemedyProcMapper.selectForExport(stdDt);
	}
}
