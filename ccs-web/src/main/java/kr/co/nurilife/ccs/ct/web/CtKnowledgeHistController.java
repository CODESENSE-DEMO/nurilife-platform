package kr.co.nurilife.ccs.ct.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.ct.service.CtKnowledgeHistService;
import kr.co.nurilife.ccs.ct.service.CtKnowledgeHistVO;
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
 * @Class Name : CtKnowledgeHistController.java
 * @Description : 지식정보 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.17     김성훈         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (김성훈)
 * @since 2013.09.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CtKnowledgeHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CtKnowledgeHistController.class);

	/** CtKnowledgeHistService */
	@Resource(name = "ctKnowledgeHistService")
	private CtKnowledgeHistService ctKnowledgeHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 지식정보 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ct/ctKnowledgeHistList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ct/ctKnowledgeHistList.do")
	public String selectCtKnowledgeHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ctKnowledgeHistService.selectCtKnowledgeHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ctKnowledgeHistService.selectCtKnowledgeHistListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ct/ctKnowledgeHistList";
	}

	/**
	 * 지식정보 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ct/ctKnowledgeHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ct/addCtKnowledgeHistView.do")
	public String addCtKnowledgeHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ctKnowledgeHistVO", new CtKnowledgeHistVO());
		return "ct/ctKnowledgeHistRegister";
	}

	/**
	 * 지식정보 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctKnowledgeHistList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ct/addCtKnowledgeHist.do", method = RequestMethod.POST)
	public String addCtKnowledgeHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CtKnowledgeHistVO ctKnowledgeHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ctKnowledgeHistVO", ctKnowledgeHistVO);
			return "ct/ctKnowledgeHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ctKnowledgeHistVO.setRegId(loginVO.getUserId());
		ctKnowledgeHistVO.setUpdId(loginVO.getUserId());

		ctKnowledgeHistService.insertCtKnowledgeHist(ctKnowledgeHistVO);
		status.setComplete();
		return "forward:/ct/ctKnowledgeHistList.do";
	}

	/**
	 * 지식정보 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ct/ctKnowledgeHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ct/updateCtKnowledgeHistView.do")
	public String updateCtKnowledgeHistView(@RequestParam("sel_knowNo") String knowNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CtKnowledgeHistVO vo = new CtKnowledgeHistVO();
		vo.setKnowNo(knowNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 ctKnowledgeHistVO
		model.addAttribute(selectCtKnowledgeHist(vo, searchVO));
		return "ct/ctKnowledgeHistRegister";
	}

	/**
	 * 지식정보 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtKnowledgeHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ctKnowledgeHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public CtKnowledgeHistVO selectCtKnowledgeHist(CtKnowledgeHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ctKnowledgeHistService.selectCtKnowledgeHist(vo);
	}

	/**
	 * 지식정보 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctKnowledgeHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ct/updateCtKnowledgeHist.do")
	public String updateCtKnowledgeHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CtKnowledgeHistVO ctKnowledgeHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ctKnowledgeHistVO", ctKnowledgeHistVO);
			return "ct/ctKnowledgeHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ctKnowledgeHistVO.setUpdId(loginVO.getUserId());

		ctKnowledgeHistService.updateCtKnowledgeHist(ctKnowledgeHistVO);
		status.setComplete();
		return "forward:/ct/ctKnowledgeHistList.do";
	}

	/**
	 * 지식정보 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctKnowledgeHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ct/deleteCtKnowledgeHist.do")
	public String deleteCtKnowledgeHist(CtKnowledgeHistVO ctKnowledgeHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CtKnowledgeHist : " + ctKnowledgeHistVO.getKnowNo());
		ctKnowledgeHistService.deleteCtKnowledgeHist(ctKnowledgeHistVO);
		status.setComplete();
		return "forward:/ct/ctKnowledgeHistList.do";
	}

}
