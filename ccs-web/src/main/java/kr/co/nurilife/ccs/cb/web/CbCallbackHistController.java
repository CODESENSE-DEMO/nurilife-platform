package kr.co.nurilife.ccs.cb.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.cb.service.CbCallbackHistService;
import kr.co.nurilife.ccs.cb.service.CbCallbackHistVO;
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
 * @Class Name : CbCallbackHistController.java
 * @Description : 콜백 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.08     조은비         최초생성
 * @ 2023.08.19     윤태식         CSR-2023-0085 조회조건 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (조은비)
 * @since 2013.09.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CbCallbackHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CbCallbackHistController.class);

	/** CbCallbackHistService */
	@Resource(name = "cbCallbackHistService")
	private CbCallbackHistService cbCallbackHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 콜백 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "cb/cbCallbackHistList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cb/cbCallbackHistList.do")
	public String selectCbCallbackHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = cbCallbackHistService.selectCbCallbackHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = cbCallbackHistService.selectCbCallbackHistListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "cb/cbCallbackHistList";
	}

	/**
	 * 콜백 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cb/cbCallbackHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/cb/addCbCallbackHistView.do")
	public String addCbCallbackHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("cbCallbackHistVO", new CbCallbackHistVO());
		return "cb/cbCallbackHistRegister";
	}

	/**
	 * 콜백 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cb/cbCallbackHistList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/cb/addCbCallbackHist.do", method = RequestMethod.POST)
	public String addCbCallbackHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CbCallbackHistVO cbCallbackHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cbCallbackHistVO", cbCallbackHistVO);
			return "cb/cbCallbackHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cbCallbackHistVO.setRegId(loginVO.getUserId());
		cbCallbackHistVO.setUpdId(loginVO.getUserId());

		cbCallbackHistService.insertCbCallbackHist(cbCallbackHistVO);
		status.setComplete();
		return "forward:/cb/cbCallbackHistList.do";
	}

	/**
	 * 콜백 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "cb/cbCallbackHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/cb/updateCbCallbackHistView.do")
	public String updateCbCallbackHistView(@RequestParam("sel_callbackNo") String callbackNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CbCallbackHistVO vo = new CbCallbackHistVO();
		vo.setCallbackNo(callbackNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 cbCallbackHistVO
		model.addAttribute(selectCbCallbackHist(vo, searchVO));
		return "cb/cbCallbackHistRegister";
	}

	/**
	 * 콜백 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbCallbackHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("cbCallbackHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public CbCallbackHistVO selectCbCallbackHist(CbCallbackHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return cbCallbackHistService.selectCbCallbackHist(vo);
	}

	/**
	 * 콜백 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cb/cbCallbackHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/cb/updateCbCallbackHist.do")
	public String updateCbCallbackHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CbCallbackHistVO cbCallbackHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("cbCallbackHistVO", cbCallbackHistVO);
			return "cb/cbCallbackHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		cbCallbackHistVO.setUpdId(loginVO.getUserId());

		cbCallbackHistService.updateCbCallbackHist(cbCallbackHistVO);
		status.setComplete();
		return "forward:/cb/cbCallbackHistList.do";
	}

	/**
	 * 콜백 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/cb/cbCallbackHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/cb/deleteCbCallbackHist.do")
	public String deleteCbCallbackHist(CbCallbackHistVO cbCallbackHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CbCallbackHist : " + cbCallbackHistVO.getCallbackNo());
		cbCallbackHistService.deleteCbCallbackHist(cbCallbackHistVO);
		status.setComplete();
		return "forward:/cb/cbCallbackHistList.do";
	}

}
