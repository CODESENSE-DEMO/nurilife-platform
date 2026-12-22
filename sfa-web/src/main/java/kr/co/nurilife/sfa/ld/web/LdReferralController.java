package kr.co.nurilife.sfa.ld.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ld.service.LdReferralService;
import kr.co.nurilife.sfa.ld.service.LdReferralVO;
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
 * @Class Name : LdReferralController.java
 * @Description : 소개 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.02     박지영         최초생성
 * @ 2020.06.13     오지은         CSR-2020-0295 조회조건 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (박지영)
 * @since 2015.07.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class LdReferralController {

	private static final Logger LOGGER = LoggerFactory.getLogger(LdReferralController.class);

	/** LdReferralService */
	@Resource(name = "ldReferralService")
	private LdReferralService ldReferralService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 소개 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ld/ldReferral/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ld/ldReferral/list.do")
	public String retrieveLdReferralList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ldReferralService.retrieveLdReferralList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ldReferralService.retrieveLdReferralListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ld/ldReferral/list";
	}

	/**
	 * 소개 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ld/ldReferral/form"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldReferral/form.do")
	public String addLdReferralView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ldReferralVO", new LdReferralVO());
		return "ld/ldReferral/form";
	}

	/**
	 * 소개을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ld/ldReferral/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ld/ldReferral/regist.do", method = RequestMethod.POST)
	public String addLdReferral(@ModelAttribute("searchVO") CmmDefaultVO searchVO, LdReferralVO ldReferralVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ldReferralVO", ldReferralVO);
			return "ld/ldReferral/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ldReferralVO.setRegId(loginVO.getUserId());
		ldReferralVO.setUpdId(loginVO.getUserId());

		ldReferralService.registLdReferral(ldReferralVO);
		status.setComplete();
		return "forward:/ld/ldReferral/list.do";
	}

	/**
	 * 소개 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ld/ldReferral/form"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldReferral/detail.do")
	public String updateLdReferralView(@RequestParam("sel_referNo") String referNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		LdReferralVO vo = new LdReferralVO();
		vo.setReferNo(referNo);
		// 변수명은 CoC 에 따라 ldReferralVO
		model.addAttribute(retrieveLdReferral(vo, searchVO));
		return "ld/ldReferral/form";
	}

	/**
	 * 소개을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 LdReferralVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ldReferralVO") - 조회한 정보
	 * @exception Exception
	 */
	public LdReferralVO retrieveLdReferral(LdReferralVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ldReferralService.retrieveLdReferral(vo);
	}

	/**
	 * 소개을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ld/ldReferral/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldReferral/modify.do")
	public String updateLdReferral(@ModelAttribute("searchVO") CmmDefaultVO searchVO, LdReferralVO ldReferralVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ldReferralVO", ldReferralVO);
			return "ld/ldReferral/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ldReferralVO.setUpdId(loginVO.getUserId());

		ldReferralService.modifyLdReferral(ldReferralVO);
		status.setComplete();
		return "forward:/ld/ldReferral/list.do";
	}

	/**
	 * 소개을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ld/ldReferral/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldReferral/remove.do")
	public String deleteLdReferral(LdReferralVO ldReferralVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete LdReferral : " + ldReferralVO.getReferNo());
		ldReferralService.removeLdReferral(ldReferralVO);
		status.setComplete();
		return "forward:/ld/ldReferral/list.do";
	}

}
