package kr.co.nurilife.sfa.ed.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ed.service.EdLicenseFlow;
import kr.co.nurilife.sfa.ed.service.EdLicenseHistVO;
import kr.co.nurilife.sfa.ed.service.EdLicenseNotiVO;
import kr.co.nurilife.sfa.ed.service.EdLicenseProcService;
import kr.co.nurilife.sfa.ed.service.EdLicenseTrgtVO;
import kr.co.nurilife.sfa.ed.service.EdLicenseVO;
import kr.co.nurilife.sfa.ed.service.EdLicenseValidator;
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
 * @Class Name : EdLicenseProcServiceImpl.java
 * @Description : 판매자격 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.25     권혁진         최초생성
 * @ 2019.09.28     황보람         CSR-2019-0708 차세대 전환 대응
 * @ 2023.03.01     김성훈         CSR-2023-0289 화면 항목 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (권혁진)
 * @since 2015.07.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("edLicenseProcService")
public class EdLicenseProcServiceImpl extends EgovAbstractServiceImpl implements EdLicenseProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(EdLicenseProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 14;

	/** EdLicenseProcMapper */
	@Resource(name = "edLicenseProcMapper")
	private EdLicenseProcMapper edLicenseProcMapper;

	/** EdLicenseHistMapper */
	@Resource(name = "edLicenseHistMapper")
	private EdLicenseHistMapper edLicenseHistMapper;

	/** EdLicenseNotiMapper */
	@Resource(name = "edLicenseNotiMapper")
	private EdLicenseNotiMapper edLicenseNotiMapper;

	@Override
	public void assign(String licenseNo, LoginVO user, String reasonCn) throws Exception {
		EdLicenseVO vo = lock(licenseNo);
		String aftStatCd = EdLicenseFlow.RULE.next("assign", vo.getStatCd());
		EdLicenseValidator.check(vo);
		changeStatus(vo, "assign", aftStatCd, user, reasonCn);
	}

	@Override
	public void start(String licenseNo, LoginVO user, String reasonCn) throws Exception {
		EdLicenseVO vo = lock(licenseNo);
		String aftStatCd = EdLicenseFlow.RULE.next("start", vo.getStatCd());
		changeStatus(vo, "start", aftStatCd, user, reasonCn);
	}

	@Override
	public void hold(String licenseNo, LoginVO user, String reasonCn) throws Exception {
		EdLicenseVO vo = lock(licenseNo);
		String aftStatCd = EdLicenseFlow.RULE.next("hold", vo.getStatCd());
		requireReason(reasonCn, "보류");
		changeStatus(vo, "hold", aftStatCd, user, reasonCn);
	}

	@Override
	public void complete(String licenseNo, LoginVO user, String reasonCn) throws Exception {
		EdLicenseVO vo = lock(licenseNo);
		String aftStatCd = EdLicenseFlow.RULE.next("complete", vo.getStatCd());
		changeStatus(vo, "complete", aftStatCd, user, reasonCn);
	}

	@Override
	public void close(String licenseNo, LoginVO user, String reasonCn) throws Exception {
		EdLicenseVO vo = lock(licenseNo);
		String aftStatCd = EdLicenseFlow.RULE.next("close", vo.getStatCd());
		changeStatus(vo, "close", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private EdLicenseVO lock(String licenseNo) throws Exception {
		EdLicenseVO vo = edLicenseProcMapper.selectForUpdate(licenseNo);
		if (vo == null) {
			throw new BizRuleException("판매자격 정보가 없습니다. 번호: " + licenseNo);
		}
		return vo;
	}

	private void changeStatus(EdLicenseVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("licenseNo", vo.getLicenseNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (edLicenseProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		registNotice(vo, action, aftStatCd, user);
		LOGGER.info("{} {} : {} -> {} by {}", "판매자격", vo.getLicenseNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(EdLicenseVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		EdLicenseHistVO row = new EdLicenseHistVO();
		row.setLicenseNo(vo.getLicenseNo());
		row.setHistSeq(String.valueOf(edLicenseProcMapper.selectNextHistSeq(vo.getLicenseNo())));
		row.setAgentNm(vo.getAgentNm());
		row.setAcquireDt(vo.getAcquireDt());
		row.setChgTypeCd(EdLicenseFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(EdLicenseFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(EdLicenseFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		edLicenseHistMapper.registEdLicenseHist(row);
	}

	@Override
	public List<?> retrieveHistory(String licenseNo) throws Exception {
		return edLicenseProcMapper.selectHistory(licenseNo);
	}

	/** 직전 처리자에게 결과를 알린다. 본인이 처리한 건은 보내지 않는다. */
	private void registNotice(EdLicenseVO vo, String action, String aftStatCd, LoginVO user) throws Exception {
		if (ValidUtil.isEmpty(vo.getProcUserId()) || vo.getProcUserId().equals(user.getUserId())) {
			return;
		}
		EdLicenseNotiVO row = new EdLicenseNotiVO();
		row.setLicenseNo(vo.getLicenseNo());
		row.setNotiSeq(String.valueOf(edLicenseProcMapper.selectNextNotiSeq(vo.getLicenseNo())));
		row.setAgentNm(vo.getAgentNm());
		row.setAcquireDt(vo.getAcquireDt());
		row.setNotiChannelCd("01");
		row.setNotiTypeCd(EdLicenseFlow.actionCode(action));
		row.setRecvUserId(vo.getProcUserId());
		row.setNotiTitleNm("[판매자격] " + EdLicenseFlow.actionName(action));
		row.setNotiCn(vo.getLicenseNo() + " 건이 " + EdLicenseFlow.RULE.stateName(aftStatCd) + " 상태로 바뀌었습니다.");
		row.setSendDt(DtUtil.now());
		row.setReadYn("N");
		row.setSendResultCd("01");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		edLicenseNotiMapper.registEdLicenseNoti(row);
	}

	@Override
	public int extractTarget(String extrDt, LoginVO user) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("extrDt", extrDt);
		param.put("userId", user.getUserId());
		edLicenseProcMapper.deleteOpenTrgt(extrDt);
		return edLicenseProcMapper.insertTrgt(param);
	}

	@Override
	public List<EdLicenseTrgtVO> retrieveOpenTarget(String extrDt) throws Exception {
		return edLicenseProcMapper.selectOpenTrgt(extrDt);
	}

	@Override
	public void recordTarget(EdLicenseTrgtVO target, String procResultCd, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("extrDt", target.getExtrDt());
		param.put("trgtSeq", target.getTrgtSeq());
		param.put("procYn", "01".equals(procResultCd) ? "Y" : "N");
		param.put("procDt", DtUtil.today());
		param.put("procResultCd", procResultCd);
		param.put("reasonCn", reasonCn);
		edLicenseProcMapper.updateTrgtResult(param);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return edLicenseProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<EdLicenseVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", EdLicenseFlow.openStates());
		return edLicenseProcMapper.selectOverdue(param);
	}

	@Override
	public List<EdLicenseVO> retrieveForExport(String stdDt) throws Exception {
		return edLicenseProcMapper.selectForExport(stdDt);
	}
}
