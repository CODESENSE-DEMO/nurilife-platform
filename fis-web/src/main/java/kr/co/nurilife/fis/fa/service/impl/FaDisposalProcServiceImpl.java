package kr.co.nurilife.fis.fa.service.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.fis.fa.service.FaDisposalAprvVO;
import kr.co.nurilife.fis.fa.service.FaDisposalFlow;
import kr.co.nurilife.fis.fa.service.FaDisposalHistVO;
import kr.co.nurilife.fis.fa.service.FaDisposalProcService;
import kr.co.nurilife.fis.fa.service.FaDisposalVO;
import kr.co.nurilife.fis.fa.service.FaDisposalValidator;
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
 * @Class Name : FaDisposalProcServiceImpl.java
 * @Description : 자산처분 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.12     조은비         최초생성
 * @ 2013.10.08     정수진         CSR-2013-0782 개인정보 마스킹 적용
 * @ 2016.10.08     신미경         CSR-2016-0165 개인정보 마스킹 적용
 *
 * @author 누리생명 회계·결산시스템 개발팀 (조은비)
 * @since 2012.04.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("faDisposalProcService")
public class FaDisposalProcServiceImpl extends EgovAbstractServiceImpl implements FaDisposalProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(FaDisposalProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 30;

	/** 증빙 첨부가 필요한 기준금액 */
	private static final BigDecimal ATCH_REQUIRED_AMT = new BigDecimal("5000000");

	/** FaDisposalProcMapper */
	@Resource(name = "faDisposalProcMapper")
	private FaDisposalProcMapper faDisposalProcMapper;

	/** FaDisposalHistDAO */
	@Resource(name = "faDisposalHistDAO")
	private FaDisposalHistDAO faDisposalHistDAO;

	/** FaDisposalAprvDAO */
	@Resource(name = "faDisposalAprvDAO")
	private FaDisposalAprvDAO faDisposalAprvDAO;

	@Override
	public void requestAprv(String disposalNo, LoginVO user, String reasonCn) throws Exception {
		FaDisposalVO vo = lock(disposalNo);
		String aftStatCd = FaDisposalFlow.RULE.next("requestAprv", vo.getStatCd());
		FaDisposalValidator.check(vo);
		changeStatus(vo, "requestAprv", aftStatCd, user, reasonCn);
		registApproval(vo, user, reasonCn);
	}

	@Override
	public void approve(String disposalNo, LoginVO user, String reasonCn) throws Exception {
		FaDisposalVO vo = lock(disposalNo);
		String aftStatCd = FaDisposalFlow.RULE.next("approve", vo.getStatCd());
		if (user.getUserId().equals(vo.getProcUserId())) {
			throw new BizRuleException("본인이 승인요청한 건은 직접 승인할 수 없습니다.");
		}
		changeStatus(vo, "approve", aftStatCd, user, reasonCn);
		decide(disposalNo, "02", user, reasonCn);
	}

	@Override
	public void reject(String disposalNo, LoginVO user, String reasonCn) throws Exception {
		FaDisposalVO vo = lock(disposalNo);
		String aftStatCd = FaDisposalFlow.RULE.next("reject", vo.getStatCd());
		requireReason(reasonCn, "반려");
		changeStatus(vo, "reject", aftStatCd, user, reasonCn);
		decide(disposalNo, "03", user, reasonCn);
	}

	@Override
	public void post(String disposalNo, LoginVO user, String reasonCn) throws Exception {
		FaDisposalVO vo = lock(disposalNo);
		String aftStatCd = FaDisposalFlow.RULE.next("post", vo.getStatCd());
		checkDetailSum(vo);
		checkAttachment(vo);
		changeStatus(vo, "post", aftStatCd, user, reasonCn);
	}

	@Override
	public void cancel(String disposalNo, LoginVO user, String reasonCn) throws Exception {
		FaDisposalVO vo = lock(disposalNo);
		String aftStatCd = FaDisposalFlow.RULE.next("cancel", vo.getStatCd());
		requireReason(reasonCn, "취소");
		changeStatus(vo, "cancel", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private FaDisposalVO lock(String disposalNo) throws Exception {
		FaDisposalVO vo = faDisposalProcMapper.selectForUpdate(disposalNo);
		if (vo == null) {
			throw new BizRuleException("자산처분 정보가 없습니다. 번호: " + disposalNo);
		}
		return vo;
	}

	private void changeStatus(FaDisposalVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("disposalNo", vo.getDisposalNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (faDisposalProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "자산처분", vo.getDisposalNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(FaDisposalVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		FaDisposalHistVO row = new FaDisposalHistVO();
		row.setDisposalNo(vo.getDisposalNo());
		row.setHistSeq(String.valueOf(faDisposalProcMapper.selectNextHistSeq(vo.getDisposalNo())));
		row.setBuyerNm(vo.getBuyerNm());
		row.setBookAmt(vo.getBookAmt());
		row.setChgTypeCd(FaDisposalFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(FaDisposalFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(FaDisposalFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		faDisposalHistDAO.insertFaDisposalHist(row);
	}

	@Override
	public List<?> retrieveHistory(String disposalNo) throws Exception {
		return faDisposalProcMapper.selectHistory(disposalNo);
	}

	private void registApproval(FaDisposalVO vo, LoginVO user, String opinionCn) throws Exception {
		FaDisposalAprvVO row = new FaDisposalAprvVO();
		row.setDisposalNo(vo.getDisposalNo());
		row.setAprvSeq(String.valueOf(faDisposalProcMapper.selectNextAprvSeq(vo.getDisposalNo())));
		row.setBuyerNm(vo.getBuyerNm());
		row.setBookAmt(vo.getBookAmt());
		row.setAprvStepCd("01");
		row.setReqUserId(user.getUserId());
		row.setReqDt(DtUtil.today());
		row.setAprvStatCd("01");
		row.setAprvOpinionCn(opinionCn);
		row.setDeputyYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		faDisposalAprvDAO.insertFaDisposalAprv(row);
	}

	/** 대기 중인 결재를 승인(02)/반려(03)로 바꾼다. */
	private void decide(String disposalNo, String aprvStatCd, LoginVO user, String opinionCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("disposalNo", disposalNo);
		param.put("aprvStatCd", aprvStatCd);
		param.put("userId", user.getUserId());
		param.put("userNm", user.getUserNm());
		param.put("aprvDt", DtUtil.now());
		param.put("opinionCn", opinionCn);
		if (faDisposalProcMapper.updateApproval(param) == 0) {
			throw new BizRuleException("대기 중인 결재가 없습니다.");
		}
	}

	/** 상세가 등록된 건은 상세금액 합계가 장부금액과 같아야 한다. */
	private void checkDetailSum(FaDisposalVO vo) throws Exception {
		BigDecimal sum = faDisposalProcMapper.selectDetailSum(vo.getDisposalNo());
		if (sum != null && sum.compareTo(AmtUtil.toDec(vo.getBookAmt())) != 0) {
			throw new BizRuleException("상세금액 합계가 장부금액과 다릅니다. 상세 " + AmtUtil.format(sum.toPlainString()) + ", 장부금액 "
					+ AmtUtil.format(vo.getBookAmt()));
		}
	}

	/** 기준금액 이상이면 증빙이 있어야 한다. */
	private void checkAttachment(FaDisposalVO vo) throws Exception {
		if (AmtUtil.toDec(vo.getBookAmt()).compareTo(ATCH_REQUIRED_AMT) >= 0 && faDisposalProcMapper.selectAtchCnt(vo.getDisposalNo()) == 0) {
			throw new BizRuleException("장부금액 " + AmtUtil.format(ATCH_REQUIRED_AMT.toPlainString()) + "원 이상은 증빙 첨부가 필요합니다.");
		}
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return faDisposalProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<FaDisposalVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", FaDisposalFlow.openStates());
		return faDisposalProcMapper.selectOverdue(param);
	}

	@Override
	public List<FaDisposalVO> retrieveForExport(String stdDt) throws Exception {
		return faDisposalProcMapper.selectForExport(stdDt);
	}
}
