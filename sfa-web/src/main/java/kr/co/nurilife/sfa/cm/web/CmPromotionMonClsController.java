package kr.co.nurilife.sfa.cm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.cm.service.CmPromotionMonClsService;
import kr.co.nurilife.sfa.cm.service.CmPromotionMonClsVO;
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
 * @Class Name : CmPromotionMonClsController.java
 * @Description : 시책 월마감 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.05     오지은         최초생성
 * @ 2021.09.22     황보람         CSR-2021-0421 신규 상품 대응
 *
 * @author 누리생명 영업지원시스템 개발팀 (오지은)
 * @since 2015.07.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CmPromotionMonClsController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CmPromotionMonClsController.class);

	/** CmPromotionMonClsService */
	@Resource(name = "cmPromotionMonClsService")
	private CmPromotionMonClsService cmPromotionMonClsService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 시책 월마감 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "cm/cmPromotionMonCls/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cm/cmPromotionMonCls/list.do")
	public String retrieveCmPromotionMonClsList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = cmPromotionMonClsService.retrieveCmPromotionMonClsList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = cmPromotionMonClsService.retrieveCmPromotionMonClsListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "cm/cmPromotionMonCls/list";
	}

	/**
	 * 시책 월마감 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cm/cmPromotionMonCls/form"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmPromotionMonCls/form.do")
	public String addCmPromotionMonClsView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("cmPromotionMonClsVO", new CmPromotionMonClsVO());
		return "cm/cmPromotionMonCls/form";
	}

	/**
	 * 시책 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cm/cmPromotionMonCls/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cm/cmPromotionMonCls/regist.do", method = RequestMethod.POST)
	public String addCmPromotionMonCls(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CmPromotionMonClsVO cmPromotionMonClsVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cmPromotionMonClsVO", cmPromotionMonClsVO);
			return "cm/cmPromotionMonCls/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cmPromotionMonClsVO.setRegId(loginVO.getUserId());
		cmPromotionMonClsVO.setUpdId(loginVO.getUserId());

		cmPromotionMonClsService.registCmPromotionMonCls(cmPromotionMonClsVO);
		status.setComplete();
		return "forward:/cm/cmPromotionMonCls/list.do";
	}

	/**
	 * 시책 월마감 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cm/cmPromotionMonCls/form"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmPromotionMonCls/detail.do")
	public String updateCmPromotionMonClsView(@RequestParam("sel_closeYm") String closeYm, @RequestParam("sel_closeOrgCd") String closeOrgCd, @RequestParam("sel_prodCatCd") String prodCatCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CmPromotionMonClsVO vo = new CmPromotionMonClsVO();
		vo.setCloseYm(closeYm);
		vo.setCloseOrgCd(closeOrgCd);
		vo.setProdCatCd(prodCatCd);
		// 변수명은 CoC 에 따라 cmPromotionMonClsVO
		model.addAttribute(retrieveCmPromotionMonCls(vo, searchVO));
		return "cm/cmPromotionMonCls/form";
	}

	/**
	 * 시책 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmPromotionMonClsVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("cmPromotionMonClsVO") - 조회한 정보
	 * @exception Exception
	 */
	public CmPromotionMonClsVO retrieveCmPromotionMonCls(CmPromotionMonClsVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return cmPromotionMonClsService.retrieveCmPromotionMonCls(vo);
	}

	/**
	 * 시책 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cm/cmPromotionMonCls/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmPromotionMonCls/modify.do")
	public String updateCmPromotionMonCls(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CmPromotionMonClsVO cmPromotionMonClsVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cmPromotionMonClsVO", cmPromotionMonClsVO);
			return "cm/cmPromotionMonCls/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cmPromotionMonClsVO.setUpdId(loginVO.getUserId());

		cmPromotionMonClsService.modifyCmPromotionMonCls(cmPromotionMonClsVO);
		status.setComplete();
		return "forward:/cm/cmPromotionMonCls/list.do";
	}

	/**
	 * 시책 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cm/cmPromotionMonCls/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/cm/cmPromotionMonCls/remove.do")
	public String deleteCmPromotionMonCls(CmPromotionMonClsVO cmPromotionMonClsVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CmPromotionMonCls : " + cmPromotionMonClsVO.getCloseYm());
		cmPromotionMonClsService.removeCmPromotionMonCls(cmPromotionMonClsVO);
		status.setComplete();
		return "forward:/cm/cmPromotionMonCls/list.do";
	}

}
