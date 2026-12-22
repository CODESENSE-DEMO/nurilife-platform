package kr.co.nurilife.ccs.qa.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.qa.service.QaRecordingService;
import kr.co.nurilife.ccs.qa.service.QaRecordingVO;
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
 * @Class Name : QaRecordingController.java
 * @Description : 녹취 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.11     최동욱         최초생성
 * @ 2022.04.16     서준호         CSR-2022-0347 페이징 오류 수정
 * @ 2024.02.12     오지은         CSR-2024-0188 정렬순서 변경
 * @ 2024.07.04     오지은         CSR-2024-0133 정렬순서 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (최동욱)
 * @since 2013.09.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class QaRecordingController {

	private static final Logger LOGGER = LoggerFactory.getLogger(QaRecordingController.class);

	/** QaRecordingService */
	@Resource(name = "qaRecordingService")
	private QaRecordingService qaRecordingService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 녹취 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "qa/qaRecordingList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/qa/qaRecordingList.do")
	public String selectQaRecordingList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = qaRecordingService.selectQaRecordingList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = qaRecordingService.selectQaRecordingListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "qa/qaRecordingList";
	}

	/**
	 * 녹취 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "qa/qaRecordingRegister"
	 * @exception Exception
	 */
	@RequestMapping("/qa/addQaRecordingView.do")
	public String addQaRecordingView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("qaRecordingVO", new QaRecordingVO());
		return "qa/qaRecordingRegister";
	}

	/**
	 * 녹취을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/qa/qaRecordingList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/qa/addQaRecording.do", method = RequestMethod.POST)
	public String addQaRecording(@ModelAttribute("searchVO") CmmDefaultVO searchVO, QaRecordingVO qaRecordingVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("qaRecordingVO", qaRecordingVO);
			return "qa/qaRecordingRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		qaRecordingVO.setRegId(loginVO.getUserId());
		qaRecordingVO.setUpdId(loginVO.getUserId());

		qaRecordingService.insertQaRecording(qaRecordingVO);
		status.setComplete();
		return "forward:/qa/qaRecordingList.do";
	}

	/**
	 * 녹취 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "qa/qaRecordingRegister"
	 * @exception Exception
	 */
	@RequestMapping("/qa/updateQaRecordingView.do")
	public String updateQaRecordingView(@RequestParam("sel_recordNo") String recordNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		QaRecordingVO vo = new QaRecordingVO();
		vo.setRecordNo(recordNo);
		// 변수명은 CoC 에 따라 qaRecordingVO
		model.addAttribute(selectQaRecording(vo, searchVO));
		return "qa/qaRecordingRegister";
	}

	/**
	 * 녹취을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 QaRecordingVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("qaRecordingVO") - 조회한 정보
	 * @exception Exception
	 */
	public QaRecordingVO selectQaRecording(QaRecordingVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return qaRecordingService.selectQaRecording(vo);
	}

	/**
	 * 녹취을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/qa/qaRecordingList.do"
	 * @exception Exception
	 */
	@RequestMapping("/qa/updateQaRecording.do")
	public String updateQaRecording(@ModelAttribute("searchVO") CmmDefaultVO searchVO, QaRecordingVO qaRecordingVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("qaRecordingVO", qaRecordingVO);
			return "qa/qaRecordingRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		qaRecordingVO.setUpdId(loginVO.getUserId());

		qaRecordingService.updateQaRecording(qaRecordingVO);
		status.setComplete();
		return "forward:/qa/qaRecordingList.do";
	}

	/**
	 * 녹취을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/qa/qaRecordingList.do"
	 * @exception Exception
	 */
	@RequestMapping("/qa/deleteQaRecording.do")
	public String deleteQaRecording(QaRecordingVO qaRecordingVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete QaRecording : " + qaRecordingVO.getRecordNo());
		qaRecordingService.deleteQaRecording(qaRecordingVO);
		status.setComplete();
		return "forward:/qa/qaRecordingList.do";
	}

}
