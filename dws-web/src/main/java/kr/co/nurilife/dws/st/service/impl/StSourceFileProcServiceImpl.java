package kr.co.nurilife.dws.st.service.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.dws.st.service.StSourceFileErrVO;
import kr.co.nurilife.dws.st.service.StSourceFileFlow;
import kr.co.nurilife.dws.st.service.StSourceFileHistVO;
import kr.co.nurilife.dws.st.service.StSourceFileProcService;
import kr.co.nurilife.dws.st.service.StSourceFileReconVO;
import kr.co.nurilife.dws.st.service.StSourceFileVO;
import kr.co.nurilife.dws.st.service.StSourceFileValidator;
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
 * @Class Name : StSourceFileProcServiceImpl.java
 * @Description : 원천파일 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.16     김성훈         최초생성
 * @ 2019.06.04     임재현         CSR-2019-0217 페이징 오류 수정
 * @ 2023.01.02     정수진         CSR-2023-0264 권한 체크 추가
 * @ 2023.02.18     강민호         CSR-2023-0727 페이징 오류 수정
 * @ 2024.09.23     정수진         CSR-2024-0587 차세대 전환 대응
 *
 * @author 누리생명 정보계시스템 개발팀 (김성훈)
 * @since 2017.01.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("stSourceFileProcService")
