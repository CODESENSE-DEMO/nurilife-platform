package kr.co.nurilife.ccs.ct.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.ct.service.CtKnowledgeService;
import kr.co.nurilife.ccs.ct.service.CtKnowledgeVO;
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
 * @Class Name : CtKnowledgeController.java
 * @Description : 지식정보 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.25     장혜린         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (장혜린)
 * @since 2013.09.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CtKnowledgeController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CtKnowledgeController.class);

	/** CtKnowledgeService */
	@Resource(name = "ctKnowledgeService")
	private CtKnowledgeService ctKnowledgeService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 지식정보 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ct/ctKnowledgeList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ct/ctKnowledgeList.do")
	public String selectCtKnowledgeList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ctKnowledgeService.selectCtKnowledgeList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ctKnowledgeService.selectCtKnowledgeListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ct/ctKnowledgeList";
	}

	/**
	 * 지식정보 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ct/ctKnowledgeRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ct/addCtKnowledgeView.do")
	public String addCtKnowledgeView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ctKnowledgeVO", new CtKnowledgeVO());
		return "ct/ctKnowledgeRegister";
	}

	/**
	 * 지식정보을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctKnowledgeList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ct/addCtKnowledge.do", method = RequestMethod.POST)
	public String addCtKnowledge(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CtKnowledgeVO ctKnowledgeVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ctKnowledgeVO", ctKnowledgeVO);
			return "ct/ctKnowledgeRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ctKnowledgeVO.setRegId(loginVO.getUserId());
		ctKnowledgeVO.setUpdId(loginVO.getUserId());

		ctKnowledgeService.insertCtKnowledge(ctKnowledgeVO);
		status.setComplete();
		return "forward:/ct/ctKnowledgeList.do";
	}

	/**
	 * 지식정보 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ct/ctKnowledgeRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ct/updateCtKnowledgeView.do")
	public String updateCtKnowledgeView(@RequestParam("sel_knowNo") String knowNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CtKnowledgeVO vo = new CtKnowledgeVO();
		vo.setKnowNo(knowNo);
		// 변수명은 CoC 에 따라 ctKnowledgeVO
		model.addAttribute(selectCtKnowledge(vo, searchVO));
		return "ct/ctKnowledgeRegister";
	}

	/**
	 * 지식정보을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtKnowledgeVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ctKnowledgeVO") - 조회한 정보
	 * @exception Exception
	 */
	public CtKnowledgeVO selectCtKnowledge(CtKnowledgeVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ctKnowledgeService.selectCtKnowledge(vo);
	}

	/**
	 * 지식정보을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctKnowledgeList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ct/updateCtKnowledge.do")
	public String updateCtKnowledge(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CtKnowledgeVO ctKnowledgeVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ctKnowledgeVO", ctKnowledgeVO);
			return "ct/ctKnowledgeRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ctKnowledgeVO.setUpdId(loginVO.getUserId());

		ctKnowledgeService.updateCtKnowledge(ctKnowledgeVO);
		status.setComplete();
		return "forward:/ct/ctKnowledgeList.do";
	}

	/**
	 * 지식정보을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctKnowledgeList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ct/deleteCtKnowledge.do")
	public String deleteCtKnowledge(CtKnowledgeVO ctKnowledgeVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CtKnowledge : " + ctKnowledgeVO.getKnowNo());
		ctKnowledgeService.deleteCtKnowledge(ctKnowledgeVO);
		status.setComplete();
		return "forward:/ct/ctKnowledgeList.do";
	}

}
