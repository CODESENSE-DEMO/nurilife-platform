package kr.co.nurilife.sfa.cm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.cm.service.CmEventNotiService;
import kr.co.nurilife.sfa.cm.service.CmEventNotiVO;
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
 * @Class Name : CmEventNotiController.java
 * @Description : 고객이벤트 통지 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.05     서준호         최초생성
 * @ 2021.12.19     서준호         CSR-2021-0312 예외처리 보완
 * @ 2023.06.08     이정민         CSR-2023-0423 상품 개정 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (서준호)
 * @since 2015.07.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CmEventNotiController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CmEventNotiController.class);

	/** CmEventNotiService */
	@Resource(name = "cmEventNotiService")
	private CmEventNotiService cmEventNotiService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 고객이벤트 통지 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "cm/cmEventNoti/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cm/cmEventNoti/list.do")
	public String retrieveCmEventNotiList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = cmEventNotiService.retrieveCmEventNotiList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = cmEventNotiService.retrieveCmEventNotiListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "cm/cmEventNoti/list";
	}

	/**
	 * 고객이벤트 통지 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cm/cmEventNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmEventNoti/form.do")
	public String addCmEventNotiView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("cmEventNotiVO", new CmEventNotiVO());
		return "cm/cmEventNoti/form";
	}

	/**
	 * 고객이벤트 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cm/cmEventNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cm/cmEventNoti/regist.do", method = RequestMethod.POST)
	public String addCmEventNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CmEventNotiVO cmEventNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cmEventNotiVO", cmEventNotiVO);
			return "cm/cmEventNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cmEventNotiVO.setRegId(loginVO.getUserId());
		cmEventNotiVO.setUpdId(loginVO.getUserId());

		cmEventNotiService.registCmEventNoti(cmEventNotiVO);
		status.setComplete();
		return "forward:/cm/cmEventNoti/list.do";
	}

	/**
	 * 고객이벤트 통지 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cm/cmEventNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmEventNoti/detail.do")
	public String updateCmEventNotiView(@RequestParam("sel_eventNo") String eventNo, @RequestParam("sel_notiSeq") String notiSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CmEventNotiVO vo = new CmEventNotiVO();
		vo.setEventNo(eventNo);
		vo.setNotiSeq(notiSeq);
		// 변수명은 CoC 에 따라 cmEventNotiVO
		model.addAttribute(retrieveCmEventNoti(vo, searchVO));
		return "cm/cmEventNoti/form";
	}

	/**
	 * 고객이벤트 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmEventNotiVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("cmEventNotiVO") - 조회한 정보
	 * @exception Exception
	 */
	public CmEventNotiVO retrieveCmEventNoti(CmEventNotiVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return cmEventNotiService.retrieveCmEventNoti(vo);
	}

	/**
	 * 고객이벤트 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cm/cmEventNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmEventNoti/modify.do")
	public String updateCmEventNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CmEventNotiVO cmEventNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cmEventNotiVO", cmEventNotiVO);
			return "cm/cmEventNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cmEventNotiVO.setUpdId(loginVO.getUserId());

		cmEventNotiService.modifyCmEventNoti(cmEventNotiVO);
		status.setComplete();
		return "forward:/cm/cmEventNoti/list.do";
	}

	/**
	 * 고객이벤트 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cm/cmEventNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmEventNoti/remove.do")
	public String deleteCmEventNoti(CmEventNotiVO cmEventNotiVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CmEventNoti : " + cmEventNotiVO.getEventNo());
		cmEventNotiService.removeCmEventNoti(cmEventNotiVO);
		status.setComplete();
		return "forward:/cm/cmEventNoti/list.do";
	}

}
