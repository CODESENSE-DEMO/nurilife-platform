package kr.co.nurilife.cpt.mb.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.mb.service.MbTermsAgreeCrctVO;
import kr.co.nurilife.cpt.mb.service.MbTermsAgreeFlow;
import kr.co.nurilife.cpt.mb.service.MbTermsAgreeHistVO;
import kr.co.nurilife.cpt.mb.service.MbTermsAgreeNotiVO;
import kr.co.nurilife.cpt.mb.service.MbTermsAgreeProcService;
import kr.co.nurilife.cpt.mb.service.MbTermsAgreeVO;
import kr.co.nurilife.cpt.mb.service.MbTermsAgreeValidator;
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
 * @Class Name : MbTermsAgreeProcServiceImpl.java
 * @Description : 약관동의 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.08     윤태식         최초생성
 * @ 2023.04.06     강민호         CSR-2023-0860 운영 오류 수정
 * @ 2023.04.06     이정민         CSR-2023-0426 개인정보 마스킹 적용
 * @ 2023.08.10     최동욱         CSR-2023-0844 페이징 오류 수정
 * @ 2023.10.06     김성훈         CSR-2023-0463 금감원 지적사항 반영
 *
 * @author 누리생명 고객포털 개발팀 (윤태식)
 * @since 2018.03.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("mbTermsAgreeProcService")
