package kr.co.nurilife.ccs.ws.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.ccs.ws.service.WsForecastCrctService;
import kr.co.nurilife.ccs.ws.service.WsForecastCrctVO;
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
 * @Class Name : WsForecastCrctController.java
 * @Description : 콜예측 정정 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.17     조은비         최초생성
 * @ 2014.02.01     최동욱         CSR-2014-0338 정렬순서 변경
 * @ 2017.07.28     조은비         CSR-2017-0735 정렬순서 변경
 * @ 2024.01.06     임재현         CSR-2024-0897 차세대 전환 대응
 *
 * @author 누리생명 콜센터시스템 개발팀 (조은비)
 * @since 2013.09.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class WsForecastCrctController {

	private static final Logger LOGGER = LoggerFactory.getLogger(WsForecastCrctController.class);

	/** WsForecastCrctService */
	@Resource(name = "wsForecastCrctService")
	private WsForecastCrctService wsForecastCrctService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 콜예측 정정 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ws/wsForecastCrctList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ws/wsForecastCrctList.do")
	public String selectWsForecastCrctList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = wsForecastCrctService.selectWsForecastCrctList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = wsForecastCrctService.selectWsForecastCrctListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ws/wsForecastCrctList";
	}

	/**
	 * 콜예측 정정 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ws/wsForecastCrctRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ws/addWsForecastCrctView.do")
	public String addWsForecastCrctView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("wsForecastCrctVO", new WsForecastCrctVO());
		return "ws/wsForecastCrctRegister";
	}

	/**
	 * 콜예측 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ws/wsForecastCrctList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ws/addWsForecastCrct.do", method = RequestMethod.POST)
	public String addWsForecastCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, WsForecastCrctVO wsForecastCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("wsForecastCrctVO", wsForecastCrctVO);
			return "ws/wsForecastCrctRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		wsForecastCrctVO.setRegId(loginVO.getUserId());
		wsForecastCrctVO.setUpdId(loginVO.getUserId());

		wsForecastCrctService.insertWsForecastCrct(wsForecastCrctVO);
		status.setComplete();
		return "forward:/ws/wsForecastCrctList.do";
	}

	/**
	 * 콜예측 정정 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ws/wsForecastCrctRegister"
	 * @exception Exception
	 */
	@RequestMapping("/ws/updateWsForecastCrctView.do")
	public String updateWsForecastCrctView(@RequestParam("sel_forecastNo") String forecastNo, @RequestParam("sel_crctSeq") String crctSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		WsForecastCrctVO vo = new WsForecastCrctVO();
		vo.setForecastNo(forecastNo);
		vo.setCrctSeq(crctSeq);
		// 변수명은 CoC 에 따라 wsForecastCrctVO
		model.addAttribute(selectWsForecastCrct(vo, searchVO));
		return "ws/wsForecastCrctRegister";
	}

	/**
	 * 콜예측 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsForecastCrctVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("wsForecastCrctVO") - 조회한 정보
	 * @exception Exception
	 */
	public WsForecastCrctVO selectWsForecastCrct(WsForecastCrctVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return wsForecastCrctService.selectWsForecastCrct(vo);
	}

	/**
	 * 콜예측 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ws/wsForecastCrctList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ws/updateWsForecastCrct.do")
	public String updateWsForecastCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, WsForecastCrctVO wsForecastCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("wsForecastCrctVO", wsForecastCrctVO);
			return "ws/wsForecastCrctRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		wsForecastCrctVO.setUpdId(loginVO.getUserId());

		wsForecastCrctService.updateWsForecastCrct(wsForecastCrctVO);
		status.setComplete();
		return "forward:/ws/wsForecastCrctList.do";
	}

	/**
	 * 콜예측 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ws/wsForecastCrctList.do"
	 * @exception Exception
	 */
	@RequestMapping("/ws/deleteWsForecastCrct.do")
	public String deleteWsForecastCrct(WsForecastCrctVO wsForecastCrctVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete WsForecastCrct : " + wsForecastCrctVO.getForecastNo());
		wsForecastCrctService.deleteWsForecastCrct(wsForecastCrctVO);
		status.setComplete();
		return "forward:/ws/wsForecastCrctList.do";
	}

}
