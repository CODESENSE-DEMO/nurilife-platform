package kr.co.nurilife.sfa.ed.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ed.service.EdCourseService;
import kr.co.nurilife.sfa.ed.service.EdCourseVO;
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
 * @Class Name : EdCourseController.java
 * @Description : 교육과정 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.01     김성훈         최초생성
 * @ 2017.06.11     이정민         CSR-2017-0308 개인정보 마스킹 적용
 * @ 2022.08.02     신미경         CSR-2022-0725 불필요 로그 정리
 *
 * @author 누리생명 영업지원시스템 개발팀 (김성훈)
 * @since 2015.07.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class EdCourseController {

	private static final Logger LOGGER = LoggerFactory.getLogger(EdCourseController.class);

	/** EdCourseService */
	@Resource(name = "edCourseService")
	private EdCourseService edCourseService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 교육과정 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ed/edCourse/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ed/edCourse/list.do")
	public String retrieveEdCourseList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = edCourseService.retrieveEdCourseList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = edCourseService.retrieveEdCourseListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ed/edCourse/list";
	}

	/**
	 * 교육과정 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ed/edCourse/form"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edCourse/form.do")
	public String addEdCourseView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("edCourseVO", new EdCourseVO());
		return "ed/edCourse/form";
	}

	/**
	 * 교육과정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ed/edCourse/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ed/edCourse/regist.do", method = RequestMethod.POST)
	public String addEdCourse(@ModelAttribute("searchVO") CmmDefaultVO searchVO, EdCourseVO edCourseVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("edCourseVO", edCourseVO);
			return "ed/edCourse/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		edCourseVO.setRegId(loginVO.getUserId());
		edCourseVO.setUpdId(loginVO.getUserId());

		edCourseService.registEdCourse(edCourseVO);
		status.setComplete();
		return "forward:/ed/edCourse/list.do";
	}

	/**
	 * 교육과정 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ed/edCourse/form"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edCourse/detail.do")
	public String updateEdCourseView(@RequestParam("sel_courseNo") String courseNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		EdCourseVO vo = new EdCourseVO();
		vo.setCourseNo(courseNo);
		// 변수명은 CoC 에 따라 edCourseVO
		model.addAttribute(retrieveEdCourse(vo, searchVO));
		return "ed/edCourse/form";
	}

	/**
	 * 교육과정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 EdCourseVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("edCourseVO") - 조회한 정보
	 * @exception Exception
	 */
	public EdCourseVO retrieveEdCourse(EdCourseVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return edCourseService.retrieveEdCourse(vo);
	}

	/**
	 * 교육과정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ed/edCourse/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edCourse/modify.do")
	public String updateEdCourse(@ModelAttribute("searchVO") CmmDefaultVO searchVO, EdCourseVO edCourseVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("edCourseVO", edCourseVO);
			return "ed/edCourse/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		edCourseVO.setUpdId(loginVO.getUserId());

		edCourseService.modifyEdCourse(edCourseVO);
		status.setComplete();
		return "forward:/ed/edCourse/list.do";
	}

	/**
	 * 교육과정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ed/edCourse/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edCourse/remove.do")
	public String deleteEdCourse(EdCourseVO edCourseVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete EdCourse : " + edCourseVO.getCourseNo());
		edCourseService.removeEdCourse(edCourseVO);
		status.setComplete();
		return "forward:/ed/edCourse/list.do";
	}

}
