package kr.co.nurilife.sfa.ac.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ac.service.AcCustNoteHistService;
import kr.co.nurilife.sfa.ac.service.AcCustNoteHistVO;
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
 * @Class Name : AcCustNoteHistController.java
 * @Description : 고객메모 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.28     장혜린         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (장혜린)
 * @since 2015.07.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class AcCustNoteHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(AcCustNoteHistController.class);

	/** AcCustNoteHistService */
	@Resource(name = "acCustNoteHistService")
	private AcCustNoteHistService acCustNoteHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 고객메모 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ac/acCustNoteHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ac/acCustNoteHist/list.do")
	public String retrieveAcCustNoteHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = acCustNoteHistService.retrieveAcCustNoteHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = acCustNoteHistService.retrieveAcCustNoteHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ac/acCustNoteHist/list";
	}

	/**
	 * 고객메모 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ac/acCustNoteHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acCustNoteHist/form.do")
	public String addAcCustNoteHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("acCustNoteHistVO", new AcCustNoteHistVO());
		return "ac/acCustNoteHist/form";
	}

	/**
	 * 고객메모 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acCustNoteHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ac/acCustNoteHist/regist.do", method = RequestMethod.POST)
	public String addAcCustNoteHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, AcCustNoteHistVO acCustNoteHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("acCustNoteHistVO", acCustNoteHistVO);
			return "ac/acCustNoteHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		acCustNoteHistVO.setRegId(loginVO.getUserId());
		acCustNoteHistVO.setUpdId(loginVO.getUserId());

		acCustNoteHistService.registAcCustNoteHist(acCustNoteHistVO);
		status.setComplete();
		return "forward:/ac/acCustNoteHist/list.do";
	}

	/**
	 * 고객메모 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ac/acCustNoteHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acCustNoteHist/detail.do")
	public String updateAcCustNoteHistView(@RequestParam("sel_noteNo") String noteNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		AcCustNoteHistVO vo = new AcCustNoteHistVO();
		vo.setNoteNo(noteNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 acCustNoteHistVO
		model.addAttribute(retrieveAcCustNoteHist(vo, searchVO));
		return "ac/acCustNoteHist/form";
	}

	/**
	 * 고객메모 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcCustNoteHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("acCustNoteHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public AcCustNoteHistVO retrieveAcCustNoteHist(AcCustNoteHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return acCustNoteHistService.retrieveAcCustNoteHist(vo);
	}

	/**
	 * 고객메모 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acCustNoteHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acCustNoteHist/modify.do")
	public String updateAcCustNoteHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, AcCustNoteHistVO acCustNoteHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("acCustNoteHistVO", acCustNoteHistVO);
			return "ac/acCustNoteHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		acCustNoteHistVO.setUpdId(loginVO.getUserId());

		acCustNoteHistService.modifyAcCustNoteHist(acCustNoteHistVO);
		status.setComplete();
		return "forward:/ac/acCustNoteHist/list.do";
	}

	/**
	 * 고객메모 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acCustNoteHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acCustNoteHist/remove.do")
	public String deleteAcCustNoteHist(AcCustNoteHistVO acCustNoteHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete AcCustNoteHist : " + acCustNoteHistVO.getNoteNo());
		acCustNoteHistService.removeAcCustNoteHist(acCustNoteHistVO);
		status.setComplete();
		return "forward:/ac/acCustNoteHist/list.do";
	}

}
