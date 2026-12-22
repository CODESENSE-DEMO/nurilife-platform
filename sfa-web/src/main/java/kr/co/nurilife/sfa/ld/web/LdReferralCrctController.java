package kr.co.nurilife.sfa.ld.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ld.service.LdReferralCrctService;
import kr.co.nurilife.sfa.ld.service.LdReferralCrctVO;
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
 * @Class Name : LdReferralCrctController.java
 * @Description : 소개 정정 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.14     강민호         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (강민호)
 * @since 2015.07.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class LdReferralCrctController {

	private static final Logger LOGGER = LoggerFactory.getLogger(LdReferralCrctController.class);

	/** LdReferralCrctService */
	@Resource(name = "ldReferralCrctService")
	private LdReferralCrctService ldReferralCrctService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 소개 정정 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ld/ldReferralCrct/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ld/ldReferralCrct/list.do")
	public String retrieveLdReferralCrctList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ldReferralCrctService.retrieveLdReferralCrctList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ldReferralCrctService.retrieveLdReferralCrctListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ld/ldReferralCrct/list";
	}

	/**
	 * 소개 정정 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ld/ldReferralCrct/form"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldReferralCrct/form.do")
	public String addLdReferralCrctView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ldReferralCrctVO", new LdReferralCrctVO());
		return "ld/ldReferralCrct/form";
	}

	/**
	 * 소개 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ld/ldReferralCrct/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ld/ldReferralCrct/regist.do", method = RequestMethod.POST)
	public String addLdReferralCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, LdReferralCrctVO ldReferralCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ldReferralCrctVO", ldReferralCrctVO);
			return "ld/ldReferralCrct/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ldReferralCrctVO.setRegId(loginVO.getUserId());
		ldReferralCrctVO.setUpdId(loginVO.getUserId());

		ldReferralCrctService.registLdReferralCrct(ldReferralCrctVO);
		status.setComplete();
		return "forward:/ld/ldReferralCrct/list.do";
	}

	/**
	 * 소개 정정 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ld/ldReferralCrct/form"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldReferralCrct/detail.do")
	public String updateLdReferralCrctView(@RequestParam("sel_referNo") String referNo, @RequestParam("sel_crctSeq") String crctSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		LdReferralCrctVO vo = new LdReferralCrctVO();
		vo.setReferNo(referNo);
		vo.setCrctSeq(crctSeq);
		// 변수명은 CoC 에 따라 ldReferralCrctVO
		model.addAttribute(retrieveLdReferralCrct(vo, searchVO));
		return "ld/ldReferralCrct/form";
	}

	/**
	 * 소개 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 LdReferralCrctVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ldReferralCrctVO") - 조회한 정보
	 * @exception Exception
	 */
	public LdReferralCrctVO retrieveLdReferralCrct(LdReferralCrctVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ldReferralCrctService.retrieveLdReferralCrct(vo);
	}

	/**
	 * 소개 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ld/ldReferralCrct/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldReferralCrct/modify.do")
	public String updateLdReferralCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, LdReferralCrctVO ldReferralCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ldReferralCrctVO", ldReferralCrctVO);
			return "ld/ldReferralCrct/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ldReferralCrctVO.setUpdId(loginVO.getUserId());

		ldReferralCrctService.modifyLdReferralCrct(ldReferralCrctVO);
		status.setComplete();
		return "forward:/ld/ldReferralCrct/list.do";
	}

	/**
	 * 소개 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ld/ldReferralCrct/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldReferralCrct/remove.do")
	public String deleteLdReferralCrct(LdReferralCrctVO ldReferralCrctVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete LdReferralCrct : " + ldReferralCrctVO.getReferNo());
		ldReferralCrctService.removeLdReferralCrct(ldReferralCrctVO);
		status.setComplete();
		return "forward:/ld/ldReferralCrct/list.do";
	}

}
