package kr.co.nurilife.ccs.ws.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.ws.service.WsForecastHistService;
import kr.co.nurilife.ccs.ws.service.WsForecastHistVO;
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
 * @Class Name : WsForecastHistController.java
 * @Description : 콜예측 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.11     오지은         최초생성
 * @ 2019.07.26     박지영         CSR-2019-0633 불필요 로그 정리
 * @ 2022.12.24     강민호         CSR-2022-0055 상품 개정 반영
 * @ 2023.08.10     임재현         CSR-2023-0161 정렬순서 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (오지은)
 * @since 2013.09.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class WsForecastHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(WsForecastHistController.class);

	/** WsForecastHistService */
	@Resource(name = "wsForecastHistService")
	private WsForecastHistService wsForecastHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 콜예측 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ws/wsForecastHistList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ws/wsForecastHistList.do")
	public String selectWsForecastHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = wsForecastHistService.selectWsForecastHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = wsForecastHistService.selectWsForecastHistListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ws/wsForecastHistList";
	}

	/**
	 * 콜예측 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ws/wsForecastHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ws/addWsForecastHistView.do")
	public String addWsForecastHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("wsForecastHistVO", new WsForecastHistVO());
		return "ws/wsForecastHistRegister";
	}

	/**
	 * 콜예측 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ws/wsForecastHistList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ws/addWsForecastHist.do", method = RequestMethod.POST)
	public String addWsForecastHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, WsForecastHistVO wsForecastHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("wsForecastHistVO", wsForecastHistVO);
			return "ws/wsForecastHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		wsForecastHistVO.setRegId(loginVO.getUserId());
		wsForecastHistVO.setUpdId(loginVO.getUserId());

		wsForecastHistService.insertWsForecastHist(wsForecastHistVO);
		status.setComplete();
		return "forward:/ws/wsForecastHistList.do";
	}

	/**
	 * 콜예측 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ws/wsForecastHistRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ws/updateWsForecastHistView.do")
	public String updateWsForecastHistView(@RequestParam("sel_forecastNo") String forecastNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		WsForecastHistVO vo = new WsForecastHistVO();
		vo.setForecastNo(forecastNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 wsForecastHistVO
		model.addAttribute(selectWsForecastHist(vo, searchVO));
		return "ws/wsForecastHistRegister";
	}

	/**
	 * 콜예측 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsForecastHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("wsForecastHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public WsForecastHistVO selectWsForecastHist(WsForecastHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return wsForecastHistService.selectWsForecastHist(vo);
	}

	/**
	 * 콜예측 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ws/wsForecastHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ws/updateWsForecastHist.do")
	public String updateWsForecastHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, WsForecastHistVO wsForecastHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("wsForecastHistVO", wsForecastHistVO);
			return "ws/wsForecastHistRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		wsForecastHistVO.setUpdId(loginVO.getUserId());

		wsForecastHistService.updateWsForecastHist(wsForecastHistVO);
		status.setComplete();
		return "forward:/ws/wsForecastHistList.do";
	}

	/**
	 * 콜예측 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ws/wsForecastHistList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ws/deleteWsForecastHist.do")
	public String deleteWsForecastHist(WsForecastHistVO wsForecastHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete WsForecastHist : " + wsForecastHistVO.getForecastNo());
		wsForecastHistService.deleteWsForecastHist(wsForecastHistVO);
		status.setComplete();
		return "forward:/ws/wsForecastHistList.do";
	}

}
