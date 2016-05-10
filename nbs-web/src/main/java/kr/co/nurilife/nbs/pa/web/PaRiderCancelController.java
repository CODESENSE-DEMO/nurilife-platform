package kr.co.nurilife.nbs.pa.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.pa.service.PaRiderCancelService;
import kr.co.nurilife.nbs.pa.service.PaRiderCancelVO;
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
 * @Class Name : PaRiderCancelController.java
 * @Description : 특약해지 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.16     최동욱         최초생성
 * @ 2019.06.17     윤태식         CSR-2019-0032 개인정보 마스킹 적용
 * @ 2022.10.06     신미경         CSR-2022-0802 정렬순서 변경
 * @ 2023.05.13     권혁진         CSR-2023-0691 불필요 로그 정리
 *
 * @author 누리생명 신계약시스템 구축 TF (최동욱)
 * @since 2016.05.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PaRiderCancelController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PaRiderCancelController.class);

	/** PaRiderCancelService */
	@Resource(name = "paRiderCancelService")
	private PaRiderCancelService paRiderCancelService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 특약해지 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "pa/paRiderCancel/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pa/paRiderCancel/list.do")
	public String retrievePaRiderCancelList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = paRiderCancelService.retrievePaRiderCancelList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = paRiderCancelService.retrievePaRiderCancelListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "pa/paRiderCancel/list";
	}

	/**
	 * 특약해지 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pa/paRiderCancel/form"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pa/paRiderCancel/form.do", method = RequestMethod.GET)
	public String addPaRiderCancelView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("paRiderCancelVO", new PaRiderCancelVO());
		return "pa/paRiderCancel/form";
	}

	/**
	 * 특약해지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pa/paRiderCancel/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pa/paRiderCancel/regist.do", method = RequestMethod.POST)
	public String addPaRiderCancel(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PaRiderCancelVO paRiderCancelVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("paRiderCancelVO", paRiderCancelVO);
			return "pa/paRiderCancel/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		paRiderCancelVO.setRegId(loginVO.getUserId());
		paRiderCancelVO.setUpdId(loginVO.getUserId());

		paRiderCancelService.registPaRiderCancel(paRiderCancelVO);
		status.setComplete();
		return "forward:/pa/paRiderCancel/list.do";
	}

	/**
	 * 특약해지 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pa/paRiderCancel/form"
	 * @exception Exception
	 */
	@RequestMapping("/pa/paRiderCancel/detail.do")
	public String updatePaRiderCancelView(@RequestParam("sel_contNo") String contNo, @RequestParam("sel_cancelSeq") String cancelSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PaRiderCancelVO vo = new PaRiderCancelVO();
		vo.setContNo(contNo);
		vo.setCancelSeq(cancelSeq);
		// 변수명은 CoC 에 따라 paRiderCancelVO
		model.addAttribute(retrievePaRiderCancel(vo, searchVO));
		return "pa/paRiderCancel/form";
	}

	/**
	 * 특약해지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PaRiderCancelVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("paRiderCancelVO") - 조회한 정보
	 * @exception Exception
	 */
	public PaRiderCancelVO retrievePaRiderCancel(PaRiderCancelVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return paRiderCancelService.retrievePaRiderCancel(vo);
	}

	/**
	 * 특약해지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pa/paRiderCancel/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pa/paRiderCancel/modify.do")
	public String updatePaRiderCancel(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PaRiderCancelVO paRiderCancelVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("paRiderCancelVO", paRiderCancelVO);
			return "pa/paRiderCancel/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		paRiderCancelVO.setUpdId(loginVO.getUserId());

		paRiderCancelService.modifyPaRiderCancel(paRiderCancelVO);
		status.setComplete();
		return "forward:/pa/paRiderCancel/list.do";
	}

	/**
	 * 특약해지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pa/paRiderCancel/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pa/paRiderCancel/remove.do")
	public String deletePaRiderCancel(PaRiderCancelVO paRiderCancelVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PaRiderCancel : " + paRiderCancelVO.getContNo());
		paRiderCancelService.removePaRiderCancel(paRiderCancelVO);
		status.setComplete();
		return "forward:/pa/paRiderCancel/list.do";
	}

}
