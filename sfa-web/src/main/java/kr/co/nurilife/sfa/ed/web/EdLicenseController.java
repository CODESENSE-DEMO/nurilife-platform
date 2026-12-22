package kr.co.nurilife.sfa.ed.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ed.service.EdLicenseService;
import kr.co.nurilife.sfa.ed.service.EdLicenseVO;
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
 * @Class Name : EdLicenseController.java
 * @Description : 판매자격 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.12     신미경         최초생성
 * @ 2018.05.24     한승우         CSR-2018-0565 컬럼 추가에 따른 수정
 * @ 2021.10.15     이정민         CSR-2021-0520 정렬순서 변경
 * @ 2021.12.15     강민호         CSR-2021-0555 예외처리 보완
 * @ 2021.12.21     장혜린         CSR-2021-0051 개인정보 마스킹 적용
 *
 * @author 누리생명 영업지원시스템 개발팀 (신미경)
 * @since 2015.07.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class EdLicenseController {

	private static final Logger LOGGER = LoggerFactory.getLogger(EdLicenseController.class);

	/** EdLicenseService */
	@Resource(name = "edLicenseService")
	private EdLicenseService edLicenseService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 판매자격 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ed/edLicense/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ed/edLicense/list.do")
	public String retrieveEdLicenseList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = edLicenseService.retrieveEdLicenseList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = edLicenseService.retrieveEdLicenseListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ed/edLicense/list";
	}

	/**
	 * 판매자격 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ed/edLicense/form"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edLicense/form.do")
	public String addEdLicenseView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("edLicenseVO", new EdLicenseVO());
		return "ed/edLicense/form";
	}

	/**
	 * 판매자격을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ed/edLicense/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ed/edLicense/regist.do", method = RequestMethod.POST)
	public String addEdLicense(@ModelAttribute("searchVO") CmmDefaultVO searchVO, EdLicenseVO edLicenseVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("edLicenseVO", edLicenseVO);
			return "ed/edLicense/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		edLicenseVO.setRegId(loginVO.getUserId());
		edLicenseVO.setUpdId(loginVO.getUserId());

		edLicenseService.registEdLicense(edLicenseVO);
		status.setComplete();
		return "forward:/ed/edLicense/list.do";
	}

	/**
	 * 판매자격 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ed/edLicense/form"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edLicense/detail.do")
	public String updateEdLicenseView(@RequestParam("sel_licenseNo") String licenseNo, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		EdLicenseVO vo = new EdLicenseVO();
		vo.setLicenseNo(licenseNo);
		// 변수명은 CoC 에 따라 edLicenseVO
		model.addAttribute(retrieveEdLicense(vo, searchVO));
		return "ed/edLicense/form";
	}

	/**
	 * 판매자격을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 EdLicenseVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("edLicenseVO") - 조회한 정보
	 * @exception Exception
	 */
	public EdLicenseVO retrieveEdLicense(EdLicenseVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return edLicenseService.retrieveEdLicense(vo);
	}

	/**
	 * 판매자격을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ed/edLicense/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edLicense/modify.do")
	public String updateEdLicense(@ModelAttribute("searchVO") CmmDefaultVO searchVO, EdLicenseVO edLicenseVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("edLicenseVO", edLicenseVO);
			return "ed/edLicense/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		edLicenseVO.setUpdId(loginVO.getUserId());

		edLicenseService.modifyEdLicense(edLicenseVO);
		status.setComplete();
		return "forward:/ed/edLicense/list.do";
	}

	/**
	 * 판매자격을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ed/edLicense/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edLicense/remove.do")
	public String deleteEdLicense(EdLicenseVO edLicenseVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete EdLicense : " + edLicenseVO.getLicenseNo());
		edLicenseService.removeEdLicense(edLicenseVO);
		status.setComplete();
		return "forward:/ed/edLicense/list.do";
	}

}
