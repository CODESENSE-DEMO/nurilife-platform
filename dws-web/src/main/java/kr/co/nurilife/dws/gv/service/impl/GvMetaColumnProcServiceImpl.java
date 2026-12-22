package kr.co.nurilife.dws.gv.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.dws.gv.service.GvMetaColumnAprvVO;
import kr.co.nurilife.dws.gv.service.GvMetaColumnCrctVO;
import kr.co.nurilife.dws.gv.service.GvMetaColumnFlow;
import kr.co.nurilife.dws.gv.service.GvMetaColumnHistVO;
import kr.co.nurilife.dws.gv.service.GvMetaColumnProcService;
import kr.co.nurilife.dws.gv.service.GvMetaColumnVO;
import kr.co.nurilife.dws.gv.service.GvMetaColumnValidator;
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
 * @Class Name : GvMetaColumnProcServiceImpl.java
 * @Description : 컬럼메타 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.01     신미경         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (신미경)
 * @since 2017.01.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("gvMetaColumnProcService")
public class GvMetaColumnProcServiceImpl extends EgovAbstractServiceImpl implements GvMetaColumnProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(GvMetaColumnProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 2;

	/** GvMetaColumnProcMapper */
	@Resource(name = "gvMetaColumnProcMapper")
	private GvMetaColumnProcMapper gvMetaColumnProcMapper;

	/** GvMetaColumnHistMapper */
	@Resource(name = "gvMetaColumnHistMapper")
	private GvMetaColumnHistMapper gvMetaColumnHistMapper;

	/** GvMetaColumnAprvMapper */
	@Resource(name = "gvMetaColumnAprvMapper")
	private GvMetaColumnAprvMapper gvMetaColumnAprvMapper;

	/** GvMetaColumnCrctMapper */
	@Resource(name = "gvMetaColumnCrctMapper")
	private GvMetaColumnCrctMapper gvMetaColumnCrctMapper;

	@Override
	public void extract(String metaNo, LoginVO user, String reasonCn) throws Exception {
		GvMetaColumnVO vo = lock(metaNo);
		String aftStatCd = GvMetaColumnFlow.RULE.next("extract", vo.getStatCd());
		GvMetaColumnValidator.check(vo);
		changeStatus(vo, "extract", aftStatCd, user, reasonCn);
	}

	@Override
	public void cleanse(String metaNo, LoginVO user, String reasonCn) throws Exception {
		GvMetaColumnVO vo = lock(metaNo);
		String aftStatCd = GvMetaColumnFlow.RULE.next("cleanse", vo.getStatCd());
		changeStatus(vo, "cleanse", aftStatCd, user, reasonCn);
	}

	@Override
	public void load(String metaNo, LoginVO user, String reasonCn) throws Exception {
		GvMetaColumnVO vo = lock(metaNo);
		String aftStatCd = GvMetaColumnFlow.RULE.next("load", vo.getStatCd());
		changeStatus(vo, "load", aftStatCd, user, reasonCn);
	}

	@Override
	public void verify(String metaNo, LoginVO user, String reasonCn) throws Exception {
		GvMetaColumnVO vo = lock(metaNo);
		String aftStatCd = GvMetaColumnFlow.RULE.next("verify", vo.getStatCd());
		if (gvMetaColumnProcMapper.selectPendingAprvCnt(metaNo) > 0) {
			throw new BizRuleException("결재가 끝나지 않은 건입니다.");
		}
		changeStatus(vo, "verify", aftStatCd, user, reasonCn);
	}

	@Override
	public void fail(String metaNo, LoginVO user, String reasonCn) throws Exception {
		GvMetaColumnVO vo = lock(metaNo);
		String aftStatCd = GvMetaColumnFlow.RULE.next("fail", vo.getStatCd());
		requireReason(reasonCn, "오류처리");
		changeStatus(vo, "fail", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private GvMetaColumnVO lock(String metaNo) throws Exception {
		GvMetaColumnVO vo = gvMetaColumnProcMapper.selectForUpdate(metaNo);
		if (vo == null) {
			throw new BizRuleException("컬럼메타 정보가 없습니다. 번호: " + metaNo);
		}
		return vo;
	}

	private void changeStatus(GvMetaColumnVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("metaNo", vo.getMetaNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (gvMetaColumnProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "컬럼메타", vo.getMetaNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(GvMetaColumnVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		GvMetaColumnHistVO row = new GvMetaColumnHistVO();
		row.setMetaNo(vo.getMetaNo());
		row.setHistSeq(String.valueOf(gvMetaColumnProcMapper.selectNextHistSeq(vo.getMetaNo())));
		row.setTableNm(vo.getTableNm());
		row.setRegistDt(vo.getRegistDt());
		row.setChgTypeCd(GvMetaColumnFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(GvMetaColumnFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(GvMetaColumnFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		gvMetaColumnHistMapper.registGvMetaColumnHist(row);
	}

	@Override
	public List<?> retrieveHistory(String metaNo) throws Exception {
		return gvMetaColumnProcMapper.selectHistory(metaNo);
	}

	private void registApproval(GvMetaColumnVO vo, LoginVO user, String opinionCn) throws Exception {
		GvMetaColumnAprvVO row = new GvMetaColumnAprvVO();
		row.setMetaNo(vo.getMetaNo());
		row.setAprvSeq(String.valueOf(gvMetaColumnProcMapper.selectNextAprvSeq(vo.getMetaNo())));
		row.setTableNm(vo.getTableNm());
		row.setRegistDt(vo.getRegistDt());
		row.setAprvStepCd("01");
		row.setReqUserId(user.getUserId());
		row.setReqDt(DtUtil.today());
		row.setAprvStatCd("01");
		row.setAprvOpinionCn(opinionCn);
		row.setDeputyYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		gvMetaColumnAprvMapper.registGvMetaColumnAprv(row);
	}

	/** 대기 중인 결재를 승인(02)/반려(03)로 바꾼다. */
	private void decide(String metaNo, String aprvStatCd, LoginVO user, String opinionCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("metaNo", metaNo);
		param.put("aprvStatCd", aprvStatCd);
		param.put("userId", user.getUserId());
		param.put("userNm", user.getUserNm());
		param.put("aprvDt", DtUtil.now());
		param.put("opinionCn", opinionCn);
		if (gvMetaColumnProcMapper.updateApproval(param) == 0) {
			throw new BizRuleException("대기 중인 결재가 없습니다.");
		}
	}

	@Override
	public void requestApproval(String metaNo, LoginVO user, String opinionCn) throws Exception {
		GvMetaColumnVO vo = lock(metaNo);
		if (gvMetaColumnProcMapper.selectPendingAprvCnt(metaNo) > 0) {
			throw new BizRuleException("이미 결재 진행 중입니다.");
		}
		registApproval(vo, user, opinionCn);
	}

	@Override
	public void decideApproval(String metaNo, boolean approved, LoginVO user, String opinionCn) throws Exception {
		lock(metaNo);
		if (user.getUserId().equals(gvMetaColumnProcMapper.selectAprvRequester(metaNo))) {
			throw new BizRuleException("본인이 올린 결재는 직접 처리할 수 없습니다.");
		}
		if (!approved) {
			requireReason(opinionCn, "반려");
		}
		decide(metaNo, approved ? "02" : "03", user, opinionCn);
	}

	@Override
	public void correct(String metaNo, String aftValue, String reasonCn, LoginVO user) throws Exception {
		requireReason(reasonCn, "정정");
		GvMetaColumnVO vo = lock(metaNo);
		GvMetaColumnCrctVO row = new GvMetaColumnCrctVO();
		row.setMetaNo(metaNo);
		row.setCrctSeq(String.valueOf(gvMetaColumnProcMapper.selectNextCrctSeq(metaNo)));
		row.setTableNm(vo.getTableNm());
		row.setRegistDt(vo.getRegistDt());
		row.setCrctTypeCd("01");
		row.setCrctItemNm("테이블명");
		row.setBefCrctCn(vo.getTableNm());
		row.setAftCrctCn(aftValue);
		row.setCrctReasonCn(reasonCn);
		row.setCrctUserId(user.getUserId());
		row.setCrctDt(DtUtil.today());
		row.setAprvYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());

		// 바꾼 값이 업무 규칙에 맞는지 확인한 뒤 반영
		vo.setTableNm(aftValue);
		GvMetaColumnValidator.check(vo);
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("metaNo", metaNo);
		param.put("aftValue", aftValue);
		param.put("userId", user.getUserId());
		gvMetaColumnProcMapper.updateCorrectValue(param);
		gvMetaColumnCrctMapper.registGvMetaColumnCrct(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return gvMetaColumnProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<GvMetaColumnVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", GvMetaColumnFlow.openStates());
		return gvMetaColumnProcMapper.selectOverdue(param);
	}

	@Override
	public List<GvMetaColumnVO> retrieveForExport(String stdDt) throws Exception {
		return gvMetaColumnProcMapper.selectForExport(stdDt);
	}
}
