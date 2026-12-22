package kr.co.nurilife.dws.rp.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.rp.service.RpReportService;
import kr.co.nurilife.dws.rp.service.RpReportVO;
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
 * @Class Name : RpReportController.java
 * @Description : 정형보고서 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.14     장혜린         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (장혜린)
 * @since 2017.01.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RpReportController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RpReportController.class);

	/** RpReportService */
	@Resource(name = "rpReportService")
	private RpReportService rpReportService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 정형보고서 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rp/rpReport/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rp/rpReport/list.do")
	public String retrieveRpReportList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rpReportService.retrieveRpReportList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rpReportService.retrieveRpReportListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rp/rpReport/list";
	}

	/**
	 * 정형보고서 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rp/rpReport/form"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpReport/form.do")
	public String addRpReportView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rpReportVO", new RpReportVO());
		return "rp/rpReport/form";
	}

	/**
	 * 정형보고서을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rp/rpReport/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rp/rpReport/regist.do", method = RequestMethod.POST)
	public String addRpReport(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RpReportVO rpReportVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rpReportVO", rpReportVO);
			return "rp/rpReport/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rpReportVO.setRegId(loginVO.getUserId());
		rpReportVO.setUpdId(loginVO.getUserId());

		rpReportService.registRpReport(rpReportVO);
		status.setComplete();
		return "forward:/rp/rpReport/list.do";
	}

	/**
	 * 정형보고서 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rp/rpReport/form"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpReport/detail.do")
	public String updateRpReportView(@RequestParam("sel_reportNo") String reportNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RpReportVO vo = new RpReportVO();
		vo.setReportNo(reportNo);
		// 변수명은 CoC 에 따라 rpReportVO
		model.addAttribute(retrieveRpReport(vo, searchVO));
		return "rp/rpReport/form";
	}

	/**
	 * 정형보고서을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RpReportVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rpReportVO") - 조회한 정보
	 * @exception Exception
	 */
	public RpReportVO retrieveRpReport(RpReportVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rpReportService.retrieveRpReport(vo);
	}

	/**
	 * 정형보고서을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rp/rpReport/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpReport/modify.do")
	public String updateRpReport(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RpReportVO rpReportVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rpReportVO", rpReportVO);
			return "rp/rpReport/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rpReportVO.setUpdId(loginVO.getUserId());

		rpReportService.modifyRpReport(rpReportVO);
		status.setComplete();
		return "forward:/rp/rpReport/list.do";
	}

	/**
	 * 정형보고서을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rp/rpReport/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpReport/remove.do")
	public String deleteRpReport(RpReportVO rpReportVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RpReport : " + rpReportVO.getReportNo());
		rpReportService.removeRpReport(rpReportVO);
		status.setComplete();
		return "forward:/rp/rpReport/list.do";
	}

}
