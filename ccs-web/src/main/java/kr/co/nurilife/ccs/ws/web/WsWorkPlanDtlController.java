package kr.co.nurilife.ccs.ws.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.ws.service.WsWorkPlanDtlService;
import kr.co.nurilife.ccs.ws.service.WsWorkPlanDtlVO;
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
 * @Class Name : WsWorkPlanDtlController.java
 * @Description : 근무계획 상세 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.15     장혜린         최초생성
 * @ 2024.04.17     이정민         CSR-2024-0344 운영 오류 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (장혜린)
 * @since 2013.09.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class WsWorkPlanDtlController {

	private static final Logger LOGGER = LoggerFactory.getLogger(WsWorkPlanDtlController.class);

	/** WsWorkPlanDtlService */
	@Resource(name = "wsWorkPlanDtlService")
	private WsWorkPlanDtlService wsWorkPlanDtlService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 근무계획 상세 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ws/wsWorkPlanDtlList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ws/wsWorkPlanDtlList.do")
	public String selectWsWorkPlanDtlList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = wsWorkPlanDtlService.selectWsWorkPlanDtlList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = wsWorkPlanDtlService.selectWsWorkPlanDtlListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ws/wsWorkPlanDtlList";
	}

	/**
	 * 근무계획 상세 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ws/wsWorkPlanDtlRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ws/addWsWorkPlanDtlView.do")
	public String addWsWorkPlanDtlView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("wsWorkPlanDtlVO", new WsWorkPlanDtlVO());
		return "ws/wsWorkPlanDtlRegister";
	}

	/**
	 * 근무계획 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ws/wsWorkPlanDtlList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ws/addWsWorkPlanDtl.do", method = RequestMethod.POST)
	public String addWsWorkPlanDtl(@ModelAttribute("searchVO") CmmDefaultVO searchVO, WsWorkPlanDtlVO wsWorkPlanDtlVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("wsWorkPlanDtlVO", wsWorkPlanDtlVO);
			return "ws/wsWorkPlanDtlRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		wsWorkPlanDtlVO.setRegId(loginVO.getUserId());
		wsWorkPlanDtlVO.setUpdId(loginVO.getUserId());

		wsWorkPlanDtlService.insertWsWorkPlanDtl(wsWorkPlanDtlVO);
		status.setComplete();
		return "forward:/ws/wsWorkPlanDtlList.do";
	}

	/**
	 * 근무계획 상세 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ws/wsWorkPlanDtlRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ws/updateWsWorkPlanDtlView.do")
	public String updateWsWorkPlanDtlView(@RequestParam("sel_workPlanNo") String workPlanNo, @RequestParam("sel_dtlSeq") String dtlSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		WsWorkPlanDtlVO vo = new WsWorkPlanDtlVO();
		vo.setWorkPlanNo(workPlanNo);
		vo.setDtlSeq(dtlSeq);
		// 변수명은 CoC 에 따라 wsWorkPlanDtlVO
		model.addAttribute(selectWsWorkPlanDtl(vo, searchVO));
		return "ws/wsWorkPlanDtlRegister";
	}

	/**
	 * 근무계획 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsWorkPlanDtlVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("wsWorkPlanDtlVO") - 조회한 정보
	 * @exception Exception
	 */
	public WsWorkPlanDtlVO selectWsWorkPlanDtl(WsWorkPlanDtlVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return wsWorkPlanDtlService.selectWsWorkPlanDtl(vo);
	}

	/**
	 * 근무계획 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ws/wsWorkPlanDtlList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ws/updateWsWorkPlanDtl.do")
	public String updateWsWorkPlanDtl(@ModelAttribute("searchVO") CmmDefaultVO searchVO, WsWorkPlanDtlVO wsWorkPlanDtlVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("wsWorkPlanDtlVO", wsWorkPlanDtlVO);
			return "ws/wsWorkPlanDtlRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		wsWorkPlanDtlVO.setUpdId(loginVO.getUserId());

		wsWorkPlanDtlService.updateWsWorkPlanDtl(wsWorkPlanDtlVO);
		status.setComplete();
		return "forward:/ws/wsWorkPlanDtlList.do";
	}

	/**
	 * 근무계획 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ws/wsWorkPlanDtlList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ws/deleteWsWorkPlanDtl.do")
	public String deleteWsWorkPlanDtl(WsWorkPlanDtlVO wsWorkPlanDtlVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete WsWorkPlanDtl : " + wsWorkPlanDtlVO.getWorkPlanNo());
		wsWorkPlanDtlService.deleteWsWorkPlanDtl(wsWorkPlanDtlVO);
		status.setComplete();
		return "forward:/ws/wsWorkPlanDtlList.do";
	}

}
