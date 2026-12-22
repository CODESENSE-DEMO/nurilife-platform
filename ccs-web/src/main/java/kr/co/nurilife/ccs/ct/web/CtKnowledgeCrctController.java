package kr.co.nurilife.ccs.ct.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.ct.service.CtKnowledgeCrctService;
import kr.co.nurilife.ccs.ct.service.CtKnowledgeCrctVO;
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
 * @Class Name : CtKnowledgeCrctController.java
 * @Description : 지식정보 정정 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.11     이정민         최초생성
 * @ 2021.12.14     정수진         CSR-2021-0123 신규 상품 대응
 *
 * @author 누리생명 콜센터시스템 개발팀 (이정민)
 * @since 2013.09.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CtKnowledgeCrctController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CtKnowledgeCrctController.class);

	/** CtKnowledgeCrctService */
	@Resource(name = "ctKnowledgeCrctService")
	private CtKnowledgeCrctService ctKnowledgeCrctService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 지식정보 정정 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ct/ctKnowledgeCrctList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ct/ctKnowledgeCrctList.do")
	public String selectCtKnowledgeCrctList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ctKnowledgeCrctService.selectCtKnowledgeCrctList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ctKnowledgeCrctService.selectCtKnowledgeCrctListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ct/ctKnowledgeCrctList";
	}

	/**
	 * 지식정보 정정 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ct/ctKnowledgeCrctRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ct/addCtKnowledgeCrctView.do")
	public String addCtKnowledgeCrctView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ctKnowledgeCrctVO", new CtKnowledgeCrctVO());
		return "ct/ctKnowledgeCrctRegister";
	}

	/**
	 * 지식정보 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctKnowledgeCrctList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ct/addCtKnowledgeCrct.do", method = RequestMethod.POST)
	public String addCtKnowledgeCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CtKnowledgeCrctVO ctKnowledgeCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ctKnowledgeCrctVO", ctKnowledgeCrctVO);
			return "ct/ctKnowledgeCrctRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ctKnowledgeCrctVO.setRegId(loginVO.getUserId());
		ctKnowledgeCrctVO.setUpdId(loginVO.getUserId());

		ctKnowledgeCrctService.insertCtKnowledgeCrct(ctKnowledgeCrctVO);
		status.setComplete();
		return "forward:/ct/ctKnowledgeCrctList.do";
	}

	/**
	 * 지식정보 정정 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ct/ctKnowledgeCrctRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ct/updateCtKnowledgeCrctView.do")
	public String updateCtKnowledgeCrctView(@RequestParam("sel_knowNo") String knowNo, @RequestParam("sel_crctSeq") String crctSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CtKnowledgeCrctVO vo = new CtKnowledgeCrctVO();
		vo.setKnowNo(knowNo);
		vo.setCrctSeq(crctSeq);
		// 변수명은 CoC 에 따라 ctKnowledgeCrctVO
		model.addAttribute(selectCtKnowledgeCrct(vo, searchVO));
		return "ct/ctKnowledgeCrctRegister";
	}

	/**
	 * 지식정보 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtKnowledgeCrctVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ctKnowledgeCrctVO") - 조회한 정보
	 * @exception Exception
	 */
	public CtKnowledgeCrctVO selectCtKnowledgeCrct(CtKnowledgeCrctVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ctKnowledgeCrctService.selectCtKnowledgeCrct(vo);
	}

	/**
	 * 지식정보 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctKnowledgeCrctList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ct/updateCtKnowledgeCrct.do")
	public String updateCtKnowledgeCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CtKnowledgeCrctVO ctKnowledgeCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ctKnowledgeCrctVO", ctKnowledgeCrctVO);
			return "ct/ctKnowledgeCrctRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ctKnowledgeCrctVO.setUpdId(loginVO.getUserId());

		ctKnowledgeCrctService.updateCtKnowledgeCrct(ctKnowledgeCrctVO);
		status.setComplete();
		return "forward:/ct/ctKnowledgeCrctList.do";
	}

	/**
	 * 지식정보 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctKnowledgeCrctList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ct/deleteCtKnowledgeCrct.do")
	public String deleteCtKnowledgeCrct(CtKnowledgeCrctVO ctKnowledgeCrctVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CtKnowledgeCrct : " + ctKnowledgeCrctVO.getKnowNo());
		ctKnowledgeCrctService.deleteCtKnowledgeCrct(ctKnowledgeCrctVO);
		status.setComplete();
		return "forward:/ct/ctKnowledgeCrctList.do";
	}

}
