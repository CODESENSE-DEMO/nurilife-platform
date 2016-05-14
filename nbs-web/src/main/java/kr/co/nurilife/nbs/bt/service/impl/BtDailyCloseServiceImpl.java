package kr.co.nurilife.nbs.bt.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.bt.service.BtDailyCloseService;
import kr.co.nurilife.nbs.cl.service.ClaimPayService;
import kr.co.nurilife.nbs.cmm.service.LoginVO;
import kr.co.nurilife.nbs.cmm.util.CmmUtil;
import kr.co.nurilife.nbs.uw.service.UwJudgeService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : BtDailyCloseServiceImpl.java
 * @Description : 일마감 배치 (자동심사/보류반송/소액자동지급/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.14     오지은         최초생성
 * @ 2018.12.16     오지은         CSR-2018-0234 정렬순서 변경
 * @ 2019.02.28     조은비         CSR-2019-0429 화면 항목 변경
 * @ 2020.01.20     권혁진         CSR-2020-0476 신규 상품 대응
 * @ 2024.01.21     박지영         CSR-2024-0596 개인정보 마스킹 적용
 *
 * @author 누리생명 신계약시스템 구축 TF (오지은)
 * @since 2016.05.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("btDailyCloseService")
public class BtDailyCloseServiceImpl extends EgovAbstractServiceImpl implements BtDailyCloseService {

	private static final Logger LOGGER = LoggerFactory.getLogger(BtDailyCloseServiceImpl.class);

	@Resource(name = "btDailyCloseMapper")
	private BtDailyCloseMapper btDailyCloseMapper;

	@Resource(name = "uwJudgeService")
	private UwJudgeService uwJudgeService;

	@Resource(name = "claimPayService")
	private ClaimPayService claimPayService;

	/**
	 * 일마감 배치 (매일 22:00)
	 * <pre>
	 * 1) 접수 3일 경과 청약 자동심사
	 * 2) 보류 30일 경과 청약 자동 반송
	 * 3) 소액 보험금 자동지급
	 * 4) 일마감 집계
	 * </pre>
	 */
	@Override
	public Map<String, Object> runDailyClose(String baseDt) throws Exception {
		String jobId = "BT_DAILY_CLOSE";
		long execSeq = btDailyCloseMapper.insertJobStart(jobId);
		Map<String, Object> summary = new HashMap<String, Object>();
		LoginVO batchUser = new LoginVO();
		batchUser.setUserId("BATCH");
		batchUser.setUwGradeCd("3");

		// 1) 자동심사
		int judgeCnt = 0;
		int judgeErr = 0;
		List<Map<String, Object>> judgeList = btDailyCloseMapper.selectAutoJudgeTarget(CmmUtil.addDays(baseDt, -3));
		for (Map<String, Object> m : judgeList) {
			try {
				uwJudgeService.judge(CmmUtil.nvl(m.get("contNo")), "BATCH");
				judgeCnt++;
			} catch (Exception e) {
				judgeErr++;
				LOGGER.error("자동심사 오류 " + m.get("contNo"), e);
			}
		}
		summary.put("judgeCnt", judgeCnt);
		summary.put("judgeErr", judgeErr);

		// 2) 보류 30일 경과 자동 반송
		int returnCnt = btDailyCloseMapper.updateHoldExpired(CmmUtil.addDays(baseDt, -30));
		summary.put("returnCnt", returnCnt);

		// 3) 소액 보험금 자동지급
		int payCnt = 0;
		long payAmt = 0L;
		List<Map<String, Object>> payList = claimPayService.selectAutoPayList();
		for (Map<String, Object> m : payList) {
			try {
				payAmt += claimPayService.payClaim(CmmUtil.nvl(m.get("claimNo")), batchUser);
				payCnt++;
			} catch (Exception e) {
			}
		}
		summary.put("payCnt", payCnt);
		summary.put("payAmt", payAmt);

		// 4) 집계
		summary.put("closeDt", baseDt);
		summary.put("contCnt", btDailyCloseMapper.selectDailyContCnt(baseDt));
		summary.put("issuedCnt", btDailyCloseMapper.selectDailyIssuedCnt(baseDt));

		Map<String, Object> end = new HashMap<String, Object>();
		end.put("jobId", jobId);
		end.put("execSeq", execSeq);
		end.put("statCd", "00");
		end.put("procCnt", judgeCnt + returnCnt + payCnt);
		end.put("errCnt", judgeErr);
		end.put("errMsg", "");
		btDailyCloseMapper.updateJobEnd(end);
		LOGGER.info("일마감 종료 " + summary);
		return summary;
	}
}
