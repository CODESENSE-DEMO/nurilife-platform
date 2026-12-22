package kr.co.nurilife.cpt.py.service.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.py.service.PyAutoTransferErrVO;
import kr.co.nurilife.cpt.py.service.PyAutoTransferFlow;
import kr.co.nurilife.cpt.py.service.PyAutoTransferHistVO;
import kr.co.nurilife.cpt.py.service.PyAutoTransferNotiVO;
import kr.co.nurilife.cpt.py.service.PyAutoTransferProcService;
import kr.co.nurilife.cpt.py.service.PyAutoTransferReconVO;
import kr.co.nurilife.cpt.py.service.PyAutoTransferVO;
import kr.co.nurilife.cpt.py.service.PyAutoTransferValidator;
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
 * @Class Name : PyAutoTransferProcServiceImpl.java
 * @Description : 자동이체신청 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.28     황보람         최초생성
 * @ 2019.05.03     황보람         CSR-2019-0071 불필요 로그 정리
 * @ 2022.02.08     박지영         CSR-2022-0671 운영 오류 수정
 * @ 2024.03.01     이정민         CSR-2024-0703 권한 체크 추가
 * @ 2024.11.25     최동욱         CSR-2024-0849 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 고객포털 개발팀 (황보람)
 * @since 2018.03.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("pyAutoTransferProcService")
