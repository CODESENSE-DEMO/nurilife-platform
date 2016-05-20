package kr.co.nurilife.nbs.rc.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.rc.service.RcReceiptService;
import kr.co.nurilife.nbs.rc.service.RcReceiptVO;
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
 * @Class Name : RcReceiptController.java
 * @Description : 수납 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.10     최동욱         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (최동욱)
 * @since 2016.05.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RcReceiptController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RcReceiptController.class);

	/** RcReceiptService */
	@Resource(name = "rcReceiptService")
	private RcReceiptService rcReceiptService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 수납 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rc/rcReceipt/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rc/rcReceipt/list.do")
	public String retrieveRcReceiptList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rcReceiptService.retrieveRcReceiptList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rcReceiptService.retrieveRcReceiptListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rc/rcReceipt/list";
	}

	/**
	 * 수납 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rc/rcReceipt/form"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rc/rcReceipt/form.do", method = RequestMethod.GET)
	public String addRcReceiptView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rcReceiptVO", new RcReceiptVO());
		return "rc/rcReceipt/form";
	}

	/**
	 * 수납을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rc/rcReceipt/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rc/rcReceipt/regist.do", method = RequestMethod.POST)
	public String addRcReceipt(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RcReceiptVO rcReceiptVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rcReceiptVO", rcReceiptVO);
			return "rc/rcReceipt/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rcReceiptVO.setRegId(loginVO.getUserId());
		rcReceiptVO.setUpdId(loginVO.getUserId());

		rcReceiptService.registRcReceipt(rcReceiptVO);
		status.setComplete();
		return "forward:/rc/rcReceipt/list.do";
	}

	/**
	 * 수납 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rc/rcReceipt/form"
	 * @exception Exception
	 */
	@RequestMapping("/rc/rcReceipt/detail.do")
	public String updateRcReceiptView(@RequestParam("sel_contNo") String contNo, @RequestParam("sel_rcptSeq") String rcptSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RcReceiptVO vo = new RcReceiptVO();
		vo.setContNo(contNo);
		vo.setRcptSeq(rcptSeq);
		// 변수명은 CoC 에 따라 rcReceiptVO
		model.addAttribute(retrieveRcReceipt(vo, searchVO));
		return "rc/rcReceipt/form";
	}

	/**
	 * 수납을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RcReceiptVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rcReceiptVO") - 조회한 정보
	 * @exception Exception
	 */
	public RcReceiptVO retrieveRcReceipt(RcReceiptVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rcReceiptService.retrieveRcReceipt(vo);
	}

	/**
	 * 수납을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rc/rcReceipt/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rc/rcReceipt/modify.do")
	public String updateRcReceipt(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RcReceiptVO rcReceiptVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rcReceiptVO", rcReceiptVO);
			return "rc/rcReceipt/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rcReceiptVO.setUpdId(loginVO.getUserId());

		rcReceiptService.modifyRcReceipt(rcReceiptVO);
		status.setComplete();
		return "forward:/rc/rcReceipt/list.do";
	}

	/**
	 * 수납을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rc/rcReceipt/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rc/rcReceipt/remove.do")
	public String deleteRcReceipt(RcReceiptVO rcReceiptVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RcReceipt : " + rcReceiptVO.getContNo());
		rcReceiptService.removeRcReceipt(rcReceiptVO);
		status.setComplete();
		return "forward:/rc/rcReceipt/list.do";
	}

}
