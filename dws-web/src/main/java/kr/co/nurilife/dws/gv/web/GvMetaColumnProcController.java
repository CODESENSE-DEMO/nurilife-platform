package kr.co.nurilife.dws.gv.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.gv.service.GvMetaColumnFlow;
import kr.co.nurilife.dws.gv.service.GvMetaColumnProcService;
import kr.co.nurilife.dws.gv.service.GvMetaColumnService;
import kr.co.nurilife.dws.gv.service.GvMetaColumnVO;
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
 * @Class Name : GvMetaColumnProcController.java
 * @Description : 컬럼메타 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.24     윤태식         최초생성
 * @ 2018.08.16     윤태식         CSR-2018-0891 성능 개선(인덱스 힌트 추가)
 * @ 2021.09.13     강민호         CSR-2021-0024 불필요 로그 정리
 *
 * @author 누리생명 정보계시스템 개발팀 (윤태식)
 * @since 2017.01.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class GvMetaColumnProcController {

	@Resource(name = "gvMetaColumnService")
	private GvMetaColumnService gvMetaColumnService;

	@Resource(name = "gvMetaColumnProcService")
	private GvMetaColumnProcService gvMetaColumnProcService;

	/**
	 * 컬럼메타 처리 화면
	 */
	@RequestMapping(value = "/gv/gvMetaColumn/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("metaNo") String metaNo, ModelMap model) throws Exception {
		GvMetaColumnVO vo = new GvMetaColumnVO();
		vo.setMetaNo(metaNo);
		vo = gvMetaColumnService.retrieveGvMetaColumn(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", GvMetaColumnFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", GvMetaColumnFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", gvMetaColumnProcService.retrieveHistory(metaNo));
		return "gv/gvMetaColumn/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/gv/gvMetaColumn/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("metaNo") String metaNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(metaNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", GvMetaColumnFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("metaNo", metaNo);
		return "redirect:/gv/gvMetaColumn/proc.do";
	}

	private void apply(String metaNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("extract".equals(action)) {
			gvMetaColumnProcService.extract(metaNo, user, reasonCn);
		} else if ("cleanse".equals(action)) {
			gvMetaColumnProcService.cleanse(metaNo, user, reasonCn);
		} else if ("load".equals(action)) {
			gvMetaColumnProcService.load(metaNo, user, reasonCn);
		} else if ("verify".equals(action)) {
			gvMetaColumnProcService.verify(metaNo, user, reasonCn);
		} else if ("fail".equals(action)) {
			gvMetaColumnProcService.fail(metaNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 컬럼메타 상태별 현황
	 */
	@RequestMapping(value = "/gv/gvMetaColumn/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", gvMetaColumnProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", GvMetaColumnFlow.RULE.getStateNames());
		return "gv/gvMetaColumn/summary";
	}
}
