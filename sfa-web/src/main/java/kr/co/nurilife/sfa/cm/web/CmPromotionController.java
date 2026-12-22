package kr.co.nurilife.sfa.cm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.cm.service.CmPromotionService;
import kr.co.nurilife.sfa.cm.service.CmPromotionVO;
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
 * @Class Name : CmPromotionController.java
 * @Description : 시책 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.03     이정민         최초생성
 * @ 2016.05.20     오지은         CSR-2016-0756 정렬순서 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (이정민)
 * @since 2015.07.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CmPromotionController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CmPromotionController.class);

	/** CmPromotionService */
	@Resource(name = "cmPromotionService")
	private CmPromotionService cmPromotionService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 시책 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "cm/cmPromotion/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cm/cmPromotion/list.do")
	public String retrieveCmPromotionList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = cmPromotionService.retrieveCmPromotionList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = cmPromotionService.retrieveCmPromotionListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "cm/cmPromotion/list";
	}

	/**
	 * 시책 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cm/cmPromotion/form"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmPromotion/form.do")
	public String addCmPromotionView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("cmPromotionVO", new CmPromotionVO());
		return "cm/cmPromotion/form";
	}

	/**
	 * 시책을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cm/cmPromotion/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cm/cmPromotion/regist.do", method = RequestMethod.POST)
	public String addCmPromotion(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CmPromotionVO cmPromotionVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cmPromotionVO", cmPromotionVO);
			return "cm/cmPromotion/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cmPromotionVO.setRegId(loginVO.getUserId());
		cmPromotionVO.setUpdId(loginVO.getUserId());

		cmPromotionService.registCmPromotion(cmPromotionVO);
		status.setComplete();
		return "forward:/cm/cmPromotion/list.do";
	}

	/**
	 * 시책 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cm/cmPromotion/form"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmPromotion/detail.do")
	public String updateCmPromotionView(@RequestParam("sel_promoNo") String promoNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CmPromotionVO vo = new CmPromotionVO();
		vo.setPromoNo(promoNo);
		// 변수명은 CoC 에 따라 cmPromotionVO
		model.addAttribute(retrieveCmPromotion(vo, searchVO));
		return "cm/cmPromotion/form";
	}

	/**
	 * 시책을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmPromotionVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("cmPromotionVO") - 조회한 정보
	 * @exception Exception
	 */
	public CmPromotionVO retrieveCmPromotion(CmPromotionVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return cmPromotionService.retrieveCmPromotion(vo);
	}

	/**
	 * 시책을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cm/cmPromotion/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmPromotion/modify.do")
	public String updateCmPromotion(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CmPromotionVO cmPromotionVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cmPromotionVO", cmPromotionVO);
			return "cm/cmPromotion/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cmPromotionVO.setUpdId(loginVO.getUserId());

		cmPromotionService.modifyCmPromotion(cmPromotionVO);
		status.setComplete();
		return "forward:/cm/cmPromotion/list.do";
	}

	/**
	 * 시책을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cm/cmPromotion/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmPromotion/remove.do")
	public String deleteCmPromotion(CmPromotionVO cmPromotionVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CmPromotion : " + cmPromotionVO.getPromoNo());
		cmPromotionService.removeCmPromotion(cmPromotionVO);
		status.setComplete();
		return "forward:/cm/cmPromotion/list.do";
	}

}
