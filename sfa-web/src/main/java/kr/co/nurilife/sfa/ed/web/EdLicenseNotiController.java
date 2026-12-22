package kr.co.nurilife.sfa.ed.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ed.service.EdLicenseNotiService;
import kr.co.nurilife.sfa.ed.service.EdLicenseNotiVO;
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
 * @Class Name : EdLicenseNotiController.java
 * @Description : 판매자격 통지 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.15     조은비         최초생성
 * @ 2024.05.03     이정민         CSR-2024-0377 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 영업지원시스템 개발팀 (조은비)
 * @since 2015.07.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class EdLicenseNotiController {

	private static final Logger LOGGER = LoggerFactory.getLogger(EdLicenseNotiController.class);

	/** EdLicenseNotiService */
	@Resource(name = "edLicenseNotiService")
	private EdLicenseNotiService edLicenseNotiService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 판매자격 통지 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ed/edLicenseNoti/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ed/edLicenseNoti/list.do")
	public String retrieveEdLicenseNotiList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = edLicenseNotiService.retrieveEdLicenseNotiList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = edLicenseNotiService.retrieveEdLicenseNotiListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ed/edLicenseNoti/list";
	}

	/**
	 * 판매자격 통지 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ed/edLicenseNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edLicenseNoti/form.do")
	public String addEdLicenseNotiView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("edLicenseNotiVO", new EdLicenseNotiVO());
		return "ed/edLicenseNoti/form";
	}

	/**
	 * 판매자격 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ed/edLicenseNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ed/edLicenseNoti/regist.do", method = RequestMethod.POST)
	public String addEdLicenseNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, EdLicenseNotiVO edLicenseNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("edLicenseNotiVO", edLicenseNotiVO);
			return "ed/edLicenseNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		edLicenseNotiVO.setRegId(loginVO.getUserId());
		edLicenseNotiVO.setUpdId(loginVO.getUserId());

		edLicenseNotiService.registEdLicenseNoti(edLicenseNotiVO);
		status.setComplete();
		return "forward:/ed/edLicenseNoti/list.do";
	}

	/**
	 * 판매자격 통지 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ed/edLicenseNoti/form"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edLicenseNoti/detail.do")
	public String updateEdLicenseNotiView(@RequestParam("sel_licenseNo") String licenseNo, @RequestParam("sel_notiSeq") String notiSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		EdLicenseNotiVO vo = new EdLicenseNotiVO();
		vo.setLicenseNo(licenseNo);
		vo.setNotiSeq(notiSeq);
		// 변수명은 CoC 에 따라 edLicenseNotiVO
		model.addAttribute(retrieveEdLicenseNoti(vo, searchVO));
		return "ed/edLicenseNoti/form";
	}

	/**
	 * 판매자격 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 EdLicenseNotiVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("edLicenseNotiVO") - 조회한 정보
	 * @exception Exception
	 */
	public EdLicenseNotiVO retrieveEdLicenseNoti(EdLicenseNotiVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return edLicenseNotiService.retrieveEdLicenseNoti(vo);
	}

	/**
	 * 판매자격 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ed/edLicenseNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edLicenseNoti/modify.do")
	public String updateEdLicenseNoti(@ModelAttribute("searchVO") CmmDefaultVO searchVO, EdLicenseNotiVO edLicenseNotiVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("edLicenseNotiVO", edLicenseNotiVO);
			return "ed/edLicenseNoti/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		edLicenseNotiVO.setUpdId(loginVO.getUserId());

		edLicenseNotiService.modifyEdLicenseNoti(edLicenseNotiVO);
		status.setComplete();
		return "forward:/ed/edLicenseNoti/list.do";
	}

	/**
	 * 판매자격 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ed/edLicenseNoti/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edLicenseNoti/remove.do")
	public String deleteEdLicenseNoti(EdLicenseNotiVO edLicenseNotiVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete EdLicenseNoti : " + edLicenseNotiVO.getLicenseNo());
		edLicenseNotiService.removeEdLicenseNoti(edLicenseNotiVO);
		status.setComplete();
		return "forward:/ed/edLicenseNoti/list.do";
	}

}
