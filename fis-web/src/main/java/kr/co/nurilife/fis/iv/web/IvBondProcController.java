package kr.co.nurilife.fis.iv.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.iv.service.IvBondFlow;
import kr.co.nurilife.fis.iv.service.IvBondProcService;
import kr.co.nurilife.fis.iv.service.IvBondService;
import kr.co.nurilife.fis.iv.service.IvBondVO;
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
 * @Class Name : IvBondProcController.java
 * @Description : 채권투자 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.07     정수진         최초생성
 * @ 2018.05.04     김성훈         CSR-2018-0852 개인정보 마스킹 적용
 * @ 2018.07.08     박지영         CSR-2018-0284 정렬순서 변경
 * @ 2023.03.23     조은비         CSR-2023-0241 신규 상품 대응
 *
 * @author 누리생명 회계·결산시스템 개발팀 (정수진)
 * @since 2012.04.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class IvBondProcController {

	@Resource(name = "ivBondService")
	private IvBondService ivBondService;

	@Resource(name = "ivBondProcService")
	private IvBondProcService ivBondProcService;

	/**
	 * 채권투자 처리 화면
	 */
	@RequestMapping(value = "/iv/ivBond/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("bondNo") String bondNo, ModelMap model) throws Exception {
		IvBondVO vo = new IvBondVO();
		vo.setBondNo(bondNo);
		vo = ivBondService.selectIvBond(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", IvBondFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", IvBondFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", ivBondProcService.retrieveHistory(bondNo));
		return "iv/ivBond/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/iv/ivBond/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("bondNo") String bondNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(bondNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", IvBondFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("bondNo", bondNo);
		return "redirect:/iv/ivBond/proc.do";
	}

	private void apply(String bondNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("requestAprv".equals(action)) {
			ivBondProcService.requestAprv(bondNo, user, reasonCn);
		} else if ("approve".equals(action)) {
			ivBondProcService.approve(bondNo, user, reasonCn);
		} else if ("reject".equals(action)) {
			ivBondProcService.reject(bondNo, user, reasonCn);
		} else if ("post".equals(action)) {
			ivBondProcService.post(bondNo, user, reasonCn);
		} else if ("cancel".equals(action)) {
			ivBondProcService.cancel(bondNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 채권투자 상태별 현황
	 */
	@RequestMapping(value = "/iv/ivBond/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", ivBondProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", IvBondFlow.RULE.getStateNames());
		return "iv/ivBond/summary";
	}
}
