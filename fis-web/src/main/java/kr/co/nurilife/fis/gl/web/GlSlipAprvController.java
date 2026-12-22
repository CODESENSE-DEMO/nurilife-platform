package kr.co.nurilife.fis.gl.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.gl.service.GlSlipAprvService;
import kr.co.nurilife.fis.gl.service.GlSlipAprvVO;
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
 * @Class Name : GlSlipAprvController.java
 * @Description : 회계전표 결재 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.10     서준호         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (서준호)
 * @since 2012.04.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class GlSlipAprvController {

	private static final Logger LOGGER = LoggerFactory.getLogger(GlSlipAprvController.class);

	/** GlSlipAprvService */
	@Resource(name = "glSlipAprvService")
	private GlSlipAprvService glSlipAprvService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 회계전표 결재 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "gl/glSlipAprvList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gl/glSlipAprvList.do")
	public String selectGlSlipAprvList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = glSlipAprvService.selectGlSlipAprvList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = glSlipAprvService.selectGlSlipAprvListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "gl/glSlipAprvList";
	}

	/**
	 * 회계전표 결재 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gl/glSlipAprvRegister"
	 * @exception Exception
	 */
	@RequestMapping("/gl/addGlSlipAprvView.do")
	public String addGlSlipAprvView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("glSlipAprvVO", new GlSlipAprvVO());
		return "gl/glSlipAprvRegister";
	}

	/**
	 * 회계전표 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glSlipAprvList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/gl/addGlSlipAprv.do", method = RequestMethod.POST)
	public String addGlSlipAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GlSlipAprvVO glSlipAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("glSlipAprvVO", glSlipAprvVO);
			return "gl/glSlipAprvRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		glSlipAprvVO.setRegId(loginVO.getUserId());
		glSlipAprvVO.setUpdId(loginVO.getUserId());

		glSlipAprvService.insertGlSlipAprv(glSlipAprvVO);
		status.setComplete();
		return "forward:/gl/glSlipAprvList.do";
	}

	/**
	 * 회계전표 결재 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "gl/glSlipAprvRegister"
	 * @exception Exception
	 */
	@RequestMapping("/gl/updateGlSlipAprvView.do")
	public String updateGlSlipAprvView(@RequestParam("sel_slipNo") String slipNo, @RequestParam("sel_aprvSeq") String aprvSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		GlSlipAprvVO vo = new GlSlipAprvVO();
		vo.setSlipNo(slipNo);
		vo.setAprvSeq(aprvSeq);
		// 변수명은 CoC 에 따라 glSlipAprvVO
		model.addAttribute(selectGlSlipAprv(vo, searchVO));
		return "gl/glSlipAprvRegister";
	}

	/**
	 * 회계전표 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlSlipAprvVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("glSlipAprvVO") - 조회한 정보
	 * @exception Exception
	 */
	public GlSlipAprvVO selectGlSlipAprv(GlSlipAprvVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return glSlipAprvService.selectGlSlipAprv(vo);
	}

	/**
	 * 회계전표 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glSlipAprvList.do"
	 * @exception Exception
	 */
	@RequestMapping("/gl/updateGlSlipAprv.do")
	public String updateGlSlipAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, GlSlipAprvVO glSlipAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("glSlipAprvVO", glSlipAprvVO);
			return "gl/glSlipAprvRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		glSlipAprvVO.setUpdId(loginVO.getUserId());

		glSlipAprvService.updateGlSlipAprv(glSlipAprvVO);
		status.setComplete();
		return "forward:/gl/glSlipAprvList.do";
	}

	/**
	 * 회계전표 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/gl/glSlipAprvList.do"
	 * @exception Exception
	 */
	@RequestMapping("/gl/deleteGlSlipAprv.do")
	public String deleteGlSlipAprv(GlSlipAprvVO glSlipAprvVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete GlSlipAprv : " + glSlipAprvVO.getSlipNo());
		glSlipAprvService.deleteGlSlipAprv(glSlipAprvVO);
		status.setComplete();
		return "forward:/gl/glSlipAprvList.do";
	}

}
