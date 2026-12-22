package kr.co.nurilife.fis.tx.service.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.fis.tx.service.TxVatReportAprvVO;
import kr.co.nurilife.fis.tx.service.TxVatReportFlow;
import kr.co.nurilife.fis.tx.service.TxVatReportHistVO;
import kr.co.nurilife.fis.tx.service.TxVatReportProcService;
import kr.co.nurilife.fis.tx.service.TxVatReportVO;
import kr.co.nurilife.fis.tx.service.TxVatReportValidator;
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
 * @Class Name : TxVatReportProcServiceImpl.java
 * @Description : 부가세신고 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.20     권혁진         최초생성
 * @ 2015.05.02     황보람         CSR-2015-0087 성능 개선(인덱스 힌트 추가)
 * @ 2022.03.18     김성훈         CSR-2022-0153 조회조건 추가
 * @ 2022.04.14     황보람         CSR-2022-0271 권한 체크 추가
 * @ 2022.11.04     신미경         CSR-2022-0447 운영 오류 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (권혁진)
 * @since 2012.04.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("txVatReportProcService")
public class TxVatReportProcServiceImpl extends EgovAbstractServiceImpl implements TxVatReportProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(TxVatReportProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 30;

	/** 증빙 첨부가 필요한 기준금액 */
	private static final BigDecimal ATCH_REQUIRED_AMT = new BigDecimal("5000000");

	/** TxVatReportProcMapper */
	@Resource(name = "txVatReportProcMapper")
	private TxVatReportProcMapper txVatReportProcMapper;

	/** TxVatReportHistDAO */
	@Resource(name = "txVatReportHistDAO")
	private TxVatReportHistDAO txVatReportHistDAO;

	/** TxVatReportAprvDAO */
	@Resource(name = "txVatReportAprvDAO")
	private TxVatReportAprvDAO txVatReportAprvDAO;

	@Override
	public void requestAprv(String vatReportNo, LoginVO user, String reasonCn) throws Exception {
		TxVatReportVO vo = lock(vatReportNo);
		String aftStatCd = TxVatReportFlow.RULE.next("requestAprv", vo.getStatCd());
		TxVatReportValidator.check(vo);
		changeStatus(vo, "requestAprv", aftStatCd, user, reasonCn);
		registApproval(vo, user, reasonCn);
	}

	@Override
	public void approve(String vatReportNo, LoginVO user, String reasonCn) throws Exception {
		TxVatReportVO vo = lock(vatReportNo);
		String aftStatCd = TxVatReportFlow.RULE.next("approve", vo.getStatCd());
		if (user.getUserId().equals(vo.getProcUserId())) {
			throw new BizRuleException("본인이 승인요청한 건은 직접 승인할 수 없습니다.");
		}
		changeStatus(vo, "approve", aftStatCd, user, reasonCn);
		decide(vatReportNo, "02", user, reasonCn);
	}

	@Override
	public void reject(String vatReportNo, LoginVO user, String reasonCn) throws Exception {
		TxVatReportVO vo = lock(vatReportNo);
		String aftStatCd = TxVatReportFlow.RULE.next("reject", vo.getStatCd());
		requireReason(reasonCn, "반려");
		changeStatus(vo, "reject", aftStatCd, user, reasonCn);
		decide(vatReportNo, "03", user, reasonCn);
	}

	@Override
	public void post(String vatReportNo, LoginVO user, String reasonCn) throws Exception {
		TxVatReportVO vo = lock(vatReportNo);
		String aftStatCd = TxVatReportFlow.RULE.next("post", vo.getStatCd());
		checkDetailSum(vo);
		checkAttachment(vo);
		changeStatus(vo, "post", aftStatCd, user, reasonCn);
	}

	@Override
	public void cancel(String vatReportNo, LoginVO user, String reasonCn) throws Exception {
		TxVatReportVO vo = lock(vatReportNo);
		String aftStatCd = TxVatReportFlow.RULE.next("cancel", vo.getStatCd());
		requireReason(reasonCn, "취소");
		changeStatus(vo, "cancel", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private TxVatReportVO lock(String vatReportNo) throws Exception {
		TxVatReportVO vo = txVatReportProcMapper.selectForUpdate(vatReportNo);
		if (vo == null) {
			throw new BizRuleException("부가세신고 정보가 없습니다. 번호: " + vatReportNo);
		}
		return vo;
	}

	private void changeStatus(TxVatReportVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("vatReportNo", vo.getVatReportNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (txVatReportProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "부가세신고", vo.getVatReportNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(TxVatReportVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		TxVatReportHistVO row = new TxVatReportHistVO();
		row.setVatReportNo(vo.getVatReportNo());
		row.setHistSeq(String.valueOf(txVatReportProcMapper.selectNextHistSeq(vo.getVatReportNo())));
		row.setTaxOfficeNm(vo.getTaxOfficeNm());
		row.setSalesAmt(vo.getSalesAmt());
		row.setChgTypeCd(TxVatReportFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(TxVatReportFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(TxVatReportFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		txVatReportHistDAO.insertTxVatReportHist(row);
	}

	@Override
	public List<?> retrieveHistory(String vatReportNo) throws Exception {
		return txVatReportProcMapper.selectHistory(vatReportNo);
	}

	private void registApproval(TxVatReportVO vo, LoginVO user, String opinionCn) throws Exception {
		TxVatReportAprvVO row = new TxVatReportAprvVO();
		row.setVatReportNo(vo.getVatReportNo());
		row.setAprvSeq(String.valueOf(txVatReportProcMapper.selectNextAprvSeq(vo.getVatReportNo())));
		row.setTaxOfficeNm(vo.getTaxOfficeNm());
		row.setSalesAmt(vo.getSalesAmt());
		row.setAprvStepCd("01");
		row.setReqUserId(user.getUserId());
		row.setReqDt(DtUtil.today());
		row.setAprvStatCd("01");
		row.setAprvOpinionCn(opinionCn);
		row.setDeputyYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		txVatReportAprvDAO.insertTxVatReportAprv(row);
	}

	/** 대기 중인 결재를 승인(02)/반려(03)로 바꾼다. */
	private void decide(String vatReportNo, String aprvStatCd, LoginVO user, String opinionCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("vatReportNo", vatReportNo);
		param.put("aprvStatCd", aprvStatCd);
		param.put("userId", user.getUserId());
		param.put("userNm", user.getUserNm());
		param.put("aprvDt", DtUtil.now());
		param.put("opinionCn", opinionCn);
		if (txVatReportProcMapper.updateApproval(param) == 0) {
			throw new BizRuleException("대기 중인 결재가 없습니다.");
		}
	}

	/** 상세가 등록된 건은 상세금액 합계가 매출금액과 같아야 한다. */
	private void checkDetailSum(TxVatReportVO vo) throws Exception {
		BigDecimal sum = txVatReportProcMapper.selectDetailSum(vo.getVatReportNo());
		if (sum != null && sum.compareTo(AmtUtil.toDec(vo.getSalesAmt())) != 0) {
			throw new BizRuleException("상세금액 합계가 매출금액과 다릅니다. 상세 " + AmtUtil.format(sum.toPlainString()) + ", 매출금액 "
					+ AmtUtil.format(vo.getSalesAmt()));
		}
	}

	/** 기준금액 이상이면 증빙이 있어야 한다. */
	private void checkAttachment(TxVatReportVO vo) throws Exception {
		if (AmtUtil.toDec(vo.getSalesAmt()).compareTo(ATCH_REQUIRED_AMT) >= 0 && txVatReportProcMapper.selectAtchCnt(vo.getVatReportNo()) == 0) {
			throw new BizRuleException("매출금액 " + AmtUtil.format(ATCH_REQUIRED_AMT.toPlainString()) + "원 이상은 증빙 첨부가 필요합니다.");
		}
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return txVatReportProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<TxVatReportVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", TxVatReportFlow.openStates());
		return txVatReportProcMapper.selectOverdue(param);
	}

	@Override
	public List<TxVatReportVO> retrieveForExport(String stdDt) throws Exception {
		return txVatReportProcMapper.selectForExport(stdDt);
	}
}
