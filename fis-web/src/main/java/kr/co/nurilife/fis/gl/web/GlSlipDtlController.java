package kr.co.nurilife.fis.gl.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.gl.service.GlSlipDtlService;
import kr.co.nurilife.fis.gl.service.GlSlipDtlVO;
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
 * @Class Name : GlSlipDtlController.java
 * @Description : 회계전표 상세 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.10     이정민         최초생성
 * @ 2015.02.27     임재현         CSR-2015-0658 검색조건 기본값 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (이정민)
 * @since 2012.04.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class GlSlipDtlController {

	private static final Logger LOGGER = LoggerFactory.getLogger(GlSlipDtlController.class);

	/** GlSlipDtlService */
	@Resource(name = "glSlipDtlService")
	private GlSlipDtlService glSlipDtlService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 회계전표 상세 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "gl/glSlipDtlList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gl/glSlipDtlList.do")
	public String selectGlSlipDtlList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = glSlipDtlService.selectGlSlipDtlList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = glSlipDtlService.selectGlSlipDtlListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "gl/glSlipDtlList";
	}

	/**
	 * 회계전표 상세 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gl/glSlipDtlRegister"
	 * @exception Exception
	 */
	@RequestMapping("/gl/addGlSlipDtlView.do")
	public String addGlSlipDtlView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("glSlipDtlVO", new GlSlipDtlVO());
		return "gl/glSlipDtlRegister";
	}

	/**
	 * 회계전표 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glSlipDtlList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gl/addGlSlipDtl.do", method = RequestMethod.POST)
	public String addGlSlipDtl(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GlSlipDtlVO glSlipDtlVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("glSlipDtlVO", glSlipDtlVO);
			return "gl/glSlipDtlRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		glSlipDtlVO.setRegId(loginVO.getUserId());
		glSlipDtlVO.setUpdId(loginVO.getUserId());

		glSlipDtlService.insertGlSlipDtl(glSlipDtlVO);
		status.setComplete();
		return "forward:/gl/glSlipDtlList.do";
	}

	/**
	 * 회계전표 상세 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gl/glSlipDtlRegister"
	 * @exception Exception
	 */
	@RequestMapping("/gl/updateGlSlipDtlView.do")
	public String updateGlSlipDtlView(@RequestParam("sel_slipNo") String slipNo, @RequestParam("sel_dtlSeq") String dtlSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		GlSlipDtlVO vo = new GlSlipDtlVO();
		vo.setSlipNo(slipNo);
		vo.setDtlSeq(dtlSeq);
		// 변수명은 CoC 에 따라 glSlipDtlVO
		model.addAttribute(selectGlSlipDtl(vo, searchVO));
		return "gl/glSlipDtlRegister";
	}

	/**
	 * 회계전표 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlSlipDtlVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("glSlipDtlVO") - 조회한 정보
	 * @exception Exception
	 */
	public GlSlipDtlVO selectGlSlipDtl(GlSlipDtlVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return glSlipDtlService.selectGlSlipDtl(vo);
	}

	/**
	 * 회계전표 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glSlipDtlList.do"
	 * @exception Exception
	 */
	@RequestMapping("/gl/updateGlSlipDtl.do")
	public String updateGlSlipDtl(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GlSlipDtlVO glSlipDtlVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("glSlipDtlVO", glSlipDtlVO);
			return "gl/glSlipDtlRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		glSlipDtlVO.setUpdId(loginVO.getUserId());

		glSlipDtlService.updateGlSlipDtl(glSlipDtlVO);
		status.setComplete();
		return "forward:/gl/glSlipDtlList.do";
	}

	/**
	 * 회계전표 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glSlipDtlList.do"
	 * @exception Exception
	 */
	@RequestMapping("/gl/deleteGlSlipDtl.do")
	public String deleteGlSlipDtl(GlSlipDtlVO glSlipDtlVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete GlSlipDtl : " + glSlipDtlVO.getSlipNo());
		glSlipDtlService.deleteGlSlipDtl(glSlipDtlVO);
		status.setComplete();
		return "forward:/gl/glSlipDtlList.do";
	}

}
