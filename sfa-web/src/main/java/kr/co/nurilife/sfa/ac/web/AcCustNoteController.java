package kr.co.nurilife.sfa.ac.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ac.service.AcCustNoteService;
import kr.co.nurilife.sfa.ac.service.AcCustNoteVO;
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
 * @Class Name : AcCustNoteController.java
 * @Description : 고객메모 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.16     오지은         최초생성
 * @ 2019.02.02     정수진         CSR-2019-0429 권한 체크 추가
 * @ 2022.07.15     오지은         CSR-2022-0029 권한 체크 추가
 * @ 2022.11.02     강민호         CSR-2022-0191 검색조건 기본값 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (오지은)
 * @since 2015.07.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class AcCustNoteController {

	private static final Logger LOGGER = LoggerFactory.getLogger(AcCustNoteController.class);

	/** AcCustNoteService */
	@Resource(name = "acCustNoteService")
	private AcCustNoteService acCustNoteService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 고객메모 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ac/acCustNote/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ac/acCustNote/list.do")
	public String retrieveAcCustNoteList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = acCustNoteService.retrieveAcCustNoteList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = acCustNoteService.retrieveAcCustNoteListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ac/acCustNote/list";
	}

	/**
	 * 고객메모 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ac/acCustNote/form"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acCustNote/form.do")
	public String addAcCustNoteView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("acCustNoteVO", new AcCustNoteVO());
		return "ac/acCustNote/form";
	}

	/**
	 * 고객메모을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acCustNote/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ac/acCustNote/regist.do", method = RequestMethod.POST)
	public String addAcCustNote(@ModelAttribute("searchVO") CmmDefaultVO searchVO, AcCustNoteVO acCustNoteVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("acCustNoteVO", acCustNoteVO);
			return "ac/acCustNote/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		acCustNoteVO.setRegId(loginVO.getUserId());
		acCustNoteVO.setUpdId(loginVO.getUserId());

		acCustNoteService.registAcCustNote(acCustNoteVO);
		status.setComplete();
		return "forward:/ac/acCustNote/list.do";
	}

	/**
	 * 고객메모 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ac/acCustNote/form"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acCustNote/detail.do")
	public String updateAcCustNoteView(@RequestParam("sel_noteNo") String noteNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		AcCustNoteVO vo = new AcCustNoteVO();
		vo.setNoteNo(noteNo);
		// 변수명은 CoC 에 따라 acCustNoteVO
		model.addAttribute(retrieveAcCustNote(vo, searchVO));
		return "ac/acCustNote/form";
	}

	/**
	 * 고객메모을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcCustNoteVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("acCustNoteVO") - 조회한 정보
	 * @exception Exception
	 */
	public AcCustNoteVO retrieveAcCustNote(AcCustNoteVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return acCustNoteService.retrieveAcCustNote(vo);
	}

	/**
	 * 고객메모을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acCustNote/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acCustNote/modify.do")
	public String updateAcCustNote(@ModelAttribute("searchVO") CmmDefaultVO searchVO, AcCustNoteVO acCustNoteVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("acCustNoteVO", acCustNoteVO);
			return "ac/acCustNote/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		acCustNoteVO.setUpdId(loginVO.getUserId());

		acCustNoteService.modifyAcCustNote(acCustNoteVO);
		status.setComplete();
		return "forward:/ac/acCustNote/list.do";
	}

	/**
	 * 고객메모을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acCustNote/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acCustNote/remove.do")
	public String deleteAcCustNote(AcCustNoteVO acCustNoteVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete AcCustNote : " + acCustNoteVO.getNoteNo());
		acCustNoteService.removeAcCustNote(acCustNoteVO);
		status.setComplete();
		return "forward:/ac/acCustNote/list.do";
	}

}
