package kr.co.nurilife.dws.gv.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.dws.gv.service.GvAccessGrantAprvVO;
import kr.co.nurilife.dws.gv.service.GvAccessGrantFlow;
import kr.co.nurilife.dws.gv.service.GvAccessGrantHistVO;
import kr.co.nurilife.dws.gv.service.GvAccessGrantNotiVO;
import kr.co.nurilife.dws.gv.service.GvAccessGrantProcService;
import kr.co.nurilife.dws.gv.service.GvAccessGrantTrgtVO;
import kr.co.nurilife.dws.gv.service.GvAccessGrantVO;
import kr.co.nurilife.dws.gv.service.GvAccessGrantValidator;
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
 * @Class Name : GvAccessGrantProcServiceImpl.java
 * @Description : 데이터권한 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.14     이정민         최초생성
 * @ 2022.04.02     이정민         CSR-2022-0128 차세대 전환 대응
 * @ 2023.02.11     조은비         CSR-2023-0511 정렬순서 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (이정민)
 * @since 2017.01.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("gvAccessGrantProcService")
public class GvAccessGrantProcServiceImpl extends EgovAbstractServiceImpl implements GvAccessGrantProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(GvAccessGrantProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 2;

	/** GvAccessGrantProcMapper */
	@Resource(name = "gvAccessGrantProcMapper")
	private GvAccessGrantProcMapper gvAccessGrantProcMapper;

	/** GvAccessGrantHistMapper */
	@Resource(name = "gvAccessGrantHistMapper")
	private GvAccessGrantHistMapper gvAccessGrantHistMapper;

	/** GvAccessGrantAprvMapper */
	@Resource(name = "gvAccessGrantAprvMapper")
	private GvAccessGrantAprvMapper gvAccessGrantAprvMapper;

	/** GvAccessGrantNotiMapper */
	@Resource(name = "gvAccessGrantNotiMapper")
	private GvAccessGrantNotiMapper gvAccessGrantNotiMapper;

	@Override
	public void extract(String grantNo, LoginVO user, String reasonCn) throws Exception {
		GvAccessGrantVO vo = lock(grantNo);
		String aftStatCd = GvAccessGrantFlow.RULE.next("extract", vo.getStatCd());
		GvAccessGrantValidator.check(vo);
		changeStatus(vo, "extract", aftStatCd, user, reasonCn);
	}

	@Override
	public void cleanse(String grantNo, LoginVO user, String reasonCn) throws Exception {
		GvAccessGrantVO vo = lock(grantNo);
		String aftStatCd = GvAccessGrantFlow.RULE.next("cleanse", vo.getStatCd());
		changeStatus(vo, "cleanse", aftStatCd, user, reasonCn);
	}

	@Override
	public void load(String grantNo, LoginVO user, String reasonCn) throws Exception {
		GvAccessGrantVO vo = lock(grantNo);
		String aftStatCd = GvAccessGrantFlow.RULE.next("load", vo.getStatCd());
		changeStatus(vo, "load", aftStatCd, user, reasonCn);
	}

	@Override
	public void verify(String grantNo, LoginVO user, String reasonCn) throws Exception {
		GvAccessGrantVO vo = lock(grantNo);
		String aftStatCd = GvAccessGrantFlow.RULE.next("verify", vo.getStatCd());
		if (gvAccessGrantProcMapper.selectPendingAprvCnt(grantNo) > 0) {
			throw new BizRuleException("결재가 끝나지 않은 건입니다.");
		}
		changeStatus(vo, "verify", aftStatCd, user, reasonCn);
	}

	@Override
	public void fail(String grantNo, LoginVO user, String reasonCn) throws Exception {
		GvAccessGrantVO vo = lock(grantNo);
		String aftStatCd = GvAccessGrantFlow.RULE.next("fail", vo.getStatCd());
		requireReason(reasonCn, "오류처리");
		changeStatus(vo, "fail", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private GvAccessGrantVO lock(String grantNo) throws Exception {
		GvAccessGrantVO vo = gvAccessGrantProcMapper.selectForUpdate(grantNo);
		if (vo == null) {
			throw new BizRuleException("데이터권한 정보가 없습니다. 번호: " + grantNo);
		}
		return vo;
	}

	private void changeStatus(GvAccessGrantVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("grantNo", vo.getGrantNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (gvAccessGrantProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		registNotice(vo, action, aftStatCd, user);
		LOGGER.info("{} {} : {} -> {} by {}", "데이터권한", vo.getGrantNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(GvAccessGrantVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		GvAccessGrantHistVO row = new GvAccessGrantHistVO();
		row.setGrantNo(vo.getGrantNo());
		row.setHistSeq(String.valueOf(gvAccessGrantProcMapper.selectNextHistSeq(vo.getGrantNo())));
		row.setUserNm(vo.getUserNm());
		row.setReqDt(vo.getReqDt());
		row.setChgTypeCd(GvAccessGrantFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(GvAccessGrantFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(GvAccessGrantFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		gvAccessGrantHistMapper.registGvAccessGrantHist(row);
	}

	@Override
	public List<?> retrieveHistory(String grantNo) throws Exception {
		return gvAccessGrantProcMapper.selectHistory(grantNo);
	}

	/** 직전 처리자에게 결과를 알린다. 본인이 처리한 건은 보내지 않는다. */
	private void registNotice(GvAccessGrantVO vo, String action, String aftStatCd, LoginVO user) throws Exception {
		if (ValidUtil.isEmpty(vo.getProcUserId()) || vo.getProcUserId().equals(user.getUserId())) {
			return;
		}
		GvAccessGrantNotiVO row = new GvAccessGrantNotiVO();
		row.setGrantNo(vo.getGrantNo());
		row.setNotiSeq(String.valueOf(gvAccessGrantProcMapper.selectNextNotiSeq(vo.getGrantNo())));
		row.setUserNm(vo.getUserNm());
		row.setReqDt(vo.getReqDt());
		row.setNotiChannelCd("01");
		row.setNotiTypeCd(GvAccessGrantFlow.actionCode(action));
		row.setRecvUserId(vo.getProcUserId());
		row.setNotiTitleNm("[데이터권한] " + GvAccessGrantFlow.actionName(action));
		row.setNotiCn(vo.getGrantNo() + " 건이 " + GvAccessGrantFlow.RULE.stateName(aftStatCd) + " 상태로 바뀌었습니다.");
		row.setSendDt(DtUtil.now());
		row.setReadYn("N");
		row.setSendResultCd("01");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		gvAccessGrantNotiMapper.registGvAccessGrantNoti(row);
	}

	private void registApproval(GvAccessGrantVO vo, LoginVO user, String opinionCn) throws Exception {
		GvAccessGrantAprvVO row = new GvAccessGrantAprvVO();
		row.setGrantNo(vo.getGrantNo());
		row.setAprvSeq(String.valueOf(gvAccessGrantProcMapper.selectNextAprvSeq(vo.getGrantNo())));
		row.setUserNm(vo.getUserNm());
		row.setAprvStepCd("01");
		row.setReqUserId(user.getUserId());
		row.setReqDt(DtUtil.today());
		row.setAprvStatCd("01");
		row.setAprvOpinionCn(opinionCn);
		row.setDeputyYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		gvAccessGrantAprvMapper.registGvAccessGrantAprv(row);
	}

	/** 대기 중인 결재를 승인(02)/반려(03)로 바꾼다. */
	private void decide(String grantNo, String aprvStatCd, LoginVO user, String opinionCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("grantNo", grantNo);
		param.put("aprvStatCd", aprvStatCd);
		param.put("userId", user.getUserId());
		param.put("userNm", user.getUserNm());
		param.put("aprvDt", DtUtil.now());
		param.put("opinionCn", opinionCn);
		if (gvAccessGrantProcMapper.updateApproval(param) == 0) {
			throw new BizRuleException("대기 중인 결재가 없습니다.");
		}
	}

	@Override
	public void requestApproval(String grantNo, LoginVO user, String opinionCn) throws Exception {
		GvAccessGrantVO vo = lock(grantNo);
		if (gvAccessGrantProcMapper.selectPendingAprvCnt(grantNo) > 0) {
			throw new BizRuleException("이미 결재 진행 중입니다.");
		}
		registApproval(vo, user, opinionCn);
	}

	@Override
	public void decideApproval(String grantNo, boolean approved, LoginVO user, String opinionCn) throws Exception {
		lock(grantNo);
		if (user.getUserId().equals(gvAccessGrantProcMapper.selectAprvRequester(grantNo))) {
			throw new BizRuleException("본인이 올린 결재는 직접 처리할 수 없습니다.");
		}
		if (!approved) {
			requireReason(opinionCn, "반려");
		}
		decide(grantNo, approved ? "02" : "03", user, opinionCn);
	}

	@Override
	public int extractTarget(String extrDt, LoginVO user) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("extrDt", extrDt);
		param.put("userId", user.getUserId());
		gvAccessGrantProcMapper.deleteOpenTrgt(extrDt);
		return gvAccessGrantProcMapper.insertTrgt(param);
	}

	@Override
	public List<GvAccessGrantTrgtVO> retrieveOpenTarget(String extrDt) throws Exception {
		return gvAccessGrantProcMapper.selectOpenTrgt(extrDt);
	}

	@Override
	public void recordTarget(GvAccessGrantTrgtVO target, String procResultCd, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("extrDt", target.getExtrDt());
		param.put("trgtSeq", target.getTrgtSeq());
		param.put("procYn", "01".equals(procResultCd) ? "Y" : "N");
		param.put("procDt", DtUtil.today());
		param.put("procResultCd", procResultCd);
		param.put("reasonCn", reasonCn);
		gvAccessGrantProcMapper.updateTrgtResult(param);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return gvAccessGrantProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<GvAccessGrantVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", GvAccessGrantFlow.openStates());
		return gvAccessGrantProcMapper.selectOverdue(param);
	}

	@Override
	public List<GvAccessGrantVO> retrieveForExport(String stdDt) throws Exception {
		return gvAccessGrantProcMapper.selectForExport(stdDt);
	}
}
