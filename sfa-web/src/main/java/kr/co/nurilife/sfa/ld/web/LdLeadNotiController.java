package kr.co.nurilife.sfa.ld.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ld.service.LdLeadNotiService;
import kr.co.nurilife.sfa.ld.service.LdLeadNotiVO;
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
 * @Class Name : LdLeadNotiController.java
 * @Description : 가망고객 통지 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.19     정수진         최초생성
 * @ 2016.07.07     윤태식         CSR-2016-0320 화면 항목 변경
 * @ 2017.11.23     황보람         CSR-2017-0191 화면 항목 변경
 * @ 2022.12.13     한승우         CSR-2022-0493 불필요 로그 정리
 *
 * @author 누리생명 영업지원시스템 개발팀 (정수진)
 * @since 2015.07.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class LdLeadNotiController {

	private static final Logger LOGGER = LoggerFactory.getLogger(LdLeadNotiController.class);

	/** LdLeadNotiService */
	@Resource(name = "ldLeadNotiService")
	private LdLeadNotiService ldLeadNotiService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 가망고객 통지 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ld/ldLeadNoti/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ld/ldLeadNoti/list.do")
	public String retrieveLdLeadNotiList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ldLeadNotiService.retrieveLdLeadNotiList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ldLeadNotiService.retrieveLdLeadNotiListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ld/ldLeadNoti/list";
	}

	/**
	 * 가망고객 통지 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ld/ldLeadNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldLeadNoti/form.do")
	public String addLdLeadNotiView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ldLeadNotiVO", new LdLeadNotiVO());
		return "ld/ldLeadNoti/form";
	}

	/**
	 * 가망고객 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ld/ldLeadNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ld/ldLeadNoti/regist.do", method = RequestMethod.POST)
	public String addLdLeadNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, LdLeadNotiVO ldLeadNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ldLeadNotiVO", ldLeadNotiVO);
			return "ld/ldLeadNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ldLeadNotiVO.setRegId(loginVO.getUserId());
		ldLeadNotiVO.setUpdId(loginVO.getUserId());

		ldLeadNotiService.registLdLeadNoti(ldLeadNotiVO);
		status.setComplete();
		return "forward:/ld/ldLeadNoti/list.do";
	}

	/**
	 * 가망고객 통지 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ld/ldLeadNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldLeadNoti/detail.do")
	public String updateLdLeadNotiView(@RequestParam("sel_leadNo") String leadNo, @RequestParam("sel_notiSeq") String notiSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		LdLeadNotiVO vo = new LdLeadNotiVO();
		vo.setLeadNo(leadNo);
		vo.setNotiSeq(notiSeq);
		// 변수명은 CoC 에 따라 ldLeadNotiVO
		model.addAttribute(retrieveLdLeadNoti(vo, searchVO));
		return "ld/ldLeadNoti/form";
	}

	/**
	 * 가망고객 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 LdLeadNotiVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ldLeadNotiVO") - 조회한 정보
	 * @exception Exception
	 */
	public LdLeadNotiVO retrieveLdLeadNoti(LdLeadNotiVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ldLeadNotiService.retrieveLdLeadNoti(vo);
	}

	/**
	 * 가망고객 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ld/ldLeadNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldLeadNoti/modify.do")
	public String updateLdLeadNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, LdLeadNotiVO ldLeadNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ldLeadNotiVO", ldLeadNotiVO);
			return "ld/ldLeadNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ldLeadNotiVO.setUpdId(loginVO.getUserId());

		ldLeadNotiService.modifyLdLeadNoti(ldLeadNotiVO);
		status.setComplete();
		return "forward:/ld/ldLeadNoti/list.do";
	}

	/**
	 * 가망고객 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ld/ldLeadNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldLeadNoti/remove.do")
	public String deleteLdLeadNoti(LdLeadNotiVO ldLeadNotiVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete LdLeadNoti : " + ldLeadNotiVO.getLeadNo());
		ldLeadNotiService.removeLdLeadNoti(ldLeadNotiVO);
		status.setComplete();
		return "forward:/ld/ldLeadNoti/list.do";
	}

}
