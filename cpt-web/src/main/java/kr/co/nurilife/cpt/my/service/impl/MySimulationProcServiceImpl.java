package kr.co.nurilife.cpt.my.service.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.my.service.MySimulationErrVO;
import kr.co.nurilife.cpt.my.service.MySimulationFlow;
import kr.co.nurilife.cpt.my.service.MySimulationHistVO;
import kr.co.nurilife.cpt.my.service.MySimulationProcService;
import kr.co.nurilife.cpt.my.service.MySimulationVO;
import kr.co.nurilife.cpt.my.service.MySimulationValidator;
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
 * @Class Name : MySimulationProcServiceImpl.java
 * @Description : 해약환급금조회 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.22     한승우         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (한승우)
 * @since 2018.03.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("mySimulationProcService")
public class MySimulationProcServiceImpl extends EgovAbstractServiceImpl implements MySimulationProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(MySimulationProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 10;

	/** 오류내용 저장 최대 길이 (2000바이트, 한글 기준) */
	private static final int MAX_ERR_LEN = 1000;

	/** MySimulationProcMapper */
	@Resource(name = "mySimulationProcMapper")
	private MySimulationProcMapper mySimulationProcMapper;

	/** MySimulationHistMapper */
	@Resource(name = "mySimulationHistMapper")
	private MySimulationHistMapper mySimulationHistMapper;

	/** MySimulationErrMapper */
	@Resource(name = "mySimulationErrMapper")
	private MySimulationErrMapper mySimulationErrMapper;

	@Override
	public void verify(String simulNo, LoginVO user, String reasonCn) throws Exception {
		MySimulationVO vo = lock(simulNo);
		String aftStatCd = MySimulationFlow.RULE.next("verify", vo.getStatCd());
		MySimulationValidator.check(vo);
		changeStatus(vo, "verify", aftStatCd, user, reasonCn);
	}

	@Override
	public void receive(String simulNo, LoginVO user, String reasonCn) throws Exception {
		MySimulationVO vo = lock(simulNo);
		String aftStatCd = MySimulationFlow.RULE.next("receive", vo.getStatCd());
		changeStatus(vo, "receive", aftStatCd, user, reasonCn);
	}

	@Override
	public void supplement(String simulNo, LoginVO user, String reasonCn) throws Exception {
		MySimulationVO vo = lock(simulNo);
		String aftStatCd = MySimulationFlow.RULE.next("supplement", vo.getStatCd());
		requireReason(reasonCn, "보완요청");
		changeStatus(vo, "supplement", aftStatCd, user, reasonCn);
	}

	@Override
	public void complete(String simulNo, LoginVO user, String reasonCn) throws Exception {
		MySimulationVO vo = lock(simulNo);
		String aftStatCd = MySimulationFlow.RULE.next("complete", vo.getStatCd());
		checkDetailSum(vo);
		changeStatus(vo, "complete", aftStatCd, user, reasonCn);
	}

	@Override
	public void withdraw(String simulNo, LoginVO user, String reasonCn) throws Exception {
		MySimulationVO vo = lock(simulNo);
		String aftStatCd = MySimulationFlow.RULE.next("withdraw", vo.getStatCd());
		requireReason(reasonCn, "신청취소");
		changeStatus(vo, "withdraw", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private MySimulationVO lock(String simulNo) throws Exception {
		MySimulationVO vo = mySimulationProcMapper.selectForUpdate(simulNo);
		if (vo == null) {
			throw new BizRuleException("해약환급금조회 정보가 없습니다. 번호: " + simulNo);
		}
		return vo;
	}

	private void changeStatus(MySimulationVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("simulNo", vo.getSimulNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (mySimulationProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "해약환급금조회", vo.getSimulNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(MySimulationVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		MySimulationHistVO row = new MySimulationHistVO();
		row.setSimulNo(vo.getSimulNo());
		row.setHistSeq(String.valueOf(mySimulationProcMapper.selectNextHistSeq(vo.getSimulNo())));
		row.setMemberNm(vo.getMemberNm());
		row.setPaidPremAmt(vo.getPaidPremAmt());
		row.setChgTypeCd(MySimulationFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(MySimulationFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(MySimulationFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		mySimulationHistMapper.registMySimulationHist(row);
	}

	@Override
	public List<?> retrieveHistory(String simulNo) throws Exception {
		return mySimulationProcMapper.selectHistory(simulNo);
	}

	/** 상세가 등록된 건은 상세금액 합계가 기납입보험료금액과 같아야 한다. */
	private void checkDetailSum(MySimulationVO vo) throws Exception {
		BigDecimal sum = mySimulationProcMapper.selectDetailSum(vo.getSimulNo());
		if (sum != null && sum.compareTo(AmtUtil.toDec(vo.getPaidPremAmt())) != 0) {
			throw new BizRuleException("상세금액 합계가 기납입보험료금액과 다릅니다. 상세 " + AmtUtil.format(sum.toPlainString()) + ", 기납입보험료금액 "
					+ AmtUtil.format(vo.getPaidPremAmt()));
		}
	}

	@Override
	public int summarizeDaily(String stdDt, String jobRunNo) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("stdDt", stdDt);
		param.put("befDt", DtUtil.addDays(stdDt, -1));
		param.put("monthStartDt", stdDt.substring(0, 6) + "01");
		param.put("jobRunNo", jobRunNo);
		mySimulationProcMapper.deleteDaySum(stdDt);
		return mySimulationProcMapper.insertDaySum(param);
	}

	@Override
	public void recordError(String simulNo, String errCd, String errCn, LoginVO user) throws Exception {
		registError(lock(simulNo), errCd, errCn, user);
	}

	private void registError(MySimulationVO vo, String errCd, String errCn, LoginVO user) throws Exception {
		MySimulationErrVO row = new MySimulationErrVO();
		row.setSimulNo(vo.getSimulNo());
		row.setErrSeq(String.valueOf(mySimulationProcMapper.selectNextErrSeq(vo.getSimulNo())));
		row.setMemberNm(vo.getMemberNm());
		row.setPaidPremAmt(vo.getPaidPremAmt());
		row.setErrCd(errCd);
		row.setErrStepCd(vo.getStatCd());
		row.setErrNm("해약환급금조회 처리 오류");
		row.setErrCn(errCn != null && errCn.length() > MAX_ERR_LEN ? errCn.substring(0, MAX_ERR_LEN) : errCn);
		row.setErrDt(DtUtil.now());
		row.setRetryCnt("0");
		row.setResolveYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		mySimulationErrMapper.registMySimulationErr(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return mySimulationProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<MySimulationVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", MySimulationFlow.openStates());
		return mySimulationProcMapper.selectOverdue(param);
	}

	@Override
	public List<MySimulationVO> retrieveForExport(String stdDt) throws Exception {
		return mySimulationProcMapper.selectForExport(stdDt);
	}
}
