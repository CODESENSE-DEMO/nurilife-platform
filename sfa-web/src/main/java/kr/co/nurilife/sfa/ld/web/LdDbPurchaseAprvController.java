package kr.co.nurilife.sfa.ld.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ld.service.LdDbPurchaseAprvService;
import kr.co.nurilife.sfa.ld.service.LdDbPurchaseAprvVO;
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
 * @Class Name : LdDbPurchaseAprvController.java
 * @Description : DB구매 결재 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.13     최동욱         최초생성
 * @ 2016.03.02     신미경         CSR-2016-0341 조회조건 추가
 * @ 2017.01.12     한승우         CSR-2017-0420 개인정보 마스킹 적용
 * @ 2024.03.26     신미경         CSR-2024-0478 개인정보 마스킹 적용
 *
 * @author 누리생명 영업지원시스템 개발팀 (최동욱)
 * @since 2015.07.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class LdDbPurchaseAprvController {

	private static final Logger LOGGER = LoggerFactory.getLogger(LdDbPurchaseAprvController.class);

	/** LdDbPurchaseAprvService */
	@Resource(name = "ldDbPurchaseAprvService")
	private LdDbPurchaseAprvService ldDbPurchaseAprvService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * DB구매 결재 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ld/ldDbPurchaseAprv/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ld/ldDbPurchaseAprv/list.do")
	public String retrieveLdDbPurchaseAprvList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ldDbPurchaseAprvService.retrieveLdDbPurchaseAprvList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ldDbPurchaseAprvService.retrieveLdDbPurchaseAprvListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ld/ldDbPurchaseAprv/list";
	}

	/**
	 * DB구매 결재 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ld/ldDbPurchaseAprv/form"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldDbPurchaseAprv/form.do")
	public String addLdDbPurchaseAprvView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ldDbPurchaseAprvVO", new LdDbPurchaseAprvVO());
		return "ld/ldDbPurchaseAprv/form";
	}

	/**
	 * DB구매 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ld/ldDbPurchaseAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ld/ldDbPurchaseAprv/regist.do", method = RequestMethod.POST)
	public String addLdDbPurchaseAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, LdDbPurchaseAprvVO ldDbPurchaseAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ldDbPurchaseAprvVO", ldDbPurchaseAprvVO);
			return "ld/ldDbPurchaseAprv/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ldDbPurchaseAprvVO.setRegId(loginVO.getUserId());
		ldDbPurchaseAprvVO.setUpdId(loginVO.getUserId());

		ldDbPurchaseAprvService.registLdDbPurchaseAprv(ldDbPurchaseAprvVO);
		status.setComplete();
		return "forward:/ld/ldDbPurchaseAprv/list.do";
	}

	/**
	 * DB구매 결재 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ld/ldDbPurchaseAprv/form"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldDbPurchaseAprv/detail.do")
	public String updateLdDbPurchaseAprvView(@RequestParam("sel_purchaseNo") String purchaseNo, @RequestParam("sel_aprvSeq") String aprvSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		LdDbPurchaseAprvVO vo = new LdDbPurchaseAprvVO();
		vo.setPurchaseNo(purchaseNo);
		vo.setAprvSeq(aprvSeq);
		// 변수명은 CoC 에 따라 ldDbPurchaseAprvVO
		model.addAttribute(retrieveLdDbPurchaseAprv(vo, searchVO));
		return "ld/ldDbPurchaseAprv/form";
	}

	/**
	 * DB구매 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 LdDbPurchaseAprvVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ldDbPurchaseAprvVO") - 조회한 정보
	 * @exception Exception
	 */
	public LdDbPurchaseAprvVO retrieveLdDbPurchaseAprv(LdDbPurchaseAprvVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ldDbPurchaseAprvService.retrieveLdDbPurchaseAprv(vo);
	}

	/**
	 * DB구매 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ld/ldDbPurchaseAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldDbPurchaseAprv/modify.do")
	public String updateLdDbPurchaseAprv(@ModelAttribute("searchVO") CmmDefaultVO searchVO, LdDbPurchaseAprvVO ldDbPurchaseAprvVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ldDbPurchaseAprvVO", ldDbPurchaseAprvVO);
			return "ld/ldDbPurchaseAprv/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ldDbPurchaseAprvVO.setUpdId(loginVO.getUserId());

		ldDbPurchaseAprvService.modifyLdDbPurchaseAprv(ldDbPurchaseAprvVO);
		status.setComplete();
		return "forward:/ld/ldDbPurchaseAprv/list.do";
	}

	/**
	 * DB구매 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ld/ldDbPurchaseAprv/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldDbPurchaseAprv/remove.do")
	public String deleteLdDbPurchaseAprv(LdDbPurchaseAprvVO ldDbPurchaseAprvVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete LdDbPurchaseAprv : " + ldDbPurchaseAprvVO.getPurchaseNo());
		ldDbPurchaseAprvService.removeLdDbPurchaseAprv(ldDbPurchaseAprvVO);
		status.setComplete();
		return "forward:/ld/ldDbPurchaseAprv/list.do";
	}

}
