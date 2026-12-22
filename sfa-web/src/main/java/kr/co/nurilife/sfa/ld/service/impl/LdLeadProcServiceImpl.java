package kr.co.nurilife.sfa.ld.service.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ld.service.LdLeadFlow;
import kr.co.nurilife.sfa.ld.service.LdLeadHistVO;
import kr.co.nurilife.sfa.ld.service.LdLeadNotiVO;
import kr.co.nurilife.sfa.ld.service.LdLeadProcService;
import kr.co.nurilife.sfa.ld.service.LdLeadTrgtVO;
import kr.co.nurilife.sfa.ld.service.LdLeadVO;
import kr.co.nurilife.sfa.ld.service.LdLeadValidator;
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
 * @Class Name : LdLeadProcServiceImpl.java
 * @Description : 가망고객 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.20     황보람         최초생성
 * @ 2016.07.06     이정민         CSR-2016-0799 상품 개정 반영
 * @ 2019.01.19     박지영         CSR-2019-0099 페이징 오류 수정
 * @ 2019.07.13     한승우         CSR-2019-0837 성능 개선(인덱스 힌트 추가)
 * @ 2020.02.01     윤태식         CSR-2020-0042 운영 오류 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (황보람)
 * @since 2015.07.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ldLeadProcService")
public class LdLeadProcServiceImpl extends EgovAbstractServiceImpl implements LdLeadProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(LdLeadProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 14;

	/** LdLeadProcMapper */
	@Resource(name = "ldLeadProcMapper")
	private LdLeadProcMapper ldLeadProcMapper;

	/** LdLeadHistMapper */
	@Resource(name = "ldLeadHistMapper")
	private LdLeadHistMapper ldLeadHistMapper;

	/** LdLeadNotiMapper */
	@Resource(name = "ldLeadNotiMapper")
	private LdLeadNotiMapper ldLeadNotiMapper;

	@Override
	public void assign(String leadNo, LoginVO user, String reasonCn) throws Exception {
		LdLeadVO vo = lock(leadNo);
		String aftStatCd = LdLeadFlow.RULE.next("assign", vo.getStatCd());
		LdLeadValidator.check(vo);
		changeStatus(vo, "assign", aftStatCd, user, reasonCn);
	}

	@Override
	public void start(String leadNo, LoginVO user, String reasonCn) throws Exception {
		LdLeadVO vo = lock(leadNo);
		String aftStatCd = LdLeadFlow.RULE.next("start", vo.getStatCd());
		changeStatus(vo, "start", aftStatCd, user, reasonCn);
	}

	@Override
	public void hold(String leadNo, LoginVO user, String reasonCn) throws Exception {
		LdLeadVO vo = lock(leadNo);
		String aftStatCd = LdLeadFlow.RULE.next("hold", vo.getStatCd());
		requireReason(reasonCn, "보류");
		changeStatus(vo, "hold", aftStatCd, user, reasonCn);
	}

	@Override
	public void complete(String leadNo, LoginVO user, String reasonCn) throws Exception {
		LdLeadVO vo = lock(leadNo);
		String aftStatCd = LdLeadFlow.RULE.next("complete", vo.getStatCd());
		checkDetailSum(vo);
		changeStatus(vo, "complete", aftStatCd, user, reasonCn);
	}

	@Override
	public void close(String leadNo, LoginVO user, String reasonCn) throws Exception {
		LdLeadVO vo = lock(leadNo);
		String aftStatCd = LdLeadFlow.RULE.next("close", vo.getStatCd());
		changeStatus(vo, "close", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private LdLeadVO lock(String leadNo) throws Exception {
		LdLeadVO vo = ldLeadProcMapper.selectForUpdate(leadNo);
		if (vo == null) {
			throw new BizRuleException("가망고객 정보가 없습니다. 번호: " + leadNo);
		}
		return vo;
	}

	private void changeStatus(LdLeadVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("leadNo", vo.getLeadNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (ldLeadProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		registNotice(vo, action, aftStatCd, user);
		LOGGER.info("{} {} : {} -> {} by {}", "가망고객", vo.getLeadNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(LdLeadVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		LdLeadHistVO row = new LdLeadHistVO();
		row.setLeadNo(vo.getLeadNo());
		row.setHistSeq(String.valueOf(ldLeadProcMapper.selectNextHistSeq(vo.getLeadNo())));
		row.setLeadNm(vo.getLeadNm());
		row.setExpectPremAmt(vo.getExpectPremAmt());
		row.setChgTypeCd(LdLeadFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(LdLeadFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(LdLeadFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		ldLeadHistMapper.registLdLeadHist(row);
	}

	@Override
	public List<?> retrieveHistory(String leadNo) throws Exception {
		return ldLeadProcMapper.selectHistory(leadNo);
	}

	/** 직전 처리자에게 결과를 알린다. 본인이 처리한 건은 보내지 않는다. */
	private void registNotice(LdLeadVO vo, String action, String aftStatCd, LoginVO user) throws Exception {
		if (ValidUtil.isEmpty(vo.getProcUserId()) || vo.getProcUserId().equals(user.getUserId())) {
			return;
		}
		LdLeadNotiVO row = new LdLeadNotiVO();
		row.setLeadNo(vo.getLeadNo());
		row.setNotiSeq(String.valueOf(ldLeadProcMapper.selectNextNotiSeq(vo.getLeadNo())));
		row.setLeadNm(vo.getLeadNm());
		row.setExpectPremAmt(vo.getExpectPremAmt());
		row.setNotiChannelCd("01");
		row.setNotiTypeCd(LdLeadFlow.actionCode(action));
		row.setRecvUserId(vo.getProcUserId());
		row.setNotiTitleNm("[가망고객] " + LdLeadFlow.actionName(action));
		row.setNotiCn(vo.getLeadNo() + " 건이 " + LdLeadFlow.RULE.stateName(aftStatCd) + " 상태로 바뀌었습니다.");
		row.setSendDt(DtUtil.now());
		row.setReadYn("N");
		row.setSendResultCd("01");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		ldLeadNotiMapper.registLdLeadNoti(row);
	}

	/** 상세가 등록된 건은 상세금액 합계가 예상보험료금액과 같아야 한다. */
	private void checkDetailSum(LdLeadVO vo) throws Exception {
		BigDecimal sum = ldLeadProcMapper.selectDetailSum(vo.getLeadNo());
		if (sum != null && sum.compareTo(AmtUtil.toDec(vo.getExpectPremAmt())) != 0) {
			throw new BizRuleException("상세금액 합계가 예상보험료금액과 다릅니다. 상세 " + AmtUtil.format(sum.toPlainString()) + ", 예상보험료금액 "
					+ AmtUtil.format(vo.getExpectPremAmt()));
		}
	}

	@Override
	public int extractTarget(String extrDt, LoginVO user) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("extrDt", extrDt);
		param.put("userId", user.getUserId());
		ldLeadProcMapper.deleteOpenTrgt(extrDt);
		return ldLeadProcMapper.insertTrgt(param);
	}

	@Override
	public List<LdLeadTrgtVO> retrieveOpenTarget(String extrDt) throws Exception {
		return ldLeadProcMapper.selectOpenTrgt(extrDt);
	}

	@Override
	public void recordTarget(LdLeadTrgtVO target, String procResultCd, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("extrDt", target.getExtrDt());
		param.put("trgtSeq", target.getTrgtSeq());
		param.put("procYn", "01".equals(procResultCd) ? "Y" : "N");
		param.put("procDt", DtUtil.today());
		param.put("procResultCd", procResultCd);
		param.put("reasonCn", reasonCn);
		ldLeadProcMapper.updateTrgtResult(param);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return ldLeadProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<LdLeadVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", LdLeadFlow.openStates());
		return ldLeadProcMapper.selectOverdue(param);
	}

	@Override
	public List<LdLeadVO> retrieveForExport(String stdDt) throws Exception {
		return ldLeadProcMapper.selectForExport(stdDt);
	}
}
