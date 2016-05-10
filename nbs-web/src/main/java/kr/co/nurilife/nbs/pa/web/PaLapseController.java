package kr.co.nurilife.nbs.pa.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.pa.service.PaLapseService;
import kr.co.nurilife.nbs.pa.service.PaLapseVO;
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
 * @Class Name : PaLapseController.java
 * @Description : 실효 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.17     장혜린         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (장혜린)
 * @since 2016.05.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PaLapseController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PaLapseController.class);

	/** PaLapseService */
	@Resource(name = "paLapseService")
	private PaLapseService paLapseService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 실효 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "pa/paLapse/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pa/paLapse/list.do")
	public String retrievePaLapseList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = paLapseService.retrievePaLapseList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = paLapseService.retrievePaLapseListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "pa/paLapse/list";
	}

	/**
	 * 실효 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pa/paLapse/form"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pa/paLapse/form.do", method = RequestMethod.GET)
	public String addPaLapseView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("paLapseVO", new PaLapseVO());
		return "pa/paLapse/form";
	}

	/**
	 * 실효을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pa/paLapse/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pa/paLapse/regist.do", method = RequestMethod.POST)
	public String addPaLapse(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PaLapseVO paLapseVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("paLapseVO", paLapseVO);
			return "pa/paLapse/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		paLapseVO.setRegId(loginVO.getUserId());
		paLapseVO.setUpdId(loginVO.getUserId());

		paLapseService.registPaLapse(paLapseVO);
		status.setComplete();
		return "forward:/pa/paLapse/list.do";
	}

	/**
	 * 실효 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pa/paLapse/form"
	 * @exception Exception
	 */
	@RequestMapping("/pa/paLapse/detail.do")
	public String updatePaLapseView(@RequestParam("sel_contNo") String contNo, @RequestParam("sel_lapseSeq") String lapseSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PaLapseVO vo = new PaLapseVO();
		vo.setContNo(contNo);
		vo.setLapseSeq(lapseSeq);
		// 변수명은 CoC 에 따라 paLapseVO
		model.addAttribute(retrievePaLapse(vo, searchVO));
		return "pa/paLapse/form";
	}

	/**
	 * 실효을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PaLapseVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("paLapseVO") - 조회한 정보
	 * @exception Exception
	 */
	public PaLapseVO retrievePaLapse(PaLapseVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return paLapseService.retrievePaLapse(vo);
	}

	/**
	 * 실효을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pa/paLapse/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pa/paLapse/modify.do")
	public String updatePaLapse(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PaLapseVO paLapseVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("paLapseVO", paLapseVO);
			return "pa/paLapse/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		paLapseVO.setUpdId(loginVO.getUserId());

		paLapseService.modifyPaLapse(paLapseVO);
		status.setComplete();
		return "forward:/pa/paLapse/list.do";
	}

	/**
	 * 실효을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pa/paLapse/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pa/paLapse/remove.do")
	public String deletePaLapse(PaLapseVO paLapseVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PaLapse : " + paLapseVO.getContNo());
		paLapseService.removePaLapse(paLapseVO);
		status.setComplete();
		return "forward:/pa/paLapse/list.do";
	}

}
