package kr.co.nurilife.cpt.sc.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.sc.service.ScOtpIssueErrService;
import kr.co.nurilife.cpt.sc.service.ScOtpIssueErrVO;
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
 * @Class Name : ScOtpIssueErrController.java
 * @Description : 인증번호발급 오류 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.21     서준호         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (서준호)
 * @since 2018.03.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class ScOtpIssueErrController {

	private static final Logger LOGGER = LoggerFactory.getLogger(ScOtpIssueErrController.class);

	/** ScOtpIssueErrService */
	@Resource(name = "scOtpIssueErrService")
	private ScOtpIssueErrService scOtpIssueErrService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 인증번호발급 오류 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "sc/scOtpIssueErr/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sc/scOtpIssueErr/list.do")
	public String retrieveScOtpIssueErrList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = scOtpIssueErrService.retrieveScOtpIssueErrList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = scOtpIssueErrService.retrieveScOtpIssueErrListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "sc/scOtpIssueErr/list";
	}

	/**
	 * 인증번호발급 오류 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sc/scOtpIssueErr/form"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scOtpIssueErr/form.do")
	public String addScOtpIssueErrView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("scOtpIssueErrVO", new ScOtpIssueErrVO());
		return "sc/scOtpIssueErr/form";
	}

	/**
	 * 인증번호발급 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sc/scOtpIssueErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sc/scOtpIssueErr/regist.do", method = RequestMethod.POST)
	public String addScOtpIssueErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ScOtpIssueErrVO scOtpIssueErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("scOtpIssueErrVO", scOtpIssueErrVO);
			return "sc/scOtpIssueErr/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		scOtpIssueErrVO.setRegId(loginVO.getUserId());
		scOtpIssueErrVO.setUpdId(loginVO.getUserId());

		scOtpIssueErrService.registScOtpIssueErr(scOtpIssueErrVO);
		status.setComplete();
		return "forward:/sc/scOtpIssueErr/list.do";
	}

	/**
	 * 인증번호발급 오류 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sc/scOtpIssueErr/form"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scOtpIssueErr/detail.do")
	public String updateScOtpIssueErrView(@RequestParam("sel_otpNo") String otpNo, @RequestParam("sel_errSeq") String errSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		ScOtpIssueErrVO vo = new ScOtpIssueErrVO();
		vo.setOtpNo(otpNo);
		vo.setErrSeq(errSeq);
		// 변수명은 CoC 에 따라 scOtpIssueErrVO
		model.addAttribute(retrieveScOtpIssueErr(vo, searchVO));
		return "sc/scOtpIssueErr/form";
	}

	/**
	 * 인증번호발급 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ScOtpIssueErrVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("scOtpIssueErrVO") - 조회한 정보
	 * @exception Exception
	 */
	public ScOtpIssueErrVO retrieveScOtpIssueErr(ScOtpIssueErrVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return scOtpIssueErrService.retrieveScOtpIssueErr(vo);
	}

	/**
	 * 인증번호발급 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sc/scOtpIssueErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scOtpIssueErr/modify.do")
	public String updateScOtpIssueErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ScOtpIssueErrVO scOtpIssueErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("scOtpIssueErrVO", scOtpIssueErrVO);
			return "sc/scOtpIssueErr/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		scOtpIssueErrVO.setUpdId(loginVO.getUserId());

		scOtpIssueErrService.modifyScOtpIssueErr(scOtpIssueErrVO);
		status.setComplete();
		return "forward:/sc/scOtpIssueErr/list.do";
	}

	/**
	 * 인증번호발급 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sc/scOtpIssueErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scOtpIssueErr/remove.do")
	public String deleteScOtpIssueErr(ScOtpIssueErrVO scOtpIssueErrVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete ScOtpIssueErr : " + scOtpIssueErrVO.getOtpNo());
		scOtpIssueErrService.removeScOtpIssueErr(scOtpIssueErrVO);
		status.setComplete();
		return "forward:/sc/scOtpIssueErr/list.do";
	}

}