public class StSourceFileProcServiceImpl extends EgovAbstractServiceImpl implements StSourceFileProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(StSourceFileProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 2;

	/** 오류내용 저장 최대 길이 (2000바이트, 한글 기준) */
	private static final int MAX_ERR_LEN = 1000;

	/** StSourceFileProcMapper */
	@Resource(name = "stSourceFileProcMapper")
	private StSourceFileProcMapper stSourceFileProcMapper;

	/** StSourceFileHistMapper */
	@Resource(name = "stSourceFileHistMapper")
	private StSourceFileHistMapper stSourceFileHistMapper;

	/** StSourceFileErrMapper */
	@Resource(name = "stSourceFileErrMapper")
	private StSourceFileErrMapper stSourceFileErrMapper;

	/** StSourceFileReconMapper */
	@Resource(name = "stSourceFileReconMapper")
	private StSourceFileReconMapper stSourceFileReconMapper;

	@Override
	public void extract(String srcFileNo, LoginVO user, String reasonCn) throws Exception {
		StSourceFileVO vo = lock(srcFileNo);
		String aftStatCd = StSourceFileFlow.RULE.next("extract", vo.getStatCd());
		StSourceFileValidator.check(vo);
		changeStatus(vo, "extract", aftStatCd, user, reasonCn);
	}

	@Override
	public void cleanse(String srcFileNo, LoginVO user, String reasonCn) throws Exception {
		StSourceFileVO vo = lock(srcFileNo);
		String aftStatCd = StSourceFileFlow.RULE.next("cleanse", vo.getStatCd());
		changeStatus(vo, "cleanse", aftStatCd, user, reasonCn);
	}

	@Override
	public void load(String srcFileNo, LoginVO user, String reasonCn) throws Exception {
		StSourceFileVO vo = lock(srcFileNo);
		String aftStatCd = StSourceFileFlow.RULE.next("load", vo.getStatCd());
		changeStatus(vo, "load", aftStatCd, user, reasonCn);
	}

	@Override
	public void verify(String srcFileNo, LoginVO user, String reasonCn) throws Exception {
		StSourceFileVO vo = lock(srcFileNo);
		String aftStatCd = StSourceFileFlow.RULE.next("verify", vo.getStatCd());
		changeStatus(vo, "verify", aftStatCd, user, reasonCn);
	}

	@Override
	public void fail(String srcFileNo, LoginVO user, String reasonCn) throws Exception {
		StSourceFileVO vo = lock(srcFileNo);
		String aftStatCd = StSourceFileFlow.RULE.next("fail", vo.getStatCd());
		requireReason(reasonCn, "오류처리");
		changeStatus(vo, "fail", aftStatCd, user, reasonCn);
		registError(vo, "FLOW", reasonCn, user);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private StSourceFileVO lock(String srcFileNo) throws Exception {
		StSourceFileVO vo = stSourceFileProcMapper.selectForUpdate(srcFileNo);
		if (vo == null) {
			throw new BizRuleException("원천파일 정보가 없습니다. 번호: " + srcFileNo);
		}
		return vo;
	}

	private void changeStatus(StSourceFileVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("srcFileNo", vo.getSrcFileNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (stSourceFileProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "원천파일", vo.getSrcFileNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(StSourceFileVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		StSourceFileHistVO row = new StSourceFileHistVO();
		row.setSrcFileNo(vo.getSrcFileNo());
		row.setHistSeq(String.valueOf(stSourceFileProcMapper.selectNextHistSeq(vo.getSrcFileNo())));
		row.setFileNm(vo.getFileNm());
		row.setReceiveDt(vo.getReceiveDt());
		row.setChgTypeCd(StSourceFileFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(StSourceFileFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(StSourceFileFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		stSourceFileHistMapper.registStSourceFileHist(row);
	}

	@Override
	public List<?> retrieveHistory(String srcFileNo) throws Exception {
		return stSourceFileProcMapper.selectHistory(srcFileNo);
	}

	@Override
	public boolean reconcile(String stdDt, String srcSysCd, int srcCnt, BigDecimal srcAmt, LoginVO user) throws Exception {
		Map<String, Object> total = stSourceFileProcMapper.selectDayTotal(stdDt);
		BigDecimal tgtCnt = AmtUtil.toDec(String.valueOf(total.get("CNT")));
		BigDecimal tgtAmt = AmtUtil.toDec(String.valueOf(total.get("AMT")));
		BigDecimal diffCnt = BigDecimal.valueOf(srcCnt).subtract(tgtCnt);
		BigDecimal diffAmt = srcAmt.subtract(tgtAmt);
		boolean matched = diffCnt.signum() == 0 && diffAmt.signum() == 0;

		StSourceFileReconVO row = new StSourceFileReconVO();
		row.setReconDt(stdDt);
		row.setReconSeq(String.valueOf(stSourceFileProcMapper.selectNextReconSeq(stdDt)));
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
		stSourceFileReconMapper.registStSourceFileRecon(row);
		return matched;
	}

	@Override
	public void recordError(String srcFileNo, String errCd, String errCn, LoginVO user) throws Exception {
		registError(lock(srcFileNo), errCd, errCn, user);
	}

	private void registError(StSourceFileVO vo, String errCd, String errCn, LoginVO user) throws Exception {
		StSourceFileErrVO row = new StSourceFileErrVO();
		row.setSrcFileNo(vo.getSrcFileNo());
		row.setErrSeq(String.valueOf(stSourceFileProcMapper.selectNextErrSeq(vo.getSrcFileNo())));
		row.setFileNm(vo.getFileNm());
		row.setReceiveDt(vo.getReceiveDt());
		row.setErrCd(errCd);
		row.setErrStepCd(vo.getStatCd());
		row.setErrNm("원천파일 처리 오류");
		row.setErrCn(errCn != null && errCn.length() > MAX_ERR_LEN ? errCn.substring(0, MAX_ERR_LEN) : errCn);
		row.setErrDt(DtUtil.now());
		row.setRetryCnt("0");
		row.setResolveYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		stSourceFileErrMapper.registStSourceFileErr(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return stSourceFileProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<StSourceFileVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", StSourceFileFlow.openStates());
		return stSourceFileProcMapper.selectOverdue(param);
	}

	@Override
	public List<StSourceFileVO> retrieveForExport(String stdDt) throws Exception {
		return stSourceFileProcMapper.selectForExport(stdDt);
	}
}
