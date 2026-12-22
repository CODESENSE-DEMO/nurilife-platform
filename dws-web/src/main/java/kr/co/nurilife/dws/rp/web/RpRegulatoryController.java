package kr.co.nurilife.dws.rp.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.rp.service.RpRegulatoryService;
import kr.co.nurilife.dws.rp.service.RpRegulatoryVO;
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
 * @Class Name : RpRegulatoryController.java
 * @Description : 감독보고 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.17     권혁진         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (권혁진)
 * @since 2017.01.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RpRegulatoryController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RpRegulatoryController.class);

	/** RpRegulatoryService */
	@Resource(name = "rpRegulatoryService")
	private RpRegulatoryService rpRegulatoryService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 감독보고 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rp/rpRegulatory/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rp/rpRegulatory/list.do")
	public String retrieveRpRegulatoryList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rpRegulatoryService.retrieveRpRegulatoryList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rpRegulatoryService.retrieveRpRegulatoryListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rp/rpRegulatory/list";
	}

	/**
	 * 감독보고 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rp/rpRegulatory/form"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpRegulatory/form.do")
	public String addRpRegulatoryView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rpRegulatoryVO", new RpRegulatoryVO());
		return "rp/rpRegulatory/form";
	}

	/**
	 * 감독보고을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rp/rpRegulatory/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rp/rpRegulatory/regist.do", method = RequestMethod.POST)
	public String addRpRegulatory(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RpRegulatoryVO rpRegulatoryVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rpRegulatoryVO", rpRegulatoryVO);
			return "rp/rpRegulatory/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rpRegulatoryVO.setRegId(loginVO.getUserId());
		rpRegulatoryVO.setUpdId(loginVO.getUserId());

		rpRegulatoryService.registRpRegulatory(rpRegulatoryVO);
		status.setComplete();
		return "forward:/rp/rpRegulatory/list.do";
	}

	/**
	 * 감독보고 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rp/rpRegulatory/form"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpRegulatory/detail.do")
	public String updateRpRegulatoryView(@RequestParam("sel_regReportNo") String regReportNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RpRegulatoryVO vo = new RpRegulatoryVO();
		vo.setRegReportNo(regReportNo);
		// 변수명은 CoC 에 따라 rpRegulatoryVO
		model.addAttribute(retrieveRpRegulatory(vo, searchVO));
		return "rp/rpRegulatory/form";
	}

	/**
	 * 감독보고을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RpRegulatoryVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rpRegulatoryVO") - 조회한 정보
	 * @exception Exception
	 */
	public RpRegulatoryVO retrieveRpRegulatory(RpRegulatoryVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rpRegulatoryService.retrieveRpRegulatory(vo);
	}

	/**
	 * 감독보고을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rp/rpRegulatory/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpRegulatory/modify.do")
	public String updateRpRegulatory(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RpRegulatoryVO rpRegulatoryVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rpRegulatoryVO", rpRegulatoryVO);
			return "rp/rpRegulatory/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rpRegulatoryVO.setUpdId(loginVO.getUserId());

		rpRegulatoryService.modifyRpRegulatory(rpRegulatoryVO);
		status.setComplete();
		return "forward:/rp/rpRegulatory/list.do";
	}

	/**
	 * 감독보고을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rp/rpRegulatory/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpRegulatory/remove.do")
	public String deleteRpRegulatory(RpRegulatoryVO rpRegulatoryVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RpRegulatory : " + rpRegulatoryVO.getRegReportNo());
		rpRegulatoryService.removeRpRegulatory(rpRegulatoryVO);
		status.setComplete();
		return "forward:/rp/rpRegulatory/list.do";
	}

}
