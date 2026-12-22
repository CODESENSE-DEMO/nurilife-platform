package kr.co.nurilife.sfa.ed.service.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ed.service.EdCourseFlow;
import kr.co.nurilife.sfa.ed.service.EdCourseHistVO;
import kr.co.nurilife.sfa.ed.service.EdCourseProcService;
import kr.co.nurilife.sfa.ed.service.EdCourseTrgtVO;
import kr.co.nurilife.sfa.ed.service.EdCourseVO;
import kr.co.nurilife.sfa.ed.service.EdCourseValidator;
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
 * @Class Name : EdCourseProcServiceImpl.java
 * @Description : 교육과정 처리(상태전이/집계/대사) Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.05     임재현         최초생성
 * @ 2020.02.21     윤태식         CSR-2020-0385 상품 개정 반영
 * @ 2022.05.19     최동욱         CSR-2022-0076 검색조건 기본값 변경
 * @ 2022.07.19     임재현         CSR-2022-0606 차세대 전환 대응
 * @ 2024.05.28     박지영         CSR-2024-0329 차세대 전환 대응
 *
 * @author 누리생명 영업지원시스템 개발팀 (임재현)
 * @since 2015.07.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("edCourseProcService")
public class EdCourseProcServiceImpl extends EgovAbstractServiceImpl implements EdCourseProcService {

	private static final Logger LOGGER = LoggerFactory.getLogger(EdCourseProcServiceImpl.class);

	/** 처리기한 일수 */
	private static final int OVERDUE_DAYS = 14;

	/** 증빙 첨부가 필요한 기준금액 */
	private static final BigDecimal ATCH_REQUIRED_AMT = new BigDecimal("3000000");

	/** EdCourseProcMapper */
	@Resource(name = "edCourseProcMapper")
	private EdCourseProcMapper edCourseProcMapper;

	/** EdCourseHistMapper */
	@Resource(name = "edCourseHistMapper")
	private EdCourseHistMapper edCourseHistMapper;

	@Override
	public void assign(String courseNo, LoginVO user, String reasonCn) throws Exception {
		EdCourseVO vo = lock(courseNo);
		String aftStatCd = EdCourseFlow.RULE.next("assign", vo.getStatCd());
		EdCourseValidator.check(vo);
		changeStatus(vo, "assign", aftStatCd, user, reasonCn);
	}

	@Override
	public void start(String courseNo, LoginVO user, String reasonCn) throws Exception {
		EdCourseVO vo = lock(courseNo);
		String aftStatCd = EdCourseFlow.RULE.next("start", vo.getStatCd());
		changeStatus(vo, "start", aftStatCd, user, reasonCn);
	}

	@Override
	public void hold(String courseNo, LoginVO user, String reasonCn) throws Exception {
		EdCourseVO vo = lock(courseNo);
		String aftStatCd = EdCourseFlow.RULE.next("hold", vo.getStatCd());
		requireReason(reasonCn, "보류");
		changeStatus(vo, "hold", aftStatCd, user, reasonCn);
	}

	@Override
	public void complete(String courseNo, LoginVO user, String reasonCn) throws Exception {
		EdCourseVO vo = lock(courseNo);
		String aftStatCd = EdCourseFlow.RULE.next("complete", vo.getStatCd());
		checkDetailSum(vo);
		checkAttachment(vo);
		changeStatus(vo, "complete", aftStatCd, user, reasonCn);
	}

	@Override
	public void close(String courseNo, LoginVO user, String reasonCn) throws Exception {
		EdCourseVO vo = lock(courseNo);
		String aftStatCd = EdCourseFlow.RULE.next("close", vo.getStatCd());
		changeStatus(vo, "close", aftStatCd, user, reasonCn);
	}

	/** 행을 잠그고 읽는다. 동시에 같은 건을 처리하면 뒤 요청이 기다렸다가 바뀐 상태를 보게 된다. */
	private EdCourseVO lock(String courseNo) throws Exception {
		EdCourseVO vo = edCourseProcMapper.selectForUpdate(courseNo);
		if (vo == null) {
			throw new BizRuleException("교육과정 정보가 없습니다. 번호: " + courseNo);
		}
		return vo;
	}

	private void changeStatus(EdCourseVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("courseNo", vo.getCourseNo());
		param.put("befStatCd", vo.getStatCd());
		param.put("aftStatCd", aftStatCd);
		param.put("userId", user.getUserId());
		if (edCourseProcMapper.updateStatus(param) != 1) {
			throw new BizRuleException("다른 사용자가 먼저 처리했습니다. 다시 조회하세요.");
		}
		registHistory(vo, action, aftStatCd, user, reasonCn);
		LOGGER.info("{} {} : {} -> {} by {}", "교육과정", vo.getCourseNo(), vo.getStatCd(), aftStatCd, user.getUserId());
	}

