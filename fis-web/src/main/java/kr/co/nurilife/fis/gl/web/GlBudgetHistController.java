package kr.co.nurilife.fis.gl.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.gl.service.GlBudgetHistService;
import kr.co.nurilife.fis.gl.service.GlBudgetHistVO;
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
 * @Class Name : GlBudgetHistController.java
 * @Description : 예산 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.20     권혁진         최초생성
 * @ 2023.08.05     황보람         CSR-2023-0746 금감원 지적사항 반영
 * @ 2024.06.21     강민호         CSR-2024-0438 권한 체크 추가
 *
 * @author 누리생명 회계·결산시스템 개발팀 (권혁진)
 * @since 2012.04.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class GlBudgetHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(GlBudgetHistController.class);

	/** GlBudgetHistService */
	@Resource(name = "glBudgetHistService")
	private GlBudgetHistService glBudgetHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 예산 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "gl/glBudgetHistList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gl/glBudgetHistList.do")
	public String selectGlBudgetHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = glBudgetHistService.selectGlBudgetHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = glBudgetHistService.selectGlBudgetHistListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "gl/glBudgetHistList";
	}

	/**
	 * 예산 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gl/glBudgetHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/gl/addGlBudgetHistView.do")
	public String addGlBudgetHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("glBudgetHistVO", new GlBudgetHistVO());
		return "gl/glBudgetHistRegister";
	}

	/**
	 * 예산 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glBudgetHistList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gl/addGlBudgetHist.do", method = RequestMethod.POST)
	public String addGlBudgetHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GlBudgetHistVO glBudgetHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("glBudgetHistVO", glBudgetHistVO);
			return "gl/glBudgetHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		glBudgetHistVO.setRegId(loginVO.getUserId());
		glBudgetHistVO.setUpdId(loginVO.getUserId());

		glBudgetHistService.insertGlBudgetHist(glBudgetHistVO);
		status.setComplete();
		return "forward:/gl/glBudgetHistList.do";
	}

	/**
	 * 예산 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gl/glBudgetHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/gl/updateGlBudgetHistView.do")
	public String updateGlBudgetHistView(@RequestParam("sel_budgetNo") String budgetNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		GlBudgetHistVO vo = new GlBudgetHistVO();
		vo.setBudgetNo(budgetNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 glBudgetHistVO
		model.addAttribute(selectGlBudgetHist(vo, searchVO));
		return "gl/glBudgetHistRegister";
	}

	/**
	 * 예산 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlBudgetHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("glBudgetHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public GlBudgetHistVO selectGlBudgetHist(GlBudgetHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return glBudgetHistService.selectGlBudgetHist(vo);
	}

	/**
	 * 예산 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glBudgetHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/gl/updateGlBudgetHist.do")
	public String updateGlBudgetHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GlBudgetHistVO glBudgetHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("glBudgetHistVO", glBudgetHistVO);
			return "gl/glBudgetHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		glBudgetHistVO.setUpdId(loginVO.getUserId());

		glBudgetHistService.updateGlBudgetHist(glBudgetHistVO);
		status.setComplete();
		return "forward:/gl/glBudgetHistList.do";
	}

	/**
	 * 예산 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glBudgetHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/gl/deleteGlBudgetHist.do")
	public String deleteGlBudgetHist(GlBudgetHistVO glBudgetHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete GlBudgetHist : " + glBudgetHistVO.getBudgetNo());
		glBudgetHistService.deleteGlBudgetHist(glBudgetHistVO);
		status.setComplete();
		return "forward:/gl/glBudgetHistList.do";
	}

}
