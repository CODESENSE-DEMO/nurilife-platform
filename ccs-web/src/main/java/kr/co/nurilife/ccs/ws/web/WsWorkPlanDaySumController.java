package kr.co.nurilife.ccs.ws.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.ws.service.WsWorkPlanDaySumService;
import kr.co.nurilife.ccs.ws.service.WsWorkPlanDaySumVO;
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
 * @Class Name : WsWorkPlanDaySumController.java
 * @Description : 근무계획 일집계 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.03     박지영         최초생성
 * @ 2023.01.02     오지은         CSR-2023-0760 컬럼 추가에 따른 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (박지영)
 * @since 2013.09.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class WsWorkPlanDaySumController {

	private static final Logger LOGGER = LoggerFactory.getLogger(WsWorkPlanDaySumController.class);

	/** WsWorkPlanDaySumService */
	@Resource(name = "wsWorkPlanDaySumService")
	private WsWorkPlanDaySumService wsWorkPlanDaySumService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 근무계획 일집계 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ws/wsWorkPlanDaySumList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ws/wsWorkPlanDaySumList.do")
	public String selectWsWorkPlanDaySumList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = wsWorkPlanDaySumService.selectWsWorkPlanDaySumList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = wsWorkPlanDaySumService.selectWsWorkPlanDaySumListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ws/wsWorkPlanDaySumList";
	}

	/**
	 * 근무계획 일집계 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ws/wsWorkPlanDaySumRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ws/addWsWorkPlanDaySumView.do")
	public String addWsWorkPlanDaySumView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("wsWorkPlanDaySumVO", new WsWorkPlanDaySumVO());
		return "ws/wsWorkPlanDaySumRegister";
	}

	/**
	 * 근무계획 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ws/wsWorkPlanDaySumList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ws/addWsWorkPlanDaySum.do", method = RequestMethod.POST)
	public String addWsWorkPlanDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, WsWorkPlanDaySumVO wsWorkPlanDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("wsWorkPlanDaySumVO", wsWorkPlanDaySumVO);
			return "ws/wsWorkPlanDaySumRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		wsWorkPlanDaySumVO.setRegId(loginVO.getUserId());
		wsWorkPlanDaySumVO.setUpdId(loginVO.getUserId());

		wsWorkPlanDaySumService.insertWsWorkPlanDaySum(wsWorkPlanDaySumVO);
		status.setComplete();
		return "forward:/ws/wsWorkPlanDaySumList.do";
	}

	/**
	 * 근무계획 일집계 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ws/wsWorkPlanDaySumRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ws/updateWsWorkPlanDaySumView.do")
	public String updateWsWorkPlanDaySumView(@RequestParam("sel_sumDt") String sumDt, @RequestParam("sel_sumOrgCd") String sumOrgCd, @RequestParam("sel_shiftCd") String shiftCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		WsWorkPlanDaySumVO vo = new WsWorkPlanDaySumVO();
		vo.setSumDt(sumDt);
		vo.setSumOrgCd(sumOrgCd);
		vo.setShiftCd(shiftCd);
		// 변수명은 CoC 에 따라 wsWorkPlanDaySumVO
		model.addAttribute(selectWsWorkPlanDaySum(vo, searchVO));
		return "ws/wsWorkPlanDaySumRegister";
	}

	/**
	 * 근무계획 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsWorkPlanDaySumVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("wsWorkPlanDaySumVO") - 조회한 정보
	 * @exception Exception
	 */
	public WsWorkPlanDaySumVO selectWsWorkPlanDaySum(WsWorkPlanDaySumVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return wsWorkPlanDaySumService.selectWsWorkPlanDaySum(vo);
	}

	/**
	 * 근무계획 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ws/wsWorkPlanDaySumList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ws/updateWsWorkPlanDaySum.do")
	public String updateWsWorkPlanDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, WsWorkPlanDaySumVO wsWorkPlanDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("wsWorkPlanDaySumVO", wsWorkPlanDaySumVO);
			return "ws/wsWorkPlanDaySumRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		wsWorkPlanDaySumVO.setUpdId(loginVO.getUserId());

		wsWorkPlanDaySumService.updateWsWorkPlanDaySum(wsWorkPlanDaySumVO);
		status.setComplete();
		return "forward:/ws/wsWorkPlanDaySumList.do";
	}

	/**
	 * 근무계획 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ws/wsWorkPlanDaySumList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ws/deleteWsWorkPlanDaySum.do")
	public String deleteWsWorkPlanDaySum(WsWorkPlanDaySumVO wsWorkPlanDaySumVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete WsWorkPlanDaySum : " + wsWorkPlanDaySumVO.getSumDt());
		wsWorkPlanDaySumService.deleteWsWorkPlanDaySum(wsWorkPlanDaySumVO);
		status.setComplete();
		return "forward:/ws/wsWorkPlanDaySumList.do";
	}

}
