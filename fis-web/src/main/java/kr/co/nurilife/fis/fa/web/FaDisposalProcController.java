package kr.co.nurilife.fis.fa.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.fa.service.FaDisposalFlow;
import kr.co.nurilife.fis.fa.service.FaDisposalProcService;
import kr.co.nurilife.fis.fa.service.FaDisposalService;
import kr.co.nurilife.fis.fa.service.FaDisposalVO;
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
 * @Class Name : FaDisposalProcController.java
 * @Description : 자산처분 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.14     최동욱         최초생성
 * @ 2013.03.23     최동욱         CSR-2013-0824 화면 항목 변경
 * @ 2013.07.08     신미경         CSR-2013-0129 권한 체크 추가
 * @ 2016.02.19     강민호         CSR-2016-0603 화면 항목 변경
 * @ 2024.03.22     신미경         CSR-2024-0803 금감원 지적사항 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (최동욱)
 * @since 2012.04.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class FaDisposalProcController {

	@Resource(name = "faDisposalService")
	private FaDisposalService faDisposalService;

	@Resource(name = "faDisposalProcService")
	private FaDisposalProcService faDisposalProcService;

	/**
	 * 자산처분 처리 화면
	 */
	@RequestMapping(value = "/fa/faDisposal/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("disposalNo") String disposalNo, ModelMap model) throws Exception {
		FaDisposalVO vo = new FaDisposalVO();
		vo.setDisposalNo(disposalNo);
		vo = faDisposalService.selectFaDisposal(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", FaDisposalFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", FaDisposalFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", faDisposalProcService.retrieveHistory(disposalNo));
		return "fa/faDisposal/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/fa/faDisposal/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("disposalNo") String disposalNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(disposalNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", FaDisposalFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("disposalNo", disposalNo);
		return "redirect:/fa/faDisposal/proc.do";
	}

	private void apply(String disposalNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("requestAprv".equals(action)) {
			faDisposalProcService.requestAprv(disposalNo, user, reasonCn);
		} else if ("approve".equals(action)) {
			faDisposalProcService.approve(disposalNo, user, reasonCn);
		} else if ("reject".equals(action)) {
			faDisposalProcService.reject(disposalNo, user, reasonCn);
		} else if ("post".equals(action)) {
			faDisposalProcService.post(disposalNo, user, reasonCn);
		} else if ("cancel".equals(action)) {
			faDisposalProcService.cancel(disposalNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 자산처분 상태별 현황
	 */
	@RequestMapping(value = "/fa/faDisposal/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", faDisposalProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", FaDisposalFlow.RULE.getStateNames());
		return "fa/faDisposal/summary";
	}
}
