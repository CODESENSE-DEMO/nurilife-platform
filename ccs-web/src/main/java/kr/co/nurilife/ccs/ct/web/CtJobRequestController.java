package kr.co.nurilife.ccs.ct.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.ct.service.CtJobRequestService;
import kr.co.nurilife.ccs.ct.service.CtJobRequestVO;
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
 * @Class Name : CtJobRequestController.java
 * @Description : 업무의뢰 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.11     권혁진         최초생성
 * @ 2015.01.04     권혁진         CSR-2015-0491 예외처리 보완
 * @ 2015.11.28     강민호         CSR-2015-0463 상품 개정 반영
 * @ 2018.11.25     강민호         CSR-2018-0171 상품 개정 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (권혁진)
 * @since 2013.09.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CtJobRequestController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CtJobRequestController.class);

	/** CtJobRequestService */
	@Resource(name = "ctJobRequestService")
	private CtJobRequestService ctJobRequestService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 업무의뢰 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ct/ctJobRequestList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ct/ctJobRequestList.do")
	public String selectCtJobRequestList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ctJobRequestService.selectCtJobRequestList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ctJobRequestService.selectCtJobRequestListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ct/ctJobRequestList";
	}

	/**
	 * 업무의뢰 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ct/ctJobRequestRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ct/addCtJobRequestView.do")
	public String addCtJobRequestView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ctJobRequestVO", new CtJobRequestVO());
		return "ct/ctJobRequestRegister";
	}

	/**
	 * 업무의뢰을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctJobRequestList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ct/addCtJobRequest.do", method = RequestMethod.POST)
	public String addCtJobRequest(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CtJobRequestVO ctJobRequestVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ctJobRequestVO", ctJobRequestVO);
			return "ct/ctJobRequestRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ctJobRequestVO.setRegId(loginVO.getUserId());
		ctJobRequestVO.setUpdId(loginVO.getUserId());

		ctJobRequestService.insertCtJobRequest(ctJobRequestVO);
		status.setComplete();
		return "forward:/ct/ctJobRequestList.do";
	}

	/**
	 * 업무의뢰 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ct/ctJobRequestRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ct/updateCtJobRequestView.do")
	public String updateCtJobRequestView(@RequestParam("sel_jobReqNo") String jobReqNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CtJobRequestVO vo = new CtJobRequestVO();
		vo.setJobReqNo(jobReqNo);
		// 변수명은 CoC 에 따라 ctJobRequestVO
		model.addAttribute(selectCtJobRequest(vo, searchVO));
		return "ct/ctJobRequestRegister";
	}

	/**
	 * 업무의뢰을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtJobRequestVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ctJobRequestVO") - 조회한 정보
	 * @exception Exception
	 */
	public CtJobRequestVO selectCtJobRequest(CtJobRequestVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ctJobRequestService.selectCtJobRequest(vo);
	}

	/**
	 * 업무의뢰을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctJobRequestList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ct/updateCtJobRequest.do")
	public String updateCtJobRequest(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CtJobRequestVO ctJobRequestVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ctJobRequestVO", ctJobRequestVO);
			return "ct/ctJobRequestRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ctJobRequestVO.setUpdId(loginVO.getUserId());

		ctJobRequestService.updateCtJobRequest(ctJobRequestVO);
		status.setComplete();
		return "forward:/ct/ctJobRequestList.do";
	}

	/**
	 * 업무의뢰을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctJobRequestList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ct/deleteCtJobRequest.do")
	public String deleteCtJobRequest(CtJobRequestVO ctJobRequestVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CtJobRequest : " + ctJobRequestVO.getJobReqNo());
		ctJobRequestService.deleteCtJobRequest(ctJobRequestVO);
		status.setComplete();
		return "forward:/ct/ctJobRequestList.do";
	}

}
