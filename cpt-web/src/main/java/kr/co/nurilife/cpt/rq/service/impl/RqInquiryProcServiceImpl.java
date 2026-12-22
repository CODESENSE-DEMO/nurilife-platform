package kr.co.nurilife.cpt.rq.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.rq.service.RqInquiryErrVO;
import kr.co.nurilife.cpt.rq.service.RqInquiryFlow;
import kr.co.nurilife.cpt.rq.service.RqInquiryHistVO;
import kr.co.nurilife.cpt.rq.service.RqInquiryNotiVO;
import kr.co.nurilife.cpt.rq.service.RqInquiryProcService;
import kr.co.nurilife.cpt.rq.service.RqInquiryVO;
import kr.co.nurilife.cpt.rq.service.RqInquiryValidator;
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
 * @Class Name : RqInquiryProcServiceImpl.java
 * @Description : 온라인문의 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.04     장혜린         최초생성
 * @ 2020.03.09     장혜린         CSR-2020-0334 개인정보 마스킹 적용
 * @ 2020.08.07     오지은         CSR-2020-0463 불필요 로그 정리
 * @ 2022.07.05     윤태식         CSR-2022-0219 컬럼 추가에 따른 수정
 * @ 2023.05.27     황보람         CSR-2023-0082 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 고객포털 개발팀 (장혜린)
 * @since 2018.03.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rqInquiryProcService")
