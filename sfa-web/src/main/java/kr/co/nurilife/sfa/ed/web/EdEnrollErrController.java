package kr.co.nurilife.sfa.ed.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ed.service.EdEnrollErrService;
import kr.co.nurilife.sfa.ed.service.EdEnrollErrVO;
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
 * @Class Name : EdEnrollErrController.java
 * @Description : 수강신청 오류 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.25     신미경         최초생성
 * @ 2016.09.20     박지영         CSR-2016-0894 페이징 오류 수정
 * @ 2021.10.25     서준호         CSR-2021-0790 성능 개선(인덱스 힌트 추가)
 * @ 2022.02.13     권혁진         CSR-2022-0718 조회조건 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (신미경)
 * @since 2015.07.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class EdEnrollErrController {

	private static final Logger LOGGER = LoggerFactory.getLogger(EdEnrollErrController.class);

	/** EdEnrollErrService */
	@Resource(name = "edEnrollErrService")
	private EdEnrollErrService edEnrollErrService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 수강신청 오류 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ed/edEnrollErr/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ed/edEnrollErr/list.do")
	public String retrieveEdEnrollErrList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = edEnrollErrService.retrieveEdEnrollErrList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = edEnrollErrService.retrieveEdEnrollErrListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ed/edEnrollErr/list";
	}

	/**
	 * 수강신청 오류 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ed/edEnrollErr/form"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edEnrollErr/form.do")
	public String addEdEnrollErrView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("edEnrollErrVO", new EdEnrollErrVO());
		return "ed/edEnrollErr/form";
	}

	/**
	 * 수강신청 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ed/edEnrollErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ed/edEnrollErr/regist.do", method = RequestMethod.POST)
	public String addEdEnrollErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, EdEnrollErrVO edEnrollErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("edEnrollErrVO", edEnrollErrVO);
			return "ed/edEnrollErr/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		edEnrollErrVO.setRegId(loginVO.getUserId());
		edEnrollErrVO.setUpdId(loginVO.getUserId());

		edEnrollErrService.registEdEnrollErr(edEnrollErrVO);
		status.setComplete();
		return "forward:/ed/edEnrollErr/list.do";
	}

	/**
	 * 수강신청 오류 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ed/edEnrollErr/form"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edEnrollErr/detail.do")
	public String updateEdEnrollErrView(@RequestParam("sel_enrollNo") String enrollNo, @RequestParam("sel_errSeq") String errSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		EdEnrollErrVO vo = new EdEnrollErrVO();
		vo.setEnrollNo(enrollNo);
		vo.setErrSeq(errSeq);
		// 변수명은 CoC 에 따라 edEnrollErrVO
		model.addAttribute(retrieveEdEnrollErr(vo, searchVO));
		return "ed/edEnrollErr/form";
	}

	/**
	 * 수강신청 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 EdEnrollErrVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("edEnrollErrVO") - 조회한 정보
	 * @exception Exception
	 */
	public EdEnrollErrVO retrieveEdEnrollErr(EdEnrollErrVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return edEnrollErrService.retrieveEdEnrollErr(vo);
	}

	/**
	 * 수강신청 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ed/edEnrollErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edEnrollErr/modify.do")
	public String updateEdEnrollErr(@ModelAttribute("searchVO") CmmDefaultVO searchVO, EdEnrollErrVO edEnrollErrVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("edEnrollErrVO", edEnrollErrVO);
			return "ed/edEnrollErr/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		edEnrollErrVO.setUpdId(loginVO.getUserId());

		edEnrollErrService.modifyEdEnrollErr(edEnrollErrVO);
		status.setComplete();
		return "forward:/ed/edEnrollErr/list.do";
	}

	/**
	 * 수강신청 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ed/edEnrollErr/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edEnrollErr/remove.do")
	public String deleteEdEnrollErr(EdEnrollErrVO edEnrollErrVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete EdEnrollErr : " + edEnrollErrVO.getEnrollNo());
		edEnrollErrService.removeEdEnrollErr(edEnrollErrVO);
		status.setComplete();
		return "forward:/ed/edEnrollErr/list.do";
	}

}
