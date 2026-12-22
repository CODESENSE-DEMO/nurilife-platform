package kr.co.nurilife.cpt.bd.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.bd.service.BdBannerAprvVO;
import kr.co.nurilife.cpt.bd.service.BdBannerFlow;
import kr.co.nurilife.cpt.bd.service.BdBannerHistVO;
import kr.co.nurilife.cpt.bd.service.BdBannerProcService;
import kr.co.nurilife.cpt.bd.service.BdBannerVO;
import kr.co.nurilife.cpt.bd.service.BdBannerValidator;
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
 * @Class Name : BdBannerProcServiceImpl.java
 * @Description : 배너 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.18     오지은         최초생성
 * @ 2020.03.12     조은비         CSR-2020-0298 불필요 로그 정리
 * @ 2021.12.27     정수진         CSR-2021-0278 화면 항목 변경
 * @ 2022.05.07     최동욱         CSR-2022-0054 검색조건 기본값 변경
 * @ 2024.07.15     서준호         CSR-2024-0468 금감원 지적사항 반영
 *
 * @author 누리생명 고객포털 개발팀 (오지은)
 * @since 2018.03.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("bdBannerProcService")
public class BdBannerProcServiceImpl extends EgovAbstractServiceImpl implements BdBannerProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(BdBannerProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 10;

	/** BdBannerProcMapper */
	@Resource(name = "bdBannerProcMapper")
	private BdBannerProcMapper bdBannerProcMapper;

	/** BdBannerHistMapper */
	@Resource(name = "bdBannerHistMapper")
	private BdBannerHistMapper bdBannerHistMapper;

	/** BdBannerAprvMapper */
	@Resource(name = "bdBannerAprvMapper")
	private BdBannerAprvMapper bdBannerAprvMapper;

	@Override
	public void verify(String bannerNo, LoginVO user, String reasonCn) throws Exception {
		BdBannerVO vo = lock(bannerNo);
		String aftStatCd = BdBannerFlow.RULE.next("verify", vo.getStatCd());
		BdBannerValidator.check(vo);
		changeStatus(vo, "verify", aftStatCd, user, reasonCn);
	}

	@Override
	public void receive(String bannerNo, LoginVO user, String reasonCn) throws Exception {
		BdBannerVO vo = lock(bannerNo);
		String aftStatCd = BdBannerFlow.RULE.next("receive", vo.getStatCd());
		changeStatus(vo, "receive", aftStatCd, user, reasonCn);
	}

	@Override
	public void supplement(String bannerNo, LoginVO user, String reasonCn) throws Exception {
		BdBannerVO vo = lock(bannerNo);
		String aftStatCd = BdBannerFlow.RULE.next("supplement", vo.getStatCd());
		requireReason(reasonCn, "보완요청");
		changeStatus(vo, "supplement", aftStatCd, user, reasonCn);
	}

	@Override
	public void complete(String bannerNo, LoginVO user, String reasonCn) throws Exception {
		BdBannerVO vo = lock(bannerNo);
		String aftStatCd = BdBannerFlow.RULE.next("complete", vo.getStatCd());
		if (bdBannerProcMapper.selectPendingAprvCnt(bannerNo) > 0) {
			throw new BizRuleException("결재가 끝나지 않은 건입니다.");
		}
		changeStatus(vo, "complete", aftStatCd, user, reasonCn);
	}

	@Override
	public void withdraw(String bannerNo, LoginVO user, String reasonCn) throws Exception {
		BdBannerVO vo = lock(bannerNo);
		String aftStatCd = BdBannerFlow.RULE.next("withdraw", vo.getStatCd());
		requireReason(reasonCn, "신청취소");
		changeStatus(vo, "withdraw", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private BdBannerVO lock(String bannerNo) throws Exception {
		BdBannerVO vo = bdBannerProcMapper.selectForUpdate(bannerNo);
		if (vo == null) {
			throw new BizRuleException("배너 정보가 없습니다. 번호: " + bannerNo);
		}
		return vo;
	}

	private void changeStatus(BdBannerVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("bannerNo", vo.getBannerNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (bdBannerProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "배너", vo.getBannerNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(BdBannerVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		BdBannerHistVO row = new BdBannerHistVO();
		row.setBannerNo(vo.getBannerNo());
		row.setHistSeq(String.valueOf(bdBannerProcMapper.selectNextHistSeq(vo.getBannerNo())));
		row.setBannerNm(vo.getBannerNm());
		row.setStartDt(vo.getStartDt());
		row.setChgTypeCd(BdBannerFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(BdBannerFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(BdBannerFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		bdBannerHistMapper.registBdBannerHist(row);
	}

	@Override
	public List<?> retrieveHistory(String bannerNo) throws Exception {
		return bdBannerProcMapper.selectHistory(bannerNo);
	}

	private void registApproval(BdBannerVO vo, LoginVO user, String opinionCn) throws Exception {
		BdBannerAprvVO row = new BdBannerAprvVO();
		row.setBannerNo(vo.getBannerNo());
		row.setAprvSeq(String.valueOf(bdBannerProcMapper.selectNextAprvSeq(vo.getBannerNo())));
		row.setBannerNm(vo.getBannerNm());
		row.setStartDt(vo.getStartDt());
		row.setAprvStepCd("01");
		row.setReqUserId(user.getUserId());
		row.setReqDt(DtUtil.today());
		row.setAprvStatCd("01");
		row.setAprvOpinionCn(opinionCn);
		row.setDeputyYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		bdBannerAprvMapper.registBdBannerAprv(row);
	}

	/** 대기 중인 결재를 승인(02)/반려(03)로 바꾼다. */
	private void decide(String bannerNo, String aprvStatCd, LoginVO user, String opinionCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("bannerNo", bannerNo);
		param.put("aprvStatCd", aprvStatCd);
		param.put("userId", user.getUserId());
		param.put("userNm", user.getUserNm());
		param.put("aprvDt", DtUtil.now());
		param.put("opinionCn", opinionCn);
		if (bdBannerProcMapper.updateApproval(param) == 0) {
			throw new BizRuleException("대기 중인 결재가 없습니다.");
		}
	}

	@Override
	public void requestApproval(String bannerNo, LoginVO user, String opinionCn) throws Exception {
		BdBannerVO vo = lock(bannerNo);
		if (bdBannerProcMapper.selectPendingAprvCnt(bannerNo) > 0) {
			throw new BizRuleException("이미 결재 진행 중입니다.");
		}
		registApproval(vo, user, opinionCn);
	}

	@Override
	public void decideApproval(String bannerNo, boolean approved, LoginVO user, String opinionCn) throws Exception {
		lock(bannerNo);
		if (user.getUserId().equals(bdBannerProcMapper.selectAprvRequester(bannerNo))) {
			throw new BizRuleException("본인이 올린 결재는 직접 처리할 수 없습니다.");
		}
		if (!approved) {
			requireReason(opinionCn, "반려");
		}
		decide(bannerNo, approved ? "02" : "03", user, opinionCn);
	}

	@Override
	public int summarizeDaily(String stdDt, String jobRunNo) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("stdDt", stdDt);
		param.put("befDt", DtUtil.addDays(stdDt, -1));
		param.put("monthStartDt", stdDt.substring(0, 6) + "01");
		param.put("jobRunNo", jobRunNo);
		bdBannerProcMapper.deleteDaySum(stdDt);
		return bdBannerProcMapper.insertDaySum(param);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return bdBannerProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<BdBannerVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", BdBannerFlow.openStates());
		return bdBannerProcMapper.selectOverdue(param);
	}

	@Override
	public List<BdBannerVO> retrieveForExport(String stdDt) throws Exception {
		return bdBannerProcMapper.selectForExport(stdDt);
	}
}
