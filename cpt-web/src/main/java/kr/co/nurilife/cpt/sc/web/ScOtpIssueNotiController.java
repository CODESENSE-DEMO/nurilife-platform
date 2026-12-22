package kr.co.nurilife.cpt.sc.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.sc.service.ScOtpIssueNotiService;
import kr.co.nurilife.cpt.sc.service.ScOtpIssueNotiVO;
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
 * @Class Name : ScOtpIssueNotiController.java
 * @Description : 인증번호발급 통지 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.22     강민호         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (강민호)
 * @since 2018.03.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class ScOtpIssueNotiController {

	private static final Logger LOGGER = LoggerFactory.getLogger(ScOtpIssueNotiController.class);

	/** ScOtpIssueNotiService */
	@Resource(name = "scOtpIssueNotiService")
	private ScOtpIssueNotiService scOtpIssueNotiService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 인증번호발급 통지 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "sc/scOtpIssueNoti/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sc/scOtpIssueNoti/list.do")
	public String retrieveScOtpIssueNotiList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = scOtpIssueNotiService.retrieveScOtpIssueNotiList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = scOtpIssueNotiService.retrieveScOtpIssueNotiListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "sc/scOtpIssueNoti/list";
	}

	/**
	 * 인증번호발급 통지 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sc/scOtpIssueNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scOtpIssueNoti/form.do")
	public String addScOtpIssueNotiView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("scOtpIssueNotiVO", new ScOtpIssueNotiVO());
		return "sc/scOtpIssueNoti/form";
	}

	/**
	 * 인증번호발급 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sc/scOtpIssueNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/sc/scOtpIssueNoti/regist.do", method = RequestMethod.POST)
	public String addScOtpIssueNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ScOtpIssueNotiVO scOtpIssueNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("scOtpIssueNotiVO", scOtpIssueNotiVO);
			return "sc/scOtpIssueNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		scOtpIssueNotiVO.setRegId(loginVO.getUserId());
		scOtpIssueNotiVO.setUpdId(loginVO.getUserId());

		scOtpIssueNotiService.registScOtpIssueNoti(scOtpIssueNotiVO);
		status.setComplete();
		return "forward:/sc/scOtpIssueNoti/list.do";
	}

	/**
	 * 인증번호발급 통지 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "sc/scOtpIssueNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scOtpIssueNoti/detail.do")
	public String updateScOtpIssueNotiView(@RequestParam("sel_otpNo") String otpNo, @RequestParam("sel_notiSeq") String notiSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		ScOtpIssueNotiVO vo = new ScOtpIssueNotiVO();
		vo.setOtpNo(otpNo);
		vo.setNotiSeq(notiSeq);
		// 변수명은 CoC 에 따라 scOtpIssueNotiVO
		model.addAttribute(retrieveScOtpIssueNoti(vo, searchVO));
		return "sc/scOtpIssueNoti/form";
	}

	/**
	 * 인증번호발급 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ScOtpIssueNotiVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("scOtpIssueNotiVO") - 조회한 정보
	 * @exception Exception
	 */
	public ScOtpIssueNotiVO retrieveScOtpIssueNoti(ScOtpIssueNotiVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return scOtpIssueNotiService.retrieveScOtpIssueNoti(vo);
	}

	/**
	 * 인증번호발급 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sc/scOtpIssueNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scOtpIssueNoti/modify.do")
	public String updateScOtpIssueNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ScOtpIssueNotiVO scOtpIssueNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("scOtpIssueNotiVO", scOtpIssueNotiVO);
			return "sc/scOtpIssueNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		scOtpIssueNotiVO.setUpdId(loginVO.getUserId());

		scOtpIssueNotiService.modifyScOtpIssueNoti(scOtpIssueNotiVO);
		status.setComplete();
		return "forward:/sc/scOtpIssueNoti/list.do";
	}

	/**
	 * 인증번호발급 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/sc/scOtpIssueNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/sc/scOtpIssueNoti/remove.do")
	public String deleteScOtpIssueNoti(ScOtpIssueNotiVO scOtpIssueNotiVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete ScOtpIssueNoti : " + scOtpIssueNotiVO.getOtpNo());
		scOtpIssueNotiService.removeScOtpIssueNoti(scOtpIssueNotiVO);
		status.setComplete();
		return "forward:/sc/scOtpIssueNoti/list.do";
	}

}
