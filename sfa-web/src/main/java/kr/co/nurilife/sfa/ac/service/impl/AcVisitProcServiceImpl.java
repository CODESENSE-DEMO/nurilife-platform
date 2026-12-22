package kr.co.nurilife.sfa.ac.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ac.service.AcVisitFlow;
import kr.co.nurilife.sfa.ac.service.AcVisitHistVO;
import kr.co.nurilife.sfa.ac.service.AcVisitNotiVO;
import kr.co.nurilife.sfa.ac.service.AcVisitProcService;
import kr.co.nurilife.sfa.ac.service.AcVisitVO;
import kr.co.nurilife.sfa.ac.service.AcVisitValidator;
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
 * @Class Name : AcVisitProcServiceImpl.java
 * @Description : 방문활동 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.23     이정민         최초생성
 * @ 2017.08.14     김성훈         CSR-2017-0655 정렬순서 변경
 * @ 2021.10.19     권혁진         CSR-2021-0858 컬럼 추가에 따른 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (이정민)
 * @since 2015.07.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("acVisitProcService")
public class AcVisitProcServiceImpl extends EgovAbstractServiceImpl implements AcVisitProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(AcVisitProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 14;

	/** AcVisitProcMapper */
	@Resource(name = "acVisitProcMapper")
	private AcVisitProcMapper acVisitProcMapper;

	/** AcVisitHistMapper */
	@Resource(name = "acVisitHistMapper")
	private AcVisitHistMapper acVisitHistMapper;

	/** AcVisitNotiMapper */
	@Resource(name = "acVisitNotiMapper")
	private AcVisitNotiMapper acVisitNotiMapper;

	@Override
	public void assign(String visitNo, LoginVO user, String reasonCn) throws Exception {
		AcVisitVO vo = lock(visitNo);
		String aftStatCd = AcVisitFlow.RULE.next("assign", vo.getStatCd());
		AcVisitValidator.check(vo);
		changeStatus(vo, "assign", aftStatCd, user, reasonCn);
	}

	@Override
	public void start(String visitNo, LoginVO user, String reasonCn) throws Exception {
		AcVisitVO vo = lock(visitNo);
		String aftStatCd = AcVisitFlow.RULE.next("start", vo.getStatCd());
		changeStatus(vo, "start", aftStatCd, user, reasonCn);
	}

	@Override
	public void hold(String visitNo, LoginVO user, String reasonCn) throws Exception {
		AcVisitVO vo = lock(visitNo);
		String aftStatCd = AcVisitFlow.RULE.next("hold", vo.getStatCd());
		requireReason(reasonCn, "보류");
		changeStatus(vo, "hold", aftStatCd, user, reasonCn);
	}

	@Override
	public void complete(String visitNo, LoginVO user, String reasonCn) throws Exception {
		AcVisitVO vo = lock(visitNo);
		String aftStatCd = AcVisitFlow.RULE.next("complete", vo.getStatCd());
		changeStatus(vo, "complete", aftStatCd, user, reasonCn);
	}

	@Override
	public void close(String visitNo, LoginVO user, String reasonCn) throws Exception {
		AcVisitVO vo = lock(visitNo);
		String aftStatCd = AcVisitFlow.RULE.next("close", vo.getStatCd());
		changeStatus(vo, "close", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private AcVisitVO lock(String visitNo) throws Exception {
		AcVisitVO vo = acVisitProcMapper.selectForUpdate(visitNo);
		if (vo == null) {
			throw new BizRuleException("방문활동 정보가 없습니다. 번호: " + visitNo);
		}
		return vo;
	}

	private void changeStatus(AcVisitVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("visitNo", vo.getVisitNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (acVisitProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		registNotice(vo, action, aftStatCd, user);
		LOGGER.info("{} {} : {} -> {} by {}", "방문활동", vo.getVisitNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(AcVisitVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		AcVisitHistVO row = new AcVisitHistVO();
		row.setVisitNo(vo.getVisitNo());
		row.setHistSeq(String.valueOf(acVisitProcMapper.selectNextHistSeq(vo.getVisitNo())));
		row.setCustNm(vo.getCustNm());
		row.setVisitDt(vo.getVisitDt());
		row.setChgTypeCd(AcVisitFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(AcVisitFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(AcVisitFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		acVisitHistMapper.registAcVisitHist(row);
	}

	@Override
	public List<?> retrieveHistory(String visitNo) throws Exception {
		return acVisitProcMapper.selectHistory(visitNo);
	}

	/** 직전 처리자에게 결과를 알린다. 본인이 처리한 건은 보내지 않는다. */
	private void registNotice(AcVisitVO vo, String action, String aftStatCd, LoginVO user) throws Exception {
		if (ValidUtil.isEmpty(vo.getProcUserId()) || vo.getProcUserId().equals(user.getUserId())) {
			return;
		}
		AcVisitNotiVO row = new AcVisitNotiVO();
		row.setVisitNo(vo.getVisitNo());
		row.setNotiSeq(String.valueOf(acVisitProcMapper.selectNextNotiSeq(vo.getVisitNo())));
		row.setCustNm(vo.getCustNm());
		row.setVisitDt(vo.getVisitDt());
		row.setNotiChannelCd("01");
		row.setNotiTypeCd(AcVisitFlow.actionCode(action));
		row.setRecvUserId(vo.getProcUserId());
		row.setNotiTitleNm("[방문활동] " + AcVisitFlow.actionName(action));
		row.setNotiCn(vo.getVisitNo() + " 건이 " + AcVisitFlow.RULE.stateName(aftStatCd) + " 상태로 바뀌었습니다.");
		row.setSendDt(DtUtil.now());
		row.setReadYn("N");
		row.setSendResultCd("01");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		acVisitNotiMapper.registAcVisitNoti(row);
	}

	@Override
	public int summarizeDaily(String stdDt, String jobRunNo) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("stdDt", stdDt);
		param.put("befDt", DtUtil.addDays(stdDt, -1));
		param.put("monthStartDt", stdDt.substring(0, 6) + "01");
		param.put("jobRunNo", jobRunNo);
		acVisitProcMapper.deleteDaySum(stdDt);
		return acVisitProcMapper.insertDaySum(param);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return acVisitProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<AcVisitVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", AcVisitFlow.openStates());
		return acVisitProcMapper.selectOverdue(param);
	}

	@Override
	public List<AcVisitVO> retrieveForExport(String stdDt) throws Exception {
		return acVisitProcMapper.selectForExport(stdDt);
	}
}
