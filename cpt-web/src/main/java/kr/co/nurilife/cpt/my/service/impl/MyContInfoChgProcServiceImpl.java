package kr.co.nurilife.cpt.my.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.my.service.MyContInfoChgCrctVO;
import kr.co.nurilife.cpt.my.service.MyContInfoChgFlow;
import kr.co.nurilife.cpt.my.service.MyContInfoChgHistVO;
import kr.co.nurilife.cpt.my.service.MyContInfoChgNotiVO;
import kr.co.nurilife.cpt.my.service.MyContInfoChgProcService;
import kr.co.nurilife.cpt.my.service.MyContInfoChgVO;
import kr.co.nurilife.cpt.my.service.MyContInfoChgValidator;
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
 * @Class Name : MyContInfoChgProcServiceImpl.java
 * @Description : 계약정보변경 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.27     정수진         최초생성
 * @ 2020.05.11     이정민         CSR-2020-0272 조회조건 추가
 * @ 2022.02.16     윤태식         CSR-2022-0172 예외처리 보완
 *
 * @author 누리생명 고객포털 개발팀 (정수진)
 * @since 2018.03.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("myContInfoChgProcService")
public class MyContInfoChgProcServiceImpl extends EgovAbstractServiceImpl implements MyContInfoChgProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(MyContInfoChgProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 10;

	/** MyContInfoChgProcMapper */
	@Resource(name = "myContInfoChgProcMapper")
	private MyContInfoChgProcMapper myContInfoChgProcMapper;

	/** MyContInfoChgHistMapper */
	@Resource(name = "myContInfoChgHistMapper")
	private MyContInfoChgHistMapper myContInfoChgHistMapper;

	/** MyContInfoChgNotiMapper */
	@Resource(name = "myContInfoChgNotiMapper")
	private MyContInfoChgNotiMapper myContInfoChgNotiMapper;

	/** MyContInfoChgCrctMapper */
	@Resource(name = "myContInfoChgCrctMapper")
	private MyContInfoChgCrctMapper myContInfoChgCrctMapper;

	@Override
	public void verify(String chgReqNo, LoginVO user, String reasonCn) throws Exception {
		MyContInfoChgVO vo = lock(chgReqNo);
		String aftStatCd = MyContInfoChgFlow.RULE.next("verify", vo.getStatCd());
		MyContInfoChgValidator.check(vo);
		changeStatus(vo, "verify", aftStatCd, user, reasonCn);
	}

	@Override
	public void receive(String chgReqNo, LoginVO user, String reasonCn) throws Exception {
		MyContInfoChgVO vo = lock(chgReqNo);
		String aftStatCd = MyContInfoChgFlow.RULE.next("receive", vo.getStatCd());
		changeStatus(vo, "receive", aftStatCd, user, reasonCn);
	}

	@Override
	public void supplement(String chgReqNo, LoginVO user, String reasonCn) throws Exception {
		MyContInfoChgVO vo = lock(chgReqNo);
		String aftStatCd = MyContInfoChgFlow.RULE.next("supplement", vo.getStatCd());
		requireReason(reasonCn, "보완요청");
		changeStatus(vo, "supplement", aftStatCd, user, reasonCn);
	}

	@Override
	public void complete(String chgReqNo, LoginVO user, String reasonCn) throws Exception {
		MyContInfoChgVO vo = lock(chgReqNo);
		String aftStatCd = MyContInfoChgFlow.RULE.next("complete", vo.getStatCd());
		changeStatus(vo, "complete", aftStatCd, user, reasonCn);
	}

	@Override
	public void withdraw(String chgReqNo, LoginVO user, String reasonCn) throws Exception {
		MyContInfoChgVO vo = lock(chgReqNo);
		String aftStatCd = MyContInfoChgFlow.RULE.next("withdraw", vo.getStatCd());
		requireReason(reasonCn, "신청취소");
		changeStatus(vo, "withdraw", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private MyContInfoChgVO lock(String chgReqNo) throws Exception {
		MyContInfoChgVO vo = myContInfoChgProcMapper.selectForUpdate(chgReqNo);
		if (vo == null) {
			throw new BizRuleException("계약정보변경 정보가 없습니다. 번호: " + chgReqNo);
		}
		return vo;
	}

	private void changeStatus(MyContInfoChgVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("chgReqNo", vo.getChgReqNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (myContInfoChgProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		registNotice(vo, action, aftStatCd, user);
		LOGGER.info("{} {} : {} -> {} by {}", "계약정보변경", vo.getChgReqNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(MyContInfoChgVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		MyContInfoChgHistVO row = new MyContInfoChgHistVO();
		row.setChgReqNo(vo.getChgReqNo());
		row.setHistSeq(String.valueOf(myContInfoChgProcMapper.selectNextHistSeq(vo.getChgReqNo())));
		row.setContractorNm(vo.getContractorNm());
		row.setReqDt(vo.getReqDt());
		row.setChgTypeCd(MyContInfoChgFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(MyContInfoChgFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(MyContInfoChgFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		myContInfoChgHistMapper.registMyContInfoChgHist(row);
	}

	@Override
	public List<?> retrieveHistory(String chgReqNo) throws Exception {
		return myContInfoChgProcMapper.selectHistory(chgReqNo);
	}

	/** 직전 처리자에게 결과를 알린다. 본인이 처리한 건은 보내지 않는다. */
	private void registNotice(MyContInfoChgVO vo, String action, String aftStatCd, LoginVO user) throws Exception {
		if (ValidUtil.isEmpty(vo.getProcUserId()) || vo.getProcUserId().equals(user.getUserId())) {
			return;
		}
		MyContInfoChgNotiVO row = new MyContInfoChgNotiVO();
		row.setChgReqNo(vo.getChgReqNo());
		row.setNotiSeq(String.valueOf(myContInfoChgProcMapper.selectNextNotiSeq(vo.getChgReqNo())));
		row.setContractorNm(vo.getContractorNm());
		row.setReqDt(vo.getReqDt());
		row.setNotiChannelCd("01");
		row.setNotiTypeCd(MyContInfoChgFlow.actionCode(action));
		row.setRecvUserId(vo.getProcUserId());
		row.setNotiTitleNm("[계약정보변경] " + MyContInfoChgFlow.actionName(action));
		row.setNotiCn(vo.getChgReqNo() + " 건이 " + MyContInfoChgFlow.RULE.stateName(aftStatCd) + " 상태로 바뀌었습니다.");
		row.setSendDt(DtUtil.now());
		row.setReadYn("N");
		row.setSendResultCd("01");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		myContInfoChgNotiMapper.registMyContInfoChgNoti(row);
	}

	@Override
	public void correct(String chgReqNo, String aftValue, String reasonCn, LoginVO user) throws Exception {
		requireReason(reasonCn, "정정");
		MyContInfoChgVO vo = lock(chgReqNo);
		MyContInfoChgCrctVO row = new MyContInfoChgCrctVO();
		row.setChgReqNo(chgReqNo);
		row.setCrctSeq(String.valueOf(myContInfoChgProcMapper.selectNextCrctSeq(chgReqNo)));
		row.setContractorNm(vo.getContractorNm());
		row.setReqDt(vo.getReqDt());
		row.setCrctTypeCd("01");
		row.setCrctItemNm("계약자명");
		row.setBefCrctCn(vo.getContractorNm());
		row.setAftCrctCn(aftValue);
		row.setCrctReasonCn(reasonCn);
		row.setCrctUserId(user.getUserId());
		row.setCrctDt(DtUtil.today());
		row.setAprvYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());

		// 바꾼 값이 업무 규칙에 맞는지 확인한 뒤 반영
		vo.setContractorNm(aftValue);
		MyContInfoChgValidator.check(vo);
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("chgReqNo", chgReqNo);
		param.put("aftValue", aftValue);
		param.put("userId", user.getUserId());
		myContInfoChgProcMapper.updateCorrectValue(param);
		myContInfoChgCrctMapper.registMyContInfoChgCrct(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return myContInfoChgProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<MyContInfoChgVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", MyContInfoChgFlow.openStates());
		return myContInfoChgProcMapper.selectOverdue(param);
	}

	@Override
	public List<MyContInfoChgVO> retrieveForExport(String stdDt) throws Exception {
		return myContInfoChgProcMapper.selectForExport(stdDt);
	}
}
