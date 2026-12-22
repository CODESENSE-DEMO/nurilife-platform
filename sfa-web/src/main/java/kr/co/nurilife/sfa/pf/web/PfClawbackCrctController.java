package kr.co.nurilife.sfa.pf.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.pf.service.PfClawbackCrctService;
import kr.co.nurilife.sfa.pf.service.PfClawbackCrctVO;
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
 * @Class Name : PfClawbackCrctController.java
 * @Description : 환수 정정 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.21     신미경         최초생성
 * @ 2016.08.11     서준호         CSR-2016-0088 정렬순서 변경
 * @ 2024.05.11     한승우         CSR-2024-0843 불필요 로그 정리
 *
 * @author 누리생명 영업지원시스템 개발팀 (신미경)
 * @since 2015.07.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PfClawbackCrctController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PfClawbackCrctController.class);

	/** PfClawbackCrctService */
	@Resource(name = "pfClawbackCrctService")
	private PfClawbackCrctService pfClawbackCrctService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 환수 정정 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "pf/pfClawbackCrct/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pf/pfClawbackCrct/list.do")
	public String retrievePfClawbackCrctList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = pfClawbackCrctService.retrievePfClawbackCrctList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = pfClawbackCrctService.retrievePfClawbackCrctListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "pf/pfClawbackCrct/list";
	}

	/**
	 * 환수 정정 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pf/pfClawbackCrct/form"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfClawbackCrct/form.do")
	public String addPfClawbackCrctView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("pfClawbackCrctVO", new PfClawbackCrctVO());
		return "pf/pfClawbackCrct/form";
	}

	/**
	 * 환수 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfClawbackCrct/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pf/pfClawbackCrct/regist.do", method = RequestMethod.POST)
	public String addPfClawbackCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PfClawbackCrctVO pfClawbackCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pfClawbackCrctVO", pfClawbackCrctVO);
			return "pf/pfClawbackCrct/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pfClawbackCrctVO.setRegId(loginVO.getUserId());
		pfClawbackCrctVO.setUpdId(loginVO.getUserId());

		pfClawbackCrctService.registPfClawbackCrct(pfClawbackCrctVO);
		status.setComplete();
		return "forward:/pf/pfClawbackCrct/list.do";
	}

	/**
	 * 환수 정정 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pf/pfClawbackCrct/form"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfClawbackCrct/detail.do")
	public String updatePfClawbackCrctView(@RequestParam("sel_clawbackNo") String clawbackNo, @RequestParam("sel_crctSeq") String crctSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PfClawbackCrctVO vo = new PfClawbackCrctVO();
		vo.setClawbackNo(clawbackNo);
		vo.setCrctSeq(crctSeq);
		// 변수명은 CoC 에 따라 pfClawbackCrctVO
		model.addAttribute(retrievePfClawbackCrct(vo, searchVO));
		return "pf/pfClawbackCrct/form";
	}

	/**
	 * 환수 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfClawbackCrctVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("pfClawbackCrctVO") - 조회한 정보
	 * @exception Exception
	 */
	public PfClawbackCrctVO retrievePfClawbackCrct(PfClawbackCrctVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return pfClawbackCrctService.retrievePfClawbackCrct(vo);
	}

	/**
	 * 환수 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfClawbackCrct/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfClawbackCrct/modify.do")
	public String updatePfClawbackCrct(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PfClawbackCrctVO pfClawbackCrctVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pfClawbackCrctVO", pfClawbackCrctVO);
			return "pf/pfClawbackCrct/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pfClawbackCrctVO.setUpdId(loginVO.getUserId());

		pfClawbackCrctService.modifyPfClawbackCrct(pfClawbackCrctVO);
		status.setComplete();
		return "forward:/pf/pfClawbackCrct/list.do";
	}

	/**
	 * 환수 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfClawbackCrct/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfClawbackCrct/remove.do")
	public String deletePfClawbackCrct(PfClawbackCrctVO pfClawbackCrctVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PfClawbackCrct : " + pfClawbackCrctVO.getClawbackNo());
		pfClawbackCrctService.removePfClawbackCrct(pfClawbackCrctVO);
		status.setComplete();
		return "forward:/pf/pfClawbackCrct/list.do";
	}

}
