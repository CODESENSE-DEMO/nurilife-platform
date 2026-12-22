package kr.co.nurilife.sfa.ed.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ed.service.EdEnrollHistService;
import kr.co.nurilife.sfa.ed.service.EdEnrollHistVO;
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
 * @Class Name : EdEnrollHistController.java
 * @Description : 수강신청 변경이력 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.26     조은비         최초생성
 * @ 2018.06.12     박지영         CSR-2018-0005 차세대 전환 대응
 * @ 2021.12.28     최동욱         CSR-2021-0024 개인정보 마스킹 적용
 * @ 2023.02.10     이정민         CSR-2023-0731 예외처리 보완
 * @ 2024.03.16     윤태식         CSR-2024-0158 상품 개정 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (조은비)
 * @since 2015.07.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class EdEnrollHistController {

	private static final Logger LOGGER = LoggerFactory.getLogger(EdEnrollHistController.class);

	/** EdEnrollHistService */
	@Resource(name = "edEnrollHistService")
	private EdEnrollHistService edEnrollHistService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 수강신청 변경이력 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ed/edEnrollHist/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ed/edEnrollHist/list.do")
	public String retrieveEdEnrollHistList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = edEnrollHistService.retrieveEdEnrollHistList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = edEnrollHistService.retrieveEdEnrollHistListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ed/edEnrollHist/list";
	}

	/**
	 * 수강신청 변경이력 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ed/edEnrollHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edEnrollHist/form.do")
	public String addEdEnrollHistView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("edEnrollHistVO", new EdEnrollHistVO());
		return "ed/edEnrollHist/form";
	}

	/**
	 * 수강신청 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ed/edEnrollHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ed/edEnrollHist/regist.do", method = RequestMethod.POST)
	public String addEdEnrollHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, EdEnrollHistVO edEnrollHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("edEnrollHistVO", edEnrollHistVO);
			return "ed/edEnrollHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		edEnrollHistVO.setRegId(loginVO.getUserId());
		edEnrollHistVO.setUpdId(loginVO.getUserId());

		edEnrollHistService.registEdEnrollHist(edEnrollHistVO);
		status.setComplete();
		return "forward:/ed/edEnrollHist/list.do";
	}

	/**
	 * 수강신청 변경이력 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ed/edEnrollHist/form"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edEnrollHist/detail.do")
	public String updateEdEnrollHistView(@RequestParam("sel_enrollNo") String enrollNo, @RequestParam("sel_histSeq") String histSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		EdEnrollHistVO vo = new EdEnrollHistVO();
		vo.setEnrollNo(enrollNo);
		vo.setHistSeq(histSeq);
		// 변수명은 CoC 에 따라 edEnrollHistVO
		model.addAttribute(retrieveEdEnrollHist(vo, searchVO));
		return "ed/edEnrollHist/form";
	}

	/**
	 * 수강신청 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 EdEnrollHistVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("edEnrollHistVO") - 조회한 정보
	 * @exception Exception
	 */
	public EdEnrollHistVO retrieveEdEnrollHist(EdEnrollHistVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return edEnrollHistService.retrieveEdEnrollHist(vo);
	}

	/**
	 * 수강신청 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ed/edEnrollHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edEnrollHist/modify.do")
	public String updateEdEnrollHist(@ModelAttribute("searchVO") CmmDefaultVO searchVO, EdEnrollHistVO edEnrollHistVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("edEnrollHistVO", edEnrollHistVO);
			return "ed/edEnrollHist/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		edEnrollHistVO.setUpdId(loginVO.getUserId());

		edEnrollHistService.modifyEdEnrollHist(edEnrollHistVO);
		status.setComplete();
		return "forward:/ed/edEnrollHist/list.do";
	}

	/**
	 * 수강신청 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ed/edEnrollHist/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edEnrollHist/remove.do")
	public String deleteEdEnrollHist(EdEnrollHistVO edEnrollHistVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete EdEnrollHist : " + edEnrollHistVO.getEnrollNo());
		edEnrollHistService.removeEdEnrollHist(edEnrollHistVO);
		status.setComplete();
		return "forward:/ed/edEnrollHist/list.do";
	}

}
