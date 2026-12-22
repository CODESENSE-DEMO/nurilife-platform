package kr.co.nurilife.dws.rp.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.dws.rp.service.RpRegulatoryHistService;
import kr.co.nurilife.dws.rp.service.RpRegulatoryHistVO;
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
 * @Class Name : RpRegulatoryHistController.java
 * @Description : 감독보고 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.17     임재현         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (임재현)
 * @since 2017.01.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class RpRegulatoryHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(RpRegulatoryHistController.class);

	/** RpRegulatoryHistService */
	@Resource(name = "rpRegulatoryHistService")
	private RpRegulatoryHistService rpRegulatoryHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 감독보고 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "rp/rpRegulatoryHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rp/rpRegulatoryHist/list.do")
	public String retrieveRpRegulatoryHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = rpRegulatoryHistService.retrieveRpRegulatoryHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = rpRegulatoryHistService.retrieveRpRegulatoryHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "rp/rpRegulatoryHist/list";
	}

	/**
	 * 감독보고 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rp/rpRegulatoryHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpRegulatoryHist/form.do")
	public String addRpRegulatoryHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("rpRegulatoryHistVO", new RpRegulatoryHistVO());
		return "rp/rpRegulatoryHist/form";
	}

	/**
	 * 감독보고 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rp/rpRegulatoryHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/rp/rpRegulatoryHist/regist.do", method = RequestMethod.POST)
	public String addRpRegulatoryHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RpRegulatoryHistVO rpRegulatoryHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rpRegulatoryHistVO", rpRegulatoryHistVO);
			return "rp/rpRegulatoryHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rpRegulatoryHistVO.setRegId(loginVO.getUserId());
		rpRegulatoryHistVO.setUpdId(loginVO.getUserId());

		rpRegulatoryHistService.registRpRegulatoryHist(rpRegulatoryHistVO);
		status.setComplete();
		return "forward:/rp/rpRegulatoryHist/list.do";
	}

	/**
	 * 감독보고 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "rp/rpRegulatoryHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpRegulatoryHist/detail.do")
	public String updateRpRegulatoryHistView(@RequestParam("sel_regReportNo") String regReportNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		RpRegulatoryHistVO vo = new RpRegulatoryHistVO();
		vo.setRegReportNo(regReportNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 rpRegulatoryHistVO
		model.addAttribute(retrieveRpRegulatoryHist(vo, searchVO));
		return "rp/rpRegulatoryHist/form";
	}

	/**
	 * 감독보고 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RpRegulatoryHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("rpRegulatoryHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public RpRegulatoryHistVO retrieveRpRegulatoryHist(RpRegulatoryHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return rpRegulatoryHistService.retrieveRpRegulatoryHist(vo);
	}

	/**
	 * 감독보고 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rp/rpRegulatoryHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpRegulatoryHist/modify.do")
	public String updateRpRegulatoryHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, RpRegulatoryHistVO rpRegulatoryHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("rpRegulatoryHistVO", rpRegulatoryHistVO);
			return "rp/rpRegulatoryHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		rpRegulatoryHistVO.setUpdId(loginVO.getUserId());

		rpRegulatoryHistService.modifyRpRegulatoryHist(rpRegulatoryHistVO);
		status.setComplete();
		return "forward:/rp/rpRegulatoryHist/list.do";
	}

	/**
	 * 감독보고 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/rp/rpRegulatoryHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/rp/rpRegulatoryHist/remove.do")
	public String deleteRpRegulatoryHist(RpRegulatoryHistVO rpRegulatoryHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete RpRegulatoryHist : " + rpRegulatoryHistVO.getRegReportNo());
		rpRegulatoryHistService.removeRpRegulatoryHist(rpRegulatoryHistVO);
		status.setComplete();
		return "forward:/rp/rpRegulatoryHist/list.do";
	}

}
