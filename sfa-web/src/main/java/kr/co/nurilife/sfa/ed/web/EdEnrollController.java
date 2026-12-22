package kr.co.nurilife.sfa.ed.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ed.service.EdEnrollService;
import kr.co.nurilife.sfa.ed.service.EdEnrollVO;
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
 * @Class Name : EdEnrollController.java
 * @Description : 수강신청 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.24     신미경         최초생성
 * @ 2017.09.27     임재현         CSR-2017-0577 불필요 로그 정리
 * @ 2022.02.04     임재현         CSR-2022-0400 조회조건 추가
 * @ 2023.01.27     한승우         CSR-2023-0208 페이징 오류 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (신미경)
 * @since 2015.07.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class EdEnrollController {

	private static final Logger LOGGER = LoggerFactory.getLogger(EdEnrollController.class);

	/** EdEnrollService */
	@Resource(name = "edEnrollService")
	private EdEnrollService edEnrollService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 수강신청 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ed/edEnroll/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ed/edEnroll/list.do")
	public String retrieveEdEnrollList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = edEnrollService.retrieveEdEnrollList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = edEnrollService.retrieveEdEnrollListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ed/edEnroll/list";
	}

	/**
	 * 수강신청 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ed/edEnroll/form"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edEnroll/form.do")
	public String addEdEnrollView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("edEnrollVO", new EdEnrollVO());
		return "ed/edEnroll/form";
	}

	/**
	 * 수강신청을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ed/edEnroll/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ed/edEnroll/regist.do", method = RequestMethod.POST)
	public String addEdEnroll(@ModelAttribute("searchVO") CmmDefaultVO searchVO, EdEnrollVO edEnrollVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("edEnrollVO", edEnrollVO);
			return "ed/edEnroll/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		edEnrollVO.setRegId(loginVO.getUserId());
		edEnrollVO.setUpdId(loginVO.getUserId());

		edEnrollService.registEdEnroll(edEnrollVO);
		status.setComplete();
		return "forward:/ed/edEnroll/list.do";
	}

	/**
	 * 수강신청 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ed/edEnroll/form"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edEnroll/detail.do")
	public String updateEdEnrollView(@RequestParam("sel_enrollNo") String enrollNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		EdEnrollVO vo = new EdEnrollVO();
		vo.setEnrollNo(enrollNo);
		// 변수명은 CoC 에 따라 edEnrollVO
		model.addAttribute(retrieveEdEnroll(vo, searchVO));
		return "ed/edEnroll/form";
	}

	/**
	 * 수강신청을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 EdEnrollVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("edEnrollVO") - 조회한 정보
	 * @exception Exception
	 */
	public EdEnrollVO retrieveEdEnroll(EdEnrollVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return edEnrollService.retrieveEdEnroll(vo);
	}

	/**
	 * 수강신청을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ed/edEnroll/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edEnroll/modify.do")
	public String updateEdEnroll(@ModelAttribute("searchVO") CmmDefaultVO searchVO, EdEnrollVO edEnrollVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("edEnrollVO", edEnrollVO);
			return "ed/edEnroll/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		edEnrollVO.setUpdId(loginVO.getUserId());

		edEnrollService.modifyEdEnroll(edEnrollVO);
		status.setComplete();
		return "forward:/ed/edEnroll/list.do";
	}

	/**
	 * 수강신청을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ed/edEnroll/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edEnroll/remove.do")
	public String deleteEdEnroll(EdEnrollVO edEnrollVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete EdEnroll : " + edEnrollVO.getEnrollNo());
		edEnrollService.removeEdEnroll(edEnrollVO);
		status.setComplete();
		return "forward:/ed/edEnroll/list.do";
	}

}
