package kr.co.nurilife.ccs.ct.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.ct.service.CtConsultDtlService;
import kr.co.nurilife.ccs.ct.service.CtConsultDtlVO;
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
 * @Class Name : CtConsultDtlController.java
 * @Description : 상담이력 상세 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.13     오지은         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (오지은)
 * @since 2013.09.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CtConsultDtlController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CtConsultDtlController.class);

	/** CtConsultDtlService */
	@Resource(name = "ctConsultDtlService")
	private CtConsultDtlService ctConsultDtlService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 상담이력 상세 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ct/ctConsultDtlList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ct/ctConsultDtlList.do")
	public String selectCtConsultDtlList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ctConsultDtlService.selectCtConsultDtlList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ctConsultDtlService.selectCtConsultDtlListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ct/ctConsultDtlList";
	}

	/**
	 * 상담이력 상세 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ct/ctConsultDtlRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ct/addCtConsultDtlView.do")
	public String addCtConsultDtlView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ctConsultDtlVO", new CtConsultDtlVO());
		return "ct/ctConsultDtlRegister";
	}

	/**
	 * 상담이력 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctConsultDtlList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ct/addCtConsultDtl.do", method = RequestMethod.POST)
	public String addCtConsultDtl(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CtConsultDtlVO ctConsultDtlVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ctConsultDtlVO", ctConsultDtlVO);
			return "ct/ctConsultDtlRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ctConsultDtlVO.setRegId(loginVO.getUserId());
		ctConsultDtlVO.setUpdId(loginVO.getUserId());

		ctConsultDtlService.insertCtConsultDtl(ctConsultDtlVO);
		status.setComplete();
		return "forward:/ct/ctConsultDtlList.do";
	}

	/**
	 * 상담이력 상세 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ct/ctConsultDtlRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ct/updateCtConsultDtlView.do")
	public String updateCtConsultDtlView(@RequestParam("sel_consultNo") String consultNo, @RequestParam("sel_dtlSeq") String dtlSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CtConsultDtlVO vo = new CtConsultDtlVO();
		vo.setConsultNo(consultNo);
		vo.setDtlSeq(dtlSeq);
		// 변수명은 CoC 에 따라 ctConsultDtlVO
		model.addAttribute(selectCtConsultDtl(vo, searchVO));
		return "ct/ctConsultDtlRegister";
	}

	/**
	 * 상담이력 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtConsultDtlVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ctConsultDtlVO") - 조회한 정보
	 * @exception Exception
	 */
	public CtConsultDtlVO selectCtConsultDtl(CtConsultDtlVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ctConsultDtlService.selectCtConsultDtl(vo);
	}

	/**
	 * 상담이력 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctConsultDtlList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ct/updateCtConsultDtl.do")
	public String updateCtConsultDtl(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CtConsultDtlVO ctConsultDtlVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ctConsultDtlVO", ctConsultDtlVO);
			return "ct/ctConsultDtlRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ctConsultDtlVO.setUpdId(loginVO.getUserId());

		ctConsultDtlService.updateCtConsultDtl(ctConsultDtlVO);
		status.setComplete();
		return "forward:/ct/ctConsultDtlList.do";
	}

	/**
	 * 상담이력 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctConsultDtlList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ct/deleteCtConsultDtl.do")
	public String deleteCtConsultDtl(CtConsultDtlVO ctConsultDtlVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CtConsultDtl : " + ctConsultDtlVO.getConsultNo());
		ctConsultDtlService.deleteCtConsultDtl(ctConsultDtlVO);
		status.setComplete();
		return "forward:/ct/ctConsultDtlList.do";
	}

}
