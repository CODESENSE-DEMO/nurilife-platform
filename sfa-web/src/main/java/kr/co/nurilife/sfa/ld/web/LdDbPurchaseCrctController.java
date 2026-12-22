package kr.co.nurilife.sfa.ld.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ld.service.LdDbPurchaseCrctService;
import kr.co.nurilife.sfa.ld.service.LdDbPurchaseCrctVO;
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
 * @Class Name : LdDbPurchaseCrctController.java
 * @Description : DB구매 정정 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.27     조은비         최초생성
 * @ 2022.04.23     장혜린         CSR-2022-0833 정렬순서 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (조은비)
 * @since 2015.07.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class LdDbPurchaseCrctController {

	private static final Logger LOGGER = LoggerFactory.getLogger(LdDbPurchaseCrctController.class);

	/** LdDbPurchaseCrctService */
	@Resource(name = "ldDbPurchaseCrctService")
	private LdDbPurchaseCrctService ldDbPurchaseCrctService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * DB구매 정정 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ld/ldDbPurchaseCrct/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ld/ldDbPurchaseCrct/list.do")
	public String retrieveLdDbPurchaseCrctList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ldDbPurchaseCrctService.retrieveLdDbPurchaseCrctList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ldDbPurchaseCrctService.retrieveLdDbPurchaseCrctListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ld/ldDbPurchaseCrct/list";
	}

	/**
	 * DB구매 정정 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ld/ldDbPurchaseCrct/form"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldDbPurchaseCrct/form.do")
	public String addLdDbPurchaseCrctView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ldDbPurchaseCrctVO", new LdDbPurchaseCrctVO());
		return "ld/ldDbPurchaseCrct/form";
	}

	/**
	 * DB구매 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ld/ldDbPurchaseCrct/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ld/ldDbPurchaseCrct/regist.do", method = RequestMethod.POST)
	public String addLdDbPurchaseCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, LdDbPurchaseCrctVO ldDbPurchaseCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ldDbPurchaseCrctVO", ldDbPurchaseCrctVO);
			return "ld/ldDbPurchaseCrct/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ldDbPurchaseCrctVO.setRegId(loginVO.getUserId());
		ldDbPurchaseCrctVO.setUpdId(loginVO.getUserId());

		ldDbPurchaseCrctService.registLdDbPurchaseCrct(ldDbPurchaseCrctVO);
		status.setComplete();
		return "forward:/ld/ldDbPurchaseCrct/list.do";
	}

	/**
	 * DB구매 정정 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ld/ldDbPurchaseCrct/form"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldDbPurchaseCrct/detail.do")
	public String updateLdDbPurchaseCrctView(@RequestParam("sel_purchaseNo") String purchaseNo, @RequestParam("sel_crctSeq") String crctSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		LdDbPurchaseCrctVO vo = new LdDbPurchaseCrctVO();
		vo.setPurchaseNo(purchaseNo);
		vo.setCrctSeq(crctSeq);
		// 변수명은 CoC 에 따라 ldDbPurchaseCrctVO
		model.addAttribute(retrieveLdDbPurchaseCrct(vo, searchVO));
		return "ld/ldDbPurchaseCrct/form";
	}

	/**
	 * DB구매 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 LdDbPurchaseCrctVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ldDbPurchaseCrctVO") - 조회한 정보
	 * @exception Exception
	 */
	public LdDbPurchaseCrctVO retrieveLdDbPurchaseCrct(LdDbPurchaseCrctVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ldDbPurchaseCrctService.retrieveLdDbPurchaseCrct(vo);
	}

	/**
	 * DB구매 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ld/ldDbPurchaseCrct/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldDbPurchaseCrct/modify.do")
	public String updateLdDbPurchaseCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, LdDbPurchaseCrctVO ldDbPurchaseCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ldDbPurchaseCrctVO", ldDbPurchaseCrctVO);
			return "ld/ldDbPurchaseCrct/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ldDbPurchaseCrctVO.setUpdId(loginVO.getUserId());

		ldDbPurchaseCrctService.modifyLdDbPurchaseCrct(ldDbPurchaseCrctVO);
		status.setComplete();
		return "forward:/ld/ldDbPurchaseCrct/list.do";
	}

	/**
	 * DB구매 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ld/ldDbPurchaseCrct/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldDbPurchaseCrct/remove.do")
	public String deleteLdDbPurchaseCrct(LdDbPurchaseCrctVO ldDbPurchaseCrctVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete LdDbPurchaseCrct : " + ldDbPurchaseCrctVO.getPurchaseNo());
		ldDbPurchaseCrctService.removeLdDbPurchaseCrct(ldDbPurchaseCrctVO);
		status.setComplete();
		return "forward:/ld/ldDbPurchaseCrct/list.do";
	}

}
