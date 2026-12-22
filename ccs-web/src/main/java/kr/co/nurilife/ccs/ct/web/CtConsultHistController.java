package kr.co.nurilife.ccs.ct.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.ct.service.CtConsultHistService;
import kr.co.nurilife.ccs.ct.service.CtConsultHistVO;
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
 * @Class Name : CtConsultHistController.java
 * @Description : 상담이력 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.15     이정민         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (이정민)
 * @since 2013.09.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CtConsultHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CtConsultHistController.class);

	/** CtConsultHistService */
	@Resource(name = "ctConsultHistService")
	private CtConsultHistService ctConsultHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 상담이력 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ct/ctConsultHistList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ct/ctConsultHistList.do")
	public String selectCtConsultHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ctConsultHistService.selectCtConsultHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ctConsultHistService.selectCtConsultHistListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ct/ctConsultHistList";
	}

	/**
	 * 상담이력 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ct/ctConsultHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ct/addCtConsultHistView.do")
	public String addCtConsultHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ctConsultHistVO", new CtConsultHistVO());
		return "ct/ctConsultHistRegister";
	}

	/**
	 * 상담이력 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctConsultHistList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ct/addCtConsultHist.do", method = RequestMethod.POST)
	public String addCtConsultHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CtConsultHistVO ctConsultHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ctConsultHistVO", ctConsultHistVO);
			return "ct/ctConsultHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ctConsultHistVO.setRegId(loginVO.getUserId());
		ctConsultHistVO.setUpdId(loginVO.getUserId());

		ctConsultHistService.insertCtConsultHist(ctConsultHistVO);
		status.setComplete();
		return "forward:/ct/ctConsultHistList.do";
	}

	/**
	 * 상담이력 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ct/ctConsultHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ct/updateCtConsultHistView.do")
	public String updateCtConsultHistView(@RequestParam("sel_consultNo") String consultNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CtConsultHistVO vo = new CtConsultHistVO();
		vo.setConsultNo(consultNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 ctConsultHistVO
		model.addAttribute(selectCtConsultHist(vo, searchVO));
		return "ct/ctConsultHistRegister";
	}

	/**
	 * 상담이력 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtConsultHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ctConsultHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public CtConsultHistVO selectCtConsultHist(CtConsultHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ctConsultHistService.selectCtConsultHist(vo);
	}

	/**
	 * 상담이력 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctConsultHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ct/updateCtConsultHist.do")
	public String updateCtConsultHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CtConsultHistVO ctConsultHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ctConsultHistVO", ctConsultHistVO);
			return "ct/ctConsultHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ctConsultHistVO.setUpdId(loginVO.getUserId());

		ctConsultHistService.updateCtConsultHist(ctConsultHistVO);
		status.setComplete();
		return "forward:/ct/ctConsultHistList.do";
	}

	/**
	 * 상담이력 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctConsultHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ct/deleteCtConsultHist.do")
	public String deleteCtConsultHist(CtConsultHistVO ctConsultHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CtConsultHist : " + ctConsultHistVO.getConsultNo());
		ctConsultHistService.deleteCtConsultHist(ctConsultHistVO);
		status.setComplete();
		return "forward:/ct/ctConsultHistList.do";
	}

}
