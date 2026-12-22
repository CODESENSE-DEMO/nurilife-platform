package kr.co.nurilife.cpt.sc.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.sc.service.ScOtpIssueService;
import kr.co.nurilife.cpt.sc.service.ScOtpIssueVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.support.SessionStatus;

import egovframework.rte.fdl.property.EgovPropertyService;
import egovframework.rte.ptl.mvc.tags.ui.pagination.PaginationInfo;

/**
 * @Class Name : ScOtpIssueController.java
 * @Description : 인증번호발급 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.08     강민호         최초생성
 * @ 2020.02.12     김성훈         CSR-2020-0698 화면 항목 변경
 *
 * @author 누리생명 고객포털 개발팀 (강민호)
 * @since 2018.03.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class ScOtpIssueController {

	private static final Logger LOGGER = LoggerFactory.getLogger(ScOtpIssueController.class);

	/** ScOtpIssueService */
	@Resource(name = "scOtpIssueService")
	private ScOtpIssueService scOtpIssueService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 인증번호발급 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "sc/scOtpIssue/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sc/scOtpIssue/list.do")
	public String retrieveScOtpIssueList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

		/** EgovPropertyService */
		searchVO.setPageUnit(propertiesService.getInt("pageUnit"));
		searchVO.setPageSize(propertiesService.getInt("pageSize"));

		/** pageing setting */
		PaginationInfo paginationInfo = new PaginationInfo();
		paginationInfo.setCurrentPageNo(searchVO.getPageIndex());
		paginationInfo.setRecordCountPerPage(searchVO.getPageUnit());
		paginationInfo.setPageSize(searchVO.getPageSize());

		searchVO.setFirstIndex(paginationInfo.getFirstRecordIndex());
		searchVO.setLastIndex(paginationInfo.getLastRecordIndex());
		searchVO.setRecordCountPerPage(paginationInfo.getRecordCountPerPage());

		List<?> resultList = scOtpIssueService.retrieveScOtpIssueList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = scOtpIssueService.retrieveScOtpIssueListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "sc/scOtpIssue/list";
	}

	/**
	 * 인증번호발급 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sc/scOtpIssue/form"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scOtpIssue/form.do")
	public String addScOtpIssueView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("scOtpIssueVO", new ScOtpIssueVO());
		return "sc/scOtpIssue/form";
	}

	/**
	 * 인증번호발급을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sc/scOtpIssue/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sc/scOtpIssue/regist.do", method = RequestMethod.POST)
	public String addScOtpIssue(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ScOtpIssueVO scOtpIssueVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("scOtpIssueVO", scOtpIssueVO);
			return "sc/scOtpIssue/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		scOtpIssueVO.setRegId(loginVO.getUserId());
		scOtpIssueVO.setUpdId(loginVO.getUserId());

		scOtpIssueService.registScOtpIssue(scOtpIssueVO);
		status.setComplete();
		return "forward:/sc/scOtpIssue/list.do";
	}

	/**
	 * 인증번호발급 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sc/scOtpIssue/form"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scOtpIssue/detail.do")
	public String updateScOtpIssueView(@RequestParam("sel_otpNo") String otpNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		ScOtpIssueVO vo = new ScOtpIssueVO();
		vo.setOtpNo(otpNo);
		// 변수명은 CoC 에 따라 scOtpIssueVO
		model.addAttribute(retrieveScOtpIssue(vo, searchVO));
		return "sc/scOtpIssue/form";
	}

	/**
	 * 인증번호발급을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ScOtpIssueVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("scOtpIssueVO") - 조회한 정보
	 * @exception Exception
	 */
	public ScOtpIssueVO retrieveScOtpIssue(ScOtpIssueVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return scOtpIssueService.retrieveScOtpIssue(vo);
	}

	/**
	 * 인증번호발급을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sc/scOtpIssue/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scOtpIssue/modify.do")
	public String updateScOtpIssue(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ScOtpIssueVO scOtpIssueVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("scOtpIssueVO", scOtpIssueVO);
			return "sc/scOtpIssue/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		scOtpIssueVO.setUpdId(loginVO.getUserId());

		scOtpIssueService.modifyScOtpIssue(scOtpIssueVO);
		status.setComplete();
		return "forward:/sc/scOtpIssue/list.do";
	}

	/**
	 * 인증번호발급을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sc/scOtpIssue/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scOtpIssue/remove.do")
	public String deleteScOtpIssue(ScOtpIssueVO scOtpIssueVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete ScOtpIssue : " + scOtpIssueVO.getOtpNo());
		scOtpIssueService.removeScOtpIssue(scOtpIssueVO);
		status.setComplete();
		return "forward:/sc/scOtpIssue/list.do";
	}

}
