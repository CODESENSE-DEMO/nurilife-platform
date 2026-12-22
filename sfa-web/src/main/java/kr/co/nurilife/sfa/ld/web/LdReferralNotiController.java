package kr.co.nurilife.sfa.ld.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ld.service.LdReferralNotiService;
import kr.co.nurilife.sfa.ld.service.LdReferralNotiVO;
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
 * @Class Name : LdReferralNotiController.java
 * @Description : 소개 통지 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.25     정수진         최초생성
 * @ 2017.04.15     권혁진         CSR-2017-0656 조회조건 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (정수진)
 * @since 2015.07.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class LdReferralNotiController {

	private static final Logger LOGGER = LoggerFactory.getLogger(LdReferralNotiController.class);

	/** LdReferralNotiService */
	@Resource(name = "ldReferralNotiService")
	private LdReferralNotiService ldReferralNotiService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 소개 통지 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ld/ldReferralNoti/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ld/ldReferralNoti/list.do")
	public String retrieveLdReferralNotiList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ldReferralNotiService.retrieveLdReferralNotiList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ldReferralNotiService.retrieveLdReferralNotiListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ld/ldReferralNoti/list";
	}

	/**
	 * 소개 통지 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ld/ldReferralNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldReferralNoti/form.do")
	public String addLdReferralNotiView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ldReferralNotiVO", new LdReferralNotiVO());
		return "ld/ldReferralNoti/form";
	}

	/**
	 * 소개 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ld/ldReferralNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ld/ldReferralNoti/regist.do", method = RequestMethod.POST)
	public String addLdReferralNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, LdReferralNotiVO ldReferralNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ldReferralNotiVO", ldReferralNotiVO);
			return "ld/ldReferralNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ldReferralNotiVO.setRegId(loginVO.getUserId());
		ldReferralNotiVO.setUpdId(loginVO.getUserId());

		ldReferralNotiService.registLdReferralNoti(ldReferralNotiVO);
		status.setComplete();
		return "forward:/ld/ldReferralNoti/list.do";
	}

	/**
	 * 소개 통지 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ld/ldReferralNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldReferralNoti/detail.do")
	public String updateLdReferralNotiView(@RequestParam("sel_referNo") String referNo, @RequestParam("sel_notiSeq") String notiSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		LdReferralNotiVO vo = new LdReferralNotiVO();
		vo.setReferNo(referNo);
		vo.setNotiSeq(notiSeq);
		// 변수명은 CoC 에 따라 ldReferralNotiVO
		model.addAttribute(retrieveLdReferralNoti(vo, searchVO));
		return "ld/ldReferralNoti/form";
	}

	/**
	 * 소개 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 LdReferralNotiVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ldReferralNotiVO") - 조회한 정보
	 * @exception Exception
	 */
	public LdReferralNotiVO retrieveLdReferralNoti(LdReferralNotiVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ldReferralNotiService.retrieveLdReferralNoti(vo);
	}

	/**
	 * 소개 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ld/ldReferralNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldReferralNoti/modify.do")
	public String updateLdReferralNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, LdReferralNotiVO ldReferralNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ldReferralNotiVO", ldReferralNotiVO);
			return "ld/ldReferralNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ldReferralNotiVO.setUpdId(loginVO.getUserId());

		ldReferralNotiService.modifyLdReferralNoti(ldReferralNotiVO);
		status.setComplete();
		return "forward:/ld/ldReferralNoti/list.do";
	}

	/**
	 * 소개 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ld/ldReferralNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldReferralNoti/remove.do")
	public String deleteLdReferralNoti(LdReferralNotiVO ldReferralNotiVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete LdReferralNoti : " + ldReferralNotiVO.getReferNo());
		ldReferralNotiService.removeLdReferralNoti(ldReferralNotiVO);
		status.setComplete();
		return "forward:/ld/ldReferralNoti/list.do";
	}

}
