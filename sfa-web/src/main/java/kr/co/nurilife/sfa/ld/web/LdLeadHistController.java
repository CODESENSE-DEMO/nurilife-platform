package kr.co.nurilife.sfa.ld.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ld.service.LdLeadHistService;
import kr.co.nurilife.sfa.ld.service.LdLeadHistVO;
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
 * @Class Name : LdLeadHistController.java
 * @Description : 가망고객 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.11     임재현         최초생성
 * @ 2020.03.04     이정민         CSR-2020-0561 정렬순서 변경
 * @ 2023.08.27     장혜린         CSR-2023-0215 불필요 로그 정리
 *
 * @author 누리생명 영업지원시스템 개발팀 (임재현)
 * @since 2015.07.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class LdLeadHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(LdLeadHistController.class);

	/** LdLeadHistService */
	@Resource(name = "ldLeadHistService")
	private LdLeadHistService ldLeadHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 가망고객 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ld/ldLeadHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ld/ldLeadHist/list.do")
	public String retrieveLdLeadHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ldLeadHistService.retrieveLdLeadHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ldLeadHistService.retrieveLdLeadHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ld/ldLeadHist/list";
	}

	/**
	 * 가망고객 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ld/ldLeadHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldLeadHist/form.do")
	public String addLdLeadHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ldLeadHistVO", new LdLeadHistVO());
		return "ld/ldLeadHist/form";
	}

	/**
	 * 가망고객 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ld/ldLeadHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ld/ldLeadHist/regist.do", method = RequestMethod.POST)
	public String addLdLeadHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, LdLeadHistVO ldLeadHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ldLeadHistVO", ldLeadHistVO);
			return "ld/ldLeadHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ldLeadHistVO.setRegId(loginVO.getUserId());
		ldLeadHistVO.setUpdId(loginVO.getUserId());

		ldLeadHistService.registLdLeadHist(ldLeadHistVO);
		status.setComplete();
		return "forward:/ld/ldLeadHist/list.do";
	}

	/**
	 * 가망고객 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ld/ldLeadHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldLeadHist/detail.do")
	public String updateLdLeadHistView(@RequestParam("sel_leadNo") String leadNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		LdLeadHistVO vo = new LdLeadHistVO();
		vo.setLeadNo(leadNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 ldLeadHistVO
		model.addAttribute(retrieveLdLeadHist(vo, searchVO));
		return "ld/ldLeadHist/form";
	}

	/**
	 * 가망고객 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 LdLeadHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ldLeadHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public LdLeadHistVO retrieveLdLeadHist(LdLeadHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ldLeadHistService.retrieveLdLeadHist(vo);
	}

	/**
	 * 가망고객 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ld/ldLeadHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldLeadHist/modify.do")
	public String updateLdLeadHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, LdLeadHistVO ldLeadHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ldLeadHistVO", ldLeadHistVO);
			return "ld/ldLeadHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ldLeadHistVO.setUpdId(loginVO.getUserId());

		ldLeadHistService.modifyLdLeadHist(ldLeadHistVO);
		status.setComplete();
		return "forward:/ld/ldLeadHist/list.do";
	}

	/**
	 * 가망고객 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ld/ldLeadHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldLeadHist/remove.do")
	public String deleteLdLeadHist(LdLeadHistVO ldLeadHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete LdLeadHist : " + ldLeadHistVO.getLeadNo());
		ldLeadHistService.removeLdLeadHist(ldLeadHistVO);
		status.setComplete();
		return "forward:/ld/ldLeadHist/list.do";
	}

}
