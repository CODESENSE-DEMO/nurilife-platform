package kr.co.nurilife.dws.kp.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.dws.kp.service.KpKpiAprvVO;
import kr.co.nurilife.dws.kp.service.KpKpiCrctVO;
import kr.co.nurilife.dws.kp.service.KpKpiFlow;
import kr.co.nurilife.dws.kp.service.KpKpiHistVO;
import kr.co.nurilife.dws.kp.service.KpKpiProcService;
import kr.co.nurilife.dws.kp.service.KpKpiVO;
import kr.co.nurilife.dws.kp.service.KpKpiValidator;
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
 * @Class Name : KpKpiProcServiceImpl.java
 * @Description : 핵심지표 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.06     정수진         최초생성
 * @ 2018.05.27     윤태식         CSR-2018-0727 페이징 오류 수정
 * @ 2018.11.13     윤태식         CSR-2018-0295 운영 오류 수정
 * @ 2019.12.10     서준호         CSR-2019-0368 성능 개선(인덱스 힌트 추가)
 * @ 2021.03.12     권혁진         CSR-2021-0627 불필요 로그 정리
 *
 * @author 누리생명 정보계시스템 개발팀 (정수진)
 * @since 2017.01.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("kpKpiProcService")
public class KpKpiProcServiceImpl extends EgovAbstractServiceImpl implements KpKpiProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(KpKpiProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 2;

	/** KpKpiProcMapper */
	@Resource(name = "kpKpiProcMapper")
	private KpKpiProcMapper kpKpiProcMapper;

	/** KpKpiHistMapper */
	@Resource(name = "kpKpiHistMapper")
	private KpKpiHistMapper kpKpiHistMapper;

	/** KpKpiAprvMapper */
	@Resource(name = "kpKpiAprvMapper")
	private KpKpiAprvMapper kpKpiAprvMapper;

	/** KpKpiCrctMapper */
	@Resource(name = "kpKpiCrctMapper")
	private KpKpiCrctMapper kpKpiCrctMapper;

	@Override
	public void extract(String kpiNo, LoginVO user, String reasonCn) throws Exception {
		KpKpiVO vo = lock(kpiNo);
		String aftStatCd = KpKpiFlow.RULE.next("extract", vo.getStatCd());
		KpKpiValidator.check(vo);
		changeStatus(vo, "extract", aftStatCd, user, reasonCn);
	}

	@Override
	public void cleanse(String kpiNo, LoginVO user, String reasonCn) throws Exception {
		KpKpiVO vo = lock(kpiNo);
		String aftStatCd = KpKpiFlow.RULE.next("cleanse", vo.getStatCd());
		changeStatus(vo, "cleanse", aftStatCd, user, reasonCn);
	}

	@Override
	public void load(String kpiNo, LoginVO user, String reasonCn) throws Exception {
		KpKpiVO vo = lock(kpiNo);
		String aftStatCd = KpKpiFlow.RULE.next("load", vo.getStatCd());
		changeStatus(vo, "load", aftStatCd, user, reasonCn);
	}

	@Override
	public void verify(String kpiNo, LoginVO user, String reasonCn) throws Exception {
		KpKpiVO vo = lock(kpiNo);
		String aftStatCd = KpKpiFlow.RULE.next("verify", vo.getStatCd());
		checkMonthOpen(vo);
		if (kpKpiProcMapper.selectPendingAprvCnt(kpiNo) > 0) {
			throw new BizRuleException("결재가 끝나지 않은 건입니다.");
		}
		changeStatus(vo, "verify", aftStatCd, user, reasonCn);
	}

	@Override
	public void fail(String kpiNo, LoginVO user, String reasonCn) throws Exception {
		KpKpiVO vo = lock(kpiNo);
		String aftStatCd = KpKpiFlow.RULE.next("fail", vo.getStatCd());
		requireReason(reasonCn, "오류처리");
		changeStatus(vo, "fail", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private KpKpiVO lock(String kpiNo) throws Exception {
		KpKpiVO vo = kpKpiProcMapper.selectForUpdate(kpiNo);
		if (vo == null) {
			throw new BizRuleException("핵심지표 정보가 없습니다. 번호: " + kpiNo);
		}
		return vo;
	}

	private void changeStatus(KpKpiVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("kpiNo", vo.getKpiNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (kpKpiProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "핵심지표", vo.getKpiNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(KpKpiVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		KpKpiHistVO row = new KpKpiHistVO();
		row.setKpiNo(vo.getKpiNo());
		row.setHistSeq(String.valueOf(kpKpiProcMapper.selectNextHistSeq(vo.getKpiNo())));
		row.setKpiNm(vo.getKpiNm());
		row.setBaseDt(vo.getBaseDt());
		row.setChgTypeCd(KpKpiFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(KpKpiFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(KpKpiFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		kpKpiHistMapper.registKpKpiHist(row);
	}

	@Override
	public List<?> retrieveHistory(String kpiNo) throws Exception {
		return kpKpiProcMapper.selectHistory(kpiNo);
	}

	private void registApproval(KpKpiVO vo, LoginVO user, String opinionCn) throws Exception {
		KpKpiAprvVO row = new KpKpiAprvVO();
		row.setKpiNo(vo.getKpiNo());
		row.setAprvSeq(String.valueOf(kpKpiProcMapper.selectNextAprvSeq(vo.getKpiNo())));
		row.setKpiNm(vo.getKpiNm());
		row.setBaseDt(vo.getBaseDt());
		row.setAprvStepCd("01");
		row.setReqUserId(user.getUserId());
		row.setReqDt(DtUtil.today());
		row.setAprvStatCd("01");
		row.setAprvOpinionCn(opinionCn);
		row.setDeputyYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		kpKpiAprvMapper.registKpKpiAprv(row);
	}

	/** 대기 중인 결재를 승인(02)/반려(03)로 바꾼다. */
	private void decide(String kpiNo, String aprvStatCd, LoginVO user, String opinionCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("kpiNo", kpiNo);
		param.put("aprvStatCd", aprvStatCd);
		param.put("userId", user.getUserId());
		param.put("userNm", user.getUserNm());
		param.put("aprvDt", DtUtil.now());
		param.put("opinionCn", opinionCn);
		if (kpKpiProcMapper.updateApproval(param) == 0) {
			throw new BizRuleException("대기 중인 결재가 없습니다.");
		}
	}

	@Override
	public void requestApproval(String kpiNo, LoginVO user, String opinionCn) throws Exception {
		KpKpiVO vo = lock(kpiNo);
		if (kpKpiProcMapper.selectPendingAprvCnt(kpiNo) > 0) {
			throw new BizRuleException("이미 결재 진행 중입니다.");
		}
		registApproval(vo, user, opinionCn);
	}

	@Override
	public void decideApproval(String kpiNo, boolean approved, LoginVO user, String opinionCn) throws Exception {
		lock(kpiNo);
		if (user.getUserId().equals(kpKpiProcMapper.selectAprvRequester(kpiNo))) {
			throw new BizRuleException("본인이 올린 결재는 직접 처리할 수 없습니다.");
		}
		if (!approved) {
			requireReason(opinionCn, "반려");
		}
		decide(kpiNo, approved ? "02" : "03", user, opinionCn);
	}

	/** 마감된 월의 건은 확정할 수 없다. */
	private void checkMonthOpen(KpKpiVO vo) throws Exception {
		String ym = vo.getBaseDt().substring(0, 6);
		if (kpKpiProcMapper.selectClosedCnt(ym) > 0) {
			throw new BizRuleException(ym + " 월은 이미 마감되었습니다.");
		}
	}

	@Override
	public int closeMonth(String closeYm, LoginVO user) throws Exception {
		if (!DtUtil.isYm(closeYm)) {
			throw new BizRuleException("마감년월이 올바르지 않습니다. " + closeYm);
		}
		if (kpKpiProcMapper.selectClosedCnt(closeYm) > 0) {
			throw new BizRuleException(closeYm + " 월은 이미 마감되었습니다.");
		}
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("closeYm", closeYm);
		param.put("befYm", DtUtil.addYm(closeYm, -1));
		param.put("userId", user.getUserId());
		param.put("closeDt", DtUtil.today());
		param.put("reopenCnt", kpKpiProcMapper.selectReopenCnt(closeYm));
		kpKpiProcMapper.deleteMonCls(closeYm);
		return kpKpiProcMapper.insertMonCls(param);
	}

	@Override
	public void reopenMonth(String closeYm, LoginVO user) throws Exception {
		if (kpKpiProcMapper.selectClosedCnt(DtUtil.addYm(closeYm, 1)) > 0) {
			throw new BizRuleException("다음 월이 마감되어 있어 " + closeYm + " 월을 풀 수 없습니다.");
		}
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("closeYm", closeYm);
		param.put("userId", user.getUserId());
		if (kpKpiProcMapper.updateMonClsReopen(param) == 0) {
			throw new BizRuleException(closeYm + " 월은 마감되지 않았습니다.");
		}
	}

	@Override
	public void correct(String kpiNo, String aftValue, String reasonCn, LoginVO user) throws Exception {
		requireReason(reasonCn, "정정");
		KpKpiVO vo = lock(kpiNo);
		KpKpiCrctVO row = new KpKpiCrctVO();
		row.setKpiNo(kpiNo);
		row.setCrctSeq(String.valueOf(kpKpiProcMapper.selectNextCrctSeq(kpiNo)));
		row.setKpiNm(vo.getKpiNm());
		row.setBaseDt(vo.getBaseDt());
		row.setCrctTypeCd("01");
		row.setCrctItemNm("지표명");
		row.setBefCrctCn(vo.getKpiNm());
		row.setAftCrctCn(aftValue);
		row.setCrctReasonCn(reasonCn);
		row.setCrctUserId(user.getUserId());
		row.setCrctDt(DtUtil.today());
		row.setAprvYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());

		// 바꾼 값이 업무 규칙에 맞는지 확인한 뒤 반영
		vo.setKpiNm(aftValue);
		KpKpiValidator.check(vo);
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("kpiNo", kpiNo);
		param.put("aftValue", aftValue);
		param.put("userId", user.getUserId());
		kpKpiProcMapper.updateCorrectValue(param);
		kpKpiCrctMapper.registKpKpiCrct(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return kpKpiProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<KpKpiVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", KpKpiFlow.openStates());
		return kpKpiProcMapper.selectOverdue(param);
	}

	@Override
	public List<KpKpiVO> retrieveForExport(String stdDt) throws Exception {
		return kpKpiProcMapper.selectForExport(stdDt);
	}
}
