package kr.co.nurilife.dws.st.service.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.dws.st.service.StChangeLogErrVO;
import kr.co.nurilife.dws.st.service.StChangeLogFlow;
import kr.co.nurilife.dws.st.service.StChangeLogHistVO;
import kr.co.nurilife.dws.st.service.StChangeLogProcService;
import kr.co.nurilife.dws.st.service.StChangeLogReconVO;
import kr.co.nurilife.dws.st.service.StChangeLogTrgtVO;
import kr.co.nurilife.dws.st.service.StChangeLogVO;
import kr.co.nurilife.dws.st.service.StChangeLogValidator;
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
 * @Class Name : StChangeLogProcServiceImpl.java
 * @Description : 변경분수집 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.08     오지은         최초생성
 * @ 2018.07.09     신미경         CSR-2018-0668 상품 개정 반영
 * @ 2022.03.25     오지은         CSR-2022-0186 검색조건 기본값 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (오지은)
 * @since 2017.01.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("stChangeLogProcService")
public class StChangeLogProcServiceImpl extends EgovAbstractServiceImpl implements StChangeLogProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(StChangeLogProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 2;

	/** 오류내용 저장 최대 길이 (2000바이트, 한글 기준) */
	private static final int MAX_ERR_LEN = 1000;

	/** StChangeLogProcMapper */
	@Resource(name = "stChangeLogProcMapper")
	private StChangeLogProcMapper stChangeLogProcMapper;

	/** StChangeLogHistMapper */
	@Resource(name = "stChangeLogHistMapper")
	private StChangeLogHistMapper stChangeLogHistMapper;

	/** StChangeLogErrMapper */
	@Resource(name = "stChangeLogErrMapper")
	private StChangeLogErrMapper stChangeLogErrMapper;

	/** StChangeLogReconMapper */
	@Resource(name = "stChangeLogReconMapper")
	private StChangeLogReconMapper stChangeLogReconMapper;

	@Override
	public void extract(String changeLogNo, LoginVO user, String reasonCn) throws Exception {
		StChangeLogVO vo = lock(changeLogNo);
		String aftStatCd = StChangeLogFlow.RULE.next("extract", vo.getStatCd());
		StChangeLogValidator.check(vo);
		changeStatus(vo, "extract", aftStatCd, user, reasonCn);
	}

	@Override
	public void cleanse(String changeLogNo, LoginVO user, String reasonCn) throws Exception {
		StChangeLogVO vo = lock(changeLogNo);
		String aftStatCd = StChangeLogFlow.RULE.next("cleanse", vo.getStatCd());
		changeStatus(vo, "cleanse", aftStatCd, user, reasonCn);
	}

	@Override
	public void load(String changeLogNo, LoginVO user, String reasonCn) throws Exception {
		StChangeLogVO vo = lock(changeLogNo);
		String aftStatCd = StChangeLogFlow.RULE.next("load", vo.getStatCd());
		changeStatus(vo, "load", aftStatCd, user, reasonCn);
	}

	@Override
	public void verify(String changeLogNo, LoginVO user, String reasonCn) throws Exception {
		StChangeLogVO vo = lock(changeLogNo);
		String aftStatCd = StChangeLogFlow.RULE.next("verify", vo.getStatCd());
		changeStatus(vo, "verify", aftStatCd, user, reasonCn);
	}

	@Override
	public void fail(String changeLogNo, LoginVO user, String reasonCn) throws Exception {
		StChangeLogVO vo = lock(changeLogNo);
		String aftStatCd = StChangeLogFlow.RULE.next("fail", vo.getStatCd());
		requireReason(reasonCn, "오류처리");
		changeStatus(vo, "fail", aftStatCd, user, reasonCn);
		registError(vo, "FLOW", reasonCn, user);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private StChangeLogVO lock(String changeLogNo) throws Exception {
		StChangeLogVO vo = stChangeLogProcMapper.selectForUpdate(changeLogNo);
		if (vo == null) {
			throw new BizRuleException("변경분수집 정보가 없습니다. 번호: " + changeLogNo);
		}
		return vo;
	}

	private void changeStatus(StChangeLogVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("changeLogNo", vo.getChangeLogNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (stChangeLogProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "변경분수집", vo.getChangeLogNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(StChangeLogVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		StChangeLogHistVO row = new StChangeLogHistVO();
		row.setChangeLogNo(vo.getChangeLogNo());
		row.setHistSeq(String.valueOf(stChangeLogProcMapper.selectNextHistSeq(vo.getChangeLogNo())));
		row.setSrcTableNm(vo.getSrcTableNm());
		row.setCaptureDt(vo.getCaptureDt());
		row.setChgTypeCd(StChangeLogFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(StChangeLogFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(StChangeLogFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		stChangeLogHistMapper.registStChangeLogHist(row);
	}

	@Override
	public List<?> retrieveHistory(String changeLogNo) throws Exception {
		return stChangeLogProcMapper.selectHistory(changeLogNo);
	}

	@Override
	public boolean reconcile(String stdDt, String srcSysCd, int srcCnt, BigDecimal srcAmt, LoginVO user) throws Exception {
		Map<String, Object> total = stChangeLogProcMapper.selectDayTotal(stdDt);
		BigDecimal tgtCnt = AmtUtil.toDec(String.valueOf(total.get("CNT")));
		BigDecimal tgtAmt = AmtUtil.toDec(String.valueOf(total.get("AMT")));
		BigDecimal diffCnt = BigDecimal.valueOf(srcCnt).subtract(tgtCnt);
		BigDecimal diffAmt = srcAmt.subtract(tgtAmt);
		boolean matched = diffCnt.signum() == 0 && diffAmt.signum() == 0;

		StChangeLogReconVO row = new StChangeLogReconVO();
		row.setReconDt(stdDt);
		row.setReconSeq(String.valueOf(stChangeLogProcMapper.selectNextReconSeq(stdDt)));
		row.setSrcSysCd(srcSysCd);
		row.setSrcCnt(String.valueOf(srcCnt));
		row.setSrcAmt(AmtUtil.toStr(srcAmt));
		row.setTgtCnt(AmtUtil.toStr(tgtCnt));
		row.setTgtAmt(AmtUtil.toStr(tgtAmt));
		row.setDiffCnt(AmtUtil.toStr(diffCnt));
		row.setDiffAmt(AmtUtil.toStr(diffAmt));
		row.setReconStatCd(matched ? "01" : "02");
		row.setReconUserId(user.getUserId());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		stChangeLogReconMapper.registStChangeLogRecon(row);
		return matched;
	}

	@Override
	public int extractTarget(String extrDt, LoginVO user) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("extrDt", extrDt);
		param.put("userId", user.getUserId());
		stChangeLogProcMapper.deleteOpenTrgt(extrDt);
		return stChangeLogProcMapper.insertTrgt(param);
	}

	@Override
	public List<StChangeLogTrgtVO> retrieveOpenTarget(String extrDt) throws Exception {
		return stChangeLogProcMapper.selectOpenTrgt(extrDt);
	}

	@Override
	public void recordTarget(StChangeLogTrgtVO target, String procResultCd, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("extrDt", target.getExtrDt());
		param.put("trgtSeq", target.getTrgtSeq());
		param.put("procYn", "01".equals(procResultCd) ? "Y" : "N");
		param.put("procDt", DtUtil.today());
		param.put("procResultCd", procResultCd);
		param.put("reasonCn", reasonCn);
		stChangeLogProcMapper.updateTrgtResult(param);
	}

	@Override
	public void recordError(String changeLogNo, String errCd, String errCn, LoginVO user) throws Exception {
		registError(lock(changeLogNo), errCd, errCn, user);
	}

	private void registError(StChangeLogVO vo, String errCd, String errCn, LoginVO user) throws Exception {
		StChangeLogErrVO row = new StChangeLogErrVO();
		row.setChangeLogNo(vo.getChangeLogNo());
		row.setErrSeq(String.valueOf(stChangeLogProcMapper.selectNextErrSeq(vo.getChangeLogNo())));
		row.setSrcTableNm(vo.getSrcTableNm());
		row.setCaptureDt(vo.getCaptureDt());
		row.setErrCd(errCd);
		row.setErrStepCd(vo.getStatCd());
		row.setErrNm("변경분수집 처리 오류");
		row.setErrCn(errCn != null && errCn.length() > MAX_ERR_LEN ? errCn.substring(0, MAX_ERR_LEN) : errCn);
		row.setErrDt(DtUtil.now());
		row.setRetryCnt("0");
		row.setResolveYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		stChangeLogErrMapper.registStChangeLogErr(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return stChangeLogProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<StChangeLogVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", StChangeLogFlow.openStates());
		return stChangeLogProcMapper.selectOverdue(param);
	}

	@Override
	public List<StChangeLogVO> retrieveForExport(String stdDt) throws Exception {
		return stChangeLogProcMapper.selectForExport(stdDt);
	}
}
