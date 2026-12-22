package kr.co.nurilife.fis.fa.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.fis.fa.service.FaAssetAprvVO;
import kr.co.nurilife.fis.fa.service.FaAssetCrctVO;
import kr.co.nurilife.fis.fa.service.FaAssetFlow;
import kr.co.nurilife.fis.fa.service.FaAssetHistVO;
import kr.co.nurilife.fis.fa.service.FaAssetProcService;
import kr.co.nurilife.fis.fa.service.FaAssetVO;
import kr.co.nurilife.fis.fa.service.FaAssetValidator;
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
 * @Class Name : FaAssetProcServiceImpl.java
 * @Description : 고정자산 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.07     권혁진         최초생성
 * @ 2017.07.25     서준호         CSR-2017-0248 페이징 오류 수정
 * @ 2019.05.08     윤태식         CSR-2019-0580 불필요 로그 정리
 * @ 2023.11.28     황보람         CSR-2023-0678 차세대 전환 대응
 * @ 2024.09.12     정수진         CSR-2024-0557 컬럼 추가에 따른 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (권혁진)
 * @since 2012.04.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("faAssetProcService")
public class FaAssetProcServiceImpl extends EgovAbstractServiceImpl implements FaAssetProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(FaAssetProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 30;

	/** FaAssetProcMapper */
	@Resource(name = "faAssetProcMapper")
	private FaAssetProcMapper faAssetProcMapper;

	/** FaAssetHistDAO */
	@Resource(name = "faAssetHistDAO")
	private FaAssetHistDAO faAssetHistDAO;

	/** FaAssetAprvDAO */
	@Resource(name = "faAssetAprvDAO")
	private FaAssetAprvDAO faAssetAprvDAO;

	/** FaAssetCrctDAO */
	@Resource(name = "faAssetCrctDAO")
	private FaAssetCrctDAO faAssetCrctDAO;

	@Override
	public void requestAprv(String assetNo, LoginVO user, String reasonCn) throws Exception {
		FaAssetVO vo = lock(assetNo);
		String aftStatCd = FaAssetFlow.RULE.next("requestAprv", vo.getStatCd());
		FaAssetValidator.check(vo);
		changeStatus(vo, "requestAprv", aftStatCd, user, reasonCn);
		registApproval(vo, user, reasonCn);
	}

	@Override
	public void approve(String assetNo, LoginVO user, String reasonCn) throws Exception {
		FaAssetVO vo = lock(assetNo);
		String aftStatCd = FaAssetFlow.RULE.next("approve", vo.getStatCd());
		if (user.getUserId().equals(vo.getProcUserId())) {
			throw new BizRuleException("본인이 승인요청한 건은 직접 승인할 수 없습니다.");
		}
		changeStatus(vo, "approve", aftStatCd, user, reasonCn);
		decide(assetNo, "02", user, reasonCn);
	}

	@Override
	public void reject(String assetNo, LoginVO user, String reasonCn) throws Exception {
		FaAssetVO vo = lock(assetNo);
		String aftStatCd = FaAssetFlow.RULE.next("reject", vo.getStatCd());
		requireReason(reasonCn, "반려");
		changeStatus(vo, "reject", aftStatCd, user, reasonCn);
		decide(assetNo, "03", user, reasonCn);
	}

	@Override
	public void post(String assetNo, LoginVO user, String reasonCn) throws Exception {
		FaAssetVO vo = lock(assetNo);
		String aftStatCd = FaAssetFlow.RULE.next("post", vo.getStatCd());
		checkMonthOpen(vo);
		changeStatus(vo, "post", aftStatCd, user, reasonCn);
	}

	@Override
	public void cancel(String assetNo, LoginVO user, String reasonCn) throws Exception {
		FaAssetVO vo = lock(assetNo);
		String aftStatCd = FaAssetFlow.RULE.next("cancel", vo.getStatCd());
		requireReason(reasonCn, "취소");
		changeStatus(vo, "cancel", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private FaAssetVO lock(String assetNo) throws Exception {
		FaAssetVO vo = faAssetProcMapper.selectForUpdate(assetNo);
		if (vo == null) {
			throw new BizRuleException("고정자산 정보가 없습니다. 번호: " + assetNo);
		}
		return vo;
	}

	private void changeStatus(FaAssetVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("assetNo", vo.getAssetNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (faAssetProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "고정자산", vo.getAssetNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(FaAssetVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		FaAssetHistVO row = new FaAssetHistVO();
		row.setAssetNo(vo.getAssetNo());
		row.setHistSeq(String.valueOf(faAssetProcMapper.selectNextHistSeq(vo.getAssetNo())));
		row.setAssetNm(vo.getAssetNm());
		row.setAcquireAmt(vo.getAcquireAmt());
		row.setChgTypeCd(FaAssetFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(FaAssetFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(FaAssetFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		faAssetHistDAO.insertFaAssetHist(row);
	}

	@Override
	public List<?> retrieveHistory(String assetNo) throws Exception {
		return faAssetProcMapper.selectHistory(assetNo);
	}

	private void registApproval(FaAssetVO vo, LoginVO user, String opinionCn) throws Exception {
		FaAssetAprvVO row = new FaAssetAprvVO();
		row.setAssetNo(vo.getAssetNo());
		row.setAprvSeq(String.valueOf(faAssetProcMapper.selectNextAprvSeq(vo.getAssetNo())));
		row.setAssetNm(vo.getAssetNm());
		row.setAcquireAmt(vo.getAcquireAmt());
		row.setAprvStepCd("01");
		row.setReqUserId(user.getUserId());
		row.setReqDt(DtUtil.today());
		row.setAprvStatCd("01");
		row.setAprvOpinionCn(opinionCn);
		row.setDeputyYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		faAssetAprvDAO.insertFaAssetAprv(row);
	}

	/** 대기 중인 결재를 승인(02)/반려(03)로 바꾼다. */
	private void decide(String assetNo, String aprvStatCd, LoginVO user, String opinionCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("assetNo", assetNo);
		param.put("aprvStatCd", aprvStatCd);
		param.put("userId", user.getUserId());
		param.put("userNm", user.getUserNm());
		param.put("aprvDt", DtUtil.now());
		param.put("opinionCn", opinionCn);
		if (faAssetProcMapper.updateApproval(param) == 0) {
			throw new BizRuleException("대기 중인 결재가 없습니다.");
		}
	}

	/** 마감된 월의 건은 확정할 수 없다. */
	private void checkMonthOpen(FaAssetVO vo) throws Exception {
		String ym = vo.getAcquireDt().substring(0, 6);
		if (faAssetProcMapper.selectClosedCnt(ym) > 0) {
			throw new BizRuleException(ym + " 월은 이미 마감되었습니다.");
		}
	}

	@Override
	public int closeMonth(String closeYm, LoginVO user) throws Exception {
		if (!DtUtil.isYm(closeYm)) {
			throw new BizRuleException("마감년월이 올바르지 않습니다. " + closeYm);
		}
		if (faAssetProcMapper.selectClosedCnt(closeYm) > 0) {
			throw new BizRuleException(closeYm + " 월은 이미 마감되었습니다.");
		}
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("closeYm", closeYm);
		param.put("befYm", DtUtil.addYm(closeYm, -1));
		param.put("userId", user.getUserId());
		param.put("closeDt", DtUtil.today());
		param.put("reopenCnt", faAssetProcMapper.selectReopenCnt(closeYm));
		faAssetProcMapper.deleteMonCls(closeYm);
		return faAssetProcMapper.insertMonCls(param);
	}

	@Override
	public void reopenMonth(String closeYm, LoginVO user) throws Exception {
		if (faAssetProcMapper.selectClosedCnt(DtUtil.addYm(closeYm, 1)) > 0) {
			throw new BizRuleException("다음 월이 마감되어 있어 " + closeYm + " 월을 풀 수 없습니다.");
		}
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("closeYm", closeYm);
		param.put("userId", user.getUserId());
		if (faAssetProcMapper.updateMonClsReopen(param) == 0) {
			throw new BizRuleException(closeYm + " 월은 마감되지 않았습니다.");
		}
	}

	@Override
	public void correct(String assetNo, String aftValue, String reasonCn, LoginVO user) throws Exception {
		requireReason(reasonCn, "정정");
		FaAssetVO vo = lock(assetNo);
		FaAssetCrctVO row = new FaAssetCrctVO();
		row.setAssetNo(assetNo);
		row.setCrctSeq(String.valueOf(faAssetProcMapper.selectNextCrctSeq(assetNo)));
		row.setAssetNm(vo.getAssetNm());
		row.setAcquireAmt(vo.getAcquireAmt());
		row.setCrctTypeCd("01");
		row.setCrctItemNm("취득금액");
		row.setBefCrctAmt(vo.getAcquireAmt());
		row.setAftCrctAmt(aftValue);
		row.setCrctReasonCn(reasonCn);
		row.setCrctUserId(user.getUserId());
		row.setCrctDt(DtUtil.today());
		row.setAprvYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());

		// 바꾼 값이 업무 규칙에 맞는지 확인한 뒤 반영
		vo.setAcquireAmt(aftValue);
		FaAssetValidator.check(vo);
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("assetNo", assetNo);
		param.put("aftValue", aftValue);
		param.put("userId", user.getUserId());
		faAssetProcMapper.updateCorrectValue(param);
		faAssetCrctDAO.insertFaAssetCrct(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return faAssetProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<FaAssetVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", FaAssetFlow.openStates());
		return faAssetProcMapper.selectOverdue(param);
	}

	@Override
	public List<FaAssetVO> retrieveForExport(String stdDt) throws Exception {
		return faAssetProcMapper.selectForExport(stdDt);
	}
}
