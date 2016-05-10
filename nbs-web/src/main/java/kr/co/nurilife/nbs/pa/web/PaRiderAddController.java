package kr.co.nurilife.nbs.pa.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.pa.service.PaRiderAddService;
import kr.co.nurilife.nbs.pa.service.PaRiderAddVO;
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
 * @Class Name : PaRiderAddController.java
 * @Description : 특약중도부가 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.18     이정민         최초생성
 * @ 2017.06.17     윤태식         CSR-2017-0088 불필요 로그 정리
 * @ 2018.06.15     임재현         CSR-2018-0208 금감원 지적사항 반영
 *
 * @author 누리생명 신계약시스템 구축 TF (이정민)
 * @since 2016.05.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PaRiderAddController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PaRiderAddController.class);

	/** PaRiderAddService */
	@Resource(name = "paRiderAddService")
	private PaRiderAddService paRiderAddService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 특약중도부가 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "pa/paRiderAdd/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pa/paRiderAdd/list.do")
	public String retrievePaRiderAddList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = paRiderAddService.retrievePaRiderAddList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = paRiderAddService.retrievePaRiderAddListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "pa/paRiderAdd/list";
	}

	/**
	 * 특약중도부가 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pa/paRiderAdd/form"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pa/paRiderAdd/form.do", method = RequestMethod.GET)
	public String addPaRiderAddView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("paRiderAddVO", new PaRiderAddVO());
		return "pa/paRiderAdd/form";
	}

	/**
	 * 특약중도부가을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pa/paRiderAdd/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pa/paRiderAdd/regist.do", method = RequestMethod.POST)
	public String addPaRiderAdd(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PaRiderAddVO paRiderAddVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("paRiderAddVO", paRiderAddVO);
			return "pa/paRiderAdd/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		paRiderAddVO.setRegId(loginVO.getUserId());
		paRiderAddVO.setUpdId(loginVO.getUserId());

		paRiderAddService.registPaRiderAdd(paRiderAddVO);
		status.setComplete();
		return "forward:/pa/paRiderAdd/list.do";
	}

	/**
	 * 특약중도부가 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pa/paRiderAdd/form"
	 * @exception Exception
	 */
	@RequestMapping("/pa/paRiderAdd/detail.do")
	public String updatePaRiderAddView(@RequestParam("sel_contNo") String contNo, @RequestParam("sel_addSeq") String addSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PaRiderAddVO vo = new PaRiderAddVO();
		vo.setContNo(contNo);
		vo.setAddSeq(addSeq);
		// 변수명은 CoC 에 따라 paRiderAddVO
		model.addAttribute(retrievePaRiderAdd(vo, searchVO));
		return "pa/paRiderAdd/form";
	}

	/**
	 * 특약중도부가을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PaRiderAddVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("paRiderAddVO") - 조회한 정보
	 * @exception Exception
	 */
	public PaRiderAddVO retrievePaRiderAdd(PaRiderAddVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return paRiderAddService.retrievePaRiderAdd(vo);
	}

	/**
	 * 특약중도부가을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pa/paRiderAdd/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pa/paRiderAdd/modify.do")
	public String updatePaRiderAdd(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PaRiderAddVO paRiderAddVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("paRiderAddVO", paRiderAddVO);
			return "pa/paRiderAdd/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		paRiderAddVO.setUpdId(loginVO.getUserId());

		paRiderAddService.modifyPaRiderAdd(paRiderAddVO);
		status.setComplete();
		return "forward:/pa/paRiderAdd/list.do";
	}

	/**
	 * 특약중도부가을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pa/paRiderAdd/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pa/paRiderAdd/remove.do")
	public String deletePaRiderAdd(PaRiderAddVO paRiderAddVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PaRiderAdd : " + paRiderAddVO.getContNo());
		paRiderAddService.removePaRiderAdd(paRiderAddVO);
		status.setComplete();
		return "forward:/pa/paRiderAdd/list.do";
	}

}
