package kr.co.nurilife.fis.iv.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.fis.iv.service.IvLoanCrctVO;
import kr.co.nurilife.fis.iv.service.IvLoanErrVO;
import kr.co.nurilife.fis.iv.service.IvLoanFlow;
import kr.co.nurilife.fis.iv.service.IvLoanHistVO;
import kr.co.nurilife.fis.iv.service.IvLoanProcService;
import kr.co.nurilife.fis.iv.service.IvLoanVO;
import kr.co.nurilife.fis.iv.service.IvLoanValidator;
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
 * @Class Name : IvLoanProcServiceImpl.java
 * @Description : 대출자산 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.01     최동욱         최초생성
 * @ 2014.07.25     임재현         CSR-2014-0653 금감원 지적사항 반영
 * @ 2016.02.27     신미경         CSR-2016-0071 화면 항목 변경
 * @ 2018.09.07     정수진         CSR-2018-0802 금감원 지적사항 반영
 * @ 2023.01.08     오지은         CSR-2023-0409 개인정보 마스킹 적용
 *
 * @author 누리생명 회계·결산시스템 개발팀 (최동욱)
 * @since 2012.04.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ivLoanProcService")
public class IvLoanProcServiceImpl extends EgovAbstractServiceImpl implements IvLoanProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(IvLoanProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 30;

	/** 오류내용 저장 최대 길이 (2000바이트, 한글 기준) */
	private static final int MAX_ERR_LEN = 1000;

	/** IvLoanProcMapper */
	@Resource(name = "ivLoanProcMapper")
	private IvLoanProcMapper ivLoanProcMapper;

	/** IvLoanHistDAO */
	@Resource(name = "ivLoanHistDAO")
	private IvLoanHistDAO ivLoanHistDAO;

	/** IvLoanCrctDAO */
	@Resource(name = "ivLoanCrctDAO")
	private IvLoanCrctDAO ivLoanCrctDAO;

	/** IvLoanErrDAO */
	@Resource(name = "ivLoanErrDAO")
	private IvLoanErrDAO ivLoanErrDAO;

	@Override
	public void requestAprv(String loanNo, LoginVO user, String reasonCn) throws Exception {
		IvLoanVO vo = lock(loanNo);
		String aftStatCd = IvLoanFlow.RULE.next("requestAprv", vo.getStatCd());
		IvLoanValidator.check(vo);
		changeStatus(vo, "requestAprv", aftStatCd, user, reasonCn);
	}

	@Override
	public void approve(String loanNo, LoginVO user, String reasonCn) throws Exception {
		IvLoanVO vo = lock(loanNo);
		String aftStatCd = IvLoanFlow.RULE.next("approve", vo.getStatCd());
		if (user.getUserId().equals(vo.getProcUserId())) {
			throw new BizRuleException("본인이 승인요청한 건은 직접 승인할 수 없습니다.");
		}
		changeStatus(vo, "approve", aftStatCd, user, reasonCn);
	}

	@Override
	public void reject(String loanNo, LoginVO user, String reasonCn) throws Exception {
		IvLoanVO vo = lock(loanNo);
		String aftStatCd = IvLoanFlow.RULE.next("reject", vo.getStatCd());
		requireReason(reasonCn, "반려");
		changeStatus(vo, "reject", aftStatCd, user, reasonCn);
	}

	@Override
	public void post(String loanNo, LoginVO user, String reasonCn) throws Exception {
		IvLoanVO vo = lock(loanNo);
		String aftStatCd = IvLoanFlow.RULE.next("post", vo.getStatCd());
		checkMonthOpen(vo);
		changeStatus(vo, "post", aftStatCd, user, reasonCn);
	}

	@Override
	public void cancel(String loanNo, LoginVO user, String reasonCn) throws Exception {
		IvLoanVO vo = lock(loanNo);
		String aftStatCd = IvLoanFlow.RULE.next("cancel", vo.getStatCd());
		requireReason(reasonCn, "취소");
		changeStatus(vo, "cancel", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private IvLoanVO lock(String loanNo) throws Exception {
		IvLoanVO vo = ivLoanProcMapper.selectForUpdate(loanNo);
		if (vo == null) {
			throw new BizRuleException("대출자산 정보가 없습니다. 번호: " + loanNo);
		}
		return vo;
	}

	private void changeStatus(IvLoanVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("loanNo", vo.getLoanNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (ivLoanProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "대출자산", vo.getLoanNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(IvLoanVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		IvLoanHistVO row = new IvLoanHistVO();
		row.setLoanNo(vo.getLoanNo());
		row.setHistSeq(String.valueOf(ivLoanProcMapper.selectNextHistSeq(vo.getLoanNo())));
		row.setBorrowerNm(vo.getBorrowerNm());
		row.setLoanAmt(vo.getLoanAmt());
		row.setChgTypeCd(IvLoanFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(IvLoanFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(IvLoanFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		ivLoanHistDAO.insertIvLoanHist(row);
	}

	@Override
	public List<?> retrieveHistory(String loanNo) throws Exception {
		return ivLoanProcMapper.selectHistory(loanNo);
	}

	/** 마감된 월의 건은 확정할 수 없다. */
	private void checkMonthOpen(IvLoanVO vo) throws Exception {
		String ym = vo.getExecDt().substring(0, 6);
		if (ivLoanProcMapper.selectClosedCnt(ym) > 0) {
			throw new BizRuleException(ym + " 월은 이미 마감되었습니다.");
		}
	}

	@Override
	public int closeMonth(String closeYm, LoginVO user) throws Exception {
		if (!DtUtil.isYm(closeYm)) {
			throw new BizRuleException("마감년월이 올바르지 않습니다. " + closeYm);
		}
		if (ivLoanProcMapper.selectClosedCnt(closeYm) > 0) {
			throw new BizRuleException(closeYm + " 월은 이미 마감되었습니다.");
		}
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("closeYm", closeYm);
		param.put("befYm", DtUtil.addYm(closeYm, -1));
		param.put("userId", user.getUserId());
		param.put("closeDt", DtUtil.today());
		param.put("reopenCnt", ivLoanProcMapper.selectReopenCnt(closeYm));
		ivLoanProcMapper.deleteMonCls(closeYm);
		return ivLoanProcMapper.insertMonCls(param);
	}

	@Override
	public void reopenMonth(String closeYm, LoginVO user) throws Exception {
		if (ivLoanProcMapper.selectClosedCnt(DtUtil.addYm(closeYm, 1)) > 0) {
			throw new BizRuleException("다음 월이 마감되어 있어 " + closeYm + " 월을 풀 수 없습니다.");
		}
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("closeYm", closeYm);
		param.put("userId", user.getUserId());
		if (ivLoanProcMapper.updateMonClsReopen(param) == 0) {
			throw new BizRuleException(closeYm + " 월은 마감되지 않았습니다.");
		}
	}

	@Override
	public void recordError(String loanNo, String errCd, String errCn, LoginVO user) throws Exception {
		registError(lock(loanNo), errCd, errCn, user);
	}

	private void registError(IvLoanVO vo, String errCd, String errCn, LoginVO user) throws Exception {
		IvLoanErrVO row = new IvLoanErrVO();
		row.setLoanNo(vo.getLoanNo());
		row.setErrSeq(String.valueOf(ivLoanProcMapper.selectNextErrSeq(vo.getLoanNo())));
		row.setBorrowerNm(vo.getBorrowerNm());
		row.setLoanAmt(vo.getLoanAmt());
		row.setErrCd(errCd);
		row.setErrStepCd(vo.getStatCd());
		row.setErrNm("대출자산 처리 오류");
		row.setErrCn(errCn != null && errCn.length() > MAX_ERR_LEN ? errCn.substring(0, MAX_ERR_LEN) : errCn);
		row.setErrDt(DtUtil.now());
		row.setRetryCnt("0");
		row.setResolveYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		ivLoanErrDAO.insertIvLoanErr(row);
	}

	@Override
	public void correct(String loanNo, String aftValue, String reasonCn, LoginVO user) throws Exception {
		requireReason(reasonCn, "정정");
		IvLoanVO vo = lock(loanNo);
		IvLoanCrctVO row = new IvLoanCrctVO();
		row.setLoanNo(loanNo);
		row.setCrctSeq(String.valueOf(ivLoanProcMapper.selectNextCrctSeq(loanNo)));
		row.setBorrowerNm(vo.getBorrowerNm());
		row.setLoanAmt(vo.getLoanAmt());
		row.setCrctTypeCd("01");
		row.setCrctItemNm("대출금액");
		row.setBefCrctAmt(vo.getLoanAmt());
		row.setAftCrctAmt(aftValue);
		row.setCrctReasonCn(reasonCn);
		row.setCrctUserId(user.getUserId());
		row.setCrctDt(DtUtil.today());
		row.setAprvYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());

		// 바꾼 값이 업무 규칙에 맞는지 확인한 뒤 반영
		vo.setLoanAmt(aftValue);
		IvLoanValidator.check(vo);
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("loanNo", loanNo);
		param.put("aftValue", aftValue);
		param.put("userId", user.getUserId());
		ivLoanProcMapper.updateCorrectValue(param);
		ivLoanCrctDAO.insertIvLoanCrct(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return ivLoanProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<IvLoanVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", IvLoanFlow.openStates());
		return ivLoanProcMapper.selectOverdue(param);
	}

	@Override
	public List<IvLoanVO> retrieveForExport(String stdDt) throws Exception {
		return ivLoanProcMapper.selectForExport(stdDt);
	}
}
