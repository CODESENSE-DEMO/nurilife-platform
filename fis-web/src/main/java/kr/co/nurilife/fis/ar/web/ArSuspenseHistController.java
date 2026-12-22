package kr.co.nurilife.fis.ar.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.ar.service.ArSuspenseHistService;
import kr.co.nurilife.fis.ar.service.ArSuspenseHistVO;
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
 * @Class Name : ArSuspenseHistController.java
 * @Description : 가수금 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.17     서준호         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (서준호)
 * @since 2012.04.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class ArSuspenseHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(ArSuspenseHistController.class);

	/** ArSuspenseHistService */
	@Resource(name = "arSuspenseHistService")
	private ArSuspenseHistService arSuspenseHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 가수금 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ar/arSuspenseHistList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ar/arSuspenseHistList.do")
	public String selectArSuspenseHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = arSuspenseHistService.selectArSuspenseHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = arSuspenseHistService.selectArSuspenseHistListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ar/arSuspenseHistList";
	}

	/**
	 * 가수금 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ar/arSuspenseHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ar/addArSuspenseHistView.do")
	public String addArSuspenseHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("arSuspenseHistVO", new ArSuspenseHistVO());
		return "ar/arSuspenseHistRegister";
	}

	/**
	 * 가수금 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ar/arSuspenseHistList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ar/addArSuspenseHist.do", method = RequestMethod.POST)
	public String addArSuspenseHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ArSuspenseHistVO arSuspenseHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("arSuspenseHistVO", arSuspenseHistVO);
			return "ar/arSuspenseHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		arSuspenseHistVO.setRegId(loginVO.getUserId());
		arSuspenseHistVO.setUpdId(loginVO.getUserId());

		arSuspenseHistService.insertArSuspenseHist(arSuspenseHistVO);
		status.setComplete();
		return "forward:/ar/arSuspenseHistList.do";
	}

	/**
	 * 가수금 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ar/arSuspenseHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ar/updateArSuspenseHistView.do")
	public String updateArSuspenseHistView(@RequestParam("sel_suspNo") String suspNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		ArSuspenseHistVO vo = new ArSuspenseHistVO();
		vo.setSuspNo(suspNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 arSuspenseHistVO
		model.addAttribute(selectArSuspenseHist(vo, searchVO));
		return "ar/arSuspenseHistRegister";
	}

	/**
	 * 가수금 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ArSuspenseHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("arSuspenseHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public ArSuspenseHistVO selectArSuspenseHist(ArSuspenseHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return arSuspenseHistService.selectArSuspenseHist(vo);
	}

	/**
	 * 가수금 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ar/arSuspenseHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ar/updateArSuspenseHist.do")
	public String updateArSuspenseHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ArSuspenseHistVO arSuspenseHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("arSuspenseHistVO", arSuspenseHistVO);
			return "ar/arSuspenseHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		arSuspenseHistVO.setUpdId(loginVO.getUserId());

		arSuspenseHistService.updateArSuspenseHist(arSuspenseHistVO);
		status.setComplete();
		return "forward:/ar/arSuspenseHistList.do";
	}

	/**
	 * 가수금 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ar/arSuspenseHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ar/deleteArSuspenseHist.do")
	public String deleteArSuspenseHist(ArSuspenseHistVO arSuspenseHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete ArSuspenseHist : " + arSuspenseHistVO.getSuspNo());
		arSuspenseHistService.deleteArSuspenseHist(arSuspenseHistVO);
		status.setComplete();
		return "forward:/ar/arSuspenseHistList.do";
	}

}
