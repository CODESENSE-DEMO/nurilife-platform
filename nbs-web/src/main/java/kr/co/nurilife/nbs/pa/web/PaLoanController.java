package kr.co.nurilife.nbs.pa.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.pa.service.PaLoanService;
import kr.co.nurilife.nbs.pa.service.PaLoanVO;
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
 * @Class Name : PaLoanController.java
 * @Description : 약관대출 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.21     김성훈         최초생성
 * @ 2017.06.06     권혁진         CSR-2017-0246 상품 개정 반영
 * @ 2019.04.10     권혁진         CSR-2019-0878 개인정보 마스킹 적용
 * @ 2022.12.27     임재현         CSR-2022-0781 권한 체크 추가
 * @ 2023.10.07     조은비         CSR-2023-0742 조회조건 추가
 *
 * @author 누리생명 신계약시스템 구축 TF (김성훈)
 * @since 2016.05.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PaLoanController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PaLoanController.class);

	/** PaLoanService */
	@Resource(name = "paLoanService")
	private PaLoanService paLoanService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 약관대출 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "pa/paLoan/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pa/paLoan/list.do")
	public String retrievePaLoanList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = paLoanService.retrievePaLoanList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = paLoanService.retrievePaLoanListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "pa/paLoan/list";
	}

	/**
	 * 약관대출 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pa/paLoan/form"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pa/paLoan/form.do", method = RequestMethod.GET)
	public String addPaLoanView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("paLoanVO", new PaLoanVO());
		return "pa/paLoan/form";
	}

	/**
	 * 약관대출을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pa/paLoan/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pa/paLoan/regist.do", method = RequestMethod.POST)
	public String addPaLoan(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PaLoanVO paLoanVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("paLoanVO", paLoanVO);
			return "pa/paLoan/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		paLoanVO.setRegId(loginVO.getUserId());
		paLoanVO.setUpdId(loginVO.getUserId());

		paLoanService.registPaLoan(paLoanVO);
		status.setComplete();
		return "forward:/pa/paLoan/list.do";
	}

	/**
	 * 약관대출 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pa/paLoan/form"
	 * @exception Exception
	 */
	@RequestMapping("/pa/paLoan/detail.do")
	public String updatePaLoanView(@RequestParam("sel_contNo") String contNo, @RequestParam("sel_loanSeq") String loanSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PaLoanVO vo = new PaLoanVO();
		vo.setContNo(contNo);
		vo.setLoanSeq(loanSeq);
		// 변수명은 CoC 에 따라 paLoanVO
		model.addAttribute(retrievePaLoan(vo, searchVO));
		return "pa/paLoan/form";
	}

	/**
	 * 약관대출을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PaLoanVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("paLoanVO") - 조회한 정보
	 * @exception Exception
	 */
	public PaLoanVO retrievePaLoan(PaLoanVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return paLoanService.retrievePaLoan(vo);
	}

	/**
	 * 약관대출을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pa/paLoan/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pa/paLoan/modify.do")
	public String updatePaLoan(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PaLoanVO paLoanVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("paLoanVO", paLoanVO);
			return "pa/paLoan/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		paLoanVO.setUpdId(loginVO.getUserId());

		paLoanService.modifyPaLoan(paLoanVO);
		status.setComplete();
		return "forward:/pa/paLoan/list.do";
	}

	/**
	 * 약관대출을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pa/paLoan/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pa/paLoan/remove.do")
	public String deletePaLoan(PaLoanVO paLoanVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PaLoan : " + paLoanVO.getContNo());
		paLoanService.removePaLoan(paLoanVO);
		status.setComplete();
		return "forward:/pa/paLoan/list.do";
	}

}
