package kr.co.nurilife.fis.ap.service.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.fis.ap.service.ApVendorAprvVO;
import kr.co.nurilife.fis.ap.service.ApVendorCrctVO;
import kr.co.nurilife.fis.ap.service.ApVendorFlow;
import kr.co.nurilife.fis.ap.service.ApVendorHistVO;
import kr.co.nurilife.fis.ap.service.ApVendorProcService;
import kr.co.nurilife.fis.ap.service.ApVendorVO;
import kr.co.nurilife.fis.ap.service.ApVendorValidator;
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
 * @Class Name : ApVendorProcServiceImpl.java
 * @Description : 거래처 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.21     정수진         최초생성
 * @ 2013.10.04     강민호         CSR-2013-0866 정렬순서 변경
 * @ 2016.09.18     황보람         CSR-2016-0159 금감원 지적사항 반영
 * @ 2022.09.22     오지은         CSR-2022-0673 금감원 지적사항 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (정수진)
 * @since 2012.04.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("apVendorProcService")
public class ApVendorProcServiceImpl extends EgovAbstractServiceImpl implements ApVendorProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ApVendorProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 30;

	/** 증빙 첨부가 필요한 기준금액 */
	private static final BigDecimal ATCH_REQUIRED_AMT = new BigDecimal("5000000");

	/** ApVendorProcMapper */
	@Resource(name = "apVendorProcMapper")
	private ApVendorProcMapper apVendorProcMapper;

	/** ApVendorHistDAO */
	@Resource(name = "apVendorHistDAO")
	private ApVendorHistDAO apVendorHistDAO;

	/** ApVendorAprvDAO */
	@Resource(name = "apVendorAprvDAO")
	private ApVendorAprvDAO apVendorAprvDAO;

	/** ApVendorCrctDAO */
	@Resource(name = "apVendorCrctDAO")
	private ApVendorCrctDAO apVendorCrctDAO;

	@Override
	public void requestAprv(String vendorCd, LoginVO user, String reasonCn) throws Exception {
		ApVendorVO vo = lock(vendorCd);
		String aftStatCd = ApVendorFlow.RULE.next("requestAprv", vo.getStatCd());
		ApVendorValidator.check(vo);
		changeStatus(vo, "requestAprv", aftStatCd, user, reasonCn);
		registApproval(vo, user, reasonCn);
	}

	@Override
	public void approve(String vendorCd, LoginVO user, String reasonCn) throws Exception {
		ApVendorVO vo = lock(vendorCd);
		String aftStatCd = ApVendorFlow.RULE.next("approve", vo.getStatCd());
		if (user.getUserId().equals(vo.getProcUserId())) {
			throw new BizRuleException("본인이 승인요청한 건은 직접 승인할 수 없습니다.");
		}
		changeStatus(vo, "approve", aftStatCd, user, reasonCn);
		decide(vendorCd, "02", user, reasonCn);
	}

	@Override
	public void reject(String vendorCd, LoginVO user, String reasonCn) throws Exception {
		ApVendorVO vo = lock(vendorCd);
		String aftStatCd = ApVendorFlow.RULE.next("reject", vo.getStatCd());
		requireReason(reasonCn, "반려");
		changeStatus(vo, "reject", aftStatCd, user, reasonCn);
		decide(vendorCd, "03", user, reasonCn);
	}

	@Override
	public void post(String vendorCd, LoginVO user, String reasonCn) throws Exception {
		ApVendorVO vo = lock(vendorCd);
		String aftStatCd = ApVendorFlow.RULE.next("post", vo.getStatCd());
		checkAttachment(vo);
		changeStatus(vo, "post", aftStatCd, user, reasonCn);
	}

	@Override
	public void cancel(String vendorCd, LoginVO user, String reasonCn) throws Exception {
		ApVendorVO vo = lock(vendorCd);
		String aftStatCd = ApVendorFlow.RULE.next("cancel", vo.getStatCd());
		requireReason(reasonCn, "취소");
		changeStatus(vo, "cancel", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private ApVendorVO lock(String vendorCd) throws Exception {
		ApVendorVO vo = apVendorProcMapper.selectForUpdate(vendorCd);
		if (vo == null) {
			throw new BizRuleException("거래처 정보가 없습니다. 번호: " + vendorCd);
		}
		return vo;
	}

	private void changeStatus(ApVendorVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("vendorCd", vo.getVendorCd());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (apVendorProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "거래처", vo.getVendorCd(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(ApVendorVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		ApVendorHistVO row = new ApVendorHistVO();
		row.setVendorCd(vo.getVendorCd());
		row.setHistSeq(String.valueOf(apVendorProcMapper.selectNextHistSeq(vo.getVendorCd())));
		row.setVendorNm(vo.getVendorNm());
		row.setCreditLimitAmt(vo.getCreditLimitAmt());
		row.setChgTypeCd(ApVendorFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(ApVendorFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(ApVendorFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		apVendorHistDAO.insertApVendorHist(row);
	}

	@Override
	public List<?> retrieveHistory(String vendorCd) throws Exception {
		return apVendorProcMapper.selectHistory(vendorCd);
	}

	private void registApproval(ApVendorVO vo, LoginVO user, String opinionCn) throws Exception {
		ApVendorAprvVO row = new ApVendorAprvVO();
		row.setVendorCd(vo.getVendorCd());
		row.setAprvSeq(String.valueOf(apVendorProcMapper.selectNextAprvSeq(vo.getVendorCd())));
		row.setVendorNm(vo.getVendorNm());
		row.setCreditLimitAmt(vo.getCreditLimitAmt());
		row.setAprvStepCd("01");
		row.setReqUserId(user.getUserId());
		row.setReqDt(DtUtil.today());
		row.setAprvStatCd("01");
		row.setAprvOpinionCn(opinionCn);
		row.setDeputyYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		apVendorAprvDAO.insertApVendorAprv(row);
	}

	/** 대기 중인 결재를 승인(02)/반려(03)로 바꾼다. */
	private void decide(String vendorCd, String aprvStatCd, LoginVO user, String opinionCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("vendorCd", vendorCd);
		param.put("aprvStatCd", aprvStatCd);
		param.put("userId", user.getUserId());
		param.put("userNm", user.getUserNm());
		param.put("aprvDt", DtUtil.now());
		param.put("opinionCn", opinionCn);
		if (apVendorProcMapper.updateApproval(param) == 0) {
			throw new BizRuleException("대기 중인 결재가 없습니다.");
		}
	}

	/** 기준금액 이상이면 증빙이 있어야 한다. */
	private void checkAttachment(ApVendorVO vo) throws Exception {
		if (AmtUtil.toDec(vo.getCreditLimitAmt()).compareTo(ATCH_REQUIRED_AMT) >= 0 && apVendorProcMapper.selectAtchCnt(vo.getVendorCd()) == 0) {
			throw new BizRuleException("여신한도금액 " + AmtUtil.format(ATCH_REQUIRED_AMT.toPlainString()) + "원 이상은 증빙 첨부가 필요합니다.");
		}
	}

	@Override
	public void correct(String vendorCd, String aftValue, String reasonCn, LoginVO user) throws Exception {
		requireReason(reasonCn, "정정");
		ApVendorVO vo = lock(vendorCd);
		ApVendorCrctVO row = new ApVendorCrctVO();
		row.setVendorCd(vendorCd);
		row.setCrctSeq(String.valueOf(apVendorProcMapper.selectNextCrctSeq(vendorCd)));
		row.setVendorNm(vo.getVendorNm());
		row.setCreditLimitAmt(vo.getCreditLimitAmt());
		row.setCrctTypeCd("01");
		row.setCrctItemNm("여신한도금액");
		row.setBefCrctAmt(vo.getCreditLimitAmt());
		row.setAftCrctAmt(aftValue);
		row.setCrctReasonCn(reasonCn);
		row.setCrctUserId(user.getUserId());
		row.setCrctDt(DtUtil.today());
		row.setAprvYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());

		// 바꾼 값이 업무 규칙에 맞는지 확인한 뒤 반영
		vo.setCreditLimitAmt(aftValue);
		ApVendorValidator.check(vo);
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("vendorCd", vendorCd);
		param.put("aftValue", aftValue);
		param.put("userId", user.getUserId());
		apVendorProcMapper.updateCorrectValue(param);
		apVendorCrctDAO.insertApVendorCrct(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return apVendorProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<ApVendorVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", ApVendorFlow.openStates());
		return apVendorProcMapper.selectOverdue(param);
	}

	@Override
	public List<ApVendorVO> retrieveForExport(String stdDt) throws Exception {
		return apVendorProcMapper.selectForExport(stdDt);
	}
}