public class RqInquiryProcServiceImpl extends EgovAbstractServiceImpl implements RqInquiryProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqInquiryProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 10;

	/** 오류내용 저장 최대 길이 (2000바이트, 한글 기준) */
	private static final int MAX_ERR_LEN = 1000;

	/** RqInquiryProcMapper */
	@Resource(name = "rqInquiryProcMapper")
	private RqInquiryProcMapper rqInquiryProcMapper;

	/** RqInquiryHistMapper */
	@Resource(name = "rqInquiryHistMapper")
	private RqInquiryHistMapper rqInquiryHistMapper;

	/** RqInquiryNotiMapper */
	@Resource(name = "rqInquiryNotiMapper")
	private RqInquiryNotiMapper rqInquiryNotiMapper;

	/** RqInquiryErrMapper */
	@Resource(name = "rqInquiryErrMapper")
	private RqInquiryErrMapper rqInquiryErrMapper;

	@Override
	public void verify(String inquiryNo, LoginVO user, String reasonCn) throws Exception {
		RqInquiryVO vo = lock(inquiryNo);
		String aftStatCd = RqInquiryFlow.RULE.next("verify", vo.getStatCd());
		RqInquiryValidator.check(vo);
		changeStatus(vo, "verify", aftStatCd, user, reasonCn);
	}

	@Override
	public void receive(String inquiryNo, LoginVO user, String reasonCn) throws Exception {
		RqInquiryVO vo = lock(inquiryNo);
		String aftStatCd = RqInquiryFlow.RULE.next("receive", vo.getStatCd());
		changeStatus(vo, "receive", aftStatCd, user, reasonCn);
	}

	@Override
	public void supplement(String inquiryNo, LoginVO user, String reasonCn) throws Exception {
		RqInquiryVO vo = lock(inquiryNo);
		String aftStatCd = RqInquiryFlow.RULE.next("supplement", vo.getStatCd());
		requireReason(reasonCn, "보완요청");
		changeStatus(vo, "supplement", aftStatCd, user, reasonCn);
	}

	@Override
	public void complete(String inquiryNo, LoginVO user, String reasonCn) throws Exception {
		RqInquiryVO vo = lock(inquiryNo);
		String aftStatCd = RqInquiryFlow.RULE.next("complete", vo.getStatCd());
		changeStatus(vo, "complete", aftStatCd, user, reasonCn);
	}

	@Override
	public void withdraw(String inquiryNo, LoginVO user, String reasonCn) throws Exception {
		RqInquiryVO vo = lock(inquiryNo);
		String aftStatCd = RqInquiryFlow.RULE.next("withdraw", vo.getStatCd());
		requireReason(reasonCn, "신청취소");
		changeStatus(vo, "withdraw", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private RqInquiryVO lock(String inquiryNo) throws Exception {
		RqInquiryVO vo = rqInquiryProcMapper.selectForUpdate(inquiryNo);
		if (vo == null) {
			throw new BizRuleException("온라인문의 정보가 없습니다. 번호: " + inquiryNo);
		}
		return vo;
	}

	private void changeStatus(RqInquiryVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("inquiryNo", vo.getInquiryNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (rqInquiryProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		registNotice(vo, action, aftStatCd, user);
		LOGGER.info("{} {} : {} -> {} by {}", "온라인문의", vo.getInquiryNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(RqInquiryVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		RqInquiryHistVO row = new RqInquiryHistVO();
		row.setInquiryNo(vo.getInquiryNo());
		row.setHistSeq(String.valueOf(rqInquiryProcMapper.selectNextHistSeq(vo.getInquiryNo())));
		row.setMemberNm(vo.getMemberNm());
		row.setInquiryDt(vo.getInquiryDt());
		row.setChgTypeCd(RqInquiryFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(RqInquiryFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(RqInquiryFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		rqInquiryHistMapper.registRqInquiryHist(row);
	}

	@Override
	public List<?> retrieveHistory(String inquiryNo) throws Exception {
		return rqInquiryProcMapper.selectHistory(inquiryNo);
	}

	/** 직전 처리자에게 결과를 알린다. 본인이 처리한 건은 보내지 않는다. */
	private void registNotice(RqInquiryVO vo, String action, String aftStatCd, LoginVO user) throws Exception {
		if (ValidUtil.isEmpty(vo.getProcUserId()) || vo.getProcUserId().equals(user.getUserId())) {
			return;
		}
		RqInquiryNotiVO row = new RqInquiryNotiVO();
		row.setInquiryNo(vo.getInquiryNo());
		row.setNotiSeq(String.valueOf(rqInquiryProcMapper.selectNextNotiSeq(vo.getInquiryNo())));
		row.setMemberNm(vo.getMemberNm());
		row.setInquiryDt(vo.getInquiryDt());
		row.setNotiChannelCd("01");
		row.setNotiTypeCd(RqInquiryFlow.actionCode(action));
		row.setRecvUserId(vo.getProcUserId());
		row.setNotiTitleNm("[온라인문의] " + RqInquiryFlow.actionName(action));
		row.setNotiCn(vo.getInquiryNo() + " 건이 " + RqInquiryFlow.RULE.stateName(aftStatCd) + " 상태로 바뀌었습니다.");
		row.setSendDt(DtUtil.now());
		row.setReadYn("N");
		row.setSendResultCd("01");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		rqInquiryNotiMapper.registRqInquiryNoti(row);
	}

	@Override
	public void recordError(String inquiryNo, String errCd, String errCn, LoginVO user) throws Exception {
		registError(lock(inquiryNo), errCd, errCn, user);
	}

	private void registError(RqInquiryVO vo, String errCd, String errCn, LoginVO user) throws Exception {
		RqInquiryErrVO row = new RqInquiryErrVO();
		row.setInquiryNo(vo.getInquiryNo());
		row.setErrSeq(String.valueOf(rqInquiryProcMapper.selectNextErrSeq(vo.getInquiryNo())));
		row.setMemberNm(vo.getMemberNm());
		row.setInquiryDt(vo.getInquiryDt());
		row.setErrCd(errCd);
		row.setErrStepCd(vo.getStatCd());
		row.setErrNm("온라인문의 처리 오류");
		row.setErrCn(errCn != null && errCn.length() > MAX_ERR_LEN ? errCn.substring(0, MAX_ERR_LEN) : errCn);
		row.setErrDt(DtUtil.now());
		row.setRetryCnt("0");
		row.setResolveYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		rqInquiryErrMapper.registRqInquiryErr(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return rqInquiryProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<RqInquiryVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", RqInquiryFlow.openStates());
		return rqInquiryProcMapper.selectOverdue(param);
	}

	@Override
	public List<RqInquiryVO> retrieveForExport(String stdDt) throws Exception {
		return rqInquiryProcMapper.selectForExport(stdDt);
	}
}
