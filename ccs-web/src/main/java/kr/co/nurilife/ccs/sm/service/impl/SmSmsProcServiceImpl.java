package kr.co.nurilife.ccs.sm.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.sm.service.SmSmsErrVO;
import kr.co.nurilife.ccs.sm.service.SmSmsFlow;
import kr.co.nurilife.ccs.sm.service.SmSmsHistVO;
import kr.co.nurilife.ccs.sm.service.SmSmsProcService;
import kr.co.nurilife.ccs.sm.service.SmSmsTrgtVO;
import kr.co.nurilife.ccs.sm.service.SmSmsVO;
import kr.co.nurilife.ccs.sm.service.SmSmsValidator;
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
 * @Class Name : SmSmsProcServiceImpl.java
 * @Description : 문자발송 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.21     박지영         최초생성
 * @ 2016.06.14     권혁진         CSR-2016-0657 차세대 전환 대응
 * @ 2016.11.20     서준호         CSR-2016-0138 컬럼 추가에 따른 수정
 * @ 2022.06.13     장혜린         CSR-2022-0869 개인정보 마스킹 적용
 *
 * @author 누리생명 콜센터시스템 개발팀 (박지영)
 * @since 2013.09.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("smSmsProcService")
public class SmSmsProcServiceImpl extends EgovAbstractServiceImpl implements SmSmsProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(SmSmsProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 7;

	/** 오류내용 저장 최대 길이 (2000바이트, 한글 기준) */
	private static final int MAX_ERR_LEN = 1000;

	/** SmSmsProcMapper */
	@Resource(name = "smSmsProcMapper")
	private SmSmsProcMapper smSmsProcMapper;

	/** SmSmsHistDAO */
	@Resource(name = "smSmsHistDAO")
	private SmSmsHistDAO smSmsHistDAO;

	/** SmSmsErrDAO */
	@Resource(name = "smSmsErrDAO")
	private SmSmsErrDAO smSmsErrDAO;

	@Override
	public void allocate(String smsNo, LoginVO user, String reasonCn) throws Exception {
		SmSmsVO vo = lock(smsNo);
		String aftStatCd = SmSmsFlow.RULE.next("allocate", vo.getStatCd());
		SmSmsValidator.check(vo);
		changeStatus(vo, "allocate", aftStatCd, user, reasonCn);
	}

	@Override
	public void begin(String smsNo, LoginVO user, String reasonCn) throws Exception {
		SmSmsVO vo = lock(smsNo);
		String aftStatCd = SmSmsFlow.RULE.next("begin", vo.getStatCd());
		changeStatus(vo, "begin", aftStatCd, user, reasonCn);
	}

	@Override
	public void transfer(String smsNo, LoginVO user, String reasonCn) throws Exception {
		SmSmsVO vo = lock(smsNo);
		String aftStatCd = SmSmsFlow.RULE.next("transfer", vo.getStatCd());
		requireReason(reasonCn, "이관");
		changeStatus(vo, "transfer", aftStatCd, user, reasonCn);
	}

	@Override
	public void finish(String smsNo, LoginVO user, String reasonCn) throws Exception {
		SmSmsVO vo = lock(smsNo);
		String aftStatCd = SmSmsFlow.RULE.next("finish", vo.getStatCd());
		changeStatus(vo, "finish", aftStatCd, user, reasonCn);
	}

	@Override
	public void terminate(String smsNo, LoginVO user, String reasonCn) throws Exception {
		SmSmsVO vo = lock(smsNo);
		String aftStatCd = SmSmsFlow.RULE.next("terminate", vo.getStatCd());
		changeStatus(vo, "terminate", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private SmSmsVO lock(String smsNo) throws Exception {
		SmSmsVO vo = smSmsProcMapper.selectForUpdate(smsNo);
		if (vo == null) {
			throw new BizRuleException("문자발송 정보가 없습니다. 번호: " + smsNo);
		}
		return vo;
	}

	private void changeStatus(SmSmsVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("smsNo", vo.getSmsNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (smSmsProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "문자발송", vo.getSmsNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(SmSmsVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		SmSmsHistVO row = new SmSmsHistVO();
		row.setSmsNo(vo.getSmsNo());
		row.setHistSeq(String.valueOf(smSmsProcMapper.selectNextHistSeq(vo.getSmsNo())));
		row.setCustNm(vo.getCustNm());
		row.setUnitAmt(vo.getUnitAmt());
		row.setChgTypeCd(SmSmsFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(SmSmsFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(SmSmsFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		smSmsHistDAO.insertSmSmsHist(row);
	}

	@Override
	public List<?> retrieveHistory(String smsNo) throws Exception {
		return smSmsProcMapper.selectHistory(smsNo);
	}

	@Override
	public int summarizeDaily(String stdDt, String jobRunNo) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("stdDt", stdDt);
		param.put("befDt", DtUtil.addDays(stdDt, -1));
		param.put("monthStartDt", stdDt.substring(0, 6) + "01");
		param.put("jobRunNo", jobRunNo);
		smSmsProcMapper.deleteDaySum(stdDt);
		return smSmsProcMapper.insertDaySum(param);
	}

	@Override
	public int extractTarget(String extrDt, LoginVO user) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("extrDt", extrDt);
		param.put("userId", user.getUserId());
		smSmsProcMapper.deleteOpenTrgt(extrDt);
		return smSmsProcMapper.insertTrgt(param);
	}

	@Override
	public List<SmSmsTrgtVO> retrieveOpenTarget(String extrDt) throws Exception {
		return smSmsProcMapper.selectOpenTrgt(extrDt);
	}

	@Override
	public void recordTarget(SmSmsTrgtVO target, String procResultCd, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("extrDt", target.getExtrDt());
		param.put("trgtSeq", target.getTrgtSeq());
		param.put("procYn", "01".equals(procResultCd) ? "Y" : "N");
		param.put("procDt", DtUtil.today());
		param.put("procResultCd", procResultCd);
		param.put("reasonCn", reasonCn);
		smSmsProcMapper.updateTrgtResult(param);
	}

	@Override
	public void recordError(String smsNo, String errCd, String errCn, LoginVO user) throws Exception {
		registError(lock(smsNo), errCd, errCn, user);
	}

	private void registError(SmSmsVO vo, String errCd, String errCn, LoginVO user) throws Exception {
		SmSmsErrVO row = new SmSmsErrVO();
		row.setSmsNo(vo.getSmsNo());
		row.setErrSeq(String.valueOf(smSmsProcMapper.selectNextErrSeq(vo.getSmsNo())));
		row.setCustNm(vo.getCustNm());
		row.setUnitAmt(vo.getUnitAmt());
		row.setErrCd(errCd);
		row.setErrStepCd(vo.getStatCd());
		row.setErrNm("문자발송 처리 오류");
		row.setErrCn(errCn != null && errCn.length() > MAX_ERR_LEN ? errCn.substring(0, MAX_ERR_LEN) : errCn);
		row.setErrDt(DtUtil.now());
		row.setRetryCnt("0");
		row.setResolveYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		smSmsErrDAO.insertSmSmsErr(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return smSmsProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<SmSmsVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", SmSmsFlow.openStates());
		return smSmsProcMapper.selectOverdue(param);
	}

	@Override
	public List<SmSmsVO> retrieveForExport(String stdDt) throws Exception {
		return smSmsProcMapper.selectForExport(stdDt);
	}
}
