package kr.co.nurilife.sfa.ed.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ed.service.EdCourseHistService;
import kr.co.nurilife.sfa.ed.service.EdCourseHistVO;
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
 * @Class Name : EdCourseHistController.java
 * @Description : 교육과정 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.26     강민호         최초생성
 * @ 2016.03.05     최동욱         CSR-2016-0454 금감원 지적사항 반영
 * @ 2018.04.16     이정민         CSR-2018-0514 성능 개선(인덱스 힌트 추가)
 * @ 2020.01.04     정수진         CSR-2020-0374 권한 체크 추가
 * @ 2023.06.02     박지영         CSR-2023-0350 신규 상품 대응
 *
 * @author 누리생명 영업지원시스템 개발팀 (강민호)
 * @since 2015.07.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class EdCourseHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(EdCourseHistController.class);

	/** EdCourseHistService */
	@Resource(name = "edCourseHistService")
	private EdCourseHistService edCourseHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 교육과정 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ed/edCourseHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ed/edCourseHist/list.do")
	public String retrieveEdCourseHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = edCourseHistService.retrieveEdCourseHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = edCourseHistService.retrieveEdCourseHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ed/edCourseHist/list";
	}

	/**
	 * 교육과정 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ed/edCourseHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edCourseHist/form.do")
	public String addEdCourseHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("edCourseHistVO", new EdCourseHistVO());
		return "ed/edCourseHist/form";
	}

	/**
	 * 교육과정 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ed/edCourseHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ed/edCourseHist/regist.do", method = RequestMethod.POST)
	public String addEdCourseHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, EdCourseHistVO edCourseHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("edCourseHistVO", edCourseHistVO);
			return "ed/edCourseHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		edCourseHistVO.setRegId(loginVO.getUserId());
		edCourseHistVO.setUpdId(loginVO.getUserId());

		edCourseHistService.registEdCourseHist(edCourseHistVO);
		status.setComplete();
		return "forward:/ed/edCourseHist/list.do";
	}

	/**
	 * 교육과정 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ed/edCourseHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edCourseHist/detail.do")
	public String updateEdCourseHistView(@RequestParam("sel_courseNo") String courseNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		EdCourseHistVO vo = new EdCourseHistVO();
		vo.setCourseNo(courseNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 edCourseHistVO
		model.addAttribute(retrieveEdCourseHist(vo, searchVO));
		return "ed/edCourseHist/form";
	}

	/**
	 * 교육과정 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 EdCourseHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("edCourseHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public EdCourseHistVO retrieveEdCourseHist(EdCourseHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return edCourseHistService.retrieveEdCourseHist(vo);
	}

	/**
	 * 교육과정 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ed/edCourseHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edCourseHist/modify.do")
	public String updateEdCourseHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, EdCourseHistVO edCourseHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("edCourseHistVO", edCourseHistVO);
			return "ed/edCourseHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		edCourseHistVO.setUpdId(loginVO.getUserId());

		edCourseHistService.modifyEdCourseHist(edCourseHistVO);
		status.setComplete();
		return "forward:/ed/edCourseHist/list.do";
	}

	/**
	 * 교육과정 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ed/edCourseHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edCourseHist/remove.do")
	public String deleteEdCourseHist(EdCourseHistVO edCourseHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete EdCourseHist : " + edCourseHistVO.getCourseNo());
		edCourseHistService.removeEdCourseHist(edCourseHistVO);
		status.setComplete();
		return "forward:/ed/edCourseHist/list.do";
	}

}
