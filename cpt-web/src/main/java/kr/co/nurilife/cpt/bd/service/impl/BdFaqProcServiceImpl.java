package kr.co.nurilife.cpt.bd.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.bd.service.BdFaqAprvVO;
import kr.co.nurilife.cpt.bd.service.BdFaqCrctVO;
import kr.co.nurilife.cpt.bd.service.BdFaqFlow;
import kr.co.nurilife.cpt.bd.service.BdFaqHistVO;
import kr.co.nurilife.cpt.bd.service.BdFaqProcService;
import kr.co.nurilife.cpt.bd.service.BdFaqVO;
import kr.co.nurilife.cpt.bd.service.BdFaqValidator;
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
 * @Class Name : BdFaqProcServiceImpl.java
 * @Description : 자주묻는질문 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.07     윤태식         최초생성
 * @ 2019.08.01     한승우         CSR-2019-0203 페이징 오류 수정
 * @ 2021.01.18     정수진         CSR-2021-0495 예외처리 보완
 * @ 2024.10.28     정수진         CSR-2024-0863 불필요 로그 정리
 *
 * @author 누리생명 고객포털 개발팀 (윤태식)
 * @since 2018.03.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("bdFaqProcService")
public class BdFaqProcServiceImpl extends EgovAbstractServiceImpl implements BdFaqProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(BdFaqProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 10;

	/** BdFaqProcMapper */
	@Resource(name = "bdFaqProcMapper")
	private BdFaqProcMapper bdFaqProcMapper;

	/** BdFaqHistMapper */
	@Resource(name = "bdFaqHistMapper")
	private BdFaqHistMapper bdFaqHistMapper;

	/** BdFaqAprvMapper */
	@Resource(name = "bdFaqAprvMapper")
	private BdFaqAprvMapper bdFaqAprvMapper;

	/** BdFaqCrctMapper */
	@Resource(name = "bdFaqCrctMapper")
	private BdFaqCrctMapper bdFaqCrctMapper;

	@Override
	public void verify(String faqNo, LoginVO user, String reasonCn) throws Exception {
		BdFaqVO vo = lock(faqNo);
		String aftStatCd = BdFaqFlow.RULE.next("verify", vo.getStatCd());
		BdFaqValidator.check(vo);
		changeStatus(vo, "verify", aftStatCd, user, reasonCn);
	}

	@Override
	public void receive(String faqNo, LoginVO user, String reasonCn) throws Exception {
		BdFaqVO vo = lock(faqNo);
		String aftStatCd = BdFaqFlow.RULE.next("receive", vo.getStatCd());
		changeStatus(vo, "receive", aftStatCd, user, reasonCn);
	}

	@Override
	public void supplement(String faqNo, LoginVO user, String reasonCn) throws Exception {
		BdFaqVO vo = lock(faqNo);
		String aftStatCd = BdFaqFlow.RULE.next("supplement", vo.getStatCd());
		requireReason(reasonCn, "보완요청");
		changeStatus(vo, "supplement", aftStatCd, user, reasonCn);
	}

	@Override
	public void complete(String faqNo, LoginVO user, String reasonCn) throws Exception {
		BdFaqVO vo = lock(faqNo);
		String aftStatCd = BdFaqFlow.RULE.next("complete", vo.getStatCd());
		if (bdFaqProcMapper.selectPendingAprvCnt(faqNo) > 0) {
			throw new BizRuleException("결재가 끝나지 않은 건입니다.");
		}
		changeStatus(vo, "complete", aftStatCd, user, reasonCn);
	}

	@Override
	public void withdraw(String faqNo, LoginVO user, String reasonCn) throws Exception {
		BdFaqVO vo = lock(faqNo);
		String aftStatCd = BdFaqFlow.RULE.next("withdraw", vo.getStatCd());
		requireReason(reasonCn, "신청취소");
		changeStatus(vo, "withdraw", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private BdFaqVO lock(String faqNo) throws Exception {
		BdFaqVO vo = bdFaqProcMapper.selectForUpdate(faqNo);
		if (vo == null) {
			throw new BizRuleException("자주묻는질문 정보가 없습니다. 번호: " + faqNo);
		}
		return vo;
	}

	private void changeStatus(BdFaqVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("faqNo", vo.getFaqNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (bdFaqProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "자주묻는질문", vo.getFaqNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(BdFaqVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		BdFaqHistVO row = new BdFaqHistVO();
		row.setFaqNo(vo.getFaqNo());
		row.setHistSeq(String.valueOf(bdFaqProcMapper.selectNextHistSeq(vo.getFaqNo())));
		row.setFaqNm(vo.getFaqNm());
		row.setApplyDt(vo.getApplyDt());
		row.setChgTypeCd(BdFaqFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(BdFaqFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(BdFaqFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		bdFaqHistMapper.registBdFaqHist(row);
	}

	@Override
	public List<?> retrieveHistory(String faqNo) throws Exception {
		return bdFaqProcMapper.selectHistory(faqNo);
	}

	private void registApproval(BdFaqVO vo, LoginVO user, String opinionCn) throws Exception {
		BdFaqAprvVO row = new BdFaqAprvVO();
		row.setFaqNo(vo.getFaqNo());
		row.setAprvSeq(String.valueOf(bdFaqProcMapper.selectNextAprvSeq(vo.getFaqNo())));
		row.setFaqNm(vo.getFaqNm());
		row.setApplyDt(vo.getApplyDt());
		row.setAprvStepCd("01");
		row.setReqUserId(user.getUserId());
		row.setReqDt(DtUtil.today());
		row.setAprvStatCd("01");
		row.setAprvOpinionCn(opinionCn);
		row.setDeputyYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		bdFaqAprvMapper.registBdFaqAprv(row);
	}

	/** 대기 중인 결재를 승인(02)/반려(03)로 바꾼다. */
	private void decide(String faqNo, String aprvStatCd, LoginVO user, String opinionCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("faqNo", faqNo);
		param.put("aprvStatCd", aprvStatCd);
		param.put("userId", user.getUserId());
		param.put("userNm", user.getUserNm());
		param.put("aprvDt", DtUtil.now());
		param.put("opinionCn", opinionCn);
		if (bdFaqProcMapper.updateApproval(param) == 0) {
			throw new BizRuleException("대기 중인 결재가 없습니다.");
		}
	}

	@Override
	public void requestApproval(String faqNo, LoginVO user, String opinionCn) throws Exception {
		BdFaqVO vo = lock(faqNo);
		if (bdFaqProcMapper.selectPendingAprvCnt(faqNo) > 0) {
			throw new BizRuleException("이미 결재 진행 중입니다.");
		}
		registApproval(vo, user, opinionCn);
	}

	@Override
	public void decideApproval(String faqNo, boolean approved, LoginVO user, String opinionCn) throws Exception {
		lock(faqNo);
		if (user.getUserId().equals(bdFaqProcMapper.selectAprvRequester(faqNo))) {
			throw new BizRuleException("본인이 올린 결재는 직접 처리할 수 없습니다.");
		}
		if (!approved) {
			requireReason(opinionCn, "반려");
		}
		decide(faqNo, approved ? "02" : "03", user, opinionCn);
	}

	@Override
	public int summarizeDaily(String stdDt, String jobRunNo) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("stdDt", stdDt);
		param.put("befDt", DtUtil.addDays(stdDt, -1));
		param.put("monthStartDt", stdDt.substring(0, 6) + "01");
		param.put("jobRunNo", jobRunNo);
		bdFaqProcMapper.deleteDaySum(stdDt);
		return bdFaqProcMapper.insertDaySum(param);
	}

	@Override
	public void correct(String faqNo, String aftValue, String reasonCn, LoginVO user) throws Exception {
		requireReason(reasonCn, "정정");
		BdFaqVO vo = lock(faqNo);
		BdFaqCrctVO row = new BdFaqCrctVO();
		row.setFaqNo(faqNo);
		row.setCrctSeq(String.valueOf(bdFaqProcMapper.selectNextCrctSeq(faqNo)));
		row.setFaqNm(vo.getFaqNm());
		row.setApplyDt(vo.getApplyDt());
		row.setCrctTypeCd("01");
		row.setCrctItemNm("질문");
		row.setBefCrctCn(vo.getFaqNm());
		row.setAftCrctCn(aftValue);
		row.setCrctReasonCn(reasonCn);
		row.setCrctUserId(user.getUserId());
		row.setCrctDt(DtUtil.today());
		row.setAprvYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());

		// 바꾼 값이 업무 규칙에 맞는지 확인한 뒤 반영
		vo.setFaqNm(aftValue);
		BdFaqValidator.check(vo);
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("faqNo", faqNo);
		param.put("aftValue", aftValue);
		param.put("userId", user.getUserId());
		bdFaqProcMapper.updateCorrectValue(param);
		bdFaqCrctMapper.registBdFaqCrct(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return bdFaqProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<BdFaqVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", BdFaqFlow.openStates());
		return bdFaqProcMapper.selectOverdue(param);
	}

	@Override
	public List<BdFaqVO> retrieveForExport(String stdDt) throws Exception {
		return bdFaqProcMapper.selectForExport(stdDt);
	}
}
