package kr.co.nurilife.nbs.pa.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.pa.service.PaEndorseService;
import kr.co.nurilife.nbs.pa.service.PaEndorseVO;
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
 * @Class Name : PaEndorseController.java
 * @Description : 배서 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.02     권혁진         최초생성
 * @ 2024.06.02     강민호         CSR-2024-0450 정렬순서 변경
 *
 * @author 누리생명 신계약시스템 구축 TF (권혁진)
 * @since 2016.05.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PaEndorseController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PaEndorseController.class);

	/** PaEndorseService */
	@Resource(name = "paEndorseService")
	private PaEndorseService paEndorseService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 배서 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "pa/paEndorse/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pa/paEndorse/list.do")
	public String retrievePaEndorseList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = paEndorseService.retrievePaEndorseList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = paEndorseService.retrievePaEndorseListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "pa/paEndorse/list";
	}

	/**
	 * 배서 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pa/paEndorse/form"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pa/paEndorse/form.do", method = RequestMethod.GET)
	public String addPaEndorseView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("paEndorseVO", new PaEndorseVO());
		return "pa/paEndorse/form";
	}

	/**
	 * 배서을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pa/paEndorse/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pa/paEndorse/regist.do", method = RequestMethod.POST)
	public String addPaEndorse(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PaEndorseVO paEndorseVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("paEndorseVO", paEndorseVO);
			return "pa/paEndorse/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		paEndorseVO.setRegId(loginVO.getUserId());
		paEndorseVO.setUpdId(loginVO.getUserId());

		paEndorseService.registPaEndorse(paEndorseVO);
		status.setComplete();
		return "forward:/pa/paEndorse/list.do";
	}

	/**
	 * 배서 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pa/paEndorse/form"
	 * @exception Exception
	 */
	@RequestMapping("/pa/paEndorse/detail.do")
	public String updatePaEndorseView(@RequestParam("sel_contNo") String contNo, @RequestParam("sel_endorseSeq") String endorseSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PaEndorseVO vo = new PaEndorseVO();
		vo.setContNo(contNo);
		vo.setEndorseSeq(endorseSeq);
		// 변수명은 CoC 에 따라 paEndorseVO
		model.addAttribute(retrievePaEndorse(vo, searchVO));
		return "pa/paEndorse/form";
	}

	/**
	 * 배서을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PaEndorseVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("paEndorseVO") - 조회한 정보
	 * @exception Exception
	 */
	public PaEndorseVO retrievePaEndorse(PaEndorseVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return paEndorseService.retrievePaEndorse(vo);
	}

	/**
	 * 배서을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pa/paEndorse/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pa/paEndorse/modify.do")
	public String updatePaEndorse(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PaEndorseVO paEndorseVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("paEndorseVO", paEndorseVO);
			return "pa/paEndorse/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		paEndorseVO.setUpdId(loginVO.getUserId());

		paEndorseService.modifyPaEndorse(paEndorseVO);
		status.setComplete();
		return "forward:/pa/paEndorse/list.do";
	}

	/**
	 * 배서을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pa/paEndorse/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pa/paEndorse/remove.do")
	public String deletePaEndorse(PaEndorseVO paEndorseVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PaEndorse : " + paEndorseVO.getContNo());
		paEndorseService.removePaEndorse(paEndorseVO);
		status.setComplete();
		return "forward:/pa/paEndorse/list.do";
	}

}
