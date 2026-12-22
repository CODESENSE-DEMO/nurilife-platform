package kr.co.nurilife.sfa.ac.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ac.service.AcCustNoteNotiService;
import kr.co.nurilife.sfa.ac.service.AcCustNoteNotiVO;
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
 * @Class Name : AcCustNoteNotiController.java
 * @Description : 고객메모 통지 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.12     강민호         최초생성
 * @ 2017.03.17     황보람         CSR-2017-0672 성능 개선(인덱스 힌트 추가)
 * @ 2017.11.24     박지영         CSR-2017-0735 컬럼 추가에 따른 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (강민호)
 * @since 2015.07.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class AcCustNoteNotiController {

	private static final Logger LOGGER = LoggerFactory.getLogger(AcCustNoteNotiController.class);

	/** AcCustNoteNotiService */
	@Resource(name = "acCustNoteNotiService")
	private AcCustNoteNotiService acCustNoteNotiService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 고객메모 통지 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ac/acCustNoteNoti/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ac/acCustNoteNoti/list.do")
	public String retrieveAcCustNoteNotiList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = acCustNoteNotiService.retrieveAcCustNoteNotiList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = acCustNoteNotiService.retrieveAcCustNoteNotiListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ac/acCustNoteNoti/list";
	}

	/**
	 * 고객메모 통지 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ac/acCustNoteNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acCustNoteNoti/form.do")
	public String addAcCustNoteNotiView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("acCustNoteNotiVO", new AcCustNoteNotiVO());
		return "ac/acCustNoteNoti/form";
	}

	/**
	 * 고객메모 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acCustNoteNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ac/acCustNoteNoti/regist.do", method = RequestMethod.POST)
	public String addAcCustNoteNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, AcCustNoteNotiVO acCustNoteNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("acCustNoteNotiVO", acCustNoteNotiVO);
			return "ac/acCustNoteNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		acCustNoteNotiVO.setRegId(loginVO.getUserId());
		acCustNoteNotiVO.setUpdId(loginVO.getUserId());

		acCustNoteNotiService.registAcCustNoteNoti(acCustNoteNotiVO);
		status.setComplete();
		return "forward:/ac/acCustNoteNoti/list.do";
	}

	/**
	 * 고객메모 통지 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ac/acCustNoteNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acCustNoteNoti/detail.do")
	public String updateAcCustNoteNotiView(@RequestParam("sel_noteNo") String noteNo, @RequestParam("sel_notiSeq") String notiSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		AcCustNoteNotiVO vo = new AcCustNoteNotiVO();
		vo.setNoteNo(noteNo);
		vo.setNotiSeq(notiSeq);
		// 변수명은 CoC 에 따라 acCustNoteNotiVO
		model.addAttribute(retrieveAcCustNoteNoti(vo, searchVO));
		return "ac/acCustNoteNoti/form";
	}

	/**
	 * 고객메모 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcCustNoteNotiVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("acCustNoteNotiVO") - 조회한 정보
	 * @exception Exception
	 */
	public AcCustNoteNotiVO retrieveAcCustNoteNoti(AcCustNoteNotiVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return acCustNoteNotiService.retrieveAcCustNoteNoti(vo);
	}

	/**
	 * 고객메모 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acCustNoteNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acCustNoteNoti/modify.do")
	public String updateAcCustNoteNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, AcCustNoteNotiVO acCustNoteNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("acCustNoteNotiVO", acCustNoteNotiVO);
			return "ac/acCustNoteNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		acCustNoteNotiVO.setUpdId(loginVO.getUserId());

		acCustNoteNotiService.modifyAcCustNoteNoti(acCustNoteNotiVO);
		status.setComplete();
		return "forward:/ac/acCustNoteNoti/list.do";
	}

	/**
	 * 고객메모 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ac/acCustNoteNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ac/acCustNoteNoti/remove.do")
	public String deleteAcCustNoteNoti(AcCustNoteNotiVO acCustNoteNotiVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete AcCustNoteNoti : " + acCustNoteNotiVO.getNoteNo());
		acCustNoteNotiService.removeAcCustNoteNoti(acCustNoteNotiVO);
		status.setComplete();
		return "forward:/ac/acCustNoteNoti/list.do";
	}

}
