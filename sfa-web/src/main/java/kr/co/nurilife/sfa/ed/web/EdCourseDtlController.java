package kr.co.nurilife.sfa.ed.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ed.service.EdCourseDtlService;
import kr.co.nurilife.sfa.ed.service.EdCourseDtlVO;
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
 * @Class Name : EdCourseDtlController.java
 * @Description : 교육과정 상세 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.12     조은비         최초생성
 * @ 2016.10.15     김성훈         CSR-2016-0175 컬럼 추가에 따른 수정
 * @ 2022.05.28     조은비         CSR-2022-0477 예외처리 보완
 * @ 2022.09.05     강민호         CSR-2022-0670 컬럼 추가에 따른 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (조은비)
 * @since 2015.07.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class EdCourseDtlController {

	private static final Logger LOGGER = LoggerFactory.getLogger(EdCourseDtlController.class);

	/** EdCourseDtlService */
	@Resource(name = "edCourseDtlService")
	private EdCourseDtlService edCourseDtlService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 교육과정 상세 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ed/edCourseDtl/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ed/edCourseDtl/list.do")
	public String retrieveEdCourseDtlList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = edCourseDtlService.retrieveEdCourseDtlList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = edCourseDtlService.retrieveEdCourseDtlListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ed/edCourseDtl/list";
	}

	/**
	 * 교육과정 상세 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ed/edCourseDtl/form"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edCourseDtl/form.do")
	public String addEdCourseDtlView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("edCourseDtlVO", new EdCourseDtlVO());
		return "ed/edCourseDtl/form";
	}

	/**
	 * 교육과정 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ed/edCourseDtl/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ed/edCourseDtl/regist.do", method = RequestMethod.POST)
	public String addEdCourseDtl(@ModelAttribute("searchVO") CmmDefaultVO searchVO, EdCourseDtlVO edCourseDtlVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("edCourseDtlVO", edCourseDtlVO);
			return "ed/edCourseDtl/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		edCourseDtlVO.setRegId(loginVO.getUserId());
		edCourseDtlVO.setUpdId(loginVO.getUserId());

		edCourseDtlService.registEdCourseDtl(edCourseDtlVO);
		status.setComplete();
		return "forward:/ed/edCourseDtl/list.do";
	}

	/**
	 * 교육과정 상세 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ed/edCourseDtl/form"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edCourseDtl/detail.do")
	public String updateEdCourseDtlView(@RequestParam("sel_courseNo") String courseNo, @RequestParam("sel_dtlSeq") String dtlSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		EdCourseDtlVO vo = new EdCourseDtlVO();
		vo.setCourseNo(courseNo);
		vo.setDtlSeq(dtlSeq);
		// 변수명은 CoC 에 따라 edCourseDtlVO
		model.addAttribute(retrieveEdCourseDtl(vo, searchVO));
		return "ed/edCourseDtl/form";
	}

	/**
	 * 교육과정 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 EdCourseDtlVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("edCourseDtlVO") - 조회한 정보
	 * @exception Exception
	 */
	public EdCourseDtlVO retrieveEdCourseDtl(EdCourseDtlVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return edCourseDtlService.retrieveEdCourseDtl(vo);
	}

	/**
	 * 교육과정 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ed/edCourseDtl/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edCourseDtl/modify.do")
	public String updateEdCourseDtl(@ModelAttribute("searchVO") CmmDefaultVO searchVO, EdCourseDtlVO edCourseDtlVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("edCourseDtlVO", edCourseDtlVO);
			return "ed/edCourseDtl/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		edCourseDtlVO.setUpdId(loginVO.getUserId());

		edCourseDtlService.modifyEdCourseDtl(edCourseDtlVO);
		status.setComplete();
		return "forward:/ed/edCourseDtl/list.do";
	}

	/**
	 * 교육과정 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ed/edCourseDtl/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edCourseDtl/remove.do")
	public String deleteEdCourseDtl(EdCourseDtlVO edCourseDtlVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete EdCourseDtl : " + edCourseDtlVO.getCourseNo());
		edCourseDtlService.removeEdCourseDtl(edCourseDtlVO);
		status.setComplete();
		return "forward:/ed/edCourseDtl/list.do";
	}

}
