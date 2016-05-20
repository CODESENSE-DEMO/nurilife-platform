package kr.co.nurilife.nbs.cl.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.cl.service.ClPaymentService;
import kr.co.nurilife.nbs.cl.service.ClPaymentVO;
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
 * @Class Name : ClPaymentController.java
 * @Description : 보험금지급 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.02     윤태식         최초생성
 * @ 2019.01.19     강민호         CSR-2019-0056 상품 개정 반영
 *
 * @author 누리생명 신계약시스템 구축 TF (윤태식)
 * @since 2016.05.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class ClPaymentController {

	private static final Logger LOGGER = LoggerFactory.getLogger(ClPaymentController.class);

	/** ClPaymentService */
	@Resource(name = "clPaymentService")
	private ClPaymentService clPaymentService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 보험금지급 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "cl/clPayment/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cl/clPayment/list.do")
	public String retrieveClPaymentList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = clPaymentService.retrieveClPaymentList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = clPaymentService.retrieveClPaymentListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "cl/clPayment/list";
	}

	/**
	 * 보험금지급 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cl/clPayment/form"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cl/clPayment/form.do", method = RequestMethod.GET)
	public String addClPaymentView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("clPaymentVO", new ClPaymentVO());
		return "cl/clPayment/form";
	}

	/**
	 * 보험금지급을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cl/clPayment/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cl/clPayment/regist.do", method = RequestMethod.POST)
	public String addClPayment(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ClPaymentVO clPaymentVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("clPaymentVO", clPaymentVO);
			return "cl/clPayment/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		clPaymentVO.setRegId(loginVO.getUserId());
		clPaymentVO.setUpdId(loginVO.getUserId());

		clPaymentService.registClPayment(clPaymentVO);
		status.setComplete();
		return "forward:/cl/clPayment/list.do";
	}

	/**
	 * 보험금지급 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cl/clPayment/form"
	 * @exception Exception
	 */
	@RequestMapping("/cl/clPayment/detail.do")
	public String updateClPaymentView(@RequestParam("sel_claimNo") String claimNo, @RequestParam("sel_paySeq") String paySeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		ClPaymentVO vo = new ClPaymentVO();
		vo.setClaimNo(claimNo);
		vo.setPaySeq(paySeq);
		// 변수명은 CoC 에 따라 clPaymentVO
		model.addAttribute(retrieveClPayment(vo, searchVO));
		return "cl/clPayment/form";
	}

	/**
	 * 보험금지급을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ClPaymentVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("clPaymentVO") - 조회한 정보
	 * @exception Exception
	 */
	public ClPaymentVO retrieveClPayment(ClPaymentVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return clPaymentService.retrieveClPayment(vo);
	}

	/**
	 * 보험금지급을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cl/clPayment/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/cl/clPayment/modify.do")
	public String updateClPayment(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ClPaymentVO clPaymentVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("clPaymentVO", clPaymentVO);
			return "cl/clPayment/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		clPaymentVO.setUpdId(loginVO.getUserId());

		clPaymentService.modifyClPayment(clPaymentVO);
		status.setComplete();
		return "forward:/cl/clPayment/list.do";
	}

	/**
	 * 보험금지급을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cl/clPayment/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/cl/clPayment/remove.do")
	public String deleteClPayment(ClPaymentVO clPaymentVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete ClPayment : " + clPaymentVO.getClaimNo());
		clPaymentService.removeClPayment(clPaymentVO);
		status.setComplete();
		return "forward:/cl/clPayment/list.do";
	}

}
