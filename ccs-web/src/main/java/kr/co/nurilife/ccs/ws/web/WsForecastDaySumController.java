package kr.co.nurilife.ccs.ws.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.ws.service.WsForecastDaySumService;
import kr.co.nurilife.ccs.ws.service.WsForecastDaySumVO;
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
 * @Class Name : WsForecastDaySumController.java
 * @Description : 콜예측 일집계 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.16     최동욱         최초생성
 * @ 2014.03.24     박지영         CSR-2014-0562 운영 오류 수정
 * @ 2017.08.16     오지은         CSR-2017-0240 조회조건 추가
 * @ 2018.02.18     최동욱         CSR-2018-0308 화면 항목 변경
 * @ 2018.07.06     윤태식         CSR-2018-0457 정렬순서 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (최동욱)
 * @since 2013.09.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class WsForecastDaySumController {

	private static final Logger LOGGER = LoggerFactory.getLogger(WsForecastDaySumController.class);

	/** WsForecastDaySumService */
	@Resource(name = "wsForecastDaySumService")
	private WsForecastDaySumService wsForecastDaySumService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 콜예측 일집계 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ws/wsForecastDaySumList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ws/wsForecastDaySumList.do")
	public String selectWsForecastDaySumList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = wsForecastDaySumService.selectWsForecastDaySumList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = wsForecastDaySumService.selectWsForecastDaySumListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ws/wsForecastDaySumList";
	}

	/**
	 * 콜예측 일집계 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ws/wsForecastDaySumRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ws/addWsForecastDaySumView.do")
	public String addWsForecastDaySumView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("wsForecastDaySumVO", new WsForecastDaySumVO());
		return "ws/wsForecastDaySumRegister";
	}

	/**
	 * 콜예측 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ws/wsForecastDaySumList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ws/addWsForecastDaySum.do", method = RequestMethod.POST)
	public String addWsForecastDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, WsForecastDaySumVO wsForecastDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("wsForecastDaySumVO", wsForecastDaySumVO);
			return "ws/wsForecastDaySumRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		wsForecastDaySumVO.setRegId(loginVO.getUserId());
		wsForecastDaySumVO.setUpdId(loginVO.getUserId());

		wsForecastDaySumService.insertWsForecastDaySum(wsForecastDaySumVO);
		status.setComplete();
		return "forward:/ws/wsForecastDaySumList.do";
	}

	/**
	 * 콜예측 일집계 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ws/wsForecastDaySumRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ws/updateWsForecastDaySumView.do")
	public String updateWsForecastDaySumView(@RequestParam("sel_sumDt") String sumDt, @RequestParam("sel_sumOrgCd") String sumOrgCd, @RequestParam("sel_timeSlotCd") String timeSlotCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		WsForecastDaySumVO vo = new WsForecastDaySumVO();
		vo.setSumDt(sumDt);
		vo.setSumOrgCd(sumOrgCd);
		vo.setTimeSlotCd(timeSlotCd);
		// 변수명은 CoC 에 따라 wsForecastDaySumVO
		model.addAttribute(selectWsForecastDaySum(vo, searchVO));
		return "ws/wsForecastDaySumRegister";
	}

	/**
	 * 콜예측 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsForecastDaySumVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("wsForecastDaySumVO") - 조회한 정보
	 * @exception Exception
	 */
	public WsForecastDaySumVO selectWsForecastDaySum(WsForecastDaySumVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return wsForecastDaySumService.selectWsForecastDaySum(vo);
	}

	/**
	 * 콜예측 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ws/wsForecastDaySumList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ws/updateWsForecastDaySum.do")
	public String updateWsForecastDaySum(@ModelAttribute("searchVO") CmmDefaultVO searchVO, WsForecastDaySumVO wsForecastDaySumVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("wsForecastDaySumVO", wsForecastDaySumVO);
			return "ws/wsForecastDaySumRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		wsForecastDaySumVO.setUpdId(loginVO.getUserId());

		wsForecastDaySumService.updateWsForecastDaySum(wsForecastDaySumVO);
		status.setComplete();
		return "forward:/ws/wsForecastDaySumList.do";
	}

	/**
	 * 콜예측 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ws/wsForecastDaySumList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ws/deleteWsForecastDaySum.do")
	public String deleteWsForecastDaySum(WsForecastDaySumVO wsForecastDaySumVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete WsForecastDaySum : " + wsForecastDaySumVO.getSumDt());
		wsForecastDaySumService.deleteWsForecastDaySum(wsForecastDaySumVO);
		status.setComplete();
		return "forward:/ws/wsForecastDaySumList.do";
	}

}
