package kr.co.nurilife.sfa.ac.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ac.service.AcCustNoteCrctVO;
import kr.co.nurilife.sfa.ac.service.AcCustNoteFlow;
import kr.co.nurilife.sfa.ac.service.AcCustNoteHistVO;
import kr.co.nurilife.sfa.ac.service.AcCustNoteNotiVO;
import kr.co.nurilife.sfa.ac.service.AcCustNoteProcService;
import kr.co.nurilife.sfa.ac.service.AcCustNoteVO;
import kr.co.nurilife.sfa.ac.service.AcCustNoteValidator;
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
 * @Class Name : AcCustNoteProcServiceImpl.java
 * @Description : 고객메모 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.16     서준호         최초생성
 * @ 2021.07.16     이정민         CSR-2021-0563 예외처리 보완
 *
 * @author 누리생명 영업지원시스템 개발팀 (서준호)
 * @since 2015.07.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("acCustNoteProcService")
public class AcCustNoteProcServiceImpl extends EgovAbstractServiceImpl implements AcCustNoteProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(AcCustNoteProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 14;

	/** AcCustNoteProcMapper */
	@Resource(name = "acCustNoteProcMapper")
	private AcCustNoteProcMapper acCustNoteProcMapper;

	/** AcCustNoteHistMapper */
	@Resource(name = "acCustNoteHistMapper")
	private AcCustNoteHistMapper acCustNoteHistMapper;

	/** AcCustNoteCrctMapper */
	@Resource(name = "acCustNoteCrctMapper")
	private AcCustNoteCrctMapper acCustNoteCrctMapper;

	/** AcCustNoteNotiMapper */
	@Resource(name = "acCustNoteNotiMapper")
	private AcCustNoteNotiMapper acCustNoteNotiMapper;

	@Override
	public void assign(String noteNo, LoginVO user, String reasonCn) throws Exception {
		AcCustNoteVO vo = lock(noteNo);
		String aftStatCd = AcCustNoteFlow.RULE.next("assign", vo.getStatCd());
		AcCustNoteValidator.check(vo);
		changeStatus(vo, "assign", aftStatCd, user, reasonCn);
	}

	@Override
	public void start(String noteNo, LoginVO user, String reasonCn) throws Exception {
		AcCustNoteVO vo = lock(noteNo);
		String aftStatCd = AcCustNoteFlow.RULE.next("start", vo.getStatCd());
		changeStatus(vo, "start", aftStatCd, user, reasonCn);
	}

	@Override
	public void hold(String noteNo, LoginVO user, String reasonCn) throws Exception {
		AcCustNoteVO vo = lock(noteNo);
		String aftStatCd = AcCustNoteFlow.RULE.next("hold", vo.getStatCd());
		requireReason(reasonCn, "보류");
		changeStatus(vo, "hold", aftStatCd, user, reasonCn);
	}

	@Override
	public void complete(String noteNo, LoginVO user, String reasonCn) throws Exception {
		AcCustNoteVO vo = lock(noteNo);
		String aftStatCd = AcCustNoteFlow.RULE.next("complete", vo.getStatCd());
		changeStatus(vo, "complete", aftStatCd, user, reasonCn);
	}

	@Override
	public void close(String noteNo, LoginVO user, String reasonCn) throws Exception {
		AcCustNoteVO vo = lock(noteNo);
		String aftStatCd = AcCustNoteFlow.RULE.next("close", vo.getStatCd());
		changeStatus(vo, "close", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private AcCustNoteVO lock(String noteNo) throws Exception {
		AcCustNoteVO vo = acCustNoteProcMapper.selectForUpdate(noteNo);
		if (vo == null) {
			throw new BizRuleException("고객메모 정보가 없습니다. 번호: " + noteNo);
		}
		return vo;
	}

	private void changeStatus(AcCustNoteVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("noteNo", vo.getNoteNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (acCustNoteProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		registNotice(vo, action, aftStatCd, user);
		LOGGER.info("{} {} : {} -> {} by {}", "고객메모", vo.getNoteNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(AcCustNoteVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		AcCustNoteHistVO row = new AcCustNoteHistVO();
		row.setNoteNo(vo.getNoteNo());
		row.setHistSeq(String.valueOf(acCustNoteProcMapper.selectNextHistSeq(vo.getNoteNo())));
		row.setCustNm(vo.getCustNm());
		row.setNoteDt(vo.getNoteDt());
		row.setChgTypeCd(AcCustNoteFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(AcCustNoteFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(AcCustNoteFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		acCustNoteHistMapper.registAcCustNoteHist(row);
	}

	@Override
	public List<?> retrieveHistory(String noteNo) throws Exception {
		return acCustNoteProcMapper.selectHistory(noteNo);
	}

	/** 직전 처리자에게 결과를 알린다. 본인이 처리한 건은 보내지 않는다. */
	private void registNotice(AcCustNoteVO vo, String action, String aftStatCd, LoginVO user) throws Exception {
		if (ValidUtil.isEmpty(vo.getProcUserId()) || vo.getProcUserId().equals(user.getUserId())) {
			return;
		}
		AcCustNoteNotiVO row = new AcCustNoteNotiVO();
		row.setNoteNo(vo.getNoteNo());
		row.setNotiSeq(String.valueOf(acCustNoteProcMapper.selectNextNotiSeq(vo.getNoteNo())));
		row.setCustNm(vo.getCustNm());
		row.setNoteDt(vo.getNoteDt());
		row.setNotiChannelCd("01");
		row.setNotiTypeCd(AcCustNoteFlow.actionCode(action));
		row.setRecvUserId(vo.getProcUserId());
		row.setNotiTitleNm("[고객메모] " + AcCustNoteFlow.actionName(action));
		row.setNotiCn(vo.getNoteNo() + " 건이 " + AcCustNoteFlow.RULE.stateName(aftStatCd) + " 상태로 바뀌었습니다.");
		row.setSendDt(DtUtil.now());
		row.setReadYn("N");
		row.setSendResultCd("01");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		acCustNoteNotiMapper.registAcCustNoteNoti(row);
	}

	@Override
	public void correct(String noteNo, String aftValue, String reasonCn, LoginVO user) throws Exception {
		requireReason(reasonCn, "정정");
		AcCustNoteVO vo = lock(noteNo);
		AcCustNoteCrctVO row = new AcCustNoteCrctVO();
		row.setNoteNo(noteNo);
		row.setCrctSeq(String.valueOf(acCustNoteProcMapper.selectNextCrctSeq(noteNo)));
		row.setCustNm(vo.getCustNm());
		row.setNoteDt(vo.getNoteDt());
		row.setCrctTypeCd("01");
		row.setCrctItemNm("고객명");
		row.setBefCrctCn(vo.getCustNm());
		row.setAftCrctCn(aftValue);
		row.setCrctReasonCn(reasonCn);
		row.setCrctUserId(user.getUserId());
		row.setCrctDt(DtUtil.today());
		row.setAprvYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());

		// 바꾼 값이 업무 규칙에 맞는지 확인한 뒤 반영
		vo.setCustNm(aftValue);
		AcCustNoteValidator.check(vo);
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("noteNo", noteNo);
		param.put("aftValue", aftValue);
		param.put("userId", user.getUserId());
		acCustNoteProcMapper.updateCorrectValue(param);
		acCustNoteCrctMapper.registAcCustNoteCrct(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return acCustNoteProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<AcCustNoteVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", AcCustNoteFlow.openStates());
		return acCustNoteProcMapper.selectOverdue(param);
	}

	@Override
	public List<AcCustNoteVO> retrieveForExport(String stdDt) throws Exception {
		return acCustNoteProcMapper.selectForExport(stdDt);
	}
}
