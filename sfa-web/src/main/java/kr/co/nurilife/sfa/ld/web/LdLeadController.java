package kr.co.nurilife.sfa.ld.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ld.service.LdLeadService;
import kr.co.nurilife.sfa.ld.service.LdLeadVO;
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
 * @Class Name : LdLeadController.java
 * @Description : 가망고객 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.26     임재현         최초생성
 * @ 2019.04.26     황보람         CSR-2019-0579 개인정보 마스킹 적용
 * @ 2022.06.19     최동욱         CSR-2022-0487 금감원 지적사항 반영
 * @ 2023.06.17     최동욱         CSR-2023-0513 화면 항목 변경
 * @ 2023.11.25     황보람         CSR-2023-0329 화면 항목 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (임재현)
 * @since 2015.07.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class LdLeadController {

	private static final Logger LOGGER = LoggerFactory.getLogger(LdLeadController.class);

	/** LdLeadService */
	@Resource(name = "ldLeadService")
	private LdLeadService ldLeadService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 가망고객 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ld/ldLead/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ld/ldLead/list.do")
	public String retrieveLdLeadList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ldLeadService.retrieveLdLeadList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ldLeadService.retrieveLdLeadListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ld/ldLead/list";
	}

	/**
	 * 가망고객 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ld/ldLead/form"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldLead/form.do")
	public String addLdLeadView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ldLeadVO", new LdLeadVO());
		return "ld/ldLead/form";
	}

	/**
	 * 가망고객을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ld/ldLead/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ld/ldLead/regist.do", method = RequestMethod.POST)
	public String addLdLead(@ModelAttribute("searchVO") CmmDefaultVO searchVO, LdLeadVO ldLeadVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ldLeadVO", ldLeadVO);
			return "ld/ldLead/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ldLeadVO.setRegId(loginVO.getUserId());
		ldLeadVO.setUpdId(loginVO.getUserId());

		ldLeadService.registLdLead(ldLeadVO);
		status.setComplete();
		return "forward:/ld/ldLead/list.do";
	}

	/**
	 * 가망고객 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ld/ldLead/form"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldLead/detail.do")
	public String updateLdLeadView(@RequestParam("sel_leadNo") String leadNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		LdLeadVO vo = new LdLeadVO();
		vo.setLeadNo(leadNo);
		// 변수명은 CoC 에 따라 ldLeadVO
		model.addAttribute(retrieveLdLead(vo, searchVO));
		return "ld/ldLead/form";
	}

	/**
	 * 가망고객을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 LdLeadVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ldLeadVO") - 조회한 정보
	 * @exception Exception
	 */
	public LdLeadVO retrieveLdLead(LdLeadVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ldLeadService.retrieveLdLead(vo);
	}

	/**
	 * 가망고객을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ld/ldLead/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldLead/modify.do")
	public String updateLdLead(@ModelAttribute("searchVO") CmmDefaultVO searchVO, LdLeadVO ldLeadVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ldLeadVO", ldLeadVO);
			return "ld/ldLead/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ldLeadVO.setUpdId(loginVO.getUserId());

		ldLeadService.modifyLdLead(ldLeadVO);
		status.setComplete();
		return "forward:/ld/ldLead/list.do";
	}

	/**
	 * 가망고객을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ld/ldLead/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldLead/remove.do")
	public String deleteLdLead(LdLeadVO ldLeadVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete LdLead : " + ldLeadVO.getLeadNo());
		ldLeadService.removeLdLead(ldLeadVO);
		status.setComplete();
		return "forward:/ld/ldLead/list.do";
	}

}
