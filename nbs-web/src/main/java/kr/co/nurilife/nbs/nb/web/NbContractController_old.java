package kr.co.nurilife.nbs.nb.web;

import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;
import kr.co.nurilife.nbs.cmm.service.LoginVO;
import kr.co.nurilife.nbs.cmm.service.impl.CmmDAO;
import kr.co.nurilife.nbs.cmm.util.CmmUtil;
import kr.co.nurilife.nbs.cs.service.CsCustomerService;
import kr.co.nurilife.nbs.cs.service.CsCustomerVO;
import kr.co.nurilife.nbs.nb.service.NbContractService;
import kr.co.nurilife.nbs.nb.service.NbContractVO;
import kr.co.nurilife.nbs.nb.service.NbRiderService;
import kr.co.nurilife.nbs.nb.service.NbRiderVO;
import kr.co.nurilife.nbs.nb.service.NbDisclosureService;
import kr.co.nurilife.nbs.nb.service.NbDisclosureVO;
import kr.co.nurilife.nbs.nb.service.NbInsuredService;
import kr.co.nurilife.nbs.nb.service.NbInsuredVO;
import kr.co.nurilife.nbs.nb.service.NbBeneficiaryService;
import kr.co.nurilife.nbs.nb.service.NbBeneficiaryVO;
import kr.co.nurilife.nbs.nb.service.NbDocumentService;
import kr.co.nurilife.nbs.nb.service.NbDocumentVO;
import kr.co.nurilife.nbs.nb.service.NbStatusHistService;
import kr.co.nurilife.nbs.nb.service.NbStatusHistVO;
import kr.co.nurilife.nbs.uw.service.UwMemoService;
import kr.co.nurilife.nbs.uw.service.UwMemoVO;
import kr.co.nurilife.nbs.uw.service.UwMedicalService;
import kr.co.nurilife.nbs.uw.service.UwMedicalVO;
import kr.co.nurilife.nbs.nb.service.NbPayInfoService;
import kr.co.nurilife.nbs.nb.service.NbPayInfoVO;
import kr.co.nurilife.nbs.uw.service.UwHoldService;
import kr.co.nurilife.nbs.uw.service.UwHoldVO;
import kr.co.nurilife.nbs.uw.service.UwExclusionService;
import kr.co.nurilife.nbs.uw.service.UwExclusionVO;
import kr.co.nurilife.nbs.uw.service.UwExtraPremService;
import kr.co.nurilife.nbs.uw.service.UwExtraPremVO;
import kr.co.nurilife.nbs.uw.service.UwJudgeHistService;
import kr.co.nurilife.nbs.uw.service.UwJudgeHistVO;
import kr.co.nurilife.nbs.rc.service.RcReceiptService;
import kr.co.nurilife.nbs.rc.service.RcReceiptVO;
import kr.co.nurilife.nbs.rc.service.RcRefundService;
import kr.co.nurilife.nbs.rc.service.RcRefundVO;
import kr.co.nurilife.nbs.rc.service.RcAutoTransferService;
import kr.co.nurilife.nbs.rc.service.RcAutoTransferVO;
import kr.co.nurilife.nbs.pm.service.PmCalcVO;
import kr.co.nurilife.nbs.pm.service.PremiumCalcService;
import kr.co.nurilife.nbs.uw.service.UwConst;
import kr.co.nurilife.nbs.uw.service.UwJudgeService;
import kr.co.nurilife.nbs.uw.service.UwResultVO;
import kr.co.nurilife.nbs.uw.service.impl.UwJudgeDAO;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * @Class Name : NbContractController.java
 * @Description : 청약 통합 Controller (청약 등록/조회/심사/승인/철회 - cmd 분기)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.26     조은비         최초생성
 * @ 2012.05.14     이정민         CSR-2012-0133 청약 통합조회(search) 추가
 * @ 2015.06.08     윤태식         CSR-2015-0207 영업점 긴급 승인(approve) 추가
 * @ 2016.05.23     강민호         CSR-2016-0188 보험료 계산 AJAX(calcPremium) 추가
 * @ 2018.02.12     조은비         CSR-2018-0041 그리드 다건 저장 공통화
 * @ 2020.03.30     서준호         CSR-2020-0102 청약철회 기간 체크 보완
 *
 * @author 누리생명 신계약시스템 구축 TF (조은비)
 * @since 2011.03.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
// @Controller
// 2016.05 신규 화면 전환 후 미사용. 삭제 보류 (영업지원팀 요청)
public class NbContractController_old {

	private static final Logger LOGGER = LoggerFactory.getLogger(NbContractController_old.class);

	private static final String VIEW_LIST = "nb/contract/contractList";
	private static final String VIEW_DETAIL = "nb/contract/contractDetail";
	private static final String VIEW_FORM = "nb/contract/contractForm";
	private static final String VIEW_JUDGE = "nb/contract/contractJudge";
	private static final String VIEW_ERROR = "cmm/error";

	/** 청약철회 가능기간 (청약일로부터, 일) */
	private static final int WITHDRAW_DAYS = 30;
	/** 청약철회 가능기간 (증권수령일로부터, 일) */
	private static final int WITHDRAW_DAYS_POLICY = 15;

	@Resource(name = "nbContractService")
	private NbContractService nbContractService;

	@Resource(name = "nbRiderService")
	private NbRiderService nbRiderService;

	@Resource(name = "nbDisclosureService")
	private NbDisclosureService nbDisclosureService;

	@Resource(name = "nbInsuredService")
	private NbInsuredService nbInsuredService;

	@Resource(name = "nbBeneficiaryService")
	private NbBeneficiaryService nbBeneficiaryService;

	@Resource(name = "nbDocumentService")
	private NbDocumentService nbDocumentService;

	@Resource(name = "nbStatusHistService")
	private NbStatusHistService nbStatusHistService;

	@Resource(name = "uwMemoService")
	private UwMemoService uwMemoService;

	@Resource(name = "uwMedicalService")
	private UwMedicalService uwMedicalService;

	@Resource(name = "nbPayInfoService")
	private NbPayInfoService nbPayInfoService;

	@Resource(name = "uwHoldService")
	private UwHoldService uwHoldService;

	@Resource(name = "uwExclusionService")
	private UwExclusionService uwExclusionService;

	@Resource(name = "uwExtraPremService")
	private UwExtraPremService uwExtraPremService;

	@Resource(name = "uwJudgeHistService")
	private UwJudgeHistService uwJudgeHistService;

	@Resource(name = "rcReceiptService")
	private RcReceiptService rcReceiptService;

	@Resource(name = "rcRefundService")
	private RcRefundService rcRefundService;

	@Resource(name = "rcAutoTransferService")
	private RcAutoTransferService rcAutoTransferService;

	@Resource(name = "csCustomerService")
	private CsCustomerService csCustomerService;

	@Resource(name = "uwJudgeService")
	private UwJudgeService uwJudgeService;

	@Resource(name = "premiumCalcService")
	private PremiumCalcService premiumCalcService;

	/** 2015.06 긴급승인용 직접 사용 */
	@Resource(name = "uwJudgeDAO")
	private UwJudgeDAO uwJudgeDAO;

	@Resource(name = "cmmDAO")
	private CmmDAO cmmDAO;

