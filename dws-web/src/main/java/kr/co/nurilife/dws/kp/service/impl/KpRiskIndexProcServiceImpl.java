package kr.co.nurilife.dws.kp.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.dws.kp.service.KpRiskIndexErrVO;
import kr.co.nurilife.dws.kp.service.KpRiskIndexFlow;
import kr.co.nurilife.dws.kp.service.KpRiskIndexHistVO;
import kr.co.nurilife.dws.kp.service.KpRiskIndexNotiVO;
import kr.co.nurilife.dws.kp.service.KpRiskIndexProcService;
import kr.co.nurilife.dws.kp.service.KpRiskIndexVO;
import kr.co.nurilife.dws.kp.service.KpRiskIndexValidator;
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
 * @Class Name : KpRiskIndexProcServiceImpl.java
 * @Description : 리스크지표 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.25     박지영         최초생성
 * @ 2021.11.20     강민호         CSR-2021-0616 정렬순서 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (박지영)
 * @since 2017.01.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("kpRiskIndexProcService")
public class KpRiskIndexProcServiceImpl extends EgovAbstractServiceImpl implements KpRiskIndexProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(KpRiskIndexProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 2;

	/** 오류내용 저장 최대 길이 (2000바이트, 한글 기준) */
	private static final int MAX_ERR_LEN = 1000;

	/** KpRiskIndexProcMapper */
	@Resource(name = "kpRiskIndexProcMapper")
	private KpRiskIndexProcMapper kpRiskIndexProcMapper;

	/** KpRiskIndexHistMapper */
	@Resource(name = "kpRiskIndexHistMapper")
	private KpRiskIndexHistMapper kpRiskIndexHistMapper;

	/** KpRiskIndexNotiMapper */
	@Resource(name = "kpRiskIndexNotiMapper")
	private KpRiskIndexNotiMapper kpRiskIndexNotiMapper;

	/** KpRiskIndexErrMapper */
	@Resource(name = "kpRiskIndexErrMapper")
	private KpRiskIndexErrMapper kpRiskIndexErrMapper;

	@Override
	public void extract(String riskNo, LoginVO user, String reasonCn) throws Exception {
		KpRiskIndexVO vo = lock(riskNo);
		String aftStatCd = KpRiskIndexFlow.RULE.next("extract", vo.getStatCd());
		KpRiskIndexValidator.check(vo);
		changeStatus(vo, "extract", aftStatCd, user, reasonCn);
	}

	@Override
	public void cleanse(String riskNo, LoginVO user, String reasonCn) throws Exception {
		KpRiskIndexVO vo = lock(riskNo);
		String aftStatCd = KpRiskIndexFlow.RULE.next("cleanse", vo.getStatCd());
		changeStatus(vo, "cleanse", aftStatCd, user, reasonCn);
	}

	@Override
	public void load(String riskNo, LoginVO user, String reasonCn) throws Exception {
		KpRiskIndexVO vo = lock(riskNo);
		String aftStatCd = KpRiskIndexFlow.RULE.next("load", vo.getStatCd());
		changeStatus(vo, "load", aftStatCd, user, reasonCn);
	}

	@Override
	public void verify(String riskNo, LoginVO user, String reasonCn) throws Exception {
		KpRiskIndexVO vo = lock(riskNo);
		String aftStatCd = KpRiskIndexFlow.RULE.next("verify", vo.getStatCd());
		checkMonthOpen(vo);
		changeStatus(vo, "verify", aftStatCd, user, reasonCn);
	}

	@Override
	public void fail(String riskNo, LoginVO user, String reasonCn) throws Exception {
		KpRiskIndexVO vo = lock(riskNo);
		String aftStatCd = KpRiskIndexFlow.RULE.next("fail", vo.getStatCd());
		requireReason(reasonCn, "오류처리");
		changeStatus(vo, "fail", aftStatCd, user, reasonCn);
		registError(vo, "FLOW", reasonCn, user);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private KpRiskIndexVO lock(String riskNo) throws Exception {
		KpRiskIndexVO vo = kpRiskIndexProcMapper.selectForUpdate(riskNo);
		if (vo == null) {
			throw new BizRuleException("리스크지표 정보가 없습니다. 번호: " + riskNo);
		}
		return vo;
	}

	private void changeStatus(KpRiskIndexVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("riskNo", vo.getRiskNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (kpRiskIndexProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		registNotice(vo, action, aftStatCd, user);
		LOGGER.info("{} {} : {} -> {} by {}", "리스크지표", vo.getRiskNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(KpRiskIndexVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		KpRiskIndexHistVO row = new KpRiskIndexHistVO();
		row.setRiskNo(vo.getRiskNo());
		row.setHistSeq(String.valueOf(kpRiskIndexProcMapper.selectNextHistSeq(vo.getRiskNo())));
		row.setRiskNm(vo.getRiskNm());
		row.setExposureAmt(vo.getExposureAmt());
		row.setChgTypeCd(KpRiskIndexFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(KpRiskIndexFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(KpRiskIndexFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		kpRiskIndexHistMapper.registKpRiskIndexHist(row);
	}

	@Override
	public List<?> retrieveHistory(String riskNo) throws Exception {
		return kpRiskIndexProcMapper.selectHistory(riskNo);
	}

	/** 직전 처리자에게 결과를 알린다. 본인이 처리한 건은 보내지 않는다. */
	private void registNotice(KpRiskIndexVO vo, String action, String aftStatCd, LoginVO user) throws Exception {
		if (ValidUtil.isEmpty(vo.getProcUserId()) || vo.getProcUserId().equals(user.getUserId())) {
			return;
		}
		KpRiskIndexNotiVO row = new KpRiskIndexNotiVO();
		row.setRiskNo(vo.getRiskNo());
		row.setNotiSeq(String.valueOf(kpRiskIndexProcMapper.selectNextNotiSeq(vo.getRiskNo())));
		row.setRiskNm(vo.getRiskNm());
		row.setExposureAmt(vo.getExposureAmt());
		row.setNotiChannelCd("01");
		row.setNotiTypeCd(KpRiskIndexFlow.actionCode(action));
		row.setRecvUserId(vo.getProcUserId());
		row.setNotiTitleNm("[리스크지표] " + KpRiskIndexFlow.actionName(action));
		row.setNotiCn(vo.getRiskNo() + " 건이 " + KpRiskIndexFlow.RULE.stateName(aftStatCd) + " 상태로 바뀌었습니다.");
		row.setSendDt(DtUtil.now());
		row.setReadYn("N");
		row.setSendResultCd("01");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		kpRiskIndexNotiMapper.registKpRiskIndexNoti(row);
	}

	/** 마감된 월의 건은 확정할 수 없다. */
	private void checkMonthOpen(KpRiskIndexVO vo) throws Exception {
		String ym = vo.getBaseDt().substring(0, 6);
		if (kpRiskIndexProcMapper.selectClosedCnt(ym) > 0) {
			throw new BizRuleException(ym + " 월은 이미 마감되었습니다.");
		}
	}

	@Override
	public int closeMonth(String closeYm, LoginVO user) throws Exception {
		if (!DtUtil.isYm(closeYm)) {
			throw new BizRuleException("마감년월이 올바르지 않습니다. " + closeYm);
		}
		if (kpRiskIndexProcMapper.selectClosedCnt(closeYm) > 0) {
			throw new BizRuleException(closeYm + " 월은 이미 마감되었습니다.");
		}
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("closeYm", closeYm);
		param.put("befYm", DtUtil.addYm(closeYm, -1));
		param.put("userId", user.getUserId());
		param.put("closeDt", DtUtil.today());
		param.put("reopenCnt", kpRiskIndexProcMapper.selectReopenCnt(closeYm));
		kpRiskIndexProcMapper.deleteMonCls(closeYm);
		return kpRiskIndexProcMapper.insertMonCls(param);
	}

	@Override
	public void reopenMonth(String closeYm, LoginVO user) throws Exception {
		if (kpRiskIndexProcMapper.selectClosedCnt(DtUtil.addYm(closeYm, 1)) > 0) {
			throw new BizRuleException("다음 월이 마감되어 있어 " + closeYm + " 월을 풀 수 없습니다.");
		}
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("closeYm", closeYm);
		param.put("userId", user.getUserId());
		if (kpRiskIndexProcMapper.updateMonClsReopen(param) == 0) {
			throw new BizRuleException(closeYm + " 월은 마감되지 않았습니다.");
		}
	}

	@Override
	public void recordError(String riskNo, String errCd, String errCn, LoginVO user) throws Exception {
		registError(lock(riskNo), errCd, errCn, user);
	}

	private void registError(KpRiskIndexVO vo, String errCd, String errCn, LoginVO user) throws Exception {
		KpRiskIndexErrVO row = new KpRiskIndexErrVO();
		row.setRiskNo(vo.getRiskNo());
		row.setErrSeq(String.valueOf(kpRiskIndexProcMapper.selectNextErrSeq(vo.getRiskNo())));
		row.setRiskNm(vo.getRiskNm());
		row.setExposureAmt(vo.getExposureAmt());
		row.setErrCd(errCd);
		row.setErrStepCd(vo.getStatCd());
		row.setErrNm("리스크지표 처리 오류");
		row.setErrCn(errCn != null && errCn.length() > MAX_ERR_LEN ? errCn.substring(0, MAX_ERR_LEN) : errCn);
		row.setErrDt(DtUtil.now());
		row.setRetryCnt("0");
		row.setResolveYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		kpRiskIndexErrMapper.registKpRiskIndexErr(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return kpRiskIndexProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<KpRiskIndexVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", KpRiskIndexFlow.openStates());
		return kpRiskIndexProcMapper.selectOverdue(param);
	}

	@Override
	public List<KpRiskIndexVO> retrieveForExport(String stdDt) throws Exception {
		return kpRiskIndexProcMapper.selectForExport(stdDt);
	}
}
