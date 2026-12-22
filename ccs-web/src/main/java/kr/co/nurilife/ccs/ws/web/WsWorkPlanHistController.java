package kr.co.nurilife.ccs.ws.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.ws.service.WsWorkPlanHistService;
import kr.co.nurilife.ccs.ws.service.WsWorkPlanHistVO;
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
 * @Class Name : WsWorkPlanHistController.java
 * @Description : 근무계획 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.14     강민호         최초생성
 * @ 2021.06.19     한승우         CSR-2021-0546 예외처리 보완
 * @ 2023.04.18     오지은         CSR-2023-0058 금감원 지적사항 반영
 * @ 2023.10.04     강민호         CSR-2023-0638 운영 오류 수정
 * @ 2024.02.01     서준호         CSR-2024-0654 권한 체크 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (강민호)
 * @since 2013.09.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class WsWorkPlanHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(WsWorkPlanHistController.class);

	/** WsWorkPlanHistService */
	@Resource(name = "wsWorkPlanHistService")
	private WsWorkPlanHistService wsWorkPlanHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 근무계획 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ws/wsWorkPlanHistList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ws/wsWorkPlanHistList.do")
	public String selectWsWorkPlanHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = wsWorkPlanHistService.selectWsWorkPlanHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = wsWorkPlanHistService.selectWsWorkPlanHistListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ws/wsWorkPlanHistList";
	}

	/**
	 * 근무계획 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ws/wsWorkPlanHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ws/addWsWorkPlanHistView.do")
	public String addWsWorkPlanHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("wsWorkPlanHistVO", new WsWorkPlanHistVO());
		return "ws/wsWorkPlanHistRegister";
	}

	/**
	 * 근무계획 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ws/wsWorkPlanHistList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ws/addWsWorkPlanHist.do", method = RequestMethod.POST)
	public String addWsWorkPlanHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, WsWorkPlanHistVO wsWorkPlanHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("wsWorkPlanHistVO", wsWorkPlanHistVO);
			return "ws/wsWorkPlanHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		wsWorkPlanHistVO.setRegId(loginVO.getUserId());
		wsWorkPlanHistVO.setUpdId(loginVO.getUserId());

		wsWorkPlanHistService.insertWsWorkPlanHist(wsWorkPlanHistVO);
		status.setComplete();
		return "forward:/ws/wsWorkPlanHistList.do";
	}

	/**
	 * 근무계획 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ws/wsWorkPlanHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ws/updateWsWorkPlanHistView.do")
	public String updateWsWorkPlanHistView(@RequestParam("sel_workPlanNo") String workPlanNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		WsWorkPlanHistVO vo = new WsWorkPlanHistVO();
		vo.setWorkPlanNo(workPlanNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 wsWorkPlanHistVO
		model.addAttribute(selectWsWorkPlanHist(vo, searchVO));
		return "ws/wsWorkPlanHistRegister";
	}

	/**
	 * 근무계획 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsWorkPlanHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("wsWorkPlanHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public WsWorkPlanHistVO selectWsWorkPlanHist(WsWorkPlanHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return wsWorkPlanHistService.selectWsWorkPlanHist(vo);
	}

	/**
	 * 근무계획 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ws/wsWorkPlanHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ws/updateWsWorkPlanHist.do")
	public String updateWsWorkPlanHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, WsWorkPlanHistVO wsWorkPlanHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("wsWorkPlanHistVO", wsWorkPlanHistVO);
			return "ws/wsWorkPlanHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		wsWorkPlanHistVO.setUpdId(loginVO.getUserId());

		wsWorkPlanHistService.updateWsWorkPlanHist(wsWorkPlanHistVO);
		status.setComplete();
		return "forward:/ws/wsWorkPlanHistList.do";
	}

	/**
	 * 근무계획 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ws/wsWorkPlanHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ws/deleteWsWorkPlanHist.do")
	public String deleteWsWorkPlanHist(WsWorkPlanHistVO wsWorkPlanHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete WsWorkPlanHist : " + wsWorkPlanHistVO.getWorkPlanNo());
		wsWorkPlanHistService.deleteWsWorkPlanHist(wsWorkPlanHistVO);
		status.setComplete();
		return "forward:/ws/wsWorkPlanHistList.do";
	}

}
