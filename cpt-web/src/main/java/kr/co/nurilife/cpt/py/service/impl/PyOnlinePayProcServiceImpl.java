package kr.co.nurilife.cpt.py.service.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.py.service.PyOnlinePayErrVO;
import kr.co.nurilife.cpt.py.service.PyOnlinePayFlow;
import kr.co.nurilife.cpt.py.service.PyOnlinePayHistVO;
import kr.co.nurilife.cpt.py.service.PyOnlinePayProcService;
import kr.co.nurilife.cpt.py.service.PyOnlinePayReconVO;
import kr.co.nurilife.cpt.py.service.PyOnlinePayVO;
import kr.co.nurilife.cpt.py.service.PyOnlinePayValidator;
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
 * @Class Name : PyOnlinePayProcServiceImpl.java
 * @Description : 온라인납입 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.26     최동욱         최초생성
 * @ 2019.05.05     권혁진         CSR-2019-0479 조회조건 추가
 * @ 2020.10.06     신미경         CSR-2020-0117 상품 개정 반영
 * @ 2023.02.01     윤태식         CSR-2023-0404 신규 상품 대응
 * @ 2023.02.09     한승우         CSR-2023-0533 권한 체크 추가
 *
 * @author 누리생명 고객포털 개발팀 (최동욱)
 * @since 2018.03.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("pyOnlinePayProcService")
