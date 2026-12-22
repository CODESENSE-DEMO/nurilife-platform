package kr.co.nurilife.dws.dm.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.dm.service.DmDimProductFlow;
import kr.co.nurilife.dws.dm.service.DmDimProductProcService;
import kr.co.nurilife.dws.dm.service.DmDimProductService;
import kr.co.nurilife.dws.dm.service.DmDimProductVO;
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
 * @Class Name : DmDimProductProcController.java
 * @Description : 상품차원 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.19     강민호         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (강민호)
 * @since 2017.01.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class DmDimProductProcController {

	@Resource(name = "dmDimProductService")
	private DmDimProductService dmDimProductService;

	@Resource(name = "dmDimProductProcService")
	private DmDimProductProcService dmDimProductProcService;

	/**
	 * 상품차원 처리 화면
	 */
	@RequestMapping(value = "/dm/dmDimProduct/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("prodKey") String prodKey, ModelMap model) throws Exception {
		DmDimProductVO vo = new DmDimProductVO();
		vo.setProdKey(prodKey);
		vo = dmDimProductService.retrieveDmDimProduct(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", DmDimProductFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", DmDimProductFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", dmDimProductProcService.retrieveHistory(prodKey));
		return "dm/dmDimProduct/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/dm/dmDimProduct/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("prodKey") String prodKey, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(prodKey, action, reasonCn, user);
			redirect.addFlashAttribute("message", DmDimProductFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("prodKey", prodKey);
		return "redirect:/dm/dmDimProduct/proc.do";
	}

	private void apply(String prodKey, String action, String reasonCn, LoginVO user) throws Exception {
		if ("extract".equals(action)) {
			dmDimProductProcService.extract(prodKey, user, reasonCn);
		} else if ("cleanse".equals(action)) {
			dmDimProductProcService.cleanse(prodKey, user, reasonCn);
		} else if ("load".equals(action)) {
			dmDimProductProcService.load(prodKey, user, reasonCn);
		} else if ("verify".equals(action)) {
			dmDimProductProcService.verify(prodKey, user, reasonCn);
		} else if ("fail".equals(action)) {
			dmDimProductProcService.fail(prodKey, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 상품차원 상태별 현황
	 */
	@RequestMapping(value = "/dm/dmDimProduct/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", dmDimProductProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", DmDimProductFlow.RULE.getStateNames());
		return "dm/dmDimProduct/summary";
	}
}
