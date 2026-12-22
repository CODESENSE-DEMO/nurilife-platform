package kr.co.nurilife.fis.gl.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.gl.service.GlBudgetMonClsService;
import kr.co.nurilife.fis.gl.service.GlBudgetMonClsVO;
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
 * @Class Name : GlBudgetMonClsController.java
 * @Description : 예산 월마감 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.12     권혁진         최초생성
 * @ 2017.02.14     박지영         CSR-2017-0422 상품 개정 반영
 * @ 2024.02.01     이정민         CSR-2024-0853 정렬순서 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (권혁진)
 * @since 2012.04.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class GlBudgetMonClsController {

	private static final Logger LOGGER = LoggerFactory.getLogger(GlBudgetMonClsController.class);

	/** GlBudgetMonClsService */
	@Resource(name = "glBudgetMonClsService")
	private GlBudgetMonClsService glBudgetMonClsService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 예산 월마감 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "gl/glBudgetMonClsList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gl/glBudgetMonClsList.do")
	public String selectGlBudgetMonClsList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = glBudgetMonClsService.selectGlBudgetMonClsList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = glBudgetMonClsService.selectGlBudgetMonClsListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "gl/glBudgetMonClsList";
	}

	/**
	 * 예산 월마감 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gl/glBudgetMonClsRegister"
	 * @exception Exception
	 */
	@RequestMapping("/gl/addGlBudgetMonClsView.do")
	public String addGlBudgetMonClsView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("glBudgetMonClsVO", new GlBudgetMonClsVO());
		return "gl/glBudgetMonClsRegister";
	}

	/**
	 * 예산 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glBudgetMonClsList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gl/addGlBudgetMonCls.do", method = RequestMethod.POST)
	public String addGlBudgetMonCls(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GlBudgetMonClsVO glBudgetMonClsVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("glBudgetMonClsVO", glBudgetMonClsVO);
			return "gl/glBudgetMonClsRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		glBudgetMonClsVO.setRegId(loginVO.getUserId());
		glBudgetMonClsVO.setUpdId(loginVO.getUserId());

		glBudgetMonClsService.insertGlBudgetMonCls(glBudgetMonClsVO);
		status.setComplete();
		return "forward:/gl/glBudgetMonClsList.do";
	}

	/**
	 * 예산 월마감 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gl/glBudgetMonClsRegister"
	 * @exception Exception
	 */
	@RequestMapping("/gl/updateGlBudgetMonClsView.do")
	public String updateGlBudgetMonClsView(@RequestParam("sel_closeYm") String closeYm, @RequestParam("sel_closeOrgCd") String closeOrgCd, @RequestParam("sel_ctrlTypeCd") String ctrlTypeCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		GlBudgetMonClsVO vo = new GlBudgetMonClsVO();
		vo.setCloseYm(closeYm);
		vo.setCloseOrgCd(closeOrgCd);
		vo.setCtrlTypeCd(ctrlTypeCd);
		// 변수명은 CoC 에 따라 glBudgetMonClsVO
		model.addAttribute(selectGlBudgetMonCls(vo, searchVO));
		return "gl/glBudgetMonClsRegister";
	}

	/**
	 * 예산 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlBudgetMonClsVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("glBudgetMonClsVO") - 조회한 정보
	 * @exception Exception
	 */
	public GlBudgetMonClsVO selectGlBudgetMonCls(GlBudgetMonClsVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return glBudgetMonClsService.selectGlBudgetMonCls(vo);
	}

	/**
	 * 예산 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glBudgetMonClsList.do"
	 * @exception Exception
	 */
	@RequestMapping("/gl/updateGlBudgetMonCls.do")
	public String updateGlBudgetMonCls(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GlBudgetMonClsVO glBudgetMonClsVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("glBudgetMonClsVO", glBudgetMonClsVO);
			return "gl/glBudgetMonClsRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		glBudgetMonClsVO.setUpdId(loginVO.getUserId());

		glBudgetMonClsService.updateGlBudgetMonCls(glBudgetMonClsVO);
		status.setComplete();
		return "forward:/gl/glBudgetMonClsList.do";
	}

	/**
	 * 예산 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glBudgetMonClsList.do"
	 * @exception Exception
	 */
	@RequestMapping("/gl/deleteGlBudgetMonCls.do")
	public String deleteGlBudgetMonCls(GlBudgetMonClsVO glBudgetMonClsVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete GlBudgetMonCls : " + glBudgetMonClsVO.getCloseYm());
		glBudgetMonClsService.deleteGlBudgetMonCls(glBudgetMonClsVO);
		status.setComplete();
		return "forward:/gl/glBudgetMonClsList.do";
	}

}
