package kr.co.nurilife.nbs.cl.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.cl.service.ClClaimDocService;
import kr.co.nurilife.nbs.cl.service.ClClaimDocVO;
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
 * @Class Name : ClClaimDocController.java
 * @Description : 청구서류 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.20     강민호         최초생성
 * @ 2018.06.08     서준호         CSR-2018-0351 권한 체크 추가
 * @ 2022.03.01     정수진         CSR-2022-0234 권한 체크 추가
 * @ 2023.06.07     오지은         CSR-2023-0617 페이징 오류 수정
 * @ 2024.08.05     박지영         CSR-2024-0734 개인정보 마스킹 적용
 *
 * @author 누리생명 신계약시스템 구축 TF (강민호)
 * @since 2016.05.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class ClClaimDocController {

	private static final Logger LOGGER = LoggerFactory.getLogger(ClClaimDocController.class);

	/** ClClaimDocService */
	@Resource(name = "clClaimDocService")
	private ClClaimDocService clClaimDocService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 청구서류 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "cl/clClaimDoc/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cl/clClaimDoc/list.do")
	public String retrieveClClaimDocList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = clClaimDocService.retrieveClClaimDocList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = clClaimDocService.retrieveClClaimDocListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "cl/clClaimDoc/list";
	}

	/**
	 * 청구서류 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cl/clClaimDoc/form"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cl/clClaimDoc/form.do", method = RequestMethod.GET)
	public String addClClaimDocView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("clClaimDocVO", new ClClaimDocVO());
		return "cl/clClaimDoc/form";
	}

	/**
	 * 청구서류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cl/clClaimDoc/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cl/clClaimDoc/regist.do", method = RequestMethod.POST)
	public String addClClaimDoc(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ClClaimDocVO clClaimDocVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("clClaimDocVO", clClaimDocVO);
			return "cl/clClaimDoc/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		clClaimDocVO.setRegId(loginVO.getUserId());
		clClaimDocVO.setUpdId(loginVO.getUserId());

		clClaimDocService.registClClaimDoc(clClaimDocVO);
		status.setComplete();
		return "forward:/cl/clClaimDoc/list.do";
	}

	/**
	 * 청구서류 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cl/clClaimDoc/form"
	 * @exception Exception
	 */
	@RequestMapping("/cl/clClaimDoc/detail.do")
	public String updateClClaimDocView(@RequestParam("sel_claimNo") String claimNo, @RequestParam("sel_docSeq") String docSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		ClClaimDocVO vo = new ClClaimDocVO();
		vo.setClaimNo(claimNo);
		vo.setDocSeq(docSeq);
		// 변수명은 CoC 에 따라 clClaimDocVO
		model.addAttribute(retrieveClClaimDoc(vo, searchVO));
		return "cl/clClaimDoc/form";
	}

	/**
	 * 청구서류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ClClaimDocVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("clClaimDocVO") - 조회한 정보
	 * @exception Exception
	 */
	public ClClaimDocVO retrieveClClaimDoc(ClClaimDocVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return clClaimDocService.retrieveClClaimDoc(vo);
	}

	/**
	 * 청구서류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cl/clClaimDoc/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/cl/clClaimDoc/modify.do")
	public String updateClClaimDoc(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ClClaimDocVO clClaimDocVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("clClaimDocVO", clClaimDocVO);
			return "cl/clClaimDoc/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		clClaimDocVO.setUpdId(loginVO.getUserId());

		clClaimDocService.modifyClClaimDoc(clClaimDocVO);
		status.setComplete();
		return "forward:/cl/clClaimDoc/list.do";
	}

	/**
	 * 청구서류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cl/clClaimDoc/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/cl/clClaimDoc/remove.do")
	public String deleteClClaimDoc(ClClaimDocVO clClaimDocVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete ClClaimDoc : " + clClaimDocVO.getClaimNo());
		clClaimDocService.removeClClaimDoc(clClaimDocVO);
		status.setComplete();
		return "forward:/cl/clClaimDoc/list.do";
	}

}
