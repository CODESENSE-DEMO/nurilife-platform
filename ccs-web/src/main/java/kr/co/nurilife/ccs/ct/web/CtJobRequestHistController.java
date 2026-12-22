package kr.co.nurilife.ccs.ct.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.ct.service.CtJobRequestHistService;
import kr.co.nurilife.ccs.ct.service.CtJobRequestHistVO;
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
 * @Class Name : CtJobRequestHistController.java
 * @Description : 업무의뢰 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.03     박지영         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (박지영)
 * @since 2013.09.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CtJobRequestHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CtJobRequestHistController.class);

	/** CtJobRequestHistService */
	@Resource(name = "ctJobRequestHistService")
	private CtJobRequestHistService ctJobRequestHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 업무의뢰 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ct/ctJobRequestHistList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ct/ctJobRequestHistList.do")
	public String selectCtJobRequestHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ctJobRequestHistService.selectCtJobRequestHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ctJobRequestHistService.selectCtJobRequestHistListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ct/ctJobRequestHistList";
	}

	/**
	 * 업무의뢰 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ct/ctJobRequestHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ct/addCtJobRequestHistView.do")
	public String addCtJobRequestHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ctJobRequestHistVO", new CtJobRequestHistVO());
		return "ct/ctJobRequestHistRegister";
	}

	/**
	 * 업무의뢰 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctJobRequestHistList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ct/addCtJobRequestHist.do", method = RequestMethod.POST)
	public String addCtJobRequestHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CtJobRequestHistVO ctJobRequestHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ctJobRequestHistVO", ctJobRequestHistVO);
			return "ct/ctJobRequestHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ctJobRequestHistVO.setRegId(loginVO.getUserId());
		ctJobRequestHistVO.setUpdId(loginVO.getUserId());

		ctJobRequestHistService.insertCtJobRequestHist(ctJobRequestHistVO);
		status.setComplete();
		return "forward:/ct/ctJobRequestHistList.do";
	}

	/**
	 * 업무의뢰 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ct/ctJobRequestHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ct/updateCtJobRequestHistView.do")
	public String updateCtJobRequestHistView(@RequestParam("sel_jobReqNo") String jobReqNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CtJobRequestHistVO vo = new CtJobRequestHistVO();
		vo.setJobReqNo(jobReqNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 ctJobRequestHistVO
		model.addAttribute(selectCtJobRequestHist(vo, searchVO));
		return "ct/ctJobRequestHistRegister";
	}

	/**
	 * 업무의뢰 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtJobRequestHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ctJobRequestHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public CtJobRequestHistVO selectCtJobRequestHist(CtJobRequestHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ctJobRequestHistService.selectCtJobRequestHist(vo);
	}

	/**
	 * 업무의뢰 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctJobRequestHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ct/updateCtJobRequestHist.do")
	public String updateCtJobRequestHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CtJobRequestHistVO ctJobRequestHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ctJobRequestHistVO", ctJobRequestHistVO);
			return "ct/ctJobRequestHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ctJobRequestHistVO.setUpdId(loginVO.getUserId());

		ctJobRequestHistService.updateCtJobRequestHist(ctJobRequestHistVO);
		status.setComplete();
		return "forward:/ct/ctJobRequestHistList.do";
	}

	/**
	 * 업무의뢰 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctJobRequestHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ct/deleteCtJobRequestHist.do")
	public String deleteCtJobRequestHist(CtJobRequestHistVO ctJobRequestHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CtJobRequestHist : " + ctJobRequestHistVO.getJobReqNo());
		ctJobRequestHistService.deleteCtJobRequestHist(ctJobRequestHistVO);
		status.setComplete();
		return "forward:/ct/ctJobRequestHistList.do";
	}

}
