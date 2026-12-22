package kr.co.nurilife.cpt.bd.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.bd.service.BdNoticeAprvVO;
import kr.co.nurilife.cpt.bd.service.BdNoticeCrctVO;
import kr.co.nurilife.cpt.bd.service.BdNoticeFlow;
import kr.co.nurilife.cpt.bd.service.BdNoticeHistVO;
import kr.co.nurilife.cpt.bd.service.BdNoticeProcService;
import kr.co.nurilife.cpt.bd.service.BdNoticeVO;
import kr.co.nurilife.cpt.bd.service.BdNoticeValidator;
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
 * @Class Name : BdNoticeProcServiceImpl.java
 * @Description : 공지사항 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.24     박지영         최초생성
 * @ 2024.09.07     한승우         CSR-2024-0850 조회조건 추가
 *
 * @author 누리생명 고객포털 개발팀 (박지영)
 * @since 2018.03.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("bdNoticeProcService")
public class BdNoticeProcServiceImpl extends EgovAbstractServiceImpl implements BdNoticeProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(BdNoticeProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 10;

	/** BdNoticeProcMapper */
	@Resource(name = "bdNoticeProcMapper")
	private BdNoticeProcMapper bdNoticeProcMapper;

	/** BdNoticeHistMapper */
	@Resource(name = "bdNoticeHistMapper")
	private BdNoticeHistMapper bdNoticeHistMapper;

	/** BdNoticeAprvMapper */
	@Resource(name = "bdNoticeAprvMapper")
	private BdNoticeAprvMapper bdNoticeAprvMapper;

	/** BdNoticeCrctMapper */
	@Resource(name = "bdNoticeCrctMapper")
	private BdNoticeCrctMapper bdNoticeCrctMapper;

	@Override
	public void verify(String noticeNo, LoginVO user, String reasonCn) throws Exception {
		BdNoticeVO vo = lock(noticeNo);
		String aftStatCd = BdNoticeFlow.RULE.next("verify", vo.getStatCd());
		BdNoticeValidator.check(vo);
		changeStatus(vo, "verify", aftStatCd, user, reasonCn);
	}

	@Override
	public void receive(String noticeNo, LoginVO user, String reasonCn) throws Exception {
		BdNoticeVO vo = lock(noticeNo);
		String aftStatCd = BdNoticeFlow.RULE.next("receive", vo.getStatCd());
		changeStatus(vo, "receive", aftStatCd, user, reasonCn);
	}

	@Override
	public void supplement(String noticeNo, LoginVO user, String reasonCn) throws Exception {
		BdNoticeVO vo = lock(noticeNo);
		String aftStatCd = BdNoticeFlow.RULE.next("supplement", vo.getStatCd());
		requireReason(reasonCn, "보완요청");
		changeStatus(vo, "supplement", aftStatCd, user, reasonCn);
	}

	@Override
	public void complete(String noticeNo, LoginVO user, String reasonCn) throws Exception {
		BdNoticeVO vo = lock(noticeNo);
		String aftStatCd = BdNoticeFlow.RULE.next("complete", vo.getStatCd());
		if (bdNoticeProcMapper.selectPendingAprvCnt(noticeNo) > 0) {
			throw new BizRuleException("결재가 끝나지 않은 건입니다.");
		}
		changeStatus(vo, "complete", aftStatCd, user, reasonCn);
	}

	@Override
	public void withdraw(String noticeNo, LoginVO user, String reasonCn) throws Exception {
		BdNoticeVO vo = lock(noticeNo);
		String aftStatCd = BdNoticeFlow.RULE.next("withdraw", vo.getStatCd());
		requireReason(reasonCn, "신청취소");
		changeStatus(vo, "withdraw", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private BdNoticeVO lock(String noticeNo) throws Exception {
		BdNoticeVO vo = bdNoticeProcMapper.selectForUpdate(noticeNo);
		if (vo == null) {
			throw new BizRuleException("공지사항 정보가 없습니다. 번호: " + noticeNo);
		}
		return vo;
	}

	private void changeStatus(BdNoticeVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("noticeNo", vo.getNoticeNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (bdNoticeProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "공지사항", vo.getNoticeNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(BdNoticeVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		BdNoticeHistVO row = new BdNoticeHistVO();
		row.setNoticeNo(vo.getNoticeNo());
		row.setHistSeq(String.valueOf(bdNoticeProcMapper.selectNextHistSeq(vo.getNoticeNo())));
		row.setNoticeNm(vo.getNoticeNm());
		row.setStartDt(vo.getStartDt());
		row.setChgTypeCd(BdNoticeFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(BdNoticeFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(BdNoticeFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		bdNoticeHistMapper.registBdNoticeHist(row);
	}

	@Override
	public List<?> retrieveHistory(String noticeNo) throws Exception {
		return bdNoticeProcMapper.selectHistory(noticeNo);
	}

	private void registApproval(BdNoticeVO vo, LoginVO user, String opinionCn) throws Exception {
		BdNoticeAprvVO row = new BdNoticeAprvVO();
		row.setNoticeNo(vo.getNoticeNo());
		row.setAprvSeq(String.valueOf(bdNoticeProcMapper.selectNextAprvSeq(vo.getNoticeNo())));
		row.setNoticeNm(vo.getNoticeNm());
		row.setStartDt(vo.getStartDt());
		row.setAprvStepCd("01");
		row.setReqUserId(user.getUserId());
		row.setReqDt(DtUtil.today());
		row.setAprvStatCd("01");
		row.setAprvOpinionCn(opinionCn);
		row.setDeputyYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		bdNoticeAprvMapper.registBdNoticeAprv(row);
	}

	/** 대기 중인 결재를 승인(02)/반려(03)로 바꾼다. */
	private void decide(String noticeNo, String aprvStatCd, LoginVO user, String opinionCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("noticeNo", noticeNo);
		param.put("aprvStatCd", aprvStatCd);
		param.put("userId", user.getUserId());
		param.put("userNm", user.getUserNm());
		param.put("aprvDt", DtUtil.now());
		param.put("opinionCn", opinionCn);
		if (bdNoticeProcMapper.updateApproval(param) == 0) {
			throw new BizRuleException("대기 중인 결재가 없습니다.");
		}
	}

	@Override
	public void requestApproval(String noticeNo, LoginVO user, String opinionCn) throws Exception {
		BdNoticeVO vo = lock(noticeNo);
		if (bdNoticeProcMapper.selectPendingAprvCnt(noticeNo) > 0) {
			throw new BizRuleException("이미 결재 진행 중입니다.");
		}
		registApproval(vo, user, opinionCn);
	}

	@Override
	public void decideApproval(String noticeNo, boolean approved, LoginVO user, String opinionCn) throws Exception {
		lock(noticeNo);
		if (user.getUserId().equals(bdNoticeProcMapper.selectAprvRequester(noticeNo))) {
			throw new BizRuleException("본인이 올린 결재는 직접 처리할 수 없습니다.");
		}
		if (!approved) {
			requireReason(opinionCn, "반려");
		}
		decide(noticeNo, approved ? "02" : "03", user, opinionCn);
	}

	@Override
	public void correct(String noticeNo, String aftValue, String reasonCn, LoginVO user) throws Exception {
		requireReason(reasonCn, "정정");
		BdNoticeVO vo = lock(noticeNo);
		BdNoticeCrctVO row = new BdNoticeCrctVO();
		row.setNoticeNo(noticeNo);
		row.setCrctSeq(String.valueOf(bdNoticeProcMapper.selectNextCrctSeq(noticeNo)));
		row.setNoticeNm(vo.getNoticeNm());
		row.setStartDt(vo.getStartDt());
		row.setCrctTypeCd("01");
		row.setCrctItemNm("공지제목");
		row.setBefCrctCn(vo.getNoticeNm());
		row.setAftCrctCn(aftValue);
		row.setCrctReasonCn(reasonCn);
		row.setCrctUserId(user.getUserId());
		row.setCrctDt(DtUtil.today());
		row.setAprvYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());

		// 바꾼 값이 업무 규칙에 맞는지 확인한 뒤 반영
		vo.setNoticeNm(aftValue);
		BdNoticeValidator.check(vo);
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("noticeNo", noticeNo);
		param.put("aftValue", aftValue);
		param.put("userId", user.getUserId());
		bdNoticeProcMapper.updateCorrectValue(param);
		bdNoticeCrctMapper.registBdNoticeCrct(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return bdNoticeProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<BdNoticeVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", BdNoticeFlow.openStates());
		return bdNoticeProcMapper.selectOverdue(param);
	}

	@Override
	public List<BdNoticeVO> retrieveForExport(String stdDt) throws Exception {
		return bdNoticeProcMapper.selectForExport(stdDt);
	}
}
