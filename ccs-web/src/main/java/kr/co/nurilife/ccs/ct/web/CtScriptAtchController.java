package kr.co.nurilife.ccs.ct.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.ct.service.CtScriptAtchService;
import kr.co.nurilife.ccs.ct.service.CtScriptAtchVO;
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
 * @Class Name : CtScriptAtchController.java
 * @Description : 상담스크립트 첨부 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.27     강민호         최초생성
 * @ 2024.03.04     권혁진         CSR-2024-0706 불필요 로그 정리
 *
 * @author 누리생명 콜센터시스템 개발팀 (강민호)
 * @since 2013.09.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CtScriptAtchController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CtScriptAtchController.class);

	/** CtScriptAtchService */
	@Resource(name = "ctScriptAtchService")
	private CtScriptAtchService ctScriptAtchService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 상담스크립트 첨부 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ct/ctScriptAtchList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ct/ctScriptAtchList.do")
	public String selectCtScriptAtchList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ctScriptAtchService.selectCtScriptAtchList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ctScriptAtchService.selectCtScriptAtchListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ct/ctScriptAtchList";
	}

	/**
	 * 상담스크립트 첨부 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ct/ctScriptAtchRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ct/addCtScriptAtchView.do")
	public String addCtScriptAtchView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ctScriptAtchVO", new CtScriptAtchVO());
		return "ct/ctScriptAtchRegister";
	}

	/**
	 * 상담스크립트 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctScriptAtchList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ct/addCtScriptAtch.do", method = RequestMethod.POST)
	public String addCtScriptAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CtScriptAtchVO ctScriptAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ctScriptAtchVO", ctScriptAtchVO);
			return "ct/ctScriptAtchRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ctScriptAtchVO.setRegId(loginVO.getUserId());
		ctScriptAtchVO.setUpdId(loginVO.getUserId());

		ctScriptAtchService.insertCtScriptAtch(ctScriptAtchVO);
		status.setComplete();
		return "forward:/ct/ctScriptAtchList.do";
	}

	/**
	 * 상담스크립트 첨부 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ct/ctScriptAtchRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ct/updateCtScriptAtchView.do")
	public String updateCtScriptAtchView(@RequestParam("sel_scriptNo") String scriptNo, @RequestParam("sel_atchSeq") String atchSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CtScriptAtchVO vo = new CtScriptAtchVO();
		vo.setScriptNo(scriptNo);
		vo.setAtchSeq(atchSeq);
		// 변수명은 CoC 에 따라 ctScriptAtchVO
		model.addAttribute(selectCtScriptAtch(vo, searchVO));
		return "ct/ctScriptAtchRegister";
	}

	/**
	 * 상담스크립트 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtScriptAtchVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ctScriptAtchVO") - 조회한 정보
	 * @exception Exception
	 */
	public CtScriptAtchVO selectCtScriptAtch(CtScriptAtchVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ctScriptAtchService.selectCtScriptAtch(vo);
	}

	/**
	 * 상담스크립트 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctScriptAtchList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ct/updateCtScriptAtch.do")
	public String updateCtScriptAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CtScriptAtchVO ctScriptAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ctScriptAtchVO", ctScriptAtchVO);
			return "ct/ctScriptAtchRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ctScriptAtchVO.setUpdId(loginVO.getUserId());

		ctScriptAtchService.updateCtScriptAtch(ctScriptAtchVO);
		status.setComplete();
		return "forward:/ct/ctScriptAtchList.do";
	}

	/**
	 * 상담스크립트 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctScriptAtchList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ct/deleteCtScriptAtch.do")
	public String deleteCtScriptAtch(CtScriptAtchVO ctScriptAtchVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CtScriptAtch : " + ctScriptAtchVO.getScriptNo());
		ctScriptAtchService.deleteCtScriptAtch(ctScriptAtchVO);
		status.setComplete();
		return "forward:/ct/ctScriptAtchList.do";
	}

}
