package kr.co.nurilife.sfa.rm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.rm.service.RmDismissService;
import kr.co.nurilife.sfa.rm.service.RmDismissVO;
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
 * @Class Name : RmDismissController.java
 * @Description : 해촉 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.03     박지영         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (박지영)
 * @since 2015.07.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RmDismissController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RmDismissController.class);

	/** RmDismissService */
	@Resource(name = "rmDismissService")
	private RmDismissService rmDismissService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 해촉 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rm/rmDismiss/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rm/rmDismiss/list.do")
	public String retrieveRmDismissList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rmDismissService.retrieveRmDismissList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rmDismissService.retrieveRmDismissListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rm/rmDismiss/list";
	}

	/**
	 * 해촉 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rm/rmDismiss/form"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmDismiss/form.do")
	public String addRmDismissView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rmDismissVO", new RmDismissVO());
		return "rm/rmDismiss/form";
	}

	/**
	 * 해촉을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rm/rmDismiss/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rm/rmDismiss/regist.do", method = RequestMethod.POST)
	public String addRmDismiss(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RmDismissVO rmDismissVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rmDismissVO", rmDismissVO);
			return "rm/rmDismiss/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rmDismissVO.setRegId(loginVO.getUserId());
		rmDismissVO.setUpdId(loginVO.getUserId());

		rmDismissService.registRmDismiss(rmDismissVO);
		status.setComplete();
		return "forward:/rm/rmDismiss/list.do";
	}

	/**
	 * 해촉 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rm/rmDismiss/form"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmDismiss/detail.do")
	public String updateRmDismissView(@RequestParam("sel_dismissNo") String dismissNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RmDismissVO vo = new RmDismissVO();
		vo.setDismissNo(dismissNo);
		// 변수명은 CoC 에 따라 rmDismissVO
		model.addAttribute(retrieveRmDismiss(vo, searchVO));
		return "rm/rmDismiss/form";
	}

	/**
	 * 해촉을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RmDismissVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rmDismissVO") - 조회한 정보
	 * @exception Exception
	 */
	public RmDismissVO retrieveRmDismiss(RmDismissVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rmDismissService.retrieveRmDismiss(vo);
	}

	/**
	 * 해촉을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rm/rmDismiss/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmDismiss/modify.do")
	public String updateRmDismiss(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RmDismissVO rmDismissVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rmDismissVO", rmDismissVO);
			return "rm/rmDismiss/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rmDismissVO.setUpdId(loginVO.getUserId());

		rmDismissService.modifyRmDismiss(rmDismissVO);
		status.setComplete();
		return "forward:/rm/rmDismiss/list.do";
	}

	/**
	 * 해촉을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rm/rmDismiss/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rm/rmDismiss/remove.do")
	public String deleteRmDismiss(RmDismissVO rmDismissVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RmDismiss : " + rmDismissVO.getDismissNo());
		rmDismissService.removeRmDismiss(rmDismissVO);
		status.setComplete();
		return "forward:/rm/rmDismiss/list.do";
	}

}
