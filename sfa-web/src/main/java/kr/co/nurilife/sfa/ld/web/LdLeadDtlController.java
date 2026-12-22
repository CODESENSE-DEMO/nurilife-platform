package kr.co.nurilife.sfa.ld.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ld.service.LdLeadDtlService;
import kr.co.nurilife.sfa.ld.service.LdLeadDtlVO;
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
 * @Class Name : LdLeadDtlController.java
 * @Description : 가망고객 상세 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.04     김성훈         최초생성
 * @ 2016.11.06     임재현         CSR-2016-0594 컬럼 추가에 따른 수정
 * @ 2018.11.25     장혜린         CSR-2018-0223 화면 항목 변경
 * @ 2021.07.05     권혁진         CSR-2021-0482 페이징 오류 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (김성훈)
 * @since 2015.07.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class LdLeadDtlController {

	private static final Logger LOGGER = LoggerFactory.getLogger(LdLeadDtlController.class);

	/** LdLeadDtlService */
	@Resource(name = "ldLeadDtlService")
	private LdLeadDtlService ldLeadDtlService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 가망고객 상세 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ld/ldLeadDtl/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ld/ldLeadDtl/list.do")
	public String retrieveLdLeadDtlList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = ldLeadDtlService.retrieveLdLeadDtlList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = ldLeadDtlService.retrieveLdLeadDtlListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ld/ldLeadDtl/list";
	}

	/**
	 * 가망고객 상세 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ld/ldLeadDtl/form"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldLeadDtl/form.do")
	public String addLdLeadDtlView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("ldLeadDtlVO", new LdLeadDtlVO());
		return "ld/ldLeadDtl/form";
	}

	/**
	 * 가망고객 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ld/ldLeadDtl/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ld/ldLeadDtl/regist.do", method = RequestMethod.POST)
	public String addLdLeadDtl(@ModelAttribute("searchVO") CmmDefaultVO searchVO, LdLeadDtlVO ldLeadDtlVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ldLeadDtlVO", ldLeadDtlVO);
			return "ld/ldLeadDtl/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ldLeadDtlVO.setRegId(loginVO.getUserId());
		ldLeadDtlVO.setUpdId(loginVO.getUserId());

		ldLeadDtlService.registLdLeadDtl(ldLeadDtlVO);
		status.setComplete();
		return "forward:/ld/ldLeadDtl/list.do";
	}

	/**
	 * 가망고객 상세 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ld/ldLeadDtl/form"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldLeadDtl/detail.do")
	public String updateLdLeadDtlView(@RequestParam("sel_leadNo") String leadNo, @RequestParam("sel_dtlSeq") String dtlSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		LdLeadDtlVO vo = new LdLeadDtlVO();
		vo.setLeadNo(leadNo);
		vo.setDtlSeq(dtlSeq);
		// 변수명은 CoC 에 따라 ldLeadDtlVO
		model.addAttribute(retrieveLdLeadDtl(vo, searchVO));
		return "ld/ldLeadDtl/form";
	}

	/**
	 * 가망고객 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 LdLeadDtlVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("ldLeadDtlVO") - 조회한 정보
	 * @exception Exception
	 */
	public LdLeadDtlVO retrieveLdLeadDtl(LdLeadDtlVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return ldLeadDtlService.retrieveLdLeadDtl(vo);
	}

	/**
	 * 가망고객 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ld/ldLeadDtl/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldLeadDtl/modify.do")
	public String updateLdLeadDtl(@ModelAttribute("searchVO") CmmDefaultVO searchVO, LdLeadDtlVO ldLeadDtlVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("ldLeadDtlVO", ldLeadDtlVO);
			return "ld/ldLeadDtl/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		ldLeadDtlVO.setUpdId(loginVO.getUserId());

		ldLeadDtlService.modifyLdLeadDtl(ldLeadDtlVO);
		status.setComplete();
		return "forward:/ld/ldLeadDtl/list.do";
	}

	/**
	 * 가망고객 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ld/ldLeadDtl/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ld/ldLeadDtl/remove.do")
	public String deleteLdLeadDtl(LdLeadDtlVO ldLeadDtlVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete LdLeadDtl : " + ldLeadDtlVO.getLeadNo());
		ldLeadDtlService.removeLdLeadDtl(ldLeadDtlVO);
		status.setComplete();
		return "forward:/ld/ldLeadDtl/list.do";
	}

}
