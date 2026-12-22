package kr.co.nurilife.sfa.ed.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ed.service.EdCourseAtchService;
import kr.co.nurilife.sfa.ed.service.EdCourseAtchVO;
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
 * @Class Name : EdCourseAtchController.java
 * @Description : 교육과정 첨부 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.15     최동욱         최초생성
 * @ 2021.10.06     박지영         CSR-2021-0705 불필요 로그 정리
 * @ 2024.04.22     조은비         CSR-2024-0073 권한 체크 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (최동욱)
 * @since 2015.07.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class EdCourseAtchController {

	private static final Logger LOGGER = LoggerFactory.getLogger(EdCourseAtchController.class);

	/** EdCourseAtchService */
	@Resource(name = "edCourseAtchService")
	private EdCourseAtchService edCourseAtchService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 교육과정 첨부 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ed/edCourseAtch/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ed/edCourseAtch/list.do")
	public String retrieveEdCourseAtchList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = edCourseAtchService.retrieveEdCourseAtchList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = edCourseAtchService.retrieveEdCourseAtchListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ed/edCourseAtch/list";
	}

	/**
	 * 교육과정 첨부 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ed/edCourseAtch/form"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edCourseAtch/form.do")
	public String addEdCourseAtchView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("edCourseAtchVO", new EdCourseAtchVO());
		return "ed/edCourseAtch/form";
	}

	/**
	 * 교육과정 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ed/edCourseAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ed/edCourseAtch/regist.do", method = RequestMethod.POST)
	public String addEdCourseAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, EdCourseAtchVO edCourseAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("edCourseAtchVO", edCourseAtchVO);
			return "ed/edCourseAtch/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		edCourseAtchVO.setRegId(loginVO.getUserId());
		edCourseAtchVO.setUpdId(loginVO.getUserId());

		edCourseAtchService.registEdCourseAtch(edCourseAtchVO);
		status.setComplete();
		return "forward:/ed/edCourseAtch/list.do";
	}

	/**
	 * 교육과정 첨부 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ed/edCourseAtch/form"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edCourseAtch/detail.do")
	public String updateEdCourseAtchView(@RequestParam("sel_courseNo") String courseNo, @RequestParam("sel_atchSeq") String atchSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		EdCourseAtchVO vo = new EdCourseAtchVO();
		vo.setCourseNo(courseNo);
		vo.setAtchSeq(atchSeq);
		// 변수명은 CoC 에 따라 edCourseAtchVO
		model.addAttribute(retrieveEdCourseAtch(vo, searchVO));
		return "ed/edCourseAtch/form";
	}

	/**
	 * 교육과정 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 EdCourseAtchVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("edCourseAtchVO") - 조회한 정보
	 * @exception Exception
	 */
	public EdCourseAtchVO retrieveEdCourseAtch(EdCourseAtchVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return edCourseAtchService.retrieveEdCourseAtch(vo);
	}

	/**
	 * 교육과정 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ed/edCourseAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edCourseAtch/modify.do")
	public String updateEdCourseAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, EdCourseAtchVO edCourseAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("edCourseAtchVO", edCourseAtchVO);
			return "ed/edCourseAtch/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		edCourseAtchVO.setUpdId(loginVO.getUserId());

		edCourseAtchService.modifyEdCourseAtch(edCourseAtchVO);
		status.setComplete();
		return "forward:/ed/edCourseAtch/list.do";
	}

	/**
	 * 교육과정 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ed/edCourseAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edCourseAtch/remove.do")
	public String deleteEdCourseAtch(EdCourseAtchVO edCourseAtchVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete EdCourseAtch : " + edCourseAtchVO.getCourseNo());
		edCourseAtchService.removeEdCourseAtch(edCourseAtchVO);
		status.setComplete();
		return "forward:/ed/edCourseAtch/list.do";
	}

}
