package kr.co.nurilife.sfa.rm.service.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.rm.service.RmContTransferErrVO;
import kr.co.nurilife.sfa.rm.service.RmContTransferFlow;
import kr.co.nurilife.sfa.rm.service.RmContTransferHistVO;
import kr.co.nurilife.sfa.rm.service.RmContTransferProcService;
import kr.co.nurilife.sfa.rm.service.RmContTransferTrgtVO;
import kr.co.nurilife.sfa.rm.service.RmContTransferVO;
import kr.co.nurilife.sfa.rm.service.RmContTransferValidator;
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
 * @Class Name : RmContTransferProcServiceImpl.java
 * @Description : 계약이관 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.26     박지영         최초생성
 * @ 2017.05.12     임재현         CSR-2017-0756 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 영업지원시스템 개발팀 (박지영)
 * @since 2015.07.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rmContTransferProcService")
public class RmContTransferProcServiceImpl extends EgovAbstractServiceImpl implements RmContTransferProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RmContTransferProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 14;

	/** 오류내용 저장 최대 길이 (2000바이트, 한글 기준) */
	private static final int MAX_ERR_LEN = 1000;

	/** RmContTransferProcMapper */
	@Resource(name = "rmContTransferProcMapper")
	private RmContTransferProcMapper rmContTransferProcMapper;

	/** RmContTransferHistMapper */
	@Resource(name = "rmContTransferHistMapper")
	private RmContTransferHistMapper rmContTransferHistMapper;

	/** RmContTransferErrMapper */
	@Resource(name = "rmContTransferErrMapper")
	private RmContTransferErrMapper rmContTransferErrMapper;

	@Override
	public void assign(String contTransferNo, LoginVO user, String reasonCn) throws Exception {
		RmContTransferVO vo = lock(contTransferNo);
		String aftStatCd = RmContTransferFlow.RULE.next("assign", vo.getStatCd());
		RmContTransferValidator.check(vo);
		changeStatus(vo, "assign", aftStatCd, user, reasonCn);
	}

	@Override
	public void start(String contTransferNo, LoginVO user, String reasonCn) throws Exception {
		RmContTransferVO vo = lock(contTransferNo);
		String aftStatCd = RmContTransferFlow.RULE.next("start", vo.getStatCd());
		changeStatus(vo, "start", aftStatCd, user, reasonCn);
	}

	@Override
	public void hold(String contTransferNo, LoginVO user, String reasonCn) throws Exception {
		RmContTransferVO vo = lock(contTransferNo);
		String aftStatCd = RmContTransferFlow.RULE.next("hold", vo.getStatCd());
		requireReason(reasonCn, "보류");
		changeStatus(vo, "hold", aftStatCd, user, reasonCn);
	}

	@Override
	public void complete(String contTransferNo, LoginVO user, String reasonCn) throws Exception {
		RmContTransferVO vo = lock(contTransferNo);
		String aftStatCd = RmContTransferFlow.RULE.next("complete", vo.getStatCd());
		checkDetailSum(vo);
		changeStatus(vo, "complete", aftStatCd, user, reasonCn);
	}

	@Override
	public void close(String contTransferNo, LoginVO user, String reasonCn) throws Exception {
		RmContTransferVO vo = lock(contTransferNo);
		String aftStatCd = RmContTransferFlow.RULE.next("close", vo.getStatCd());
		changeStatus(vo, "close", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private RmContTransferVO lock(String contTransferNo) throws Exception {
		RmContTransferVO vo = rmContTransferProcMapper.selectForUpdate(contTransferNo);
		if (vo == null) {
			throw new BizRuleException("계약이관 정보가 없습니다. 번호: " + contTransferNo);
		}
		return vo;
	}

	private void changeStatus(RmContTransferVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("contTransferNo", vo.getContTransferNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (rmContTransferProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "계약이관", vo.getContTransferNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(RmContTransferVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		RmContTransferHistVO row = new RmContTransferHistVO();
		row.setContTransferNo(vo.getContTransferNo());
		row.setHistSeq(String.valueOf(rmContTransferProcMapper.selectNextHistSeq(vo.getContTransferNo())));
		row.setTransferNm(vo.getTransferNm());
		row.setPremAmt(vo.getPremAmt());
		row.setChgTypeCd(RmContTransferFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(RmContTransferFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(RmContTransferFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		rmContTransferHistMapper.registRmContTransferHist(row);
	}

	@Override
	public List<?> retrieveHistory(String contTransferNo) throws Exception {
		return rmContTransferProcMapper.selectHistory(contTransferNo);
	}

	/** 상세가 등록된 건은 상세금액 합계가 이관보험료금액과 같아야 한다. */
	private void checkDetailSum(RmContTransferVO vo) throws Exception {
		BigDecimal sum = rmContTransferProcMapper.selectDetailSum(vo.getContTransferNo());
		if (sum != null && sum.compareTo(AmtUtil.toDec(vo.getPremAmt())) != 0) {
			throw new BizRuleException("상세금액 합계가 이관보험료금액과 다릅니다. 상세 " + AmtUtil.format(sum.toPlainString()) + ", 이관보험료금액 "
					+ AmtUtil.format(vo.getPremAmt()));
		}
	}

	@Override
	public int extractTarget(String extrDt, LoginVO user) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("extrDt", extrDt);
		param.put("userId", user.getUserId());
		rmContTransferProcMapper.deleteOpenTrgt(extrDt);
		return rmContTransferProcMapper.insertTrgt(param);
	}

	@Override
	public List<RmContTransferTrgtVO> retrieveOpenTarget(String extrDt) throws Exception {
		return rmContTransferProcMapper.selectOpenTrgt(extrDt);
	}

	@Override
	public void recordTarget(RmContTransferTrgtVO target, String procResultCd, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("extrDt", target.getExtrDt());
		param.put("trgtSeq", target.getTrgtSeq());
		param.put("procYn", "01".equals(procResultCd) ? "Y" : "N");
		param.put("procDt", DtUtil.today());
		param.put("procResultCd", procResultCd);
		param.put("reasonCn", reasonCn);
		rmContTransferProcMapper.updateTrgtResult(param);
	}

	@Override
	public void recordError(String contTransferNo, String errCd, String errCn, LoginVO user) throws Exception {
		registError(lock(contTransferNo), errCd, errCn, user);
	}

	private void registError(RmContTransferVO vo, String errCd, String errCn, LoginVO user) throws Exception {
		RmContTransferErrVO row = new RmContTransferErrVO();
		row.setContTransferNo(vo.getContTransferNo());
		row.setErrSeq(String.valueOf(rmContTransferProcMapper.selectNextErrSeq(vo.getContTransferNo())));
		row.setTransferNm(vo.getTransferNm());
		row.setPremAmt(vo.getPremAmt());
		row.setErrCd(errCd);
		row.setErrStepCd(vo.getStatCd());
		row.setErrNm("계약이관 처리 오류");
		row.setErrCn(errCn != null && errCn.length() > MAX_ERR_LEN ? errCn.substring(0, MAX_ERR_LEN) : errCn);
		row.setErrDt(DtUtil.now());
		row.setRetryCnt("0");
		row.setResolveYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		rmContTransferErrMapper.registRmContTransferErr(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return rmContTransferProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<RmContTransferVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", RmContTransferFlow.openStates());
		return rmContTransferProcMapper.selectOverdue(param);
	}

	@Override
	public List<RmContTransferVO> retrieveForExport(String stdDt) throws Exception {
		return rmContTransferProcMapper.selectForExport(stdDt);
	}
}