public class PyAutoTransferProcServiceImpl extends EgovAbstractServiceImpl implements PyAutoTransferProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PyAutoTransferProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 10;

	/** 오류내용 저장 최대 길이 (2000바이트, 한글 기준) */
	private static final int MAX_ERR_LEN = 1000;

	/** PyAutoTransferProcMapper */
	@Resource(name = "pyAutoTransferProcMapper")
	private PyAutoTransferProcMapper pyAutoTransferProcMapper;

	/** PyAutoTransferHistMapper */
	@Resource(name = "pyAutoTransferHistMapper")
	private PyAutoTransferHistMapper pyAutoTransferHistMapper;

	/** PyAutoTransferNotiMapper */
	@Resource(name = "pyAutoTransferNotiMapper")
	private PyAutoTransferNotiMapper pyAutoTransferNotiMapper;

	/** PyAutoTransferErrMapper */
	@Resource(name = "pyAutoTransferErrMapper")
	private PyAutoTransferErrMapper pyAutoTransferErrMapper;

	/** PyAutoTransferReconMapper */
	@Resource(name = "pyAutoTransferReconMapper")
	private PyAutoTransferReconMapper pyAutoTransferReconMapper;

	@Override
	public void verify(String autoTransferNo, LoginVO user, String reasonCn) throws Exception {
		PyAutoTransferVO vo = lock(autoTransferNo);
		String aftStatCd = PyAutoTransferFlow.RULE.next("verify", vo.getStatCd());
		PyAutoTransferValidator.check(vo);
		changeStatus(vo, "verify", aftStatCd, user, reasonCn);
	}

	@Override
	public void receive(String autoTransferNo, LoginVO user, String reasonCn) throws Exception {
		PyAutoTransferVO vo = lock(autoTransferNo);
		String aftStatCd = PyAutoTransferFlow.RULE.next("receive", vo.getStatCd());
		changeStatus(vo, "receive", aftStatCd, user, reasonCn);
	}

	@Override
	public void supplement(String autoTransferNo, LoginVO user, String reasonCn) throws Exception {
		PyAutoTransferVO vo = lock(autoTransferNo);
		String aftStatCd = PyAutoTransferFlow.RULE.next("supplement", vo.getStatCd());
		requireReason(reasonCn, "보완요청");
		changeStatus(vo, "supplement", aftStatCd, user, reasonCn);
	}

	@Override
	public void complete(String autoTransferNo, LoginVO user, String reasonCn) throws Exception {
		PyAutoTransferVO vo = lock(autoTransferNo);
		String aftStatCd = PyAutoTransferFlow.RULE.next("complete", vo.getStatCd());
		changeStatus(vo, "complete", aftStatCd, user, reasonCn);
	}

	@Override
	public void withdraw(String autoTransferNo, LoginVO user, String reasonCn) throws Exception {
		PyAutoTransferVO vo = lock(autoTransferNo);
		String aftStatCd = PyAutoTransferFlow.RULE.next("withdraw", vo.getStatCd());
		requireReason(reasonCn, "신청취소");
		changeStatus(vo, "withdraw", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private PyAutoTransferVO lock(String autoTransferNo) throws Exception {
		PyAutoTransferVO vo = pyAutoTransferProcMapper.selectForUpdate(autoTransferNo);
		if (vo == null) {
			throw new BizRuleException("자동이체신청 정보가 없습니다. 번호: " + autoTransferNo);
		}
		return vo;
	}

	private void changeStatus(PyAutoTransferVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("autoTransferNo", vo.getAutoTransferNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (pyAutoTransferProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		registNotice(vo, action, aftStatCd, user);
		LOGGER.info("{} {} : {} -> {} by {}", "자동이체신청", vo.getAutoTransferNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(PyAutoTransferVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		PyAutoTransferHistVO row = new PyAutoTransferHistVO();
		row.setAutoTransferNo(vo.getAutoTransferNo());
		row.setHistSeq(String.valueOf(pyAutoTransferProcMapper.selectNextHistSeq(vo.getAutoTransferNo())));
		row.setDepositorNm(vo.getDepositorNm());
		row.setReqDt(vo.getReqDt());
		row.setChgTypeCd(PyAutoTransferFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(PyAutoTransferFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(PyAutoTransferFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		pyAutoTransferHistMapper.registPyAutoTransferHist(row);
	}

	@Override
	public List<?> retrieveHistory(String autoTransferNo) throws Exception {
		return pyAutoTransferProcMapper.selectHistory(autoTransferNo);
	}

	/** 직전 처리자에게 결과를 알린다. 본인이 처리한 건은 보내지 않는다. */
	private void registNotice(PyAutoTransferVO vo, String action, String aftStatCd, LoginVO user) throws Exception {
		if (ValidUtil.isEmpty(vo.getProcUserId()) || vo.getProcUserId().equals(user.getUserId())) {
			return;
		}
		PyAutoTransferNotiVO row = new PyAutoTransferNotiVO();
		row.setAutoTransferNo(vo.getAutoTransferNo());
		row.setNotiSeq(String.valueOf(pyAutoTransferProcMapper.selectNextNotiSeq(vo.getAutoTransferNo())));
		row.setDepositorNm(vo.getDepositorNm());
		row.setReqDt(vo.getReqDt());
		row.setNotiChannelCd("01");
		row.setNotiTypeCd(PyAutoTransferFlow.actionCode(action));
		row.setRecvUserId(vo.getProcUserId());
		row.setNotiTitleNm("[자동이체신청] " + PyAutoTransferFlow.actionName(action));
		row.setNotiCn(vo.getAutoTransferNo() + " 건이 " + PyAutoTransferFlow.RULE.stateName(aftStatCd) + " 상태로 바뀌었습니다.");
		row.setSendDt(DtUtil.now());
		row.setReadYn("N");
		row.setSendResultCd("01");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		pyAutoTransferNotiMapper.registPyAutoTransferNoti(row);
	}

	@Override
	public boolean reconcile(String stdDt, String srcSysCd, int srcCnt, BigDecimal srcAmt, LoginVO user) throws Exception {
		Map<String, Object> total = pyAutoTransferProcMapper.selectDayTotal(stdDt);
		BigDecimal tgtCnt = AmtUtil.toDec(String.valueOf(total.get("CNT")));
		BigDecimal tgtAmt = AmtUtil.toDec(String.valueOf(total.get("AMT")));
		BigDecimal diffCnt = BigDecimal.valueOf(srcCnt).subtract(tgtCnt);
		BigDecimal diffAmt = srcAmt.subtract(tgtAmt);
		boolean matched = diffCnt.signum() == 0 && diffAmt.signum() == 0;

		PyAutoTransferReconVO row = new PyAutoTransferReconVO();
		row.setReconDt(stdDt);
		row.setReconSeq(String.valueOf(pyAutoTransferProcMapper.selectNextReconSeq(stdDt)));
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
		pyAutoTransferReconMapper.registPyAutoTransferRecon(row);
		return matched;
	}

	@Override
	public void recordError(String autoTransferNo, String errCd, String errCn, LoginVO user) throws Exception {
		registError(lock(autoTransferNo), errCd, errCn, user);
	}

	private void registError(PyAutoTransferVO vo, String errCd, String errCn, LoginVO user) throws Exception {
		PyAutoTransferErrVO row = new PyAutoTransferErrVO();
		row.setAutoTransferNo(vo.getAutoTransferNo());
		row.setErrSeq(String.valueOf(pyAutoTransferProcMapper.selectNextErrSeq(vo.getAutoTransferNo())));
		row.setDepositorNm(vo.getDepositorNm());
		row.setReqDt(vo.getReqDt());
		row.setErrCd(errCd);
		row.setErrStepCd(vo.getStatCd());
		row.setErrNm("자동이체신청 처리 오류");
		row.setErrCn(errCn != null && errCn.length() > MAX_ERR_LEN ? errCn.substring(0, MAX_ERR_LEN) : errCn);
		row.setErrDt(DtUtil.now());
		row.setRetryCnt("0");
		row.setResolveYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		pyAutoTransferErrMapper.registPyAutoTransferErr(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return pyAutoTransferProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<PyAutoTransferVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", PyAutoTransferFlow.openStates());
		return pyAutoTransferProcMapper.selectOverdue(param);
	}

	@Override
	public List<PyAutoTransferVO> retrieveForExport(String stdDt) throws Exception {
		return pyAutoTransferProcMapper.selectForExport(stdDt);
	}
}