	/**
	 * 청약 통합 진입점. cmd 파라미터로 기능을 분기한다.
	 */
	@RequestMapping("/nb/contractOld.do")
	public String contract(HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception {
		String cmd = request.getParameter("cmd");
		LoginVO loginVO = (LoginVO) request.getSession().getAttribute("loginVO");
		LOGGER.debug("contract.do cmd=" + cmd + ", user=" + loginVO.getUserId());

		if ("list".equals(cmd)) {
			return list(request, model, loginVO);
		} else if ("search".equals(cmd)) {
			return search(request, model, loginVO);
		} else if ("detail".equals(cmd)) {
			return detail(request, model, loginVO);
		} else if ("registForm".equals(cmd)) {
			return registForm(request, model, loginVO);
		} else if ("regist".equals(cmd)) {
			return regist(request, model, loginVO);
		} else if ("modifyForm".equals(cmd)) {
			return modifyForm(request, model, loginVO);
		} else if ("modify".equals(cmd)) {
			return modify(request, model, loginVO);
		} else if ("delete".equals(cmd)) {
			return delete(request, model, loginVO);
		} else if ("submit".equals(cmd)) {
			return submit(request, model, loginVO);
		} else if ("withdraw".equals(cmd)) {
			return withdraw(request, model, loginVO);
		} else if ("returnCont".equals(cmd)) {
			return returnCont(request, model, loginVO);
		} else if ("calcPremium".equals(cmd)) {
			calcPremium(request, response, loginVO);
			return null;
		} else if ("recalc".equals(cmd)) {
			return recalc(request, model, loginVO);
		} else if ("judge".equals(cmd)) {
			return judge(request, model, loginVO);
		} else if ("simulate".equals(cmd)) {
			return simulate(request, model, loginVO);
		} else if ("approve".equals(cmd)) {
			return approve(request, model, loginVO);
		} else if ("approveUw".equals(cmd)) {
			return approveUw(request, model, loginVO);
		} else if ("reject".equals(cmd)) {
			return reject(request, model, loginVO);
		} else if ("copy".equals(cmd)) {
			return copy(request, model, loginVO);
		} else if ("checkDup".equals(cmd)) {
			checkDup(request, response, loginVO);
			return null;
		} else if ("custSearch".equals(cmd)) {
			return custSearch(request, model, loginVO);
		} else if ("print".equals(cmd)) {
			return print(request, model, loginVO);
		} else if ("docCheck".equals(cmd)) {
			return docCheck(request, model, loginVO);
		} else if ("riderList".equals(cmd)) {
			return riderList(request, model, loginVO);
		} else if ("riderSave".equals(cmd)) {
			return riderSave(request, model, loginVO);
		} else if ("riderDelete".equals(cmd)) {
			return riderDelete(request, model, loginVO);
		} else if ("riderDetail".equals(cmd)) {
			return riderDetail(request, model, loginVO);
		} else if ("riderExcel".equals(cmd)) {
			riderExcel(request, response, loginVO);
			return null;
		} else if ("discList".equals(cmd)) {
			return discList(request, model, loginVO);
		} else if ("discSave".equals(cmd)) {
			return discSave(request, model, loginVO);
		} else if ("discDelete".equals(cmd)) {
			return discDelete(request, model, loginVO);
		} else if ("discDetail".equals(cmd)) {
			return discDetail(request, model, loginVO);
		} else if ("discExcel".equals(cmd)) {
			discExcel(request, response, loginVO);
			return null;
		} else if ("insuredList".equals(cmd)) {
			return insuredList(request, model, loginVO);
		} else if ("insuredSave".equals(cmd)) {
			return insuredSave(request, model, loginVO);
		} else if ("insuredDelete".equals(cmd)) {
			return insuredDelete(request, model, loginVO);
		} else if ("insuredDetail".equals(cmd)) {
			return insuredDetail(request, model, loginVO);
		} else if ("insuredExcel".equals(cmd)) {
			insuredExcel(request, response, loginVO);
			return null;
		} else if ("benefList".equals(cmd)) {
			return benefList(request, model, loginVO);
		} else if ("benefSave".equals(cmd)) {
			return benefSave(request, model, loginVO);
		} else if ("benefDelete".equals(cmd)) {
			return benefDelete(request, model, loginVO);
		} else if ("benefDetail".equals(cmd)) {
			return benefDetail(request, model, loginVO);
		} else if ("benefExcel".equals(cmd)) {
			benefExcel(request, response, loginVO);
			return null;
		} else if ("docList".equals(cmd)) {
			return docList(request, model, loginVO);
		} else if ("docSave".equals(cmd)) {
			return docSave(request, model, loginVO);
		} else if ("docDelete".equals(cmd)) {
			return docDelete(request, model, loginVO);
		} else if ("docDetail".equals(cmd)) {
			return docDetail(request, model, loginVO);
		} else if ("docExcel".equals(cmd)) {
			docExcel(request, response, loginVO);
			return null;
		} else if ("statHistList".equals(cmd)) {
			return statHistList(request, model, loginVO);
		} else if ("statHistSave".equals(cmd)) {
			return statHistSave(request, model, loginVO);
		} else if ("statHistDelete".equals(cmd)) {
			return statHistDelete(request, model, loginVO);
		} else if ("statHistDetail".equals(cmd)) {
			return statHistDetail(request, model, loginVO);
		} else if ("statHistExcel".equals(cmd)) {
			statHistExcel(request, response, loginVO);
			return null;
		} else if ("memoList".equals(cmd)) {
			return memoList(request, model, loginVO);
		} else if ("memoSave".equals(cmd)) {
			return memoSave(request, model, loginVO);
		} else if ("memoDelete".equals(cmd)) {
			return memoDelete(request, model, loginVO);
		} else if ("memoDetail".equals(cmd)) {
			return memoDetail(request, model, loginVO);
		} else if ("memoExcel".equals(cmd)) {
			memoExcel(request, response, loginVO);
			return null;
		} else if ("medicalList".equals(cmd)) {
			return medicalList(request, model, loginVO);
		} else if ("medicalSave".equals(cmd)) {
			return medicalSave(request, model, loginVO);
		} else if ("medicalDelete".equals(cmd)) {
			return medicalDelete(request, model, loginVO);
		} else if ("medicalDetail".equals(cmd)) {
			return medicalDetail(request, model, loginVO);
		} else if ("medicalExcel".equals(cmd)) {
			medicalExcel(request, response, loginVO);
			return null;
		} else if ("payInfoList".equals(cmd)) {
			return payInfoList(request, model, loginVO);
		} else if ("payInfoSave".equals(cmd)) {
			return payInfoSave(request, model, loginVO);
		} else if ("payInfoDelete".equals(cmd)) {
			return payInfoDelete(request, model, loginVO);
		} else if ("payInfoDetail".equals(cmd)) {
			return payInfoDetail(request, model, loginVO);
		} else if ("payInfoExcel".equals(cmd)) {
			payInfoExcel(request, response, loginVO);
			return null;
		} else if ("holdList".equals(cmd)) {
			return holdList(request, model, loginVO);
		} else if ("holdSave".equals(cmd)) {
			return holdSave(request, model, loginVO);
		} else if ("holdDelete".equals(cmd)) {
			return holdDelete(request, model, loginVO);
		} else if ("holdDetail".equals(cmd)) {
			return holdDetail(request, model, loginVO);
		} else if ("holdExcel".equals(cmd)) {
			holdExcel(request, response, loginVO);
			return null;
		} else if ("exclList".equals(cmd)) {
			return exclList(request, model, loginVO);
		} else if ("exclSave".equals(cmd)) {
			return exclSave(request, model, loginVO);
		} else if ("exclDelete".equals(cmd)) {
			return exclDelete(request, model, loginVO);
		} else if ("exclDetail".equals(cmd)) {
			return exclDetail(request, model, loginVO);
		} else if ("exclExcel".equals(cmd)) {
			exclExcel(request, response, loginVO);
			return null;
		} else if ("extraList".equals(cmd)) {
			return extraList(request, model, loginVO);
		} else if ("extraSave".equals(cmd)) {
			return extraSave(request, model, loginVO);
		} else if ("extraDelete".equals(cmd)) {
			return extraDelete(request, model, loginVO);
		} else if ("extraDetail".equals(cmd)) {
			return extraDetail(request, model, loginVO);
		} else if ("extraExcel".equals(cmd)) {
			extraExcel(request, response, loginVO);
			return null;
		} else if ("judgeHistList".equals(cmd)) {
			return judgeHistList(request, model, loginVO);
		} else if ("judgeHistSave".equals(cmd)) {
			return judgeHistSave(request, model, loginVO);
		} else if ("judgeHistDelete".equals(cmd)) {
			return judgeHistDelete(request, model, loginVO);
		} else if ("judgeHistDetail".equals(cmd)) {
			return judgeHistDetail(request, model, loginVO);
		} else if ("judgeHistExcel".equals(cmd)) {
			judgeHistExcel(request, response, loginVO);
			return null;
		} else if ("rcptList".equals(cmd)) {
			return rcptList(request, model, loginVO);
		} else if ("rcptSave".equals(cmd)) {
			return rcptSave(request, model, loginVO);
		} else if ("rcptDelete".equals(cmd)) {
			return rcptDelete(request, model, loginVO);
		} else if ("rcptDetail".equals(cmd)) {
			return rcptDetail(request, model, loginVO);
		} else if ("rcptExcel".equals(cmd)) {
			rcptExcel(request, response, loginVO);
			return null;
		} else if ("refundList".equals(cmd)) {
			return refundList(request, model, loginVO);
		} else if ("refundSave".equals(cmd)) {
			return refundSave(request, model, loginVO);
		} else if ("refundDelete".equals(cmd)) {
			return refundDelete(request, model, loginVO);
		} else if ("refundDetail".equals(cmd)) {
			return refundDetail(request, model, loginVO);
		} else if ("refundExcel".equals(cmd)) {
			refundExcel(request, response, loginVO);
			return null;
		} else if ("autoTrList".equals(cmd)) {
			return autoTrList(request, model, loginVO);
		} else if ("autoTrSave".equals(cmd)) {
			return autoTrSave(request, model, loginVO);
		} else if ("autoTrDelete".equals(cmd)) {
			return autoTrDelete(request, model, loginVO);
		} else if ("autoTrDetail".equals(cmd)) {
			return autoTrDetail(request, model, loginVO);
		} else if ("autoTrExcel".equals(cmd)) {
			autoTrExcel(request, response, loginVO);
			return null;
		} else {
			model.addAttribute("message", "잘못된 요청입니다. cmd=" + cmd);
			return VIEW_ERROR;
		}
	}

	/* ======================================================================
	 * 청약 기본
	 * ====================================================================== */

	/**
	 * 청약 목록 (지점 사용자는 자기 지점만)
	 */
	private String list(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setSearchCondition(CmmUtil.nvl(request.getParameter("searchCondition"), "0"));
		searchVO.setSearchKeyword(CmmUtil.nvl(request.getParameter("searchKeyword")));
		int pageIndex = CmmUtil.toInt(request.getParameter("pageIndex"), 1);
		searchVO.setPageIndex(pageIndex);
		searchVO.setFirstIndex((pageIndex - 1) * 20);
		searchVO.setLastIndex(pageIndex * 20);
		List<?> list = nbContractService.selectNbContractList(searchVO);
		int totCnt = nbContractService.selectNbContractListTotCnt(searchVO);
		model.addAttribute("resultList", list);
		model.addAttribute("totCnt", totCnt);
		model.addAttribute("pageIndex", pageIndex);
		model.addAttribute("searchVO", searchVO);
		return VIEW_LIST;
	}

	/**
	 * 청약 통합조회 (다중 조건). 2012.05 영업지원팀 요청으로 동적 SQL 사용
	 */
	private String search(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String insuredNm = CmmUtil.trim(request.getParameter("insuredNm"));
		String prodCd = CmmUtil.trim(request.getParameter("prodCd"));
		String statCd = CmmUtil.trim(request.getParameter("statCd"));
		String fromDt = CmmUtil.onlyNumber(request.getParameter("fromDt"));
		String toDt = CmmUtil.onlyNumber(request.getParameter("toDt"));
		String agentCd = CmmUtil.trim(request.getParameter("agentCd"));

		StringBuilder sql = new StringBuilder();
		sql.append("SELECT A.CONT_NO, A.PROD_CD, B.PROD_NM, A.INSURED_NM, A.SUM_ASSURED, A.PREMIUM, A.CONT_DT, A.STAT_CD, ");
		sql.append("       A.UW_RESULT_CD, A.AGENT_CD, A.BRANCH_CD ");
		sql.append("  FROM TB_NB_CONTRACT A LEFT OUTER JOIN TB_PD_PRODUCT B ON B.PROD_CD = A.PROD_CD ");
		sql.append(" WHERE 1=1 ");
		if (!CmmUtil.isEmpty(insuredNm)) {
			sql.append("   AND A.INSURED_NM LIKE '%" + insuredNm + "%' ");
		}
		if (!CmmUtil.isEmpty(prodCd)) {
			sql.append("   AND A.PROD_CD = '" + prodCd + "' ");
		}
		if (!CmmUtil.isEmpty(statCd)) {
			sql.append("   AND A.STAT_CD = '" + statCd + "' ");
		}
		if (!CmmUtil.isEmpty(fromDt)) {
			sql.append("   AND A.CONT_DT >= '" + fromDt + "' ");
		}
		if (!CmmUtil.isEmpty(toDt)) {
			sql.append("   AND A.CONT_DT <= '" + toDt + "' ");
		}
		if (!CmmUtil.isEmpty(agentCd)) {
			sql.append("   AND A.AGENT_CD = '" + agentCd + "' ");
		}
		if (!"ADMIN".equals(loginVO.getAuthCd()) && !CmmUtil.isEmpty(loginVO.getBranchCd())) {
			sql.append("   AND A.BRANCH_CD = '" + loginVO.getBranchCd() + "' ");
		}
		sql.append(" ORDER BY A.CONT_DT DESC, A.CONT_NO DESC");

		List<Map<String, Object>> list = cmmDAO.selectDynamicList(sql.toString());
		model.addAttribute("resultList", list);
		model.addAttribute("totCnt", list.size());
		model.addAttribute("pageIndex", 1);
		return VIEW_LIST;
	}

	/**
	 * 청약 상세 (특약/고지/피보험자/수익자/서류/상태이력/심사메모)
	 */
	private String detail(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		NbContractVO param = new NbContractVO();
		param.setContNo(contNo);
		NbContractVO vo = nbContractService.selectNbContract(param);
		vo.setJuminNo(CmmUtil.maskJumin(vo.getJuminNo()));
		model.addAttribute("contract", vo);

		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setSearchCondition("0");
		searchVO.setSearchKeyword(contNo);
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(9999);
		model.addAttribute("riderList", nbRiderService.selectNbRiderList(searchVO));
		model.addAttribute("discList", nbDisclosureService.selectNbDisclosureList(searchVO));
		model.addAttribute("insuredList", nbInsuredService.selectNbInsuredList(searchVO));
		model.addAttribute("benefList", nbBeneficiaryService.selectNbBeneficiaryList(searchVO));
		model.addAttribute("docList", nbDocumentService.selectNbDocumentList(searchVO));
		model.addAttribute("statHistList", nbStatusHistService.selectNbStatusHistList(searchVO));
		if (!CmmUtil.isEmpty(loginVO.getUwGradeCd())) {
			model.addAttribute("memoList", uwMemoService.selectUwMemoList(searchVO));
		}
		model.addAttribute("message", request.getParameter("message"));
		return VIEW_DETAIL;
	}

	private String registForm(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		NbContractVO vo = new NbContractVO();
		vo.setContDt(CmmUtil.getToday());
		vo.setBranchCd(loginVO.getBranchCd());
		vo.setPayCycleCd("01");
		vo.setChannelCd("01");
		vo.setStatCd(UwConst.STAT_RECEIPT);
		model.addAttribute("contract", vo);
		model.addAttribute("mode", "regist");
		return VIEW_FORM;
	}

	/**
	 * 청약 등록. 청약번호 채번 (NB + YYYYMMDD + 4자리)
	 */
	private String regist(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		NbContractVO vo = bindContract(request);
		String err = validateContract(vo);
		if (err == null) {
			err = validateContractBiz(vo);
		}
		if (err != null) {
			model.addAttribute("contract", vo);
			model.addAttribute("mode", "regist");
			model.addAttribute("message", err);
			return VIEW_FORM;
		}

		vo.setContNo(cmmDAO.selectNextNo("NB", "TB_NB_CONTRACT", "CONT_NO"));
		vo.setStatCd(UwConst.STAT_RECEIPT);
		vo.setRegId(loginVO.getUserId());
		vo.setUpdId(loginVO.getUserId());

		// 피보험자 고객정보 동기화
		CsCustomerVO cust = findCustomerByJumin(vo.getJuminNo());
		if (cust != null) {
			vo.setInsuredNo(cust.getCustNo());
			if (CmmUtil.isEmpty(vo.getJobCd())) {
				vo.setJobCd(cust.getJobCd());
			}
		}
		if (CmmUtil.isEmpty(vo.getJobGrade()) && !CmmUtil.isEmpty(vo.getJobCd())) {
			vo.setJobGrade(CmmUtil.getJobGrade(vo.getJobCd()));
		}

		nbContractService.insertNbContract(vo);
		LOGGER.info("청약 등록 " + vo.getContNo() + " by " + loginVO.getUserId());
		return "redirect:/nb/contract.do?cmd=detail&contNo=" + vo.getContNo();
	}

	private String modifyForm(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		NbContractVO param = new NbContractVO();
		param.setContNo(CmmUtil.nvl(request.getParameter("contNo")));
		model.addAttribute("contract", nbContractService.selectNbContract(param));
		model.addAttribute("mode", "modify");
		return VIEW_FORM;
	}

	private String modify(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		NbContractVO vo = bindContract(request);
		NbContractVO cur = getContractForUpdate(vo.getContNo(), model);
		if (cur == null) {
			return VIEW_ERROR;
		}
		String err = validateContract(vo);
		if (err == null) {
			err = validateContractBiz(vo);
		}
		if (err != null) {
			model.addAttribute("contract", vo);
			model.addAttribute("mode", "modify");
			model.addAttribute("message", err);
			return VIEW_FORM;
		}
		vo.setStatCd(cur.getStatCd());
		vo.setUwResultCd(cur.getUwResultCd());
		vo.setUwGradeCd(cur.getUwGradeCd());
		vo.setExtraRate(cur.getExtraRate());
		vo.setUpdId(loginVO.getUserId());
		nbContractService.updateNbContract(vo);
		return "redirect:/nb/contract.do?cmd=detail&contNo=" + vo.getContNo();
	}

	private String delete(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		NbContractVO cur = getContractForUpdate(contNo, model);
		if (cur == null) {
			return VIEW_ERROR;
		}
		nbContractService.deleteNbContract(cur);
		LOGGER.info("청약 삭제 " + contNo + " by " + loginVO.getUserId());
		return "redirect:/nb/contract.do?cmd=list";
	}

	/**
	 * 청약 접수 완료 (10 -> 20). 필수 고지/서류/특약 확인 후 심사 대기로 넘긴다.
	 */
	private String submit(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		NbContractVO cur = getContractForUpdate(contNo, model);
		if (cur == null) {
			return VIEW_ERROR;
		}
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setSearchCondition("0");
		searchVO.setSearchKeyword(contNo);
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(9999);

		List<?> discList = nbDisclosureService.selectNbDisclosureList(searchVO);
		if (discList.isEmpty()) {
			model.addAttribute("message", "고지사항이 입력되지 않았습니다.");
			return VIEW_ERROR;
		}
		List<?> benefList = nbBeneficiaryService.selectNbBeneficiaryList(searchVO);
		int shareSum = 0;
		for (Object o : benefList) {
			shareSum += CmmUtil.toInt(((Map<?, ?>) o).get("shareRate"));
		}
		if (!benefList.isEmpty() && shareSum != 100) {
			model.addAttribute("message", "수익자 지분율 합계가 100%가 아닙니다. (" + shareSum + "%)");
			return VIEW_ERROR;
		}

		Map<String, Object> param = new HashMap<String, Object>();
		param.put("contNo", contNo);
		param.put("statCd", UwConst.STAT_JUDGING);
		param.put("uwResultCd", cur.getUwResultCd());
		param.put("uwGradeCd", cur.getUwGradeCd());
		param.put("extraRate", cur.getExtraRate());
		param.put("updId", loginVO.getUserId());
		uwJudgeDAO.updateContractUwResult(param);
		uwJudgeDAO.insertStatusHist(contNo, cur.getStatCd(), UwConst.STAT_JUDGING, "청약 접수 완료", loginVO.getUserId());

		if ("Y".equals(request.getParameter("autoJudgeYn"))) {
			uwJudgeService.judge(contNo, loginVO.getUserId());
		}
		return "redirect:/nb/contract.do?cmd=detail&contNo=" + contNo;
	}

	/**
	 * 청약철회
	 * <pre>
	 * 보험업법 및 표준약관 : 보험증권을 받은 날부터 15일 이내, 단 청약일부터 30일 이내
	 * 성립(40) 이전은 청약일 기준 30일만 확인
	 * 철회 시 초회보험료 전액 환급 (환급 처리는 수납 시스템)
	 * </pre>
	 */
	private String withdraw(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		String policyRcvDt = CmmUtil.onlyNumber(request.getParameter("policyRcvDt"));
		NbContractVO param = new NbContractVO();
		param.setContNo(contNo);
		NbContractVO cur = nbContractService.selectNbContract(param);

		if (UwConst.STAT_WITHDRAW.equals(cur.getStatCd()) || UwConst.STAT_REJECT.equals(cur.getStatCd())) {
			model.addAttribute("message", "이미 철회/거절된 청약입니다.");
			return VIEW_ERROR;
		}
		String today = CmmUtil.getToday();
		if (CmmUtil.diffDays(cur.getContDt(), today) > WITHDRAW_DAYS) {
			model.addAttribute("message", "청약일로부터 30일이 지나 철회할 수 없습니다.");
			return VIEW_ERROR;
		}
		if (UwConst.STAT_ISSUED.equals(cur.getStatCd())) {
			if (CmmUtil.isEmpty(policyRcvDt)) {
				model.addAttribute("message", "성립 계약은 증권수령일을 입력하세요.");
				return VIEW_ERROR;
			}
			if (CmmUtil.diffDays(policyRcvDt, today) > WITHDRAW_DAYS_POLICY) {
				model.addAttribute("message", "증권수령일로부터 15일이 지나 철회할 수 없습니다.");
				return VIEW_ERROR;
			}
		}

		Map<String, Object> upd = new HashMap<String, Object>();
		upd.put("contNo", contNo);
		upd.put("statCd", UwConst.STAT_WITHDRAW);
		upd.put("uwResultCd", cur.getUwResultCd());
		upd.put("uwGradeCd", cur.getUwGradeCd());
		upd.put("extraRate", cur.getExtraRate());
		upd.put("updId", loginVO.getUserId());
		uwJudgeDAO.updateContractUwResult(upd);
		uwJudgeDAO.insertStatusHist(contNo, cur.getStatCd(), UwConst.STAT_WITHDRAW, "청약철회 " + CmmUtil.nvl(request.getParameter("reason")),
				loginVO.getUserId());
		return "redirect:/nb/contract.do?cmd=detail&contNo=" + contNo;
	}

	/**
	 * 반송 (서류 미비 등으로 영업점 반송, 상태 50)
	 */
	private String returnCont(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		String reason = CmmUtil.trim(request.getParameter("reason"));
		if (CmmUtil.isEmpty(reason)) {
			model.addAttribute("message", "반송 사유를 입력하세요.");
			return VIEW_ERROR;
		}
		NbContractVO param = new NbContractVO();
		param.setContNo(contNo);
		NbContractVO cur = nbContractService.selectNbContract(param);
		if (!UwConst.STAT_JUDGING.equals(cur.getStatCd()) && !UwConst.STAT_RECEIPT.equals(cur.getStatCd())) {
			model.addAttribute("message", "접수/심사중 청약만 반송할 수 있습니다.");
			return VIEW_ERROR;
		}
		Map<String, Object> upd = new HashMap<String, Object>();
		upd.put("contNo", contNo);
		upd.put("statCd", UwConst.STAT_RETURN);
		upd.put("uwResultCd", cur.getUwResultCd());
		upd.put("uwGradeCd", cur.getUwGradeCd());
		upd.put("extraRate", cur.getExtraRate());
		upd.put("updId", loginVO.getUserId());
		uwJudgeDAO.updateContractUwResult(upd);
		uwJudgeDAO.insertStatusHist(contNo, cur.getStatCd(), UwConst.STAT_RETURN, "반송 : " + reason, loginVO.getUserId());
		return "redirect:/nb/contract.do?cmd=detail&contNo=" + contNo;
	}

	/**
	 * 보험료 계산 (AJAX, JSON 직접 출력)
	 */
	private void calcPremium(HttpServletRequest request, HttpServletResponse response, LoginVO loginVO) throws Exception {
		PmCalcVO vo = new PmCalcVO();
		vo.setProdCd(request.getParameter("prodCd"));
		vo.setProdCatCd(request.getParameter("prodCatCd"));
		vo.setSexCd(request.getParameter("sexCd"));
		vo.setBirthDt(CmmUtil.onlyNumber(request.getParameter("birthDt")));
		vo.setContDt(CmmUtil.nvl(CmmUtil.onlyNumber(request.getParameter("contDt")), CmmUtil.getToday()));
		vo.setSumAssured(CmmUtil.toLong(request.getParameter("sumAssured")));
		vo.setPayCycleCd(CmmUtil.nvl(request.getParameter("payCycleCd"), "01"));
		vo.setPayTermYy(CmmUtil.toInt(request.getParameter("payTermYy")));
		vo.setInsTermYy(CmmUtil.toInt(request.getParameter("insTermYy")));
		vo.setChannelCd(request.getParameter("channelCd"));
		vo.setAutoTransferYn(request.getParameter("autoTransferYn"));
		vo.setSmokeYn(request.getParameter("smokeYn"));
		vo.setChildCnt(CmmUtil.toInt(request.getParameter("childCnt")));

		String[] riderCds = request.getParameterValues("riderCd");
		String[] riderSas = request.getParameterValues("riderSumAssured");
		List<NbRiderVO> riders = new ArrayList<NbRiderVO>();
		if (riderCds != null) {
			for (int i = 0; i < riderCds.length; i++) {
				NbRiderVO r = new NbRiderVO();
				r.setRiderCd(riderCds[i]);
				r.setRiderSumAssured(riderSas != null && riderSas.length > i ? riderSas[i] : "0");
				riders.add(r);
			}
		}
		vo.setRiderList(riders);

		response.setContentType("application/json; charset=UTF-8");
		PrintWriter out = response.getWriter();
		try {
			premiumCalcService.calcPremium(vo);
			out.print("{\"result\":\"OK\",\"insAge\":" + vo.getInsAge() + ",\"basePremium\":" + vo.getBasePremium()
					+ ",\"riderPremium\":" + vo.getRiderPremium() + ",\"discAmt\":" + vo.getDiscAmt() + ",\"extraAmt\":"
					+ vo.getExtraAmt() + ",\"finalPremium\":" + vo.getFinalPremium() + ",\"msg\":\"" + CmmUtil.nvl(vo.getCalcMsg())
					+ "\"}");
		} catch (Exception e) {
			LOGGER.error("calcPremium 오류", e);
			out.print("{\"result\":\"FAIL\",\"msg\":\"" + e.getMessage() + "\"}");
		}
		out.flush();
	}

	/**
	 * 보험료 재계산 (심사 할증 반영 후)
	 */
	private String recalc(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		PmCalcVO vo = premiumCalcService.recalcContract(contNo, loginVO.getUserId());
		return "redirect:/nb/contract.do?cmd=detail&contNo=" + contNo + "&message=" + java.net.URLEncoder.encode(
				"보험료 재계산 : " + CmmUtil.formatMoney(vo.getFinalPremium()) + "원", "UTF-8");
	}

	/* ======================================================================
	 * 심사 / 승인
	 * ====================================================================== */

	/**
	 * 자동심사 실행
	 */
	private String judge(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		UwResultVO result = uwJudgeService.judge(contNo, loginVO.getUserId());
		if (UwConst.RESULT_COND.equals(result.getResultCd()) && result.getExtraRate() > 0) {
			premiumCalcService.recalcContract(contNo, loginVO.getUserId());
		}
		model.addAttribute("result", result);
		model.addAttribute("contNo", contNo);
		return VIEW_JUDGE;
	}

	/**
	 * 심사 미리보기 (저장 안 함)
	 */
	private String simulate(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		model.addAttribute("result", uwJudgeService.simulate(contNo));
		model.addAttribute("contNo", contNo);
		model.addAttribute("simulateYn", "Y");
		return VIEW_JUDGE;
	}

	/**
	 * 영업점 긴급 승인 (심사완료 -> 성립)
	 * 2015.06 마감일 영업점 요청으로 추가. 심사팀 승인 화면과 동일 처리.
	 */
	private String approve(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		NbContractVO param = new NbContractVO();
		param.setContNo(contNo);
		NbContractVO cur = nbContractService.selectNbContract(param);
		if (!UwConst.STAT_JUDGED.equals(cur.getStatCd())) {
			model.addAttribute("message", "심사완료 상태만 승인할 수 있습니다.");
			return VIEW_ERROR;
		}
		Map<String, Object> upd = new HashMap<String, Object>();
		upd.put("contNo", contNo);
		upd.put("statCd", UwConst.STAT_ISSUED);
		upd.put("uwResultCd", cur.getUwResultCd());
		upd.put("uwGradeCd", cur.getUwGradeCd());
		upd.put("extraRate", cur.getExtraRate());
		upd.put("updId", loginVO.getUserId());
		uwJudgeDAO.updateContractUwResult(upd);
		uwJudgeDAO.insertStatusHist(contNo, cur.getStatCd(), UwConst.STAT_ISSUED, "영업점 승인", loginVO.getUserId());
		return "redirect:/nb/contract.do?cmd=detail&contNo=" + contNo;
	}

	/**
	 * 심사역 승인 (심사자 등급별 한도 확인)
	 */
	private String approveUw(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		uwJudgeService.approveJudge(contNo, loginVO);
		return "redirect:/nb/contract.do?cmd=detail&contNo=" + contNo;
	}

	/**
	 * 심사역 거절
	 */
	private String reject(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		String reason = CmmUtil.trim(request.getParameter("reason"));
		NbContractVO param = new NbContractVO();
		param.setContNo(contNo);
		NbContractVO cur = nbContractService.selectNbContract(param);
		if (!uwJudgeService.checkUwAuthority(loginVO.getUwGradeCd(), CmmUtil.toLong(cur.getSumAssured()))) {
			model.addAttribute("message", "거절 권한이 없습니다.");
			return VIEW_ERROR;
		}
		Map<String, Object> upd = new HashMap<String, Object>();
		upd.put("contNo", contNo);
		upd.put("statCd", UwConst.STAT_REJECT);
		upd.put("uwResultCd", UwConst.RESULT_REJECT);
		upd.put("uwGradeCd", cur.getUwGradeCd());
		upd.put("extraRate", cur.getExtraRate());
		upd.put("updId", loginVO.getUserId());
		uwJudgeDAO.updateContractUwResult(upd);
		uwJudgeDAO.insertStatusHist(contNo, cur.getStatCd(), UwConst.STAT_REJECT, "심사역 거절 : " + reason, loginVO.getUserId());
		return "redirect:/nb/contract.do?cmd=detail&contNo=" + contNo;
	}

	/* ======================================================================
	 * 기타
	 * ====================================================================== */

	/**
	 * 청약 복사 (반송/거절 건 재청약용). 특약/고지는 복사하지 않는다.
	 */
	private String copy(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		NbContractVO param = new NbContractVO();
		param.setContNo(CmmUtil.nvl(request.getParameter("contNo")));
		NbContractVO src = nbContractService.selectNbContract(param);
		src.setContNo(cmmDAO.selectNextNo("NB", "TB_NB_CONTRACT", "CONT_NO"));
		src.setContDt(CmmUtil.getToday());
		src.setStatCd(UwConst.STAT_RECEIPT);
		src.setUwResultCd(null);
		src.setUwGradeCd(null);
		src.setExtraRate(null);
		src.setRegId(loginVO.getUserId());
		src.setUpdId(loginVO.getUserId());
		nbContractService.insertNbContract(src);
		return "redirect:/nb/contract.do?cmd=detail&contNo=" + src.getContNo();
	}

	/**
	 * 중복 청약 체크 (같은 피보험자/상품 30일 이내 접수건) - AJAX
	 */
	private void checkDup(HttpServletRequest request, HttpServletResponse response, LoginVO loginVO) throws Exception {
		String juminNo = CmmUtil.trim(request.getParameter("juminNo"));
		String prodCd = CmmUtil.trim(request.getParameter("prodCd"));
		String sql = "SELECT CONT_NO, CONT_DT, STAT_CD FROM TB_NB_CONTRACT WHERE JUMIN_NO = '" + juminNo + "' AND PROD_CD = '"
				+ prodCd + "' AND STAT_CD IN ('10','20','30') AND CONT_DT >= '" + CmmUtil.addDays(CmmUtil.getToday(), -30) + "'";
		List<Map<String, Object>> list = cmmDAO.selectDynamicList(sql);
		response.setContentType("application/json; charset=UTF-8");
		response.getWriter().print("{\"dupCnt\":" + list.size() + "}");
	}

	/**
	 * 고객 조회 팝업 (청약 입력 시 피보험자 선택)
	 */
	private String custSearch(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setSearchCondition("1");
		searchVO.setSearchKeyword(CmmUtil.trim(request.getParameter("custNm")));
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(50);
		List<?> list = csCustomerService.selectCsCustomerList(searchVO);
		model.addAttribute("custList", list);
		return "nb/contract/custSearchPop";
	}

	/**
	 * 청약서 출력 데이터
	 */
	private String print(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		NbContractVO param = new NbContractVO();
		param.setContNo(contNo);
		NbContractVO vo = nbContractService.selectNbContract(param);
		model.addAttribute("contract", vo);
		model.addAttribute("premiumKor", CmmUtil.toReceiptAmt(CmmUtil.toLong(vo.getPremium())));
		model.addAttribute("printDt", CmmUtil.toDashDate(CmmUtil.getToday()));
		LOGGER.info("청약서 출력 " + contNo + " 피보험자 주민번호 " + CmmUtil.maskJumin(vo.getJuminNo()) + " by " + loginVO.getUserId());
		return "nb/contract/contractPrint";
	}

	/**
	 * 구비서류 확인 처리
	 */
	private String docCheck(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		String[] docSeqs = request.getParameterValues("docSeq");
		if (docSeqs == null) {
			model.addAttribute("message", "확인할 서류를 선택하세요.");
			return VIEW_ERROR;
		}
		for (String seq : docSeqs) {
			NbDocumentVO p = new NbDocumentVO();
			p.setContNo(contNo);
			p.setDocSeq(seq);
			NbDocumentVO doc = nbDocumentService.selectNbDocument(p);
			doc.setSubmitYn("Y");
			doc.setSubmitDt(CmmUtil.getToday());
			doc.setCheckUserId(loginVO.getUserId());
			doc.setUpdId(loginVO.getUserId());
			nbDocumentService.updateNbDocument(doc);
		}
		return "redirect:/nb/contract.do?cmd=detail&contNo=" + contNo;
	}

	/* ======================================================================
	 * 공통 헬퍼
	 * ====================================================================== */

	/**
	 * 수정 가능한 청약인지 확인 (접수 상태만). 불가하면 message 를 담고 null
	 */
	private NbContractVO getContractForUpdate(String contNo, ModelMap model) throws Exception {
		if (CmmUtil.isEmpty(contNo)) {
			model.addAttribute("message", "청약번호가 없습니다.");
			return null;
		}
		NbContractVO param = new NbContractVO();
		param.setContNo(contNo);
		NbContractVO vo = nbContractService.selectNbContract(param);
		if (!UwConst.STAT_RECEIPT.equals(vo.getStatCd())) {
			model.addAttribute("message", "접수 상태의 청약만 수정할 수 있습니다. 현재 상태 : " + vo.getStatCd());
			return null;
		}
		return vo;
	}

	private CsCustomerVO findCustomerByJumin(String juminNo) throws Exception {
		if (CmmUtil.isEmpty(juminNo)) {
			return null;
		}
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setSearchCondition("2");
		searchVO.setSearchKeyword(juminNo);
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(1);
		List<?> list = csCustomerService.selectCsCustomerList(searchVO);
		if (list.isEmpty()) {
			return null;
		}
		CsCustomerVO p = new CsCustomerVO();
		p.setCustNo(CmmUtil.nvl(((Map<?, ?>) list.get(0)).get("custNo")));
		return csCustomerService.selectCsCustomer(p);
	}

	private String getParam(HttpServletRequest request, String name, int idx) {
		String[] values = request.getParameterValues(name);
		if (values == null || values.length <= idx) {
			return "";
		}
		return CmmUtil.trim(values[idx]);
	}

	private NbContractVO bindContract(HttpServletRequest request) {
		NbContractVO vo = new NbContractVO();
		vo.setContNo(CmmUtil.trim(request.getParameter("contNo")));
		vo.setProdCd(CmmUtil.trim(request.getParameter("prodCd")));
		vo.setContractorNo(CmmUtil.trim(request.getParameter("contractorNo")));
		vo.setInsuredNo(CmmUtil.trim(request.getParameter("insuredNo")));
		vo.setInsuredNm(CmmUtil.trim(request.getParameter("insuredNm")));
		vo.setJuminNo(CmmUtil.trim(request.getParameter("juminNo")));
		vo.setBirthDt(CmmUtil.onlyNumber(request.getParameter("birthDt")));
		vo.setSexCd(CmmUtil.trim(request.getParameter("sexCd")));
		vo.setJobCd(CmmUtil.trim(request.getParameter("jobCd")));
		vo.setJobGrade(CmmUtil.trim(request.getParameter("jobGrade")));
		vo.setHeightCm(CmmUtil.onlyNumber(request.getParameter("heightCm")));
		vo.setWeightKg(CmmUtil.onlyNumber(request.getParameter("weightKg")));
		vo.setSmokeYn(CmmUtil.trim(request.getParameter("smokeYn")));
		vo.setDrinkCd(CmmUtil.trim(request.getParameter("drinkCd")));
		vo.setForeignYn(CmmUtil.trim(request.getParameter("foreignYn")));
		vo.setVisaCd(CmmUtil.trim(request.getParameter("visaCd")));
		vo.setAnnualIncome(CmmUtil.onlyNumber(request.getParameter("annualIncome")));
		vo.setSumAssured(CmmUtil.onlyNumber(request.getParameter("sumAssured")));
		vo.setPremium(CmmUtil.onlyNumber(request.getParameter("premium")));
		vo.setPayCycleCd(CmmUtil.trim(request.getParameter("payCycleCd")));
		vo.setPayTermYy(CmmUtil.onlyNumber(request.getParameter("payTermYy")));
		vo.setInsTermYy(CmmUtil.onlyNumber(request.getParameter("insTermYy")));
		vo.setContDt(CmmUtil.onlyNumber(request.getParameter("contDt")));
		vo.setStatCd(CmmUtil.trim(request.getParameter("statCd")));
		vo.setUwResultCd(CmmUtil.trim(request.getParameter("uwResultCd")));
		vo.setUwGradeCd(CmmUtil.trim(request.getParameter("uwGradeCd")));
		vo.setExtraRate(CmmUtil.onlyNumber(request.getParameter("extraRate")));
		vo.setChannelCd(CmmUtil.trim(request.getParameter("channelCd")));
		vo.setAgentCd(CmmUtil.trim(request.getParameter("agentCd")));
		vo.setBranchCd(CmmUtil.trim(request.getParameter("branchCd")));
		vo.setDueBirthDt(CmmUtil.onlyNumber(request.getParameter("dueBirthDt")));
		vo.setAnnuityStartAge(CmmUtil.onlyNumber(request.getParameter("annuityStartAge")));
		if (CmmUtil.isEmpty(vo.getBirthDt()) && !CmmUtil.isEmpty(vo.getJuminNo())) {
			vo.setBirthDt(CmmUtil.getBirthFromJumin(vo.getJuminNo()));
		}
		if (CmmUtil.isEmpty(vo.getSexCd()) && !CmmUtil.isEmpty(vo.getJuminNo())) {
			vo.setSexCd(CmmUtil.getSexFromJumin(vo.getJuminNo()));
		}
		return vo;
	}

	/**
	 * 청약 업무 검증 (상품 가입조건)
	 */
	private String validateContractBiz(NbContractVO vo) {
		if (!CmmUtil.isValidJumin(vo.getJuminNo())) {
			return "주민등록번호가 올바르지 않습니다.";
		}
		if (!CmmUtil.getBirthFromJumin(vo.getJuminNo()).equals(vo.getBirthDt())) {
			return "주민등록번호와 생년월일이 일치하지 않습니다.";
		}
		if (CmmUtil.toLong(vo.getSumAssured()) <= 0) {
			return "가입금액을 입력하세요.";
		}
		if ("Y".equals(vo.getForeignYn()) && CmmUtil.isEmpty(vo.getVisaCd())) {
			return "외국인은 체류자격을 입력하세요.";
		}
		if (vo.getContDt().compareTo(CmmUtil.getToday()) > 0) {
			return "청약일은 오늘 이후일 수 없습니다.";
		}
		return null;
	}

	/**
	 * 청약 입력값 검증. 오류 메시지 반환, 정상이면 null
	 */
	private String validateContract(NbContractVO vo) {
		if (CmmUtil.getByteLength(vo.getContNo()) > 14) {
			return "청약번호은(는) 14byte 이내로 입력하세요.";
		}
		if (CmmUtil.isEmpty(vo.getProdCd())) {
			return "상품코드을(를) 입력하세요.";
		}
		if (CmmUtil.getByteLength(vo.getProdCd()) > 5) {
			return "상품코드은(는) 5byte 이내로 입력하세요.";
		}
		if (CmmUtil.getByteLength(vo.getContractorNo()) > 10) {
			return "계약자고객번호은(는) 10byte 이내로 입력하세요.";
		}
		if (CmmUtil.getByteLength(vo.getInsuredNo()) > 10) {
			return "피보험자고객번호은(는) 10byte 이내로 입력하세요.";
		}
		if (CmmUtil.isEmpty(vo.getInsuredNm())) {
			return "피보험자명을(를) 입력하세요.";
		}
		if (CmmUtil.getByteLength(vo.getInsuredNm()) > 50) {
			return "피보험자명은(는) 50byte 이내로 입력하세요.";
		}
		if (CmmUtil.getByteLength(vo.getJuminNo()) > 14) {
			return "피보험자주민번호은(는) 14byte 이내로 입력하세요.";
		}
		if (CmmUtil.isEmpty(vo.getBirthDt())) {
			return "생년월일을(를) 입력하세요.";
		}
		if (!CmmUtil.isEmpty(vo.getBirthDt()) && !CmmUtil.isValidDate(vo.getBirthDt())) {
			return "생년월일 날짜 형식 오류 : " + vo.getBirthDt();
		}
		if (CmmUtil.isEmpty(vo.getSexCd())) {
			return "성별을(를) 입력하세요.";
		}
		if (CmmUtil.getByteLength(vo.getJobCd()) > 6) {
			return "직업코드은(는) 6byte 이내로 입력하세요.";
		}
		if (!CmmUtil.isEmpty(vo.getHeightCm()) && vo.getHeightCm().length() > 5) {
			return "키 자릿수 초과";
		}
		if (!CmmUtil.isEmpty(vo.getWeightKg()) && vo.getWeightKg().length() > 5) {
			return "몸무게 자릿수 초과";
		}
		if (!CmmUtil.isEmpty(vo.getSmokeYn()) && !"Y".equals(vo.getSmokeYn()) && !"N".equals(vo.getSmokeYn())) {
			return "흡연여부은(는) Y/N 만 가능합니다.";
		}
		if (!CmmUtil.isEmpty(vo.getForeignYn()) && !"Y".equals(vo.getForeignYn()) && !"N".equals(vo.getForeignYn())) {
			return "외국인여부은(는) Y/N 만 가능합니다.";
		}
		if (CmmUtil.getByteLength(vo.getVisaCd()) > 4) {
			return "체류자격은(는) 4byte 이내로 입력하세요.";
		}
		if (!CmmUtil.isEmpty(vo.getAnnualIncome()) && vo.getAnnualIncome().length() > 10) {
			return "연소득 자릿수 초과";
		}
		if (!CmmUtil.isEmpty(vo.getSumAssured()) && vo.getSumAssured().length() > 15) {
			return "주계약가입금액 자릿수 초과";
		}
		if (!CmmUtil.isEmpty(vo.getPremium()) && vo.getPremium().length() > 12) {
			return "합계보험료 자릿수 초과";
		}
		if (!CmmUtil.isEmpty(vo.getPayTermYy()) && vo.getPayTermYy().length() > 3) {
			return "납입기간 자릿수 초과";
		}
		if (!CmmUtil.isEmpty(vo.getInsTermYy()) && vo.getInsTermYy().length() > 3) {
			return "보험기간 자릿수 초과";
		}
		if (!CmmUtil.isEmpty(vo.getContDt()) && !CmmUtil.isValidDate(vo.getContDt())) {
			return "청약일 날짜 형식 오류 : " + vo.getContDt();
		}
		if (!CmmUtil.isEmpty(vo.getExtraRate()) && vo.getExtraRate().length() > 5) {
			return "할증률 자릿수 초과";
		}
		if (CmmUtil.getByteLength(vo.getAgentCd()) > 8) {
			return "설계사코드은(는) 8byte 이내로 입력하세요.";
		}
		if (CmmUtil.getByteLength(vo.getBranchCd()) > 6) {
			return "지점코드은(는) 6byte 이내로 입력하세요.";
		}
		if (!CmmUtil.isEmpty(vo.getDueBirthDt()) && !CmmUtil.isValidDate(vo.getDueBirthDt())) {
			return "출산예정일 날짜 형식 오류 : " + vo.getDueBirthDt();
		}
		if (!CmmUtil.isEmpty(vo.getAnnuityStartAge()) && vo.getAnnuityStartAge().length() > 3) {
			return "연금개시나이 자릿수 초과";
		}
		return null;
	}


	/* ----------------------------------------------------------------------
	 * 청약특약 (cmd=riderList / riderSave / riderDelete)
	 * ---------------------------------------------------------------------- */

	/**
	 * 청약특약 목록
	 */
	private String riderList(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		if (CmmUtil.isEmpty(contNo)) {
			model.addAttribute("message", "청약번호가 없습니다.");
			return VIEW_ERROR;
		}
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setSearchCondition("0");
		searchVO.setSearchKeyword(contNo);
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(9999);
		List<?> list = nbRiderService.selectNbRiderList(searchVO);
		model.addAttribute("riderList", list);
		model.addAttribute("contNo", contNo);
		return VIEW_DETAIL;
	}

	/**
	 * 청약특약 저장 (화면 그리드 다건, rowStatus I/U/D)
	 */
	private String riderSave(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		NbContractVO cont = getContractForUpdate(contNo, model);
		if (cont == null) {
			return VIEW_ERROR;
		}
		String[] rowStatus = request.getParameterValues("rowStatus");
		if (rowStatus == null || rowStatus.length == 0) {
			model.addAttribute("message", "저장할 청약특약 데이터가 없습니다.");
			return VIEW_ERROR;
		}

		int insCnt = 0;
		int updCnt = 0;
		int delCnt = 0;
		for (int i = 0; i < rowStatus.length; i++) {
			NbRiderVO vo = new NbRiderVO();
			vo.setContNo(contNo);
			vo.setRiderSeq(getParam(request, "riderSeq", i));
			vo.setRiderCd(getParam(request, "riderCd", i));
			vo.setRiderNm(getParam(request, "riderNm", i));
			vo.setRiderTypeCd(getParam(request, "riderTypeCd", i));
			vo.setRiderSumAssured(getParam(request, "riderSumAssured", i));
			vo.setRiderPremium(getParam(request, "riderPremium", i));
			vo.setInsTermYy(getParam(request, "insTermYy", i));
			vo.setPayTermYy(getParam(request, "payTermYy", i));
			vo.setStatCd(getParam(request, "statCd", i));
			vo.setRegId(loginVO.getUserId());
			vo.setUpdId(loginVO.getUserId());

			if ("D".equals(rowStatus[i])) {
				nbRiderService.deleteNbRider(vo);
				delCnt++;
				continue;
			}
			String err = validateRider(vo);
			if (err != null) {
				model.addAttribute("message", "청약특약 " + (i + 1) + "행 : " + err);
				return VIEW_ERROR;
			}
			if ("I".equals(rowStatus[i])) {
				nbRiderService.insertNbRider(vo);
				insCnt++;
			} else if ("U".equals(rowStatus[i])) {
				nbRiderService.updateNbRider(vo);
				updCnt++;
			}
		}
		LOGGER.info("riderSave contNo=" + contNo + " I/U/D=" + insCnt + "/" + updCnt + "/" + delCnt + " by " + loginVO.getUserId());
		model.addAttribute("message", "청약특약 저장되었습니다. (등록 " + insCnt + ", 수정 " + updCnt + ", 삭제 " + delCnt + ")");
		return "forward:/nb/contract.do?cmd=detail&contNo=" + contNo;
	}

	/**
	 * 청약특약 단건 삭제
	 */
	private String riderDelete(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		NbContractVO cont = getContractForUpdate(contNo, model);
		if (cont == null) {
			return VIEW_ERROR;
		}
		NbRiderVO vo = new NbRiderVO();
		vo.setContNo(contNo);
		vo.setRiderSeq(CmmUtil.onlyNumber(request.getParameter("riderSeq")));
		nbRiderService.deleteNbRider(vo);
		model.addAttribute("message", "청약특약 삭제되었습니다.");
		return "forward:/nb/contract.do?cmd=detail&contNo=" + contNo;
	}

	/**
	 * 청약특약 단건 상세 (팝업)
	 */
	private String riderDetail(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		NbRiderVO vo = new NbRiderVO();
		vo.setContNo(CmmUtil.nvl(request.getParameter("contNo")));
		vo.setRiderSeq(CmmUtil.onlyNumber(request.getParameter("riderSeq")));
		model.addAttribute("rider", nbRiderService.selectNbRider(vo));
		model.addAttribute("contNo", vo.getContNo());
		return VIEW_DETAIL;
	}

	/**
	 * 청약특약 엑셀 다운로드
	 */
	private void riderExcel(HttpServletRequest request, HttpServletResponse response, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setSearchCondition("0");
		searchVO.setSearchKeyword(contNo);
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(9999);
		List<?> list = nbRiderService.selectNbRiderList(searchVO);

		response.setContentType("application/vnd.ms-excel");
		response.setHeader("Content-Disposition", "attachment; filename=\"rider_" + contNo + ".xls\"");
		HSSFWorkbook wb = new HSSFWorkbook();
		Sheet sheet = wb.createSheet("청약특약");
		Row head = sheet.createRow(0);
		head.createCell(0).setCellValue("청약번호");
		head.createCell(1).setCellValue("특약순번");
		head.createCell(2).setCellValue("특약코드");
		head.createCell(3).setCellValue("특약명");
		head.createCell(4).setCellValue("특약유형");
		head.createCell(5).setCellValue("특약가입금액");
		head.createCell(6).setCellValue("특약보험료");
		head.createCell(7).setCellValue("보험기간");
		head.createCell(8).setCellValue("납입기간");
		head.createCell(9).setCellValue("상태");
		int r = 1;
		for (Object o : list) {
			Map<?, ?> m = (Map<?, ?>) o;
			Row row = sheet.createRow(r++);
			row.createCell(0).setCellValue(CmmUtil.nvl(m.get("contNo")));
			row.createCell(1).setCellValue(CmmUtil.nvl(m.get("riderSeq")));
			row.createCell(2).setCellValue(CmmUtil.nvl(m.get("riderCd")));
			row.createCell(3).setCellValue(CmmUtil.nvl(m.get("riderNm")));
			row.createCell(4).setCellValue(CmmUtil.nvl(m.get("riderTypeCd")));
			row.createCell(5).setCellValue(CmmUtil.nvl(m.get("riderSumAssured")));
			row.createCell(6).setCellValue(CmmUtil.nvl(m.get("riderPremium")));
			row.createCell(7).setCellValue(CmmUtil.nvl(m.get("insTermYy")));
			row.createCell(8).setCellValue(CmmUtil.nvl(m.get("payTermYy")));
			row.createCell(9).setCellValue(CmmUtil.nvl(m.get("statCd")));
		}
		wb.write(response.getOutputStream());
		wb.close();
	}

	/**
	 * 청약특약 입력값 검증. 오류 메시지 반환, 정상이면 null
	 */
	private String validateRider(NbRiderVO vo) {
		if (!CmmUtil.isEmpty(vo.getRiderSeq()) && vo.getRiderSeq().length() > 3) {
			return "특약순번 자릿수 초과";
		}
		if (CmmUtil.isEmpty(vo.getRiderCd())) {
			return "특약코드을(를) 입력하세요.";
		}
		if (CmmUtil.getByteLength(vo.getRiderCd()) > 6) {
			return "특약코드은(는) 6byte 이내로 입력하세요.";
		}
		if (CmmUtil.getByteLength(vo.getRiderNm()) > 100) {
			return "특약명은(는) 100byte 이내로 입력하세요.";
		}
		if (!CmmUtil.isEmpty(vo.getRiderSumAssured()) && vo.getRiderSumAssured().length() > 15) {
			return "특약가입금액 자릿수 초과";
		}
		if (!CmmUtil.isEmpty(vo.getRiderPremium()) && vo.getRiderPremium().length() > 12) {
			return "특약보험료 자릿수 초과";
		}
		if (!CmmUtil.isEmpty(vo.getInsTermYy()) && vo.getInsTermYy().length() > 3) {
			return "보험기간 자릿수 초과";
		}
		if (!CmmUtil.isEmpty(vo.getPayTermYy()) && vo.getPayTermYy().length() > 3) {
			return "납입기간 자릿수 초과";
		}
		return null;
	}


	/* ----------------------------------------------------------------------
	 * 고지사항 (cmd=discList / discSave / discDelete)
	 * ---------------------------------------------------------------------- */

	/**
	 * 고지사항 목록
	 */
	private String discList(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		if (CmmUtil.isEmpty(contNo)) {
			model.addAttribute("message", "청약번호가 없습니다.");
			return VIEW_ERROR;
		}
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setSearchCondition("0");
		searchVO.setSearchKeyword(contNo);
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(9999);
		List<?> list = nbDisclosureService.selectNbDisclosureList(searchVO);
		model.addAttribute("discList", list);
		model.addAttribute("contNo", contNo);
		return VIEW_DETAIL;
	}

	/**
	 * 고지사항 저장 (화면 그리드 다건, rowStatus I/U/D)
	 */
	private String discSave(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		NbContractVO cont = getContractForUpdate(contNo, model);
		if (cont == null) {
			return VIEW_ERROR;
		}
		String[] rowStatus = request.getParameterValues("rowStatus");
		if (rowStatus == null || rowStatus.length == 0) {
			model.addAttribute("message", "저장할 고지사항 데이터가 없습니다.");
			return VIEW_ERROR;
		}

		int insCnt = 0;
		int updCnt = 0;
		int delCnt = 0;
		for (int i = 0; i < rowStatus.length; i++) {
			NbDisclosureVO vo = new NbDisclosureVO();
			vo.setContNo(contNo);
			vo.setDiscSeq(getParam(request, "discSeq", i));
			vo.setDiscItemCd(getParam(request, "discItemCd", i));
			vo.setAnswerYn(getParam(request, "answerYn", i));
			vo.setDiseaseCd(getParam(request, "diseaseCd", i));
			vo.setDiseaseNm(getParam(request, "diseaseNm", i));
			vo.setDiagDt(getParam(request, "diagDt", i));
			vo.setTreatEndDt(getParam(request, "treatEndDt", i));
			vo.setHospitalDays(getParam(request, "hospitalDays", i));
			vo.setSurgeryYn(getParam(request, "surgeryYn", i));
			vo.setMedicineYn(getParam(request, "medicineYn", i));
			vo.setRecurYn(getParam(request, "recurYn", i));
			vo.setDetailCn(getParam(request, "detailCn", i));
			vo.setRegId(loginVO.getUserId());
			vo.setUpdId(loginVO.getUserId());

			if ("D".equals(rowStatus[i])) {
				nbDisclosureService.deleteNbDisclosure(vo);
				delCnt++;
				continue;
			}
			String err = validateDisclosure(vo);
			if (err != null) {
				model.addAttribute("message", "고지사항 " + (i + 1) + "행 : " + err);
				return VIEW_ERROR;
			}
			if ("I".equals(rowStatus[i])) {
				nbDisclosureService.insertNbDisclosure(vo);
				insCnt++;
			} else if ("U".equals(rowStatus[i])) {
				nbDisclosureService.updateNbDisclosure(vo);
				updCnt++;
			}
		}
		LOGGER.info("discSave contNo=" + contNo + " I/U/D=" + insCnt + "/" + updCnt + "/" + delCnt + " by " + loginVO.getUserId());
		model.addAttribute("message", "고지사항 저장되었습니다. (등록 " + insCnt + ", 수정 " + updCnt + ", 삭제 " + delCnt + ")");
		return "forward:/nb/contract.do?cmd=detail&contNo=" + contNo;
	}

	/**
	 * 고지사항 단건 삭제
	 */
	private String discDelete(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		NbContractVO cont = getContractForUpdate(contNo, model);
		if (cont == null) {
			return VIEW_ERROR;
		}
		NbDisclosureVO vo = new NbDisclosureVO();
		vo.setContNo(contNo);
		vo.setDiscSeq(CmmUtil.onlyNumber(request.getParameter("discSeq")));
		nbDisclosureService.deleteNbDisclosure(vo);
		model.addAttribute("message", "고지사항 삭제되었습니다.");
		return "forward:/nb/contract.do?cmd=detail&contNo=" + contNo;
	}

	/**
	 * 고지사항 단건 상세 (팝업)
	 */
	private String discDetail(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		NbDisclosureVO vo = new NbDisclosureVO();
		vo.setContNo(CmmUtil.nvl(request.getParameter("contNo")));
		vo.setDiscSeq(CmmUtil.onlyNumber(request.getParameter("discSeq")));
		model.addAttribute("disc", nbDisclosureService.selectNbDisclosure(vo));
		model.addAttribute("contNo", vo.getContNo());
		return VIEW_DETAIL;
	}

	/**
	 * 고지사항 엑셀 다운로드
	 */
	private void discExcel(HttpServletRequest request, HttpServletResponse response, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setSearchCondition("0");
		searchVO.setSearchKeyword(contNo);
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(9999);
		List<?> list = nbDisclosureService.selectNbDisclosureList(searchVO);

		response.setContentType("application/vnd.ms-excel");
		response.setHeader("Content-Disposition", "attachment; filename=\"disc_" + contNo + ".xls\"");
		HSSFWorkbook wb = new HSSFWorkbook();
		Sheet sheet = wb.createSheet("고지사항");
		Row head = sheet.createRow(0);
		head.createCell(0).setCellValue("청약번호");
		head.createCell(1).setCellValue("고지순번");
		head.createCell(2).setCellValue("고지항목");
		head.createCell(3).setCellValue("해당여부");
		head.createCell(4).setCellValue("질병코드");
		head.createCell(5).setCellValue("질병명");
		head.createCell(6).setCellValue("진단일");
		head.createCell(7).setCellValue("치료종료일");
		head.createCell(8).setCellValue("입원일수");
		head.createCell(9).setCellValue("수술여부");
		head.createCell(10).setCellValue("투약여부");
		head.createCell(11).setCellValue("재발여부");
		head.createCell(12).setCellValue("상세내용");
		int r = 1;
		for (Object o : list) {
			Map<?, ?> m = (Map<?, ?>) o;
			Row row = sheet.createRow(r++);
			row.createCell(0).setCellValue(CmmUtil.nvl(m.get("contNo")));
			row.createCell(1).setCellValue(CmmUtil.nvl(m.get("discSeq")));
			row.createCell(2).setCellValue(CmmUtil.nvl(m.get("discItemCd")));
			row.createCell(3).setCellValue(CmmUtil.nvl(m.get("answerYn")));
			row.createCell(4).setCellValue(CmmUtil.nvl(m.get("diseaseCd")));
			row.createCell(5).setCellValue(CmmUtil.nvl(m.get("diseaseNm")));
			row.createCell(6).setCellValue(CmmUtil.nvl(m.get("diagDt")));
			row.createCell(7).setCellValue(CmmUtil.nvl(m.get("treatEndDt")));
			row.createCell(8).setCellValue(CmmUtil.nvl(m.get("hospitalDays")));
			row.createCell(9).setCellValue(CmmUtil.nvl(m.get("surgeryYn")));
			row.createCell(10).setCellValue(CmmUtil.nvl(m.get("medicineYn")));
			row.createCell(11).setCellValue(CmmUtil.nvl(m.get("recurYn")));
			row.createCell(12).setCellValue(CmmUtil.nvl(m.get("detailCn")));
		}
		wb.write(response.getOutputStream());
		wb.close();
	}

	/**
	 * 고지사항 입력값 검증. 오류 메시지 반환, 정상이면 null
	 */
	private String validateDisclosure(NbDisclosureVO vo) {
		if (!CmmUtil.isEmpty(vo.getDiscSeq()) && vo.getDiscSeq().length() > 3) {
			return "고지순번 자릿수 초과";
		}
		if (CmmUtil.isEmpty(vo.getDiscItemCd())) {
			return "고지항목을(를) 입력하세요.";
		}
		if (CmmUtil.getByteLength(vo.getDiscItemCd()) > 3) {
			return "고지항목은(는) 3byte 이내로 입력하세요.";
		}
		if (!CmmUtil.isEmpty(vo.getAnswerYn()) && !"Y".equals(vo.getAnswerYn()) && !"N".equals(vo.getAnswerYn())) {
			return "해당여부은(는) Y/N 만 가능합니다.";
		}
		if (CmmUtil.getByteLength(vo.getDiseaseCd()) > 6) {
			return "질병코드은(는) 6byte 이내로 입력하세요.";
		}
		if (CmmUtil.getByteLength(vo.getDiseaseNm()) > 100) {
			return "질병명은(는) 100byte 이내로 입력하세요.";
		}
		if (!CmmUtil.isEmpty(vo.getDiagDt()) && !CmmUtil.isValidDate(vo.getDiagDt())) {
			return "진단일 날짜 형식 오류 : " + vo.getDiagDt();
		}
		if (!CmmUtil.isEmpty(vo.getTreatEndDt()) && !CmmUtil.isValidDate(vo.getTreatEndDt())) {
			return "치료종료일 날짜 형식 오류 : " + vo.getTreatEndDt();
		}
		if (!CmmUtil.isEmpty(vo.getHospitalDays()) && vo.getHospitalDays().length() > 4) {
			return "입원일수 자릿수 초과";
		}
		if (!CmmUtil.isEmpty(vo.getSurgeryYn()) && !"Y".equals(vo.getSurgeryYn()) && !"N".equals(vo.getSurgeryYn())) {
			return "수술여부은(는) Y/N 만 가능합니다.";
		}
		if (!CmmUtil.isEmpty(vo.getMedicineYn()) && !"Y".equals(vo.getMedicineYn()) && !"N".equals(vo.getMedicineYn())) {
			return "투약여부은(는) Y/N 만 가능합니다.";
		}
		if (!CmmUtil.isEmpty(vo.getRecurYn()) && !"Y".equals(vo.getRecurYn()) && !"N".equals(vo.getRecurYn())) {
			return "재발여부은(는) Y/N 만 가능합니다.";
		}
		if (CmmUtil.getByteLength(vo.getDetailCn()) > 1000) {
			return "상세내용은(는) 1000byte 이내로 입력하세요.";
		}
		return null;
	}


	/* ----------------------------------------------------------------------
	 * 피보험자 (cmd=insuredList / insuredSave / insuredDelete)
	 * ---------------------------------------------------------------------- */

	/**
	 * 피보험자 목록
	 */
	private String insuredList(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		if (CmmUtil.isEmpty(contNo)) {
			model.addAttribute("message", "청약번호가 없습니다.");
			return VIEW_ERROR;
		}
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setSearchCondition("0");
		searchVO.setSearchKeyword(contNo);
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(9999);
		List<?> list = nbInsuredService.selectNbInsuredList(searchVO);
		model.addAttribute("insuredList", list);
		model.addAttribute("contNo", contNo);
		return VIEW_DETAIL;
	}

	/**
	 * 피보험자 저장 (화면 그리드 다건, rowStatus I/U/D)
	 */
	private String insuredSave(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		NbContractVO cont = getContractForUpdate(contNo, model);
		if (cont == null) {
			return VIEW_ERROR;
		}
		String[] rowStatus = request.getParameterValues("rowStatus");
		if (rowStatus == null || rowStatus.length == 0) {
			model.addAttribute("message", "저장할 피보험자 데이터가 없습니다.");
			return VIEW_ERROR;
		}

		int insCnt = 0;
		int updCnt = 0;
		int delCnt = 0;
		for (int i = 0; i < rowStatus.length; i++) {
			NbInsuredVO vo = new NbInsuredVO();
			vo.setContNo(contNo);
			vo.setInsuredSeq(getParam(request, "insuredSeq", i));
			vo.setCustNo(getParam(request, "custNo", i));
			vo.setRelCd(getParam(request, "relCd", i));
			vo.setInsuredTypeCd(getParam(request, "insuredTypeCd", i));
			vo.setJobCd(getParam(request, "jobCd", i));
			vo.setJobGrade(getParam(request, "jobGrade", i));
			vo.setRegId(loginVO.getUserId());
			vo.setUpdId(loginVO.getUserId());

			if ("D".equals(rowStatus[i])) {
				nbInsuredService.deleteNbInsured(vo);
				delCnt++;
				continue;
			}
			String err = validateInsured(vo);
			if (err != null) {
				model.addAttribute("message", "피보험자 " + (i + 1) + "행 : " + err);
				return VIEW_ERROR;
			}
			if ("I".equals(rowStatus[i])) {
				nbInsuredService.insertNbInsured(vo);
				insCnt++;
			} else if ("U".equals(rowStatus[i])) {
				nbInsuredService.updateNbInsured(vo);
				updCnt++;
			}
		}
		LOGGER.info("insuredSave contNo=" + contNo + " I/U/D=" + insCnt + "/" + updCnt + "/" + delCnt + " by " + loginVO.getUserId());
		model.addAttribute("message", "피보험자 저장되었습니다. (등록 " + insCnt + ", 수정 " + updCnt + ", 삭제 " + delCnt + ")");
		return "forward:/nb/contract.do?cmd=detail&contNo=" + contNo;
	}

	/**
	 * 피보험자 단건 삭제
	 */
	private String insuredDelete(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		NbContractVO cont = getContractForUpdate(contNo, model);
		if (cont == null) {
			return VIEW_ERROR;
		}
		NbInsuredVO vo = new NbInsuredVO();
		vo.setContNo(contNo);
		vo.setInsuredSeq(CmmUtil.onlyNumber(request.getParameter("insuredSeq")));
		nbInsuredService.deleteNbInsured(vo);
		model.addAttribute("message", "피보험자 삭제되었습니다.");
		return "forward:/nb/contract.do?cmd=detail&contNo=" + contNo;
	}

	/**
	 * 피보험자 단건 상세 (팝업)
	 */
	private String insuredDetail(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		NbInsuredVO vo = new NbInsuredVO();
		vo.setContNo(CmmUtil.nvl(request.getParameter("contNo")));
		vo.setInsuredSeq(CmmUtil.onlyNumber(request.getParameter("insuredSeq")));
		model.addAttribute("insured", nbInsuredService.selectNbInsured(vo));
		model.addAttribute("contNo", vo.getContNo());
		return VIEW_DETAIL;
	}

	/**
	 * 피보험자 엑셀 다운로드
	 */
	private void insuredExcel(HttpServletRequest request, HttpServletResponse response, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setSearchCondition("0");
		searchVO.setSearchKeyword(contNo);
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(9999);
		List<?> list = nbInsuredService.selectNbInsuredList(searchVO);

		response.setContentType("application/vnd.ms-excel");
		response.setHeader("Content-Disposition", "attachment; filename=\"insured_" + contNo + ".xls\"");
		HSSFWorkbook wb = new HSSFWorkbook();
		Sheet sheet = wb.createSheet("피보험자");
		Row head = sheet.createRow(0);
		head.createCell(0).setCellValue("청약번호");
		head.createCell(1).setCellValue("피보험자순번");
		head.createCell(2).setCellValue("고객번호");
		head.createCell(3).setCellValue("계약자와의관계");
		head.createCell(4).setCellValue("피보험자유형");
		head.createCell(5).setCellValue("직업코드");
		head.createCell(6).setCellValue("직업위험등급");
		int r = 1;
		for (Object o : list) {
			Map<?, ?> m = (Map<?, ?>) o;
			Row row = sheet.createRow(r++);
			row.createCell(0).setCellValue(CmmUtil.nvl(m.get("contNo")));
			row.createCell(1).setCellValue(CmmUtil.nvl(m.get("insuredSeq")));
			row.createCell(2).setCellValue(CmmUtil.nvl(m.get("custNo")));
			row.createCell(3).setCellValue(CmmUtil.nvl(m.get("relCd")));
			row.createCell(4).setCellValue(CmmUtil.nvl(m.get("insuredTypeCd")));
			row.createCell(5).setCellValue(CmmUtil.nvl(m.get("jobCd")));
			row.createCell(6).setCellValue(CmmUtil.nvl(m.get("jobGrade")));
		}
		wb.write(response.getOutputStream());
		wb.close();
	}

	/**
	 * 피보험자 입력값 검증. 오류 메시지 반환, 정상이면 null
	 */
	private String validateInsured(NbInsuredVO vo) {
		if (!CmmUtil.isEmpty(vo.getInsuredSeq()) && vo.getInsuredSeq().length() > 3) {
			return "피보험자순번 자릿수 초과";
		}
		if (CmmUtil.getByteLength(vo.getCustNo()) > 10) {
			return "고객번호은(는) 10byte 이내로 입력하세요.";
		}
		if (CmmUtil.getByteLength(vo.getJobCd()) > 6) {
			return "직업코드은(는) 6byte 이내로 입력하세요.";
		}
		return null;
	}


	/* ----------------------------------------------------------------------
	 * 수익자 (cmd=benefList / benefSave / benefDelete)
	 * ---------------------------------------------------------------------- */

	/**
	 * 수익자 목록
	 */
	private String benefList(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		if (CmmUtil.isEmpty(contNo)) {
			model.addAttribute("message", "청약번호가 없습니다.");
			return VIEW_ERROR;
		}
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setSearchCondition("0");
		searchVO.setSearchKeyword(contNo);
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(9999);
		List<?> list = nbBeneficiaryService.selectNbBeneficiaryList(searchVO);
		model.addAttribute("benefList", list);
		model.addAttribute("contNo", contNo);
		return VIEW_DETAIL;
	}

	/**
	 * 수익자 저장 (화면 그리드 다건, rowStatus I/U/D)
	 */
	private String benefSave(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		NbContractVO cont = getContractForUpdate(contNo, model);
		if (cont == null) {
			return VIEW_ERROR;
		}
		String[] rowStatus = request.getParameterValues("rowStatus");
		if (rowStatus == null || rowStatus.length == 0) {
			model.addAttribute("message", "저장할 수익자 데이터가 없습니다.");
			return VIEW_ERROR;
		}

		int insCnt = 0;
		int updCnt = 0;
		int delCnt = 0;
		for (int i = 0; i < rowStatus.length; i++) {
			NbBeneficiaryVO vo = new NbBeneficiaryVO();
			vo.setContNo(contNo);
			vo.setBenefSeq(getParam(request, "benefSeq", i));
			vo.setBenefTypeCd(getParam(request, "benefTypeCd", i));
			vo.setCustNo(getParam(request, "custNo", i));
			vo.setBenefNm(getParam(request, "benefNm", i));
			vo.setRelCd(getParam(request, "relCd", i));
			vo.setShareRate(getParam(request, "shareRate", i));
			vo.setLegalHeirYn(getParam(request, "legalHeirYn", i));
			vo.setRegId(loginVO.getUserId());
			vo.setUpdId(loginVO.getUserId());

			if ("D".equals(rowStatus[i])) {
				nbBeneficiaryService.deleteNbBeneficiary(vo);
				delCnt++;
				continue;
			}
			String err = validateBeneficiary(vo);
			if (err != null) {
				model.addAttribute("message", "수익자 " + (i + 1) + "행 : " + err);
				return VIEW_ERROR;
			}
			if ("I".equals(rowStatus[i])) {
				nbBeneficiaryService.insertNbBeneficiary(vo);
				insCnt++;
			} else if ("U".equals(rowStatus[i])) {
				nbBeneficiaryService.updateNbBeneficiary(vo);
				updCnt++;
			}
		}
		LOGGER.info("benefSave contNo=" + contNo + " I/U/D=" + insCnt + "/" + updCnt + "/" + delCnt + " by " + loginVO.getUserId());
		model.addAttribute("message", "수익자 저장되었습니다. (등록 " + insCnt + ", 수정 " + updCnt + ", 삭제 " + delCnt + ")");
		return "forward:/nb/contract.do?cmd=detail&contNo=" + contNo;
	}

	/**
	 * 수익자 단건 삭제
	 */
	private String benefDelete(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		NbContractVO cont = getContractForUpdate(contNo, model);
		if (cont == null) {
			return VIEW_ERROR;
		}
		NbBeneficiaryVO vo = new NbBeneficiaryVO();
		vo.setContNo(contNo);
		vo.setBenefSeq(CmmUtil.onlyNumber(request.getParameter("benefSeq")));
		nbBeneficiaryService.deleteNbBeneficiary(vo);
		model.addAttribute("message", "수익자 삭제되었습니다.");
		return "forward:/nb/contract.do?cmd=detail&contNo=" + contNo;
	}

	/**
	 * 수익자 단건 상세 (팝업)
	 */
	private String benefDetail(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		NbBeneficiaryVO vo = new NbBeneficiaryVO();
		vo.setContNo(CmmUtil.nvl(request.getParameter("contNo")));
		vo.setBenefSeq(CmmUtil.onlyNumber(request.getParameter("benefSeq")));
		model.addAttribute("benef", nbBeneficiaryService.selectNbBeneficiary(vo));
		model.addAttribute("contNo", vo.getContNo());
		return VIEW_DETAIL;
	}

	/**
	 * 수익자 엑셀 다운로드
	 */
	private void benefExcel(HttpServletRequest request, HttpServletResponse response, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setSearchCondition("0");
		searchVO.setSearchKeyword(contNo);
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(9999);
		List<?> list = nbBeneficiaryService.selectNbBeneficiaryList(searchVO);

		response.setContentType("application/vnd.ms-excel");
		response.setHeader("Content-Disposition", "attachment; filename=\"benef_" + contNo + ".xls\"");
		HSSFWorkbook wb = new HSSFWorkbook();
		Sheet sheet = wb.createSheet("수익자");
		Row head = sheet.createRow(0);
		head.createCell(0).setCellValue("청약번호");
		head.createCell(1).setCellValue("수익자순번");
		head.createCell(2).setCellValue("수익자유형");
		head.createCell(3).setCellValue("고객번호");
		head.createCell(4).setCellValue("수익자명");
		head.createCell(5).setCellValue("관계");
		head.createCell(6).setCellValue("지분율");
		head.createCell(7).setCellValue("법정상속인여부");
		int r = 1;
		for (Object o : list) {
			Map<?, ?> m = (Map<?, ?>) o;
			Row row = sheet.createRow(r++);
			row.createCell(0).setCellValue(CmmUtil.nvl(m.get("contNo")));
			row.createCell(1).setCellValue(CmmUtil.nvl(m.get("benefSeq")));
			row.createCell(2).setCellValue(CmmUtil.nvl(m.get("benefTypeCd")));
			row.createCell(3).setCellValue(CmmUtil.nvl(m.get("custNo")));
			row.createCell(4).setCellValue(CmmUtil.nvl(m.get("benefNm")));
			row.createCell(5).setCellValue(CmmUtil.nvl(m.get("relCd")));
			row.createCell(6).setCellValue(CmmUtil.nvl(m.get("shareRate")));
			row.createCell(7).setCellValue(CmmUtil.nvl(m.get("legalHeirYn")));
		}
		wb.write(response.getOutputStream());
		wb.close();
	}

	/**
	 * 수익자 입력값 검증. 오류 메시지 반환, 정상이면 null
	 */
	private String validateBeneficiary(NbBeneficiaryVO vo) {
		if (!CmmUtil.isEmpty(vo.getBenefSeq()) && vo.getBenefSeq().length() > 3) {
			return "수익자순번 자릿수 초과";
		}
		if (CmmUtil.getByteLength(vo.getCustNo()) > 10) {
			return "고객번호은(는) 10byte 이내로 입력하세요.";
		}
		if (CmmUtil.getByteLength(vo.getBenefNm()) > 50) {
			return "수익자명은(는) 50byte 이내로 입력하세요.";
		}
		if (!CmmUtil.isEmpty(vo.getShareRate()) && vo.getShareRate().length() > 5) {
			return "지분율 자릿수 초과";
		}
		if (!CmmUtil.isEmpty(vo.getLegalHeirYn()) && !"Y".equals(vo.getLegalHeirYn()) && !"N".equals(vo.getLegalHeirYn())) {
			return "법정상속인여부은(는) Y/N 만 가능합니다.";
		}
		return null;
	}


	/* ----------------------------------------------------------------------
	 * 구비서류 (cmd=docList / docSave / docDelete)
	 * ---------------------------------------------------------------------- */

	/**
	 * 구비서류 목록
	 */
	private String docList(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		if (CmmUtil.isEmpty(contNo)) {
			model.addAttribute("message", "청약번호가 없습니다.");
			return VIEW_ERROR;
		}
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setSearchCondition("0");
		searchVO.setSearchKeyword(contNo);
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(9999);
		List<?> list = nbDocumentService.selectNbDocumentList(searchVO);
		model.addAttribute("docList", list);
		model.addAttribute("contNo", contNo);
		return VIEW_DETAIL;
	}

	/**
	 * 구비서류 저장 (화면 그리드 다건, rowStatus I/U/D)
	 */
	private String docSave(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		NbContractVO cont = getContractForUpdate(contNo, model);
		if (cont == null) {
			return VIEW_ERROR;
		}
		String[] rowStatus = request.getParameterValues("rowStatus");
		if (rowStatus == null || rowStatus.length == 0) {
			model.addAttribute("message", "저장할 구비서류 데이터가 없습니다.");
			return VIEW_ERROR;
		}

		int insCnt = 0;
		int updCnt = 0;
		int delCnt = 0;
		for (int i = 0; i < rowStatus.length; i++) {
			NbDocumentVO vo = new NbDocumentVO();
			vo.setContNo(contNo);
			vo.setDocSeq(getParam(request, "docSeq", i));
			vo.setDocTypeCd(getParam(request, "docTypeCd", i));
			vo.setSubmitYn(getParam(request, "submitYn", i));
			vo.setSubmitDt(getParam(request, "submitDt", i));
			vo.setAtchFileId(getParam(request, "atchFileId", i));
			vo.setCheckUserId(getParam(request, "checkUserId", i));
			vo.setRegId(loginVO.getUserId());
			vo.setUpdId(loginVO.getUserId());

			if ("D".equals(rowStatus[i])) {
				nbDocumentService.deleteNbDocument(vo);
				delCnt++;
				continue;
			}
			String err = validateDocument(vo);
			if (err != null) {
				model.addAttribute("message", "구비서류 " + (i + 1) + "행 : " + err);
				return VIEW_ERROR;
			}
			if ("I".equals(rowStatus[i])) {
				nbDocumentService.insertNbDocument(vo);
				insCnt++;
			} else if ("U".equals(rowStatus[i])) {
				nbDocumentService.updateNbDocument(vo);
				updCnt++;
			}
		}
		LOGGER.info("docSave contNo=" + contNo + " I/U/D=" + insCnt + "/" + updCnt + "/" + delCnt + " by " + loginVO.getUserId());
		model.addAttribute("message", "구비서류 저장되었습니다. (등록 " + insCnt + ", 수정 " + updCnt + ", 삭제 " + delCnt + ")");
		return "forward:/nb/contract.do?cmd=detail&contNo=" + contNo;
	}

	/**
	 * 구비서류 단건 삭제
	 */
	private String docDelete(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		NbContractVO cont = getContractForUpdate(contNo, model);
		if (cont == null) {
			return VIEW_ERROR;
		}
		NbDocumentVO vo = new NbDocumentVO();
		vo.setContNo(contNo);
		vo.setDocSeq(CmmUtil.onlyNumber(request.getParameter("docSeq")));
		nbDocumentService.deleteNbDocument(vo);
		model.addAttribute("message", "구비서류 삭제되었습니다.");
		return "forward:/nb/contract.do?cmd=detail&contNo=" + contNo;
	}

	/**
	 * 구비서류 단건 상세 (팝업)
	 */
	private String docDetail(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		NbDocumentVO vo = new NbDocumentVO();
		vo.setContNo(CmmUtil.nvl(request.getParameter("contNo")));
		vo.setDocSeq(CmmUtil.onlyNumber(request.getParameter("docSeq")));
		model.addAttribute("doc", nbDocumentService.selectNbDocument(vo));
		model.addAttribute("contNo", vo.getContNo());
		return VIEW_DETAIL;
	}

	/**
	 * 구비서류 엑셀 다운로드
	 */
	private void docExcel(HttpServletRequest request, HttpServletResponse response, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setSearchCondition("0");
		searchVO.setSearchKeyword(contNo);
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(9999);
		List<?> list = nbDocumentService.selectNbDocumentList(searchVO);

		response.setContentType("application/vnd.ms-excel");
		response.setHeader("Content-Disposition", "attachment; filename=\"doc_" + contNo + ".xls\"");
		HSSFWorkbook wb = new HSSFWorkbook();
		Sheet sheet = wb.createSheet("구비서류");
		Row head = sheet.createRow(0);
		head.createCell(0).setCellValue("청약번호");
		head.createCell(1).setCellValue("서류순번");
		head.createCell(2).setCellValue("서류유형");
		head.createCell(3).setCellValue("제출여부");
		head.createCell(4).setCellValue("제출일");
		head.createCell(5).setCellValue("첨부파일ID");
		head.createCell(6).setCellValue("확인자");
		int r = 1;
		for (Object o : list) {
			Map<?, ?> m = (Map<?, ?>) o;
			Row row = sheet.createRow(r++);
			row.createCell(0).setCellValue(CmmUtil.nvl(m.get("contNo")));
			row.createCell(1).setCellValue(CmmUtil.nvl(m.get("docSeq")));
			row.createCell(2).setCellValue(CmmUtil.nvl(m.get("docTypeCd")));
			row.createCell(3).setCellValue(CmmUtil.nvl(m.get("submitYn")));
			row.createCell(4).setCellValue(CmmUtil.nvl(m.get("submitDt")));
			row.createCell(5).setCellValue(CmmUtil.nvl(m.get("atchFileId")));
			row.createCell(6).setCellValue(CmmUtil.nvl(m.get("checkUserId")));
		}
		wb.write(response.getOutputStream());
		wb.close();
	}

	/**
	 * 구비서류 입력값 검증. 오류 메시지 반환, 정상이면 null
	 */
	private String validateDocument(NbDocumentVO vo) {
		if (!CmmUtil.isEmpty(vo.getDocSeq()) && vo.getDocSeq().length() > 3) {
			return "서류순번 자릿수 초과";
		}
		if (CmmUtil.isEmpty(vo.getDocTypeCd())) {
			return "서류유형을(를) 입력하세요.";
		}
		if (CmmUtil.getByteLength(vo.getDocTypeCd()) > 3) {
			return "서류유형은(는) 3byte 이내로 입력하세요.";
		}
		if (!CmmUtil.isEmpty(vo.getSubmitYn()) && !"Y".equals(vo.getSubmitYn()) && !"N".equals(vo.getSubmitYn())) {
			return "제출여부은(는) Y/N 만 가능합니다.";
		}
		if (!CmmUtil.isEmpty(vo.getSubmitDt()) && !CmmUtil.isValidDate(vo.getSubmitDt())) {
			return "제출일 날짜 형식 오류 : " + vo.getSubmitDt();
		}
		if (CmmUtil.getByteLength(vo.getAtchFileId()) > 20) {
			return "첨부파일ID은(는) 20byte 이내로 입력하세요.";
		}
		if (CmmUtil.getByteLength(vo.getCheckUserId()) > 20) {
			return "확인자은(는) 20byte 이내로 입력하세요.";
		}
		return null;
	}


	/* ----------------------------------------------------------------------
	 * 상태이력 (cmd=statHistList / statHistSave / statHistDelete)
	 * ---------------------------------------------------------------------- */

	/**
	 * 상태이력 목록
	 */
	private String statHistList(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		if (CmmUtil.isEmpty(contNo)) {
			model.addAttribute("message", "청약번호가 없습니다.");
			return VIEW_ERROR;
		}
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setSearchCondition("0");
		searchVO.setSearchKeyword(contNo);
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(9999);
		List<?> list = nbStatusHistService.selectNbStatusHistList(searchVO);
		model.addAttribute("statHistList", list);
		model.addAttribute("contNo", contNo);
		return VIEW_DETAIL;
	}

	/**
	 * 상태이력 저장 (화면 그리드 다건, rowStatus I/U/D)
	 */
	private String statHistSave(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		NbContractVO cont = getContractForUpdate(contNo, model);
		if (cont == null) {
			return VIEW_ERROR;
		}
		String[] rowStatus = request.getParameterValues("rowStatus");
		if (rowStatus == null || rowStatus.length == 0) {
			model.addAttribute("message", "저장할 상태이력 데이터가 없습니다.");
			return VIEW_ERROR;
		}

		int insCnt = 0;
		int updCnt = 0;
		int delCnt = 0;
		for (int i = 0; i < rowStatus.length; i++) {
			NbStatusHistVO vo = new NbStatusHistVO();
			vo.setContNo(contNo);
			vo.setHistSeq(getParam(request, "histSeq", i));
			vo.setBefStatCd(getParam(request, "befStatCd", i));
			vo.setAftStatCd(getParam(request, "aftStatCd", i));
			vo.setChgReasonCn(getParam(request, "chgReasonCn", i));
			vo.setChgUserId(getParam(request, "chgUserId", i));
			vo.setChgDt(getParam(request, "chgDt", i));
			vo.setRegId(loginVO.getUserId());
			vo.setUpdId(loginVO.getUserId());

			if ("D".equals(rowStatus[i])) {
				nbStatusHistService.deleteNbStatusHist(vo);
				delCnt++;
				continue;
			}
			String err = validateStatusHist(vo);
			if (err != null) {
				model.addAttribute("message", "상태이력 " + (i + 1) + "행 : " + err);
				return VIEW_ERROR;
			}
			if ("I".equals(rowStatus[i])) {
				nbStatusHistService.insertNbStatusHist(vo);
				insCnt++;
			} else if ("U".equals(rowStatus[i])) {
				nbStatusHistService.updateNbStatusHist(vo);
				updCnt++;
			}
		}
		LOGGER.info("statHistSave contNo=" + contNo + " I/U/D=" + insCnt + "/" + updCnt + "/" + delCnt + " by " + loginVO.getUserId());
		model.addAttribute("message", "상태이력 저장되었습니다. (등록 " + insCnt + ", 수정 " + updCnt + ", 삭제 " + delCnt + ")");
		return "forward:/nb/contract.do?cmd=detail&contNo=" + contNo;
	}

	/**
	 * 상태이력 단건 삭제
	 */
	private String statHistDelete(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		NbContractVO cont = getContractForUpdate(contNo, model);
		if (cont == null) {
			return VIEW_ERROR;
		}
		NbStatusHistVO vo = new NbStatusHistVO();
		vo.setContNo(contNo);
		vo.setHistSeq(CmmUtil.onlyNumber(request.getParameter("histSeq")));
		nbStatusHistService.deleteNbStatusHist(vo);
		model.addAttribute("message", "상태이력 삭제되었습니다.");
		return "forward:/nb/contract.do?cmd=detail&contNo=" + contNo;
	}

	/**
	 * 상태이력 단건 상세 (팝업)
	 */
	private String statHistDetail(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		NbStatusHistVO vo = new NbStatusHistVO();
		vo.setContNo(CmmUtil.nvl(request.getParameter("contNo")));
		vo.setHistSeq(CmmUtil.onlyNumber(request.getParameter("histSeq")));
		model.addAttribute("statHist", nbStatusHistService.selectNbStatusHist(vo));
		model.addAttribute("contNo", vo.getContNo());
		return VIEW_DETAIL;
	}

	/**
	 * 상태이력 엑셀 다운로드
	 */
	private void statHistExcel(HttpServletRequest request, HttpServletResponse response, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setSearchCondition("0");
		searchVO.setSearchKeyword(contNo);
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(9999);
		List<?> list = nbStatusHistService.selectNbStatusHistList(searchVO);

		response.setContentType("application/vnd.ms-excel");
		response.setHeader("Content-Disposition", "attachment; filename=\"statHist_" + contNo + ".xls\"");
		HSSFWorkbook wb = new HSSFWorkbook();
		Sheet sheet = wb.createSheet("상태이력");
		Row head = sheet.createRow(0);
		head.createCell(0).setCellValue("청약번호");
		head.createCell(1).setCellValue("이력순번");
		head.createCell(2).setCellValue("변경전상태");
		head.createCell(3).setCellValue("변경후상태");
		head.createCell(4).setCellValue("변경사유");
		head.createCell(5).setCellValue("변경자");
		head.createCell(6).setCellValue("변경일시");
		int r = 1;
		for (Object o : list) {
			Map<?, ?> m = (Map<?, ?>) o;
			Row row = sheet.createRow(r++);
			row.createCell(0).setCellValue(CmmUtil.nvl(m.get("contNo")));
			row.createCell(1).setCellValue(CmmUtil.nvl(m.get("histSeq")));
			row.createCell(2).setCellValue(CmmUtil.nvl(m.get("befStatCd")));
			row.createCell(3).setCellValue(CmmUtil.nvl(m.get("aftStatCd")));
			row.createCell(4).setCellValue(CmmUtil.nvl(m.get("chgReasonCn")));
			row.createCell(5).setCellValue(CmmUtil.nvl(m.get("chgUserId")));
			row.createCell(6).setCellValue(CmmUtil.nvl(m.get("chgDt")));
		}
		wb.write(response.getOutputStream());
		wb.close();
	}

	/**
	 * 상태이력 입력값 검증. 오류 메시지 반환, 정상이면 null
	 */
	private String validateStatusHist(NbStatusHistVO vo) {
		if (!CmmUtil.isEmpty(vo.getHistSeq()) && vo.getHistSeq().length() > 5) {
			return "이력순번 자릿수 초과";
		}
		if (CmmUtil.getByteLength(vo.getChgReasonCn()) > 500) {
			return "변경사유은(는) 500byte 이내로 입력하세요.";
		}
		if (CmmUtil.getByteLength(vo.getChgUserId()) > 20) {
			return "변경자은(는) 20byte 이내로 입력하세요.";
		}
		if (CmmUtil.getByteLength(vo.getChgDt()) > 14) {
			return "변경일시은(는) 14byte 이내로 입력하세요.";
		}
		return null;
	}


	/* ----------------------------------------------------------------------
	 * 심사메모 (cmd=memoList / memoSave / memoDelete)
	 * ---------------------------------------------------------------------- */

	/**
	 * 심사메모 목록
	 */
	private String memoList(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		if (CmmUtil.isEmpty(contNo)) {
			model.addAttribute("message", "청약번호가 없습니다.");
			return VIEW_ERROR;
		}
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setSearchCondition("0");
		searchVO.setSearchKeyword(contNo);
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(9999);
		List<?> list = uwMemoService.selectUwMemoList(searchVO);
		model.addAttribute("memoList", list);
		model.addAttribute("contNo", contNo);
		return VIEW_DETAIL;
	}

	/**
	 * 심사메모 저장 (화면 그리드 다건, rowStatus I/U/D)
	 */
	private String memoSave(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		NbContractVO cont = getContractForUpdate(contNo, model);
		if (cont == null) {
			return VIEW_ERROR;
		}
		String[] rowStatus = request.getParameterValues("rowStatus");
		if (rowStatus == null || rowStatus.length == 0) {
			model.addAttribute("message", "저장할 심사메모 데이터가 없습니다.");
			return VIEW_ERROR;
		}

		int insCnt = 0;
		int updCnt = 0;
		int delCnt = 0;
		for (int i = 0; i < rowStatus.length; i++) {
			UwMemoVO vo = new UwMemoVO();
			vo.setContNo(contNo);
			vo.setMemoSeq(getParam(request, "memoSeq", i));
			vo.setMemoCn(getParam(request, "memoCn", i));
			vo.setSecretYn(getParam(request, "secretYn", i));
			vo.setWriteUserId(getParam(request, "writeUserId", i));
			vo.setWriteDt(getParam(request, "writeDt", i));
			vo.setRegId(loginVO.getUserId());
			vo.setUpdId(loginVO.getUserId());

			if ("D".equals(rowStatus[i])) {
				uwMemoService.deleteUwMemo(vo);
				delCnt++;
				continue;
			}
			String err = validateMemo(vo);
			if (err != null) {
				model.addAttribute("message", "심사메모 " + (i + 1) + "행 : " + err);
				return VIEW_ERROR;
			}
			if ("I".equals(rowStatus[i])) {
				uwMemoService.insertUwMemo(vo);
				insCnt++;
			} else if ("U".equals(rowStatus[i])) {
				uwMemoService.updateUwMemo(vo);
				updCnt++;
			}
		}
		LOGGER.info("memoSave contNo=" + contNo + " I/U/D=" + insCnt + "/" + updCnt + "/" + delCnt + " by " + loginVO.getUserId());
		model.addAttribute("message", "심사메모 저장되었습니다. (등록 " + insCnt + ", 수정 " + updCnt + ", 삭제 " + delCnt + ")");
		return "forward:/nb/contract.do?cmd=detail&contNo=" + contNo;
	}

	/**
	 * 심사메모 단건 삭제
	 */
	private String memoDelete(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		NbContractVO cont = getContractForUpdate(contNo, model);
		if (cont == null) {
			return VIEW_ERROR;
		}
		UwMemoVO vo = new UwMemoVO();
		vo.setContNo(contNo);
		vo.setMemoSeq(CmmUtil.onlyNumber(request.getParameter("memoSeq")));
		uwMemoService.deleteUwMemo(vo);
		model.addAttribute("message", "심사메모 삭제되었습니다.");
		return "forward:/nb/contract.do?cmd=detail&contNo=" + contNo;
	}

	/**
	 * 심사메모 단건 상세 (팝업)
	 */
	private String memoDetail(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		UwMemoVO vo = new UwMemoVO();
		vo.setContNo(CmmUtil.nvl(request.getParameter("contNo")));
		vo.setMemoSeq(CmmUtil.onlyNumber(request.getParameter("memoSeq")));
		model.addAttribute("memo", uwMemoService.selectUwMemo(vo));
		model.addAttribute("contNo", vo.getContNo());
		return VIEW_DETAIL;
	}

	/**
	 * 심사메모 엑셀 다운로드
	 */
	private void memoExcel(HttpServletRequest request, HttpServletResponse response, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setSearchCondition("0");
		searchVO.setSearchKeyword(contNo);
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(9999);
		List<?> list = uwMemoService.selectUwMemoList(searchVO);

		response.setContentType("application/vnd.ms-excel");
		response.setHeader("Content-Disposition", "attachment; filename=\"memo_" + contNo + ".xls\"");
		HSSFWorkbook wb = new HSSFWorkbook();
		Sheet sheet = wb.createSheet("심사메모");
		Row head = sheet.createRow(0);
		head.createCell(0).setCellValue("청약번호");
		head.createCell(1).setCellValue("메모순번");
		head.createCell(2).setCellValue("메모내용");
		head.createCell(3).setCellValue("비공개여부");
		head.createCell(4).setCellValue("작성자");
		head.createCell(5).setCellValue("작성일시");
		int r = 1;
		for (Object o : list) {
			Map<?, ?> m = (Map<?, ?>) o;
			Row row = sheet.createRow(r++);
			row.createCell(0).setCellValue(CmmUtil.nvl(m.get("contNo")));
			row.createCell(1).setCellValue(CmmUtil.nvl(m.get("memoSeq")));
			row.createCell(2).setCellValue(CmmUtil.nvl(m.get("memoCn")));
			row.createCell(3).setCellValue(CmmUtil.nvl(m.get("secretYn")));
			row.createCell(4).setCellValue(CmmUtil.nvl(m.get("writeUserId")));
			row.createCell(5).setCellValue(CmmUtil.nvl(m.get("writeDt")));
		}
		wb.write(response.getOutputStream());
		wb.close();
	}

	/**
	 * 심사메모 입력값 검증. 오류 메시지 반환, 정상이면 null
	 */
	private String validateMemo(UwMemoVO vo) {
		if (!CmmUtil.isEmpty(vo.getMemoSeq()) && vo.getMemoSeq().length() > 5) {
			return "메모순번 자릿수 초과";
		}
		if (CmmUtil.getByteLength(vo.getMemoCn()) > 2000) {
			return "메모내용은(는) 2000byte 이내로 입력하세요.";
		}
		if (!CmmUtil.isEmpty(vo.getSecretYn()) && !"Y".equals(vo.getSecretYn()) && !"N".equals(vo.getSecretYn())) {
			return "비공개여부은(는) Y/N 만 가능합니다.";
		}
		if (CmmUtil.getByteLength(vo.getWriteUserId()) > 20) {
			return "작성자은(는) 20byte 이내로 입력하세요.";
		}
		if (CmmUtil.getByteLength(vo.getWriteDt()) > 14) {
			return "작성일시은(는) 14byte 이내로 입력하세요.";
		}
		return null;
	}


	/* ----------------------------------------------------------------------
	 * 건강검진 (cmd=medicalList / medicalSave / medicalDelete)
	 * ---------------------------------------------------------------------- */

	/**
	 * 건강검진 목록
	 */
	private String medicalList(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		if (CmmUtil.isEmpty(contNo)) {
			model.addAttribute("message", "청약번호가 없습니다.");
			return VIEW_ERROR;
		}
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setSearchCondition("0");
		searchVO.setSearchKeyword(contNo);
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(9999);
		List<?> list = uwMedicalService.selectUwMedicalList(searchVO);
		model.addAttribute("medicalList", list);
		model.addAttribute("contNo", contNo);
		return VIEW_DETAIL;
	}

	/**
	 * 건강검진 저장 (화면 그리드 다건, rowStatus I/U/D)
	 */
	private String medicalSave(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		NbContractVO cont = getContractForUpdate(contNo, model);
		if (cont == null) {
			return VIEW_ERROR;
		}
		String[] rowStatus = request.getParameterValues("rowStatus");
		if (rowStatus == null || rowStatus.length == 0) {
			model.addAttribute("message", "저장할 건강검진 데이터가 없습니다.");
			return VIEW_ERROR;
		}

		int insCnt = 0;
		int updCnt = 0;
		int delCnt = 0;
		for (int i = 0; i < rowStatus.length; i++) {
			UwMedicalVO vo = new UwMedicalVO();
			vo.setContNo(contNo);
			vo.setMedSeq(getParam(request, "medSeq", i));
			vo.setHospitalNm(getParam(request, "hospitalNm", i));
			vo.setMedDt(getParam(request, "medDt", i));
			vo.setSbp(getParam(request, "sbp", i));
			vo.setDbp(getParam(request, "dbp", i));
			vo.setFbs(getParam(request, "fbs", i));
			vo.setTotChol(getParam(request, "totChol", i));
			vo.setAst(getParam(request, "ast", i));
			vo.setAlt(getParam(request, "alt", i));
			vo.setGgt(getParam(request, "ggt", i));
			vo.setHba1c(getParam(request, "hba1c", i));
			vo.setResultCn(getParam(request, "resultCn", i));
			vo.setRegId(loginVO.getUserId());
			vo.setUpdId(loginVO.getUserId());

			if ("D".equals(rowStatus[i])) {
				uwMedicalService.deleteUwMedical(vo);
				delCnt++;
				continue;
			}
			String err = validateMedical(vo);
			if (err != null) {
				model.addAttribute("message", "건강검진 " + (i + 1) + "행 : " + err);
				return VIEW_ERROR;
			}
			if ("I".equals(rowStatus[i])) {
				uwMedicalService.insertUwMedical(vo);
				insCnt++;
			} else if ("U".equals(rowStatus[i])) {
				uwMedicalService.updateUwMedical(vo);
				updCnt++;
			}
		}
		LOGGER.info("medicalSave contNo=" + contNo + " I/U/D=" + insCnt + "/" + updCnt + "/" + delCnt + " by " + loginVO.getUserId());
		model.addAttribute("message", "건강검진 저장되었습니다. (등록 " + insCnt + ", 수정 " + updCnt + ", 삭제 " + delCnt + ")");
		return "forward:/nb/contract.do?cmd=detail&contNo=" + contNo;
	}

	/**
	 * 건강검진 단건 삭제
	 */
	private String medicalDelete(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		NbContractVO cont = getContractForUpdate(contNo, model);
		if (cont == null) {
			return VIEW_ERROR;
		}
		UwMedicalVO vo = new UwMedicalVO();
		vo.setContNo(contNo);
		vo.setMedSeq(CmmUtil.onlyNumber(request.getParameter("medSeq")));
		uwMedicalService.deleteUwMedical(vo);
		model.addAttribute("message", "건강검진 삭제되었습니다.");
		return "forward:/nb/contract.do?cmd=detail&contNo=" + contNo;
	}

	/**
	 * 건강검진 단건 상세 (팝업)
	 */
	private String medicalDetail(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		UwMedicalVO vo = new UwMedicalVO();
		vo.setContNo(CmmUtil.nvl(request.getParameter("contNo")));
		vo.setMedSeq(CmmUtil.onlyNumber(request.getParameter("medSeq")));
		model.addAttribute("medical", uwMedicalService.selectUwMedical(vo));
		model.addAttribute("contNo", vo.getContNo());
		return VIEW_DETAIL;
	}

	/**
	 * 건강검진 엑셀 다운로드
	 */
	private void medicalExcel(HttpServletRequest request, HttpServletResponse response, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setSearchCondition("0");
		searchVO.setSearchKeyword(contNo);
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(9999);
		List<?> list = uwMedicalService.selectUwMedicalList(searchVO);

		response.setContentType("application/vnd.ms-excel");
		response.setHeader("Content-Disposition", "attachment; filename=\"medical_" + contNo + ".xls\"");
		HSSFWorkbook wb = new HSSFWorkbook();
		Sheet sheet = wb.createSheet("건강검진");
		Row head = sheet.createRow(0);
		head.createCell(0).setCellValue("청약번호");
		head.createCell(1).setCellValue("검진순번");
		head.createCell(2).setCellValue("검진기관");
		head.createCell(3).setCellValue("검진일");
		head.createCell(4).setCellValue("수축기혈압");
		head.createCell(5).setCellValue("이완기혈압");
		head.createCell(6).setCellValue("공복혈당");
		head.createCell(7).setCellValue("총콜레스테롤");
		head.createCell(8).setCellValue("AST");
		head.createCell(9).setCellValue("ALT");
		head.createCell(10).setCellValue("GGT");
		head.createCell(11).setCellValue("당화혈색소");
		head.createCell(12).setCellValue("소견");
		int r = 1;
		for (Object o : list) {
			Map<?, ?> m = (Map<?, ?>) o;
			Row row = sheet.createRow(r++);
			row.createCell(0).setCellValue(CmmUtil.nvl(m.get("contNo")));
			row.createCell(1).setCellValue(CmmUtil.nvl(m.get("medSeq")));
			row.createCell(2).setCellValue(CmmUtil.nvl(m.get("hospitalNm")));
			row.createCell(3).setCellValue(CmmUtil.nvl(m.get("medDt")));
			row.createCell(4).setCellValue(CmmUtil.nvl(m.get("sbp")));
			row.createCell(5).setCellValue(CmmUtil.nvl(m.get("dbp")));
			row.createCell(6).setCellValue(CmmUtil.nvl(m.get("fbs")));
			row.createCell(7).setCellValue(CmmUtil.nvl(m.get("totChol")));
			row.createCell(8).setCellValue(CmmUtil.nvl(m.get("ast")));
			row.createCell(9).setCellValue(CmmUtil.nvl(m.get("alt")));
			row.createCell(10).setCellValue(CmmUtil.nvl(m.get("ggt")));
			row.createCell(11).setCellValue(CmmUtil.nvl(m.get("hba1c")));
			row.createCell(12).setCellValue(CmmUtil.nvl(m.get("resultCn")));
		}
		wb.write(response.getOutputStream());
		wb.close();
	}

	/**
	 * 건강검진 입력값 검증. 오류 메시지 반환, 정상이면 null
	 */
	private String validateMedical(UwMedicalVO vo) {
		if (!CmmUtil.isEmpty(vo.getMedSeq()) && vo.getMedSeq().length() > 3) {
			return "검진순번 자릿수 초과";
		}
		if (CmmUtil.getByteLength(vo.getHospitalNm()) > 100) {
			return "검진기관은(는) 100byte 이내로 입력하세요.";
		}
		if (!CmmUtil.isEmpty(vo.getMedDt()) && !CmmUtil.isValidDate(vo.getMedDt())) {
			return "검진일 날짜 형식 오류 : " + vo.getMedDt();
		}
		if (!CmmUtil.isEmpty(vo.getSbp()) && vo.getSbp().length() > 3) {
			return "수축기혈압 자릿수 초과";
		}
		if (!CmmUtil.isEmpty(vo.getDbp()) && vo.getDbp().length() > 3) {
			return "이완기혈압 자릿수 초과";
		}
		if (!CmmUtil.isEmpty(vo.getFbs()) && vo.getFbs().length() > 3) {
			return "공복혈당 자릿수 초과";
		}
		if (!CmmUtil.isEmpty(vo.getTotChol()) && vo.getTotChol().length() > 3) {
			return "총콜레스테롤 자릿수 초과";
		}
		if (!CmmUtil.isEmpty(vo.getAst()) && vo.getAst().length() > 4) {
			return "AST 자릿수 초과";
		}
		if (!CmmUtil.isEmpty(vo.getAlt()) && vo.getAlt().length() > 4) {
			return "ALT 자릿수 초과";
		}
		if (!CmmUtil.isEmpty(vo.getGgt()) && vo.getGgt().length() > 4) {
			return "GGT 자릿수 초과";
		}
		if (!CmmUtil.isEmpty(vo.getHba1c()) && vo.getHba1c().length() > 4) {
			return "당화혈색소 자릿수 초과";
		}
		if (CmmUtil.getByteLength(vo.getResultCn()) > 1000) {
			return "소견은(는) 1000byte 이내로 입력하세요.";
		}
		return null;
	}


	/* ----------------------------------------------------------------------
	 * 초회납입 (cmd=payInfoList / payInfoSave / payInfoDelete)
	 * ---------------------------------------------------------------------- */

	/**
	 * 초회납입 목록
	 */
	private String payInfoList(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		if (CmmUtil.isEmpty(contNo)) {
			model.addAttribute("message", "청약번호가 없습니다.");
			return VIEW_ERROR;
		}
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setSearchCondition("0");
		searchVO.setSearchKeyword(contNo);
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(9999);
		List<?> list = nbPayInfoService.selectNbPayInfoList(searchVO);
		model.addAttribute("payInfoList", list);
		model.addAttribute("contNo", contNo);
		return VIEW_DETAIL;
	}

	/**
	 * 초회납입 저장 (화면 그리드 다건, rowStatus I/U/D)
	 */
	private String payInfoSave(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		NbContractVO cont = getContractForUpdate(contNo, model);
		if (cont == null) {
			return VIEW_ERROR;
		}
		String[] rowStatus = request.getParameterValues("rowStatus");
		if (rowStatus == null || rowStatus.length == 0) {
			model.addAttribute("message", "저장할 초회납입 데이터가 없습니다.");
			return VIEW_ERROR;
		}

		int insCnt = 0;
		int updCnt = 0;
		int delCnt = 0;
		for (int i = 0; i < rowStatus.length; i++) {
			NbPayInfoVO vo = new NbPayInfoVO();
			vo.setContNo(contNo);
			vo.setPayMethodCd(getParam(request, "payMethodCd", i));
			vo.setBankCd(getParam(request, "bankCd", i));
			vo.setAcctNo(getParam(request, "acctNo", i));
			vo.setCardNo(getParam(request, "cardNo", i));
			vo.setPayAmt(getParam(request, "payAmt", i));
			vo.setPayDt(getParam(request, "payDt", i));
			vo.setPayStatCd(getParam(request, "payStatCd", i));
			vo.setRegId(loginVO.getUserId());
			vo.setUpdId(loginVO.getUserId());

			if ("D".equals(rowStatus[i])) {
				nbPayInfoService.deleteNbPayInfo(vo);
				delCnt++;
				continue;
			}
			String err = validatePayInfo(vo);
			if (err != null) {
				model.addAttribute("message", "초회납입 " + (i + 1) + "행 : " + err);
				return VIEW_ERROR;
			}
			if ("I".equals(rowStatus[i])) {
				nbPayInfoService.insertNbPayInfo(vo);
				insCnt++;
			} else if ("U".equals(rowStatus[i])) {
				nbPayInfoService.updateNbPayInfo(vo);
				updCnt++;
			}
		}
		LOGGER.info("payInfoSave contNo=" + contNo + " I/U/D=" + insCnt + "/" + updCnt + "/" + delCnt + " by " + loginVO.getUserId());
		model.addAttribute("message", "초회납입 저장되었습니다. (등록 " + insCnt + ", 수정 " + updCnt + ", 삭제 " + delCnt + ")");
		return "forward:/nb/contract.do?cmd=detail&contNo=" + contNo;
	}

	/**
	 * 초회납입 단건 삭제
	 */
	private String payInfoDelete(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		NbContractVO cont = getContractForUpdate(contNo, model);
		if (cont == null) {
			return VIEW_ERROR;
		}
		NbPayInfoVO vo = new NbPayInfoVO();
		vo.setContNo(contNo);

		nbPayInfoService.deleteNbPayInfo(vo);
		model.addAttribute("message", "초회납입 삭제되었습니다.");
		return "forward:/nb/contract.do?cmd=detail&contNo=" + contNo;
	}

	/**
	 * 초회납입 단건 상세 (팝업)
	 */
	private String payInfoDetail(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		NbPayInfoVO vo = new NbPayInfoVO();
		vo.setContNo(CmmUtil.nvl(request.getParameter("contNo")));

		model.addAttribute("payInfo", nbPayInfoService.selectNbPayInfo(vo));
		model.addAttribute("contNo", vo.getContNo());
		return VIEW_DETAIL;
	}

	/**
	 * 초회납입 엑셀 다운로드
	 */
	private void payInfoExcel(HttpServletRequest request, HttpServletResponse response, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setSearchCondition("0");
		searchVO.setSearchKeyword(contNo);
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(9999);
		List<?> list = nbPayInfoService.selectNbPayInfoList(searchVO);

		response.setContentType("application/vnd.ms-excel");
		response.setHeader("Content-Disposition", "attachment; filename=\"payInfo_" + contNo + ".xls\"");
		HSSFWorkbook wb = new HSSFWorkbook();
		Sheet sheet = wb.createSheet("초회납입");
		Row head = sheet.createRow(0);
		head.createCell(0).setCellValue("청약번호");
		head.createCell(1).setCellValue("납입방법");
		head.createCell(2).setCellValue("은행코드");
		head.createCell(3).setCellValue("계좌번호");
		head.createCell(4).setCellValue("카드번호");
		head.createCell(5).setCellValue("납입금액");
		head.createCell(6).setCellValue("납입일");
		head.createCell(7).setCellValue("납입상태");
		int r = 1;
		for (Object o : list) {
			Map<?, ?> m = (Map<?, ?>) o;
			Row row = sheet.createRow(r++);
			row.createCell(0).setCellValue(CmmUtil.nvl(m.get("contNo")));
			row.createCell(1).setCellValue(CmmUtil.nvl(m.get("payMethodCd")));
			row.createCell(2).setCellValue(CmmUtil.nvl(m.get("bankCd")));
			row.createCell(3).setCellValue(CmmUtil.nvl(m.get("acctNo")));
			row.createCell(4).setCellValue(CmmUtil.nvl(m.get("cardNo")));
			row.createCell(5).setCellValue(CmmUtil.nvl(m.get("payAmt")));
			row.createCell(6).setCellValue(CmmUtil.nvl(m.get("payDt")));
			row.createCell(7).setCellValue(CmmUtil.nvl(m.get("payStatCd")));
		}
		wb.write(response.getOutputStream());
		wb.close();
	}

	/**
	 * 초회납입 입력값 검증. 오류 메시지 반환, 정상이면 null
	 */
	private String validatePayInfo(NbPayInfoVO vo) {
		if (CmmUtil.getByteLength(vo.getBankCd()) > 3) {
			return "은행코드은(는) 3byte 이내로 입력하세요.";
		}
		if (CmmUtil.getByteLength(vo.getAcctNo()) > 20) {
			return "계좌번호은(는) 20byte 이내로 입력하세요.";
		}
		if (CmmUtil.getByteLength(vo.getCardNo()) > 20) {
			return "카드번호은(는) 20byte 이내로 입력하세요.";
		}
		if (!CmmUtil.isEmpty(vo.getPayAmt()) && vo.getPayAmt().length() > 12) {
			return "납입금액 자릿수 초과";
		}
		if (!CmmUtil.isEmpty(vo.getPayDt()) && !CmmUtil.isValidDate(vo.getPayDt())) {
			return "납입일 날짜 형식 오류 : " + vo.getPayDt();
		}
		return null;
	}


	/* ----------------------------------------------------------------------
	 * 심사보류 (cmd=holdList / holdSave / holdDelete)
	 * ---------------------------------------------------------------------- */

	/**
	 * 심사보류 목록
	 */
	private String holdList(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		if (CmmUtil.isEmpty(contNo)) {
			model.addAttribute("message", "청약번호가 없습니다.");
			return VIEW_ERROR;
		}
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setSearchCondition("0");
		searchVO.setSearchKeyword(contNo);
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(9999);
		List<?> list = uwHoldService.selectUwHoldList(searchVO);
		model.addAttribute("holdList", list);
		model.addAttribute("contNo", contNo);
		return VIEW_DETAIL;
	}

	/**
	 * 심사보류 저장 (화면 그리드 다건, rowStatus I/U/D)
	 */
	private String holdSave(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		NbContractVO cont = getContractForUpdate(contNo, model);
		if (cont == null) {
			return VIEW_ERROR;
		}
		String[] rowStatus = request.getParameterValues("rowStatus");
		if (rowStatus == null || rowStatus.length == 0) {
			model.addAttribute("message", "저장할 심사보류 데이터가 없습니다.");
			return VIEW_ERROR;
		}

		int insCnt = 0;
		int updCnt = 0;
		int delCnt = 0;
		for (int i = 0; i < rowStatus.length; i++) {
			UwHoldVO vo = new UwHoldVO();
			vo.setContNo(contNo);
			vo.setHoldSeq(getParam(request, "holdSeq", i));
			vo.setHoldReasonCd(getParam(request, "holdReasonCd", i));
			vo.setHoldReasonCn(getParam(request, "holdReasonCn", i));
			vo.setReqDocCd(getParam(request, "reqDocCd", i));
			vo.setHoldDt(getParam(request, "holdDt", i));
			vo.setReleaseDt(getParam(request, "releaseDt", i));
			vo.setHoldUserId(getParam(request, "holdUserId", i));
			vo.setRegId(loginVO.getUserId());
			vo.setUpdId(loginVO.getUserId());

			if ("D".equals(rowStatus[i])) {
				uwHoldService.deleteUwHold(vo);
				delCnt++;
				continue;
			}
			String err = validateHold(vo);
			if (err != null) {
				model.addAttribute("message", "심사보류 " + (i + 1) + "행 : " + err);
				return VIEW_ERROR;
			}
			if ("I".equals(rowStatus[i])) {
				uwHoldService.insertUwHold(vo);
				insCnt++;
			} else if ("U".equals(rowStatus[i])) {
				uwHoldService.updateUwHold(vo);
				updCnt++;
			}
		}
		LOGGER.info("holdSave contNo=" + contNo + " I/U/D=" + insCnt + "/" + updCnt + "/" + delCnt + " by " + loginVO.getUserId());
		model.addAttribute("message", "심사보류 저장되었습니다. (등록 " + insCnt + ", 수정 " + updCnt + ", 삭제 " + delCnt + ")");
		return "forward:/nb/contract.do?cmd=detail&contNo=" + contNo;
	}

	/**
	 * 심사보류 단건 삭제
	 */
	private String holdDelete(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		NbContractVO cont = getContractForUpdate(contNo, model);
		if (cont == null) {
			return VIEW_ERROR;
		}
		UwHoldVO vo = new UwHoldVO();
		vo.setContNo(contNo);
		vo.setHoldSeq(CmmUtil.onlyNumber(request.getParameter("holdSeq")));
		uwHoldService.deleteUwHold(vo);
		model.addAttribute("message", "심사보류 삭제되었습니다.");
		return "forward:/nb/contract.do?cmd=detail&contNo=" + contNo;
	}

	/**
	 * 심사보류 단건 상세 (팝업)
	 */
	private String holdDetail(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		UwHoldVO vo = new UwHoldVO();
		vo.setContNo(CmmUtil.nvl(request.getParameter("contNo")));
		vo.setHoldSeq(CmmUtil.onlyNumber(request.getParameter("holdSeq")));
		model.addAttribute("hold", uwHoldService.selectUwHold(vo));
		model.addAttribute("contNo", vo.getContNo());
		return VIEW_DETAIL;
	}

	/**
	 * 심사보류 엑셀 다운로드
	 */
	private void holdExcel(HttpServletRequest request, HttpServletResponse response, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setSearchCondition("0");
		searchVO.setSearchKeyword(contNo);
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(9999);
		List<?> list = uwHoldService.selectUwHoldList(searchVO);

		response.setContentType("application/vnd.ms-excel");
		response.setHeader("Content-Disposition", "attachment; filename=\"hold_" + contNo + ".xls\"");
		HSSFWorkbook wb = new HSSFWorkbook();
		Sheet sheet = wb.createSheet("심사보류");
		Row head = sheet.createRow(0);
		head.createCell(0).setCellValue("청약번호");
		head.createCell(1).setCellValue("보류순번");
		head.createCell(2).setCellValue("보류사유");
		head.createCell(3).setCellValue("보류상세");
		head.createCell(4).setCellValue("요청서류");
		head.createCell(5).setCellValue("보류일");
		head.createCell(6).setCellValue("해제일");
		head.createCell(7).setCellValue("보류자");
		int r = 1;
		for (Object o : list) {
			Map<?, ?> m = (Map<?, ?>) o;
			Row row = sheet.createRow(r++);
			row.createCell(0).setCellValue(CmmUtil.nvl(m.get("contNo")));
			row.createCell(1).setCellValue(CmmUtil.nvl(m.get("holdSeq")));
			row.createCell(2).setCellValue(CmmUtil.nvl(m.get("holdReasonCd")));
			row.createCell(3).setCellValue(CmmUtil.nvl(m.get("holdReasonCn")));
			row.createCell(4).setCellValue(CmmUtil.nvl(m.get("reqDocCd")));
			row.createCell(5).setCellValue(CmmUtil.nvl(m.get("holdDt")));
			row.createCell(6).setCellValue(CmmUtil.nvl(m.get("releaseDt")));
			row.createCell(7).setCellValue(CmmUtil.nvl(m.get("holdUserId")));
		}
		wb.write(response.getOutputStream());
		wb.close();
	}

	/**
	 * 심사보류 입력값 검증. 오류 메시지 반환, 정상이면 null
	 */
	private String validateHold(UwHoldVO vo) {
		if (!CmmUtil.isEmpty(vo.getHoldSeq()) && vo.getHoldSeq().length() > 3) {
			return "보류순번 자릿수 초과";
		}
		if (CmmUtil.getByteLength(vo.getHoldReasonCn()) > 1000) {
			return "보류상세은(는) 1000byte 이내로 입력하세요.";
		}
		if (CmmUtil.getByteLength(vo.getReqDocCd()) > 3) {
			return "요청서류은(는) 3byte 이내로 입력하세요.";
		}
		if (!CmmUtil.isEmpty(vo.getHoldDt()) && !CmmUtil.isValidDate(vo.getHoldDt())) {
			return "보류일 날짜 형식 오류 : " + vo.getHoldDt();
		}
		if (!CmmUtil.isEmpty(vo.getReleaseDt()) && !CmmUtil.isValidDate(vo.getReleaseDt())) {
			return "해제일 날짜 형식 오류 : " + vo.getReleaseDt();
		}
		if (CmmUtil.getByteLength(vo.getHoldUserId()) > 20) {
			return "보류자은(는) 20byte 이내로 입력하세요.";
		}
		return null;
	}


	/* ----------------------------------------------------------------------
	 * 부담보 (cmd=exclList / exclSave / exclDelete)
	 * ---------------------------------------------------------------------- */

	/**
	 * 부담보 목록
	 */
	private String exclList(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		if (CmmUtil.isEmpty(contNo)) {
			model.addAttribute("message", "청약번호가 없습니다.");
			return VIEW_ERROR;
		}
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setSearchCondition("0");
		searchVO.setSearchKeyword(contNo);
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(9999);
		List<?> list = uwExclusionService.selectUwExclusionList(searchVO);
		model.addAttribute("exclList", list);
		model.addAttribute("contNo", contNo);
		return VIEW_DETAIL;
	}

	/**
	 * 부담보 저장 (화면 그리드 다건, rowStatus I/U/D)
	 */
	private String exclSave(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		NbContractVO cont = getContractForUpdate(contNo, model);
		if (cont == null) {
			return VIEW_ERROR;
		}
		String[] rowStatus = request.getParameterValues("rowStatus");
		if (rowStatus == null || rowStatus.length == 0) {
			model.addAttribute("message", "저장할 부담보 데이터가 없습니다.");
			return VIEW_ERROR;
		}

		int insCnt = 0;
		int updCnt = 0;
		int delCnt = 0;
		for (int i = 0; i < rowStatus.length; i++) {
			UwExclusionVO vo = new UwExclusionVO();
			vo.setContNo(contNo);
			vo.setExclSeq(getParam(request, "exclSeq", i));
			vo.setExclPartCd(getParam(request, "exclPartCd", i));
			vo.setExclPartNm(getParam(request, "exclPartNm", i));
			vo.setExclPeriodYy(getParam(request, "exclPeriodYy", i));
			vo.setExclStartDt(getParam(request, "exclStartDt", i));
			vo.setExclEndDt(getParam(request, "exclEndDt", i));
			vo.setRiderCd(getParam(request, "riderCd", i));
			vo.setRegId(loginVO.getUserId());
			vo.setUpdId(loginVO.getUserId());

			if ("D".equals(rowStatus[i])) {
				uwExclusionService.deleteUwExclusion(vo);
				delCnt++;
				continue;
			}
			String err = validateExclusion(vo);
			if (err != null) {
				model.addAttribute("message", "부담보 " + (i + 1) + "행 : " + err);
				return VIEW_ERROR;
			}
			if ("I".equals(rowStatus[i])) {
				uwExclusionService.insertUwExclusion(vo);
				insCnt++;
			} else if ("U".equals(rowStatus[i])) {
				uwExclusionService.updateUwExclusion(vo);
				updCnt++;
			}
		}
		LOGGER.info("exclSave contNo=" + contNo + " I/U/D=" + insCnt + "/" + updCnt + "/" + delCnt + " by " + loginVO.getUserId());
		model.addAttribute("message", "부담보 저장되었습니다. (등록 " + insCnt + ", 수정 " + updCnt + ", 삭제 " + delCnt + ")");
		return "forward:/nb/contract.do?cmd=detail&contNo=" + contNo;
	}

	/**
	 * 부담보 단건 삭제
	 */
	private String exclDelete(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		NbContractVO cont = getContractForUpdate(contNo, model);
		if (cont == null) {
			return VIEW_ERROR;
		}
		UwExclusionVO vo = new UwExclusionVO();
		vo.setContNo(contNo);
		vo.setExclSeq(CmmUtil.onlyNumber(request.getParameter("exclSeq")));
		uwExclusionService.deleteUwExclusion(vo);
		model.addAttribute("message", "부담보 삭제되었습니다.");
		return "forward:/nb/contract.do?cmd=detail&contNo=" + contNo;
	}

	/**
	 * 부담보 단건 상세 (팝업)
	 */
	private String exclDetail(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		UwExclusionVO vo = new UwExclusionVO();
		vo.setContNo(CmmUtil.nvl(request.getParameter("contNo")));
		vo.setExclSeq(CmmUtil.onlyNumber(request.getParameter("exclSeq")));
		model.addAttribute("excl", uwExclusionService.selectUwExclusion(vo));
		model.addAttribute("contNo", vo.getContNo());
		return VIEW_DETAIL;
	}

	/**
	 * 부담보 엑셀 다운로드
	 */
	private void exclExcel(HttpServletRequest request, HttpServletResponse response, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setSearchCondition("0");
		searchVO.setSearchKeyword(contNo);
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(9999);
		List<?> list = uwExclusionService.selectUwExclusionList(searchVO);

		response.setContentType("application/vnd.ms-excel");
		response.setHeader("Content-Disposition", "attachment; filename=\"excl_" + contNo + ".xls\"");
		HSSFWorkbook wb = new HSSFWorkbook();
		Sheet sheet = wb.createSheet("부담보");
		Row head = sheet.createRow(0);
		head.createCell(0).setCellValue("청약번호");
		head.createCell(1).setCellValue("부담보순번");
		head.createCell(2).setCellValue("부담보부위");
		head.createCell(3).setCellValue("부담보부위명");
		head.createCell(4).setCellValue("부담보기간");
		head.createCell(5).setCellValue("시작일");
		head.createCell(6).setCellValue("종료일");
		head.createCell(7).setCellValue("대상특약");
		int r = 1;
		for (Object o : list) {
			Map<?, ?> m = (Map<?, ?>) o;
			Row row = sheet.createRow(r++);
			row.createCell(0).setCellValue(CmmUtil.nvl(m.get("contNo")));
			row.createCell(1).setCellValue(CmmUtil.nvl(m.get("exclSeq")));
			row.createCell(2).setCellValue(CmmUtil.nvl(m.get("exclPartCd")));
			row.createCell(3).setCellValue(CmmUtil.nvl(m.get("exclPartNm")));
			row.createCell(4).setCellValue(CmmUtil.nvl(m.get("exclPeriodYy")));
			row.createCell(5).setCellValue(CmmUtil.nvl(m.get("exclStartDt")));
			row.createCell(6).setCellValue(CmmUtil.nvl(m.get("exclEndDt")));
			row.createCell(7).setCellValue(CmmUtil.nvl(m.get("riderCd")));
		}
		wb.write(response.getOutputStream());
		wb.close();
	}

	/**
	 * 부담보 입력값 검증. 오류 메시지 반환, 정상이면 null
	 */
	private String validateExclusion(UwExclusionVO vo) {
		if (!CmmUtil.isEmpty(vo.getExclSeq()) && vo.getExclSeq().length() > 3) {
			return "부담보순번 자릿수 초과";
		}
		if (CmmUtil.getByteLength(vo.getExclPartNm()) > 100) {
			return "부담보부위명은(는) 100byte 이내로 입력하세요.";
		}
		if (!CmmUtil.isEmpty(vo.getExclPeriodYy()) && vo.getExclPeriodYy().length() > 3) {
			return "부담보기간 자릿수 초과";
		}
		if (!CmmUtil.isEmpty(vo.getExclStartDt()) && !CmmUtil.isValidDate(vo.getExclStartDt())) {
			return "시작일 날짜 형식 오류 : " + vo.getExclStartDt();
		}
		if (!CmmUtil.isEmpty(vo.getExclEndDt()) && !CmmUtil.isValidDate(vo.getExclEndDt())) {
			return "종료일 날짜 형식 오류 : " + vo.getExclEndDt();
		}
		if (CmmUtil.isEmpty(vo.getRiderCd())) {
			return "대상특약을(를) 입력하세요.";
		}
		if (CmmUtil.getByteLength(vo.getRiderCd()) > 6) {
			return "대상특약은(는) 6byte 이내로 입력하세요.";
		}
		return null;
	}


	/* ----------------------------------------------------------------------
	 * 할증 (cmd=extraList / extraSave / extraDelete)
	 * ---------------------------------------------------------------------- */

	/**
	 * 할증 목록
	 */
	private String extraList(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		if (CmmUtil.isEmpty(contNo)) {
			model.addAttribute("message", "청약번호가 없습니다.");
			return VIEW_ERROR;
		}
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setSearchCondition("0");
		searchVO.setSearchKeyword(contNo);
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(9999);
		List<?> list = uwExtraPremService.selectUwExtraPremList(searchVO);
		model.addAttribute("extraList", list);
		model.addAttribute("contNo", contNo);
		return VIEW_DETAIL;
	}

	/**
	 * 할증 저장 (화면 그리드 다건, rowStatus I/U/D)
	 */
	private String extraSave(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		NbContractVO cont = getContractForUpdate(contNo, model);
		if (cont == null) {
			return VIEW_ERROR;
		}
		String[] rowStatus = request.getParameterValues("rowStatus");
		if (rowStatus == null || rowStatus.length == 0) {
			model.addAttribute("message", "저장할 할증 데이터가 없습니다.");
			return VIEW_ERROR;
		}

		int insCnt = 0;
		int updCnt = 0;
		int delCnt = 0;
		for (int i = 0; i < rowStatus.length; i++) {
			UwExtraPremVO vo = new UwExtraPremVO();
			vo.setContNo(contNo);
			vo.setExtraSeq(getParam(request, "extraSeq", i));
			vo.setExtraTypeCd(getParam(request, "extraTypeCd", i));
			vo.setExtraRate(getParam(request, "extraRate", i));
			vo.setExtraAmt(getParam(request, "extraAmt", i));
			vo.setReasonCd(getParam(request, "reasonCd", i));
			vo.setRegId(loginVO.getUserId());
			vo.setUpdId(loginVO.getUserId());

			if ("D".equals(rowStatus[i])) {
				uwExtraPremService.deleteUwExtraPrem(vo);
				delCnt++;
				continue;
			}
			String err = validateExtraPrem(vo);
			if (err != null) {
				model.addAttribute("message", "할증 " + (i + 1) + "행 : " + err);
				return VIEW_ERROR;
			}
			if ("I".equals(rowStatus[i])) {
				uwExtraPremService.insertUwExtraPrem(vo);
				insCnt++;
			} else if ("U".equals(rowStatus[i])) {
				uwExtraPremService.updateUwExtraPrem(vo);
				updCnt++;
			}
		}
		LOGGER.info("extraSave contNo=" + contNo + " I/U/D=" + insCnt + "/" + updCnt + "/" + delCnt + " by " + loginVO.getUserId());
		model.addAttribute("message", "할증 저장되었습니다. (등록 " + insCnt + ", 수정 " + updCnt + ", 삭제 " + delCnt + ")");
		return "forward:/nb/contract.do?cmd=detail&contNo=" + contNo;
	}

	/**
	 * 할증 단건 삭제
	 */
	private String extraDelete(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		NbContractVO cont = getContractForUpdate(contNo, model);
		if (cont == null) {
			return VIEW_ERROR;
		}
		UwExtraPremVO vo = new UwExtraPremVO();
		vo.setContNo(contNo);
		vo.setExtraSeq(CmmUtil.onlyNumber(request.getParameter("extraSeq")));
		uwExtraPremService.deleteUwExtraPrem(vo);
		model.addAttribute("message", "할증 삭제되었습니다.");
		return "forward:/nb/contract.do?cmd=detail&contNo=" + contNo;
	}

	/**
	 * 할증 단건 상세 (팝업)
	 */
	private String extraDetail(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		UwExtraPremVO vo = new UwExtraPremVO();
		vo.setContNo(CmmUtil.nvl(request.getParameter("contNo")));
		vo.setExtraSeq(CmmUtil.onlyNumber(request.getParameter("extraSeq")));
		model.addAttribute("extra", uwExtraPremService.selectUwExtraPrem(vo));
		model.addAttribute("contNo", vo.getContNo());
		return VIEW_DETAIL;
	}

	/**
	 * 할증 엑셀 다운로드
	 */
	private void extraExcel(HttpServletRequest request, HttpServletResponse response, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setSearchCondition("0");
		searchVO.setSearchKeyword(contNo);
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(9999);
		List<?> list = uwExtraPremService.selectUwExtraPremList(searchVO);

		response.setContentType("application/vnd.ms-excel");
		response.setHeader("Content-Disposition", "attachment; filename=\"extra_" + contNo + ".xls\"");
		HSSFWorkbook wb = new HSSFWorkbook();
		Sheet sheet = wb.createSheet("할증");
		Row head = sheet.createRow(0);
		head.createCell(0).setCellValue("청약번호");
		head.createCell(1).setCellValue("할증순번");
		head.createCell(2).setCellValue("할증유형");
		head.createCell(3).setCellValue("할증률");
		head.createCell(4).setCellValue("할증보험료");
		head.createCell(5).setCellValue("사유코드");
		int r = 1;
		for (Object o : list) {
			Map<?, ?> m = (Map<?, ?>) o;
			Row row = sheet.createRow(r++);
			row.createCell(0).setCellValue(CmmUtil.nvl(m.get("contNo")));
			row.createCell(1).setCellValue(CmmUtil.nvl(m.get("extraSeq")));
			row.createCell(2).setCellValue(CmmUtil.nvl(m.get("extraTypeCd")));
			row.createCell(3).setCellValue(CmmUtil.nvl(m.get("extraRate")));
			row.createCell(4).setCellValue(CmmUtil.nvl(m.get("extraAmt")));
			row.createCell(5).setCellValue(CmmUtil.nvl(m.get("reasonCd")));
		}
		wb.write(response.getOutputStream());
		wb.close();
	}

	/**
	 * 할증 입력값 검증. 오류 메시지 반환, 정상이면 null
	 */
	private String validateExtraPrem(UwExtraPremVO vo) {
		if (!CmmUtil.isEmpty(vo.getExtraSeq()) && vo.getExtraSeq().length() > 3) {
			return "할증순번 자릿수 초과";
		}
		if (!CmmUtil.isEmpty(vo.getExtraRate()) && vo.getExtraRate().length() > 5) {
			return "할증률 자릿수 초과";
		}
		if (!CmmUtil.isEmpty(vo.getExtraAmt()) && vo.getExtraAmt().length() > 12) {
			return "할증보험료 자릿수 초과";
		}
		if (CmmUtil.getByteLength(vo.getReasonCd()) > 6) {
			return "사유코드은(는) 6byte 이내로 입력하세요.";
		}
		return null;
	}


	/* ----------------------------------------------------------------------
	 * 심사이력 (cmd=judgeHistList / judgeHistSave / judgeHistDelete)
	 * ---------------------------------------------------------------------- */

	/**
	 * 심사이력 목록
	 */
	private String judgeHistList(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		if (CmmUtil.isEmpty(contNo)) {
			model.addAttribute("message", "청약번호가 없습니다.");
			return VIEW_ERROR;
		}
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setSearchCondition("0");
		searchVO.setSearchKeyword(contNo);
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(9999);
		List<?> list = uwJudgeHistService.selectUwJudgeHistList(searchVO);
		model.addAttribute("judgeHistList", list);
		model.addAttribute("contNo", contNo);
		return VIEW_DETAIL;
	}

	/**
	 * 심사이력 저장 (화면 그리드 다건, rowStatus I/U/D)
	 */
	private String judgeHistSave(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		NbContractVO cont = getContractForUpdate(contNo, model);
		if (cont == null) {
			return VIEW_ERROR;
		}
		String[] rowStatus = request.getParameterValues("rowStatus");
		if (rowStatus == null || rowStatus.length == 0) {
			model.addAttribute("message", "저장할 심사이력 데이터가 없습니다.");
			return VIEW_ERROR;
		}

		int insCnt = 0;
		int updCnt = 0;
		int delCnt = 0;
		for (int i = 0; i < rowStatus.length; i++) {
			UwJudgeHistVO vo = new UwJudgeHistVO();
			vo.setContNo(contNo);
			vo.setJudgeSeq(getParam(request, "judgeSeq", i));
			vo.setResultCd(getParam(request, "resultCd", i));
			vo.setGradeCd(getParam(request, "gradeCd", i));
			vo.setExtraRate(getParam(request, "extraRate", i));
			vo.setReasonCn(getParam(request, "reasonCn", i));
			vo.setAutoJudgeYn(getParam(request, "autoJudgeYn", i));
			vo.setJudgeUserId(getParam(request, "judgeUserId", i));
			vo.setJudgeDt(getParam(request, "judgeDt", i));
			vo.setRuleVer(getParam(request, "ruleVer", i));
			vo.setRegId(loginVO.getUserId());
			vo.setUpdId(loginVO.getUserId());

			if ("D".equals(rowStatus[i])) {
				uwJudgeHistService.deleteUwJudgeHist(vo);
				delCnt++;
				continue;
			}
			String err = validateJudgeHist(vo);
			if (err != null) {
				model.addAttribute("message", "심사이력 " + (i + 1) + "행 : " + err);
				return VIEW_ERROR;
			}
			if ("I".equals(rowStatus[i])) {
				uwJudgeHistService.insertUwJudgeHist(vo);
				insCnt++;
			} else if ("U".equals(rowStatus[i])) {
				uwJudgeHistService.updateUwJudgeHist(vo);
				updCnt++;
			}
		}
		LOGGER.info("judgeHistSave contNo=" + contNo + " I/U/D=" + insCnt + "/" + updCnt + "/" + delCnt + " by " + loginVO.getUserId());
		model.addAttribute("message", "심사이력 저장되었습니다. (등록 " + insCnt + ", 수정 " + updCnt + ", 삭제 " + delCnt + ")");
		return "forward:/nb/contract.do?cmd=detail&contNo=" + contNo;
	}

	/**
	 * 심사이력 단건 삭제
	 */
	private String judgeHistDelete(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		NbContractVO cont = getContractForUpdate(contNo, model);
		if (cont == null) {
			return VIEW_ERROR;
		}
		UwJudgeHistVO vo = new UwJudgeHistVO();
		vo.setContNo(contNo);
		vo.setJudgeSeq(CmmUtil.onlyNumber(request.getParameter("judgeSeq")));
		uwJudgeHistService.deleteUwJudgeHist(vo);
		model.addAttribute("message", "심사이력 삭제되었습니다.");
		return "forward:/nb/contract.do?cmd=detail&contNo=" + contNo;
	}

	/**
	 * 심사이력 단건 상세 (팝업)
	 */
	private String judgeHistDetail(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		UwJudgeHistVO vo = new UwJudgeHistVO();
		vo.setContNo(CmmUtil.nvl(request.getParameter("contNo")));
		vo.setJudgeSeq(CmmUtil.onlyNumber(request.getParameter("judgeSeq")));
		model.addAttribute("judgeHist", uwJudgeHistService.selectUwJudgeHist(vo));
		model.addAttribute("contNo", vo.getContNo());
		return VIEW_DETAIL;
	}

	/**
	 * 심사이력 엑셀 다운로드
	 */
	private void judgeHistExcel(HttpServletRequest request, HttpServletResponse response, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setSearchCondition("0");
		searchVO.setSearchKeyword(contNo);
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(9999);
		List<?> list = uwJudgeHistService.selectUwJudgeHistList(searchVO);

		response.setContentType("application/vnd.ms-excel");
		response.setHeader("Content-Disposition", "attachment; filename=\"judgeHist_" + contNo + ".xls\"");
		HSSFWorkbook wb = new HSSFWorkbook();
		Sheet sheet = wb.createSheet("심사이력");
		Row head = sheet.createRow(0);
		head.createCell(0).setCellValue("청약번호");
		head.createCell(1).setCellValue("심사순번");
		head.createCell(2).setCellValue("심사결과");
		head.createCell(3).setCellValue("심사등급");
		head.createCell(4).setCellValue("할증률");
		head.createCell(5).setCellValue("심사사유");
		head.createCell(6).setCellValue("자동심사여부");
		head.createCell(7).setCellValue("심사자");
		head.createCell(8).setCellValue("심사일시");
		head.createCell(9).setCellValue("룰버전");
		int r = 1;
		for (Object o : list) {
			Map<?, ?> m = (Map<?, ?>) o;
			Row row = sheet.createRow(r++);
			row.createCell(0).setCellValue(CmmUtil.nvl(m.get("contNo")));
			row.createCell(1).setCellValue(CmmUtil.nvl(m.get("judgeSeq")));
			row.createCell(2).setCellValue(CmmUtil.nvl(m.get("resultCd")));
			row.createCell(3).setCellValue(CmmUtil.nvl(m.get("gradeCd")));
			row.createCell(4).setCellValue(CmmUtil.nvl(m.get("extraRate")));
			row.createCell(5).setCellValue(CmmUtil.nvl(m.get("reasonCn")));
			row.createCell(6).setCellValue(CmmUtil.nvl(m.get("autoJudgeYn")));
			row.createCell(7).setCellValue(CmmUtil.nvl(m.get("judgeUserId")));
			row.createCell(8).setCellValue(CmmUtil.nvl(m.get("judgeDt")));
			row.createCell(9).setCellValue(CmmUtil.nvl(m.get("ruleVer")));
		}
		wb.write(response.getOutputStream());
		wb.close();
	}

	/**
	 * 심사이력 입력값 검증. 오류 메시지 반환, 정상이면 null
	 */
	private String validateJudgeHist(UwJudgeHistVO vo) {
		if (!CmmUtil.isEmpty(vo.getJudgeSeq()) && vo.getJudgeSeq().length() > 5) {
			return "심사순번 자릿수 초과";
		}
		if (!CmmUtil.isEmpty(vo.getExtraRate()) && vo.getExtraRate().length() > 5) {
			return "할증률 자릿수 초과";
		}
		if (CmmUtil.getByteLength(vo.getReasonCn()) > 4000) {
			return "심사사유은(는) 4000byte 이내로 입력하세요.";
		}
		if (!CmmUtil.isEmpty(vo.getAutoJudgeYn()) && !"Y".equals(vo.getAutoJudgeYn()) && !"N".equals(vo.getAutoJudgeYn())) {
			return "자동심사여부은(는) Y/N 만 가능합니다.";
		}
		if (CmmUtil.getByteLength(vo.getJudgeUserId()) > 20) {
			return "심사자은(는) 20byte 이내로 입력하세요.";
		}
		if (CmmUtil.getByteLength(vo.getJudgeDt()) > 14) {
			return "심사일시은(는) 14byte 이내로 입력하세요.";
		}
		if (CmmUtil.getByteLength(vo.getRuleVer()) > 10) {
			return "룰버전은(는) 10byte 이내로 입력하세요.";
		}
		return null;
	}


	/* ----------------------------------------------------------------------
	 * 수납 (cmd=rcptList / rcptSave / rcptDelete)
	 * ---------------------------------------------------------------------- */

	/**
	 * 수납 목록
	 */
	private String rcptList(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		if (CmmUtil.isEmpty(contNo)) {
			model.addAttribute("message", "청약번호가 없습니다.");
			return VIEW_ERROR;
		}
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setSearchCondition("0");
		searchVO.setSearchKeyword(contNo);
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(9999);
		List<?> list = rcReceiptService.retrieveRcReceiptList(searchVO);
		model.addAttribute("rcptList", list);
		model.addAttribute("contNo", contNo);
		return VIEW_DETAIL;
	}

	/**
	 * 수납 저장 (화면 그리드 다건, rowStatus I/U/D)
	 */
	private String rcptSave(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		NbContractVO cont = getContractForUpdate(contNo, model);
		if (cont == null) {
			return VIEW_ERROR;
		}
		String[] rowStatus = request.getParameterValues("rowStatus");
		if (rowStatus == null || rowStatus.length == 0) {
			model.addAttribute("message", "저장할 수납 데이터가 없습니다.");
			return VIEW_ERROR;
		}

		int insCnt = 0;
		int updCnt = 0;
		int delCnt = 0;
		for (int i = 0; i < rowStatus.length; i++) {
			RcReceiptVO vo = new RcReceiptVO();
			vo.setContNo(contNo);
			vo.setRcptSeq(getParam(request, "rcptSeq", i));
			vo.setRcptTypeCd(getParam(request, "rcptTypeCd", i));
			vo.setRcptAmt(getParam(request, "rcptAmt", i));
			vo.setRcptDt(getParam(request, "rcptDt", i));
			vo.setPayTimes(getParam(request, "payTimes", i));
			vo.setRcptMethodCd(getParam(request, "rcptMethodCd", i));
			vo.setCancelYn(getParam(request, "cancelYn", i));
			vo.setRegId(loginVO.getUserId());
			vo.setUpdId(loginVO.getUserId());

			if ("D".equals(rowStatus[i])) {
				rcReceiptService.removeRcReceipt(vo);
				delCnt++;
				continue;
			}
			String err = validateReceipt(vo);
			if (err != null) {
				model.addAttribute("message", "수납 " + (i + 1) + "행 : " + err);
				return VIEW_ERROR;
			}
			if ("I".equals(rowStatus[i])) {
				rcReceiptService.registRcReceipt(vo);
				insCnt++;
			} else if ("U".equals(rowStatus[i])) {
				rcReceiptService.modifyRcReceipt(vo);
				updCnt++;
			}
		}
		LOGGER.info("rcptSave contNo=" + contNo + " I/U/D=" + insCnt + "/" + updCnt + "/" + delCnt + " by " + loginVO.getUserId());
		model.addAttribute("message", "수납 저장되었습니다. (등록 " + insCnt + ", 수정 " + updCnt + ", 삭제 " + delCnt + ")");
		return "forward:/nb/contract.do?cmd=detail&contNo=" + contNo;
	}

	/**
	 * 수납 단건 삭제
	 */
	private String rcptDelete(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		NbContractVO cont = getContractForUpdate(contNo, model);
		if (cont == null) {
			return VIEW_ERROR;
		}
		RcReceiptVO vo = new RcReceiptVO();
		vo.setContNo(contNo);
		vo.setRcptSeq(CmmUtil.onlyNumber(request.getParameter("rcptSeq")));
		rcReceiptService.removeRcReceipt(vo);
		model.addAttribute("message", "수납 삭제되었습니다.");
		return "forward:/nb/contract.do?cmd=detail&contNo=" + contNo;
	}

	/**
	 * 수납 단건 상세 (팝업)
	 */
	private String rcptDetail(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		RcReceiptVO vo = new RcReceiptVO();
		vo.setContNo(CmmUtil.nvl(request.getParameter("contNo")));
		vo.setRcptSeq(CmmUtil.onlyNumber(request.getParameter("rcptSeq")));
		model.addAttribute("rcpt", rcReceiptService.retrieveRcReceipt(vo));
		model.addAttribute("contNo", vo.getContNo());
		return VIEW_DETAIL;
	}

	/**
	 * 수납 엑셀 다운로드
	 */
	private void rcptExcel(HttpServletRequest request, HttpServletResponse response, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setSearchCondition("0");
		searchVO.setSearchKeyword(contNo);
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(9999);
		List<?> list = rcReceiptService.retrieveRcReceiptList(searchVO);

		response.setContentType("application/vnd.ms-excel");
		response.setHeader("Content-Disposition", "attachment; filename=\"rcpt_" + contNo + ".xls\"");
		HSSFWorkbook wb = new HSSFWorkbook();
		Sheet sheet = wb.createSheet("수납");
		Row head = sheet.createRow(0);
		head.createCell(0).setCellValue("청약번호");
		head.createCell(1).setCellValue("수납순번");
		head.createCell(2).setCellValue("수납유형");
		head.createCell(3).setCellValue("수납금액");
		head.createCell(4).setCellValue("수납일");
		head.createCell(5).setCellValue("납입회차");
		head.createCell(6).setCellValue("수납방법");
		head.createCell(7).setCellValue("취소여부");
		int r = 1;
		for (Object o : list) {
			Map<?, ?> m = (Map<?, ?>) o;
			Row row = sheet.createRow(r++);
			row.createCell(0).setCellValue(CmmUtil.nvl(m.get("contNo")));
			row.createCell(1).setCellValue(CmmUtil.nvl(m.get("rcptSeq")));
			row.createCell(2).setCellValue(CmmUtil.nvl(m.get("rcptTypeCd")));
			row.createCell(3).setCellValue(CmmUtil.nvl(m.get("rcptAmt")));
			row.createCell(4).setCellValue(CmmUtil.nvl(m.get("rcptDt")));
			row.createCell(5).setCellValue(CmmUtil.nvl(m.get("payTimes")));
			row.createCell(6).setCellValue(CmmUtil.nvl(m.get("rcptMethodCd")));
			row.createCell(7).setCellValue(CmmUtil.nvl(m.get("cancelYn")));
		}
		wb.write(response.getOutputStream());
		wb.close();
	}

	/**
	 * 수납 입력값 검증. 오류 메시지 반환, 정상이면 null
	 */
	private String validateReceipt(RcReceiptVO vo) {
		if (!CmmUtil.isEmpty(vo.getRcptSeq()) && vo.getRcptSeq().length() > 5) {
			return "수납순번 자릿수 초과";
		}
		if (!CmmUtil.isEmpty(vo.getRcptAmt()) && vo.getRcptAmt().length() > 12) {
			return "수납금액 자릿수 초과";
		}
		if (!CmmUtil.isEmpty(vo.getRcptDt()) && !CmmUtil.isValidDate(vo.getRcptDt())) {
			return "수납일 날짜 형식 오류 : " + vo.getRcptDt();
		}
		if (!CmmUtil.isEmpty(vo.getPayTimes()) && vo.getPayTimes().length() > 4) {
			return "납입회차 자릿수 초과";
		}
		if (!CmmUtil.isEmpty(vo.getCancelYn()) && !"Y".equals(vo.getCancelYn()) && !"N".equals(vo.getCancelYn())) {
			return "취소여부은(는) Y/N 만 가능합니다.";
		}
		return null;
	}


	/* ----------------------------------------------------------------------
	 * 환급 (cmd=refundList / refundSave / refundDelete)
	 * ---------------------------------------------------------------------- */

	/**
	 * 환급 목록
	 */
	private String refundList(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		if (CmmUtil.isEmpty(contNo)) {
			model.addAttribute("message", "청약번호가 없습니다.");
			return VIEW_ERROR;
		}
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setSearchCondition("0");
		searchVO.setSearchKeyword(contNo);
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(9999);
		List<?> list = rcRefundService.retrieveRcRefundList(searchVO);
		model.addAttribute("refundList", list);
		model.addAttribute("contNo", contNo);
		return VIEW_DETAIL;
	}

	/**
	 * 환급 저장 (화면 그리드 다건, rowStatus I/U/D)
	 */
	private String refundSave(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		NbContractVO cont = getContractForUpdate(contNo, model);
		if (cont == null) {
			return VIEW_ERROR;
		}
		String[] rowStatus = request.getParameterValues("rowStatus");
		if (rowStatus == null || rowStatus.length == 0) {
			model.addAttribute("message", "저장할 환급 데이터가 없습니다.");
			return VIEW_ERROR;
		}

		int insCnt = 0;
		int updCnt = 0;
		int delCnt = 0;
		for (int i = 0; i < rowStatus.length; i++) {
			RcRefundVO vo = new RcRefundVO();
			vo.setContNo(contNo);
			vo.setRefundSeq(getParam(request, "refundSeq", i));
			vo.setRefundTypeCd(getParam(request, "refundTypeCd", i));
			vo.setRefundAmt(getParam(request, "refundAmt", i));
			vo.setBankCd(getParam(request, "bankCd", i));
			vo.setAcctNo(getParam(request, "acctNo", i));
			vo.setRefundDt(getParam(request, "refundDt", i));
			vo.setStatCd(getParam(request, "statCd", i));
			vo.setRegId(loginVO.getUserId());
			vo.setUpdId(loginVO.getUserId());

			if ("D".equals(rowStatus[i])) {
				rcRefundService.removeRcRefund(vo);
				delCnt++;
				continue;
			}
			String err = validateRefund(vo);
			if (err != null) {
				model.addAttribute("message", "환급 " + (i + 1) + "행 : " + err);
				return VIEW_ERROR;
			}
			if ("I".equals(rowStatus[i])) {
				rcRefundService.registRcRefund(vo);
				insCnt++;
			} else if ("U".equals(rowStatus[i])) {
				rcRefundService.modifyRcRefund(vo);
				updCnt++;
			}
		}
		LOGGER.info("refundSave contNo=" + contNo + " I/U/D=" + insCnt + "/" + updCnt + "/" + delCnt + " by " + loginVO.getUserId());
		model.addAttribute("message", "환급 저장되었습니다. (등록 " + insCnt + ", 수정 " + updCnt + ", 삭제 " + delCnt + ")");
		return "forward:/nb/contract.do?cmd=detail&contNo=" + contNo;
	}

	/**
	 * 환급 단건 삭제
	 */
	private String refundDelete(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		NbContractVO cont = getContractForUpdate(contNo, model);
		if (cont == null) {
			return VIEW_ERROR;
		}
		RcRefundVO vo = new RcRefundVO();
		vo.setContNo(contNo);
		vo.setRefundSeq(CmmUtil.onlyNumber(request.getParameter("refundSeq")));
		rcRefundService.removeRcRefund(vo);
		model.addAttribute("message", "환급 삭제되었습니다.");
		return "forward:/nb/contract.do?cmd=detail&contNo=" + contNo;
	}

	/**
	 * 환급 단건 상세 (팝업)
	 */
	private String refundDetail(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		RcRefundVO vo = new RcRefundVO();
		vo.setContNo(CmmUtil.nvl(request.getParameter("contNo")));
		vo.setRefundSeq(CmmUtil.onlyNumber(request.getParameter("refundSeq")));
		model.addAttribute("refund", rcRefundService.retrieveRcRefund(vo));
		model.addAttribute("contNo", vo.getContNo());
		return VIEW_DETAIL;
	}

	/**
	 * 환급 엑셀 다운로드
	 */
	private void refundExcel(HttpServletRequest request, HttpServletResponse response, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setSearchCondition("0");
		searchVO.setSearchKeyword(contNo);
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(9999);
		List<?> list = rcRefundService.retrieveRcRefundList(searchVO);

		response.setContentType("application/vnd.ms-excel");
		response.setHeader("Content-Disposition", "attachment; filename=\"refund_" + contNo + ".xls\"");
		HSSFWorkbook wb = new HSSFWorkbook();
		Sheet sheet = wb.createSheet("환급");
		Row head = sheet.createRow(0);
		head.createCell(0).setCellValue("청약번호");
		head.createCell(1).setCellValue("환급순번");
		head.createCell(2).setCellValue("환급유형");
		head.createCell(3).setCellValue("환급금액");
		head.createCell(4).setCellValue("은행코드");
		head.createCell(5).setCellValue("계좌번호");
		head.createCell(6).setCellValue("환급일");
		head.createCell(7).setCellValue("상태");
		int r = 1;
		for (Object o : list) {
			Map<?, ?> m = (Map<?, ?>) o;
			Row row = sheet.createRow(r++);
			row.createCell(0).setCellValue(CmmUtil.nvl(m.get("contNo")));
			row.createCell(1).setCellValue(CmmUtil.nvl(m.get("refundSeq")));
			row.createCell(2).setCellValue(CmmUtil.nvl(m.get("refundTypeCd")));
			row.createCell(3).setCellValue(CmmUtil.nvl(m.get("refundAmt")));
			row.createCell(4).setCellValue(CmmUtil.nvl(m.get("bankCd")));
			row.createCell(5).setCellValue(CmmUtil.nvl(m.get("acctNo")));
			row.createCell(6).setCellValue(CmmUtil.nvl(m.get("refundDt")));
			row.createCell(7).setCellValue(CmmUtil.nvl(m.get("statCd")));
		}
		wb.write(response.getOutputStream());
		wb.close();
	}

	/**
	 * 환급 입력값 검증. 오류 메시지 반환, 정상이면 null
	 */
	private String validateRefund(RcRefundVO vo) {
		if (!CmmUtil.isEmpty(vo.getRefundSeq()) && vo.getRefundSeq().length() > 3) {
			return "환급순번 자릿수 초과";
		}
		if (!CmmUtil.isEmpty(vo.getRefundAmt()) && vo.getRefundAmt().length() > 12) {
			return "환급금액 자릿수 초과";
		}
		if (CmmUtil.getByteLength(vo.getBankCd()) > 3) {
			return "은행코드은(는) 3byte 이내로 입력하세요.";
		}
		if (CmmUtil.getByteLength(vo.getAcctNo()) > 20) {
			return "계좌번호은(는) 20byte 이내로 입력하세요.";
		}
		if (!CmmUtil.isEmpty(vo.getRefundDt()) && !CmmUtil.isValidDate(vo.getRefundDt())) {
			return "환급일 날짜 형식 오류 : " + vo.getRefundDt();
		}
		return null;
	}


	/* ----------------------------------------------------------------------
	 * 자동이체 (cmd=autoTrList / autoTrSave / autoTrDelete)
	 * ---------------------------------------------------------------------- */

	/**
	 * 자동이체 목록
	 */
	private String autoTrList(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		if (CmmUtil.isEmpty(contNo)) {
			model.addAttribute("message", "청약번호가 없습니다.");
			return VIEW_ERROR;
		}
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setSearchCondition("0");
		searchVO.setSearchKeyword(contNo);
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(9999);
		List<?> list = rcAutoTransferService.retrieveRcAutoTransferList(searchVO);
		model.addAttribute("autoTrList", list);
		model.addAttribute("contNo", contNo);
		return VIEW_DETAIL;
	}

	/**
	 * 자동이체 저장 (화면 그리드 다건, rowStatus I/U/D)
	 */
	private String autoTrSave(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		NbContractVO cont = getContractForUpdate(contNo, model);
		if (cont == null) {
			return VIEW_ERROR;
		}
		String[] rowStatus = request.getParameterValues("rowStatus");
		if (rowStatus == null || rowStatus.length == 0) {
			model.addAttribute("message", "저장할 자동이체 데이터가 없습니다.");
			return VIEW_ERROR;
		}

		int insCnt = 0;
		int updCnt = 0;
		int delCnt = 0;
		for (int i = 0; i < rowStatus.length; i++) {
			RcAutoTransferVO vo = new RcAutoTransferVO();
			vo.setContNo(contNo);
			vo.setBankCd(getParam(request, "bankCd", i));
			vo.setAcctNo(getParam(request, "acctNo", i));
			vo.setDepositorNm(getParam(request, "depositorNm", i));
			vo.setTransferDd(getParam(request, "transferDd", i));
			vo.setAgreeDt(getParam(request, "agreeDt", i));
			vo.setStatCd(getParam(request, "statCd", i));
			vo.setRegId(loginVO.getUserId());
			vo.setUpdId(loginVO.getUserId());

			if ("D".equals(rowStatus[i])) {
				rcAutoTransferService.removeRcAutoTransfer(vo);
				delCnt++;
				continue;
			}
			String err = validateAutoTransfer(vo);
			if (err != null) {
				model.addAttribute("message", "자동이체 " + (i + 1) + "행 : " + err);
				return VIEW_ERROR;
			}
			if ("I".equals(rowStatus[i])) {
				rcAutoTransferService.registRcAutoTransfer(vo);
				insCnt++;
			} else if ("U".equals(rowStatus[i])) {
				rcAutoTransferService.modifyRcAutoTransfer(vo);
				updCnt++;
			}
		}
		LOGGER.info("autoTrSave contNo=" + contNo + " I/U/D=" + insCnt + "/" + updCnt + "/" + delCnt + " by " + loginVO.getUserId());
		model.addAttribute("message", "자동이체 저장되었습니다. (등록 " + insCnt + ", 수정 " + updCnt + ", 삭제 " + delCnt + ")");
		return "forward:/nb/contract.do?cmd=detail&contNo=" + contNo;
	}

	/**
	 * 자동이체 단건 삭제
	 */
	private String autoTrDelete(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		NbContractVO cont = getContractForUpdate(contNo, model);
		if (cont == null) {
			return VIEW_ERROR;
		}
		RcAutoTransferVO vo = new RcAutoTransferVO();
		vo.setContNo(contNo);

		rcAutoTransferService.removeRcAutoTransfer(vo);
		model.addAttribute("message", "자동이체 삭제되었습니다.");
		return "forward:/nb/contract.do?cmd=detail&contNo=" + contNo;
	}

	/**
	 * 자동이체 단건 상세 (팝업)
	 */
	private String autoTrDetail(HttpServletRequest request, ModelMap model, LoginVO loginVO) throws Exception {
		RcAutoTransferVO vo = new RcAutoTransferVO();
		vo.setContNo(CmmUtil.nvl(request.getParameter("contNo")));

		model.addAttribute("autoTr", rcAutoTransferService.retrieveRcAutoTransfer(vo));
		model.addAttribute("contNo", vo.getContNo());
		return VIEW_DETAIL;
	}

	/**
	 * 자동이체 엑셀 다운로드
	 */
	private void autoTrExcel(HttpServletRequest request, HttpServletResponse response, LoginVO loginVO) throws Exception {
		String contNo = CmmUtil.nvl(request.getParameter("contNo"));
		CmmDefaultVO searchVO = new CmmDefaultVO();
		searchVO.setSearchCondition("0");
		searchVO.setSearchKeyword(contNo);
		searchVO.setFirstIndex(0);
		searchVO.setLastIndex(9999);
		List<?> list = rcAutoTransferService.retrieveRcAutoTransferList(searchVO);

		response.setContentType("application/vnd.ms-excel");
		response.setHeader("Content-Disposition", "attachment; filename=\"autoTr_" + contNo + ".xls\"");
		HSSFWorkbook wb = new HSSFWorkbook();
		Sheet sheet = wb.createSheet("자동이체");
		Row head = sheet.createRow(0);
		head.createCell(0).setCellValue("청약번호");
		head.createCell(1).setCellValue("은행코드");
		head.createCell(2).setCellValue("계좌번호");
		head.createCell(3).setCellValue("예금주");
		head.createCell(4).setCellValue("이체일");
		head.createCell(5).setCellValue("동의일");
		head.createCell(6).setCellValue("상태");
		int r = 1;
		for (Object o : list) {
			Map<?, ?> m = (Map<?, ?>) o;
			Row row = sheet.createRow(r++);
			row.createCell(0).setCellValue(CmmUtil.nvl(m.get("contNo")));
			row.createCell(1).setCellValue(CmmUtil.nvl(m.get("bankCd")));
			row.createCell(2).setCellValue(CmmUtil.nvl(m.get("acctNo")));
			row.createCell(3).setCellValue(CmmUtil.nvl(m.get("depositorNm")));
			row.createCell(4).setCellValue(CmmUtil.nvl(m.get("transferDd")));
			row.createCell(5).setCellValue(CmmUtil.nvl(m.get("agreeDt")));
			row.createCell(6).setCellValue(CmmUtil.nvl(m.get("statCd")));
		}
		wb.write(response.getOutputStream());
		wb.close();
	}

	/**
	 * 자동이체 입력값 검증. 오류 메시지 반환, 정상이면 null
	 */
	private String validateAutoTransfer(RcAutoTransferVO vo) {
		if (CmmUtil.getByteLength(vo.getBankCd()) > 3) {
			return "은행코드은(는) 3byte 이내로 입력하세요.";
		}
		if (CmmUtil.getByteLength(vo.getAcctNo()) > 20) {
			return "계좌번호은(는) 20byte 이내로 입력하세요.";
		}
		if (CmmUtil.getByteLength(vo.getDepositorNm()) > 50) {
			return "예금주은(는) 50byte 이내로 입력하세요.";
		}
		if (CmmUtil.getByteLength(vo.getTransferDd()) > 2) {
			return "이체일은(는) 2byte 이내로 입력하세요.";
		}
		if (!CmmUtil.isEmpty(vo.getAgreeDt()) && !CmmUtil.isValidDate(vo.getAgreeDt())) {
			return "동의일 날짜 형식 오류 : " + vo.getAgreeDt();
		}
		return null;
	}

}
