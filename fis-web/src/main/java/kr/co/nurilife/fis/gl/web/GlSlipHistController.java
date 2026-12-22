package kr.co.nurilife.fis.gl.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.gl.service.GlSlipHistService;
import kr.co.nurilife.fis.gl.service.GlSlipHistVO;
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
 * @Class Name : GlSlipHistController.java
 * @Description : 회계전표 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.10     김성훈         최초생성
 * @ 2014.09.11     이정민         CSR-2014-0613 개인정보 마스킹 적용
 * @ 2017.07.24     정수진         CSR-2017-0786 정렬순서 변경
 * @ 2020.07.11     오지은         CSR-2020-0073 운영 오류 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (김성훈)
 * @since 2012.04.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class GlSlipHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(GlSlipHistController.class);

	/** GlSlipHistService */
	@Resource(name = "glSlipHistService")
	private GlSlipHistService glSlipHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 회계전표 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "gl/glSlipHistList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gl/glSlipHistList.do")
	public String selectGlSlipHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = glSlipHistService.selectGlSlipHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = glSlipHistService.selectGlSlipHistListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "gl/glSlipHistList";
	}

	/**
	 * 회계전표 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gl/glSlipHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/gl/addGlSlipHistView.do")
	public String addGlSlipHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("glSlipHistVO", new GlSlipHistVO());
		return "gl/glSlipHistRegister";
	}

	/**
	 * 회계전표 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glSlipHistList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gl/addGlSlipHist.do", method = RequestMethod.POST)
	public String addGlSlipHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GlSlipHistVO glSlipHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("glSlipHistVO", glSlipHistVO);
			return "gl/glSlipHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		glSlipHistVO.setRegId(loginVO.getUserId());
		glSlipHistVO.setUpdId(loginVO.getUserId());

		glSlipHistService.insertGlSlipHist(glSlipHistVO);
		status.setComplete();
		return "forward:/gl/glSlipHistList.do";
	}

	/**
	 * 회계전표 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gl/glSlipHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/gl/updateGlSlipHistView.do")
	public String updateGlSlipHistView(@RequestParam("sel_slipNo") String slipNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		GlSlipHistVO vo = new GlSlipHistVO();
		vo.setSlipNo(slipNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 glSlipHistVO
		model.addAttribute(selectGlSlipHist(vo, searchVO));
		return "gl/glSlipHistRegister";
	}

	/**
	 * 회계전표 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlSlipHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("glSlipHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public GlSlipHistVO selectGlSlipHist(GlSlipHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return glSlipHistService.selectGlSlipHist(vo);
	}

	/**
	 * 회계전표 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glSlipHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/gl/updateGlSlipHist.do")
	public String updateGlSlipHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GlSlipHistVO glSlipHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("glSlipHistVO", glSlipHistVO);
			return "gl/glSlipHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		glSlipHistVO.setUpdId(loginVO.getUserId());

		glSlipHistService.updateGlSlipHist(glSlipHistVO);
		status.setComplete();
		return "forward:/gl/glSlipHistList.do";
	}

	/**
	 * 회계전표 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glSlipHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/gl/deleteGlSlipHist.do")
	public String deleteGlSlipHist(GlSlipHistVO glSlipHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete GlSlipHist : " + glSlipHistVO.getSlipNo());
		glSlipHistService.deleteGlSlipHist(glSlipHistVO);
		status.setComplete();
		return "forward:/gl/glSlipHistList.do";
	}

}
