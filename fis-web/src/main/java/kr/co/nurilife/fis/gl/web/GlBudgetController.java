package kr.co.nurilife.fis.gl.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.gl.service.GlBudgetService;
import kr.co.nurilife.fis.gl.service.GlBudgetVO;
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
 * @Class Name : GlBudgetController.java
 * @Description : 예산 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.03     임재현         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (임재현)
 * @since 2012.04.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class GlBudgetController {

	private static final Logger LOGGER = LoggerFactory.getLogger(GlBudgetController.class);

	/** GlBudgetService */
	@Resource(name = "glBudgetService")
	private GlBudgetService glBudgetService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 예산 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "gl/glBudgetList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gl/glBudgetList.do")
	public String selectGlBudgetList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = glBudgetService.selectGlBudgetList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = glBudgetService.selectGlBudgetListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "gl/glBudgetList";
	}

	/**
	 * 예산 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gl/glBudgetRegister"
	 * @exception Exception
	 */
	@RequestMapping("/gl/addGlBudgetView.do")
	public String addGlBudgetView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("glBudgetVO", new GlBudgetVO());
		return "gl/glBudgetRegister";
	}

	/**
	 * 예산을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glBudgetList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gl/addGlBudget.do", method = RequestMethod.POST)
	public String addGlBudget(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GlBudgetVO glBudgetVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("glBudgetVO", glBudgetVO);
			return "gl/glBudgetRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		glBudgetVO.setRegId(loginVO.getUserId());
		glBudgetVO.setUpdId(loginVO.getUserId());

		glBudgetService.insertGlBudget(glBudgetVO);
		status.setComplete();
		return "forward:/gl/glBudgetList.do";
	}

	/**
	 * 예산 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gl/glBudgetRegister"
	 * @exception Exception
	 */
	@RequestMapping("/gl/updateGlBudgetView.do")
	public String updateGlBudgetView(@RequestParam("sel_budgetNo") String budgetNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		GlBudgetVO vo = new GlBudgetVO();
		vo.setBudgetNo(budgetNo);
		// 변수명은 CoC 에 따라 glBudgetVO
		model.addAttribute(selectGlBudget(vo, searchVO));
		return "gl/glBudgetRegister";
	}

	/**
	 * 예산을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlBudgetVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("glBudgetVO") - 조회한 정보
	 * @exception Exception
	 */
	public GlBudgetVO selectGlBudget(GlBudgetVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return glBudgetService.selectGlBudget(vo);
	}

	/**
	 * 예산을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glBudgetList.do"
	 * @exception Exception
	 */
	@RequestMapping("/gl/updateGlBudget.do")
	public String updateGlBudget(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GlBudgetVO glBudgetVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("glBudgetVO", glBudgetVO);
			return "gl/glBudgetRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		glBudgetVO.setUpdId(loginVO.getUserId());

		glBudgetService.updateGlBudget(glBudgetVO);
		status.setComplete();
		return "forward:/gl/glBudgetList.do";
	}

	/**
	 * 예산을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glBudgetList.do"
	 * @exception Exception
	 */
	@RequestMapping("/gl/deleteGlBudget.do")
	public String deleteGlBudget(GlBudgetVO glBudgetVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete GlBudget : " + glBudgetVO.getBudgetNo());
		glBudgetService.deleteGlBudget(glBudgetVO);
		status.setComplete();
		return "forward:/gl/glBudgetList.do";
	}

}
