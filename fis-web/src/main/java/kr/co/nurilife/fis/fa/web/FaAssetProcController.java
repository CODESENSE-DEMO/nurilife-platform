package kr.co.nurilife.fis.fa.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.fa.service.FaAssetFlow;
import kr.co.nurilife.fis.fa.service.FaAssetProcService;
import kr.co.nurilife.fis.fa.service.FaAssetService;
import kr.co.nurilife.fis.fa.service.FaAssetVO;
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
 * @Class Name : FaAssetProcController.java
 * @Description : 고정자산 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.06     권혁진         최초생성
 * @ 2013.07.16     한승우         CSR-2013-0260 차세대 전환 대응
 *
 * @author 누리생명 회계·결산시스템 개발팀 (권혁진)
 * @since 2012.04.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class FaAssetProcController {

	@Resource(name = "faAssetService")
	private FaAssetService faAssetService;

	@Resource(name = "faAssetProcService")
	private FaAssetProcService faAssetProcService;

	/**
	 * 고정자산 처리 화면
	 */
	@RequestMapping(value = "/fa/faAsset/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("assetNo") String assetNo, ModelMap model) throws Exception {
		FaAssetVO vo = new FaAssetVO();
		vo.setAssetNo(assetNo);
		vo = faAssetService.selectFaAsset(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", FaAssetFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", FaAssetFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", faAssetProcService.retrieveHistory(assetNo));
		return "fa/faAsset/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/fa/faAsset/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("assetNo") String assetNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(assetNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", FaAssetFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("assetNo", assetNo);
		return "redirect:/fa/faAsset/proc.do";
	}

	private void apply(String assetNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("requestAprv".equals(action)) {
			faAssetProcService.requestAprv(assetNo, user, reasonCn);
		} else if ("approve".equals(action)) {
			faAssetProcService.approve(assetNo, user, reasonCn);
		} else if ("reject".equals(action)) {
			faAssetProcService.reject(assetNo, user, reasonCn);
		} else if ("post".equals(action)) {
			faAssetProcService.post(assetNo, user, reasonCn);
		} else if ("cancel".equals(action)) {
			faAssetProcService.cancel(assetNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 고정자산 상태별 현황
	 */
	@RequestMapping(value = "/fa/faAsset/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", faAssetProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", FaAssetFlow.RULE.getStateNames());
		return "fa/faAsset/summary";
	}
}
