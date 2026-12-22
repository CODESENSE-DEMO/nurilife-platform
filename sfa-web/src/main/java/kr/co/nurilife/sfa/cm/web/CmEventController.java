package kr.co.nurilife.sfa.cm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.cm.service.CmEventService;
import kr.co.nurilife.sfa.cm.service.CmEventVO;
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
 * @Class Name : CmEventController.java
 * @Description : 고객이벤트 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.03     이정민         최초생성
 * @ 2019.06.03     이정민         CSR-2019-0365 상품 개정 반영
 * @ 2022.01.18     강민호         CSR-2022-0330 성능 개선(인덱스 힌트 추가)
 * @ 2022.12.03     권혁진         CSR-2022-0724 정렬순서 변경
 * @ 2024.06.13     윤태식         CSR-2024-0235 금감원 지적사항 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (이정민)
 * @since 2015.07.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CmEventController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CmEventController.class);

	/** CmEventService */
	@Resource(name = "cmEventService")
	private CmEventService cmEventService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 고객이벤트 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "cm/cmEvent/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cm/cmEvent/list.do")
	public String retrieveCmEventList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = cmEventService.retrieveCmEventList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = cmEventService.retrieveCmEventListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "cm/cmEvent/list";
	}

	/**
	 * 고객이벤트 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cm/cmEvent/form"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmEvent/form.do")
	public String addCmEventView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("cmEventVO", new CmEventVO());
		return "cm/cmEvent/form";
	}

	/**
	 * 고객이벤트을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cm/cmEvent/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cm/cmEvent/regist.do", method = RequestMethod.POST)
	public String addCmEvent(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CmEventVO cmEventVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cmEventVO", cmEventVO);
			return "cm/cmEvent/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cmEventVO.setRegId(loginVO.getUserId());
		cmEventVO.setUpdId(loginVO.getUserId());

		cmEventService.registCmEvent(cmEventVO);
		status.setComplete();
		return "forward:/cm/cmEvent/list.do";
	}

	/**
	 * 고객이벤트 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cm/cmEvent/form"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmEvent/detail.do")
	public String updateCmEventView(@RequestParam("sel_eventNo") String eventNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CmEventVO vo = new CmEventVO();
		vo.setEventNo(eventNo);
		// 변수명은 CoC 에 따라 cmEventVO
		model.addAttribute(retrieveCmEvent(vo, searchVO));
		return "cm/cmEvent/form";
	}

	/**
	 * 고객이벤트을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmEventVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("cmEventVO") - 조회한 정보
	 * @exception Exception
	 */
	public CmEventVO retrieveCmEvent(CmEventVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return cmEventService.retrieveCmEvent(vo);
	}

	/**
	 * 고객이벤트을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cm/cmEvent/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmEvent/modify.do")
	public String updateCmEvent(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CmEventVO cmEventVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cmEventVO", cmEventVO);
			return "cm/cmEvent/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cmEventVO.setUpdId(loginVO.getUserId());

		cmEventService.modifyCmEvent(cmEventVO);
		status.setComplete();
		return "forward:/cm/cmEvent/list.do";
	}

	/**
	 * 고객이벤트을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cm/cmEvent/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmEvent/remove.do")
	public String deleteCmEvent(CmEventVO cmEventVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CmEvent : " + cmEventVO.getEventNo());
		cmEventService.removeCmEvent(cmEventVO);
		status.setComplete();
		return "forward:/cm/cmEvent/list.do";
	}

}
