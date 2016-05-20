package kr.co.nurilife.nbs.rc.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.rc.service.RcRefundService;
import kr.co.nurilife.nbs.rc.service.RcRefundVO;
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
 * @Class Name : RcRefundController.java
 * @Description : 환급 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.28     정수진         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (정수진)
 * @since 2016.05.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RcRefundController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RcRefundController.class);

	/** RcRefundService */
	@Resource(name = "rcRefundService")
	private RcRefundService rcRefundService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 환급 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rc/rcRefund/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rc/rcRefund/list.do")
	public String retrieveRcRefundList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rcRefundService.retrieveRcRefundList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rcRefundService.retrieveRcRefundListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rc/rcRefund/list";
	}

	/**
	 * 환급 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rc/rcRefund/form"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rc/rcRefund/form.do", method = RequestMethod.GET)
	public String addRcRefundView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rcRefundVO", new RcRefundVO());
		return "rc/rcRefund/form";
	}

	/**
	 * 환급을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rc/rcRefund/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rc/rcRefund/regist.do", method = RequestMethod.POST)
	public String addRcRefund(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RcRefundVO rcRefundVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rcRefundVO", rcRefundVO);
			return "rc/rcRefund/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rcRefundVO.setRegId(loginVO.getUserId());
		rcRefundVO.setUpdId(loginVO.getUserId());

		rcRefundService.registRcRefund(rcRefundVO);
		status.setComplete();
		return "forward:/rc/rcRefund/list.do";
	}

	/**
	 * 환급 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rc/rcRefund/form"
	 * @exception Exception
	 */
	@RequestMapping("/rc/rcRefund/detail.do")
	public String updateRcRefundView(@RequestParam("sel_contNo") String contNo, @RequestParam("sel_refundSeq") String refundSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RcRefundVO vo = new RcRefundVO();
		vo.setContNo(contNo);
		vo.setRefundSeq(refundSeq);
		// 변수명은 CoC 에 따라 rcRefundVO
		model.addAttribute(retrieveRcRefund(vo, searchVO));
		return "rc/rcRefund/form";
	}

	/**
	 * 환급을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RcRefundVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rcRefundVO") - 조회한 정보
	 * @exception Exception
	 */
	public RcRefundVO retrieveRcRefund(RcRefundVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rcRefundService.retrieveRcRefund(vo);
	}

	/**
	 * 환급을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rc/rcRefund/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rc/rcRefund/modify.do")
	public String updateRcRefund(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RcRefundVO rcRefundVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rcRefundVO", rcRefundVO);
			return "rc/rcRefund/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rcRefundVO.setUpdId(loginVO.getUserId());

		rcRefundService.modifyRcRefund(rcRefundVO);
		status.setComplete();
		return "forward:/rc/rcRefund/list.do";
	}

	/**
	 * 환급을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rc/rcRefund/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rc/rcRefund/remove.do")
	public String deleteRcRefund(RcRefundVO rcRefundVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RcRefund : " + rcRefundVO.getContNo());
		rcRefundService.removeRcRefund(rcRefundVO);
		status.setComplete();
		return "forward:/rc/rcRefund/list.do";
	}

}
