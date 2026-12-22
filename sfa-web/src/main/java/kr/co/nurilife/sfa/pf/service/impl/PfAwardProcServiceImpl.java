package kr.co.nurilife.sfa.pf.service.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.pf.service.PfAwardAprvVO;
import kr.co.nurilife.sfa.pf.service.PfAwardFlow;
import kr.co.nurilife.sfa.pf.service.PfAwardHistVO;
import kr.co.nurilife.sfa.pf.service.PfAwardNotiVO;
import kr.co.nurilife.sfa.pf.service.PfAwardProcService;
import kr.co.nurilife.sfa.pf.service.PfAwardVO;
import kr.co.nurilife.sfa.pf.service.PfAwardValidator;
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
 * @Class Name : PfAwardProcServiceImpl.java
 * @Description : 시상 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.26     정수진         최초생성
 * @ 2022.03.17     이정민         CSR-2022-0022 정렬순서 변경
 * @ 2024.07.19     한승우         CSR-2024-0281 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 영업지원시스템 개발팀 (정수진)
 * @since 2015.07.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("pfAwardProcService")
public class PfAwardProcServiceImpl extends EgovAbstractServiceImpl implements PfAwardProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PfAwardProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 14;

	/** 증빙 첨부가 필요한 기준금액 */
	private static final BigDecimal ATCH_REQUIRED_AMT = new BigDecimal("3000000");

	/** PfAwardProcMapper */
	@Resource(name = "pfAwardProcMapper")
	private PfAwardProcMapper pfAwardProcMapper;

	/** PfAwardHistMapper */
	@Resource(name = "pfAwardHistMapper")
	private PfAwardHistMapper pfAwardHistMapper;

	/** PfAwardAprvMapper */
	@Resource(name = "pfAwardAprvMapper")
	private PfAwardAprvMapper pfAwardAprvMapper;

	/** PfAwardNotiMapper */
	@Resource(name = "pfAwardNotiMapper")
	private PfAwardNotiMapper pfAwardNotiMapper;

	@Override
	public void assign(String awardNo, LoginVO user, String reasonCn) throws Exception {
		PfAwardVO vo = lock(awardNo);
		String aftStatCd = PfAwardFlow.RULE.next("assign", vo.getStatCd());
		PfAwardValidator.check(vo);
		changeStatus(vo, "assign", aftStatCd, user, reasonCn);
	}

	@Override
	public void start(String awardNo, LoginVO user, String reasonCn) throws Exception {
		PfAwardVO vo = lock(awardNo);
		String aftStatCd = PfAwardFlow.RULE.next("start", vo.getStatCd());
		changeStatus(vo, "start", aftStatCd, user, reasonCn);
	}

	@Override
	public void hold(String awardNo, LoginVO user, String reasonCn) throws Exception {
		PfAwardVO vo = lock(awardNo);
		String aftStatCd = PfAwardFlow.RULE.next("hold", vo.getStatCd());
		requireReason(reasonCn, "보류");
		changeStatus(vo, "hold", aftStatCd, user, reasonCn);
	}

	@Override
	public void complete(String awardNo, LoginVO user, String reasonCn) throws Exception {
		PfAwardVO vo = lock(awardNo);
		String aftStatCd = PfAwardFlow.RULE.next("complete", vo.getStatCd());
		checkAttachment(vo);
		if (pfAwardProcMapper.selectPendingAprvCnt(awardNo) > 0) {
			throw new BizRuleException("결재가 끝나지 않은 건입니다.");
		}
		changeStatus(vo, "complete", aftStatCd, user, reasonCn);
	}

	@Override
	public void close(String awardNo, LoginVO user, String reasonCn) throws Exception {
		PfAwardVO vo = lock(awardNo);
		String aftStatCd = PfAwardFlow.RULE.next("close", vo.getStatCd());
		changeStatus(vo, "close", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private PfAwardVO lock(String awardNo) throws Exception {
		PfAwardVO vo = pfAwardProcMapper.selectForUpdate(awardNo);
		if (vo == null) {
			throw new BizRuleException("시상 정보가 없습니다. 번호: " + awardNo);
		}
		return vo;
	}

	private void changeStatus(PfAwardVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("awardNo", vo.getAwardNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (pfAwardProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		registNotice(vo, action, aftStatCd, user);
		LOGGER.info("{} {} : {} -> {} by {}", "시상", vo.getAwardNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(PfAwardVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		PfAwardHistVO row = new PfAwardHistVO();
		row.setAwardNo(vo.getAwardNo());
		row.setHistSeq(String.valueOf(pfAwardProcMapper.selectNextHistSeq(vo.getAwardNo())));
		row.setAwardNm(vo.getAwardNm());
		row.setAwardAmt(vo.getAwardAmt());
		row.setChgTypeCd(PfAwardFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(PfAwardFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(PfAwardFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		pfAwardHistMapper.registPfAwardHist(row);
	}

	@Override
	public List<?> retrieveHistory(String awardNo) throws Exception {
		return pfAwardProcMapper.selectHistory(awardNo);
	}

	/** 직전 처리자에게 결과를 알린다. 본인이 처리한 건은 보내지 않는다. */
	private void registNotice(PfAwardVO vo, String action, String aftStatCd, LoginVO user) throws Exception {
		if (ValidUtil.isEmpty(vo.getProcUserId()) || vo.getProcUserId().equals(user.getUserId())) {
			return;
		}
		PfAwardNotiVO row = new PfAwardNotiVO();
		row.setAwardNo(vo.getAwardNo());
		row.setNotiSeq(String.valueOf(pfAwardProcMapper.selectNextNotiSeq(vo.getAwardNo())));
		row.setAwardNm(vo.getAwardNm());
		row.setAwardAmt(vo.getAwardAmt());
		row.setNotiChannelCd("01");
		row.setNotiTypeCd(PfAwardFlow.actionCode(action));
		row.setRecvUserId(vo.getProcUserId());
		row.setNotiTitleNm("[시상] " + PfAwardFlow.actionName(action));
		row.setNotiCn(vo.getAwardNo() + " 건이 " + PfAwardFlow.RULE.stateName(aftStatCd) + " 상태로 바뀌었습니다.");
		row.setSendDt(DtUtil.now());
		row.setReadYn("N");
		row.setSendResultCd("01");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		pfAwardNotiMapper.registPfAwardNoti(row);
	}

	private void registApproval(PfAwardVO vo, LoginVO user, String opinionCn) throws Exception {
		PfAwardAprvVO row = new PfAwardAprvVO();
		row.setAwardNo(vo.getAwardNo());
		row.setAprvSeq(String.valueOf(pfAwardProcMapper.selectNextAprvSeq(vo.getAwardNo())));
		row.setAwardNm(vo.getAwardNm());
		row.setAwardAmt(vo.getAwardAmt());
		row.setAprvStepCd("01");
		row.setReqUserId(user.getUserId());
		row.setReqDt(DtUtil.today());
		row.setAprvStatCd("01");
		row.setAprvOpinionCn(opinionCn);
		row.setDeputyYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		pfAwardAprvMapper.registPfAwardAprv(row);
	}

	/** 대기 중인 결재를 승인(02)/반려(03)로 바꾼다. */
	private void decide(String awardNo, String aprvStatCd, LoginVO user, String opinionCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("awardNo", awardNo);
		param.put("aprvStatCd", aprvStatCd);
		param.put("userId", user.getUserId());
		param.put("userNm", user.getUserNm());
		param.put("aprvDt", DtUtil.now());
		param.put("opinionCn", opinionCn);
		if (pfAwardProcMapper.updateApproval(param) == 0) {
			throw new BizRuleException("대기 중인 결재가 없습니다.");
		}
	}

	@Override
	public void requestApproval(String awardNo, LoginVO user, String opinionCn) throws Exception {
		PfAwardVO vo = lock(awardNo);
		if (pfAwardProcMapper.selectPendingAprvCnt(awardNo) > 0) {
			throw new BizRuleException("이미 결재 진행 중입니다.");
		}
		registApproval(vo, user, opinionCn);
	}

	@Override
	public void decideApproval(String awardNo, boolean approved, LoginVO user, String opinionCn) throws Exception {
		lock(awardNo);
		if (user.getUserId().equals(pfAwardProcMapper.selectAprvRequester(awardNo))) {
			throw new BizRuleException("본인이 올린 결재는 직접 처리할 수 없습니다.");
		}
		if (!approved) {
			requireReason(opinionCn, "반려");
		}
		decide(awardNo, approved ? "02" : "03", user, opinionCn);
	}

	/** 기준금액 이상이면 증빙이 있어야 한다. */
	private void checkAttachment(PfAwardVO vo) throws Exception {
		if (AmtUtil.toDec(vo.getAwardAmt()).compareTo(ATCH_REQUIRED_AMT) >= 0 && pfAwardProcMapper.selectAtchCnt(vo.getAwardNo()) == 0) {
			throw new BizRuleException("시상금액 " + AmtUtil.format(ATCH_REQUIRED_AMT.toPlainString()) + "원 이상은 증빙 첨부가 필요합니다.");
		}
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return pfAwardProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<PfAwardVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", PfAwardFlow.openStates());
		return pfAwardProcMapper.selectOverdue(param);
	}

	@Override
	public List<PfAwardVO> retrieveForExport(String stdDt) throws Exception {
		return pfAwardProcMapper.selectForExport(stdDt);
	}
}
