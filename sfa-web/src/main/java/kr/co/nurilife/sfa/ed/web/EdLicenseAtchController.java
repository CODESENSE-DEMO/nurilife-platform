package kr.co.nurilife.sfa.ed.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.sfa.ed.service.EdLicenseAtchService;
import kr.co.nurilife.sfa.ed.service.EdLicenseAtchVO;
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
 * @Class Name : EdLicenseAtchController.java
 * @Description : 판매자격 첨부 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.22     윤태식         최초생성
 * @ 2017.05.24     오지은         CSR-2017-0080 개인정보 마스킹 적용
 * @ 2019.07.05     최동욱         CSR-2019-0886 차세대 전환 대응
 * @ 2022.05.10     한승우         CSR-2022-0414 검색조건 기본값 변경
 * @ 2023.10.01     최동욱         CSR-2023-0881 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 영업지원시스템 개발팀 (윤태식)
 * @since 2015.07.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class EdLicenseAtchController {

	private static final Logger LOGGER = LoggerFactory.getLogger(EdLicenseAtchController.class);

	/** EdLicenseAtchService */
	@Resource(name = "edLicenseAtchService")
	private EdLicenseAtchService edLicenseAtchService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 판매자격 첨부 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "ed/edLicenseAtch/list"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ed/edLicenseAtch/list.do")
	public String retrieveEdLicenseAtchList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = edLicenseAtchService.retrieveEdLicenseAtchList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = edLicenseAtchService.retrieveEdLicenseAtchListCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "ed/edLicenseAtch/list";
	}

	/**
	 * 판매자격 첨부 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ed/edLicenseAtch/form"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edLicenseAtch/form.do")
	public String addEdLicenseAtchView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("edLicenseAtchVO", new EdLicenseAtchVO());
		return "ed/edLicenseAtch/form";
	}

	/**
	 * 판매자격 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ed/edLicenseAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/ed/edLicenseAtch/regist.do", method = RequestMethod.POST)
	public String addEdLicenseAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, EdLicenseAtchVO edLicenseAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("edLicenseAtchVO", edLicenseAtchVO);
			return "ed/edLicenseAtch/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		edLicenseAtchVO.setRegId(loginVO.getUserId());
		edLicenseAtchVO.setUpdId(loginVO.getUserId());

		edLicenseAtchService.registEdLicenseAtch(edLicenseAtchVO);
		status.setComplete();
		return "forward:/ed/edLicenseAtch/list.do";
	}

	/**
	 * 판매자격 첨부 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "ed/edLicenseAtch/form"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edLicenseAtch/detail.do")
	public String updateEdLicenseAtchView(@RequestParam("sel_licenseNo") String licenseNo, @RequestParam("sel_atchSeq") String atchSeq, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		EdLicenseAtchVO vo = new EdLicenseAtchVO();
		vo.setLicenseNo(licenseNo);
		vo.setAtchSeq(atchSeq);
		// 변수명은 CoC 에 따라 edLicenseAtchVO
		model.addAttribute(retrieveEdLicenseAtch(vo, searchVO));
		return "ed/edLicenseAtch/form";
	}

	/**
	 * 판매자격 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 EdLicenseAtchVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("edLicenseAtchVO") - 조회한 정보
	 * @exception Exception
	 */
	public EdLicenseAtchVO retrieveEdLicenseAtch(EdLicenseAtchVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return edLicenseAtchService.retrieveEdLicenseAtch(vo);
	}

	/**
	 * 판매자격 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ed/edLicenseAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edLicenseAtch/modify.do")
	public String updateEdLicenseAtch(@ModelAttribute("searchVO") CmmDefaultVO searchVO, EdLicenseAtchVO edLicenseAtchVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("edLicenseAtchVO", edLicenseAtchVO);
			return "ed/edLicenseAtch/form";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		edLicenseAtchVO.setUpdId(loginVO.getUserId());

		edLicenseAtchService.modifyEdLicenseAtch(edLicenseAtchVO);
		status.setComplete();
		return "forward:/ed/edLicenseAtch/list.do";
	}

	/**
	 * 판매자격 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/ed/edLicenseAtch/list.do"
	 * @exception Exception
	 */
	@RequestMapping("/ed/edLicenseAtch/remove.do")
	public String deleteEdLicenseAtch(EdLicenseAtchVO edLicenseAtchVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete EdLicenseAtch : " + edLicenseAtchVO.getLicenseNo());
		edLicenseAtchService.removeEdLicenseAtch(edLicenseAtchVO);
		status.setComplete();
		return "forward:/ed/edLicenseAtch/list.do";
	}

}
