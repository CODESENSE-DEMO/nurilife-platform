package kr.co.nurilife.fis.ar.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.ar.service.ArSuspenseFlow;
import kr.co.nurilife.fis.ar.service.ArSuspenseProcService;
import kr.co.nurilife.fis.ar.service.ArSuspenseService;
import kr.co.nurilife.fis.ar.service.ArSuspenseVO;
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
 * @Class Name : ArSuspenseProcController.java
 * @Description : 가수금 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.12     서준호         최초생성
 * @ 2014.06.22     김성훈         CSR-2014-0683 정렬순서 변경
 * @ 2016.12.07     한승우         CSR-2016-0074 조회조건 추가
 * @ 2018.09.17     임재현         CSR-2018-0705 차세대 전환 대응
 * @ 2019.06.16     신미경         CSR-2019-0697 금감원 지적사항 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (서준호)
 * @since 2012.04.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class ArSuspenseProcController {

	@Resource(name = "arSuspenseService")
	private ArSuspenseService arSuspenseService;

	@Resource(name = "arSuspenseProcService")
	private ArSuspenseProcService arSuspenseProcService;

	/**
	 * 가수금 처리 화면
	 */
	@RequestMapping(value = "/ar/arSuspense/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("suspNo") String suspNo, ModelMap model) throws Exception {
		ArSuspenseVO vo = new ArSuspenseVO();
		vo.setSuspNo(suspNo);
		vo = arSuspenseService.selectArSuspense(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", ArSuspenseFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", ArSuspenseFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", arSuspenseProcService.retrieveHistory(suspNo));
		return "ar/arSuspense/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/ar/arSuspense/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("suspNo") String suspNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(suspNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", ArSuspenseFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("suspNo", suspNo);
		return "redirect:/ar/arSuspense/proc.do";
	}

	private void apply(String suspNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("requestAprv".equals(action)) {
			arSuspenseProcService.requestAprv(suspNo, user, reasonCn);
		} else if ("approve".equals(action)) {
			arSuspenseProcService.approve(suspNo, user, reasonCn);
		} else if ("reject".equals(action)) {
			arSuspenseProcService.reject(suspNo, user, reasonCn);
		} else if ("post".equals(action)) {
			arSuspenseProcService.post(suspNo, user, reasonCn);
		} else if ("cancel".equals(action)) {
			arSuspenseProcService.cancel(suspNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 가수금 상태별 현황
	 */
	@RequestMapping(value = "/ar/arSuspense/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", arSuspenseProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", ArSuspenseFlow.RULE.getStateNames());
		return "ar/arSuspense/summary";
	}
}
