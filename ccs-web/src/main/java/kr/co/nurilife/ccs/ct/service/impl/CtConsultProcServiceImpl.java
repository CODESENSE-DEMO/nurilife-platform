package kr.co.nurilife.ccs.ct.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ct.service.CtConsultFlow;
import kr.co.nurilife.ccs.ct.service.CtConsultHistVO;
import kr.co.nurilife.ccs.ct.service.CtConsultNotiVO;
import kr.co.nurilife.ccs.ct.service.CtConsultProcService;
import kr.co.nurilife.ccs.ct.service.CtConsultVO;
import kr.co.nurilife.ccs.ct.service.CtConsultValidator;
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
 * @Class Name : CtConsultProcServiceImpl.java
 * @Description : 상담이력 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.23     박지영         최초생성
 * @ 2017.03.05     임재현         CSR-2017-0322 불필요 로그 정리
 * @ 2017.11.01     강민호         CSR-2017-0185 상품 개정 반영
 * @ 2023.12.25     윤태식         CSR-2023-0020 정렬순서 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (박지영)
 * @since 2013.09.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ctConsultProcService")
public class CtConsultProcServiceImpl extends EgovAbstractServiceImpl implements CtConsultProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CtConsultProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 7;

	/** CtConsultProcMapper */
	@Resource(name = "ctConsultProcMapper")
	private CtConsultProcMapper ctConsultProcMapper;

	/** CtConsultHistDAO */
	@Resource(name = "ctConsultHistDAO")
	private CtConsultHistDAO ctConsultHistDAO;

	/** CtConsultNotiDAO */
	@Resource(name = "ctConsultNotiDAO")
	private CtConsultNotiDAO ctConsultNotiDAO;

	@Override
	public void allocate(String consultNo, LoginVO user, String reasonCn) throws Exception {
		CtConsultVO vo = lock(consultNo);
		String aftStatCd = CtConsultFlow.RULE.next("allocate", vo.getStatCd());
		CtConsultValidator.check(vo);
		changeStatus(vo, "allocate", aftStatCd, user, reasonCn);
	}

	@Override
	public void begin(String consultNo, LoginVO user, String reasonCn) throws Exception {
		CtConsultVO vo = lock(consultNo);
		String aftStatCd = CtConsultFlow.RULE.next("begin", vo.getStatCd());
		changeStatus(vo, "begin", aftStatCd, user, reasonCn);
	}

	@Override
	public void transfer(String consultNo, LoginVO user, String reasonCn) throws Exception {
		CtConsultVO vo = lock(consultNo);
		String aftStatCd = CtConsultFlow.RULE.next("transfer", vo.getStatCd());
		requireReason(reasonCn, "이관");
		changeStatus(vo, "transfer", aftStatCd, user, reasonCn);
	}

	@Override
	public void finish(String consultNo, LoginVO user, String reasonCn) throws Exception {
		CtConsultVO vo = lock(consultNo);
		String aftStatCd = CtConsultFlow.RULE.next("finish", vo.getStatCd());
		changeStatus(vo, "finish", aftStatCd, user, reasonCn);
	}

	@Override
	public void terminate(String consultNo, LoginVO user, String reasonCn) throws Exception {
		CtConsultVO vo = lock(consultNo);
		String aftStatCd = CtConsultFlow.RULE.next("terminate", vo.getStatCd());
		changeStatus(vo, "terminate", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private CtConsultVO lock(String consultNo) throws Exception {
		CtConsultVO vo = ctConsultProcMapper.selectForUpdate(consultNo);
		if (vo == null) {
			throw new BizRuleException("상담이력 정보가 없습니다. 번호: " + consultNo);
		}
		return vo;
	}

	private void changeStatus(CtConsultVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("consultNo", vo.getConsultNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (ctConsultProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		registNotice(vo, action, aftStatCd, user);
		LOGGER.info("{} {} : {} -> {} by {}", "상담이력", vo.getConsultNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(CtConsultVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		CtConsultHistVO row = new CtConsultHistVO();
		row.setConsultNo(vo.getConsultNo());
		row.setHistSeq(String.valueOf(ctConsultProcMapper.selectNextHistSeq(vo.getConsultNo())));
		row.setCustNm(vo.getCustNm());
		row.setConsultDt(vo.getConsultDt());
		row.setChgTypeCd(CtConsultFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(CtConsultFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(CtConsultFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		ctConsultHistDAO.insertCtConsultHist(row);
	}

	@Override
	public List<?> retrieveHistory(String consultNo) throws Exception {
		return ctConsultProcMapper.selectHistory(consultNo);
	}

	/** 직전 처리자에게 결과를 알린다. 본인이 처리한 건은 보내지 않는다. */
	private void registNotice(CtConsultVO vo, String action, String aftStatCd, LoginVO user) throws Exception {
		if (ValidUtil.isEmpty(vo.getProcUserId()) || vo.getProcUserId().equals(user.getUserId())) {
			return;
		}
		CtConsultNotiVO row = new CtConsultNotiVO();
		row.setConsultNo(vo.getConsultNo());
		row.setNotiSeq(String.valueOf(ctConsultProcMapper.selectNextNotiSeq(vo.getConsultNo())));
		row.setCustNm(vo.getCustNm());
		row.setConsultDt(vo.getConsultDt());
		row.setNotiChannelCd("01");
		row.setNotiTypeCd(CtConsultFlow.actionCode(action));
		row.setRecvUserId(vo.getProcUserId());
		row.setNotiTitleNm("[상담이력] " + CtConsultFlow.actionName(action));
		row.setNotiCn(vo.getConsultNo() + " 건이 " + CtConsultFlow.RULE.stateName(aftStatCd) + " 상태로 바뀌었습니다.");
		row.setSendDt(DtUtil.now());
		row.setReadYn("N");
		row.setSendResultCd("01");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		ctConsultNotiDAO.insertCtConsultNoti(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return ctConsultProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<CtConsultVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", CtConsultFlow.openStates());
		return ctConsultProcMapper.selectOverdue(param);
	}

	@Override
	public List<CtConsultVO> retrieveForExport(String stdDt) throws Exception {
		return ctConsultProcMapper.selectForExport(stdDt);
	}
}
