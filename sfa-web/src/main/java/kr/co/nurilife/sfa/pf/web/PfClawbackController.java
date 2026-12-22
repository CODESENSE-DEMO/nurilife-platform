package kr.co.nurilife.sfa.pf.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.pf.service.PfClawbackService;
import kr.co.nurilife.sfa.pf.service.PfClawbackVO;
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
 * @Class Name : PfClawbackController.java
 * @Description : 환수 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.03     김성훈         최초생성
 * @ 2018.04.13     오지은         CSR-2018-0073 컬럼 추가에 따른 수정
 * @ 2023.01.23     장혜린         CSR-2023-0600 차세대 전환 대응
 * @ 2023.02.28     윤태식         CSR-2023-0835 금감원 지적사항 반영
 * @ 2024.02.01     박지영         CSR-2024-0836 상품 개정 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (김성훈)
 * @since 2015.07.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class PfClawbackController {

	private static final Logger LOGGER = LoggerFactory.getLogger(PfClawbackController.class);

	/** PfClawbackService */
	@Resource(name = "pfClawbackService")
	private PfClawbackService pfClawbackService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 환수 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "pf/pfClawback/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pf/pfClawback/list.do")
	public String retrievePfClawbackList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = pfClawbackService.retrievePfClawbackList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = pfClawbackService.retrievePfClawbackListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "pf/pfClawback/list";
	}

	/**
	 * 환수 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pf/pfClawback/form"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfClawback/form.do")
	public String addPfClawbackView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("pfClawbackVO", new PfClawbackVO());
		return "pf/pfClawback/form";
	}

	/**
	 * 환수을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfClawback/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/pf/pfClawback/regist.do", method = RequestMethod.POST)
	public String addPfClawback(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PfClawbackVO pfClawbackVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pfClawbackVO", pfClawbackVO);
			return "pf/pfClawback/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pfClawbackVO.setRegId(loginVO.getUserId());
		pfClawbackVO.setUpdId(loginVO.getUserId());

		pfClawbackService.registPfClawback(pfClawbackVO);
		status.setComplete();
		return "forward:/pf/pfClawback/list.do";
	}

	/**
	 * 환수 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "pf/pfClawback/form"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfClawback/detail.do")
	public String updatePfClawbackView(@RequestParam("sel_clawbackNo") String clawbackNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		PfClawbackVO vo = new PfClawbackVO();
		vo.setClawbackNo(clawbackNo);
		// 변수명은 CoC 에 따라 pfClawbackVO
		model.addAttribute(retrievePfClawback(vo, searchVO));
		return "pf/pfClawback/form";
	}

	/**
	 * 환수을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfClawbackVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("pfClawbackVO") - 조회한 정보
	 * @exception Exception
	 */
	public PfClawbackVO retrievePfClawback(PfClawbackVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return pfClawbackService.retrievePfClawback(vo);
	}

	/**
	 * 환수을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfClawback/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfClawback/modify.do")
	public String updatePfClawback(@ModelAttribute("searchVO") CmmDefaultVO searchVO, PfClawbackVO pfClawbackVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("pfClawbackVO", pfClawbackVO);
			return "pf/pfClawback/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		pfClawbackVO.setUpdId(loginVO.getUserId());

		pfClawbackService.modifyPfClawback(pfClawbackVO);
		status.setComplete();
		return "forward:/pf/pfClawback/list.do";
	}

	/**
	 * 환수을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/pf/pfClawback/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/pf/pfClawback/remove.do")
	public String deletePfClawback(PfClawbackVO pfClawbackVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete PfClawback : " + pfClawbackVO.getClawbackNo());
		pfClawbackService.removePfClawback(pfClawbackVO);
		status.setComplete();
		return "forward:/pf/pfClawback/list.do";
	}

}
