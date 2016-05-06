package kr.co.nurilife.nbs.ag.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.ag.service.AgAgentService;
import kr.co.nurilife.nbs.ag.service.AgAgentVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;
import kr.co.nurilife.nbs.cmm.service.LoginVO;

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
 * @Class Name : AgAgentController.java
 * @Description : 설계사 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.11     권혁진         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (권혁진)
 * @since 2016.05.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class AgAgentController {

	private static final Logger LOGGER = LoggerFactory.getLogger(AgAgentController.class);

	/** AgAgentService */
	@Resource(name = "agAgentService")
	private AgAgentService agAgentService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 설계사 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ag/agAgent/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ag/agAgent/list.do")
	public String retrieveAgAgentList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = agAgentService.retrieveAgAgentList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = agAgentService.retrieveAgAgentListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ag/agAgent/list";
	}

	/**
	 * 설계사 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ag/agAgent/form"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ag/agAgent/form.do", method = RequestMethod.GET)
	public String addAgAgentView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("agAgentVO", new AgAgentVO());
		return "ag/agAgent/form";
	}

	/**
	 * 설계사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ag/agAgent/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ag/agAgent/regist.do", method = RequestMethod.POST)
	public String addAgAgent(@ModelAttribute("searchVO") CmmDefaultVO searchVO, AgAgentVO agAgentVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("agAgentVO", agAgentVO);
			return "ag/agAgent/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		agAgentVO.setRegId(loginVO.getUserId());
		agAgentVO.setUpdId(loginVO.getUserId());

		agAgentService.registAgAgent(agAgentVO);
		status.setComplete();
		return "forward:/ag/agAgent/list.do";
	}

	/**
	 * 설계사 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ag/agAgent/form"
	 * @exception Exception
	 */
	@RequestMapping("/ag/agAgent/detail.do")
	public String updateAgAgentView(@RequestParam("sel_agentCd") String agentCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		AgAgentVO vo = new AgAgentVO();
		vo.setAgentCd(agentCd);
		// 변수명은 CoC 에 따라 agAgentVO
		model.addAttribute(retrieveAgAgent(vo, searchVO));
		return "ag/agAgent/form";
	}

	/**
	 * 설계사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AgAgentVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("agAgentVO") - 조회한 정보
	 * @exception Exception
	 */
	public AgAgentVO retrieveAgAgent(AgAgentVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return agAgentService.retrieveAgAgent(vo);
	}

	/**
	 * 설계사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ag/agAgent/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ag/agAgent/modify.do")
	public String updateAgAgent(@ModelAttribute("searchVO") CmmDefaultVO searchVO, AgAgentVO agAgentVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("agAgentVO", agAgentVO);
			return "ag/agAgent/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		agAgentVO.setUpdId(loginVO.getUserId());

		agAgentService.modifyAgAgent(agAgentVO);
		status.setComplete();
		return "forward:/ag/agAgent/list.do";
	}

	/**
	 * 설계사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ag/agAgent/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ag/agAgent/remove.do")
	public String deleteAgAgent(AgAgentVO agAgentVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete AgAgent : " + agAgentVO.getAgentCd());
		agAgentService.removeAgAgent(agAgentVO);
		status.setComplete();
		return "forward:/ag/agAgent/list.do";
	}

}
