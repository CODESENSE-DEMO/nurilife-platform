package kr.co.nurilife.fis.gl.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.gl.service.GlClosingService;
import kr.co.nurilife.fis.gl.service.GlClosingVO;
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
 * @Class Name : GlClosingController.java
 * @Description : 결산작업 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.14     이정민         최초생성
 * @ 2013.04.03     최동욱         CSR-2013-0076 상품 개정 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (이정민)
 * @since 2012.04.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class GlClosingController {

	private static final Logger LOGGER = LoggerFactory.getLogger(GlClosingController.class);

	/** GlClosingService */
	@Resource(name = "glClosingService")
	private GlClosingService glClosingService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 결산작업 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "gl/glClosingList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gl/glClosingList.do")
	public String selectGlClosingList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = glClosingService.selectGlClosingList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = glClosingService.selectGlClosingListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "gl/glClosingList";
	}

	/**
	 * 결산작업 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gl/glClosingRegister"
	 * @exception Exception
	 */
	@RequestMapping("/gl/addGlClosingView.do")
	public String addGlClosingView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("glClosingVO", new GlClosingVO());
		return "gl/glClosingRegister";
	}

	/**
	 * 결산작업을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glClosingList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gl/addGlClosing.do", method = RequestMethod.POST)
	public String addGlClosing(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GlClosingVO glClosingVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("glClosingVO", glClosingVO);
			return "gl/glClosingRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		glClosingVO.setRegId(loginVO.getUserId());
		glClosingVO.setUpdId(loginVO.getUserId());

		glClosingService.insertGlClosing(glClosingVO);
		status.setComplete();
		return "forward:/gl/glClosingList.do";
	}

	/**
	 * 결산작업 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gl/glClosingRegister"
	 * @exception Exception
	 */
	@RequestMapping("/gl/updateGlClosingView.do")
	public String updateGlClosingView(@RequestParam("sel_closingNo") String closingNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		GlClosingVO vo = new GlClosingVO();
		vo.setClosingNo(closingNo);
		// 변수명은 CoC 에 따라 glClosingVO
		model.addAttribute(selectGlClosing(vo, searchVO));
		return "gl/glClosingRegister";
	}

	/**
	 * 결산작업을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlClosingVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("glClosingVO") - 조회한 정보
	 * @exception Exception
	 */
	public GlClosingVO selectGlClosing(GlClosingVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return glClosingService.selectGlClosing(vo);
	}

	/**
	 * 결산작업을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glClosingList.do"
	 * @exception Exception
	 */
	@RequestMapping("/gl/updateGlClosing.do")
	public String updateGlClosing(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GlClosingVO glClosingVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("glClosingVO", glClosingVO);
			return "gl/glClosingRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		glClosingVO.setUpdId(loginVO.getUserId());

		glClosingService.updateGlClosing(glClosingVO);
		status.setComplete();
		return "forward:/gl/glClosingList.do";
	}

	/**
	 * 결산작업을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glClosingList.do"
	 * @exception Exception
	 */
	@RequestMapping("/gl/deleteGlClosing.do")
	public String deleteGlClosing(GlClosingVO glClosingVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete GlClosing : " + glClosingVO.getClosingNo());
		glClosingService.deleteGlClosing(glClosingVO);
		status.setComplete();
		return "forward:/gl/glClosingList.do";
	}

}
