package kr.co.nurilife.nbs.cs.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.cs.service.CsCustomerService;
import kr.co.nurilife.nbs.cs.service.CsCustomerVO;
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
 * @Class Name : CsCustomerController.java
 * @Description : 고객 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.18     김성훈         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (김성훈)
 * @since 2011.03.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CsCustomerController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CsCustomerController.class);

	/** CsCustomerService */
	@Resource(name = "csCustomerService")
	private CsCustomerService csCustomerService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 고객 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "cs/csCustomerList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cs/csCustomerList.do")
	public String selectCsCustomerList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = csCustomerService.selectCsCustomerList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = csCustomerService.selectCsCustomerListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "cs/csCustomerList";
	}

	/**
	 * 고객 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cs/csCustomerRegister"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cs/addCsCustomerView.do", method = RequestMethod.GET)
	public String addCsCustomerView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("csCustomerVO", new CsCustomerVO());
		return "cs/csCustomerRegister";
	}

	/**
	 * 고객을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cs/csCustomerList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cs/addCsCustomer.do", method = RequestMethod.POST)
	public String addCsCustomer(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CsCustomerVO csCustomerVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("csCustomerVO", csCustomerVO);
			return "cs/csCustomerRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		csCustomerVO.setRegId(loginVO.getUserId());
		csCustomerVO.setUpdId(loginVO.getUserId());

		csCustomerService.insertCsCustomer(csCustomerVO);
		status.setComplete();
		return "forward:/cs/csCustomerList.do";
	}

	/**
	 * 고객 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cs/csCustomerRegister"
	 * @exception Exception
	 */
	@RequestMapping("/cs/updateCsCustomerView.do")
	public String updateCsCustomerView(@RequestParam("sel_custNo") String custNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CsCustomerVO vo = new CsCustomerVO();
		vo.setCustNo(custNo);
		// 변수명은 CoC 에 따라 csCustomerVO
		model.addAttribute(selectCsCustomer(vo, searchVO));
		return "cs/csCustomerRegister";
	}

	/**
	 * 고객을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CsCustomerVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("csCustomerVO") - 조회한 정보
	 * @exception Exception
	 */
	public CsCustomerVO selectCsCustomer(CsCustomerVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return csCustomerService.selectCsCustomer(vo);
	}

	/**
	 * 고객을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cs/csCustomerList.do"
	 * @exception Exception
	 */
	@RequestMapping("/cs/updateCsCustomer.do")
	public String updateCsCustomer(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CsCustomerVO csCustomerVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("csCustomerVO", csCustomerVO);
			return "cs/csCustomerRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		csCustomerVO.setUpdId(loginVO.getUserId());

		csCustomerService.updateCsCustomer(csCustomerVO);
		status.setComplete();
		return "forward:/cs/csCustomerList.do";
	}

	/**
	 * 고객을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cs/csCustomerList.do"
	 * @exception Exception
	 */
	@RequestMapping("/cs/deleteCsCustomer.do")
	public String deleteCsCustomer(CsCustomerVO csCustomerVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CsCustomer : " + csCustomerVO.getCustNo());
		csCustomerService.deleteCsCustomer(csCustomerVO);
		status.setComplete();
		return "forward:/cs/csCustomerList.do";
	}

}
