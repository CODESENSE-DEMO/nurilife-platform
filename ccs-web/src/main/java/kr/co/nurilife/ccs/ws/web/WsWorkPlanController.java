package kr.co.nurilife.ccs.ws.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.ws.service.WsWorkPlanService;
import kr.co.nurilife.ccs.ws.service.WsWorkPlanVO;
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
 * @Class Name : WsWorkPlanController.java
 * @Description : 근무계획 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.28     권혁진         최초생성
 * @ 2017.08.08     조은비         CSR-2017-0614 신규 상품 대응
 * @ 2020.03.28     이정민         CSR-2020-0757 금감원 지적사항 반영
 * @ 2024.11.08     김성훈         CSR-2024-0199 개인정보 마스킹 적용
 *
 * @author 누리생명 콜센터시스템 개발팀 (권혁진)
 * @since 2013.09.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class WsWorkPlanController {

	private static final Logger LOGGER = LoggerFactory.getLogger(WsWorkPlanController.class);

	/** WsWorkPlanService */
	@Resource(name = "wsWorkPlanService")
	private WsWorkPlanService wsWorkPlanService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 근무계획 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ws/wsWorkPlanList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ws/wsWorkPlanList.do")
	public String selectWsWorkPlanList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = wsWorkPlanService.selectWsWorkPlanList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = wsWorkPlanService.selectWsWorkPlanListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ws/wsWorkPlanList";
	}

	/**
	 * 근무계획 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ws/wsWorkPlanRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ws/addWsWorkPlanView.do")
	public String addWsWorkPlanView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("wsWorkPlanVO", new WsWorkPlanVO());
		return "ws/wsWorkPlanRegister";
	}

	/**
	 * 근무계획을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ws/wsWorkPlanList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ws/addWsWorkPlan.do", method = RequestMethod.POST)
	public String addWsWorkPlan(@ModelAttribute("searchVO") CmmDefaultVO searchVO, WsWorkPlanVO wsWorkPlanVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("wsWorkPlanVO", wsWorkPlanVO);
			return "ws/wsWorkPlanRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		wsWorkPlanVO.setRegId(loginVO.getUserId());
		wsWorkPlanVO.setUpdId(loginVO.getUserId());

		wsWorkPlanService.insertWsWorkPlan(wsWorkPlanVO);
		status.setComplete();
		return "forward:/ws/wsWorkPlanList.do";
	}

	/**
	 * 근무계획 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ws/wsWorkPlanRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ws/updateWsWorkPlanView.do")
	public String updateWsWorkPlanView(@RequestParam("sel_workPlanNo") String workPlanNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		WsWorkPlanVO vo = new WsWorkPlanVO();
		vo.setWorkPlanNo(workPlanNo);
		// 변수명은 CoC 에 따라 wsWorkPlanVO
		model.addAttribute(selectWsWorkPlan(vo, searchVO));
		return "ws/wsWorkPlanRegister";
	}

	/**
	 * 근무계획을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsWorkPlanVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("wsWorkPlanVO") - 조회한 정보
	 * @exception Exception
	 */
	public WsWorkPlanVO selectWsWorkPlan(WsWorkPlanVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return wsWorkPlanService.selectWsWorkPlan(vo);
	}

	/**
	 * 근무계획을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ws/wsWorkPlanList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ws/updateWsWorkPlan.do")
	public String updateWsWorkPlan(@ModelAttribute("searchVO") CmmDefaultVO searchVO, WsWorkPlanVO wsWorkPlanVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("wsWorkPlanVO", wsWorkPlanVO);
			return "ws/wsWorkPlanRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		wsWorkPlanVO.setUpdId(loginVO.getUserId());

		wsWorkPlanService.updateWsWorkPlan(wsWorkPlanVO);
		status.setComplete();
		return "forward:/ws/wsWorkPlanList.do";
	}

	/**
	 * 근무계획을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ws/wsWorkPlanList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ws/deleteWsWorkPlan.do")
	public String deleteWsWorkPlan(WsWorkPlanVO wsWorkPlanVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete WsWorkPlan : " + wsWorkPlanVO.getWorkPlanNo());
		wsWorkPlanService.deleteWsWorkPlan(wsWorkPlanVO);
		status.setComplete();
		return "forward:/ws/wsWorkPlanList.do";
	}

}
