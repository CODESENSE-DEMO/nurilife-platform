package kr.co.nurilife.sfa.ac.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ac.service.AcCustNoteAtchService;
import kr.co.nurilife.sfa.ac.service.AcCustNoteAtchVO;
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
 * @Class Name : AcCustNoteAtchController.java
 * @Description : 고객메모 첨부 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.08     이정민         최초생성
 * @ 2018.01.12     강민호         CSR-2018-0174 예외처리 보완
 * @ 2021.03.01     윤태식         CSR-2021-0622 화면 항목 변경
 * @ 2021.03.26     권혁진         CSR-2021-0138 정렬순서 변경
 * @ 2024.09.11     윤태식         CSR-2024-0717 예외처리 보완
 *
 * @author 누리생명 영업지원시스템 개발팀 (이정민)
 * @since 2015.07.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class AcCustNoteAtchController {

	private static final Logger LOGGER = LoggerFactory.getLogger(AcCustNoteAtchController.class);

	/** AcCustNoteAtchService */
	@Resource(name = "acCustNoteAtchService")
	private AcCustNoteAtchService acCustNoteAtchService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 고객메모 첨부 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ac/acCustNoteAtch/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ac/acCustNoteAtch/list.do")
	public String retrieveAcCustNoteAtchList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = acCustNoteAtchService.retrieveAcCustNoteAtchList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = acCustNoteAtchService.retrieveAcCustNoteAtchListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ac/acCustNoteAtch/list";
	}

	/**
	 * 고객메모 첨부 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ac/acCustNoteAtch/form"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acCustNoteAtch/form.do")
	public String addAcCustNoteAtchView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("acCustNoteAtchVO", new AcCustNoteAtchVO());
		return "ac/acCustNoteAtch/form";
	}

	/**
	 * 고객메모 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acCustNoteAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ac/acCustNoteAtch/regist.do", method = RequestMethod.POST)
	public String addAcCustNoteAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, AcCustNoteAtchVO acCustNoteAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("acCustNoteAtchVO", acCustNoteAtchVO);
			return "ac/acCustNoteAtch/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		acCustNoteAtchVO.setRegId(loginVO.getUserId());
		acCustNoteAtchVO.setUpdId(loginVO.getUserId());

		acCustNoteAtchService.registAcCustNoteAtch(acCustNoteAtchVO);
		status.setComplete();
		return "forward:/ac/acCustNoteAtch/list.do";
	}

	/**
	 * 고객메모 첨부 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ac/acCustNoteAtch/form"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acCustNoteAtch/detail.do")
	public String updateAcCustNoteAtchView(@RequestParam("sel_noteNo") String noteNo, @RequestParam("sel_atchSeq") String atchSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		AcCustNoteAtchVO vo = new AcCustNoteAtchVO();
		vo.setNoteNo(noteNo);
		vo.setAtchSeq(atchSeq);
		// 변수명은 CoC 에 따라 acCustNoteAtchVO
		model.addAttribute(retrieveAcCustNoteAtch(vo, searchVO));
		return "ac/acCustNoteAtch/form";
	}

	/**
	 * 고객메모 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcCustNoteAtchVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("acCustNoteAtchVO") - 조회한 정보
	 * @exception Exception
	 */
	public AcCustNoteAtchVO retrieveAcCustNoteAtch(AcCustNoteAtchVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return acCustNoteAtchService.retrieveAcCustNoteAtch(vo);
	}

	/**
	 * 고객메모 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acCustNoteAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acCustNoteAtch/modify.do")
	public String updateAcCustNoteAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, AcCustNoteAtchVO acCustNoteAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("acCustNoteAtchVO", acCustNoteAtchVO);
			return "ac/acCustNoteAtch/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		acCustNoteAtchVO.setUpdId(loginVO.getUserId());

		acCustNoteAtchService.modifyAcCustNoteAtch(acCustNoteAtchVO);
		status.setComplete();
		return "forward:/ac/acCustNoteAtch/list.do";
	}

	/**
	 * 고객메모 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acCustNoteAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acCustNoteAtch/remove.do")
	public String deleteAcCustNoteAtch(AcCustNoteAtchVO acCustNoteAtchVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete AcCustNoteAtch : " + acCustNoteAtchVO.getNoteNo());
		acCustNoteAtchService.removeAcCustNoteAtch(acCustNoteAtchVO);
		status.setComplete();
		return "forward:/ac/acCustNoteAtch/list.do";
	}

}
