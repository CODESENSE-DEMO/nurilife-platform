package kr.co.nurilife.sfa.pf.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.pf.service.PfTargetMonClsService;
import kr.co.nurilife.sfa.pf.service.PfTargetMonClsVO;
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
 * @Class Name : PfTargetMonClsController.java
 * @Description : 영업목표 월마감 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.21     한승우         최초생성
 * @ 2020.09.21     오지은         CSR-2020-0630 운영 오류 수정
 * @ 2021.06.24     장혜린         CSR-2021-0043 개인정보 마스킹 적용
 * @ 2022.01.01     이정민         CSR-2022-0192 화면 항목 변경
 * @ 2023.05.07     윤태식         CSR-2023-0476 컬럼 추가에 따른 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (한승우)
 * @since 2015.07.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PfTargetMonClsController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PfTargetMonClsController.class);

	/** PfTargetMonClsService */
	@Resource(name = "pfTargetMonClsService")
	private PfTargetMonClsService pfTargetMonClsService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 영업목표 월마감 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "pf/pfTargetMonCls/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pf/pfTargetMonCls/list.do")
	public String retrievePfTargetMonClsList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = pfTargetMonClsService.retrievePfTargetMonClsList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = pfTargetMonClsService.retrievePfTargetMonClsListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "pf/pfTargetMonCls/list";
	}

	/**
	 * 영업목표 월마감 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pf/pfTargetMonCls/form"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfTargetMonCls/form.do")
	public String addPfTargetMonClsView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("pfTargetMonClsVO", new PfTargetMonClsVO());
		return "pf/pfTargetMonCls/form";
	}

	/**
	 * 영업목표 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfTargetMonCls/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pf/pfTargetMonCls/regist.do", method = RequestMethod.POST)
	public String addPfTargetMonCls(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PfTargetMonClsVO pfTargetMonClsVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pfTargetMonClsVO", pfTargetMonClsVO);
			return "pf/pfTargetMonCls/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pfTargetMonClsVO.setRegId(loginVO.getUserId());
		pfTargetMonClsVO.setUpdId(loginVO.getUserId());

		pfTargetMonClsService.registPfTargetMonCls(pfTargetMonClsVO);
		status.setComplete();
		return "forward:/pf/pfTargetMonCls/list.do";
	}

	/**
	 * 영업목표 월마감 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pf/pfTargetMonCls/form"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfTargetMonCls/detail.do")
	public String updatePfTargetMonClsView(@RequestParam("sel_closeYm") String closeYm, @RequestParam("sel_closeOrgCd") String closeOrgCd, @RequestParam("sel_targetTypeCd") String targetTypeCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PfTargetMonClsVO vo = new PfTargetMonClsVO();
		vo.setCloseYm(closeYm);
		vo.setCloseOrgCd(closeOrgCd);
		vo.setTargetTypeCd(targetTypeCd);
		// 변수명은 CoC 에 따라 pfTargetMonClsVO
		model.addAttribute(retrievePfTargetMonCls(vo, searchVO));
		return "pf/pfTargetMonCls/form";
	}

	/**
	 * 영업목표 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfTargetMonClsVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("pfTargetMonClsVO") - 조회한 정보
	 * @exception Exception
	 */
	public PfTargetMonClsVO retrievePfTargetMonCls(PfTargetMonClsVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return pfTargetMonClsService.retrievePfTargetMonCls(vo);
	}

	/**
	 * 영업목표 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfTargetMonCls/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfTargetMonCls/modify.do")
	public String updatePfTargetMonCls(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PfTargetMonClsVO pfTargetMonClsVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pfTargetMonClsVO", pfTargetMonClsVO);
			return "pf/pfTargetMonCls/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pfTargetMonClsVO.setUpdId(loginVO.getUserId());

		pfTargetMonClsService.modifyPfTargetMonCls(pfTargetMonClsVO);
		status.setComplete();
		return "forward:/pf/pfTargetMonCls/list.do";
	}

	/**
	 * 영업목표 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfTargetMonCls/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfTargetMonCls/remove.do")
	public String deletePfTargetMonCls(PfTargetMonClsVO pfTargetMonClsVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PfTargetMonCls : " + pfTargetMonClsVO.getCloseYm());
		pfTargetMonClsService.removePfTargetMonCls(pfTargetMonClsVO);
		status.setComplete();
		return "forward:/pf/pfTargetMonCls/list.do";
	}

}
