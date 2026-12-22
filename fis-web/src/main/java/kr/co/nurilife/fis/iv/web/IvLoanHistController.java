package kr.co.nurilife.fis.iv.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.fis.iv.service.IvLoanHistService;
import kr.co.nurilife.fis.iv.service.IvLoanHistVO;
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
 * @Class Name : IvLoanHistController.java
 * @Description : 대출자산 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.01     이정민         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (이정민)
 * @since 2012.04.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class IvLoanHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(IvLoanHistController.class);

	/** IvLoanHistService */
	@Resource(name = "ivLoanHistService")
	private IvLoanHistService ivLoanHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 대출자산 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "iv/ivLoanHistList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/iv/ivLoanHistList.do")
	public String selectIvLoanHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ivLoanHistService.selectIvLoanHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ivLoanHistService.selectIvLoanHistListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "iv/ivLoanHistList";
	}

	/**
	 * 대출자산 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "iv/ivLoanHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/iv/addIvLoanHistView.do")
	public String addIvLoanHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ivLoanHistVO", new IvLoanHistVO());
		return "iv/ivLoanHistRegister";
	}

	/**
	 * 대출자산 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/iv/ivLoanHistList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/iv/addIvLoanHist.do", method = RequestMethod.POST)
	public String addIvLoanHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, IvLoanHistVO ivLoanHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ivLoanHistVO", ivLoanHistVO);
			return "iv/ivLoanHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ivLoanHistVO.setRegId(loginVO.getUserId());
		ivLoanHistVO.setUpdId(loginVO.getUserId());

		ivLoanHistService.insertIvLoanHist(ivLoanHistVO);
		status.setComplete();
		return "forward:/iv/ivLoanHistList.do";
	}

	/**
	 * 대출자산 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "iv/ivLoanHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/iv/updateIvLoanHistView.do")
	public String updateIvLoanHistView(@RequestParam("sel_loanNo") String loanNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		IvLoanHistVO vo = new IvLoanHistVO();
		vo.setLoanNo(loanNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 ivLoanHistVO
		model.addAttribute(selectIvLoanHist(vo, searchVO));
		return "iv/ivLoanHistRegister";
	}

	/**
	 * 대출자산 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvLoanHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ivLoanHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public IvLoanHistVO selectIvLoanHist(IvLoanHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ivLoanHistService.selectIvLoanHist(vo);
	}

	/**
	 * 대출자산 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/iv/ivLoanHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/iv/updateIvLoanHist.do")
	public String updateIvLoanHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, IvLoanHistVO ivLoanHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ivLoanHistVO", ivLoanHistVO);
			return "iv/ivLoanHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ivLoanHistVO.setUpdId(loginVO.getUserId());

		ivLoanHistService.updateIvLoanHist(ivLoanHistVO);
		status.setComplete();
		return "forward:/iv/ivLoanHistList.do";
	}

	/**
	 * 대출자산 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/iv/ivLoanHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/iv/deleteIvLoanHist.do")
	public String deleteIvLoanHist(IvLoanHistVO ivLoanHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete IvLoanHist : " + ivLoanHistVO.getLoanNo());
		ivLoanHistService.deleteIvLoanHist(ivLoanHistVO);
		status.setComplete();
		return "forward:/iv/ivLoanHistList.do";
	}

}