public class PyOnlinePayProcServiceImpl extends EgovAbstractServiceImpl implements PyOnlinePayProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PyOnlinePayProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 10;

	/** 오류내용 저장 최대 길이 (2000바이트, 한글 기준) */
	private static final int MAX_ERR_LEN = 1000;

	/** PyOnlinePayProcMapper */
	@Resource(name = "pyOnlinePayProcMapper")
	private PyOnlinePayProcMapper pyOnlinePayProcMapper;

	/** PyOnlinePayHistMapper */
	@Resource(name = "pyOnlinePayHistMapper")
	private PyOnlinePayHistMapper pyOnlinePayHistMapper;

	/** PyOnlinePayErrMapper */
	@Resource(name = "pyOnlinePayErrMapper")
	private PyOnlinePayErrMapper pyOnlinePayErrMapper;

	/** PyOnlinePayReconMapper */
	@Resource(name = "pyOnlinePayReconMapper")
	private PyOnlinePayReconMapper pyOnlinePayReconMapper;

	@Override
	public void verify(String onlinePayNo, LoginVO user, String reasonCn) throws Exception {
		PyOnlinePayVO vo = lock(onlinePayNo);
		String aftStatCd = PyOnlinePayFlow.RULE.next("verify", vo.getStatCd());
		PyOnlinePayValidator.check(vo);
		changeStatus(vo, "verify", aftStatCd, user, reasonCn);
	}

	@Override
	public void receive(String onlinePayNo, LoginVO user, String reasonCn) throws Exception {
		PyOnlinePayVO vo = lock(onlinePayNo);
		String aftStatCd = PyOnlinePayFlow.RULE.next("receive", vo.getStatCd());
		changeStatus(vo, "receive", aftStatCd, user, reasonCn);
	}

	@Override
	public void supplement(String onlinePayNo, LoginVO user, String reasonCn) throws Exception {
		PyOnlinePayVO vo = lock(onlinePayNo);
		String aftStatCd = PyOnlinePayFlow.RULE.next("supplement", vo.getStatCd());
		requireReason(reasonCn, "보완요청");
		changeStatus(vo, "supplement", aftStatCd, user, reasonCn);
	}

	@Override
	public void complete(String onlinePayNo, LoginVO user, String reasonCn) throws Exception {
		PyOnlinePayVO vo = lock(onlinePayNo);
		String aftStatCd = PyOnlinePayFlow.RULE.next("complete", vo.getStatCd());
		changeStatus(vo, "complete", aftStatCd, user, reasonCn);
	}

	@Override
	public void withdraw(String onlinePayNo, LoginVO user, String reasonCn) throws Exception {
		PyOnlinePayVO vo = lock(onlinePayNo);
		String aftStatCd = PyOnlinePayFlow.RULE.next("withdraw", vo.getStatCd());
		requireReason(reasonCn, "신청취소");
		changeStatus(vo, "withdraw", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private PyOnlinePayVO lock(String onlinePayNo) throws Exception {
		PyOnlinePayVO vo = pyOnlinePayProcMapper.selectForUpdate(onlinePayNo);
		if (vo == null) {
			throw new BizRuleException("온라인납입 정보가 없습니다. 번호: " + onlinePayNo);
		}
		return vo;
	}

	private void changeStatus(PyOnlinePayVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("onlinePayNo", vo.getOnlinePayNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (pyOnlinePayProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "온라인납입", vo.getOnlinePayNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(PyOnlinePayVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		PyOnlinePayHistVO row = new PyOnlinePayHistVO();
		row.setOnlinePayNo(vo.getOnlinePayNo());
		row.setHistSeq(String.valueOf(pyOnlinePayProcMapper.selectNextHistSeq(vo.getOnlinePayNo())));
		row.setMemberNm(vo.getMemberNm());
		row.setPremAmt(vo.getPremAmt());
		row.setChgTypeCd(PyOnlinePayFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(PyOnlinePayFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(PyOnlinePayFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		pyOnlinePayHistMapper.registPyOnlinePayHist(row);
	}

	@Override
	public List<?> retrieveHistory(String onlinePayNo) throws Exception {
		return pyOnlinePayProcMapper.selectHistory(onlinePayNo);
	}

	@Override
	public int summarizeDaily(String stdDt, String jobRunNo) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("stdDt", stdDt);
		param.put("befDt", DtUtil.addDays(stdDt, -1));
		param.put("monthStartDt", stdDt.substring(0, 6) + "01");
		param.put("jobRunNo", jobRunNo);
		pyOnlinePayProcMapper.deleteDaySum(stdDt);
		return pyOnlinePayProcMapper.insertDaySum(param);
	}

	@Override
	public boolean reconcile(String stdDt, String srcSysCd, int srcCnt, BigDecimal srcAmt, LoginVO user) throws Exception {
		Map<String, Object> total = pyOnlinePayProcMapper.selectDayTotal(stdDt);
		BigDecimal tgtCnt = AmtUtil.toDec(String.valueOf(total.get("CNT")));
		BigDecimal tgtAmt = AmtUtil.toDec(String.valueOf(total.get("AMT")));
		BigDecimal diffCnt = BigDecimal.valueOf(srcCnt).subtract(tgtCnt);
		BigDecimal diffAmt = srcAmt.subtract(tgtAmt);
		boolean matched = diffCnt.signum() == 0 && diffAmt.signum() == 0;

		PyOnlinePayReconVO row = new PyOnlinePayReconVO();
		row.setReconDt(stdDt);
		row.setReconSeq(String.valueOf(pyOnlinePayProcMapper.selectNextReconSeq(stdDt)));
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
		pyOnlinePayReconMapper.registPyOnlinePayRecon(row);
		return matched;
	}

	@Override
	public void recordError(String onlinePayNo, String errCd, String errCn, LoginVO user) throws Exception {
		registError(lock(onlinePayNo), errCd, errCn, user);
	}

	private void registError(PyOnlinePayVO vo, String errCd, String errCn, LoginVO user) throws Exception {
		PyOnlinePayErrVO row = new PyOnlinePayErrVO();
		row.setOnlinePayNo(vo.getOnlinePayNo());
		row.setErrSeq(String.valueOf(pyOnlinePayProcMapper.selectNextErrSeq(vo.getOnlinePayNo())));
		row.setMemberNm(vo.getMemberNm());
		row.setPremAmt(vo.getPremAmt());
		row.setErrCd(errCd);
		row.setErrStepCd(vo.getStatCd());
		row.setErrNm("온라인납입 처리 오류");
		row.setErrCn(errCn != null && errCn.length() > MAX_ERR_LEN ? errCn.substring(0, MAX_ERR_LEN) : errCn);
		row.setErrDt(DtUtil.now());
		row.setRetryCnt("0");
		row.setResolveYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		pyOnlinePayErrMapper.registPyOnlinePayErr(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return pyOnlinePayProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<PyOnlinePayVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", PyOnlinePayFlow.openStates());
		return pyOnlinePayProcMapper.selectOverdue(param);
	}

	@Override
	public List<PyOnlinePayVO> retrieveForExport(String stdDt) throws Exception {
		return pyOnlinePayProcMapper.selectForExport(stdDt);
	}
}
