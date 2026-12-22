package kr.co.nurilife.ccs.ct.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.ct.service.CtConsultAtchService;
import kr.co.nurilife.ccs.ct.service.CtConsultAtchVO;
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
 * @Class Name : CtConsultAtchController.java
 * @Description : 상담이력 첨부 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.10     박지영         최초생성
 * @ 2017.08.14     신미경         CSR-2017-0610 컬럼 추가에 따른 수정
 * @ 2022.12.22     최동욱         CSR-2022-0635 신규 상품 대응
 *
 * @author 누리생명 콜센터시스템 개발팀 (박지영)
 * @since 2013.09.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CtConsultAtchController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CtConsultAtchController.class);

	/** CtConsultAtchService */
	@Resource(name = "ctConsultAtchService")
	private CtConsultAtchService ctConsultAtchService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 상담이력 첨부 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ct/ctConsultAtchList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ct/ctConsultAtchList.do")
	public String selectCtConsultAtchList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ctConsultAtchService.selectCtConsultAtchList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ctConsultAtchService.selectCtConsultAtchListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ct/ctConsultAtchList";
	}

	/**
	 * 상담이력 첨부 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ct/ctConsultAtchRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ct/addCtConsultAtchView.do")
	public String addCtConsultAtchView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ctConsultAtchVO", new CtConsultAtchVO());
		return "ct/ctConsultAtchRegister";
	}

	/**
	 * 상담이력 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctConsultAtchList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ct/addCtConsultAtch.do", method = RequestMethod.POST)
	public String addCtConsultAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CtConsultAtchVO ctConsultAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ctConsultAtchVO", ctConsultAtchVO);
			return "ct/ctConsultAtchRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ctConsultAtchVO.setRegId(loginVO.getUserId());
		ctConsultAtchVO.setUpdId(loginVO.getUserId());

		ctConsultAtchService.insertCtConsultAtch(ctConsultAtchVO);
		status.setComplete();
		return "forward:/ct/ctConsultAtchList.do";
	}

	/**
	 * 상담이력 첨부 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ct/ctConsultAtchRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ct/updateCtConsultAtchView.do")
	public String updateCtConsultAtchView(@RequestParam("sel_consultNo") String consultNo, @RequestParam("sel_atchSeq") String atchSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CtConsultAtchVO vo = new CtConsultAtchVO();
		vo.setConsultNo(consultNo);
		vo.setAtchSeq(atchSeq);
		// 변수명은 CoC 에 따라 ctConsultAtchVO
		model.addAttribute(selectCtConsultAtch(vo, searchVO));
		return "ct/ctConsultAtchRegister";
	}

	/**
	 * 상담이력 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtConsultAtchVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ctConsultAtchVO") - 조회한 정보
	 * @exception Exception
	 */
	public CtConsultAtchVO selectCtConsultAtch(CtConsultAtchVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ctConsultAtchService.selectCtConsultAtch(vo);
	}

	/**
	 * 상담이력 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctConsultAtchList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ct/updateCtConsultAtch.do")
	public String updateCtConsultAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CtConsultAtchVO ctConsultAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ctConsultAtchVO", ctConsultAtchVO);
			return "ct/ctConsultAtchRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ctConsultAtchVO.setUpdId(loginVO.getUserId());

		ctConsultAtchService.updateCtConsultAtch(ctConsultAtchVO);
		status.setComplete();
		return "forward:/ct/ctConsultAtchList.do";
	}

	/**
	 * 상담이력 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctConsultAtchList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ct/deleteCtConsultAtch.do")
	public String deleteCtConsultAtch(CtConsultAtchVO ctConsultAtchVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CtConsultAtch : " + ctConsultAtchVO.getConsultNo());
		ctConsultAtchService.deleteCtConsultAtch(ctConsultAtchVO);
		status.setComplete();
		return "forward:/ct/ctConsultAtchList.do";
	}

}
