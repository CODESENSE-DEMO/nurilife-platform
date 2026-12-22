package kr.co.nurilife.cpt.bd.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.bd.service.BdNoticeService;
import kr.co.nurilife.cpt.bd.service.BdNoticeVO;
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
 * @Class Name : BdNoticeController.java
 * @Description : 공지사항 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.19     이정민         최초생성
 * @ 2020.02.08     김성훈         CSR-2020-0163 검색조건 기본값 변경
 * @ 2021.09.07     임재현         CSR-2021-0057 화면 항목 변경
 *
 * @author 누리생명 고객포털 개발팀 (이정민)
 * @since 2018.03.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class BdNoticeController {

	private static final Logger LOGGER = LoggerFactory.getLogger(BdNoticeController.class);

	/** BdNoticeService */
	@Resource(name = "bdNoticeService")
	private BdNoticeService bdNoticeService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 공지사항 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "bd/bdNotice/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/bd/bdNotice/list.do")
	public String retrieveBdNoticeList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = bdNoticeService.retrieveBdNoticeList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = bdNoticeService.retrieveBdNoticeListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "bd/bdNotice/list";
	}

	/**
	 * 공지사항 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "bd/bdNotice/form"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdNotice/form.do")
	public String addBdNoticeView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("bdNoticeVO", new BdNoticeVO());
		return "bd/bdNotice/form";
	}

	/**
	 * 공지사항을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/bd/bdNotice/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/bd/bdNotice/regist.do", method = RequestMethod.POST)
	public String addBdNotice(@ModelAttribute("searchVO") CmmDefaultVO searchVO, BdNoticeVO bdNoticeVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("bdNoticeVO", bdNoticeVO);
			return "bd/bdNotice/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		bdNoticeVO.setRegId(loginVO.getUserId());
		bdNoticeVO.setUpdId(loginVO.getUserId());

		bdNoticeService.registBdNotice(bdNoticeVO);
		status.setComplete();
		return "forward:/bd/bdNotice/list.do";
	}

	/**
	 * 공지사항 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "bd/bdNotice/form"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdNotice/detail.do")
	public String updateBdNoticeView(@RequestParam("sel_noticeNo") String noticeNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		BdNoticeVO vo = new BdNoticeVO();
		vo.setNoticeNo(noticeNo);
		// 변수명은 CoC 에 따라 bdNoticeVO
		model.addAttribute(retrieveBdNotice(vo, searchVO));
		return "bd/bdNotice/form";
	}

	/**
	 * 공지사항을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 BdNoticeVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("bdNoticeVO") - 조회한 정보
	 * @exception Exception
	 */
	public BdNoticeVO retrieveBdNotice(BdNoticeVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return bdNoticeService.retrieveBdNotice(vo);
	}

	/**
	 * 공지사항을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/bd/bdNotice/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdNotice/modify.do")
	public String updateBdNotice(@ModelAttribute("searchVO") CmmDefaultVO searchVO, BdNoticeVO bdNoticeVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("bdNoticeVO", bdNoticeVO);
			return "bd/bdNotice/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		bdNoticeVO.setUpdId(loginVO.getUserId());

		bdNoticeService.modifyBdNotice(bdNoticeVO);
		status.setComplete();
		return "forward:/bd/bdNotice/list.do";
	}

	/**
	 * 공지사항을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/bd/bdNotice/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdNotice/remove.do")
	public String deleteBdNotice(BdNoticeVO bdNoticeVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete BdNotice : " + bdNoticeVO.getNoticeNo());
		bdNoticeService.removeBdNotice(bdNoticeVO);
		status.setComplete();
		return "forward:/bd/bdNotice/list.do";
	}

}
