package kr.co.nurilife.nbs.ag.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.ag.service.AgCommissionService;
import kr.co.nurilife.nbs.ag.service.AgCommissionVO;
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
 * @Class Name : AgCommissionController.java
 * @Description : 수수료 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.26     오지은         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (오지은)
 * @since 2016.05.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class AgCommissionController {

	private static final Logger LOGGER = LoggerFactory.getLogger(AgCommissionController.class);

	/** AgCommissionService */
	@Resource(name = "agCommissionService")
	private AgCommissionService agCommissionService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 수수료 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ag/agCommission/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ag/agCommission/list.do")
	public String retrieveAgCommissionList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = agCommissionService.retrieveAgCommissionList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = agCommissionService.retrieveAgCommissionListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ag/agCommission/list";
	}

	/**
	 * 수수료 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ag/agCommission/form"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ag/agCommission/form.do", method = RequestMethod.GET)
	public String addAgCommissionView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("agCommissionVO", new AgCommissionVO());
		return "ag/agCommission/form";
	}

	/**
	 * 수수료을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ag/agCommission/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ag/agCommission/regist.do", method = RequestMethod.POST)
	public String addAgCommission(@ModelAttribute("searchVO") CmmDefaultVO searchVO, AgCommissionVO agCommissionVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("agCommissionVO", agCommissionVO);
			return "ag/agCommission/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		agCommissionVO.setRegId(loginVO.getUserId());
		agCommissionVO.setUpdId(loginVO.getUserId());

		agCommissionService.registAgCommission(agCommissionVO);
		status.setComplete();
		return "forward:/ag/agCommission/list.do";
	}

	/**
	 * 수수료 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ag/agCommission/form"
	 * @exception Exception
	 */
	@RequestMapping("/ag/agCommission/detail.do")
	public String updateAgCommissionView(@RequestParam("sel_agentCd") String agentCd, @RequestParam("sel_commYm") String commYm, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		AgCommissionVO vo = new AgCommissionVO();
		vo.setAgentCd(agentCd);
		vo.setCommYm(commYm);
		// 변수명은 CoC 에 따라 agCommissionVO
		model.addAttribute(retrieveAgCommission(vo, searchVO));
		return "ag/agCommission/form";
	}

	/**
	 * 수수료을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AgCommissionVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("agCommissionVO") - 조회한 정보
	 * @exception Exception
	 */
	public AgCommissionVO retrieveAgCommission(AgCommissionVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return agCommissionService.retrieveAgCommission(vo);
	}

	/**
	 * 수수료을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ag/agCommission/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ag/agCommission/modify.do")
	public String updateAgCommission(@ModelAttribute("searchVO") CmmDefaultVO searchVO, AgCommissionVO agCommissionVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("agCommissionVO", agCommissionVO);
			return "ag/agCommission/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		agCommissionVO.setUpdId(loginVO.getUserId());

		agCommissionService.modifyAgCommission(agCommissionVO);
		status.setComplete();
		return "forward:/ag/agCommission/list.do";
	}

	/**
	 * 수수료을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ag/agCommission/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ag/agCommission/remove.do")
	public String deleteAgCommission(AgCommissionVO agCommissionVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete AgCommission : " + agCommissionVO.getAgentCd());
		agCommissionService.removeAgCommission(agCommissionVO);
		status.setComplete();
		return "forward:/ag/agCommission/list.do";
	}

}
