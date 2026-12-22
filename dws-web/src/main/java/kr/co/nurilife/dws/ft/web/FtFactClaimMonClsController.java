package kr.co.nurilife.dws.ft.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.ft.service.FtFactClaimMonClsService;
import kr.co.nurilife.dws.ft.service.FtFactClaimMonClsVO;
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
 * @Class Name : FtFactClaimMonClsController.java
 * @Description : 보험금팩트 월마감 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.21     권혁진         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (권혁진)
 * @since 2017.01.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class FtFactClaimMonClsController {

	private static final Logger LOGGER = LoggerFactory.getLogger(FtFactClaimMonClsController.class);

	/** FtFactClaimMonClsService */
	@Resource(name = "ftFactClaimMonClsService")
	private FtFactClaimMonClsService ftFactClaimMonClsService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 보험금팩트 월마감 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ft/ftFactClaimMonCls/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ft/ftFactClaimMonCls/list.do")
	public String retrieveFtFactClaimMonClsList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ftFactClaimMonClsService.retrieveFtFactClaimMonClsList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ftFactClaimMonClsService.retrieveFtFactClaimMonClsListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ft/ftFactClaimMonCls/list";
	}

	/**
	 * 보험금팩트 월마감 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ft/ftFactClaimMonCls/form"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactClaimMonCls/form.do")
	public String addFtFactClaimMonClsView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ftFactClaimMonClsVO", new FtFactClaimMonClsVO());
		return "ft/ftFactClaimMonCls/form";
	}

	/**
	 * 보험금팩트 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactClaimMonCls/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ft/ftFactClaimMonCls/regist.do", method = RequestMethod.POST)
	public String addFtFactClaimMonCls(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FtFactClaimMonClsVO ftFactClaimMonClsVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ftFactClaimMonClsVO", ftFactClaimMonClsVO);
			return "ft/ftFactClaimMonCls/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ftFactClaimMonClsVO.setRegId(loginVO.getUserId());
		ftFactClaimMonClsVO.setUpdId(loginVO.getUserId());

		ftFactClaimMonClsService.registFtFactClaimMonCls(ftFactClaimMonClsVO);
		status.setComplete();
		return "forward:/ft/ftFactClaimMonCls/list.do";
	}

	/**
	 * 보험금팩트 월마감 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ft/ftFactClaimMonCls/form"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactClaimMonCls/detail.do")
	public String updateFtFactClaimMonClsView(@RequestParam("sel_closeYm") String closeYm, @RequestParam("sel_closeOrgCd") String closeOrgCd, @RequestParam("sel_sumGubunCd") String sumGubunCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		FtFactClaimMonClsVO vo = new FtFactClaimMonClsVO();
		vo.setCloseYm(closeYm);
		vo.setCloseOrgCd(closeOrgCd);
		vo.setSumGubunCd(sumGubunCd);
		// 변수명은 CoC 에 따라 ftFactClaimMonClsVO
		model.addAttribute(retrieveFtFactClaimMonCls(vo, searchVO));
		return "ft/ftFactClaimMonCls/form";
	}

	/**
	 * 보험금팩트 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactClaimMonClsVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ftFactClaimMonClsVO") - 조회한 정보
	 * @exception Exception
	 */
	public FtFactClaimMonClsVO retrieveFtFactClaimMonCls(FtFactClaimMonClsVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ftFactClaimMonClsService.retrieveFtFactClaimMonCls(vo);
	}

	/**
	 * 보험금팩트 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactClaimMonCls/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactClaimMonCls/modify.do")
	public String updateFtFactClaimMonCls(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FtFactClaimMonClsVO ftFactClaimMonClsVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ftFactClaimMonClsVO", ftFactClaimMonClsVO);
			return "ft/ftFactClaimMonCls/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ftFactClaimMonClsVO.setUpdId(loginVO.getUserId());

		ftFactClaimMonClsService.modifyFtFactClaimMonCls(ftFactClaimMonClsVO);
		status.setComplete();
		return "forward:/ft/ftFactClaimMonCls/list.do";
	}

	/**
	 * 보험금팩트 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactClaimMonCls/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactClaimMonCls/remove.do")
	public String deleteFtFactClaimMonCls(FtFactClaimMonClsVO ftFactClaimMonClsVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete FtFactClaimMonCls : " + ftFactClaimMonClsVO.getCloseYm());
		ftFactClaimMonClsService.removeFtFactClaimMonCls(ftFactClaimMonClsVO);
		status.setComplete();
		return "forward:/ft/ftFactClaimMonCls/list.do";
	}

}
