package kr.co.nurilife.dws.dq.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.dws.dq.service.DqQualityResultErrVO;
import kr.co.nurilife.dws.dq.service.DqQualityResultFlow;
import kr.co.nurilife.dws.dq.service.DqQualityResultHistVO;
import kr.co.nurilife.dws.dq.service.DqQualityResultNotiVO;
import kr.co.nurilife.dws.dq.service.DqQualityResultProcService;
import kr.co.nurilife.dws.dq.service.DqQualityResultVO;
import kr.co.nurilife.dws.dq.service.DqQualityResultValidator;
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
 * @Class Name : DqQualityResultProcServiceImpl.java
 * @Description : 품질점검결과 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.05     임재현         최초생성
 * @ 2021.11.26     김성훈         CSR-2021-0613 차세대 전환 대응
 * @ 2023.04.11     김성훈         CSR-2023-0666 예외처리 보완
 * @ 2023.08.18     최동욱         CSR-2023-0590 금감원 지적사항 반영
 *
 * @author 누리생명 정보계시스템 개발팀 (임재현)
 * @since 2017.01.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("dqQualityResultProcService")
public class DqQualityResultProcServiceImpl extends EgovAbstractServiceImpl implements DqQualityResultProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(DqQualityResultProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 2;

	/** 오류내용 저장 최대 길이 (2000바이트, 한글 기준) */
	private static final int MAX_ERR_LEN = 1000;

	/** DqQualityResultProcMapper */
	@Resource(name = "dqQualityResultProcMapper")
	private DqQualityResultProcMapper dqQualityResultProcMapper;

	/** DqQualityResultHistMapper */
	@Resource(name = "dqQualityResultHistMapper")
	private DqQualityResultHistMapper dqQualityResultHistMapper;

	/** DqQualityResultNotiMapper */
	@Resource(name = "dqQualityResultNotiMapper")
	private DqQualityResultNotiMapper dqQualityResultNotiMapper;

	/** DqQualityResultErrMapper */
	@Resource(name = "dqQualityResultErrMapper")
	private DqQualityResultErrMapper dqQualityResultErrMapper;

	@Override
	public void extract(String dqResultNo, LoginVO user, String reasonCn) throws Exception {
		DqQualityResultVO vo = lock(dqResultNo);
		String aftStatCd = DqQualityResultFlow.RULE.next("extract", vo.getStatCd());
		DqQualityResultValidator.check(vo);
		changeStatus(vo, "extract", aftStatCd, user, reasonCn);
	}

	@Override
	public void cleanse(String dqResultNo, LoginVO user, String reasonCn) throws Exception {
		DqQualityResultVO vo = lock(dqResultNo);
		String aftStatCd = DqQualityResultFlow.RULE.next("cleanse", vo.getStatCd());
		changeStatus(vo, "cleanse", aftStatCd, user, reasonCn);
	}

	@Override
	public void load(String dqResultNo, LoginVO user, String reasonCn) throws Exception {
		DqQualityResultVO vo = lock(dqResultNo);
		String aftStatCd = DqQualityResultFlow.RULE.next("load", vo.getStatCd());
		changeStatus(vo, "load", aftStatCd, user, reasonCn);
	}

	@Override
	public void verify(String dqResultNo, LoginVO user, String reasonCn) throws Exception {
		DqQualityResultVO vo = lock(dqResultNo);
		String aftStatCd = DqQualityResultFlow.RULE.next("verify", vo.getStatCd());
		changeStatus(vo, "verify", aftStatCd, user, reasonCn);
	}

	@Override
	public void fail(String dqResultNo, LoginVO user, String reasonCn) throws Exception {
		DqQualityResultVO vo = lock(dqResultNo);
		String aftStatCd = DqQualityResultFlow.RULE.next("fail", vo.getStatCd());
		requireReason(reasonCn, "오류처리");
		changeStatus(vo, "fail", aftStatCd, user, reasonCn);
		registError(vo, "FLOW", reasonCn, user);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private DqQualityResultVO lock(String dqResultNo) throws Exception {
		DqQualityResultVO vo = dqQualityResultProcMapper.selectForUpdate(dqResultNo);
		if (vo == null) {
			throw new BizRuleException("품질점검결과 정보가 없습니다. 번호: " + dqResultNo);
		}
		return vo;
	}

	private void changeStatus(DqQualityResultVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("dqResultNo", vo.getDqResultNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (dqQualityResultProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		registNotice(vo, action, aftStatCd, user);
		LOGGER.info("{} {} : {} -> {} by {}", "품질점검결과", vo.getDqResultNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(DqQualityResultVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		DqQualityResultHistVO row = new DqQualityResultHistVO();
		row.setDqResultNo(vo.getDqResultNo());
		row.setHistSeq(String.valueOf(dqQualityResultProcMapper.selectNextHistSeq(vo.getDqResultNo())));
		row.setCheckNm(vo.getCheckNm());
		row.setCheckDt(vo.getCheckDt());
		row.setChgTypeCd(DqQualityResultFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(DqQualityResultFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(DqQualityResultFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		dqQualityResultHistMapper.registDqQualityResultHist(row);
	}

	@Override
	public List<?> retrieveHistory(String dqResultNo) throws Exception {
		return dqQualityResultProcMapper.selectHistory(dqResultNo);
	}

	/** 직전 처리자에게 결과를 알린다. 본인이 처리한 건은 보내지 않는다. */
	private void registNotice(DqQualityResultVO vo, String action, String aftStatCd, LoginVO user) throws Exception {
		if (ValidUtil.isEmpty(vo.getProcUserId()) || vo.getProcUserId().equals(user.getUserId())) {
			return;
		}
		DqQualityResultNotiVO row = new DqQualityResultNotiVO();
		row.setDqResultNo(vo.getDqResultNo());
		row.setNotiSeq(String.valueOf(dqQualityResultProcMapper.selectNextNotiSeq(vo.getDqResultNo())));
		row.setCheckNm(vo.getCheckNm());
		row.setCheckDt(vo.getCheckDt());
		row.setNotiChannelCd("01");
		row.setNotiTypeCd(DqQualityResultFlow.actionCode(action));
		row.setRecvUserId(vo.getProcUserId());
		row.setNotiTitleNm("[품질점검결과] " + DqQualityResultFlow.actionName(action));
		row.setNotiCn(vo.getDqResultNo() + " 건이 " + DqQualityResultFlow.RULE.stateName(aftStatCd) + " 상태로 바뀌었습니다.");
		row.setSendDt(DtUtil.now());
		row.setReadYn("N");
		row.setSendResultCd("01");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		dqQualityResultNotiMapper.registDqQualityResultNoti(row);
	}

	@Override
	public void recordError(String dqResultNo, String errCd, String errCn, LoginVO user) throws Exception {
		registError(lock(dqResultNo), errCd, errCn, user);
	}

	private void registError(DqQualityResultVO vo, String errCd, String errCn, LoginVO user) throws Exception {
		DqQualityResultErrVO row = new DqQualityResultErrVO();
		row.setDqResultNo(vo.getDqResultNo());
		row.setErrSeq(String.valueOf(dqQualityResultProcMapper.selectNextErrSeq(vo.getDqResultNo())));
		row.setCheckNm(vo.getCheckNm());
		row.setCheckDt(vo.getCheckDt());
		row.setErrCd(errCd);
		row.setErrStepCd(vo.getStatCd());
		row.setErrNm("품질점검결과 처리 오류");
		row.setErrCn(errCn != null && errCn.length() > MAX_ERR_LEN ? errCn.substring(0, MAX_ERR_LEN) : errCn);
		row.setErrDt(DtUtil.now());
		row.setRetryCnt("0");
		row.setResolveYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		dqQualityResultErrMapper.registDqQualityResultErr(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return dqQualityResultProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<DqQualityResultVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", DqQualityResultFlow.openStates());
		return dqQualityResultProcMapper.selectOverdue(param);
	}

	@Override
	public List<DqQualityResultVO> retrieveForExport(String stdDt) throws Exception {
		return dqQualityResultProcMapper.selectForExport(stdDt);
	}
}
