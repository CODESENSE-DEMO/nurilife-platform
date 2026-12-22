package kr.co.nurilife.ccs.ws.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.ws.service.WsForecastMonClsService;
import kr.co.nurilife.ccs.ws.service.WsForecastMonClsVO;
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
 * @Class Name : WsForecastMonClsController.java
 * @Description : 콜예측 월마감 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.17     김성훈         최초생성
 * @ 2020.04.04     오지은         CSR-2020-0356 조회조건 추가
 * @ 2023.02.17     권혁진         CSR-2023-0777 페이징 오류 수정
 * @ 2023.10.13     강민호         CSR-2023-0451 불필요 로그 정리
 *
 * @author 누리생명 콜센터시스템 개발팀 (김성훈)
 * @since 2013.09.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class WsForecastMonClsController {

	private static final Logger LOGGER = LoggerFactory.getLogger(WsForecastMonClsController.class);

	/** WsForecastMonClsService */
	@Resource(name = "wsForecastMonClsService")
	private WsForecastMonClsService wsForecastMonClsService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 콜예측 월마감 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ws/wsForecastMonClsList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ws/wsForecastMonClsList.do")
	public String selectWsForecastMonClsList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = wsForecastMonClsService.selectWsForecastMonClsList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = wsForecastMonClsService.selectWsForecastMonClsListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ws/wsForecastMonClsList";
	}

	/**
	 * 콜예측 월마감 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ws/wsForecastMonClsRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ws/addWsForecastMonClsView.do")
	public String addWsForecastMonClsView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("wsForecastMonClsVO", new WsForecastMonClsVO());
		return "ws/wsForecastMonClsRegister";
	}

	/**
	 * 콜예측 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ws/wsForecastMonClsList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ws/addWsForecastMonCls.do", method = RequestMethod.POST)
	public String addWsForecastMonCls(@ModelAttribute("searchVO") CmmDefaultVO searchVO, WsForecastMonClsVO wsForecastMonClsVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("wsForecastMonClsVO", wsForecastMonClsVO);
			return "ws/wsForecastMonClsRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		wsForecastMonClsVO.setRegId(loginVO.getUserId());
		wsForecastMonClsVO.setUpdId(loginVO.getUserId());

		wsForecastMonClsService.insertWsForecastMonCls(wsForecastMonClsVO);
		status.setComplete();
		return "forward:/ws/wsForecastMonClsList.do";
	}

	/**
	 * 콜예측 월마감 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ws/wsForecastMonClsRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ws/updateWsForecastMonClsView.do")
	public String updateWsForecastMonClsView(@RequestParam("sel_closeYm") String closeYm, @RequestParam("sel_closeOrgCd") String closeOrgCd, @RequestParam("sel_timeSlotCd") String timeSlotCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		WsForecastMonClsVO vo = new WsForecastMonClsVO();
		vo.setCloseYm(closeYm);
		vo.setCloseOrgCd(closeOrgCd);
		vo.setTimeSlotCd(timeSlotCd);
		// 변수명은 CoC 에 따라 wsForecastMonClsVO
		model.addAttribute(selectWsForecastMonCls(vo, searchVO));
		return "ws/wsForecastMonClsRegister";
	}

	/**
	 * 콜예측 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsForecastMonClsVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("wsForecastMonClsVO") - 조회한 정보
	 * @exception Exception
	 */
	public WsForecastMonClsVO selectWsForecastMonCls(WsForecastMonClsVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return wsForecastMonClsService.selectWsForecastMonCls(vo);
	}

	/**
	 * 콜예측 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ws/wsForecastMonClsList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ws/updateWsForecastMonCls.do")
	public String updateWsForecastMonCls(@ModelAttribute("searchVO") CmmDefaultVO searchVO, WsForecastMonClsVO wsForecastMonClsVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("wsForecastMonClsVO", wsForecastMonClsVO);
			return "ws/wsForecastMonClsRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		wsForecastMonClsVO.setUpdId(loginVO.getUserId());

		wsForecastMonClsService.updateWsForecastMonCls(wsForecastMonClsVO);
		status.setComplete();
		return "forward:/ws/wsForecastMonClsList.do";
	}

	/**
	 * 콜예측 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ws/wsForecastMonClsList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ws/deleteWsForecastMonCls.do")
	public String deleteWsForecastMonCls(WsForecastMonClsVO wsForecastMonClsVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete WsForecastMonCls : " + wsForecastMonClsVO.getCloseYm());
		wsForecastMonClsService.deleteWsForecastMonCls(wsForecastMonClsVO);
		status.setComplete();
		return "forward:/ws/wsForecastMonClsList.do";
	}

}
