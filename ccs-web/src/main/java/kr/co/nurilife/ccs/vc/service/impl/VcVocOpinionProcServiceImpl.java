package kr.co.nurilife.ccs.vc.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.vc.service.VcVocOpinionFlow;
import kr.co.nurilife.ccs.vc.service.VcVocOpinionHistVO;
import kr.co.nurilife.ccs.vc.service.VcVocOpinionNotiVO;
import kr.co.nurilife.ccs.vc.service.VcVocOpinionProcService;
import kr.co.nurilife.ccs.vc.service.VcVocOpinionVO;
import kr.co.nurilife.ccs.vc.service.VcVocOpinionValidator;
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
 * @Class Name : VcVocOpinionProcServiceImpl.java
 * @Description : 고객의소리 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.01     황보람         최초생성
 * @ 2015.09.13     권혁진         CSR-2015-0324 상품 개정 반영
 * @ 2019.04.24     윤태식         CSR-2019-0082 조회조건 추가
 * @ 2020.03.07     조은비         CSR-2020-0790 금감원 지적사항 반영
 * @ 2022.09.13     윤태식         CSR-2022-0307 권한 체크 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (황보람)
 * @since 2013.09.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("vcVocOpinionProcService")
public class VcVocOpinionProcServiceImpl extends EgovAbstractServiceImpl implements VcVocOpinionProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(VcVocOpinionProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 7;

	/** VcVocOpinionProcMapper */
	@Resource(name = "vcVocOpinionProcMapper")
	private VcVocOpinionProcMapper vcVocOpinionProcMapper;

	/** VcVocOpinionHistDAO */
	@Resource(name = "vcVocOpinionHistDAO")
	private VcVocOpinionHistDAO vcVocOpinionHistDAO;

	/** VcVocOpinionNotiDAO */
	@Resource(name = "vcVocOpinionNotiDAO")
	private VcVocOpinionNotiDAO vcVocOpinionNotiDAO;

	@Override
	public void allocate(String vocNo, LoginVO user, String reasonCn) throws Exception {
		VcVocOpinionVO vo = lock(vocNo);
		String aftStatCd = VcVocOpinionFlow.RULE.next("allocate", vo.getStatCd());
		VcVocOpinionValidator.check(vo);
		changeStatus(vo, "allocate", aftStatCd, user, reasonCn);
	}

	@Override
	public void begin(String vocNo, LoginVO user, String reasonCn) throws Exception {
		VcVocOpinionVO vo = lock(vocNo);
		String aftStatCd = VcVocOpinionFlow.RULE.next("begin", vo.getStatCd());
		changeStatus(vo, "begin", aftStatCd, user, reasonCn);
	}

	@Override
	public void transfer(String vocNo, LoginVO user, String reasonCn) throws Exception {
		VcVocOpinionVO vo = lock(vocNo);
		String aftStatCd = VcVocOpinionFlow.RULE.next("transfer", vo.getStatCd());
		requireReason(reasonCn, "이관");
		changeStatus(vo, "transfer", aftStatCd, user, reasonCn);
	}

	@Override
	public void finish(String vocNo, LoginVO user, String reasonCn) throws Exception {
		VcVocOpinionVO vo = lock(vocNo);
		String aftStatCd = VcVocOpinionFlow.RULE.next("finish", vo.getStatCd());
		changeStatus(vo, "finish", aftStatCd, user, reasonCn);
	}

	@Override
	public void terminate(String vocNo, LoginVO user, String reasonCn) throws Exception {
		VcVocOpinionVO vo = lock(vocNo);
		String aftStatCd = VcVocOpinionFlow.RULE.next("terminate", vo.getStatCd());
		changeStatus(vo, "terminate", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private VcVocOpinionVO lock(String vocNo) throws Exception {
		VcVocOpinionVO vo = vcVocOpinionProcMapper.selectForUpdate(vocNo);
		if (vo == null) {
			throw new BizRuleException("고객의소리 정보가 없습니다. 번호: " + vocNo);
		}
		return vo;
	}

	private void changeStatus(VcVocOpinionVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("vocNo", vo.getVocNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (vcVocOpinionProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		registNotice(vo, action, aftStatCd, user);
		LOGGER.info("{} {} : {} -> {} by {}", "고객의소리", vo.getVocNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(VcVocOpinionVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		VcVocOpinionHistVO row = new VcVocOpinionHistVO();
		row.setVocNo(vo.getVocNo());
		row.setHistSeq(String.valueOf(vcVocOpinionProcMapper.selectNextHistSeq(vo.getVocNo())));
		row.setCustNm(vo.getCustNm());
		row.setReceiveDt(vo.getReceiveDt());
		row.setChgTypeCd(VcVocOpinionFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(VcVocOpinionFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(VcVocOpinionFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		vcVocOpinionHistDAO.insertVcVocOpinionHist(row);
	}

	@Override
	public List<?> retrieveHistory(String vocNo) throws Exception {
		return vcVocOpinionProcMapper.selectHistory(vocNo);
	}

	/** 직전 처리자에게 결과를 알린다. 본인이 처리한 건은 보내지 않는다. */
	private void registNotice(VcVocOpinionVO vo, String action, String aftStatCd, LoginVO user) throws Exception {
		if (ValidUtil.isEmpty(vo.getProcUserId()) || vo.getProcUserId().equals(user.getUserId())) {
			return;
		}
		VcVocOpinionNotiVO row = new VcVocOpinionNotiVO();
		row.setVocNo(vo.getVocNo());
		row.setNotiSeq(String.valueOf(vcVocOpinionProcMapper.selectNextNotiSeq(vo.getVocNo())));
		row.setCustNm(vo.getCustNm());
		row.setReceiveDt(vo.getReceiveDt());
		row.setNotiChannelCd("01");
		row.setNotiTypeCd(VcVocOpinionFlow.actionCode(action));
		row.setRecvUserId(vo.getProcUserId());
		row.setNotiTitleNm("[고객의소리] " + VcVocOpinionFlow.actionName(action));
		row.setNotiCn(vo.getVocNo() + " 건이 " + VcVocOpinionFlow.RULE.stateName(aftStatCd) + " 상태로 바뀌었습니다.");
		row.setSendDt(DtUtil.now());
		row.setReadYn("N");
		row.setSendResultCd("01");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		vcVocOpinionNotiDAO.insertVcVocOpinionNoti(row);
	}

	@Override
	public int summarizeDaily(String stdDt, String jobRunNo) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("stdDt", stdDt);
		param.put("befDt", DtUtil.addDays(stdDt, -1));
		param.put("monthStartDt", stdDt.substring(0, 6) + "01");
		param.put("jobRunNo", jobRunNo);
		vcVocOpinionProcMapper.deleteDaySum(stdDt);
		return vcVocOpinionProcMapper.insertDaySum(param);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return vcVocOpinionProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<VcVocOpinionVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", VcVocOpinionFlow.openStates());
		return vcVocOpinionProcMapper.selectOverdue(param);
	}

	@Override
	public List<VcVocOpinionVO> retrieveForExport(String stdDt) throws Exception {
		return vcVocOpinionProcMapper.selectForExport(stdDt);
	}
}
