package kr.co.nurilife.ccs.ct.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ct.service.CtKnowledgeAprvVO;
import kr.co.nurilife.ccs.ct.service.CtKnowledgeCrctVO;
import kr.co.nurilife.ccs.ct.service.CtKnowledgeFlow;
import kr.co.nurilife.ccs.ct.service.CtKnowledgeHistVO;
import kr.co.nurilife.ccs.ct.service.CtKnowledgeProcService;
import kr.co.nurilife.ccs.ct.service.CtKnowledgeVO;
import kr.co.nurilife.ccs.ct.service.CtKnowledgeValidator;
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
 * @Class Name : CtKnowledgeProcServiceImpl.java
 * @Description : 지식정보 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.24     장혜린         최초생성
 * @ 2014.10.23     권혁진         CSR-2014-0782 운영 오류 수정
 * @ 2015.09.01     오지은         CSR-2015-0490 운영 오류 수정
 * @ 2018.10.04     장혜린         CSR-2018-0896 신규 상품 대응
 * @ 2023.03.14     정수진         CSR-2023-0812 화면 항목 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (장혜린)
 * @since 2013.09.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ctKnowledgeProcService")
public class CtKnowledgeProcServiceImpl extends EgovAbstractServiceImpl implements CtKnowledgeProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CtKnowledgeProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 7;

	/** CtKnowledgeProcMapper */
	@Resource(name = "ctKnowledgeProcMapper")
	private CtKnowledgeProcMapper ctKnowledgeProcMapper;

	/** CtKnowledgeHistDAO */
	@Resource(name = "ctKnowledgeHistDAO")
	private CtKnowledgeHistDAO ctKnowledgeHistDAO;

	/** CtKnowledgeAprvDAO */
	@Resource(name = "ctKnowledgeAprvDAO")
	private CtKnowledgeAprvDAO ctKnowledgeAprvDAO;

	/** CtKnowledgeCrctDAO */
	@Resource(name = "ctKnowledgeCrctDAO")
	private CtKnowledgeCrctDAO ctKnowledgeCrctDAO;

	@Override
	public void allocate(String knowNo, LoginVO user, String reasonCn) throws Exception {
		CtKnowledgeVO vo = lock(knowNo);
		String aftStatCd = CtKnowledgeFlow.RULE.next("allocate", vo.getStatCd());
		CtKnowledgeValidator.check(vo);
		changeStatus(vo, "allocate", aftStatCd, user, reasonCn);
	}

	@Override
	public void begin(String knowNo, LoginVO user, String reasonCn) throws Exception {
		CtKnowledgeVO vo = lock(knowNo);
		String aftStatCd = CtKnowledgeFlow.RULE.next("begin", vo.getStatCd());
		changeStatus(vo, "begin", aftStatCd, user, reasonCn);
	}

	@Override
	public void transfer(String knowNo, LoginVO user, String reasonCn) throws Exception {
		CtKnowledgeVO vo = lock(knowNo);
		String aftStatCd = CtKnowledgeFlow.RULE.next("transfer", vo.getStatCd());
		requireReason(reasonCn, "이관");
		changeStatus(vo, "transfer", aftStatCd, user, reasonCn);
	}

	@Override
	public void finish(String knowNo, LoginVO user, String reasonCn) throws Exception {
		CtKnowledgeVO vo = lock(knowNo);
		String aftStatCd = CtKnowledgeFlow.RULE.next("finish", vo.getStatCd());
		if (ctKnowledgeProcMapper.selectPendingAprvCnt(knowNo) > 0) {
			throw new BizRuleException("결재가 끝나지 않은 건입니다.");
		}
		changeStatus(vo, "finish", aftStatCd, user, reasonCn);
	}

	@Override
	public void terminate(String knowNo, LoginVO user, String reasonCn) throws Exception {
		CtKnowledgeVO vo = lock(knowNo);
		String aftStatCd = CtKnowledgeFlow.RULE.next("terminate", vo.getStatCd());
		changeStatus(vo, "terminate", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private CtKnowledgeVO lock(String knowNo) throws Exception {
		CtKnowledgeVO vo = ctKnowledgeProcMapper.selectForUpdate(knowNo);
		if (vo == null) {
			throw new BizRuleException("지식정보 정보가 없습니다. 번호: " + knowNo);
		}
		return vo;
	}

	private void changeStatus(CtKnowledgeVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("knowNo", vo.getKnowNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (ctKnowledgeProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "지식정보", vo.getKnowNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(CtKnowledgeVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		CtKnowledgeHistVO row = new CtKnowledgeHistVO();
		row.setKnowNo(vo.getKnowNo());
		row.setHistSeq(String.valueOf(ctKnowledgeProcMapper.selectNextHistSeq(vo.getKnowNo())));
		row.setKnowNm(vo.getKnowNm());
		row.setWriteDt(vo.getWriteDt());
		row.setChgTypeCd(CtKnowledgeFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(CtKnowledgeFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(CtKnowledgeFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		ctKnowledgeHistDAO.insertCtKnowledgeHist(row);
	}

	@Override
	public List<?> retrieveHistory(String knowNo) throws Exception {
		return ctKnowledgeProcMapper.selectHistory(knowNo);
	}

	private void registApproval(CtKnowledgeVO vo, LoginVO user, String opinionCn) throws Exception {
		CtKnowledgeAprvVO row = new CtKnowledgeAprvVO();
		row.setKnowNo(vo.getKnowNo());
		row.setAprvSeq(String.valueOf(ctKnowledgeProcMapper.selectNextAprvSeq(vo.getKnowNo())));
		row.setKnowNm(vo.getKnowNm());
		row.setWriteDt(vo.getWriteDt());
		row.setAprvStepCd("01");
		row.setReqUserId(user.getUserId());
		row.setReqDt(DtUtil.today());
		row.setAprvStatCd("01");
		row.setAprvOpinionCn(opinionCn);
		row.setDeputyYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		ctKnowledgeAprvDAO.insertCtKnowledgeAprv(row);
	}

	/** 대기 중인 결재를 승인(02)/반려(03)로 바꾼다. */
	private void decide(String knowNo, String aprvStatCd, LoginVO user, String opinionCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("knowNo", knowNo);
		param.put("aprvStatCd", aprvStatCd);
		param.put("userId", user.getUserId());
		param.put("userNm", user.getUserNm());
		param.put("aprvDt", DtUtil.now());
		param.put("opinionCn", opinionCn);
		if (ctKnowledgeProcMapper.updateApproval(param) == 0) {
			throw new BizRuleException("대기 중인 결재가 없습니다.");
		}
	}

	@Override
	public void requestApproval(String knowNo, LoginVO user, String opinionCn) throws Exception {
		CtKnowledgeVO vo = lock(knowNo);
		if (ctKnowledgeProcMapper.selectPendingAprvCnt(knowNo) > 0) {
			throw new BizRuleException("이미 결재 진행 중입니다.");
		}
		registApproval(vo, user, opinionCn);
	}

	@Override
	public void decideApproval(String knowNo, boolean approved, LoginVO user, String opinionCn) throws Exception {
		lock(knowNo);
		if (user.getUserId().equals(ctKnowledgeProcMapper.selectAprvRequester(knowNo))) {
			throw new BizRuleException("본인이 올린 결재는 직접 처리할 수 없습니다.");
		}
		if (!approved) {
			requireReason(opinionCn, "반려");
		}
		decide(knowNo, approved ? "02" : "03", user, opinionCn);
	}

	@Override
	public void correct(String knowNo, String aftValue, String reasonCn, LoginVO user) throws Exception {
		requireReason(reasonCn, "정정");
		CtKnowledgeVO vo = lock(knowNo);
		CtKnowledgeCrctVO row = new CtKnowledgeCrctVO();
		row.setKnowNo(knowNo);
		row.setCrctSeq(String.valueOf(ctKnowledgeProcMapper.selectNextCrctSeq(knowNo)));
		row.setKnowNm(vo.getKnowNm());
		row.setWriteDt(vo.getWriteDt());
		row.setCrctTypeCd("01");
		row.setCrctItemNm("지식제목");
		row.setBefCrctCn(vo.getKnowNm());
		row.setAftCrctCn(aftValue);
		row.setCrctReasonCn(reasonCn);
		row.setCrctUserId(user.getUserId());
		row.setCrctDt(DtUtil.today());
		row.setAprvYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());

		// 바꾼 값이 업무 규칙에 맞는지 확인한 뒤 반영
		vo.setKnowNm(aftValue);
		CtKnowledgeValidator.check(vo);
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("knowNo", knowNo);
		param.put("aftValue", aftValue);
		param.put("userId", user.getUserId());
		ctKnowledgeProcMapper.updateCorrectValue(param);
		ctKnowledgeCrctDAO.insertCtKnowledgeCrct(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return ctKnowledgeProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<CtKnowledgeVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", CtKnowledgeFlow.openStates());
		return ctKnowledgeProcMapper.selectOverdue(param);
	}

	@Override
	public List<CtKnowledgeVO> retrieveForExport(String stdDt) throws Exception {
		return ctKnowledgeProcMapper.selectForExport(stdDt);
	}
}
