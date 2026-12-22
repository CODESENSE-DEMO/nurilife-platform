package kr.co.nurilife.ccs.sm.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.sm.service.SmTemplateAprvVO;
import kr.co.nurilife.ccs.sm.service.SmTemplateCrctVO;
import kr.co.nurilife.ccs.sm.service.SmTemplateFlow;
import kr.co.nurilife.ccs.sm.service.SmTemplateHistVO;
import kr.co.nurilife.ccs.sm.service.SmTemplateProcService;
import kr.co.nurilife.ccs.sm.service.SmTemplateVO;
import kr.co.nurilife.ccs.sm.service.SmTemplateValidator;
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
 * @Class Name : SmTemplateProcServiceImpl.java
 * @Description : 메시지템플릿 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.06     김성훈         최초생성
 * @ 2015.08.17     조은비         CSR-2015-0344 차세대 전환 대응
 * @ 2019.02.20     강민호         CSR-2019-0400 권한 체크 추가
 * @ 2022.01.02     한승우         CSR-2022-0453 페이징 오류 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (김성훈)
 * @since 2013.09.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("smTemplateProcService")
public class SmTemplateProcServiceImpl extends EgovAbstractServiceImpl implements SmTemplateProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(SmTemplateProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 7;

	/** SmTemplateProcMapper */
	@Resource(name = "smTemplateProcMapper")
	private SmTemplateProcMapper smTemplateProcMapper;

	/** SmTemplateHistDAO */
	@Resource(name = "smTemplateHistDAO")
	private SmTemplateHistDAO smTemplateHistDAO;

	/** SmTemplateAprvDAO */
	@Resource(name = "smTemplateAprvDAO")
	private SmTemplateAprvDAO smTemplateAprvDAO;

	/** SmTemplateCrctDAO */
	@Resource(name = "smTemplateCrctDAO")
	private SmTemplateCrctDAO smTemplateCrctDAO;

	@Override
	public void allocate(String templateNo, LoginVO user, String reasonCn) throws Exception {
		SmTemplateVO vo = lock(templateNo);
		String aftStatCd = SmTemplateFlow.RULE.next("allocate", vo.getStatCd());
		SmTemplateValidator.check(vo);
		changeStatus(vo, "allocate", aftStatCd, user, reasonCn);
	}

	@Override
	public void begin(String templateNo, LoginVO user, String reasonCn) throws Exception {
		SmTemplateVO vo = lock(templateNo);
		String aftStatCd = SmTemplateFlow.RULE.next("begin", vo.getStatCd());
		changeStatus(vo, "begin", aftStatCd, user, reasonCn);
	}

	@Override
	public void transfer(String templateNo, LoginVO user, String reasonCn) throws Exception {
		SmTemplateVO vo = lock(templateNo);
		String aftStatCd = SmTemplateFlow.RULE.next("transfer", vo.getStatCd());
		requireReason(reasonCn, "이관");
		changeStatus(vo, "transfer", aftStatCd, user, reasonCn);
	}

	@Override
	public void finish(String templateNo, LoginVO user, String reasonCn) throws Exception {
		SmTemplateVO vo = lock(templateNo);
		String aftStatCd = SmTemplateFlow.RULE.next("finish", vo.getStatCd());
		if (smTemplateProcMapper.selectPendingAprvCnt(templateNo) > 0) {
			throw new BizRuleException("결재가 끝나지 않은 건입니다.");
		}
		changeStatus(vo, "finish", aftStatCd, user, reasonCn);
	}

	@Override
	public void terminate(String templateNo, LoginVO user, String reasonCn) throws Exception {
		SmTemplateVO vo = lock(templateNo);
		String aftStatCd = SmTemplateFlow.RULE.next("terminate", vo.getStatCd());
		changeStatus(vo, "terminate", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private SmTemplateVO lock(String templateNo) throws Exception {
		SmTemplateVO vo = smTemplateProcMapper.selectForUpdate(templateNo);
		if (vo == null) {
			throw new BizRuleException("메시지템플릿 정보가 없습니다. 번호: " + templateNo);
		}
		return vo;
	}

	private void changeStatus(SmTemplateVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("templateNo", vo.getTemplateNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (smTemplateProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "메시지템플릿", vo.getTemplateNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(SmTemplateVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		SmTemplateHistVO row = new SmTemplateHistVO();
		row.setTemplateNo(vo.getTemplateNo());
		row.setHistSeq(String.valueOf(smTemplateProcMapper.selectNextHistSeq(vo.getTemplateNo())));
		row.setTemplateNm(vo.getTemplateNm());
		row.setApplyDt(vo.getApplyDt());
		row.setChgTypeCd(SmTemplateFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(SmTemplateFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(SmTemplateFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		smTemplateHistDAO.insertSmTemplateHist(row);
	}

	@Override
	public List<?> retrieveHistory(String templateNo) throws Exception {
		return smTemplateProcMapper.selectHistory(templateNo);
	}

	private void registApproval(SmTemplateVO vo, LoginVO user, String opinionCn) throws Exception {
		SmTemplateAprvVO row = new SmTemplateAprvVO();
		row.setTemplateNo(vo.getTemplateNo());
		row.setAprvSeq(String.valueOf(smTemplateProcMapper.selectNextAprvSeq(vo.getTemplateNo())));
		row.setTemplateNm(vo.getTemplateNm());
		row.setApplyDt(vo.getApplyDt());
		row.setAprvStepCd("01");
		row.setReqUserId(user.getUserId());
		row.setReqDt(DtUtil.today());
		row.setAprvStatCd("01");
		row.setAprvOpinionCn(opinionCn);
		row.setDeputyYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		smTemplateAprvDAO.insertSmTemplateAprv(row);
	}

	/** 대기 중인 결재를 승인(02)/반려(03)로 바꾼다. */
	private void decide(String templateNo, String aprvStatCd, LoginVO user, String opinionCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("templateNo", templateNo);
		param.put("aprvStatCd", aprvStatCd);
		param.put("userId", user.getUserId());
		param.put("userNm", user.getUserNm());
		param.put("aprvDt", DtUtil.now());
		param.put("opinionCn", opinionCn);
		if (smTemplateProcMapper.updateApproval(param) == 0) {
			throw new BizRuleException("대기 중인 결재가 없습니다.");
		}
	}

	@Override
	public void requestApproval(String templateNo, LoginVO user, String opinionCn) throws Exception {
		SmTemplateVO vo = lock(templateNo);
		if (smTemplateProcMapper.selectPendingAprvCnt(templateNo) > 0) {
			throw new BizRuleException("이미 결재 진행 중입니다.");
		}
		registApproval(vo, user, opinionCn);
	}

	@Override
	public void decideApproval(String templateNo, boolean approved, LoginVO user, String opinionCn) throws Exception {
		lock(templateNo);
		if (user.getUserId().equals(smTemplateProcMapper.selectAprvRequester(templateNo))) {
			throw new BizRuleException("본인이 올린 결재는 직접 처리할 수 없습니다.");
		}
		if (!approved) {
			requireReason(opinionCn, "반려");
		}
		decide(templateNo, approved ? "02" : "03", user, opinionCn);
	}

	@Override
	public void correct(String templateNo, String aftValue, String reasonCn, LoginVO user) throws Exception {
		requireReason(reasonCn, "정정");
		SmTemplateVO vo = lock(templateNo);
		SmTemplateCrctVO row = new SmTemplateCrctVO();
		row.setTemplateNo(templateNo);
		row.setCrctSeq(String.valueOf(smTemplateProcMapper.selectNextCrctSeq(templateNo)));
		row.setTemplateNm(vo.getTemplateNm());
		row.setApplyDt(vo.getApplyDt());
		row.setCrctTypeCd("01");
		row.setCrctItemNm("템플릿명");
		row.setBefCrctCn(vo.getTemplateNm());
		row.setAftCrctCn(aftValue);
		row.setCrctReasonCn(reasonCn);
		row.setCrctUserId(user.getUserId());
		row.setCrctDt(DtUtil.today());
		row.setAprvYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());

		// 바꾼 값이 업무 규칙에 맞는지 확인한 뒤 반영
		vo.setTemplateNm(aftValue);
		SmTemplateValidator.check(vo);
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("templateNo", templateNo);
		param.put("aftValue", aftValue);
		param.put("userId", user.getUserId());
		smTemplateProcMapper.updateCorrectValue(param);
		smTemplateCrctDAO.insertSmTemplateCrct(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return smTemplateProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<SmTemplateVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", SmTemplateFlow.openStates());
		return smTemplateProcMapper.selectOverdue(param);
	}

	@Override
	public List<SmTemplateVO> retrieveForExport(String stdDt) throws Exception {
		return smTemplateProcMapper.selectForExport(stdDt);
	}
}
