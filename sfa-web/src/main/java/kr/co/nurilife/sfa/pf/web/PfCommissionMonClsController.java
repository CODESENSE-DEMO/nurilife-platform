package kr.co.nurilife.sfa.pf.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.pf.service.PfCommissionMonClsService;
import kr.co.nurilife.sfa.pf.service.PfCommissionMonClsVO;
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
 * @Class Name : PfCommissionMonClsController.java
 * @Description : 모집수수료 월마감 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.18     이정민         최초생성
 * @ 2016.07.12     박지영         CSR-2016-0084 정렬순서 변경
 * @ 2018.10.07     윤태식         CSR-2018-0683 불필요 로그 정리
 *
 * @author 누리생명 영업지원시스템 개발팀 (이정민)
 * @since 2015.07.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PfCommissionMonClsController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PfCommissionMonClsController.class);

	/** PfCommissionMonClsService */
	@Resource(name = "pfCommissionMonClsService")
	private PfCommissionMonClsService pfCommissionMonClsService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 모집수수료 월마감 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "pf/pfCommissionMonCls/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pf/pfCommissionMonCls/list.do")
	public String retrievePfCommissionMonClsList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = pfCommissionMonClsService.retrievePfCommissionMonClsList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = pfCommissionMonClsService.retrievePfCommissionMonClsListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "pf/pfCommissionMonCls/list";
	}

	/**
	 * 모집수수료 월마감 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pf/pfCommissionMonCls/form"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfCommissionMonCls/form.do")
	public String addPfCommissionMonClsView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("pfCommissionMonClsVO", new PfCommissionMonClsVO());
		return "pf/pfCommissionMonCls/form";
	}

	/**
	 * 모집수수료 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfCommissionMonCls/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pf/pfCommissionMonCls/regist.do", method = RequestMethod.POST)
	public String addPfCommissionMonCls(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PfCommissionMonClsVO pfCommissionMonClsVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pfCommissionMonClsVO", pfCommissionMonClsVO);
			return "pf/pfCommissionMonCls/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pfCommissionMonClsVO.setRegId(loginVO.getUserId());
		pfCommissionMonClsVO.setUpdId(loginVO.getUserId());

		pfCommissionMonClsService.registPfCommissionMonCls(pfCommissionMonClsVO);
		status.setComplete();
		return "forward:/pf/pfCommissionMonCls/list.do";
	}

	/**
	 * 모집수수료 월마감 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pf/pfCommissionMonCls/form"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfCommissionMonCls/detail.do")
	public String updatePfCommissionMonClsView(@RequestParam("sel_closeYm") String closeYm, @RequestParam("sel_closeOrgCd") String closeOrgCd, @RequestParam("sel_commTypeCd") String commTypeCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PfCommissionMonClsVO vo = new PfCommissionMonClsVO();
		vo.setCloseYm(closeYm);
		vo.setCloseOrgCd(closeOrgCd);
		vo.setCommTypeCd(commTypeCd);
		// 변수명은 CoC 에 따라 pfCommissionMonClsVO
		model.addAttribute(retrievePfCommissionMonCls(vo, searchVO));
		return "pf/pfCommissionMonCls/form";
	}

	/**
	 * 모집수수료 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfCommissionMonClsVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("pfCommissionMonClsVO") - 조회한 정보
	 * @exception Exception
	 */
	public PfCommissionMonClsVO retrievePfCommissionMonCls(PfCommissionMonClsVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return pfCommissionMonClsService.retrievePfCommissionMonCls(vo);
	}

	/**
	 * 모집수수료 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfCommissionMonCls/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfCommissionMonCls/modify.do")
	public String updatePfCommissionMonCls(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PfCommissionMonClsVO pfCommissionMonClsVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pfCommissionMonClsVO", pfCommissionMonClsVO);
			return "pf/pfCommissionMonCls/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pfCommissionMonClsVO.setUpdId(loginVO.getUserId());

		pfCommissionMonClsService.modifyPfCommissionMonCls(pfCommissionMonClsVO);
		status.setComplete();
		return "forward:/pf/pfCommissionMonCls/list.do";
	}

	/**
	 * 모집수수료 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfCommissionMonCls/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfCommissionMonCls/remove.do")
	public String deletePfCommissionMonCls(PfCommissionMonClsVO pfCommissionMonClsVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PfCommissionMonCls : " + pfCommissionMonClsVO.getCloseYm());
		pfCommissionMonClsService.removePfCommissionMonCls(pfCommissionMonClsVO);
		status.setComplete();
		return "forward:/pf/pfCommissionMonCls/list.do";
	}

}
