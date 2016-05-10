package kr.co.nurilife.nbs.pm.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.pm.service.PmDiscountService;
import kr.co.nurilife.nbs.pm.service.PmDiscountVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;
import kr.co.nurilife.nbs.cmm.service.LoginVO;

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
 * @Class Name : PmDiscountController.java
 * @Description : 할인 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.06     신미경         최초생성
 * @ 2018.09.18     이정민         CSR-2018-0789 페이징 오류 수정
 * @ 2020.06.11     최동욱         CSR-2020-0648 불필요 로그 정리
 * @ 2021.02.28     김성훈         CSR-2021-0110 운영 오류 수정
 *
 * @author 누리생명 신계약시스템 구축 TF (신미경)
 * @since 2016.05.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PmDiscountController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PmDiscountController.class);

	/** PmDiscountService */
	@Resource(name = "pmDiscountService")
	private PmDiscountService pmDiscountService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 할인 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "pm/pmDiscount/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pm/pmDiscount/list.do")
	public String retrievePmDiscountList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = pmDiscountService.retrievePmDiscountList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = pmDiscountService.retrievePmDiscountListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "pm/pmDiscount/list";
	}

	/**
	 * 할인 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pm/pmDiscount/form"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pm/pmDiscount/form.do", method = RequestMethod.GET)
	public String addPmDiscountView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("pmDiscountVO", new PmDiscountVO());
		return "pm/pmDiscount/form";
	}

	/**
	 * 할인을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pm/pmDiscount/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pm/pmDiscount/regist.do", method = RequestMethod.POST)
	public String addPmDiscount(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PmDiscountVO pmDiscountVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pmDiscountVO", pmDiscountVO);
			return "pm/pmDiscount/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pmDiscountVO.setRegId(loginVO.getUserId());
		pmDiscountVO.setUpdId(loginVO.getUserId());

		pmDiscountService.registPmDiscount(pmDiscountVO);
		status.setComplete();
		return "forward:/pm/pmDiscount/list.do";
	}

	/**
	 * 할인 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pm/pmDiscount/form"
	 * @exception Exception
	 */
	@RequestMapping("/pm/pmDiscount/detail.do")
	public String updatePmDiscountView(@RequestParam("sel_prodCd") String prodCd, @RequestParam("sel_discCd") String discCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PmDiscountVO vo = new PmDiscountVO();
		vo.setProdCd(prodCd);
		vo.setDiscCd(discCd);
		// 변수명은 CoC 에 따라 pmDiscountVO
		model.addAttribute(retrievePmDiscount(vo, searchVO));
		return "pm/pmDiscount/form";
	}

	/**
	 * 할인을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PmDiscountVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("pmDiscountVO") - 조회한 정보
	 * @exception Exception
	 */
	public PmDiscountVO retrievePmDiscount(PmDiscountVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return pmDiscountService.retrievePmDiscount(vo);
	}

	/**
	 * 할인을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pm/pmDiscount/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pm/pmDiscount/modify.do")
	public String updatePmDiscount(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PmDiscountVO pmDiscountVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pmDiscountVO", pmDiscountVO);
			return "pm/pmDiscount/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pmDiscountVO.setUpdId(loginVO.getUserId());

		pmDiscountService.modifyPmDiscount(pmDiscountVO);
		status.setComplete();
		return "forward:/pm/pmDiscount/list.do";
	}

	/**
	 * 할인을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pm/pmDiscount/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pm/pmDiscount/remove.do")
	public String deletePmDiscount(PmDiscountVO pmDiscountVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PmDiscount : " + pmDiscountVO.getProdCd());
		pmDiscountService.removePmDiscount(pmDiscountVO);
		status.setComplete();
		return "forward:/pm/pmDiscount/list.do";
	}

}
