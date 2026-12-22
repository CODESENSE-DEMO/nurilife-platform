package kr.co.nurilife.ccs.ct.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.ct.service.CtConsultNotiService;
import kr.co.nurilife.ccs.ct.service.CtConsultNotiVO;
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
 * @Class Name : CtConsultNotiController.java
 * @Description : 상담이력 통지 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.21     장혜린         최초생성
 * @ 2020.08.13     박지영         CSR-2020-0394 불필요 로그 정리
 *
 * @author 누리생명 콜센터시스템 개발팀 (장혜린)
 * @since 2013.09.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CtConsultNotiController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CtConsultNotiController.class);

	/** CtConsultNotiService */
	@Resource(name = "ctConsultNotiService")
	private CtConsultNotiService ctConsultNotiService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 상담이력 통지 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ct/ctConsultNotiList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ct/ctConsultNotiList.do")
	public String selectCtConsultNotiList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ctConsultNotiService.selectCtConsultNotiList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ctConsultNotiService.selectCtConsultNotiListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ct/ctConsultNotiList";
	}

	/**
	 * 상담이력 통지 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ct/ctConsultNotiRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ct/addCtConsultNotiView.do")
	public String addCtConsultNotiView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ctConsultNotiVO", new CtConsultNotiVO());
		return "ct/ctConsultNotiRegister";
	}

	/**
	 * 상담이력 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctConsultNotiList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ct/addCtConsultNoti.do", method = RequestMethod.POST)
	public String addCtConsultNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CtConsultNotiVO ctConsultNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ctConsultNotiVO", ctConsultNotiVO);
			return "ct/ctConsultNotiRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ctConsultNotiVO.setRegId(loginVO.getUserId());
		ctConsultNotiVO.setUpdId(loginVO.getUserId());

		ctConsultNotiService.insertCtConsultNoti(ctConsultNotiVO);
		status.setComplete();
		return "forward:/ct/ctConsultNotiList.do";
	}

	/**
	 * 상담이력 통지 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ct/ctConsultNotiRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ct/updateCtConsultNotiView.do")
	public String updateCtConsultNotiView(@RequestParam("sel_consultNo") String consultNo, @RequestParam("sel_notiSeq") String notiSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CtConsultNotiVO vo = new CtConsultNotiVO();
		vo.setConsultNo(consultNo);
		vo.setNotiSeq(notiSeq);
		// 변수명은 CoC 에 따라 ctConsultNotiVO
		model.addAttribute(selectCtConsultNoti(vo, searchVO));
		return "ct/ctConsultNotiRegister";
	}

	/**
	 * 상담이력 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtConsultNotiVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ctConsultNotiVO") - 조회한 정보
	 * @exception Exception
	 */
	public CtConsultNotiVO selectCtConsultNoti(CtConsultNotiVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ctConsultNotiService.selectCtConsultNoti(vo);
	}

	/**
	 * 상담이력 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctConsultNotiList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ct/updateCtConsultNoti.do")
	public String updateCtConsultNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CtConsultNotiVO ctConsultNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ctConsultNotiVO", ctConsultNotiVO);
			return "ct/ctConsultNotiRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ctConsultNotiVO.setUpdId(loginVO.getUserId());

		ctConsultNotiService.updateCtConsultNoti(ctConsultNotiVO);
		status.setComplete();
		return "forward:/ct/ctConsultNotiList.do";
	}

	/**
	 * 상담이력 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctConsultNotiList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ct/deleteCtConsultNoti.do")
	public String deleteCtConsultNoti(CtConsultNotiVO ctConsultNotiVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CtConsultNoti : " + ctConsultNotiVO.getConsultNo());
		ctConsultNotiService.deleteCtConsultNoti(ctConsultNotiVO);
		status.setComplete();
		return "forward:/ct/ctConsultNotiList.do";
	}

}
