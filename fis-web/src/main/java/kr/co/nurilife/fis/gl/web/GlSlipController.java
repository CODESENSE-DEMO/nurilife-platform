package kr.co.nurilife.fis.gl.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.gl.service.GlSlipService;
import kr.co.nurilife.fis.gl.service.GlSlipVO;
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
 * @Class Name : GlSlipController.java
 * @Description : 회계전표 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.17     장혜린         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (장혜린)
 * @since 2012.04.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class GlSlipController {

	private static final Logger LOGGER = LoggerFactory.getLogger(GlSlipController.class);

	/** GlSlipService */
	@Resource(name = "glSlipService")
	private GlSlipService glSlipService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 회계전표 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "gl/glSlipList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gl/glSlipList.do")
	public String selectGlSlipList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = glSlipService.selectGlSlipList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = glSlipService.selectGlSlipListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "gl/glSlipList";
	}

	/**
	 * 회계전표 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gl/glSlipRegister"
	 * @exception Exception
	 */
	@RequestMapping("/gl/addGlSlipView.do")
	public String addGlSlipView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("glSlipVO", new GlSlipVO());
		return "gl/glSlipRegister";
	}

	/**
	 * 회계전표을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glSlipList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gl/addGlSlip.do", method = RequestMethod.POST)
	public String addGlSlip(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GlSlipVO glSlipVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("glSlipVO", glSlipVO);
			return "gl/glSlipRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		glSlipVO.setRegId(loginVO.getUserId());
		glSlipVO.setUpdId(loginVO.getUserId());

		glSlipService.insertGlSlip(glSlipVO);
		status.setComplete();
		return "forward:/gl/glSlipList.do";
	}

	/**
	 * 회계전표 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gl/glSlipRegister"
	 * @exception Exception
	 */
	@RequestMapping("/gl/updateGlSlipView.do")
	public String updateGlSlipView(@RequestParam("sel_slipNo") String slipNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		GlSlipVO vo = new GlSlipVO();
		vo.setSlipNo(slipNo);
		// 변수명은 CoC 에 따라 glSlipVO
		model.addAttribute(selectGlSlip(vo, searchVO));
		return "gl/glSlipRegister";
	}

	/**
	 * 회계전표을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlSlipVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("glSlipVO") - 조회한 정보
	 * @exception Exception
	 */
	public GlSlipVO selectGlSlip(GlSlipVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return glSlipService.selectGlSlip(vo);
	}

	/**
	 * 회계전표을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glSlipList.do"
	 * @exception Exception
	 */
	@RequestMapping("/gl/updateGlSlip.do")
	public String updateGlSlip(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GlSlipVO glSlipVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("glSlipVO", glSlipVO);
			return "gl/glSlipRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		glSlipVO.setUpdId(loginVO.getUserId());

		glSlipService.updateGlSlip(glSlipVO);
		status.setComplete();
		return "forward:/gl/glSlipList.do";
	}

	/**
	 * 회계전표을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glSlipList.do"
	 * @exception Exception
	 */
	@RequestMapping("/gl/deleteGlSlip.do")
	public String deleteGlSlip(GlSlipVO glSlipVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete GlSlip : " + glSlipVO.getSlipNo());
		glSlipService.deleteGlSlip(glSlipVO);
		status.setComplete();
		return "forward:/gl/glSlipList.do";
	}

}
