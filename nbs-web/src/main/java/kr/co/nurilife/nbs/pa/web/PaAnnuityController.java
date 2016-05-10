package kr.co.nurilife.nbs.pa.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.pa.service.PaAnnuityService;
import kr.co.nurilife.nbs.pa.service.PaAnnuityVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;
import kr.co.nurilife.nbs.cmm.service.LoginVO;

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
 * @Class Name : PaAnnuityController.java
 * @Description : 연금지급 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.16     황보람         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (황보람)
 * @since 2016.05.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PaAnnuityController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PaAnnuityController.class);

	/** PaAnnuityService */
	@Resource(name = "paAnnuityService")
	private PaAnnuityService paAnnuityService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 연금지급 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "pa/paAnnuity/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pa/paAnnuity/list.do")
	public String retrievePaAnnuityList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = paAnnuityService.retrievePaAnnuityList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = paAnnuityService.retrievePaAnnuityListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "pa/paAnnuity/list";
	}

	/**
	 * 연금지급 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pa/paAnnuity/form"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pa/paAnnuity/form.do", method = RequestMethod.GET)
	public String addPaAnnuityView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("paAnnuityVO", new PaAnnuityVO());
		return "pa/paAnnuity/form";
	}

	/**
	 * 연금지급을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pa/paAnnuity/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pa/paAnnuity/regist.do", method = RequestMethod.POST)
	public String addPaAnnuity(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PaAnnuityVO paAnnuityVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("paAnnuityVO", paAnnuityVO);
			return "pa/paAnnuity/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		paAnnuityVO.setRegId(loginVO.getUserId());
		paAnnuityVO.setUpdId(loginVO.getUserId());

		paAnnuityService.registPaAnnuity(paAnnuityVO);
		status.setComplete();
		return "forward:/pa/paAnnuity/list.do";
	}

	/**
	 * 연금지급 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pa/paAnnuity/form"
	 * @exception Exception
	 */
	@RequestMapping("/pa/paAnnuity/detail.do")
	public String updatePaAnnuityView(@RequestParam("sel_contNo") String contNo, @RequestParam("sel_payTimes") String payTimes, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PaAnnuityVO vo = new PaAnnuityVO();
		vo.setContNo(contNo);
		vo.setPayTimes(payTimes);
		// 변수명은 CoC 에 따라 paAnnuityVO
		model.addAttribute(retrievePaAnnuity(vo, searchVO));
		return "pa/paAnnuity/form";
	}

	/**
	 * 연금지급을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PaAnnuityVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("paAnnuityVO") - 조회한 정보
	 * @exception Exception
	 */
	public PaAnnuityVO retrievePaAnnuity(PaAnnuityVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return paAnnuityService.retrievePaAnnuity(vo);
	}

	/**
	 * 연금지급을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pa/paAnnuity/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pa/paAnnuity/modify.do")
	public String updatePaAnnuity(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PaAnnuityVO paAnnuityVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("paAnnuityVO", paAnnuityVO);
			return "pa/paAnnuity/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		paAnnuityVO.setUpdId(loginVO.getUserId());

		paAnnuityService.modifyPaAnnuity(paAnnuityVO);
		status.setComplete();
		return "forward:/pa/paAnnuity/list.do";
	}

	/**
	 * 연금지급을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pa/paAnnuity/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pa/paAnnuity/remove.do")
	public String deletePaAnnuity(PaAnnuityVO paAnnuityVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PaAnnuity : " + paAnnuityVO.getContNo());
		paAnnuityService.removePaAnnuity(paAnnuityVO);
		status.setComplete();
		return "forward:/pa/paAnnuity/list.do";
	}

}
