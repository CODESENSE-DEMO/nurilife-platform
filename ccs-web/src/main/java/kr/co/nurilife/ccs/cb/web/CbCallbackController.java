package kr.co.nurilife.ccs.cb.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.cb.service.CbCallbackService;
import kr.co.nurilife.ccs.cb.service.CbCallbackVO;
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
 * @Class Name : CbCallbackController.java
 * @Description : 콜백 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.03     권혁진         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (권혁진)
 * @since 2013.09.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CbCallbackController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CbCallbackController.class);

	/** CbCallbackService */
	@Resource(name = "cbCallbackService")
	private CbCallbackService cbCallbackService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 콜백 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "cb/cbCallbackList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cb/cbCallbackList.do")
	public String selectCbCallbackList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = cbCallbackService.selectCbCallbackList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = cbCallbackService.selectCbCallbackListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "cb/cbCallbackList";
	}

	/**
	 * 콜백 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cb/cbCallbackRegister"
	 * @exception Exception
	 */
	@RequestMapping("/cb/addCbCallbackView.do")
	public String addCbCallbackView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("cbCallbackVO", new CbCallbackVO());
		return "cb/cbCallbackRegister";
	}

	/**
	 * 콜백을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cb/cbCallbackList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cb/addCbCallback.do", method = RequestMethod.POST)
	public String addCbCallback(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CbCallbackVO cbCallbackVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cbCallbackVO", cbCallbackVO);
			return "cb/cbCallbackRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cbCallbackVO.setRegId(loginVO.getUserId());
		cbCallbackVO.setUpdId(loginVO.getUserId());

		cbCallbackService.insertCbCallback(cbCallbackVO);
		status.setComplete();
		return "forward:/cb/cbCallbackList.do";
	}

	/**
	 * 콜백 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cb/cbCallbackRegister"
	 * @exception Exception
	 */
	@RequestMapping("/cb/updateCbCallbackView.do")
	public String updateCbCallbackView(@RequestParam("sel_callbackNo") String callbackNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CbCallbackVO vo = new CbCallbackVO();
		vo.setCallbackNo(callbackNo);
		// 변수명은 CoC 에 따라 cbCallbackVO
		model.addAttribute(selectCbCallback(vo, searchVO));
		return "cb/cbCallbackRegister";
	}

	/**
	 * 콜백을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbCallbackVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("cbCallbackVO") - 조회한 정보
	 * @exception Exception
	 */
	public CbCallbackVO selectCbCallback(CbCallbackVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return cbCallbackService.selectCbCallback(vo);
	}

	/**
	 * 콜백을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cb/cbCallbackList.do"
	 * @exception Exception
	 */
	@RequestMapping("/cb/updateCbCallback.do")
	public String updateCbCallback(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CbCallbackVO cbCallbackVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cbCallbackVO", cbCallbackVO);
			return "cb/cbCallbackRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cbCallbackVO.setUpdId(loginVO.getUserId());

		cbCallbackService.updateCbCallback(cbCallbackVO);
		status.setComplete();
		return "forward:/cb/cbCallbackList.do";
	}

	/**
	 * 콜백을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cb/cbCallbackList.do"
	 * @exception Exception
	 */
	@RequestMapping("/cb/deleteCbCallback.do")
	public String deleteCbCallback(CbCallbackVO cbCallbackVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CbCallback : " + cbCallbackVO.getCallbackNo());
		cbCallbackService.deleteCbCallback(cbCallbackVO);
		status.setComplete();
		return "forward:/cb/cbCallbackList.do";
	}

}
