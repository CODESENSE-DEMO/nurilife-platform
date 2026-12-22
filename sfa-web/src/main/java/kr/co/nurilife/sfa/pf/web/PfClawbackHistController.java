package kr.co.nurilife.sfa.pf.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.pf.service.PfClawbackHistService;
import kr.co.nurilife.sfa.pf.service.PfClawbackHistVO;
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
 * @Class Name : PfClawbackHistController.java
 * @Description : 환수 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.28     임재현         최초생성
 * @ 2023.07.25     윤태식         CSR-2023-0267 권한 체크 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (임재현)
 * @since 2015.07.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PfClawbackHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PfClawbackHistController.class);

	/** PfClawbackHistService */
	@Resource(name = "pfClawbackHistService")
	private PfClawbackHistService pfClawbackHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 환수 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "pf/pfClawbackHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pf/pfClawbackHist/list.do")
	public String retrievePfClawbackHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = pfClawbackHistService.retrievePfClawbackHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = pfClawbackHistService.retrievePfClawbackHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "pf/pfClawbackHist/list";
	}

	/**
	 * 환수 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pf/pfClawbackHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfClawbackHist/form.do")
	public String addPfClawbackHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("pfClawbackHistVO", new PfClawbackHistVO());
		return "pf/pfClawbackHist/form";
	}

	/**
	 * 환수 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfClawbackHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pf/pfClawbackHist/regist.do", method = RequestMethod.POST)
	public String addPfClawbackHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PfClawbackHistVO pfClawbackHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pfClawbackHistVO", pfClawbackHistVO);
			return "pf/pfClawbackHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pfClawbackHistVO.setRegId(loginVO.getUserId());
		pfClawbackHistVO.setUpdId(loginVO.getUserId());

		pfClawbackHistService.registPfClawbackHist(pfClawbackHistVO);
		status.setComplete();
		return "forward:/pf/pfClawbackHist/list.do";
	}

	/**
	 * 환수 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pf/pfClawbackHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfClawbackHist/detail.do")
	public String updatePfClawbackHistView(@RequestParam("sel_clawbackNo") String clawbackNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PfClawbackHistVO vo = new PfClawbackHistVO();
		vo.setClawbackNo(clawbackNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 pfClawbackHistVO
		model.addAttribute(retrievePfClawbackHist(vo, searchVO));
		return "pf/pfClawbackHist/form";
	}

	/**
	 * 환수 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfClawbackHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("pfClawbackHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public PfClawbackHistVO retrievePfClawbackHist(PfClawbackHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return pfClawbackHistService.retrievePfClawbackHist(vo);
	}

	/**
	 * 환수 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfClawbackHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfClawbackHist/modify.do")
	public String updatePfClawbackHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PfClawbackHistVO pfClawbackHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pfClawbackHistVO", pfClawbackHistVO);
			return "pf/pfClawbackHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pfClawbackHistVO.setUpdId(loginVO.getUserId());

		pfClawbackHistService.modifyPfClawbackHist(pfClawbackHistVO);
		status.setComplete();
		return "forward:/pf/pfClawbackHist/list.do";
	}

	/**
	 * 환수 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfClawbackHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfClawbackHist/remove.do")
	public String deletePfClawbackHist(PfClawbackHistVO pfClawbackHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PfClawbackHist : " + pfClawbackHistVO.getClawbackNo());
		pfClawbackHistService.removePfClawbackHist(pfClawbackHistVO);
		status.setComplete();
		return "forward:/pf/pfClawbackHist/list.do";
	}

}
