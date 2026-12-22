package kr.co.nurilife.sfa.ed.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ed.service.EdEnrollNotiService;
import kr.co.nurilife.sfa.ed.service.EdEnrollNotiVO;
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
 * @Class Name : EdEnrollNotiController.java
 * @Description : 수강신청 통지 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.13     윤태식         최초생성
 * @ 2019.07.18     윤태식         CSR-2019-0446 금감원 지적사항 반영
 * @ 2022.06.14     오지은         CSR-2022-0421 개인정보 마스킹 적용
 * @ 2024.08.27     임재현         CSR-2024-0561 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 영업지원시스템 개발팀 (윤태식)
 * @since 2015.07.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class EdEnrollNotiController {

	private static final Logger LOGGER = LoggerFactory.getLogger(EdEnrollNotiController.class);

	/** EdEnrollNotiService */
	@Resource(name = "edEnrollNotiService")
	private EdEnrollNotiService edEnrollNotiService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 수강신청 통지 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ed/edEnrollNoti/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ed/edEnrollNoti/list.do")
	public String retrieveEdEnrollNotiList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = edEnrollNotiService.retrieveEdEnrollNotiList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = edEnrollNotiService.retrieveEdEnrollNotiListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ed/edEnrollNoti/list";
	}

	/**
	 * 수강신청 통지 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ed/edEnrollNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edEnrollNoti/form.do")
	public String addEdEnrollNotiView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("edEnrollNotiVO", new EdEnrollNotiVO());
		return "ed/edEnrollNoti/form";
	}

	/**
	 * 수강신청 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ed/edEnrollNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ed/edEnrollNoti/regist.do", method = RequestMethod.POST)
	public String addEdEnrollNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, EdEnrollNotiVO edEnrollNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("edEnrollNotiVO", edEnrollNotiVO);
			return "ed/edEnrollNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		edEnrollNotiVO.setRegId(loginVO.getUserId());
		edEnrollNotiVO.setUpdId(loginVO.getUserId());

		edEnrollNotiService.registEdEnrollNoti(edEnrollNotiVO);
		status.setComplete();
		return "forward:/ed/edEnrollNoti/list.do";
	}

	/**
	 * 수강신청 통지 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ed/edEnrollNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edEnrollNoti/detail.do")
	public String updateEdEnrollNotiView(@RequestParam("sel_enrollNo") String enrollNo, @RequestParam("sel_notiSeq") String notiSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		EdEnrollNotiVO vo = new EdEnrollNotiVO();
		vo.setEnrollNo(enrollNo);
		vo.setNotiSeq(notiSeq);
		// 변수명은 CoC 에 따라 edEnrollNotiVO
		model.addAttribute(retrieveEdEnrollNoti(vo, searchVO));
		return "ed/edEnrollNoti/form";
	}

	/**
	 * 수강신청 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 EdEnrollNotiVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("edEnrollNotiVO") - 조회한 정보
	 * @exception Exception
	 */
	public EdEnrollNotiVO retrieveEdEnrollNoti(EdEnrollNotiVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return edEnrollNotiService.retrieveEdEnrollNoti(vo);
	}

	/**
	 * 수강신청 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ed/edEnrollNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edEnrollNoti/modify.do")
	public String updateEdEnrollNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, EdEnrollNotiVO edEnrollNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("edEnrollNotiVO", edEnrollNotiVO);
			return "ed/edEnrollNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		edEnrollNotiVO.setUpdId(loginVO.getUserId());

		edEnrollNotiService.modifyEdEnrollNoti(edEnrollNotiVO);
		status.setComplete();
		return "forward:/ed/edEnrollNoti/list.do";
	}

	/**
	 * 수강신청 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ed/edEnrollNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edEnrollNoti/remove.do")
	public String deleteEdEnrollNoti(EdEnrollNotiVO edEnrollNotiVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete EdEnrollNoti : " + edEnrollNotiVO.getEnrollNo());
		edEnrollNotiService.removeEdEnrollNoti(edEnrollNotiVO);
		status.setComplete();
		return "forward:/ed/edEnrollNoti/list.do";
	}

}
