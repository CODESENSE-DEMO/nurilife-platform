package kr.co.nurilife.ccs.ct.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.ct.service.CtKnowledgeAtchService;
import kr.co.nurilife.ccs.ct.service.CtKnowledgeAtchVO;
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
 * @Class Name : CtKnowledgeAtchController.java
 * @Description : 지식정보 첨부 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.18     이정민         최초생성
 * @ 2015.01.13     오지은         CSR-2015-0883 금감원 지적사항 반영
 * @ 2016.01.10     임재현         CSR-2016-0395 불필요 로그 정리
 * @ 2016.12.16     권혁진         CSR-2016-0541 검색조건 기본값 변경
 * @ 2022.04.21     신미경         CSR-2022-0386 예외처리 보완
 *
 * @author 누리생명 콜센터시스템 개발팀 (이정민)
 * @since 2013.09.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CtKnowledgeAtchController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CtKnowledgeAtchController.class);

	/** CtKnowledgeAtchService */
	@Resource(name = "ctKnowledgeAtchService")
	private CtKnowledgeAtchService ctKnowledgeAtchService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 지식정보 첨부 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ct/ctKnowledgeAtchList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ct/ctKnowledgeAtchList.do")
	public String selectCtKnowledgeAtchList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ctKnowledgeAtchService.selectCtKnowledgeAtchList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ctKnowledgeAtchService.selectCtKnowledgeAtchListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ct/ctKnowledgeAtchList";
	}

	/**
	 * 지식정보 첨부 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ct/ctKnowledgeAtchRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ct/addCtKnowledgeAtchView.do")
	public String addCtKnowledgeAtchView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ctKnowledgeAtchVO", new CtKnowledgeAtchVO());
		return "ct/ctKnowledgeAtchRegister";
	}

	/**
	 * 지식정보 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctKnowledgeAtchList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ct/addCtKnowledgeAtch.do", method = RequestMethod.POST)
	public String addCtKnowledgeAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CtKnowledgeAtchVO ctKnowledgeAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ctKnowledgeAtchVO", ctKnowledgeAtchVO);
			return "ct/ctKnowledgeAtchRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ctKnowledgeAtchVO.setRegId(loginVO.getUserId());
		ctKnowledgeAtchVO.setUpdId(loginVO.getUserId());

		ctKnowledgeAtchService.insertCtKnowledgeAtch(ctKnowledgeAtchVO);
		status.setComplete();
		return "forward:/ct/ctKnowledgeAtchList.do";
	}

	/**
	 * 지식정보 첨부 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ct/ctKnowledgeAtchRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ct/updateCtKnowledgeAtchView.do")
	public String updateCtKnowledgeAtchView(@RequestParam("sel_knowNo") String knowNo, @RequestParam("sel_atchSeq") String atchSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CtKnowledgeAtchVO vo = new CtKnowledgeAtchVO();
		vo.setKnowNo(knowNo);
		vo.setAtchSeq(atchSeq);
		// 변수명은 CoC 에 따라 ctKnowledgeAtchVO
		model.addAttribute(selectCtKnowledgeAtch(vo, searchVO));
		return "ct/ctKnowledgeAtchRegister";
	}

	/**
	 * 지식정보 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtKnowledgeAtchVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ctKnowledgeAtchVO") - 조회한 정보
	 * @exception Exception
	 */
	public CtKnowledgeAtchVO selectCtKnowledgeAtch(CtKnowledgeAtchVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ctKnowledgeAtchService.selectCtKnowledgeAtch(vo);
	}

	/**
	 * 지식정보 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctKnowledgeAtchList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ct/updateCtKnowledgeAtch.do")
	public String updateCtKnowledgeAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CtKnowledgeAtchVO ctKnowledgeAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ctKnowledgeAtchVO", ctKnowledgeAtchVO);
			return "ct/ctKnowledgeAtchRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ctKnowledgeAtchVO.setUpdId(loginVO.getUserId());

		ctKnowledgeAtchService.updateCtKnowledgeAtch(ctKnowledgeAtchVO);
		status.setComplete();
		return "forward:/ct/ctKnowledgeAtchList.do";
	}

	/**
	 * 지식정보 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctKnowledgeAtchList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ct/deleteCtKnowledgeAtch.do")
	public String deleteCtKnowledgeAtch(CtKnowledgeAtchVO ctKnowledgeAtchVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CtKnowledgeAtch : " + ctKnowledgeAtchVO.getKnowNo());
		ctKnowledgeAtchService.deleteCtKnowledgeAtch(ctKnowledgeAtchVO);
		status.setComplete();
		return "forward:/ct/ctKnowledgeAtchList.do";
	}

}
