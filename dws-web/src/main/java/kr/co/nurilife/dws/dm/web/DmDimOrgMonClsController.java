package kr.co.nurilife.dws.dm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.dm.service.DmDimOrgMonClsService;
import kr.co.nurilife.dws.dm.service.DmDimOrgMonClsVO;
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
 * @Class Name : DmDimOrgMonClsController.java
 * @Description : 조직차원 월마감 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.21     임재현         최초생성
 * @ 2020.11.14     이정민         CSR-2020-0071 개인정보 마스킹 적용
 *
 * @author 누리생명 정보계시스템 개발팀 (임재현)
 * @since 2017.01.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class DmDimOrgMonClsController {

	private static final Logger LOGGER = LoggerFactory.getLogger(DmDimOrgMonClsController.class);

	/** DmDimOrgMonClsService */
	@Resource(name = "dmDimOrgMonClsService")
	private DmDimOrgMonClsService dmDimOrgMonClsService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 조직차원 월마감 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "dm/dmDimOrgMonCls/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/dm/dmDimOrgMonCls/list.do")
	public String retrieveDmDimOrgMonClsList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = dmDimOrgMonClsService.retrieveDmDimOrgMonClsList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = dmDimOrgMonClsService.retrieveDmDimOrgMonClsListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "dm/dmDimOrgMonCls/list";
	}

	/**
	 * 조직차원 월마감 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "dm/dmDimOrgMonCls/form"
	 * @exception Exception
	 */
	@RequestMapping("/dm/dmDimOrgMonCls/form.do")
	public String addDmDimOrgMonClsView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("dmDimOrgMonClsVO", new DmDimOrgMonClsVO());
		return "dm/dmDimOrgMonCls/form";
	}

	/**
	 * 조직차원 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dm/dmDimOrgMonCls/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/dm/dmDimOrgMonCls/regist.do", method = RequestMethod.POST)
	public String addDmDimOrgMonCls(@ModelAttribute("searchVO") CmmDefaultVO searchVO, DmDimOrgMonClsVO dmDimOrgMonClsVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("dmDimOrgMonClsVO", dmDimOrgMonClsVO);
			return "dm/dmDimOrgMonCls/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		dmDimOrgMonClsVO.setRegId(loginVO.getUserId());
		dmDimOrgMonClsVO.setUpdId(loginVO.getUserId());

		dmDimOrgMonClsService.registDmDimOrgMonCls(dmDimOrgMonClsVO);
		status.setComplete();
		return "forward:/dm/dmDimOrgMonCls/list.do";
	}

	/**
	 * 조직차원 월마감 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "dm/dmDimOrgMonCls/form"
	 * @exception Exception
	 */
	@RequestMapping("/dm/dmDimOrgMonCls/detail.do")
	public String updateDmDimOrgMonClsView(@RequestParam("sel_closeYm") String closeYm, @RequestParam("sel_closeOrgCd") String closeOrgCd, @RequestParam("sel_orgTypeCd") String orgTypeCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		DmDimOrgMonClsVO vo = new DmDimOrgMonClsVO();
		vo.setCloseYm(closeYm);
		vo.setCloseOrgCd(closeOrgCd);
		vo.setOrgTypeCd(orgTypeCd);
		// 변수명은 CoC 에 따라 dmDimOrgMonClsVO
		model.addAttribute(retrieveDmDimOrgMonCls(vo, searchVO));
		return "dm/dmDimOrgMonCls/form";
	}

	/**
	 * 조직차원 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DmDimOrgMonClsVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("dmDimOrgMonClsVO") - 조회한 정보
	 * @exception Exception
	 */
	public DmDimOrgMonClsVO retrieveDmDimOrgMonCls(DmDimOrgMonClsVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return dmDimOrgMonClsService.retrieveDmDimOrgMonCls(vo);
	}

	/**
	 * 조직차원 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dm/dmDimOrgMonCls/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/dm/dmDimOrgMonCls/modify.do")
	public String updateDmDimOrgMonCls(@ModelAttribute("searchVO") CmmDefaultVO searchVO, DmDimOrgMonClsVO dmDimOrgMonClsVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("dmDimOrgMonClsVO", dmDimOrgMonClsVO);
			return "dm/dmDimOrgMonCls/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		dmDimOrgMonClsVO.setUpdId(loginVO.getUserId());

		dmDimOrgMonClsService.modifyDmDimOrgMonCls(dmDimOrgMonClsVO);
		status.setComplete();
		return "forward:/dm/dmDimOrgMonCls/list.do";
	}

	/**
	 * 조직차원 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/dm/dmDimOrgMonCls/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/dm/dmDimOrgMonCls/remove.do")
	public String deleteDmDimOrgMonCls(DmDimOrgMonClsVO dmDimOrgMonClsVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete DmDimOrgMonCls : " + dmDimOrgMonClsVO.getCloseYm());
		dmDimOrgMonClsService.removeDmDimOrgMonCls(dmDimOrgMonClsVO);
		status.setComplete();
		return "forward:/dm/dmDimOrgMonCls/list.do";
	}

}
