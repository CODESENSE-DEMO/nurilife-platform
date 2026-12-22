package kr.co.nurilife.cpt.py.service.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.py.service.PyRefundErrVO;
import kr.co.nurilife.cpt.py.service.PyRefundFlow;
import kr.co.nurilife.cpt.py.service.PyRefundHistVO;
import kr.co.nurilife.cpt.py.service.PyRefundNotiVO;
import kr.co.nurilife.cpt.py.service.PyRefundProcService;
import kr.co.nurilife.cpt.py.service.PyRefundReconVO;
import kr.co.nurilife.cpt.py.service.PyRefundVO;
import kr.co.nurilife.cpt.py.service.PyRefundValidator;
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
 * @Class Name : PyRefundProcServiceImpl.java
 * @Description : 환급금지급 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.28     장혜린         최초생성
 * @ 2020.04.07     신미경         CSR-2020-0840 예외처리 보완
 *
 * @author 누리생명 고객포털 개발팀 (장혜린)
 * @since 2018.03.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("pyRefundProcService")
public class PyRefundProcServiceImpl extends EgovAbstractServiceImpl implements PyRefundProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PyRefundProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 10;

	/** 오류내용 저장 최대 길이 (2000바이트, 한글 기준) */
	private static final int MAX_ERR_LEN = 1000;

	/** PyRefundProcMapper */
	@Resource(name = "pyRefundProcMapper")
	private PyRefundProcMapper pyRefundProcMapper;

	/** PyRefundHistMapper */
	@Resource(name = "pyRefundHistMapper")
	private PyRefundHistMapper pyRefundHistMapper;

	/** PyRefundNotiMapper */
	@Resource(name = "pyRefundNotiMapper")
	private PyRefundNotiMapper pyRefundNotiMapper;

	/** PyRefundErrMapper */
	@Resource(name = "pyRefundErrMapper")
	private PyRefundErrMapper pyRefundErrMapper;

	/** PyRefundReconMapper */
	@Resource(name = "pyRefundReconMapper")
	private PyRefundReconMapper pyRefundReconMapper;

	@Override
	public void verify(String refundNo, LoginVO user, String reasonCn) throws Exception {
		PyRefundVO vo = lock(refundNo);
		String aftStatCd = PyRefundFlow.RULE.next("verify", vo.getStatCd());
		PyRefundValidator.check(vo);
		changeStatus(vo, "verify", aftStatCd, user, reasonCn);
	}

	@Override
	public void receive(String refundNo, LoginVO user, String reasonCn) throws Exception {
		PyRefundVO vo = lock(refundNo);
		String aftStatCd = PyRefundFlow.RULE.next("receive", vo.getStatCd());
		changeStatus(vo, "receive", aftStatCd, user, reasonCn);
	}

	@Override
	public void supplement(String refundNo, LoginVO user, String reasonCn) throws Exception {
		PyRefundVO vo = lock(refundNo);
		String aftStatCd = PyRefundFlow.RULE.next("supplement", vo.getStatCd());
		requireReason(reasonCn, "보완요청");
		changeStatus(vo, "supplement", aftStatCd, user, reasonCn);
	}

	@Override
	public void complete(String refundNo, LoginVO user, String reasonCn) throws Exception {
		PyRefundVO vo = lock(refundNo);
		String aftStatCd = PyRefundFlow.RULE.next("complete", vo.getStatCd());
		changeStatus(vo, "complete", aftStatCd, user, reasonCn);
	}

	@Override
	public void withdraw(String refundNo, LoginVO user, String reasonCn) throws Exception {
		PyRefundVO vo = lock(refundNo);
		String aftStatCd = PyRefundFlow.RULE.next("withdraw", vo.getStatCd());
		requireReason(reasonCn, "신청취소");
		changeStatus(vo, "withdraw", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private PyRefundVO lock(String refundNo) throws Exception {
		PyRefundVO vo = pyRefundProcMapper.selectForUpdate(refundNo);
		if (vo == null) {
			throw new BizRuleException("환급금지급 정보가 없습니다. 번호: " + refundNo);
		}
		return vo;
	}

	private void changeStatus(PyRefundVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("refundNo", vo.getRefundNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (pyRefundProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		registNotice(vo, action, aftStatCd, user);
		LOGGER.info("{} {} : {} -> {} by {}", "환급금지급", vo.getRefundNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(PyRefundVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		PyRefundHistVO row = new PyRefundHistVO();
		row.setRefundNo(vo.getRefundNo());
		row.setHistSeq(String.valueOf(pyRefundProcMapper.selectNextHistSeq(vo.getRefundNo())));
		row.setMemberNm(vo.getMemberNm());
		row.setRefundAmt(vo.getRefundAmt());
		row.setChgTypeCd(PyRefundFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(PyRefundFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(PyRefundFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		pyRefundHistMapper.registPyRefundHist(row);
	}

	@Override
	public List<?> retrieveHistory(String refundNo) throws Exception {
		return pyRefundProcMapper.selectHistory(refundNo);
	}

	/** 직전 처리자에게 결과를 알린다. 본인이 처리한 건은 보내지 않는다. */
	private void registNotice(PyRefundVO vo, String action, String aftStatCd, LoginVO user) throws Exception {
		if (ValidUtil.isEmpty(vo.getProcUserId()) || vo.getProcUserId().equals(user.getUserId())) {
			return;
		}
		PyRefundNotiVO row = new PyRefundNotiVO();
		row.setRefundNo(vo.getRefundNo());
		row.setNotiSeq(String.valueOf(pyRefundProcMapper.selectNextNotiSeq(vo.getRefundNo())));
		row.setMemberNm(vo.getMemberNm());
		row.setRefundAmt(vo.getRefundAmt());
		row.setNotiChannelCd("01");
		row.setNotiTypeCd(PyRefundFlow.actionCode(action));
		row.setRecvUserId(vo.getProcUserId());
		row.setNotiTitleNm("[환급금지급] " + PyRefundFlow.actionName(action));
		row.setNotiCn(vo.getRefundNo() + " 건이 " + PyRefundFlow.RULE.stateName(aftStatCd) + " 상태로 바뀌었습니다.");
		row.setSendDt(DtUtil.now());
		row.setReadYn("N");
		row.setSendResultCd("01");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		pyRefundNotiMapper.registPyRefundNoti(row);
	}

	@Override
	public boolean reconcile(String stdDt, String srcSysCd, int srcCnt, BigDecimal srcAmt, LoginVO user) throws Exception {
		Map<String, Object> total = pyRefundProcMapper.selectDayTotal(stdDt);
		BigDecimal tgtCnt = AmtUtil.toDec(String.valueOf(total.get("CNT")));
		BigDecimal tgtAmt = AmtUtil.toDec(String.valueOf(total.get("AMT")));
		BigDecimal diffCnt = BigDecimal.valueOf(srcCnt).subtract(tgtCnt);
		BigDecimal diffAmt = srcAmt.subtract(tgtAmt);
		boolean matched = diffCnt.signum() == 0 && diffAmt.signum() == 0;

		PyRefundReconVO row = new PyRefundReconVO();
		row.setReconDt(stdDt);
		row.setReconSeq(String.valueOf(pyRefundProcMapper.selectNextReconSeq(stdDt)));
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
		pyRefundReconMapper.registPyRefundRecon(row);
		return matched;
	}

	@Override
	public void recordError(String refundNo, String errCd, String errCn, LoginVO user) throws Exception {
		registError(lock(refundNo), errCd, errCn, user);
	}

	private void registError(PyRefundVO vo, String errCd, String errCn, LoginVO user) throws Exception {
		PyRefundErrVO row = new PyRefundErrVO();
		row.setRefundNo(vo.getRefundNo());
		row.setErrSeq(String.valueOf(pyRefundProcMapper.selectNextErrSeq(vo.getRefundNo())));
		row.setMemberNm(vo.getMemberNm());
		row.setRefundAmt(vo.getRefundAmt());
		row.setErrCd(errCd);
		row.setErrStepCd(vo.getStatCd());
		row.setErrNm("환급금지급 처리 오류");
		row.setErrCn(errCn != null && errCn.length() > MAX_ERR_LEN ? errCn.substring(0, MAX_ERR_LEN) : errCn);
		row.setErrDt(DtUtil.now());
		row.setRetryCnt("0");
		row.setResolveYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		pyRefundErrMapper.registPyRefundErr(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return pyRefundProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<PyRefundVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", PyRefundFlow.openStates());
		return pyRefundProcMapper.selectOverdue(param);
	}

	@Override
	public List<PyRefundVO> retrieveForExport(String stdDt) throws Exception {
		return pyRefundProcMapper.selectForExport(stdDt);
	}
}
