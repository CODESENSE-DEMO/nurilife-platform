package kr.co.nurilife.fis.ap.service.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.fis.ap.service.ApTransferFileErrVO;
import kr.co.nurilife.fis.ap.service.ApTransferFileFlow;
import kr.co.nurilife.fis.ap.service.ApTransferFileHistVO;
import kr.co.nurilife.fis.ap.service.ApTransferFileNotiVO;
import kr.co.nurilife.fis.ap.service.ApTransferFileProcService;
import kr.co.nurilife.fis.ap.service.ApTransferFileReconVO;
import kr.co.nurilife.fis.ap.service.ApTransferFileVO;
import kr.co.nurilife.fis.ap.service.ApTransferFileValidator;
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
 * @Class Name : ApTransferFileProcServiceImpl.java
 * @Description : 이체파일 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.03     박지영         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (박지영)
 * @since 2012.04.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("apTransferFileProcService")
public class ApTransferFileProcServiceImpl extends EgovAbstractServiceImpl implements ApTransferFileProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ApTransferFileProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 30;

	/** 오류내용 저장 최대 길이 (2000바이트, 한글 기준) */
	private static final int MAX_ERR_LEN = 1000;

	/** ApTransferFileProcMapper */
	@Resource(name = "apTransferFileProcMapper")
	private ApTransferFileProcMapper apTransferFileProcMapper;

	/** ApTransferFileHistDAO */
	@Resource(name = "apTransferFileHistDAO")
	private ApTransferFileHistDAO apTransferFileHistDAO;

	/** ApTransferFileErrDAO */
	@Resource(name = "apTransferFileErrDAO")
	private ApTransferFileErrDAO apTransferFileErrDAO;

	/** ApTransferFileNotiDAO */
	@Resource(name = "apTransferFileNotiDAO")
	private ApTransferFileNotiDAO apTransferFileNotiDAO;

	/** ApTransferFileReconDAO */
	@Resource(name = "apTransferFileReconDAO")
	private ApTransferFileReconDAO apTransferFileReconDAO;

	@Override
	public void requestAprv(String transferNo, LoginVO user, String reasonCn) throws Exception {
		ApTransferFileVO vo = lock(transferNo);
		String aftStatCd = ApTransferFileFlow.RULE.next("requestAprv", vo.getStatCd());
		ApTransferFileValidator.check(vo);
		changeStatus(vo, "requestAprv", aftStatCd, user, reasonCn);
	}

	@Override
	public void approve(String transferNo, LoginVO user, String reasonCn) throws Exception {
		ApTransferFileVO vo = lock(transferNo);
		String aftStatCd = ApTransferFileFlow.RULE.next("approve", vo.getStatCd());
		if (user.getUserId().equals(vo.getProcUserId())) {
			throw new BizRuleException("본인이 승인요청한 건은 직접 승인할 수 없습니다.");
		}
		changeStatus(vo, "approve", aftStatCd, user, reasonCn);
	}

	@Override
	public void reject(String transferNo, LoginVO user, String reasonCn) throws Exception {
		ApTransferFileVO vo = lock(transferNo);
		String aftStatCd = ApTransferFileFlow.RULE.next("reject", vo.getStatCd());
		requireReason(reasonCn, "반려");
		changeStatus(vo, "reject", aftStatCd, user, reasonCn);
	}

	@Override
	public void post(String transferNo, LoginVO user, String reasonCn) throws Exception {
		ApTransferFileVO vo = lock(transferNo);
		String aftStatCd = ApTransferFileFlow.RULE.next("post", vo.getStatCd());
		changeStatus(vo, "post", aftStatCd, user, reasonCn);
	}

	@Override
	public void cancel(String transferNo, LoginVO user, String reasonCn) throws Exception {
		ApTransferFileVO vo = lock(transferNo);
		String aftStatCd = ApTransferFileFlow.RULE.next("cancel", vo.getStatCd());
		requireReason(reasonCn, "취소");
		changeStatus(vo, "cancel", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private ApTransferFileVO lock(String transferNo) throws Exception {
		ApTransferFileVO vo = apTransferFileProcMapper.selectForUpdate(transferNo);
		if (vo == null) {
			throw new BizRuleException("이체파일 정보가 없습니다. 번호: " + transferNo);
		}
		return vo;
	}

	private void changeStatus(ApTransferFileVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("transferNo", vo.getTransferNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (apTransferFileProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		registNotice(vo, action, aftStatCd, user);
		LOGGER.info("{} {} : {} -> {} by {}", "이체파일", vo.getTransferNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(ApTransferFileVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		ApTransferFileHistVO row = new ApTransferFileHistVO();
		row.setTransferNo(vo.getTransferNo());
		row.setHistSeq(String.valueOf(apTransferFileProcMapper.selectNextHistSeq(vo.getTransferNo())));
		row.setFileNm(vo.getFileNm());
		row.setTotAmt(vo.getTotAmt());
		row.setChgTypeCd(ApTransferFileFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(ApTransferFileFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(ApTransferFileFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		apTransferFileHistDAO.insertApTransferFileHist(row);
	}

	@Override
	public List<?> retrieveHistory(String transferNo) throws Exception {
		return apTransferFileProcMapper.selectHistory(transferNo);
	}

	/** 직전 처리자에게 결과를 알린다. 본인이 처리한 건은 보내지 않는다. */
	private void registNotice(ApTransferFileVO vo, String action, String aftStatCd, LoginVO user) throws Exception {
		if (ValidUtil.isEmpty(vo.getProcUserId()) || vo.getProcUserId().equals(user.getUserId())) {
			return;
		}
		ApTransferFileNotiVO row = new ApTransferFileNotiVO();
		row.setTransferNo(vo.getTransferNo());
		row.setNotiSeq(String.valueOf(apTransferFileProcMapper.selectNextNotiSeq(vo.getTransferNo())));
		row.setFileNm(vo.getFileNm());
		row.setTotAmt(vo.getTotAmt());
		row.setNotiChannelCd("01");
		row.setNotiTypeCd(ApTransferFileFlow.actionCode(action));
		row.setRecvUserId(vo.getProcUserId());
		row.setNotiTitleNm("[이체파일] " + ApTransferFileFlow.actionName(action));
		row.setNotiCn(vo.getTransferNo() + " 건이 " + ApTransferFileFlow.RULE.stateName(aftStatCd) + " 상태로 바뀌었습니다.");
		row.setSendDt(DtUtil.now());
		row.setReadYn("N");
		row.setSendResultCd("01");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		apTransferFileNotiDAO.insertApTransferFileNoti(row);
	}

	@Override
	public boolean reconcile(String stdDt, String srcSysCd, int srcCnt, BigDecimal srcAmt, LoginVO user) throws Exception {
		Map<String, Object> total = apTransferFileProcMapper.selectDayTotal(stdDt);
		BigDecimal tgtCnt = AmtUtil.toDec(String.valueOf(total.get("CNT")));
		BigDecimal tgtAmt = AmtUtil.toDec(String.valueOf(total.get("AMT")));
		BigDecimal diffCnt = BigDecimal.valueOf(srcCnt).subtract(tgtCnt);
		BigDecimal diffAmt = srcAmt.subtract(tgtAmt);
		boolean matched = diffCnt.signum() == 0 && diffAmt.signum() == 0;

		ApTransferFileReconVO row = new ApTransferFileReconVO();
		row.setReconDt(stdDt);
		row.setReconSeq(String.valueOf(apTransferFileProcMapper.selectNextReconSeq(stdDt)));
		row.setSrcSysCd(srcSysCd);
		row.setSrcCnt(String.valueOf(srcCnt));
		row.setSrcAmt(AmtUtil.toStr(srcAmt));
		row.setTgtCnt(AmtUtil.toStr(tgtCnt));
		row.setTgtAmt(AmtUtil.toStr(tgtAmt));
		row.setDiffCnt(AmtUtil.toStr(diffCnt));
		row.setDiffAmt(AmtUtil.toStr(diffAmt));
		row.setReconStatCd(matched ? "01" : "02");
		row.setReconUserId(user.getUserId());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		apTransferFileReconDAO.insertApTransferFileRecon(row);
		return matched;
	}

	@Override
	public void recordError(String transferNo, String errCd, String errCn, LoginVO user) throws Exception {
		registError(lock(transferNo), errCd, errCn, user);
	}

	private void registError(ApTransferFileVO vo, String errCd, String errCn, LoginVO user) throws Exception {
		ApTransferFileErrVO row = new ApTransferFileErrVO();
		row.setTransferNo(vo.getTransferNo());
		row.setErrSeq(String.valueOf(apTransferFileProcMapper.selectNextErrSeq(vo.getTransferNo())));
		row.setFileNm(vo.getFileNm());
		row.setTotAmt(vo.getTotAmt());
		row.setErrCd(errCd);
		row.setErrStepCd(vo.getStatCd());
		row.setErrNm("이체파일 처리 오류");
		row.setErrCn(errCn != null && errCn.length() > MAX_ERR_LEN ? errCn.substring(0, MAX_ERR_LEN) : errCn);
		row.setErrDt(DtUtil.now());
		row.setRetryCnt("0");
		row.setResolveYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		apTransferFileErrDAO.insertApTransferFileErr(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return apTransferFileProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<ApTransferFileVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", ApTransferFileFlow.openStates());
		return apTransferFileProcMapper.selectOverdue(param);
	}

	@Override
	public List<ApTransferFileVO> retrieveForExport(String stdDt) throws Exception {
		return apTransferFileProcMapper.selectForExport(stdDt);
	}
}
