package kr.co.nurilife.cpt.bd.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.bd.service.BdNoticeFlow;
import kr.co.nurilife.cpt.bd.service.BdNoticeProcService;
import kr.co.nurilife.cpt.bd.service.BdNoticeService;
import kr.co.nurilife.cpt.bd.service.BdNoticeVO;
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
 * @Class Name : BdNoticeProcController.java
 * @Description : 공지사항 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.24     임재현         최초생성
 * @ 2022.09.15     강민호         CSR-2022-0278 상품 개정 반영
 * @ 2022.10.05     박지영         CSR-2022-0723 성능 개선(인덱스 힌트 추가)
 * @ 2024.07.06     신미경         CSR-2024-0888 조회조건 추가
 *
 * @author 누리생명 고객포털 개발팀 (임재현)
 * @since 2018.03.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class BdNoticeProcController {

	@Resource(name = "bdNoticeService")
	private BdNoticeService bdNoticeService;

	@Resource(name = "bdNoticeProcService")
	private BdNoticeProcService bdNoticeProcService;

	/**
	 * 공지사항 처리 화면
	 */
	@RequestMapping(value = "/bd/bdNotice/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("noticeNo") String noticeNo, ModelMap model) throws Exception {
		BdNoticeVO vo = new BdNoticeVO();
		vo.setNoticeNo(noticeNo);
		vo = bdNoticeService.retrieveBdNotice(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", BdNoticeFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", BdNoticeFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", bdNoticeProcService.retrieveHistory(noticeNo));
		return "bd/bdNotice/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/bd/bdNotice/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("noticeNo") String noticeNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(noticeNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", BdNoticeFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("noticeNo", noticeNo);
		return "redirect:/bd/bdNotice/proc.do";
	}

	private void apply(String noticeNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("verify".equals(action)) {
			bdNoticeProcService.verify(noticeNo, user, reasonCn);
		} else if ("receive".equals(action)) {
			bdNoticeProcService.receive(noticeNo, user, reasonCn);
		} else if ("supplement".equals(action)) {
			bdNoticeProcService.supplement(noticeNo, user, reasonCn);
		} else if ("complete".equals(action)) {
			bdNoticeProcService.complete(noticeNo, user, reasonCn);
		} else if ("withdraw".equals(action)) {
			bdNoticeProcService.withdraw(noticeNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 공지사항 상태별 현황
	 */
	@RequestMapping(value = "/bd/bdNotice/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", bdNoticeProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", BdNoticeFlow.RULE.getStateNames());
		return "bd/bdNotice/summary";
	}
}
