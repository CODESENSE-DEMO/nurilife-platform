package kr.co.nurilife.cpt.my.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.my.service.MySimulationFlow;
import kr.co.nurilife.cpt.my.service.MySimulationProcService;
import kr.co.nurilife.cpt.my.service.MySimulationService;
import kr.co.nurilife.cpt.my.service.MySimulationVO;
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
 * @Class Name : MySimulationProcController.java
 * @Description : 해약환급금조회 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.17     신미경         최초생성
 * @ 2020.01.20     윤태식         CSR-2020-0105 신규 상품 대응
 * @ 2021.07.18     신미경         CSR-2021-0519 권한 체크 추가
 * @ 2022.12.01     한승우         CSR-2022-0228 상품 개정 반영
 * @ 2023.07.06     한승우         CSR-2023-0448 검색조건 기본값 변경
 *
 * @author 누리생명 고객포털 개발팀 (신미경)
 * @since 2018.03.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class MySimulationProcController {

	@Resource(name = "mySimulationService")
	private MySimulationService mySimulationService;

	@Resource(name = "mySimulationProcService")
	private MySimulationProcService mySimulationProcService;

	/**
	 * 해약환급금조회 처리 화면
	 */
	@RequestMapping(value = "/my/mySimulation/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("simulNo") String simulNo, ModelMap model) throws Exception {
		MySimulationVO vo = new MySimulationVO();
		vo.setSimulNo(simulNo);
		vo = mySimulationService.retrieveMySimulation(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", MySimulationFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", MySimulationFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", mySimulationProcService.retrieveHistory(simulNo));
		return "my/mySimulation/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/my/mySimulation/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("simulNo") String simulNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(simulNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", MySimulationFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("simulNo", simulNo);
		return "redirect:/my/mySimulation/proc.do";
	}

	private void apply(String simulNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("verify".equals(action)) {
			mySimulationProcService.verify(simulNo, user, reasonCn);
		} else if ("receive".equals(action)) {
			mySimulationProcService.receive(simulNo, user, reasonCn);
		} else if ("supplement".equals(action)) {
			mySimulationProcService.supplement(simulNo, user, reasonCn);
		} else if ("complete".equals(action)) {
			mySimulationProcService.complete(simulNo, user, reasonCn);
		} else if ("withdraw".equals(action)) {
			mySimulationProcService.withdraw(simulNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 해약환급금조회 상태별 현황
	 */
	@RequestMapping(value = "/my/mySimulation/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", mySimulationProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", MySimulationFlow.RULE.getStateNames());
		return "my/mySimulation/summary";
	}
}
