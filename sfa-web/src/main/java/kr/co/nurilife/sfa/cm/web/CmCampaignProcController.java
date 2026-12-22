package kr.co.nurilife.sfa.cm.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.cm.service.CmCampaignFlow;
import kr.co.nurilife.sfa.cm.service.CmCampaignProcService;
import kr.co.nurilife.sfa.cm.service.CmCampaignService;
import kr.co.nurilife.sfa.cm.service.CmCampaignVO;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.flow.FlowException;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.common.vo.LoginVO;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * @Class Name : CmCampaignProcController.java
 * @Description : 캠페인 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.26     황보람         최초생성
 * @ 2017.04.03     정수진         CSR-2017-0256 조회조건 추가
 * @ 2019.04.18     최동욱         CSR-2019-0072 권한 체크 추가
 * @ 2020.01.13     황보람         CSR-2020-0261 정렬순서 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (황보람)
 * @since 2015.07.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CmCampaignProcController {

	@Resource(name = "cmCampaignService")
	private CmCampaignService cmCampaignService;

	@Resource(name = "cmCampaignProcService")
	private CmCampaignProcService cmCampaignProcService;

	/**
	 * 캠페인 처리 화면
	 */
	@RequestMapping(value = "/cm/cmCampaign/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("campNo") String campNo, ModelMap model) throws Exception {
		CmCampaignVO vo = new CmCampaignVO();
		vo.setCampNo(campNo);
		vo = cmCampaignService.retrieveCmCampaign(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", CmCampaignFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", CmCampaignFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", cmCampaignProcService.retrieveHistory(campNo));
		return "cm/cmCampaign/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/cm/cmCampaign/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("campNo") String campNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(campNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", CmCampaignFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("campNo", campNo);
		return "redirect:/cm/cmCampaign/proc.do";
	}

	private void apply(String campNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("assign".equals(action)) {
			cmCampaignProcService.assign(campNo, user, reasonCn);
		} else if ("start".equals(action)) {
			cmCampaignProcService.start(campNo, user, reasonCn);
		} else if ("hold".equals(action)) {
			cmCampaignProcService.hold(campNo, user, reasonCn);
		} else if ("complete".equals(action)) {
			cmCampaignProcService.complete(campNo, user, reasonCn);
		} else if ("close".equals(action)) {
			cmCampaignProcService.close(campNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 캠페인 상태별 현황
	 */
	@RequestMapping(value = "/cm/cmCampaign/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", cmCampaignProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", CmCampaignFlow.RULE.getStateNames());
		return "cm/cmCampaign/summary";
	}
}
