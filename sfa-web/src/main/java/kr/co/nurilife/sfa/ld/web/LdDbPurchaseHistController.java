package kr.co.nurilife.sfa.ld.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ld.service.LdDbPurchaseHistService;
import kr.co.nurilife.sfa.ld.service.LdDbPurchaseHistVO;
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
 * @Class Name : LdDbPurchaseHistController.java
 * @Description : DB구매 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.28     임재현         최초생성
 * @ 2021.05.24     오지은         CSR-2021-0442 조회조건 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (임재현)
 * @since 2015.07.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class LdDbPurchaseHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(LdDbPurchaseHistController.class);

	/** LdDbPurchaseHistService */
	@Resource(name = "ldDbPurchaseHistService")
	private LdDbPurchaseHistService ldDbPurchaseHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * DB구매 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ld/ldDbPurchaseHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ld/ldDbPurchaseHist/list.do")
	public String retrieveLdDbPurchaseHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ldDbPurchaseHistService.retrieveLdDbPurchaseHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ldDbPurchaseHistService.retrieveLdDbPurchaseHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ld/ldDbPurchaseHist/list";
	}

	/**
	 * DB구매 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ld/ldDbPurchaseHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldDbPurchaseHist/form.do")
	public String addLdDbPurchaseHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ldDbPurchaseHistVO", new LdDbPurchaseHistVO());
		return "ld/ldDbPurchaseHist/form";
	}

	/**
	 * DB구매 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ld/ldDbPurchaseHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ld/ldDbPurchaseHist/regist.do", method = RequestMethod.POST)
	public String addLdDbPurchaseHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, LdDbPurchaseHistVO ldDbPurchaseHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ldDbPurchaseHistVO", ldDbPurchaseHistVO);
			return "ld/ldDbPurchaseHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ldDbPurchaseHistVO.setRegId(loginVO.getUserId());
		ldDbPurchaseHistVO.setUpdId(loginVO.getUserId());

		ldDbPurchaseHistService.registLdDbPurchaseHist(ldDbPurchaseHistVO);
		status.setComplete();
		return "forward:/ld/ldDbPurchaseHist/list.do";
	}

	/**
	 * DB구매 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ld/ldDbPurchaseHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldDbPurchaseHist/detail.do")
	public String updateLdDbPurchaseHistView(@RequestParam("sel_purchaseNo") String purchaseNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		LdDbPurchaseHistVO vo = new LdDbPurchaseHistVO();
		vo.setPurchaseNo(purchaseNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 ldDbPurchaseHistVO
		model.addAttribute(retrieveLdDbPurchaseHist(vo, searchVO));
		return "ld/ldDbPurchaseHist/form";
	}

	/**
	 * DB구매 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 LdDbPurchaseHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ldDbPurchaseHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public LdDbPurchaseHistVO retrieveLdDbPurchaseHist(LdDbPurchaseHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ldDbPurchaseHistService.retrieveLdDbPurchaseHist(vo);
	}

	/**
	 * DB구매 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ld/ldDbPurchaseHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldDbPurchaseHist/modify.do")
	public String updateLdDbPurchaseHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, LdDbPurchaseHistVO ldDbPurchaseHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ldDbPurchaseHistVO", ldDbPurchaseHistVO);
			return "ld/ldDbPurchaseHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ldDbPurchaseHistVO.setUpdId(loginVO.getUserId());

		ldDbPurchaseHistService.modifyLdDbPurchaseHist(ldDbPurchaseHistVO);
		status.setComplete();
		return "forward:/ld/ldDbPurchaseHist/list.do";
	}

	/**
	 * DB구매 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ld/ldDbPurchaseHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldDbPurchaseHist/remove.do")
	public String deleteLdDbPurchaseHist(LdDbPurchaseHistVO ldDbPurchaseHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete LdDbPurchaseHist : " + ldDbPurchaseHistVO.getPurchaseNo());
		ldDbPurchaseHistService.removeLdDbPurchaseHist(ldDbPurchaseHistVO);
		status.setComplete();
		return "forward:/ld/ldDbPurchaseHist/list.do";
	}

}
