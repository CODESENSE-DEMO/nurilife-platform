package kr.co.nurilife.nbs.pa.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.pa.service.PaRevivalService;
import kr.co.nurilife.nbs.pa.service.PaRevivalVO;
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
 * @Class Name : PaRevivalController.java
 * @Description : 부활 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.06     황보람         최초생성
 * @ 2024.11.26     오지은         CSR-2024-0564 금감원 지적사항 반영
 *
 * @author 누리생명 신계약시스템 구축 TF (황보람)
 * @since 2016.05.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PaRevivalController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PaRevivalController.class);

	/** PaRevivalService */
	@Resource(name = "paRevivalService")
	private PaRevivalService paRevivalService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 부활 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "pa/paRevival/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pa/paRevival/list.do")
	public String retrievePaRevivalList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = paRevivalService.retrievePaRevivalList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = paRevivalService.retrievePaRevivalListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "pa/paRevival/list";
	}

	/**
	 * 부활 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pa/paRevival/form"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pa/paRevival/form.do", method = RequestMethod.GET)
	public String addPaRevivalView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("paRevivalVO", new PaRevivalVO());
		return "pa/paRevival/form";
	}

	/**
	 * 부활을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pa/paRevival/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pa/paRevival/regist.do", method = RequestMethod.POST)
	public String addPaRevival(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PaRevivalVO paRevivalVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("paRevivalVO", paRevivalVO);
			return "pa/paRevival/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		paRevivalVO.setRegId(loginVO.getUserId());
		paRevivalVO.setUpdId(loginVO.getUserId());

		paRevivalService.registPaRevival(paRevivalVO);
		status.setComplete();
		return "forward:/pa/paRevival/list.do";
	}

	/**
	 * 부활 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pa/paRevival/form"
	 * @exception Exception
	 */
	@RequestMapping("/pa/paRevival/detail.do")
	public String updatePaRevivalView(@RequestParam("sel_contNo") String contNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PaRevivalVO vo = new PaRevivalVO();
		vo.setContNo(contNo);
		// 변수명은 CoC 에 따라 paRevivalVO
		model.addAttribute(retrievePaRevival(vo, searchVO));
		return "pa/paRevival/form";
	}

	/**
	 * 부활을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PaRevivalVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("paRevivalVO") - 조회한 정보
	 * @exception Exception
	 */
	public PaRevivalVO retrievePaRevival(PaRevivalVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return paRevivalService.retrievePaRevival(vo);
	}

	/**
	 * 부활을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pa/paRevival/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pa/paRevival/modify.do")
	public String updatePaRevival(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PaRevivalVO paRevivalVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("paRevivalVO", paRevivalVO);
			return "pa/paRevival/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		paRevivalVO.setUpdId(loginVO.getUserId());

		paRevivalService.modifyPaRevival(paRevivalVO);
		status.setComplete();
		return "forward:/pa/paRevival/list.do";
	}

	/**
	 * 부활을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pa/paRevival/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pa/paRevival/remove.do")
	public String deletePaRevival(PaRevivalVO paRevivalVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PaRevival : " + paRevivalVO.getContNo());
		paRevivalService.removePaRevival(paRevivalVO);
		status.setComplete();
		return "forward:/pa/paRevival/list.do";
	}

}
