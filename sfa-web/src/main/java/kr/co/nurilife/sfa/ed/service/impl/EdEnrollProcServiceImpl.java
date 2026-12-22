package kr.co.nurilife.sfa.ed.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ed.service.EdEnrollErrVO;
import kr.co.nurilife.sfa.ed.service.EdEnrollFlow;
import kr.co.nurilife.sfa.ed.service.EdEnrollHistVO;
import kr.co.nurilife.sfa.ed.service.EdEnrollNotiVO;
import kr.co.nurilife.sfa.ed.service.EdEnrollProcService;
import kr.co.nurilife.sfa.ed.service.EdEnrollVO;
import kr.co.nurilife.sfa.ed.service.EdEnrollValidator;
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
 * @Class Name : EdEnrollProcServiceImpl.java
 * @Description : 수강신청 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.04     강민호         최초생성
 * @ 2020.09.20     권혁진         CSR-2020-0131 정렬순서 변경
 * @ 2024.09.01     장혜린         CSR-2024-0857 차세대 전환 대응
 *
 * @author 누리생명 영업지원시스템 개발팀 (강민호)
 * @since 2015.07.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("edEnrollProcService")
public class EdEnrollProcServiceImpl extends EgovAbstractServiceImpl implements EdEnrollProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(EdEnrollProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 14;

	/** 오류내용 저장 최대 길이 (2000바이트, 한글 기준) */
	private static final int MAX_ERR_LEN = 1000;

	/** EdEnrollProcMapper */
	@Resource(name = "edEnrollProcMapper")
	private EdEnrollProcMapper edEnrollProcMapper;

	/** EdEnrollHistMapper */
	@Resource(name = "edEnrollHistMapper")
	private EdEnrollHistMapper edEnrollHistMapper;

	/** EdEnrollErrMapper */
	@Resource(name = "edEnrollErrMapper")
	private EdEnrollErrMapper edEnrollErrMapper;

	/** EdEnrollNotiMapper */
	@Resource(name = "edEnrollNotiMapper")
	private EdEnrollNotiMapper edEnrollNotiMapper;

	@Override
	public void assign(String enrollNo, LoginVO user, String reasonCn) throws Exception {
		EdEnrollVO vo = lock(enrollNo);
		String aftStatCd = EdEnrollFlow.RULE.next("assign", vo.getStatCd());
		EdEnrollValidator.check(vo);
		changeStatus(vo, "assign", aftStatCd, user, reasonCn);
	}

	@Override
	public void start(String enrollNo, LoginVO user, String reasonCn) throws Exception {
		EdEnrollVO vo = lock(enrollNo);
		String aftStatCd = EdEnrollFlow.RULE.next("start", vo.getStatCd());
		changeStatus(vo, "start", aftStatCd, user, reasonCn);
	}

	@Override
	public void hold(String enrollNo, LoginVO user, String reasonCn) throws Exception {
		EdEnrollVO vo = lock(enrollNo);
		String aftStatCd = EdEnrollFlow.RULE.next("hold", vo.getStatCd());
		requireReason(reasonCn, "보류");
		changeStatus(vo, "hold", aftStatCd, user, reasonCn);
	}

	@Override
	public void complete(String enrollNo, LoginVO user, String reasonCn) throws Exception {
		EdEnrollVO vo = lock(enrollNo);
		String aftStatCd = EdEnrollFlow.RULE.next("complete", vo.getStatCd());
		changeStatus(vo, "complete", aftStatCd, user, reasonCn);
	}

	@Override
	public void close(String enrollNo, LoginVO user, String reasonCn) throws Exception {
		EdEnrollVO vo = lock(enrollNo);
		String aftStatCd = EdEnrollFlow.RULE.next("close", vo.getStatCd());
		changeStatus(vo, "close", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private EdEnrollVO lock(String enrollNo) throws Exception {
		EdEnrollVO vo = edEnrollProcMapper.selectForUpdate(enrollNo);
		if (vo == null) {
			throw new BizRuleException("수강신청 정보가 없습니다. 번호: " + enrollNo);
		}
		return vo;
	}

	private void changeStatus(EdEnrollVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("enrollNo", vo.getEnrollNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (edEnrollProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		registNotice(vo, action, aftStatCd, user);
		LOGGER.info("{} {} : {} -> {} by {}", "수강신청", vo.getEnrollNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(EdEnrollVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		EdEnrollHistVO row = new EdEnrollHistVO();
		row.setEnrollNo(vo.getEnrollNo());
		row.setHistSeq(String.valueOf(edEnrollProcMapper.selectNextHistSeq(vo.getEnrollNo())));
		row.setAgentNm(vo.getAgentNm());
		row.setApplyDt(vo.getApplyDt());
		row.setChgTypeCd(EdEnrollFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(EdEnrollFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(EdEnrollFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		edEnrollHistMapper.registEdEnrollHist(row);
	}

	@Override
	public List<?> retrieveHistory(String enrollNo) throws Exception {
		return edEnrollProcMapper.selectHistory(enrollNo);
	}

	/** 직전 처리자에게 결과를 알린다. 본인이 처리한 건은 보내지 않는다. */
	private void registNotice(EdEnrollVO vo, String action, String aftStatCd, LoginVO user) throws Exception {
		if (ValidUtil.isEmpty(vo.getProcUserId()) || vo.getProcUserId().equals(user.getUserId())) {
			return;
		}
		EdEnrollNotiVO row = new EdEnrollNotiVO();
		row.setEnrollNo(vo.getEnrollNo());
		row.setNotiSeq(String.valueOf(edEnrollProcMapper.selectNextNotiSeq(vo.getEnrollNo())));
		row.setAgentNm(vo.getAgentNm());
		row.setApplyDt(vo.getApplyDt());
		row.setNotiChannelCd("01");
		row.setNotiTypeCd(EdEnrollFlow.actionCode(action));
		row.setRecvUserId(vo.getProcUserId());
		row.setNotiTitleNm("[수강신청] " + EdEnrollFlow.actionName(action));
		row.setNotiCn(vo.getEnrollNo() + " 건이 " + EdEnrollFlow.RULE.stateName(aftStatCd) + " 상태로 바뀌었습니다.");
		row.setSendDt(DtUtil.now());
		row.setReadYn("N");
		row.setSendResultCd("01");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		edEnrollNotiMapper.registEdEnrollNoti(row);
	}

	@Override
	public void recordError(String enrollNo, String errCd, String errCn, LoginVO user) throws Exception {
		registError(lock(enrollNo), errCd, errCn, user);
	}

	private void registError(EdEnrollVO vo, String errCd, String errCn, LoginVO user) throws Exception {
		EdEnrollErrVO row = new EdEnrollErrVO();
		row.setEnrollNo(vo.getEnrollNo());
		row.setErrSeq(String.valueOf(edEnrollProcMapper.selectNextErrSeq(vo.getEnrollNo())));
		row.setAgentNm(vo.getAgentNm());
		row.setApplyDt(vo.getApplyDt());
		row.setErrCd(errCd);
		row.setErrStepCd(vo.getStatCd());
		row.setErrNm("수강신청 처리 오류");
		row.setErrCn(errCn != null && errCn.length() > MAX_ERR_LEN ? errCn.substring(0, MAX_ERR_LEN) : errCn);
		row.setErrDt(DtUtil.now());
		row.setRetryCnt("0");
		row.setResolveYn("N");
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		edEnrollErrMapper.registEdEnrollErr(row);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return edEnrollProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<EdEnrollVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", EdEnrollFlow.openStates());
		return edEnrollProcMapper.selectOverdue(param);
	}

	@Override
	public List<EdEnrollVO> retrieveForExport(String stdDt) throws Exception {
		return edEnrollProcMapper.selectForExport(stdDt);
	}
}
