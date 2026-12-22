package kr.co.nurilife.ccs.vc.service.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.vc.service.VcComplaintAprvVO;
import kr.co.nurilife.ccs.vc.service.VcComplaintFlow;
import kr.co.nurilife.ccs.vc.service.VcComplaintHistVO;
import kr.co.nurilife.ccs.vc.service.VcComplaintProcService;
import kr.co.nurilife.ccs.vc.service.VcComplaintVO;
import kr.co.nurilife.ccs.vc.service.VcComplaintValidator;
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
 * @Class Name : VcComplaintProcServiceImpl.java
 * @Description : 민원 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.08     오지은         최초생성
 * @ 2014.06.04     황보람         CSR-2014-0619 차세대 전환 대응
 * @ 2015.11.04     조은비         CSR-2015-0221 금감원 지적사항 반영
 * @ 2019.01.16     서준호         CSR-2019-0442 개인정보 마스킹 적용
 * @ 2023.03.21     오지은         CSR-2023-0483 차세대 전환 대응
 *
 * @author 누리생명 콜센터시스템 개발팀 (오지은)
 * @since 2013.09.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("vcComplaintProcService")
public class VcComplaintProcServiceImpl extends EgovAbstractServiceImpl implements VcComplaintProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(VcComplaintProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 7;

	/** 증빙 첨부가 필요한 기준금액 */
	private static final BigDecimal ATCH_REQUIRED_AMT = new BigDecimal("1000000");

	/** VcComplaintProcMapper */
	@Resource(name = "vcComplaintProcMapper")
	private VcComplaintProcMapper vcComplaintProcMapper;

	/** VcComplaintHistDAO */
	@Resource(name = "vcComplaintHistDAO")
	private VcComplaintHistDAO vcComplaintHistDAO;

	/** VcComplaintAprvDAO */
	@Resource(name = "vcComplaintAprvDAO")
	private VcComplaintAprvDAO vcComplaintAprvDAO;

	@Override
	public void allocate(String complaintNo, LoginVO user, String reasonCn) throws Exception {
		VcComplaintVO vo = lock(complaintNo);
		String aftStatCd = VcComplaintFlow.RULE.next("allocate", vo.getStatCd());
		VcComplaintValidator.check(vo);
		changeStatus(vo, "allocate", aftStatCd, user, reasonCn);
	}

	@Override
	public void begin(String complaintNo, LoginVO user, String reasonCn) throws Exception {
		VcComplaintVO vo = lock(complaintNo);
		String aftStatCd = VcComplaintFlow.RULE.next("begin", vo.getStatCd());
		changeStatus(vo, "begin", aftStatCd, user, reasonCn);
	}

	@Override
	public void transfer(String complaintNo, LoginVO user, String reasonCn) throws Exception {
		VcComplaintVO vo = lock(complaintNo);
		String aftStatCd = VcComplaintFlow.RULE.next("transfer", vo.getStatCd());
		requireReason(reasonCn, "이관");
		changeStatus(vo, "transfer", aftStatCd, user, reasonCn);
	}

	@Override
	public void finish(String complaintNo, LoginVO user, String reasonCn) throws Exception {
		VcComplaintVO vo = lock(complaintNo);
		String aftStatCd = VcComplaintFlow.RULE.next("finish", vo.getStatCd());
		checkDetailSum(vo);
		checkAttachment(vo);
		if (vcComplaintProcMapper.selectPendingAprvCnt(complaintNo) > 0) {
			throw new BizRuleException("결재가 끝나지 않은 건입니다.");
		}
		changeStatus(vo, "finish", aftStatCd, user, reasonCn);
	}

	@Override
	public void terminate(String complaintNo, LoginVO user, String reasonCn) throws Exception {
		VcComplaintVO vo = lock(complaintNo);
		String aftStatCd = VcComplaintFlow.RULE.next("terminate", vo.getStatCd());
		changeStatus(vo, "terminate", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private VcComplaintVO lock(String complaintNo) throws Exception {
		VcComplaintVO vo = vcComplaintProcMapper.selectForUpdate(complaintNo);
		if (vo == null) {
			throw new BizRuleException("민원 정보가 없습니다. 번호: " + complaintNo);
		}
		return vo;
	}

	private void changeStatus(VcComplaintVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("complaintNo", vo.getComplaintNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (vcComplaintProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "민원", vo.getComplaintNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(VcComplaintVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		VcComplaintHistVO row = new VcComplaintHistVO();
		row.setComplaintNo(vo.getComplaintNo());
		row.setHistSeq(String.valueOf(vcComplaintProcMapper.selectNextHistSeq(vo.getComplaintNo())));
		row.setComplainerNm(vo.getComplainerNm());
		row.setClaimAmt(vo.getClaimAmt());
		row.setChgTypeCd(VcComplaintFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(VcComplaintFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(VcComplaintFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		vcComplaintHistDAO.insertVcComplaintHist(row);
	}

	@Override
	public List<?> retrieveHistory(String complaintNo) throws Exception {
		return vcComplaintProcMapper.selectHistory(complaintNo);
	}

	private void registApproval(VcComplaintVO vo, LoginVO user, String opinionCn) throws Exception {
		VcComplaintAprvVO row = new VcComplaintAprvVO();
		row.setComplaintNo(vo.getComplaintNo());
		row.setAprvSeq(String.valueOf(vcComplaintProcMapper.selectNextAprvSeq(vo.getComplaintNo())));
		row.setComplainerNm(vo.getComplainerNm());
		row.setClaimAmt(vo.getClaimAmt());
		row.setAprvStepCd("01");
		row.setReqUserId(user.getUserId());
		row.setReqDt(DtUtil.today());
		row.setAprvStatCd("01");
		row.setAprvOpinionCn(opinionCn);
		row.setDeputyYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		vcComplaintAprvDAO.insertVcComplaintAprv(row);
	}

	/** 대기 중인 결재를 승인(02)/반려(03)로 바꾼다. */
	private void decide(String complaintNo, String aprvStatCd, LoginVO user, String opinionCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("complaintNo", complaintNo);
		param.put("aprvStatCd", aprvStatCd);
		param.put("userId", user.getUserId());
		param.put("userNm", user.getUserNm());
		param.put("aprvDt", DtUtil.now());
		param.put("opinionCn", opinionCn);
		if (vcComplaintProcMapper.updateApproval(param) == 0) {
			throw new BizRuleException("대기 중인 결재가 없습니다.");
		}
	}

	@Override
	public void requestApproval(String complaintNo, LoginVO user, String opinionCn) throws Exception {
		VcComplaintVO vo = lock(complaintNo);
		if (vcComplaintProcMapper.selectPendingAprvCnt(complaintNo) > 0) {
			throw new BizRuleException("이미 결재 진행 중입니다.");
		}
		registApproval(vo, user, opinionCn);
	}

	@Override
	public void decideApproval(String complaintNo, boolean approved, LoginVO user, String opinionCn) throws Exception {
		lock(complaintNo);
		if (user.getUserId().equals(vcComplaintProcMapper.selectAprvRequester(complaintNo))) {
			throw new BizRuleException("본인이 올린 결재는 직접 처리할 수 없습니다.");
		}
		if (!approved) {
			requireReason(opinionCn, "반려");
		}
		decide(complaintNo, approved ? "02" : "03", user, opinionCn);
	}

	/** 상세가 등록된 건은 상세금액 합계가 요구금액과 같아야 한다. */
	private void checkDetailSum(VcComplaintVO vo) throws Exception {
		BigDecimal sum = vcComplaintProcMapper.selectDetailSum(vo.getComplaintNo());
		if (sum != null && sum.compareTo(AmtUtil.toDec(vo.getClaimAmt())) != 0) {
			throw new BizRuleException("상세금액 합계가 요구금액과 다릅니다. 상세 " + AmtUtil.format(sum.toPlainString()) + ", 요구금액 "
					+ AmtUtil.format(vo.getClaimAmt()));
		}
	}

	/** 기준금액 이상이면 증빙이 있어야 한다. */
	private void checkAttachment(VcComplaintVO vo) throws Exception {
		if (AmtUtil.toDec(vo.getClaimAmt()).compareTo(ATCH_REQUIRED_AMT) >= 0 && vcComplaintProcMapper.selectAtchCnt(vo.getComplaintNo()) == 0) {
			throw new BizRuleException("요구금액 " + AmtUtil.format(ATCH_REQUIRED_AMT.toPlainString()) + "원 이상은 증빙 첨부가 필요합니다.");
		}
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return vcComplaintProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<VcComplaintVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", VcComplaintFlow.openStates());
		return vcComplaintProcMapper.selectOverdue(param);
	}

	@Override
	public List<VcComplaintVO> retrieveForExport(String stdDt) throws Exception {
		return vcComplaintProcMapper.selectForExport(stdDt);
	}
}
