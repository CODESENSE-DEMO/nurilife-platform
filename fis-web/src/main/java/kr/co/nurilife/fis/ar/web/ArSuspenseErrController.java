package kr.co.nurilife.fis.ar.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.ar.service.ArSuspenseErrService;
import kr.co.nurilife.fis.ar.service.ArSuspenseErrVO;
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
 * @Class Name : ArSuspenseErrController.java
 * @Description : 가수금 오류 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.14     강민호         최초생성
 * @ 2014.02.11     윤태식         CSR-2014-0748 불필요 로그 정리
 * @ 2018.03.22     임재현         CSR-2018-0732 개인정보 마스킹 적용
 *
 * @author 누리생명 회계·결산시스템 개발팀 (강민호)
 * @since 2012.04.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class ArSuspenseErrController {

	private static final Logger LOGGER = LoggerFactory.getLogger(ArSuspenseErrController.class);

	/** ArSuspenseErrService */
	@Resource(name = "arSuspenseErrService")
	private ArSuspenseErrService arSuspenseErrService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 가수금 오류 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ar/arSuspenseErrList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ar/arSuspenseErrList.do")
	public String selectArSuspenseErrList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = arSuspenseErrService.selectArSuspenseErrList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = arSuspenseErrService.selectArSuspenseErrListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ar/arSuspenseErrList";
	}

	/**
	 * 가수금 오류 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ar/arSuspenseErrRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ar/addArSuspenseErrView.do")
	public String addArSuspenseErrView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("arSuspenseErrVO", new ArSuspenseErrVO());
		return "ar/arSuspenseErrRegister";
	}

	/**
	 * 가수금 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ar/arSuspenseErrList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ar/addArSuspenseErr.do", method = RequestMethod.POST)
	public String addArSuspenseErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ArSuspenseErrVO arSuspenseErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("arSuspenseErrVO", arSuspenseErrVO);
			return "ar/arSuspenseErrRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		arSuspenseErrVO.setRegId(loginVO.getUserId());
		arSuspenseErrVO.setUpdId(loginVO.getUserId());

		arSuspenseErrService.insertArSuspenseErr(arSuspenseErrVO);
		status.setComplete();
		return "forward:/ar/arSuspenseErrList.do";
	}

	/**
	 * 가수금 오류 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ar/arSuspenseErrRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ar/updateArSuspenseErrView.do")
	public String updateArSuspenseErrView(@RequestParam("sel_suspNo") String suspNo, @RequestParam("sel_errSeq") String errSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		ArSuspenseErrVO vo = new ArSuspenseErrVO();
		vo.setSuspNo(suspNo);
		vo.setErrSeq(errSeq);
		// 변수명은 CoC 에 따라 arSuspenseErrVO
		model.addAttribute(selectArSuspenseErr(vo, searchVO));
		return "ar/arSuspenseErrRegister";
	}

	/**
	 * 가수금 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ArSuspenseErrVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("arSuspenseErrVO") - 조회한 정보
	 * @exception Exception
	 */
	public ArSuspenseErrVO selectArSuspenseErr(ArSuspenseErrVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return arSuspenseErrService.selectArSuspenseErr(vo);
	}

	/**
	 * 가수금 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ar/arSuspenseErrList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ar/updateArSuspenseErr.do")
	public String updateArSuspenseErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ArSuspenseErrVO arSuspenseErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("arSuspenseErrVO", arSuspenseErrVO);
			return "ar/arSuspenseErrRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		arSuspenseErrVO.setUpdId(loginVO.getUserId());

		arSuspenseErrService.updateArSuspenseErr(arSuspenseErrVO);
		status.setComplete();
		return "forward:/ar/arSuspenseErrList.do";
	}

	/**
	 * 가수금 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ar/arSuspenseErrList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ar/deleteArSuspenseErr.do")
	public String deleteArSuspenseErr(ArSuspenseErrVO arSuspenseErrVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete ArSuspenseErr : " + arSuspenseErrVO.getSuspNo());
		arSuspenseErrService.deleteArSuspenseErr(arSuspenseErrVO);
		status.setComplete();
		return "forward:/ar/arSuspenseErrList.do";
	}

}
