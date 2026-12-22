package kr.co.nurilife.sfa.pf.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.pf.service.PfCommissionService;
import kr.co.nurilife.sfa.pf.service.PfCommissionVO;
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
 * @Class Name : PfCommissionController.java
 * @Description : 모집수수료 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.18     권혁진         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (권혁진)
 * @since 2015.07.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PfCommissionController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PfCommissionController.class);

	/** PfCommissionService */
	@Resource(name = "pfCommissionService")
	private PfCommissionService pfCommissionService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 모집수수료 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "pf/pfCommission/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pf/pfCommission/list.do")
	public String retrievePfCommissionList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = pfCommissionService.retrievePfCommissionList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = pfCommissionService.retrievePfCommissionListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "pf/pfCommission/list";
	}

	/**
	 * 모집수수료 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pf/pfCommission/form"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfCommission/form.do")
	public String addPfCommissionView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("pfCommissionVO", new PfCommissionVO());
		return "pf/pfCommission/form";
	}

	/**
	 * 모집수수료을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfCommission/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pf/pfCommission/regist.do", method = RequestMethod.POST)
	public String addPfCommission(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PfCommissionVO pfCommissionVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pfCommissionVO", pfCommissionVO);
			return "pf/pfCommission/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pfCommissionVO.setRegId(loginVO.getUserId());
		pfCommissionVO.setUpdId(loginVO.getUserId());

		pfCommissionService.registPfCommission(pfCommissionVO);
		status.setComplete();
		return "forward:/pf/pfCommission/list.do";
	}

	/**
	 * 모집수수료 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pf/pfCommission/form"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfCommission/detail.do")
	public String updatePfCommissionView(@RequestParam("sel_commNo") String commNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PfCommissionVO vo = new PfCommissionVO();
		vo.setCommNo(commNo);
		// 변수명은 CoC 에 따라 pfCommissionVO
		model.addAttribute(retrievePfCommission(vo, searchVO));
		return "pf/pfCommission/form";
	}

	/**
	 * 모집수수료을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfCommissionVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("pfCommissionVO") - 조회한 정보
	 * @exception Exception
	 */
	public PfCommissionVO retrievePfCommission(PfCommissionVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return pfCommissionService.retrievePfCommission(vo);
	}

	/**
	 * 모집수수료을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfCommission/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfCommission/modify.do")
	public String updatePfCommission(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PfCommissionVO pfCommissionVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pfCommissionVO", pfCommissionVO);
			return "pf/pfCommission/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pfCommissionVO.setUpdId(loginVO.getUserId());

		pfCommissionService.modifyPfCommission(pfCommissionVO);
		status.setComplete();
		return "forward:/pf/pfCommission/list.do";
	}

	/**
	 * 모집수수료을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfCommission/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfCommission/remove.do")
	public String deletePfCommission(PfCommissionVO pfCommissionVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PfCommission : " + pfCommissionVO.getCommNo());
		pfCommissionService.removePfCommission(pfCommissionVO);
		status.setComplete();
		return "forward:/pf/pfCommission/list.do";
	}

}
