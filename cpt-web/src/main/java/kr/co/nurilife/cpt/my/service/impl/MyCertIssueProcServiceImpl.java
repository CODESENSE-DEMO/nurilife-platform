package kr.co.nurilife.cpt.my.service.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.my.service.MyCertIssueFlow;
import kr.co.nurilife.cpt.my.service.MyCertIssueHistVO;
import kr.co.nurilife.cpt.my.service.MyCertIssueNotiVO;
import kr.co.nurilife.cpt.my.service.MyCertIssueProcService;
import kr.co.nurilife.cpt.my.service.MyCertIssueVO;
import kr.co.nurilife.cpt.my.service.MyCertIssueValidator;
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
 * @Class Name : MyCertIssueProcServiceImpl.java
 * @Description : 증명서발급 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.13     조은비         최초생성
 * @ 2020.04.03     서준호         CSR-2020-0193 차세대 전환 대응
 * @ 2022.11.05     신미경         CSR-2022-0799 화면 항목 변경
 * @ 2023.02.02     정수진         CSR-2023-0511 조회조건 추가
 * @ 2023.09.10     강민호         CSR-2023-0858 컬럼 추가에 따른 수정
 *
 * @author 누리생명 고객포털 개발팀 (조은비)
 * @since 2018.03.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("myCertIssueProcService")
