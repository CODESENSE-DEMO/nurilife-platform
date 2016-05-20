package kr.co.nurilife.nbs.cl.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.cl.service.ClClaimService;
import kr.co.nurilife.nbs.cl.service.ClClaimVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;
import kr.co.nurilife.nbs.cmm.service.LoginVO;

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
 * @Class Name : ClClaimController.java
 * @Description : 보험금청구 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.27     이정민         최초생성
 * @ 2018.03.14     최동욱         CSR-2018-0097 신규 상품 대응
 * @ 2020.10.24     정수진         CSR-2020-0657 금감원 지적사항 반영
 * @ 2022.07.24     강민호         CSR-2022-0302 검색조건 기본값 변경
 * @ 2023.05.22     황보람         CSR-2023-0281 금감원 지적사항 반영
 *
 * @author 누리생명 신계약시스템 구축 TF (이정민)
 * @since 2016.05.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class ClClaimController {

	private static final Logger LOGGER = LoggerFactory.getLogger(ClClaimController.class);

	/** ClClaimService */
	@Resource(name = "clClaimService")
	private ClClaimService clClaimService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 보험금청구 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "cl/clClaim/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cl/clClaim/list.do")
	public String retrieveClClaimList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = clClaimService.retrieveClClaimList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = clClaimService.retrieveClClaimListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "cl/clClaim/list";
	}

	/**
	 * 보험금청구 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cl/clClaim/form"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cl/clClaim/form.do", method = RequestMethod.GET)
	public String addClClaimView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("clClaimVO", new ClClaimVO());
		return "cl/clClaim/form";
	}

	/**
	 * 보험금청구을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cl/clClaim/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cl/clClaim/regist.do", method = RequestMethod.POST)
	public String addClClaim(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ClClaimVO clClaimVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("clClaimVO", clClaimVO);
			return "cl/clClaim/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		clClaimVO.setRegId(loginVO.getUserId());
		clClaimVO.setUpdId(loginVO.getUserId());

		clClaimService.registClClaim(clClaimVO);
		status.setComplete();
		return "forward:/cl/clClaim/list.do";
	}

	/**
	 * 보험금청구 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cl/clClaim/form"
	 * @exception Exception
	 */
	@RequestMapping("/cl/clClaim/detail.do")
	public String updateClClaimView(@RequestParam("sel_claimNo") String claimNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		ClClaimVO vo = new ClClaimVO();
		vo.setClaimNo(claimNo);
		// 변수명은 CoC 에 따라 clClaimVO
		model.addAttribute(retrieveClClaim(vo, searchVO));
		return "cl/clClaim/form";
	}

	/**
	 * 보험금청구을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ClClaimVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("clClaimVO") - 조회한 정보
	 * @exception Exception
	 */
	public ClClaimVO retrieveClClaim(ClClaimVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return clClaimService.retrieveClClaim(vo);
	}

	/**
	 * 보험금청구을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cl/clClaim/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/cl/clClaim/modify.do")
	public String updateClClaim(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ClClaimVO clClaimVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("clClaimVO", clClaimVO);
			return "cl/clClaim/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		clClaimVO.setUpdId(loginVO.getUserId());

		clClaimService.modifyClClaim(clClaimVO);
		status.setComplete();
		return "forward:/cl/clClaim/list.do";
	}

	/**
	 * 보험금청구을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cl/clClaim/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/cl/clClaim/remove.do")
	public String deleteClClaim(ClClaimVO clClaimVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete ClClaim : " + clClaimVO.getClaimNo());
		clClaimService.removeClClaim(clClaimVO);
		status.setComplete();
		return "forward:/cl/clClaim/list.do";
	}

}
