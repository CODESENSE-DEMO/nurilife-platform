package kr.co.nurilife.cpt.mb.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.mb.service.MbDeviceErrVO;
import kr.co.nurilife.cpt.mb.service.MbDeviceFlow;
import kr.co.nurilife.cpt.mb.service.MbDeviceHistVO;
import kr.co.nurilife.cpt.mb.service.MbDeviceNotiVO;
import kr.co.nurilife.cpt.mb.service.MbDeviceProcService;
import kr.co.nurilife.cpt.mb.service.MbDeviceTrgtVO;
import kr.co.nurilife.cpt.mb.service.MbDeviceVO;
import kr.co.nurilife.cpt.mb.service.MbDeviceValidator;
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
 * @Class Name : MbDeviceProcServiceImpl.java
 * @Description : 등록기기 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.09     이정민         최초생성
 * @ 2021.09.10     임재현         CSR-2021-0879 금감원 지적사항 반영
 * @ 2022.02.05     임재현         CSR-2022-0900 상품 개정 반영
 * @ 2023.01.22     황보람         CSR-2023-0168 개인정보 마스킹 적용
 * @ 2024.07.16     이정민         CSR-2024-0545 금감원 지적사항 반영
 *
 * @author 누리생명 고객포털 개발팀 (이정민)
 * @since 2018.03.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("mbDeviceProcService")
