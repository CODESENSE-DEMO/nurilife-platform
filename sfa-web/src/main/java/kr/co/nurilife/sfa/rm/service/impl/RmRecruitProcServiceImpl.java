package kr.co.nurilife.sfa.rm.service.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.rm.service.RmRecruitAprvVO;
import kr.co.nurilife.sfa.rm.service.RmRecruitFlow;
import kr.co.nurilife.sfa.rm.service.RmRecruitHistVO;
import kr.co.nurilife.sfa.rm.service.RmRecruitNotiVO;
import kr.co.nurilife.sfa.rm.service.RmRecruitProcService;
import kr.co.nurilife.sfa.rm.service.RmRecruitVO;
import kr.co.nurilife.sfa.rm.service.RmRecruitValidator;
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
 * @Class Name : RmRecruitProcServiceImpl.java
 * @Description : 위촉 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.05     한승우         최초생성
 * @ 2018.03.21     조은비         CSR-2018-0079 차세대 전환 대응
 * @ 2018.11.23     조은비         CSR-2018-0076 검색조건 기본값 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (한승우)
 * @since 2015.07.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rmRecruitProcService")
public class RmRecruitProcServiceImpl extends EgovAbstractServiceImpl implements RmRecruitProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RmRecruitProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 14;

	/** 증빙 첨부가 필요한 기준금액 */
	private static final BigDecimal ATCH_REQUIRED_AMT = new BigDecimal("3000000");

	/** RmRecruitProcMapper */
	@Resource(name = "rmRecruitProcMapper")
	private RmRecruitProcMapper rmRecruitProcMapper;

	/** RmRecruitHistMapper */
	@Resource(name = "rmRecruitHistMapper")
	private RmRecruitHistMapper rmRecruitHistMapper;

	/** RmRecruitAprvMapper */
	@Resource(name = "rmRecruitAprvMapper")
	private RmRecruitAprvMapper rmRecruitAprvMapper;

	/** RmRecruitNotiMapper */
	@Resource(name = "rmRecruitNotiMapper")
	private RmRecruitNotiMapper rmRecruitNotiMapper;

	@Override
	public void assign(String recruitNo, LoginVO user, String reasonCn) throws Exception {
		RmRecruitVO vo = lock(recruitNo);
		String aftStatCd = RmRecruitFlow.RULE.next("assign", vo.getStatCd());
		RmRecruitValidator.check(vo);
		changeStatus(vo, "assign", aftStatCd, user, reasonCn);
	}

	@Override
	public void start(String recruitNo, LoginVO user, String reasonCn) throws Exception {
		RmRecruitVO vo = lock(recruitNo);
		String aftStatCd = RmRecruitFlow.RULE.next("start", vo.getStatCd());
		changeStatus(vo, "start", aftStatCd, user, reasonCn);
	}

	@Override
	public void hold(String recruitNo, LoginVO user, String reasonCn) throws Exception {
		RmRecruitVO vo = lock(recruitNo);
		String aftStatCd = RmRecruitFlow.RULE.next("hold", vo.getStatCd());
		requireReason(reasonCn, "보류");
		changeStatus(vo, "hold", aftStatCd, user, reasonCn);
	}

	@Override
	public void complete(String recruitNo, LoginVO user, String reasonCn) throws Exception {
		RmRecruitVO vo = lock(recruitNo);
		String aftStatCd = RmRecruitFlow.RULE.next("complete", vo.getStatCd());
		checkAttachment(vo);
		if (rmRecruitProcMapper.selectPendingAprvCnt(recruitNo) > 0) {
			throw new BizRuleException("결재가 끝나지 않은 건입니다.");
		}
		changeStatus(vo, "complete", aftStatCd, user, reasonCn);
	}

	@Override
	public void close(String recruitNo, LoginVO user, String reasonCn) throws Exception {
		RmRecruitVO vo = lock(recruitNo);
		String aftStatCd = RmRecruitFlow.RULE.next("close", vo.getStatCd());
		changeStatus(vo, "close", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private RmRecruitVO lock(String recruitNo) throws Exception {
		RmRecruitVO vo = rmRecruitProcMapper.selectForUpdate(recruitNo);
		if (vo == null) {
			throw new BizRuleException("위촉 정보가 없습니다. 번호: " + recruitNo);
		}
		return vo;
	}

	private void changeStatus(RmRecruitVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("recruitNo", vo.getRecruitNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (rmRecruitProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		registNotice(vo, action, aftStatCd, user);
		LOGGER.info("{} {} : {} -> {} by {}", "위촉", vo.getRecruitNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(RmRecruitVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		RmRecruitHistVO row = new RmRecruitHistVO();
		row.setRecruitNo(vo.getRecruitNo());
		row.setHistSeq(String.valueOf(rmRecruitProcMapper.selectNextHistSeq(vo.getRecruitNo())));
		row.setAgentNm(vo.getAgentNm());
		row.setSettleAmt(vo.getSettleAmt());
		row.setChgTypeCd(RmRecruitFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(RmRecruitFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(RmRecruitFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		rmRecruitHistMapper.registRmRecruitHist(row);
	}

	@Override
	public List<?> retrieveHistory(String recruitNo) throws Exception {
		return rmRecruitProcMapper.selectHistory(recruitNo);
	}

	/** 직전 처리자에게 결과를 알린다. 본인이 처리한 건은 보내지 않는다. */
	private void registNotice(RmRecruitVO vo, String action, String aftStatCd, LoginVO user) throws Exception {
		if (ValidUtil.isEmpty(vo.getProcUserId()) || vo.getProcUserId().equals(user.getUserId())) {
			return;
		}
		RmRecruitNotiVO row = new RmRecruitNotiVO();
		row.setRecruitNo(vo.getRecruitNo());
		row.setNotiSeq(String.valueOf(rmRecruitProcMapper.selectNextNotiSeq(vo.getRecruitNo())));
		row.setAgentNm(vo.getAgentNm());
		row.setSettleAmt(vo.getSettleAmt());
		row.setNotiChannelCd("01");
		row.setNotiTypeCd(RmRecruitFlow.actionCode(action));
		row.setRecvUserId(vo.getProcUserId());
		row.setNotiTitleNm("[위촉] " + RmRecruitFlow.actionName(action));
		row.setNotiCn(vo.getRecruitNo() + " 건이 " + RmRecruitFlow.RULE.stateName(aftStatCd) + " 상태로 바뀌었습니다.");
		row.setSendDt(DtUtil.now());
		row.setReadYn("N");
		row.setSendResultCd("01");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		rmRecruitNotiMapper.registRmRecruitNoti(row);
	}

	private void registApproval(RmRecruitVO vo, LoginVO user, String opinionCn) throws Exception {
		RmRecruitAprvVO row = new RmRecruitAprvVO();
		row.setRecruitNo(vo.getRecruitNo());
		row.setAprvSeq(String.valueOf(rmRecruitProcMapper.selectNextAprvSeq(vo.getRecruitNo())));
		row.setAgentNm(vo.getAgentNm());
		row.setSettleAmt(vo.getSettleAmt());
		row.setAprvStepCd("01");
		row.setReqUserId(user.getUserId());
		row.setReqDt(DtUtil.today());
		row.setAprvStatCd("01");
		row.setAprvOpinionCn(opinionCn);
		row.setDeputyYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		rmRecruitAprvMapper.registRmRecruitAprv(row);
	}

	/** 대기 중인 결재를 승인(02)/반려(03)로 바꾼다. */
	private void decide(String recruitNo, String aprvStatCd, LoginVO user, String opinionCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("recruitNo", recruitNo);
		param.put("aprvStatCd", aprvStatCd);
		param.put("userId", user.getUserId());
		param.put("userNm", user.getUserNm());
		param.put("aprvDt", DtUtil.now());
		param.put("opinionCn", opinionCn);
		if (rmRecruitProcMapper.updateApproval(param) == 0) {
			throw new BizRuleException("대기 중인 결재가 없습니다.");
		}
	}

	@Override
	public void requestApproval(String recruitNo, LoginVO user, String opinionCn) throws Exception {
		RmRecruitVO vo = lock(recruitNo);
		if (rmRecruitProcMapper.selectPendingAprvCnt(recruitNo) > 0) {
			throw new BizRuleException("이미 결재 진행 중입니다.");
		}
		registApproval(vo, user, opinionCn);
	}

	@Override
	public void decideApproval(String recruitNo, boolean approved, LoginVO user, String opinionCn) throws Exception {
		lock(recruitNo);
		if (user.getUserId().equals(rmRecruitProcMapper.selectAprvRequester(recruitNo))) {
			throw new BizRuleException("본인이 올린 결재는 직접 처리할 수 없습니다.");
		}
		if (!approved) {
			requireReason(opinionCn, "반려");
		}
		decide(recruitNo, approved ? "02" : "03", user, opinionCn);
	}

	/** 기준금액 이상이면 증빙이 있어야 한다. */
	private void checkAttachment(RmRecruitVO vo) throws Exception {
		if (AmtUtil.toDec(vo.getSettleAmt()).compareTo(ATCH_REQUIRED_AMT) >= 0 && rmRecruitProcMapper.selectAtchCnt(vo.getRecruitNo()) == 0) {
			throw new BizRuleException("정착지원금액 " + AmtUtil.format(ATCH_REQUIRED_AMT.toPlainString()) + "원 이상은 증빙 첨부가 필요합니다.");
		}
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return rmRecruitProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<RmRecruitVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", RmRecruitFlow.openStates());
		return rmRecruitProcMapper.selectOverdue(param);
	}

	@Override
	public List<RmRecruitVO> retrieveForExport(String stdDt) throws Exception {
		return rmRecruitProcMapper.selectForExport(stdDt);
	}
}
