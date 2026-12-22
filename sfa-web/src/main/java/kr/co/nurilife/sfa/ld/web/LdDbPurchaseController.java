package kr.co.nurilife.sfa.ld.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ld.service.LdDbPurchaseService;
import kr.co.nurilife.sfa.ld.service.LdDbPurchaseVO;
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
 * @Class Name : LdDbPurchaseController.java
 * @Description : DB구매 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.10     김성훈         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (김성훈)
 * @since 2015.07.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class LdDbPurchaseController {

	private static final Logger LOGGER = LoggerFactory.getLogger(LdDbPurchaseController.class);

	/** LdDbPurchaseService */
	@Resource(name = "ldDbPurchaseService")
	private LdDbPurchaseService ldDbPurchaseService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * DB구매 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ld/ldDbPurchase/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ld/ldDbPurchase/list.do")
	public String retrieveLdDbPurchaseList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ldDbPurchaseService.retrieveLdDbPurchaseList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ldDbPurchaseService.retrieveLdDbPurchaseListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ld/ldDbPurchase/list";
	}

	/**
	 * DB구매 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ld/ldDbPurchase/form"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldDbPurchase/form.do")
	public String addLdDbPurchaseView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ldDbPurchaseVO", new LdDbPurchaseVO());
		return "ld/ldDbPurchase/form";
	}

	/**
	 * DB구매을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ld/ldDbPurchase/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ld/ldDbPurchase/regist.do", method = RequestMethod.POST)
	public String addLdDbPurchase(@ModelAttribute("searchVO") CmmDefaultVO searchVO, LdDbPurchaseVO ldDbPurchaseVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ldDbPurchaseVO", ldDbPurchaseVO);
			return "ld/ldDbPurchase/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ldDbPurchaseVO.setRegId(loginVO.getUserId());
		ldDbPurchaseVO.setUpdId(loginVO.getUserId());

		ldDbPurchaseService.registLdDbPurchase(ldDbPurchaseVO);
		status.setComplete();
		return "forward:/ld/ldDbPurchase/list.do";
	}

	/**
	 * DB구매 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ld/ldDbPurchase/form"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldDbPurchase/detail.do")
	public String updateLdDbPurchaseView(@RequestParam("sel_purchaseNo") String purchaseNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		LdDbPurchaseVO vo = new LdDbPurchaseVO();
		vo.setPurchaseNo(purchaseNo);
		// 변수명은 CoC 에 따라 ldDbPurchaseVO
		model.addAttribute(retrieveLdDbPurchase(vo, searchVO));
		return "ld/ldDbPurchase/form";
	}

	/**
	 * DB구매을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 LdDbPurchaseVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ldDbPurchaseVO") - 조회한 정보
	 * @exception Exception
	 */
	public LdDbPurchaseVO retrieveLdDbPurchase(LdDbPurchaseVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ldDbPurchaseService.retrieveLdDbPurchase(vo);
	}

	/**
	 * DB구매을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ld/ldDbPurchase/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldDbPurchase/modify.do")
	public String updateLdDbPurchase(@ModelAttribute("searchVO") CmmDefaultVO searchVO, LdDbPurchaseVO ldDbPurchaseVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ldDbPurchaseVO", ldDbPurchaseVO);
			return "ld/ldDbPurchase/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ldDbPurchaseVO.setUpdId(loginVO.getUserId());

		ldDbPurchaseService.modifyLdDbPurchase(ldDbPurchaseVO);
		status.setComplete();
		return "forward:/ld/ldDbPurchase/list.do";
	}

	/**
	 * DB구매을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ld/ldDbPurchase/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldDbPurchase/remove.do")
	public String deleteLdDbPurchase(LdDbPurchaseVO ldDbPurchaseVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete LdDbPurchase : " + ldDbPurchaseVO.getPurchaseNo());
		ldDbPurchaseService.removeLdDbPurchase(ldDbPurchaseVO);
		status.setComplete();
		return "forward:/ld/ldDbPurchase/list.do";
	}

}
