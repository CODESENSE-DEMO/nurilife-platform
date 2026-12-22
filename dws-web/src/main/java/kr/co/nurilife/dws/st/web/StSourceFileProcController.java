package kr.co.nurilife.dws.st.web;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.st.service.StSourceFileFlow;
import kr.co.nurilife.dws.st.service.StSourceFileProcService;
import kr.co.nurilife.dws.st.service.StSourceFileService;
import kr.co.nurilife.dws.st.service.StSourceFileVO;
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
 * @Class Name : StSourceFileProcController.java
 * @Description : 원천파일 처리/현황 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.21     황보람         최초생성
 * @ 2019.02.24     조은비         CSR-2019-0300 신규 상품 대응
 * @ 2019.06.09     윤태식         CSR-2019-0522 개인정보 마스킹 적용
 * @ 2020.01.08     강민호         CSR-2020-0521 신규 상품 대응
 * @ 2023.12.26     조은비         CSR-2023-0002 권한 체크 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (황보람)
 * @since 2017.01.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class StSourceFileProcController {

	@Resource(name = "stSourceFileService")
	private StSourceFileService stSourceFileService;

	@Resource(name = "stSourceFileProcService")
	private StSourceFileProcService stSourceFileProcService;

	/**
	 * 원천파일 처리 화면
	 */
	@RequestMapping(value = "/st/stSourceFile/proc.do", method = RequestMethod.GET)
	public String proc(@RequestParam("srcFileNo") String srcFileNo, ModelMap model) throws Exception {
		StSourceFileVO vo = new StSourceFileVO();
		vo.setSrcFileNo(srcFileNo);
		vo = stSourceFileService.retrieveStSourceFile(vo);
		model.addAttribute("result", vo);
		model.addAttribute("statNm", StSourceFileFlow.RULE.stateName(vo.getStatCd()));
		model.addAttribute("actions", StSourceFileFlow.actionsOf(vo.getStatCd()));
		model.addAttribute("histList", stSourceFileProcService.retrieveHistory(srcFileNo));
		return "st/stSourceFile/proc";
	}

	/**
	 * 상태를 바꾼다. 업무 규칙에 걸리면 메시지를 들고 처리 화면으로 돌아간다.
	 */
	@RequestMapping(value = "/st/stSourceFile/procAction.do", method = RequestMethod.POST)
	public String procAction(@RequestParam("srcFileNo") String srcFileNo, @RequestParam("action") String action,
			@RequestParam(value = "reasonCn", required = false) String reasonCn, HttpSession session, RedirectAttributes redirect) throws Exception {
		LoginVO user = (LoginVO) session.getAttribute("loginVO");
		try {
			apply(srcFileNo, action, reasonCn, user);
			redirect.addFlashAttribute("message", StSourceFileFlow.actionName(action) + " 처리했습니다.");
		} catch (BizRuleException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		} catch (FlowException e) {
			redirect.addFlashAttribute("message", e.getMessage());
		}
		redirect.addAttribute("srcFileNo", srcFileNo);
		return "redirect:/st/stSourceFile/proc.do";
	}

	private void apply(String srcFileNo, String action, String reasonCn, LoginVO user) throws Exception {
		if ("extract".equals(action)) {
			stSourceFileProcService.extract(srcFileNo, user, reasonCn);
		} else if ("cleanse".equals(action)) {
			stSourceFileProcService.cleanse(srcFileNo, user, reasonCn);
		} else if ("load".equals(action)) {
			stSourceFileProcService.load(srcFileNo, user, reasonCn);
		} else if ("verify".equals(action)) {
			stSourceFileProcService.verify(srcFileNo, user, reasonCn);
		} else if ("fail".equals(action)) {
			stSourceFileProcService.fail(srcFileNo, user, reasonCn);
		} else {
			throw new BizRuleException("알 수 없는 처리구분입니다.");
		}
	}

	/**
	 * 원천파일 상태별 현황
	 */
	@RequestMapping(value = "/st/stSourceFile/summary.do", method = RequestMethod.GET)
	public String summary(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {
		model.addAttribute("summaryList", stSourceFileProcService.retrieveStatusSummary(searchVO));
		model.addAttribute("stateNames", StSourceFileFlow.RULE.getStateNames());
		return "st/stSourceFile/summary";
	}
}
