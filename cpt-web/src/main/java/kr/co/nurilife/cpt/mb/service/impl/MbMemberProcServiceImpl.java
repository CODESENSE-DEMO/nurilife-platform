package kr.co.nurilife.cpt.mb.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.mb.service.MbMemberCrctVO;
import kr.co.nurilife.cpt.mb.service.MbMemberFlow;
import kr.co.nurilife.cpt.mb.service.MbMemberHistVO;
import kr.co.nurilife.cpt.mb.service.MbMemberNotiVO;
import kr.co.nurilife.cpt.mb.service.MbMemberProcService;
import kr.co.nurilife.cpt.mb.service.MbMemberVO;
import kr.co.nurilife.cpt.mb.service.MbMemberValidator;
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
 * @Class Name : MbMemberProcServiceImpl.java
 * @Description : 포털회원 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.07     김성훈         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (김성훈)
 * @since 2018.03.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("mbMemberProcService")
public class MbMemberProcServiceImpl extends EgovAbstractServiceImpl implements MbMemberProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(MbMemberProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 10;

	/** MbMemberProcMapper */
	@Resource(name = "mbMemberProcMapper")
	private MbMemberProcMapper mbMemberProcMapper;

	/** MbMemberHistMapper */
	@Resource(name = "mbMemberHistMapper")
	private MbMemberHistMapper mbMemberHistMapper;

	/** MbMemberNotiMapper */
	@Resource(name = "mbMemberNotiMapper")
	private MbMemberNotiMapper mbMemberNotiMapper;

	/** MbMemberCrctMapper */
	@Resource(name = "mbMemberCrctMapper")
	private MbMemberCrctMapper mbMemberCrctMapper;

	@Override
	public void verify(String memberNo, LoginVO user, String reasonCn) throws Exception {
		MbMemberVO vo = lock(memberNo);
		String aftStatCd = MbMemberFlow.RULE.next("verify", vo.getStatCd());
		MbMemberValidator.check(vo);
		changeStatus(vo, "verify", aftStatCd, user, reasonCn);
	}

	@Override
	public void receive(String memberNo, LoginVO user, String reasonCn) throws Exception {
		MbMemberVO vo = lock(memberNo);
		String aftStatCd = MbMemberFlow.RULE.next("receive", vo.getStatCd());
		changeStatus(vo, "receive", aftStatCd, user, reasonCn);
	}

	@Override
	public void supplement(String memberNo, LoginVO user, String reasonCn) throws Exception {
		MbMemberVO vo = lock(memberNo);
		String aftStatCd = MbMemberFlow.RULE.next("supplement", vo.getStatCd());
		requireReason(reasonCn, "보완요청");
		changeStatus(vo, "supplement", aftStatCd, user, reasonCn);
	}

	@Override
	public void complete(String memberNo, LoginVO user, String reasonCn) throws Exception {
		MbMemberVO vo = lock(memberNo);
		String aftStatCd = MbMemberFlow.RULE.next("complete", vo.getStatCd());
		changeStatus(vo, "complete", aftStatCd, user, reasonCn);
	}

	@Override
	public void withdraw(String memberNo, LoginVO user, String reasonCn) throws Exception {
		MbMemberVO vo = lock(memberNo);
		String aftStatCd = MbMemberFlow.RULE.next("withdraw", vo.getStatCd());
		requireReason(reasonCn, "신청취소");
		changeStatus(vo, "withdraw", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private MbMemberVO lock(String memberNo) throws Exception {
		MbMemberVO vo = mbMemberProcMapper.selectForUpdate(memberNo);
		if (vo == null) {
			throw new BizRuleException("포털회원 정보가 없습니다. 번호: " + memberNo);
		}
		return vo;
	}

	private void changeStatus(MbMemberVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("memberNo", vo.getMemberNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (mbMemberProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		registNotice(vo, action, aftStatCd, user);
		LOGGER.info("{} {} : {} -> {} by {}", "포털회원", vo.getMemberNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(MbMemberVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		MbMemberHistVO row = new MbMemberHistVO();
		row.setMemberNo(vo.getMemberNo());
		row.setHistSeq(String.valueOf(mbMemberProcMapper.selectNextHistSeq(vo.getMemberNo())));
		row.setMemberNm(vo.getMemberNm());
		row.setBirthDt(vo.getBirthDt());
		row.setChgTypeCd(MbMemberFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(MbMemberFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(MbMemberFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		mbMemberHistMapper.registMbMemberHist(row);
	}

	@Override
	public List<?> retrieveHistory(String memberNo) throws Exception {
		return mbMemberProcMapper.selectHistory(memberNo);
	}

	/** 직전 처리자에게 결과를 알린다. 본인이 처리한 건은 보내지 않는다. */
	private void registNotice(MbMemberVO vo, String action, String aftStatCd, LoginVO user) throws Exception {
		if (ValidUtil.isEmpty(vo.getProcUserId()) || vo.getProcUserId().equals(user.getUserId())) {
			return;
		}
		MbMemberNotiVO row = new MbMemberNotiVO();
		row.setMemberNo(vo.getMemberNo());
		row.setNotiSeq(String.valueOf(mbMemberProcMapper.selectNextNotiSeq(vo.getMemberNo())));
		row.setMemberNm(vo.getMemberNm());
		row.setBirthDt(vo.getBirthDt());
		row.setNotiChannelCd("01");
		row.setNotiTypeCd(MbMemberFlow.actionCode(action));
		row.setRecvUserId(vo.getProcUserId());
		row.setNotiTitleNm("[포털회원] " + MbMemberFlow.actionName(action));
		row.setNotiCn(vo.getMemberNo() + " 건이 " + MbMemberFlow.RULE.stateName(aftStatCd) + " 상태로 바뀌었습니다.");
		row.setSendDt(DtUtil.now());
		row.setReadYn("N");
		row.setSendResultCd("01");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		mbMemberNotiMapper.registMbMemberNoti(row);
	}

	@Override
	public int summarizeDaily(String stdDt, String jobRunNo) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("stdDt", stdDt);
		param.put("befDt", DtUtil.addDays(stdDt, -1));
		param.put("monthStartDt", stdDt.substring(0, 6) + "01");
		param.put("jobRunNo", jobRunNo);
		mbMemberProcMapper.deleteDaySum(stdDt);
		return mbMemberProcMapper.insertDaySum(param);
	}

	@Override
	public void correct(String memberNo, String aftValue, String reasonCn, LoginVO user) throws Exception {
		requireReason(reasonCn, "정정");
		MbMemberVO vo = lock(memberNo);
		MbMemberCrctVO row = new MbMemberCrctVO();
		row.setMemberNo(memberNo);
		row.setCrctSeq(String.valueOf(mbMemberProcMapper.selectNextCrctSeq(memberNo)));
		row.setMemberNm(vo.getMemberNm());
		row.setBirthDt(vo.getBirthDt());
		row.setCrctTypeCd("01");
		row.setCrctItemNm("회원명");
		row.setBefCrctCn(vo.getMemberNm());
		row.setAftCrctCn(aftValue);
		row.setCrctReasonCn(reasonCn);
		row.setCrctUserId(user.getUserId());
		row.setCrctDt(DtUtil.today());
		row.setAprvYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());

		// 바꾼 값이 업무 규칙에 맞는지 확인한 뒤 반영
		vo.setMemberNm(aftValue);
		MbMemberValidator.check(vo);
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("memberNo", memberNo);
		param.put("aftValue", aftValue);
		param.put("userId", user.getUserId());
		mbMemberProcMapper.updateCorrectValue(param);
		mbMemberCrctMapper.registMbMemberCrct(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return mbMemberProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<MbMemberVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", MbMemberFlow.openStates());
		return mbMemberProcMapper.selectOverdue(param);
	}

	@Override
	public List<MbMemberVO> retrieveForExport(String stdDt) throws Exception {
		return mbMemberProcMapper.selectForExport(stdDt);
	}
}
