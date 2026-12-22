package kr.co.nurilife.ccs.ws.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.ws.service.WsForecastFlow;
import kr.co.nurilife.ccs.ws.service.WsForecastProcService;
import kr.co.nurilife.ccs.ws.service.WsForecastService;
import kr.co.nurilife.ccs.ws.service.WsForecastVO;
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
 * @Class Name : WsForecastProcController.java
 * @Description : 콜예측 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.03     강민호         최초생성
 * @ 2015.10.18     박지영         CSR-2015-0126 조회조건 추가
 * @ 2019.05.15     한승우         CSR-2019-0312 페이징 오류 수정
 * @ 2021.12.22     조은비         CSR-2021-0304 성능 개선(인덱스 힌트 추가)
 * @ 2023.03.03     신미경         CSR-2023-0550 금감원 지적사항 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (강민호)
 * @since 2013.09.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class WsForecastProcController {

	@Resource(name = "wsForecastService")
	private WsForecastService wsForecastService;

	@Resource(name = "wsForecastProcService")
	private WsForecastProcService wsForecastProcService;

	/**
	 * 콜예측 처리 화면
	 */
	@RequestMapping(value = "/ws/wsForecast/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("forecastNo") String forecastNo, ModelMap model) throws Exception {
		WsForecastVO vo = new WsForecastVO();
		vo.setForecastNo(forecastNo);
		vo = wsForecastService.selectWsForecast(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", WsForecastFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", WsForecastFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", wsForecastProcService.retrieveHistory(forecastNo));
		return "ws/wsForecast/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/ws/wsForecast/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("forecastNo") String forecastNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(forecastNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", WsForecastFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("forecastNo", forecastNo);
		return "redirect:/ws/wsForecast/proc.do";
	}

	private void apply(String forecastNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("allocate".equals(action)) {
			wsForecastProcService.allocate(forecastNo, user, reasonCn);
		} else if ("begin".equals(action)) {
			wsForecastProcService.begin(forecastNo, user, reasonCn);
		} else if ("transfer".equals(action)) {
			wsForecastProcService.transfer(forecastNo, user, reasonCn);
		} else if ("finish".equals(action)) {
			wsForecastProcService.finish(forecastNo, user, reasonCn);
		} else if ("terminate".equals(action)) {
			wsForecastProcService.terminate(forecastNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 콜예측 상태별 현황
	 */
	@RequestMapping(value = "/ws/wsForecast/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", wsForecastProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", WsForecastFlow.RULE.getStateNames());
		return "ws/wsForecast/summary";
	}
}
