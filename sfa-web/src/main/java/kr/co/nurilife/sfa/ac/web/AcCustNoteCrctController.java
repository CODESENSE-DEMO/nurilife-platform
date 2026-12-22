package kr.co.nurilife.sfa.ac.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ac.service.AcCustNoteCrctService;
import kr.co.nurilife.sfa.ac.service.AcCustNoteCrctVO;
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
 * @Class Name : AcCustNoteCrctController.java
 * @Description : 고객메모 정정 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.06     신미경         최초생성
 * @ 2016.01.16     권혁진         CSR-2016-0523 성능 개선(인덱스 힌트 추가)
 * @ 2021.02.07     박지영         CSR-2021-0093 예외처리 보완
 *
 * @author 누리생명 영업지원시스템 개발팀 (신미경)
 * @since 2015.07.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class AcCustNoteCrctController {

	private static final Logger LOGGER = LoggerFactory.getLogger(AcCustNoteCrctController.class);

	/** AcCustNoteCrctService */
	@Resource(name = "acCustNoteCrctService")
	private AcCustNoteCrctService acCustNoteCrctService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 고객메모 정정 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ac/acCustNoteCrct/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ac/acCustNoteCrct/list.do")
	public String retrieveAcCustNoteCrctList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = acCustNoteCrctService.retrieveAcCustNoteCrctList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = acCustNoteCrctService.retrieveAcCustNoteCrctListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ac/acCustNoteCrct/list";
	}

	/**
	 * 고객메모 정정 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ac/acCustNoteCrct/form"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acCustNoteCrct/form.do")
	public String addAcCustNoteCrctView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("acCustNoteCrctVO", new AcCustNoteCrctVO());
		return "ac/acCustNoteCrct/form";
	}

	/**
	 * 고객메모 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acCustNoteCrct/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ac/acCustNoteCrct/regist.do", method = RequestMethod.POST)
	public String addAcCustNoteCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, AcCustNoteCrctVO acCustNoteCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("acCustNoteCrctVO", acCustNoteCrctVO);
			return "ac/acCustNoteCrct/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		acCustNoteCrctVO.setRegId(loginVO.getUserId());
		acCustNoteCrctVO.setUpdId(loginVO.getUserId());

		acCustNoteCrctService.registAcCustNoteCrct(acCustNoteCrctVO);
		status.setComplete();
		return "forward:/ac/acCustNoteCrct/list.do";
	}

	/**
	 * 고객메모 정정 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ac/acCustNoteCrct/form"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acCustNoteCrct/detail.do")
	public String updateAcCustNoteCrctView(@RequestParam("sel_noteNo") String noteNo, @RequestParam("sel_crctSeq") String crctSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		AcCustNoteCrctVO vo = new AcCustNoteCrctVO();
		vo.setNoteNo(noteNo);
		vo.setCrctSeq(crctSeq);
		// 변수명은 CoC 에 따라 acCustNoteCrctVO
		model.addAttribute(retrieveAcCustNoteCrct(vo, searchVO));
		return "ac/acCustNoteCrct/form";
	}

	/**
	 * 고객메모 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcCustNoteCrctVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("acCustNoteCrctVO") - 조회한 정보
	 * @exception Exception
	 */
	public AcCustNoteCrctVO retrieveAcCustNoteCrct(AcCustNoteCrctVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return acCustNoteCrctService.retrieveAcCustNoteCrct(vo);
	}

	/**
	 * 고객메모 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acCustNoteCrct/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acCustNoteCrct/modify.do")
	public String updateAcCustNoteCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, AcCustNoteCrctVO acCustNoteCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("acCustNoteCrctVO", acCustNoteCrctVO);
			return "ac/acCustNoteCrct/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		acCustNoteCrctVO.setUpdId(loginVO.getUserId());

		acCustNoteCrctService.modifyAcCustNoteCrct(acCustNoteCrctVO);
		status.setComplete();
		return "forward:/ac/acCustNoteCrct/list.do";
	}

	/**
	 * 고객메모 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acCustNoteCrct/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acCustNoteCrct/remove.do")
	public String deleteAcCustNoteCrct(AcCustNoteCrctVO acCustNoteCrctVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete AcCustNoteCrct : " + acCustNoteCrctVO.getNoteNo());
		acCustNoteCrctService.removeAcCustNoteCrct(acCustNoteCrctVO);
		status.setComplete();
		return "forward:/ac/acCustNoteCrct/list.do";
	}

}
