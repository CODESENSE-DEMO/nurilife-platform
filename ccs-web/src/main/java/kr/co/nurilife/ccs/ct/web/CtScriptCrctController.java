package kr.co.nurilife.ccs.ct.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.ct.service.CtScriptCrctService;
import kr.co.nurilife.ccs.ct.service.CtScriptCrctVO;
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
 * @Class Name : CtScriptCrctController.java
 * @Description : 상담스크립트 정정 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.09     윤태식         최초생성
 * @ 2017.09.26     장혜린         CSR-2017-0200 금감원 지적사항 반영
 * @ 2022.05.05     박지영         CSR-2022-0478 예외처리 보완
 * @ 2023.12.21     오지은         CSR-2023-0734 정렬순서 변경
 * @ 2024.10.22     윤태식         CSR-2024-0182 불필요 로그 정리
 *
 * @author 누리생명 콜센터시스템 개발팀 (윤태식)
 * @since 2013.09.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CtScriptCrctController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CtScriptCrctController.class);

	/** CtScriptCrctService */
	@Resource(name = "ctScriptCrctService")
	private CtScriptCrctService ctScriptCrctService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 상담스크립트 정정 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ct/ctScriptCrctList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ct/ctScriptCrctList.do")
	public String selectCtScriptCrctList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ctScriptCrctService.selectCtScriptCrctList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ctScriptCrctService.selectCtScriptCrctListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ct/ctScriptCrctList";
	}

	/**
	 * 상담스크립트 정정 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ct/ctScriptCrctRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ct/addCtScriptCrctView.do")
	public String addCtScriptCrctView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ctScriptCrctVO", new CtScriptCrctVO());
		return "ct/ctScriptCrctRegister";
	}

	/**
	 * 상담스크립트 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctScriptCrctList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ct/addCtScriptCrct.do", method = RequestMethod.POST)
	public String addCtScriptCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CtScriptCrctVO ctScriptCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ctScriptCrctVO", ctScriptCrctVO);
			return "ct/ctScriptCrctRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ctScriptCrctVO.setRegId(loginVO.getUserId());
		ctScriptCrctVO.setUpdId(loginVO.getUserId());

		ctScriptCrctService.insertCtScriptCrct(ctScriptCrctVO);
		status.setComplete();
		return "forward:/ct/ctScriptCrctList.do";
	}

	/**
	 * 상담스크립트 정정 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ct/ctScriptCrctRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ct/updateCtScriptCrctView.do")
	public String updateCtScriptCrctView(@RequestParam("sel_scriptNo") String scriptNo, @RequestParam("sel_crctSeq") String crctSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CtScriptCrctVO vo = new CtScriptCrctVO();
		vo.setScriptNo(scriptNo);
		vo.setCrctSeq(crctSeq);
		// 변수명은 CoC 에 따라 ctScriptCrctVO
		model.addAttribute(selectCtScriptCrct(vo, searchVO));
		return "ct/ctScriptCrctRegister";
	}

	/**
	 * 상담스크립트 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtScriptCrctVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ctScriptCrctVO") - 조회한 정보
	 * @exception Exception
	 */
	public CtScriptCrctVO selectCtScriptCrct(CtScriptCrctVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ctScriptCrctService.selectCtScriptCrct(vo);
	}

	/**
	 * 상담스크립트 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctScriptCrctList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ct/updateCtScriptCrct.do")
	public String updateCtScriptCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CtScriptCrctVO ctScriptCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ctScriptCrctVO", ctScriptCrctVO);
			return "ct/ctScriptCrctRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ctScriptCrctVO.setUpdId(loginVO.getUserId());

		ctScriptCrctService.updateCtScriptCrct(ctScriptCrctVO);
		status.setComplete();
		return "forward:/ct/ctScriptCrctList.do";
	}

	/**
	 * 상담스크립트 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctScriptCrctList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ct/deleteCtScriptCrct.do")
	public String deleteCtScriptCrct(CtScriptCrctVO ctScriptCrctVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CtScriptCrct : " + ctScriptCrctVO.getScriptNo());
		ctScriptCrctService.deleteCtScriptCrct(ctScriptCrctVO);
		status.setComplete();
		return "forward:/ct/ctScriptCrctList.do";
	}

}
