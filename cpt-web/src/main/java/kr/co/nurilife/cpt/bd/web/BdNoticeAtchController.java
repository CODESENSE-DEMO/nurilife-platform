package kr.co.nurilife.cpt.bd.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.cpt.bd.service.BdNoticeAtchService;
import kr.co.nurilife.cpt.bd.service.BdNoticeAtchVO;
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
 * @Class Name : BdNoticeAtchController.java
 * @Description : 공지사항 첨부 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.20     서준호         최초생성
 * @ 2020.11.18     조은비         CSR-2020-0524 개인정보 마스킹 적용
 *
 * @author 누리생명 고객포털 개발팀 (서준호)
 * @since 2018.03.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class BdNoticeAtchController {

	private static final Logger LOGGER = LoggerFactory.getLogger(BdNoticeAtchController.class);

	/** BdNoticeAtchService */
	@Resource(name = "bdNoticeAtchService")
	private BdNoticeAtchService bdNoticeAtchService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 공지사항 첨부 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "bd/bdNoticeAtch/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/bd/bdNoticeAtch/list.do")
	public String retrieveBdNoticeAtchList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = bdNoticeAtchService.retrieveBdNoticeAtchList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = bdNoticeAtchService.retrieveBdNoticeAtchListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "bd/bdNoticeAtch/list";
	}

	/**
	 * 공지사항 첨부 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "bd/bdNoticeAtch/form"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdNoticeAtch/form.do")
	public String addBdNoticeAtchView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("bdNoticeAtchVO", new BdNoticeAtchVO());
		return "bd/bdNoticeAtch/form";
	}

	/**
	 * 공지사항 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/bd/bdNoticeAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/bd/bdNoticeAtch/regist.do", method = RequestMethod.POST)
	public String addBdNoticeAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, BdNoticeAtchVO bdNoticeAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("bdNoticeAtchVO", bdNoticeAtchVO);
			return "bd/bdNoticeAtch/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		bdNoticeAtchVO.setRegId(loginVO.getUserId());
		bdNoticeAtchVO.setUpdId(loginVO.getUserId());

		bdNoticeAtchService.registBdNoticeAtch(bdNoticeAtchVO);
		status.setComplete();
		return "forward:/bd/bdNoticeAtch/list.do";
	}

	/**
	 * 공지사항 첨부 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "bd/bdNoticeAtch/form"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdNoticeAtch/detail.do")
	public String updateBdNoticeAtchView(@RequestParam("sel_noticeNo") String noticeNo, @RequestParam("sel_atchSeq") String atchSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		BdNoticeAtchVO vo = new BdNoticeAtchVO();
		vo.setNoticeNo(noticeNo);
		vo.setAtchSeq(atchSeq);
		// 변수명은 CoC 에 따라 bdNoticeAtchVO
		model.addAttribute(retrieveBdNoticeAtch(vo, searchVO));
		return "bd/bdNoticeAtch/form";
	}

	/**
	 * 공지사항 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 BdNoticeAtchVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("bdNoticeAtchVO") - 조회한 정보
	 * @exception Exception
	 */
	public BdNoticeAtchVO retrieveBdNoticeAtch(BdNoticeAtchVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return bdNoticeAtchService.retrieveBdNoticeAtch(vo);
	}

	/**
	 * 공지사항 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/bd/bdNoticeAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdNoticeAtch/modify.do")
	public String updateBdNoticeAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, BdNoticeAtchVO bdNoticeAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("bdNoticeAtchVO", bdNoticeAtchVO);
			return "bd/bdNoticeAtch/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		bdNoticeAtchVO.setUpdId(loginVO.getUserId());

		bdNoticeAtchService.modifyBdNoticeAtch(bdNoticeAtchVO);
		status.setComplete();
		return "forward:/bd/bdNoticeAtch/list.do";
	}

	/**
	 * 공지사항 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/bd/bdNoticeAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/bd/bdNoticeAtch/remove.do")
	public String deleteBdNoticeAtch(BdNoticeAtchVO bdNoticeAtchVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete BdNoticeAtch : " + bdNoticeAtchVO.getNoticeNo());
		bdNoticeAtchService.removeBdNoticeAtch(bdNoticeAtchVO);
		status.setComplete();
		return "forward:/bd/bdNoticeAtch/list.do";
	}

}
