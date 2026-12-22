package kr.co.nurilife.ccs.ws.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ws.service.WsForecastCrctVO;
import kr.co.nurilife.ccs.ws.service.WsForecastFlow;
import kr.co.nurilife.ccs.ws.service.WsForecastHistVO;
import kr.co.nurilife.ccs.ws.service.WsForecastProcService;
import kr.co.nurilife.ccs.ws.service.WsForecastVO;
import kr.co.nurilife.ccs.ws.service.WsForecastValidator;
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
 * @Class Name : WsForecastProcServiceImpl.java
 * @Description : 콜예측 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.24     이정민         최초생성
 * @ 2016.08.07     오지은         CSR-2016-0193 개인정보 마스킹 적용
 * @ 2019.06.08     조은비         CSR-2019-0826 금감원 지적사항 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (이정민)
 * @since 2013.09.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("wsForecastProcService")
public class WsForecastProcServiceImpl extends EgovAbstractServiceImpl implements WsForecastProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(WsForecastProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 7;

	/** WsForecastProcMapper */
	@Resource(name = "wsForecastProcMapper")
	private WsForecastProcMapper wsForecastProcMapper;

	/** WsForecastHistDAO */
	@Resource(name = "wsForecastHistDAO")
	private WsForecastHistDAO wsForecastHistDAO;

	/** WsForecastCrctDAO */
	@Resource(name = "wsForecastCrctDAO")
	private WsForecastCrctDAO wsForecastCrctDAO;

	@Override
	public void allocate(String forecastNo, LoginVO user, String reasonCn) throws Exception {
		WsForecastVO vo = lock(forecastNo);
		String aftStatCd = WsForecastFlow.RULE.next("allocate", vo.getStatCd());
		WsForecastValidator.check(vo);
		changeStatus(vo, "allocate", aftStatCd, user, reasonCn);
	}

	@Override
	public void begin(String forecastNo, LoginVO user, String reasonCn) throws Exception {
		WsForecastVO vo = lock(forecastNo);
		String aftStatCd = WsForecastFlow.RULE.next("begin", vo.getStatCd());
		changeStatus(vo, "begin", aftStatCd, user, reasonCn);
	}

	@Override
	public void transfer(String forecastNo, LoginVO user, String reasonCn) throws Exception {
		WsForecastVO vo = lock(forecastNo);
		String aftStatCd = WsForecastFlow.RULE.next("transfer", vo.getStatCd());
		requireReason(reasonCn, "이관");
		changeStatus(vo, "transfer", aftStatCd, user, reasonCn);
	}

	@Override
	public void finish(String forecastNo, LoginVO user, String reasonCn) throws Exception {
		WsForecastVO vo = lock(forecastNo);
		String aftStatCd = WsForecastFlow.RULE.next("finish", vo.getStatCd());
		checkMonthOpen(vo);
		changeStatus(vo, "finish", aftStatCd, user, reasonCn);
	}

	@Override
	public void terminate(String forecastNo, LoginVO user, String reasonCn) throws Exception {
		WsForecastVO vo = lock(forecastNo);
		String aftStatCd = WsForecastFlow.RULE.next("terminate", vo.getStatCd());
		changeStatus(vo, "terminate", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private WsForecastVO lock(String forecastNo) throws Exception {
		WsForecastVO vo = wsForecastProcMapper.selectForUpdate(forecastNo);
		if (vo == null) {
			throw new BizRuleException("콜예측 정보가 없습니다. 번호: " + forecastNo);
		}
		return vo;
	}

	private void changeStatus(WsForecastVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("forecastNo", vo.getForecastNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (wsForecastProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "콜예측", vo.getForecastNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(WsForecastVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		WsForecastHistVO row = new WsForecastHistVO();
		row.setForecastNo(vo.getForecastNo());
		row.setHistSeq(String.valueOf(wsForecastProcMapper.selectNextHistSeq(vo.getForecastNo())));
		row.setForecastNm(vo.getForecastNm());
		row.setBaseDt(vo.getBaseDt());
		row.setChgTypeCd(WsForecastFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(WsForecastFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(WsForecastFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		wsForecastHistDAO.insertWsForecastHist(row);
	}

	@Override
	public List<?> retrieveHistory(String forecastNo) throws Exception {
		return wsForecastProcMapper.selectHistory(forecastNo);
	}

	@Override
	public int summarizeDaily(String stdDt, String jobRunNo) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("stdDt", stdDt);
		param.put("befDt", DtUtil.addDays(stdDt, -1));
		param.put("monthStartDt", stdDt.substring(0, 6) + "01");
		param.put("jobRunNo", jobRunNo);
		wsForecastProcMapper.deleteDaySum(stdDt);
		return wsForecastProcMapper.insertDaySum(param);
	}

	/** 마감된 월의 건은 확정할 수 없다. */
	private void checkMonthOpen(WsForecastVO vo) throws Exception {
		String ym = vo.getBaseDt().substring(0, 6);
		if (wsForecastProcMapper.selectClosedCnt(ym) > 0) {
			throw new BizRuleException(ym + " 월은 이미 마감되었습니다.");
		}
	}

	@Override
	public int closeMonth(String closeYm, LoginVO user) throws Exception {
		if (!DtUtil.isYm(closeYm)) {
			throw new BizRuleException("마감년월이 올바르지 않습니다. " + closeYm);
		}
		if (wsForecastProcMapper.selectClosedCnt(closeYm) > 0) {
			throw new BizRuleException(closeYm + " 월은 이미 마감되었습니다.");
		}
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("closeYm", closeYm);
		param.put("befYm", DtUtil.addYm(closeYm, -1));
		param.put("userId", user.getUserId());
		param.put("closeDt", DtUtil.today());
		param.put("reopenCnt", wsForecastProcMapper.selectReopenCnt(closeYm));
		wsForecastProcMapper.deleteMonCls(closeYm);
		return wsForecastProcMapper.insertMonCls(param);
	}

	@Override
	public void reopenMonth(String closeYm, LoginVO user) throws Exception {
		if (wsForecastProcMapper.selectClosedCnt(DtUtil.addYm(closeYm, 1)) > 0) {
			throw new BizRuleException("다음 월이 마감되어 있어 " + closeYm + " 월을 풀 수 없습니다.");
		}
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("closeYm", closeYm);
		param.put("userId", user.getUserId());
		if (wsForecastProcMapper.updateMonClsReopen(param) == 0) {
			throw new BizRuleException(closeYm + " 월은 마감되지 않았습니다.");
		}
	}

	@Override
	public void correct(String forecastNo, String aftValue, String reasonCn, LoginVO user) throws Exception {
		requireReason(reasonCn, "정정");
		WsForecastVO vo = lock(forecastNo);
		WsForecastCrctVO row = new WsForecastCrctVO();
		row.setForecastNo(forecastNo);
		row.setCrctSeq(String.valueOf(wsForecastProcMapper.selectNextCrctSeq(forecastNo)));
		row.setForecastNm(vo.getForecastNm());
		row.setBaseDt(vo.getBaseDt());
		row.setCrctTypeCd("01");
		row.setCrctItemNm("예측명");
		row.setBefCrctCn(vo.getForecastNm());
		row.setAftCrctCn(aftValue);
		row.setCrctReasonCn(reasonCn);
		row.setCrctUserId(user.getUserId());
		row.setCrctDt(DtUtil.today());
		row.setAprvYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());

		// 바꾼 값이 업무 규칙에 맞는지 확인한 뒤 반영
		vo.setForecastNm(aftValue);
		WsForecastValidator.check(vo);
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("forecastNo", forecastNo);
		param.put("aftValue", aftValue);
		param.put("userId", user.getUserId());
		wsForecastProcMapper.updateCorrectValue(param);
		wsForecastCrctDAO.insertWsForecastCrct(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return wsForecastProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<WsForecastVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", WsForecastFlow.openStates());
		return wsForecastProcMapper.selectOverdue(param);
	}

	@Override
	public List<WsForecastVO> retrieveForExport(String stdDt) throws Exception {
		return wsForecastProcMapper.selectForExport(stdDt);
	}
}
