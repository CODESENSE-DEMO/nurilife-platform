package kr.co.nurilife.sfa.ed.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ed.service.EdCourseTrgtService;
import kr.co.nurilife.sfa.ed.service.EdCourseTrgtVO;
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
 * @Class Name : EdCourseTrgtController.java
 * @Description : 교육과정 처리대상 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.21     장혜린         최초생성
 * @ 2016.01.18     황보람         CSR-2016-0429 운영 오류 수정
 * @ 2021.12.07     신미경         CSR-2021-0128 화면 항목 변경
 * @ 2022.01.24     신미경         CSR-2022-0351 금감원 지적사항 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (장혜린)
 * @since 2015.07.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class EdCourseTrgtController {

	private static final Logger LOGGER = LoggerFactory.getLogger(EdCourseTrgtController.class);

	/** EdCourseTrgtService */
	@Resource(name = "edCourseTrgtService")
	private EdCourseTrgtService edCourseTrgtService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 교육과정 처리대상 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ed/edCourseTrgt/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ed/edCourseTrgt/list.do")
	public String retrieveEdCourseTrgtList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = edCourseTrgtService.retrieveEdCourseTrgtList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = edCourseTrgtService.retrieveEdCourseTrgtListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ed/edCourseTrgt/list";
	}

	/**
	 * 교육과정 처리대상 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ed/edCourseTrgt/form"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edCourseTrgt/form.do")
	public String addEdCourseTrgtView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("edCourseTrgtVO", new EdCourseTrgtVO());
		return "ed/edCourseTrgt/form";
	}

	/**
	 * 교육과정 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ed/edCourseTrgt/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ed/edCourseTrgt/regist.do", method = RequestMethod.POST)
	public String addEdCourseTrgt(@ModelAttribute("searchVO") CmmDefaultVO searchVO, EdCourseTrgtVO edCourseTrgtVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("edCourseTrgtVO", edCourseTrgtVO);
			return "ed/edCourseTrgt/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		edCourseTrgtVO.setRegId(loginVO.getUserId());
		edCourseTrgtVO.setUpdId(loginVO.getUserId());

		edCourseTrgtService.registEdCourseTrgt(edCourseTrgtVO);
		status.setComplete();
		return "forward:/ed/edCourseTrgt/list.do";
	}

	/**
	 * 교육과정 처리대상 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ed/edCourseTrgt/form"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edCourseTrgt/detail.do")
	public String updateEdCourseTrgtView(@RequestParam("sel_extrDt") String extrDt, @RequestParam("sel_trgtSeq") String trgtSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		EdCourseTrgtVO vo = new EdCourseTrgtVO();
		vo.setExtrDt(extrDt);
		vo.setTrgtSeq(trgtSeq);
		// 변수명은 CoC 에 따라 edCourseTrgtVO
		model.addAttribute(retrieveEdCourseTrgt(vo, searchVO));
		return "ed/edCourseTrgt/form";
	}

	/**
	 * 교육과정 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 EdCourseTrgtVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("edCourseTrgtVO") - 조회한 정보
	 * @exception Exception
	 */
	public EdCourseTrgtVO retrieveEdCourseTrgt(EdCourseTrgtVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return edCourseTrgtService.retrieveEdCourseTrgt(vo);
	}

	/**
	 * 교육과정 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ed/edCourseTrgt/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edCourseTrgt/modify.do")
	public String updateEdCourseTrgt(@ModelAttribute("searchVO") CmmDefaultVO searchVO, EdCourseTrgtVO edCourseTrgtVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("edCourseTrgtVO", edCourseTrgtVO);
			return "ed/edCourseTrgt/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		edCourseTrgtVO.setUpdId(loginVO.getUserId());

		edCourseTrgtService.modifyEdCourseTrgt(edCourseTrgtVO);
		status.setComplete();
		return "forward:/ed/edCourseTrgt/list.do";
	}

	/**
	 * 교육과정 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ed/edCourseTrgt/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edCourseTrgt/remove.do")
	public String deleteEdCourseTrgt(EdCourseTrgtVO edCourseTrgtVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete EdCourseTrgt : " + edCourseTrgtVO.getExtrDt());
		edCourseTrgtService.removeEdCourseTrgt(edCourseTrgtVO);
		status.setComplete();
		return "forward:/ed/edCourseTrgt/list.do";
	}

}
