package kr.co.nurilife.ccs.qa.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.qa.service.QaRecordingAtchService;
import kr.co.nurilife.ccs.qa.service.QaRecordingAtchVO;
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
 * @Class Name : QaRecordingAtchController.java
 * @Description : 녹취 첨부 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.10     정수진         최초생성
 * @ 2022.05.17     오지은         CSR-2022-0393 상품 개정 반영
 * @ 2024.01.23     황보람         CSR-2024-0190 컬럼 추가에 따른 수정
 * @ 2024.11.21     이정민         CSR-2024-0369 페이징 오류 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (정수진)
 * @since 2013.09.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class QaRecordingAtchController {

	private static final Logger LOGGER = LoggerFactory.getLogger(QaRecordingAtchController.class);

	/** QaRecordingAtchService */
	@Resource(name = "qaRecordingAtchService")
	private QaRecordingAtchService qaRecordingAtchService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 녹취 첨부 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "qa/qaRecordingAtchList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/qa/qaRecordingAtchList.do")
	public String selectQaRecordingAtchList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = qaRecordingAtchService.selectQaRecordingAtchList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = qaRecordingAtchService.selectQaRecordingAtchListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "qa/qaRecordingAtchList";
	}

	/**
	 * 녹취 첨부 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "qa/qaRecordingAtchRegister"
	 * @exception Exception
	 */
	@RequestMapping("/qa/addQaRecordingAtchView.do")
	public String addQaRecordingAtchView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("qaRecordingAtchVO", new QaRecordingAtchVO());
		return "qa/qaRecordingAtchRegister";
	}

	/**
	 * 녹취 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/qa/qaRecordingAtchList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/qa/addQaRecordingAtch.do", method = RequestMethod.POST)
	public String addQaRecordingAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, QaRecordingAtchVO qaRecordingAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("qaRecordingAtchVO", qaRecordingAtchVO);
			return "qa/qaRecordingAtchRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		qaRecordingAtchVO.setRegId(loginVO.getUserId());
		qaRecordingAtchVO.setUpdId(loginVO.getUserId());

		qaRecordingAtchService.insertQaRecordingAtch(qaRecordingAtchVO);
		status.setComplete();
		return "forward:/qa/qaRecordingAtchList.do";
	}

	/**
	 * 녹취 첨부 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "qa/qaRecordingAtchRegister"
	 * @exception Exception
	 */
	@RequestMapping("/qa/updateQaRecordingAtchView.do")
	public String updateQaRecordingAtchView(@RequestParam("sel_recordNo") String recordNo, @RequestParam("sel_atchSeq") String atchSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		QaRecordingAtchVO vo = new QaRecordingAtchVO();
		vo.setRecordNo(recordNo);
		vo.setAtchSeq(atchSeq);
		// 변수명은 CoC 에 따라 qaRecordingAtchVO
		model.addAttribute(selectQaRecordingAtch(vo, searchVO));
		return "qa/qaRecordingAtchRegister";
	}

	/**
	 * 녹취 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 QaRecordingAtchVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("qaRecordingAtchVO") - 조회한 정보
	 * @exception Exception
	 */
	public QaRecordingAtchVO selectQaRecordingAtch(QaRecordingAtchVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return qaRecordingAtchService.selectQaRecordingAtch(vo);
	}

	/**
	 * 녹취 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/qa/qaRecordingAtchList.do"
	 * @exception Exception
	 */
	@RequestMapping("/qa/updateQaRecordingAtch.do")
	public String updateQaRecordingAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, QaRecordingAtchVO qaRecordingAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("qaRecordingAtchVO", qaRecordingAtchVO);
			return "qa/qaRecordingAtchRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		qaRecordingAtchVO.setUpdId(loginVO.getUserId());

		qaRecordingAtchService.updateQaRecordingAtch(qaRecordingAtchVO);
		status.setComplete();
		return "forward:/qa/qaRecordingAtchList.do";
	}

	/**
	 * 녹취 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/qa/qaRecordingAtchList.do"
	 * @exception Exception
	 */
	@RequestMapping("/qa/deleteQaRecordingAtch.do")
	public String deleteQaRecordingAtch(QaRecordingAtchVO qaRecordingAtchVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete QaRecordingAtch : " + qaRecordingAtchVO.getRecordNo());
		qaRecordingAtchService.deleteQaRecordingAtch(qaRecordingAtchVO);
		status.setComplete();
		return "forward:/qa/qaRecordingAtchList.do";
	}

}
