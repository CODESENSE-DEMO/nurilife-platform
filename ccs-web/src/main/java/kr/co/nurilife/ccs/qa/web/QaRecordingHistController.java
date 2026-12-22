package kr.co.nurilife.ccs.qa.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.qa.service.QaRecordingHistService;
import kr.co.nurilife.ccs.qa.service.QaRecordingHistVO;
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
 * @Class Name : QaRecordingHistController.java
 * @Description : 녹취 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.01     오지은         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (오지은)
 * @since 2013.09.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class QaRecordingHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(QaRecordingHistController.class);

	/** QaRecordingHistService */
	@Resource(name = "qaRecordingHistService")
	private QaRecordingHistService qaRecordingHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 녹취 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "qa/qaRecordingHistList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/qa/qaRecordingHistList.do")
	public String selectQaRecordingHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = qaRecordingHistService.selectQaRecordingHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = qaRecordingHistService.selectQaRecordingHistListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "qa/qaRecordingHistList";
	}

	/**
	 * 녹취 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "qa/qaRecordingHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/qa/addQaRecordingHistView.do")
	public String addQaRecordingHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("qaRecordingHistVO", new QaRecordingHistVO());
		return "qa/qaRecordingHistRegister";
	}

	/**
	 * 녹취 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/qa/qaRecordingHistList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/qa/addQaRecordingHist.do", method = RequestMethod.POST)
	public String addQaRecordingHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, QaRecordingHistVO qaRecordingHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("qaRecordingHistVO", qaRecordingHistVO);
			return "qa/qaRecordingHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		qaRecordingHistVO.setRegId(loginVO.getUserId());
		qaRecordingHistVO.setUpdId(loginVO.getUserId());

		qaRecordingHistService.insertQaRecordingHist(qaRecordingHistVO);
		status.setComplete();
		return "forward:/qa/qaRecordingHistList.do";
	}

	/**
	 * 녹취 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "qa/qaRecordingHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/qa/updateQaRecordingHistView.do")
	public String updateQaRecordingHistView(@RequestParam("sel_recordNo") String recordNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		QaRecordingHistVO vo = new QaRecordingHistVO();
		vo.setRecordNo(recordNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 qaRecordingHistVO
		model.addAttribute(selectQaRecordingHist(vo, searchVO));
		return "qa/qaRecordingHistRegister";
	}

	/**
	 * 녹취 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 QaRecordingHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("qaRecordingHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public QaRecordingHistVO selectQaRecordingHist(QaRecordingHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return qaRecordingHistService.selectQaRecordingHist(vo);
	}

	/**
	 * 녹취 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/qa/qaRecordingHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/qa/updateQaRecordingHist.do")
	public String updateQaRecordingHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, QaRecordingHistVO qaRecordingHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("qaRecordingHistVO", qaRecordingHistVO);
			return "qa/qaRecordingHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		qaRecordingHistVO.setUpdId(loginVO.getUserId());

		qaRecordingHistService.updateQaRecordingHist(qaRecordingHistVO);
		status.setComplete();
		return "forward:/qa/qaRecordingHistList.do";
	}

	/**
	 * 녹취 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/qa/qaRecordingHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/qa/deleteQaRecordingHist.do")
	public String deleteQaRecordingHist(QaRecordingHistVO qaRecordingHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete QaRecordingHist : " + qaRecordingHistVO.getRecordNo());
		qaRecordingHistService.deleteQaRecordingHist(qaRecordingHistVO);
		status.setComplete();
		return "forward:/qa/qaRecordingHistList.do";
	}

}
