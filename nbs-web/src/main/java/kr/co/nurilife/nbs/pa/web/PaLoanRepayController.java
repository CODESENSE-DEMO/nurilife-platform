package kr.co.nurilife.nbs.pa.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.pa.service.PaLoanRepayService;
import kr.co.nurilife.nbs.pa.service.PaLoanRepayVO;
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
 * @Class Name : PaLoanRepayController.java
 * @Description : 대출상환 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.24     한승우         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (한승우)
 * @since 2016.05.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PaLoanRepayController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PaLoanRepayController.class);

	/** PaLoanRepayService */
	@Resource(name = "paLoanRepayService")
	private PaLoanRepayService paLoanRepayService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 대출상환 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "pa/paLoanRepay/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pa/paLoanRepay/list.do")
	public String retrievePaLoanRepayList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = paLoanRepayService.retrievePaLoanRepayList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = paLoanRepayService.retrievePaLoanRepayListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "pa/paLoanRepay/list";
	}

	/**
	 * 대출상환 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pa/paLoanRepay/form"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pa/paLoanRepay/form.do", method = RequestMethod.GET)
	public String addPaLoanRepayView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("paLoanRepayVO", new PaLoanRepayVO());
		return "pa/paLoanRepay/form";
	}

	/**
	 * 대출상환을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pa/paLoanRepay/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pa/paLoanRepay/regist.do", method = RequestMethod.POST)
	public String addPaLoanRepay(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PaLoanRepayVO paLoanRepayVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("paLoanRepayVO", paLoanRepayVO);
			return "pa/paLoanRepay/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		paLoanRepayVO.setRegId(loginVO.getUserId());
		paLoanRepayVO.setUpdId(loginVO.getUserId());

		paLoanRepayService.registPaLoanRepay(paLoanRepayVO);
		status.setComplete();
		return "forward:/pa/paLoanRepay/list.do";
	}

	/**
	 * 대출상환 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pa/paLoanRepay/form"
	 * @exception Exception
	 */
	@RequestMapping("/pa/paLoanRepay/detail.do")
	public String updatePaLoanRepayView(@RequestParam("sel_contNo") String contNo, @RequestParam("sel_repaySeq") String repaySeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PaLoanRepayVO vo = new PaLoanRepayVO();
		vo.setContNo(contNo);
		vo.setRepaySeq(repaySeq);
		// 변수명은 CoC 에 따라 paLoanRepayVO
		model.addAttribute(retrievePaLoanRepay(vo, searchVO));
		return "pa/paLoanRepay/form";
	}

	/**
	 * 대출상환을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PaLoanRepayVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("paLoanRepayVO") - 조회한 정보
	 * @exception Exception
	 */
	public PaLoanRepayVO retrievePaLoanRepay(PaLoanRepayVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return paLoanRepayService.retrievePaLoanRepay(vo);
	}

	/**
	 * 대출상환을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pa/paLoanRepay/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pa/paLoanRepay/modify.do")
	public String updatePaLoanRepay(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PaLoanRepayVO paLoanRepayVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("paLoanRepayVO", paLoanRepayVO);
			return "pa/paLoanRepay/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		paLoanRepayVO.setUpdId(loginVO.getUserId());

		paLoanRepayService.modifyPaLoanRepay(paLoanRepayVO);
		status.setComplete();
		return "forward:/pa/paLoanRepay/list.do";
	}

	/**
	 * 대출상환을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pa/paLoanRepay/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pa/paLoanRepay/remove.do")
	public String deletePaLoanRepay(PaLoanRepayVO paLoanRepayVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PaLoanRepay : " + paLoanRepayVO.getContNo());
		paLoanRepayService.removePaLoanRepay(paLoanRepayVO);
		status.setComplete();
		return "forward:/pa/paLoanRepay/list.do";
	}

}
