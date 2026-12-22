package kr.co.nurilife.fis.gl.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.gl.service.GlBudgetCrctService;
import kr.co.nurilife.fis.gl.service.GlBudgetCrctVO;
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
 * @Class Name : GlBudgetCrctController.java
 * @Description : 예산 정정 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.20     한승우         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (한승우)
 * @since 2012.04.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class GlBudgetCrctController {

	private static final Logger LOGGER = LoggerFactory.getLogger(GlBudgetCrctController.class);

	/** GlBudgetCrctService */
	@Resource(name = "glBudgetCrctService")
	private GlBudgetCrctService glBudgetCrctService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 예산 정정 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "gl/glBudgetCrctList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gl/glBudgetCrctList.do")
	public String selectGlBudgetCrctList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = glBudgetCrctService.selectGlBudgetCrctList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = glBudgetCrctService.selectGlBudgetCrctListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "gl/glBudgetCrctList";
	}

	/**
	 * 예산 정정 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gl/glBudgetCrctRegister"
	 * @exception Exception
	 */
	@RequestMapping("/gl/addGlBudgetCrctView.do")
	public String addGlBudgetCrctView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("glBudgetCrctVO", new GlBudgetCrctVO());
		return "gl/glBudgetCrctRegister";
	}

	/**
	 * 예산 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glBudgetCrctList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gl/addGlBudgetCrct.do", method = RequestMethod.POST)
	public String addGlBudgetCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GlBudgetCrctVO glBudgetCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("glBudgetCrctVO", glBudgetCrctVO);
			return "gl/glBudgetCrctRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		glBudgetCrctVO.setRegId(loginVO.getUserId());
		glBudgetCrctVO.setUpdId(loginVO.getUserId());

		glBudgetCrctService.insertGlBudgetCrct(glBudgetCrctVO);
		status.setComplete();
		return "forward:/gl/glBudgetCrctList.do";
	}

	/**
	 * 예산 정정 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gl/glBudgetCrctRegister"
	 * @exception Exception
	 */
	@RequestMapping("/gl/updateGlBudgetCrctView.do")
	public String updateGlBudgetCrctView(@RequestParam("sel_budgetNo") String budgetNo, @RequestParam("sel_crctSeq") String crctSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		GlBudgetCrctVO vo = new GlBudgetCrctVO();
		vo.setBudgetNo(budgetNo);
		vo.setCrctSeq(crctSeq);
		// 변수명은 CoC 에 따라 glBudgetCrctVO
		model.addAttribute(selectGlBudgetCrct(vo, searchVO));
		return "gl/glBudgetCrctRegister";
	}

	/**
	 * 예산 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlBudgetCrctVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("glBudgetCrctVO") - 조회한 정보
	 * @exception Exception
	 */
	public GlBudgetCrctVO selectGlBudgetCrct(GlBudgetCrctVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return glBudgetCrctService.selectGlBudgetCrct(vo);
	}

	/**
	 * 예산 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glBudgetCrctList.do"
	 * @exception Exception
	 */
	@RequestMapping("/gl/updateGlBudgetCrct.do")
	public String updateGlBudgetCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GlBudgetCrctVO glBudgetCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("glBudgetCrctVO", glBudgetCrctVO);
			return "gl/glBudgetCrctRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		glBudgetCrctVO.setUpdId(loginVO.getUserId());

		glBudgetCrctService.updateGlBudgetCrct(glBudgetCrctVO);
		status.setComplete();
		return "forward:/gl/glBudgetCrctList.do";
	}

	/**
	 * 예산 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glBudgetCrctList.do"
	 * @exception Exception
	 */
	@RequestMapping("/gl/deleteGlBudgetCrct.do")
	public String deleteGlBudgetCrct(GlBudgetCrctVO glBudgetCrctVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete GlBudgetCrct : " + glBudgetCrctVO.getBudgetNo());
		glBudgetCrctService.deleteGlBudgetCrct(glBudgetCrctVO);
		status.setComplete();
		return "forward:/gl/glBudgetCrctList.do";
	}

}
