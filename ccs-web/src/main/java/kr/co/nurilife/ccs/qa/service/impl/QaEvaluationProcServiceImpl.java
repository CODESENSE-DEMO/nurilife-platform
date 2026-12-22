package kr.co.nurilife.ccs.qa.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.qa.service.QaEvaluationAprvVO;
import kr.co.nurilife.ccs.qa.service.QaEvaluationFlow;
import kr.co.nurilife.ccs.qa.service.QaEvaluationHistVO;
import kr.co.nurilife.ccs.qa.service.QaEvaluationProcService;
import kr.co.nurilife.ccs.qa.service.QaEvaluationVO;
import kr.co.nurilife.ccs.qa.service.QaEvaluationValidator;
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
 * @Class Name : QaEvaluationProcServiceImpl.java
 * @Description : 상담품질평가 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.20     오지은         최초생성
 * @ 2015.05.11     임재현         CSR-2015-0470 권한 체크 추가
 * @ 2018.09.17     권혁진         CSR-2018-0456 정렬순서 변경
 * @ 2020.02.25     권혁진         CSR-2020-0364 컬럼 추가에 따른 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (오지은)
 * @since 2013.09.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("qaEvaluationProcService")
public class QaEvaluationProcServiceImpl extends EgovAbstractServiceImpl implements QaEvaluationProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(QaEvaluationProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 7;

	/** QaEvaluationProcMapper */
	@Resource(name = "qaEvaluationProcMapper")
	private QaEvaluationProcMapper qaEvaluationProcMapper;

	/** QaEvaluationHistDAO */
	@Resource(name = "qaEvaluationHistDAO")
	private QaEvaluationHistDAO qaEvaluationHistDAO;

	/** QaEvaluationAprvDAO */
	@Resource(name = "qaEvaluationAprvDAO")
	private QaEvaluationAprvDAO qaEvaluationAprvDAO;

	@Override
	public void allocate(String evalNo, LoginVO user, String reasonCn) throws Exception {
		QaEvaluationVO vo = lock(evalNo);
		String aftStatCd = QaEvaluationFlow.RULE.next("allocate", vo.getStatCd());
		QaEvaluationValidator.check(vo);
		changeStatus(vo, "allocate", aftStatCd, user, reasonCn);
	}

	@Override
	public void begin(String evalNo, LoginVO user, String reasonCn) throws Exception {
		QaEvaluationVO vo = lock(evalNo);
		String aftStatCd = QaEvaluationFlow.RULE.next("begin", vo.getStatCd());
		changeStatus(vo, "begin", aftStatCd, user, reasonCn);
	}

	@Override
	public void transfer(String evalNo, LoginVO user, String reasonCn) throws Exception {
		QaEvaluationVO vo = lock(evalNo);
		String aftStatCd = QaEvaluationFlow.RULE.next("transfer", vo.getStatCd());
		requireReason(reasonCn, "이관");
		changeStatus(vo, "transfer", aftStatCd, user, reasonCn);
	}

	@Override
	public void finish(String evalNo, LoginVO user, String reasonCn) throws Exception {
		QaEvaluationVO vo = lock(evalNo);
		String aftStatCd = QaEvaluationFlow.RULE.next("finish", vo.getStatCd());
		checkMonthOpen(vo);
		if (qaEvaluationProcMapper.selectPendingAprvCnt(evalNo) > 0) {
			throw new BizRuleException("결재가 끝나지 않은 건입니다.");
		}
		changeStatus(vo, "finish", aftStatCd, user, reasonCn);
	}

	@Override
	public void terminate(String evalNo, LoginVO user, String reasonCn) throws Exception {
		QaEvaluationVO vo = lock(evalNo);
		String aftStatCd = QaEvaluationFlow.RULE.next("terminate", vo.getStatCd());
		changeStatus(vo, "terminate", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private QaEvaluationVO lock(String evalNo) throws Exception {
		QaEvaluationVO vo = qaEvaluationProcMapper.selectForUpdate(evalNo);
		if (vo == null) {
			throw new BizRuleException("상담품질평가 정보가 없습니다. 번호: " + evalNo);
		}
		return vo;
	}

	private void changeStatus(QaEvaluationVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("evalNo", vo.getEvalNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (qaEvaluationProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "상담품질평가", vo.getEvalNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(QaEvaluationVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		QaEvaluationHistVO row = new QaEvaluationHistVO();
		row.setEvalNo(vo.getEvalNo());
		row.setHistSeq(String.valueOf(qaEvaluationProcMapper.selectNextHistSeq(vo.getEvalNo())));
		row.setAgentNm(vo.getAgentNm());
		row.setEvalDt(vo.getEvalDt());
		row.setChgTypeCd(QaEvaluationFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(QaEvaluationFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(QaEvaluationFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		qaEvaluationHistDAO.insertQaEvaluationHist(row);
	}

	@Override
	public List<?> retrieveHistory(String evalNo) throws Exception {
		return qaEvaluationProcMapper.selectHistory(evalNo);
	}

	private void registApproval(QaEvaluationVO vo, LoginVO user, String opinionCn) throws Exception {
		QaEvaluationAprvVO row = new QaEvaluationAprvVO();
		row.setEvalNo(vo.getEvalNo());
		row.setAprvSeq(String.valueOf(qaEvaluationProcMapper.selectNextAprvSeq(vo.getEvalNo())));
		row.setAgentNm(vo.getAgentNm());
		row.setEvalDt(vo.getEvalDt());
		row.setAprvStepCd("01");
		row.setReqUserId(user.getUserId());
		row.setReqDt(DtUtil.today());
		row.setAprvStatCd("01");
		row.setAprvOpinionCn(opinionCn);
		row.setDeputyYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		qaEvaluationAprvDAO.insertQaEvaluationAprv(row);
	}

	/** 대기 중인 결재를 승인(02)/반려(03)로 바꾼다. */
	private void decide(String evalNo, String aprvStatCd, LoginVO user, String opinionCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("evalNo", evalNo);
		param.put("aprvStatCd", aprvStatCd);
		param.put("userId", user.getUserId());
		param.put("userNm", user.getUserNm());
		param.put("aprvDt", DtUtil.now());
		param.put("opinionCn", opinionCn);
		if (qaEvaluationProcMapper.updateApproval(param) == 0) {
			throw new BizRuleException("대기 중인 결재가 없습니다.");
		}
	}

	@Override
	public void requestApproval(String evalNo, LoginVO user, String opinionCn) throws Exception {
		QaEvaluationVO vo = lock(evalNo);
		if (qaEvaluationProcMapper.selectPendingAprvCnt(evalNo) > 0) {
			throw new BizRuleException("이미 결재 진행 중입니다.");
		}
		registApproval(vo, user, opinionCn);
	}

	@Override
	public void decideApproval(String evalNo, boolean approved, LoginVO user, String opinionCn) throws Exception {
		lock(evalNo);
		if (user.getUserId().equals(qaEvaluationProcMapper.selectAprvRequester(evalNo))) {
			throw new BizRuleException("본인이 올린 결재는 직접 처리할 수 없습니다.");
		}
		if (!approved) {
			requireReason(opinionCn, "반려");
		}
		decide(evalNo, approved ? "02" : "03", user, opinionCn);
	}

	/** 마감된 월의 건은 확정할 수 없다. */
	private void checkMonthOpen(QaEvaluationVO vo) throws Exception {
		String ym = vo.getEvalDt().substring(0, 6);
		if (qaEvaluationProcMapper.selectClosedCnt(ym) > 0) {
			throw new BizRuleException(ym + " 월은 이미 마감되었습니다.");
		}
	}

	@Override
	public int closeMonth(String closeYm, LoginVO user) throws Exception {
		if (!DtUtil.isYm(closeYm)) {
			throw new BizRuleException("마감년월이 올바르지 않습니다. " + closeYm);
		}
		if (qaEvaluationProcMapper.selectClosedCnt(closeYm) > 0) {
			throw new BizRuleException(closeYm + " 월은 이미 마감되었습니다.");
		}
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("closeYm", closeYm);
		param.put("befYm", DtUtil.addYm(closeYm, -1));
		param.put("userId", user.getUserId());
		param.put("closeDt", DtUtil.today());
		param.put("reopenCnt", qaEvaluationProcMapper.selectReopenCnt(closeYm));
		qaEvaluationProcMapper.deleteMonCls(closeYm);
		return qaEvaluationProcMapper.insertMonCls(param);
	}

	@Override
	public void reopenMonth(String closeYm, LoginVO user) throws Exception {
		if (qaEvaluationProcMapper.selectClosedCnt(DtUtil.addYm(closeYm, 1)) > 0) {
			throw new BizRuleException("다음 월이 마감되어 있어 " + closeYm + " 월을 풀 수 없습니다.");
		}
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("closeYm", closeYm);
		param.put("userId", user.getUserId());
		if (qaEvaluationProcMapper.updateMonClsReopen(param) == 0) {
			throw new BizRuleException(closeYm + " 월은 마감되지 않았습니다.");
		}
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return qaEvaluationProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<QaEvaluationVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", QaEvaluationFlow.openStates());
		return qaEvaluationProcMapper.selectOverdue(param);
	}

	@Override
	public List<QaEvaluationVO> retrieveForExport(String stdDt) throws Exception {
		return qaEvaluationProcMapper.selectForExport(stdDt);
	}
}
