package kr.co.nurilife.ccs.ct.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.ct.service.CtJobRequestNotiService;
import kr.co.nurilife.ccs.ct.service.CtJobRequestNotiVO;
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
 * @Class Name : CtJobRequestNotiController.java
 * @Description : 업무의뢰 통지 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.14     윤태식         최초생성
 * @ 2023.12.21     서준호         CSR-2023-0181 화면 항목 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (윤태식)
 * @since 2013.09.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class CtJobRequestNotiController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CtJobRequestNotiController.class);

	/** CtJobRequestNotiService */
	@Resource(name = "ctJobRequestNotiService")
	private CtJobRequestNotiService ctJobRequestNotiService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 업무의뢰 통지 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ct/ctJobRequestNotiList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ct/ctJobRequestNotiList.do")
	public String selectCtJobRequestNotiList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ctJobRequestNotiService.selectCtJobRequestNotiList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ctJobRequestNotiService.selectCtJobRequestNotiListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ct/ctJobRequestNotiList";
	}

	/**
	 * 업무의뢰 통지 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ct/ctJobRequestNotiRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ct/addCtJobRequestNotiView.do")
	public String addCtJobRequestNotiView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ctJobRequestNotiVO", new CtJobRequestNotiVO());
		return "ct/ctJobRequestNotiRegister";
	}

	/**
	 * 업무의뢰 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctJobRequestNotiList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ct/addCtJobRequestNoti.do", method = RequestMethod.POST)
	public String addCtJobRequestNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CtJobRequestNotiVO ctJobRequestNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ctJobRequestNotiVO", ctJobRequestNotiVO);
			return "ct/ctJobRequestNotiRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ctJobRequestNotiVO.setRegId(loginVO.getUserId());
		ctJobRequestNotiVO.setUpdId(loginVO.getUserId());

		ctJobRequestNotiService.insertCtJobRequestNoti(ctJobRequestNotiVO);
		status.setComplete();
		return "forward:/ct/ctJobRequestNotiList.do";
	}

	/**
	 * 업무의뢰 통지 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ct/ctJobRequestNotiRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ct/updateCtJobRequestNotiView.do")
	public String updateCtJobRequestNotiView(@RequestParam("sel_jobReqNo") String jobReqNo, @RequestParam("sel_notiSeq") String notiSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		CtJobRequestNotiVO vo = new CtJobRequestNotiVO();
		vo.setJobReqNo(jobReqNo);
		vo.setNotiSeq(notiSeq);
		// 변수명은 CoC 에 따라 ctJobRequestNotiVO
		model.addAttribute(selectCtJobRequestNoti(vo, searchVO));
		return "ct/ctJobRequestNotiRegister";
	}

	/**
	 * 업무의뢰 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtJobRequestNotiVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ctJobRequestNotiVO") - 조회한 정보
	 * @exception Exception
	 */
	public CtJobRequestNotiVO selectCtJobRequestNoti(CtJobRequestNotiVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ctJobRequestNotiService.selectCtJobRequestNoti(vo);
	}

	/**
	 * 업무의뢰 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctJobRequestNotiList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ct/updateCtJobRequestNoti.do")
	public String updateCtJobRequestNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, CtJobRequestNotiVO ctJobRequestNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ctJobRequestNotiVO", ctJobRequestNotiVO);
			return "ct/ctJobRequestNotiRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ctJobRequestNotiVO.setUpdId(loginVO.getUserId());

		ctJobRequestNotiService.updateCtJobRequestNoti(ctJobRequestNotiVO);
		status.setComplete();
		return "forward:/ct/ctJobRequestNotiList.do";
	}

	/**
	 * 업무의뢰 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ct/ctJobRequestNotiList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ct/deleteCtJobRequestNoti.do")
	public String deleteCtJobRequestNoti(CtJobRequestNotiVO ctJobRequestNotiVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete CtJobRequestNoti : " + ctJobRequestNotiVO.getJobReqNo());
		ctJobRequestNotiService.deleteCtJobRequestNoti(ctJobRequestNotiVO);
		status.setComplete();
		return "forward:/ct/ctJobRequestNotiList.do";
	}

}