	private void requireReason(String reasonCn, String actionNm) {
		if (ValidUtil.isEmpty(reasonCn)) {
			throw new BizRuleException(actionNm + " 사유를 입력하세요.");
		}
	}

	private void registHistory(EdCourseVO vo, String action, String aftStatCd, LoginVO user, String reasonCn) throws Exception {
		EdCourseHistVO row = new EdCourseHistVO();
		row.setCourseNo(vo.getCourseNo());
		row.setHistSeq(String.valueOf(edCourseProcMapper.selectNextHistSeq(vo.getCourseNo())));
		row.setCourseNm(vo.getCourseNm());
		row.setCostAmt(vo.getCostAmt());
		row.setChgTypeCd(EdCourseFlow.actionCode(action));
		row.setBefStatCd(vo.getStatCd());
		row.setAftStatCd(aftStatCd);
		row.setBefValueCn(EdCourseFlow.RULE.stateName(vo.getStatCd()));
		row.setAftValueCn(EdCourseFlow.RULE.stateName(aftStatCd));
		row.setChgReasonCn(reasonCn);
		row.setChgUserId(user.getUserId());
		row.setChgDt(DtUtil.now());
		row.setChgIp(user.getIp());
		row.setRegId(user.getUserId());
		row.setUpdId(user.getUserId());
		edCourseHistMapper.registEdCourseHist(row);
	}

	@Override
	public List<?> retrieveHistory(String courseNo) throws Exception {
		return edCourseProcMapper.selectHistory(courseNo);
	}

	/** 상세가 등록된 건은 상세금액 합계가 교육비금액과 같아야 한다. */
	private void checkDetailSum(EdCourseVO vo) throws Exception {
		BigDecimal sum = edCourseProcMapper.selectDetailSum(vo.getCourseNo());
		if (sum != null && sum.compareTo(AmtUtil.toDec(vo.getCostAmt())) != 0) {
			throw new BizRuleException("상세금액 합계가 교육비금액과 다릅니다. 상세 " + AmtUtil.format(sum.toPlainString()) + ", 교육비금액 "
					+ AmtUtil.format(vo.getCostAmt()));
		}
	}

	/** 기준금액 이상이면 증빙이 있어야 한다. */
	private void checkAttachment(EdCourseVO vo) throws Exception {
		if (AmtUtil.toDec(vo.getCostAmt()).compareTo(ATCH_REQUIRED_AMT) >= 0 && edCourseProcMapper.selectAtchCnt(vo.getCourseNo()) == 0) {
			throw new BizRuleException("교육비금액 " + AmtUtil.format(ATCH_REQUIRED_AMT.toPlainString()) + "원 이상은 증빙 첨부가 필요합니다.");
		}
	}

	@Override
	public int extractTarget(String extrDt, LoginVO user) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("extrDt", extrDt);
		param.put("userId", user.getUserId());
		edCourseProcMapper.deleteOpenTrgt(extrDt);
		return edCourseProcMapper.insertTrgt(param);
	}

	@Override
	public List<EdCourseTrgtVO> retrieveOpenTarget(String extrDt) throws Exception {
		return edCourseProcMapper.selectOpenTrgt(extrDt);
	}

	@Override
	public void recordTarget(EdCourseTrgtVO target, String procResultCd, String reasonCn) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("extrDt", target.getExtrDt());
		param.put("trgtSeq", target.getTrgtSeq());
		param.put("procYn", "01".equals(procResultCd) ? "Y" : "N");
		param.put("procDt", DtUtil.today());
		param.put("procResultCd", procResultCd);
		param.put("reasonCn", reasonCn);
		edCourseProcMapper.updateTrgtResult(param);
	}

	@Override
	public List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception {
		return edCourseProcMapper.selectStatusSummary(searchVO);
	}

	@Override
	public List<EdCourseVO> retrieveOverdue(String stdDt) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("limitDt", DtUtil.addDays(stdDt, -OVERDUE_DAYS));
		param.put("openStates", EdCourseFlow.openStates());
		return edCourseProcMapper.selectOverdue(param);
	}

	@Override
	public List<EdCourseVO> retrieveForExport(String stdDt) throws Exception {
		return edCourseProcMapper.selectForExport(stdDt);
	}
}
