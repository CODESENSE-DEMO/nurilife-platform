package kr.co.nurilife.dws.ft.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.ft.service.FtFactPremiumHistService;
import kr.co.nurilife.dws.ft.service.FtFactPremiumHistVO;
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
 * @Class Name : FtFactPremiumHistController.java
 * @Description : 수입보험료팩트 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.02     강민호         최초생성
 * @ 2020.05.11     이정민         CSR-2020-0490 성능 개선(인덱스 힌트 추가)
 * @ 2022.12.19     오지은         CSR-2022-0473 검색조건 기본값 변경
 * @ 2024.04.25     황보람         CSR-2024-0744 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 정보계시스템 개발팀 (강민호)
 * @since 2017.01.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class FtFactPremiumHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(FtFactPremiumHistController.class);

	/** FtFactPremiumHistService */
	@Resource(name = "ftFactPremiumHistService")
	private FtFactPremiumHistService ftFactPremiumHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 수입보험료팩트 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ft/ftFactPremiumHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ft/ftFactPremiumHist/list.do")
	public String retrieveFtFactPremiumHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ftFactPremiumHistService.retrieveFtFactPremiumHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ftFactPremiumHistService.retrieveFtFactPremiumHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ft/ftFactPremiumHist/list";
	}

	/**
	 * 수입보험료팩트 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ft/ftFactPremiumHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactPremiumHist/form.do")
	public String addFtFactPremiumHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ftFactPremiumHistVO", new FtFactPremiumHistVO());
		return "ft/ftFactPremiumHist/form";
	}

	/**
	 * 수입보험료팩트 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactPremiumHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ft/ftFactPremiumHist/regist.do", method = RequestMethod.POST)
	public String addFtFactPremiumHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FtFactPremiumHistVO ftFactPremiumHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ftFactPremiumHistVO", ftFactPremiumHistVO);
			return "ft/ftFactPremiumHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ftFactPremiumHistVO.setRegId(loginVO.getUserId());
		ftFactPremiumHistVO.setUpdId(loginVO.getUserId());

		ftFactPremiumHistService.registFtFactPremiumHist(ftFactPremiumHistVO);
		status.setComplete();
		return "forward:/ft/ftFactPremiumHist/list.do";
	}

	/**
	 * 수입보험료팩트 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ft/ftFactPremiumHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactPremiumHist/detail.do")
	public String updateFtFactPremiumHistView(@RequestParam("sel_factPremNo") String factPremNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		FtFactPremiumHistVO vo = new FtFactPremiumHistVO();
		vo.setFactPremNo(factPremNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 ftFactPremiumHistVO
		model.addAttribute(retrieveFtFactPremiumHist(vo, searchVO));
		return "ft/ftFactPremiumHist/form";
	}

	/**
	 * 수입보험료팩트 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactPremiumHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ftFactPremiumHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public FtFactPremiumHistVO retrieveFtFactPremiumHist(FtFactPremiumHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ftFactPremiumHistService.retrieveFtFactPremiumHist(vo);
	}

	/**
	 * 수입보험료팩트 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactPremiumHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactPremiumHist/modify.do")
	public String updateFtFactPremiumHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, FtFactPremiumHistVO ftFactPremiumHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ftFactPremiumHistVO", ftFactPremiumHistVO);
			return "ft/ftFactPremiumHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ftFactPremiumHistVO.setUpdId(loginVO.getUserId());

		ftFactPremiumHistService.modifyFtFactPremiumHist(ftFactPremiumHistVO);
		status.setComplete();
		return "forward:/ft/ftFactPremiumHist/list.do";
	}

	/**
	 * 수입보험료팩트 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ft/ftFactPremiumHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ft/ftFactPremiumHist/remove.do")
	public String deleteFtFactPremiumHist(FtFactPremiumHistVO ftFactPremiumHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete FtFactPremiumHist : " + ftFactPremiumHistVO.getFactPremNo());
		ftFactPremiumHistService.removeFtFactPremiumHist(ftFactPremiumHistVO);
		status.setComplete();
		return "forward:/ft/ftFactPremiumHist/list.do";
	}

}