public class MbDeviceProcServiceImpl extends EgovAbstractServiceImpl implements MbDeviceProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(MbDeviceProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 10;

	/** 오류내용 저장 최대 길이 (2000바이트, 한글 기준) */
	private static final int MAX_ERR_LEN = 1000;

	/** MbDeviceProcMapper */
	@Resource(name = "mbDeviceProcMapper")
	private MbDeviceProcMapper mbDeviceProcMapper;

	/** MbDeviceHistMapper */
	@Resource(name = "mbDeviceHistMapper")
	private MbDeviceHistMapper mbDeviceHistMapper;

	/** MbDeviceNotiMapper */
	@Resource(name = "mbDeviceNotiMapper")
	private MbDeviceNotiMapper mbDeviceNotiMapper;

	/** MbDeviceErrMapper */
	@Resource(name = "mbDeviceErrMapper")
	private MbDeviceErrMapper mbDeviceErrMapper;

	@Override
	public void verify(String deviceNo, LoginVO user, String reasonCn) throws Exception {
		MbDeviceVO vo = lock(deviceNo);
		String aftStatCd = MbDeviceFlow.RULE.next("verify", vo.getStatCd());
		MbDeviceValidator.check(vo);
		changeStatus(vo, "verify", aftStatCd, user, reasonCn);
	}

	@Override
	public void receive(String deviceNo, LoginVO user, String reasonCn) throws Exception {
		MbDeviceVO vo = lock(deviceNo);
		String aftStatCd = MbDeviceFlow.RULE.next("receive", vo.getStatCd());
		changeStatus(vo, "receive", aftStatCd, user, reasonCn);
	}

	@Override
	public void supplement(String deviceNo, LoginVO user, String reasonCn) throws Exception {
		MbDeviceVO vo = lock(deviceNo);
		String aftStatCd = MbDeviceFlow.RULE.next("supplement", vo.getStatCd());
		requireReason(reasonCn, "보완요청");
		changeStatus(vo, "supplement", aftStatCd, user, reasonCn);
	}

	@Override
	public void complete(String deviceNo, LoginVO user, String reasonCn) throws Exception {
		MbDeviceVO vo = lock(deviceNo);
		String aftStatCd = MbDeviceFlow.RULE.next("complete", vo.getStatCd());
		changeStatus(vo, "complete", aftStatCd, user, reasonCn);
	}

	@Override
	public void withdraw(String deviceNo, LoginVO user, String reasonCn) throws Exception {
		MbDeviceVO vo = lock(deviceNo);
		String aftStatCd = MbDeviceFlow.RULE.next("withdraw", vo.getStatCd());
		requireReason(reasonCn, "신청취소");
		changeStatus(vo, "withdraw", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private MbDeviceVO lock(String deviceNo) throws Exception {
		MbDeviceVO vo = mbDeviceProcMapper.selectForUpdate(deviceNo);
		if (vo == null) {
			throw new BizRuleException("등록기기 정보가 없습니다. 번호: " + deviceNo);
		}
		return vo;
	}

	private void changeStatus(MbDeviceVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("deviceNo", vo.getDeviceNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (mbDeviceProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		registNotice(vo, action, aftStatCd, user);
		LOGGER.info("{} {} : {} -> {} by {}", "등록기기", vo.getDeviceNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(MbDeviceVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		MbDeviceHistVO row = new MbDeviceHistVO();
		row.setDeviceNo(vo.getDeviceNo());
		row.setHistSeq(String.valueOf(mbDeviceProcMapper.selectNextHistSeq(vo.getDeviceNo())));
		row.setDeviceNm(vo.getDeviceNm());
		row.setRegistDt(vo.getRegistDt());
		row.setChgTypeCd(MbDeviceFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(MbDeviceFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(MbDeviceFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		mbDeviceHistMapper.registMbDeviceHist(row);
	}

	@Override
	public List<?> retrieveHistory(String deviceNo) throws Exception {
		return mbDeviceProcMapper.selectHistory(deviceNo);
	}

	/** 직전 처리자에게 결과를 알린다. 본인이 처리한 건은 보내지 않는다. */
	private void registNotice(MbDeviceVO vo, String action, String aftStatCd, LoginVO user) throws Exception {
		if (ValidUtil.isEmpty(vo.getProcUserId()) || vo.getProcUserId().equals(user.getUserId())) {
			return;
		}
		MbDeviceNotiVO row = new MbDeviceNotiVO();
		row.setDeviceNo(vo.getDeviceNo());
		row.setNotiSeq(String.valueOf(mbDeviceProcMapper.selectNextNotiSeq(vo.getDeviceNo())));
		row.setDeviceNm(vo.getDeviceNm());
		row.setRegistDt(vo.getRegistDt());
		row.setNotiChannelCd("01");
		row.setNotiTypeCd(MbDeviceFlow.actionCode(action));
		row.setRecvUserId(vo.getProcUserId());
		row.setNotiTitleNm("[등록기기] " + MbDeviceFlow.actionName(action));
		row.setNotiCn(vo.getDeviceNo() + " 건이 " + MbDeviceFlow.RULE.stateName(aftStatCd) + " 상태로 바뀌었습니다.");
		row.setSendDt(DtUtil.now());
		row.setReadYn("N");
		row.setSendResultCd("01");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		mbDeviceNotiMapper.registMbDeviceNoti(row);
	}

	@Override
	public int extractTarget(String extrDt, LoginVO user) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("extrDt", extrDt);
		param.put("userId", user.getUserId());
		mbDeviceProcMapper.deleteOpenTrgt(extrDt);
		return mbDeviceProcMapper.insertTrgt(param);
	}

	@Override
	public List<MbDeviceTrgtVO> retrieveOpenTarget(String extrDt) throws Exception {
		return mbDeviceProcMapper.selectOpenTrgt(extrDt);
	}

	@Override
	public void recordTarget(MbDeviceTrgtVO target, String procResultCd, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("extrDt", target.getExtrDt());
		param.put("trgtSeq", target.getTrgtSeq());
		param.put("procYn", "01".equals(procResultCd) ? "Y" : "N");
		param.put("procDt", DtUtil.today());
		param.put("procResultCd", procResultCd);
		param.put("reasonCn", reasonCn);
		mbDeviceProcMapper.updateTrgtResult(param);
	}

	@Override
	public void recordError(String deviceNo, String errCd, String errCn, LoginVO user) throws Exception {
		registError(lock(deviceNo), errCd, errCn, user);
	}

	private void registError(MbDeviceVO vo, String errCd, String errCn, LoginVO user) throws Exception {
		MbDeviceErrVO row = new MbDeviceErrVO();
		row.setDeviceNo(vo.getDeviceNo());
		row.setErrSeq(String.valueOf(mbDeviceProcMapper.selectNextErrSeq(vo.getDeviceNo())));
		row.setDeviceNm(vo.getDeviceNm());
		row.setRegistDt(vo.getRegistDt());
		row.setErrCd(errCd);
		row.setErrStepCd(vo.getStatCd());
		row.setErrNm("등록기기 처리 오류");
		row.setErrCn(errCn != null && errCn.length() > MAX_ERR_LEN ? errCn.substring(0, MAX_ERR_LEN) : errCn);
		row.setErrDt(DtUtil.now());
		row.setRetryCnt("0");
		row.setResolveYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		mbDeviceErrMapper.registMbDeviceErr(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return mbDeviceProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<MbDeviceVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", MbDeviceFlow.openStates());
		return mbDeviceProcMapper.selectOverdue(param);
	}

	@Override
	public List<MbDeviceVO> retrieveForExport(String stdDt) throws Exception {
		return mbDeviceProcMapper.selectForExport(stdDt);
	}
}