public class MyCertIssueProcServiceImpl extends EgovAbstractServiceImpl implements MyCertIssueProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(MyCertIssueProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 10;

	/** 증빙 첨부가 필요한 기준금액 */
	private static final BigDecimal ATCH_REQUIRED_AMT = new BigDecimal("2000000");

	/** MyCertIssueProcMapper */
	@Resource(name = "myCertIssueProcMapper")
	private MyCertIssueProcMapper myCertIssueProcMapper;

	/** MyCertIssueHistMapper */
	@Resource(name = "myCertIssueHistMapper")
	private MyCertIssueHistMapper myCertIssueHistMapper;

	/** MyCertIssueNotiMapper */
	@Resource(name = "myCertIssueNotiMapper")
	private MyCertIssueNotiMapper myCertIssueNotiMapper;

	@Override
	public void verify(String certNo, LoginVO user, String reasonCn) throws Exception {
		MyCertIssueVO vo = lock(certNo);
		String aftStatCd = MyCertIssueFlow.RULE.next("verify", vo.getStatCd());
		MyCertIssueValidator.check(vo);
		changeStatus(vo, "verify", aftStatCd, user, reasonCn);
	}

	@Override
	public void receive(String certNo, LoginVO user, String reasonCn) throws Exception {
		MyCertIssueVO vo = lock(certNo);
		String aftStatCd = MyCertIssueFlow.RULE.next("receive", vo.getStatCd());
		changeStatus(vo, "receive", aftStatCd, user, reasonCn);
	}

	@Override
	public void supplement(String certNo, LoginVO user, String reasonCn) throws Exception {
		MyCertIssueVO vo = lock(certNo);
		String aftStatCd = MyCertIssueFlow.RULE.next("supplement", vo.getStatCd());
		requireReason(reasonCn, "보완요청");
		changeStatus(vo, "supplement", aftStatCd, user, reasonCn);
	}

	@Override
	public void complete(String certNo, LoginVO user, String reasonCn) throws Exception {
		MyCertIssueVO vo = lock(certNo);
		String aftStatCd = MyCertIssueFlow.RULE.next("complete", vo.getStatCd());
		checkAttachment(vo);
		changeStatus(vo, "complete", aftStatCd, user, reasonCn);
	}

	@Override
	public void withdraw(String certNo, LoginVO user, String reasonCn) throws Exception {
		MyCertIssueVO vo = lock(certNo);
		String aftStatCd = MyCertIssueFlow.RULE.next("withdraw", vo.getStatCd());
		requireReason(reasonCn, "신청취소");
		changeStatus(vo, "withdraw", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private MyCertIssueVO lock(String certNo) throws Exception {
		MyCertIssueVO vo = myCertIssueProcMapper.selectForUpdate(certNo);
		if (vo == null) {
			throw new BizRuleException("증명서발급 정보가 없습니다. 번호: " + certNo);
		}
		return vo;
	}

	private void changeStatus(MyCertIssueVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("certNo", vo.getCertNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (myCertIssueProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		registNotice(vo, action, aftStatCd, user);
		LOGGER.info("{} {} : {} -> {} by {}", "증명서발급", vo.getCertNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(MyCertIssueVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		MyCertIssueHistVO row = new MyCertIssueHistVO();
		row.setCertNo(vo.getCertNo());
		row.setHistSeq(String.valueOf(myCertIssueProcMapper.selectNextHistSeq(vo.getCertNo())));
		row.setMemberNm(vo.getMemberNm());
		row.setFeeAmt(vo.getFeeAmt());
		row.setChgTypeCd(MyCertIssueFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(MyCertIssueFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(MyCertIssueFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		myCertIssueHistMapper.registMyCertIssueHist(row);
	}

	@Override
	public List<?> retrieveHistory(String certNo) throws Exception {
		return myCertIssueProcMapper.selectHistory(certNo);
	}

	/** 직전 처리자에게 결과를 알린다. 본인이 처리한 건은 보내지 않는다. */
	private void registNotice(MyCertIssueVO vo, String action, String aftStatCd, LoginVO user) throws Exception {
		if (ValidUtil.isEmpty(vo.getProcUserId()) || vo.getProcUserId().equals(user.getUserId())) {
			return;
		}
		MyCertIssueNotiVO row = new MyCertIssueNotiVO();
		row.setCertNo(vo.getCertNo());
		row.setNotiSeq(String.valueOf(myCertIssueProcMapper.selectNextNotiSeq(vo.getCertNo())));
		row.setMemberNm(vo.getMemberNm());
		row.setFeeAmt(vo.getFeeAmt());
		row.setNotiChannelCd("01");
		row.setNotiTypeCd(MyCertIssueFlow.actionCode(action));
		row.setRecvUserId(vo.getProcUserId());
		row.setNotiTitleNm("[증명서발급] " + MyCertIssueFlow.actionName(action));
		row.setNotiCn(vo.getCertNo() + " 건이 " + MyCertIssueFlow.RULE.stateName(aftStatCd) + " 상태로 바뀌었습니다.");
		row.setSendDt(DtUtil.now());
		row.setReadYn("N");
		row.setSendResultCd("01");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		myCertIssueNotiMapper.registMyCertIssueNoti(row);
	}

	/** 기준금액 이상이면 증빙이 있어야 한다. */
	private void checkAttachment(MyCertIssueVO vo) throws Exception {
		if (AmtUtil.toDec(vo.getFeeAmt()).compareTo(ATCH_REQUIRED_AMT) >= 0 && myCertIssueProcMapper.selectAtchCnt(vo.getCertNo()) == 0) {
			throw new BizRuleException("수수료금액 " + AmtUtil.format(ATCH_REQUIRED_AMT.toPlainString()) + "원 이상은 증빙 첨부가 필요합니다.");
		}
	}

	@Override
	public int summarizeDaily(String stdDt, String jobRunNo) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("stdDt", stdDt);
		param.put("befDt", DtUtil.addDays(stdDt, -1));
		param.put("monthStartDt", stdDt.substring(0, 6) + "01");
		param.put("jobRunNo", jobRunNo);
		myCertIssueProcMapper.deleteDaySum(stdDt);
		return myCertIssueProcMapper.insertDaySum(param);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return myCertIssueProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<MyCertIssueVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", MyCertIssueFlow.openStates());
		return myCertIssueProcMapper.selectOverdue(param);
	}

	@Override
	public List<MyCertIssueVO> retrieveForExport(String stdDt) throws Exception {
		return myCertIssueProcMapper.selectForExport(stdDt);
	}
}
