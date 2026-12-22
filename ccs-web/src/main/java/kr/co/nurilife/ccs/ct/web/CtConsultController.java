package kr.co.nurilife.ccs.ct.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.ct.service.CtConsultService;
import kr.co.nurilife.ccs.ct.service.CtConsultVO;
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
 * @Class Name : CtConsultController.java
 * @Description : 상담이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.01     강민호         최초생성
 * @ 2014.06.01     박지영         CSR-2014-0027 개인정보 마스킹 적용
 * @ 2016.05.15     임재현         CSR-2016-0432 검색조건 기본값 변경
 * @ 2018.09.10     윤태식         CSR-2018-0196 정렬순서 변경
 * @ 2024.10.24     신미경         CSR-2024-0124 조회조건 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (강민호)
 * @since 2013.09.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CtConsultController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CtConsultController.class);

	/** CtConsultService */
	@Resource(name = "ctConsultService")
	private CtConsultService ctConsultService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 상담이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ct/ctConsultList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ct/ctConsultList.do")
	public String selectCtConsultList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ctConsultService.selectCtConsultList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ctConsultService.selectCtConsultListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ct/ctConsultList";
	}

	/**
	 * 상담이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ct/ctConsultRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ct/addCtConsultView.do")
	public String addCtConsultView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ctConsultVO", new CtConsultVO());
		return "ct/ctConsultRegister";
	}

	/**
	 * 상담이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctConsultList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ct/addCtConsult.do", method = RequestMethod.POST)
	public String addCtConsult(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CtConsultVO ctConsultVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ctConsultVO", ctConsultVO);
			return "ct/ctConsultRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ctConsultVO.setRegId(loginVO.getUserId());
		ctConsultVO.setUpdId(loginVO.getUserId());

		ctConsultService.insertCtConsult(ctConsultVO);
		status.setComplete();
		return "forward:/ct/ctConsultList.do";
	}

	/**
	 * 상담이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ct/ctConsultRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ct/updateCtConsultView.do")
	public String updateCtConsultView(@RequestParam("sel_consultNo") String consultNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CtConsultVO vo = new CtConsultVO();
		vo.setConsultNo(consultNo);
		// 변수명은 CoC 에 따라 ctConsultVO
		model.addAttribute(selectCtConsult(vo, searchVO));
		return "ct/ctConsultRegister";
	}

	/**
	 * 상담이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtConsultVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ctConsultVO") - 조회한 정보
	 * @exception Exception
	 */
	public CtConsultVO selectCtConsult(CtConsultVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ctConsultService.selectCtConsult(vo);
	}

	/**
	 * 상담이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctConsultList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ct/updateCtConsult.do")
	public String updateCtConsult(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CtConsultVO ctConsultVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ctConsultVO", ctConsultVO);
			return "ct/ctConsultRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ctConsultVO.setUpdId(loginVO.getUserId());

		ctConsultService.updateCtConsult(ctConsultVO);
		status.setComplete();
		return "forward:/ct/ctConsultList.do";
	}

	/**
	 * 상담이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctConsultList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ct/deleteCtConsult.do")
	public String deleteCtConsult(CtConsultVO ctConsultVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CtConsult : " + ctConsultVO.getConsultNo());
		ctConsultService.deleteCtConsult(ctConsultVO);
		status.setComplete();
		return "forward:/ct/ctConsultList.do";
	}

}
