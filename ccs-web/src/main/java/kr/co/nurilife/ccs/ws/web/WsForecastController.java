package kr.co.nurilife.ccs.ws.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.ws.service.WsForecastService;
import kr.co.nurilife.ccs.ws.service.WsForecastVO;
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
 * @Class Name : WsForecastController.java
 * @Description : 콜예측 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.09     정수진         최초생성
 * @ 2020.10.02     서준호         CSR-2020-0787 화면 항목 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (정수진)
 * @since 2013.09.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class WsForecastController {

	private static final Logger LOGGER = LoggerFactory.getLogger(WsForecastController.class);

	/** WsForecastService */
	@Resource(name = "wsForecastService")
	private WsForecastService wsForecastService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 콜예측 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ws/wsForecastList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ws/wsForecastList.do")
	public String selectWsForecastList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = wsForecastService.selectWsForecastList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = wsForecastService.selectWsForecastListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ws/wsForecastList";
	}

	/**
	 * 콜예측 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ws/wsForecastRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ws/addWsForecastView.do")
	public String addWsForecastView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("wsForecastVO", new WsForecastVO());
		return "ws/wsForecastRegister";
	}

	/**
	 * 콜예측을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ws/wsForecastList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ws/addWsForecast.do", method = RequestMethod.POST)
	public String addWsForecast(@ModelAttribute("searchVO") CmmDefaultVO searchVO, WsForecastVO wsForecastVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("wsForecastVO", wsForecastVO);
			return "ws/wsForecastRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		wsForecastVO.setRegId(loginVO.getUserId());
		wsForecastVO.setUpdId(loginVO.getUserId());

		wsForecastService.insertWsForecast(wsForecastVO);
		status.setComplete();
		return "forward:/ws/wsForecastList.do";
	}

	/**
	 * 콜예측 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ws/wsForecastRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ws/updateWsForecastView.do")
	public String updateWsForecastView(@RequestParam("sel_forecastNo") String forecastNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		WsForecastVO vo = new WsForecastVO();
		vo.setForecastNo(forecastNo);
		// 변수명은 CoC 에 따라 wsForecastVO
		model.addAttribute(selectWsForecast(vo, searchVO));
		return "ws/wsForecastRegister";
	}

	/**
	 * 콜예측을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsForecastVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("wsForecastVO") - 조회한 정보
	 * @exception Exception
	 */
	public WsForecastVO selectWsForecast(WsForecastVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return wsForecastService.selectWsForecast(vo);
	}

	/**
	 * 콜예측을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ws/wsForecastList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ws/updateWsForecast.do")
	public String updateWsForecast(@ModelAttribute("searchVO") CmmDefaultVO searchVO, WsForecastVO wsForecastVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("wsForecastVO", wsForecastVO);
			return "ws/wsForecastRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		wsForecastVO.setUpdId(loginVO.getUserId());

		wsForecastService.updateWsForecast(wsForecastVO);
		status.setComplete();
		return "forward:/ws/wsForecastList.do";
	}

	/**
	 * 콜예측을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ws/wsForecastList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ws/deleteWsForecast.do")
	public String deleteWsForecast(WsForecastVO wsForecastVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete WsForecast : " + wsForecastVO.getForecastNo());
		wsForecastService.deleteWsForecast(wsForecastVO);
		status.setComplete();
		return "forward:/ws/wsForecastList.do";
	}

}
