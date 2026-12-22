package kr.co.nurilife.ccs.qa.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.qa.service.QaRecordingErrService;
import kr.co.nurilife.ccs.qa.service.QaRecordingErrVO;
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
 * @Class Name : QaRecordingErrController.java
 * @Description : 녹취 오류 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.11     조은비         최초생성
 * @ 2017.01.18     오지은         CSR-2017-0485 상품 개정 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (조은비)
 * @since 2013.09.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class QaRecordingErrController {

	private static final Logger LOGGER = LoggerFactory.getLogger(QaRecordingErrController.class);

	/** QaRecordingErrService */
	@Resource(name = "qaRecordingErrService")
	private QaRecordingErrService qaRecordingErrService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 녹취 오류 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "qa/qaRecordingErrList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/qa/qaRecordingErrList.do")
	public String selectQaRecordingErrList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = qaRecordingErrService.selectQaRecordingErrList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = qaRecordingErrService.selectQaRecordingErrListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "qa/qaRecordingErrList";
	}

	/**
	 * 녹취 오류 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "qa/qaRecordingErrRegister"
	 * @exception Exception
	 */
	@RequestMapping("/qa/addQaRecordingErrView.do")
	public String addQaRecordingErrView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("qaRecordingErrVO", new QaRecordingErrVO());
		return "qa/qaRecordingErrRegister";
	}

	/**
	 * 녹취 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/qa/qaRecordingErrList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/qa/addQaRecordingErr.do", method = RequestMethod.POST)
	public String addQaRecordingErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, QaRecordingErrVO qaRecordingErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("qaRecordingErrVO", qaRecordingErrVO);
			return "qa/qaRecordingErrRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		qaRecordingErrVO.setRegId(loginVO.getUserId());
		qaRecordingErrVO.setUpdId(loginVO.getUserId());

		qaRecordingErrService.insertQaRecordingErr(qaRecordingErrVO);
		status.setComplete();
		return "forward:/qa/qaRecordingErrList.do";
	}

	/**
	 * 녹취 오류 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "qa/qaRecordingErrRegister"
	 * @exception Exception
	 */
	@RequestMapping("/qa/updateQaRecordingErrView.do")
	public String updateQaRecordingErrView(@RequestParam("sel_recordNo") String recordNo, @RequestParam("sel_errSeq") String errSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		QaRecordingErrVO vo = new QaRecordingErrVO();
		vo.setRecordNo(recordNo);
		vo.setErrSeq(errSeq);
		// 변수명은 CoC 에 따라 qaRecordingErrVO
		model.addAttribute(selectQaRecordingErr(vo, searchVO));
		return "qa/qaRecordingErrRegister";
	}

	/**
	 * 녹취 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 QaRecordingErrVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("qaRecordingErrVO") - 조회한 정보
	 * @exception Exception
	 */
	public QaRecordingErrVO selectQaRecordingErr(QaRecordingErrVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return qaRecordingErrService.selectQaRecordingErr(vo);
	}

	/**
	 * 녹취 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/qa/qaRecordingErrList.do"
	 * @exception Exception
	 */
	@RequestMapping("/qa/updateQaRecordingErr.do")
	public String updateQaRecordingErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, QaRecordingErrVO qaRecordingErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("qaRecordingErrVO", qaRecordingErrVO);
			return "qa/qaRecordingErrRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		qaRecordingErrVO.setUpdId(loginVO.getUserId());

		qaRecordingErrService.updateQaRecordingErr(qaRecordingErrVO);
		status.setComplete();
		return "forward:/qa/qaRecordingErrList.do";
	}

	/**
	 * 녹취 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/qa/qaRecordingErrList.do"
	 * @exception Exception
	 */
	@RequestMapping("/qa/deleteQaRecordingErr.do")
	public String deleteQaRecordingErr(QaRecordingErrVO qaRecordingErrVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete QaRecordingErr : " + qaRecordingErrVO.getRecordNo());
		qaRecordingErrService.deleteQaRecordingErr(qaRecordingErrVO);
		status.setComplete();
		return "forward:/qa/qaRecordingErrList.do";
	}

}