public class MbTermsAgreeProcServiceImpl extends EgovAbstractServiceImpl implements MbTermsAgreeProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(MbTermsAgreeProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 10;

	/** MbTermsAgreeProcMapper */
	@Resource(name = "mbTermsAgreeProcMapper")
	private MbTermsAgreeProcMapper mbTermsAgreeProcMapper;

	/** MbTermsAgreeHistMapper */
	@Resource(name = "mbTermsAgreeHistMapper")
	private MbTermsAgreeHistMapper mbTermsAgreeHistMapper;

	/** MbTermsAgreeNotiMapper */
	@Resource(name = "mbTermsAgreeNotiMapper")
	private MbTermsAgreeNotiMapper mbTermsAgreeNotiMapper;

	/** MbTermsAgreeCrctMapper */
	@Resource(name = "mbTermsAgreeCrctMapper")
	private MbTermsAgreeCrctMapper mbTermsAgreeCrctMapper;

	@Override
	public void verify(String agreeNo, LoginVO user, String reasonCn) throws Exception {
		MbTermsAgreeVO vo = lock(agreeNo);
		String aftStatCd = MbTermsAgreeFlow.RULE.next("verify", vo.getStatCd());
		MbTermsAgreeValidator.check(vo);
		changeStatus(vo, "verify", aftStatCd, user, reasonCn);
	}

	@Override
	public void receive(String agreeNo, LoginVO user, String reasonCn) throws Exception {
		MbTermsAgreeVO vo = lock(agreeNo);
		String aftStatCd = MbTermsAgreeFlow.RULE.next("receive", vo.getStatCd());
		changeStatus(vo, "receive", aftStatCd, user, reasonCn);
	}

	@Override
	public void supplement(String agreeNo, LoginVO user, String reasonCn) throws Exception {
		MbTermsAgreeVO vo = lock(agreeNo);
		String aftStatCd = MbTermsAgreeFlow.RULE.next("supplement", vo.getStatCd());
		requireReason(reasonCn, "보완요청");
		changeStatus(vo, "supplement", aftStatCd, user, reasonCn);
	}

	@Override
	public void complete(String agreeNo, LoginVO user, String reasonCn) throws Exception {
		MbTermsAgreeVO vo = lock(agreeNo);
		String aftStatCd = MbTermsAgreeFlow.RULE.next("complete", vo.getStatCd());
		changeStatus(vo, "complete", aftStatCd, user, reasonCn);
	}

	@Override
	public void withdraw(String agreeNo, LoginVO user, String reasonCn) throws Exception {
		MbTermsAgreeVO vo = lock(agreeNo);
		String aftStatCd = MbTermsAgreeFlow.RULE.next("withdraw", vo.getStatCd());
		requireReason(reasonCn, "신청취소");
		changeStatus(vo, "withdraw", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private MbTermsAgreeVO lock(String agreeNo) throws Exception {
		MbTermsAgreeVO vo = mbTermsAgreeProcMapper.selectForUpdate(agreeNo);
		if (vo == null) {
			throw new BizRuleException("약관동의 정보가 없습니다. 번호: " + agreeNo);
		}
		return vo;
	}

	private void changeStatus(MbTermsAgreeVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("agreeNo", vo.getAgreeNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (mbTermsAgreeProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		registNotice(vo, action, aftStatCd, user);
		LOGGER.info("{} {} : {} -> {} by {}", "약관동의", vo.getAgreeNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(MbTermsAgreeVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		MbTermsAgreeHistVO row = new MbTermsAgreeHistVO();
		row.setAgreeNo(vo.getAgreeNo());
		row.setHistSeq(String.valueOf(mbTermsAgreeProcMapper.selectNextHistSeq(vo.getAgreeNo())));
		row.setMemberNm(vo.getMemberNm());
		row.setAgreeDt(vo.getAgreeDt());
		row.setChgTypeCd(MbTermsAgreeFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(MbTermsAgreeFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(MbTermsAgreeFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		mbTermsAgreeHistMapper.registMbTermsAgreeHist(row);
	}

	@Override
	public List<?> retrieveHistory(String agreeNo) throws Exception {
		return mbTermsAgreeProcMapper.selectHistory(agreeNo);
	}

	/** 직전 처리자에게 결과를 알린다. 본인이 처리한 건은 보내지 않는다. */
	private void registNotice(MbTermsAgreeVO vo, String action, String aftStatCd, LoginVO user) throws Exception {
		if (ValidUtil.isEmpty(vo.getProcUserId()) || vo.getProcUserId().equals(user.getUserId())) {
			return;
		}
		MbTermsAgreeNotiVO row = new MbTermsAgreeNotiVO();
		row.setAgreeNo(vo.getAgreeNo());
		row.setNotiSeq(String.valueOf(mbTermsAgreeProcMapper.selectNextNotiSeq(vo.getAgreeNo())));
		row.setMemberNm(vo.getMemberNm());
		row.setAgreeDt(vo.getAgreeDt());
		row.setNotiChannelCd("01");
		row.setNotiTypeCd(MbTermsAgreeFlow.actionCode(action));
		row.setRecvUserId(vo.getProcUserId());
		row.setNotiTitleNm("[약관동의] " + MbTermsAgreeFlow.actionName(action));
		row.setNotiCn(vo.getAgreeNo() + " 건이 " + MbTermsAgreeFlow.RULE.stateName(aftStatCd) + " 상태로 바뀌었습니다.");
		row.setSendDt(DtUtil.now());
		row.setReadYn("N");
		row.setSendResultCd("01");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		mbTermsAgreeNotiMapper.registMbTermsAgreeNoti(row);
	}

	@Override
	public int summarizeDaily(String stdDt, String jobRunNo) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("stdDt", stdDt);
		param.put("befDt", DtUtil.addDays(stdDt, -1));
		param.put("monthStartDt", stdDt.substring(0, 6) + "01");
		param.put("jobRunNo", jobRunNo);
		mbTermsAgreeProcMapper.deleteDaySum(stdDt);
		return mbTermsAgreeProcMapper.insertDaySum(param);
	}

	@Override
	public void correct(String agreeNo, String aftValue, String reasonCn, LoginVO user) throws Exception {
		requireReason(reasonCn, "정정");
		MbTermsAgreeVO vo = lock(agreeNo);
		MbTermsAgreeCrctVO row = new MbTermsAgreeCrctVO();
		row.setAgreeNo(agreeNo);
		row.setCrctSeq(String.valueOf(mbTermsAgreeProcMapper.selectNextCrctSeq(agreeNo)));
		row.setMemberNm(vo.getMemberNm());
		row.setAgreeDt(vo.getAgreeDt());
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
		MbTermsAgreeValidator.check(vo);
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("agreeNo", agreeNo);
		param.put("aftValue", aftValue);
		param.put("userId", user.getUserId());
		mbTermsAgreeProcMapper.updateCorrectValue(param);
		mbTermsAgreeCrctMapper.registMbTermsAgreeCrct(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return mbTermsAgreeProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<MbTermsAgreeVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", MbTermsAgreeFlow.openStates());
		return mbTermsAgreeProcMapper.selectOverdue(param);
	}

	@Override
	public List<MbTermsAgreeVO> retrieveForExport(String stdDt) throws Exception {
		return mbTermsAgreeProcMapper.selectForExport(stdDt);
	}
}
