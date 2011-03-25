package kr.co.nurilife.nbs.uw.web;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpSession;

import kr.co.nurilife.nbs.uw.service.UwAuthorityService;
import kr.co.nurilife.nbs.uw.service.UwAuthorityVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;
import kr.co.nurilife.nbs.cmm.service.LoginVO;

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
 * @Class Name : UwAuthorityController.java
 * @Description : 심사권한 Controller Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.16     조은비         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (조은비)
 * @since 2011.03.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Controller
public class UwAuthorityController {

	private static final Logger LOGGER = LoggerFactory.getLogger(UwAuthorityController.class);

	/** UwAuthorityService */
	@Resource(name = "uwAuthorityService")
	private UwAuthorityService uwAuthorityService;

	/** EgovPropertyService */
	@Resource(name = "propertiesService")
	protected EgovPropertyService propertiesService;

	/**
	 * 심사권한 목록을 조회한다. (pageing)
	 * @param searchVO - 조회할 정보가 담긴 CmmDefaultVO
	 * @param model
	 * @return "uw/uwAuthorityList"
	 * @exception Exception
	 */
	@RequestMapping(value = "/uw/uwAuthorityList.do")
	public String selectUwAuthorityList(@ModelAttribute("searchVO") CmmDefaultVO searchVO, ModelMap model) throws Exception {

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

		List<?> resultList = uwAuthorityService.selectUwAuthorityList(searchVO);
		model.addAttribute("resultList", resultList);

		int totCnt = uwAuthorityService.selectUwAuthorityListTotCnt(searchVO);
		paginationInfo.setTotalRecordCount(totCnt);
		model.addAttribute("paginationInfo", paginationInfo);

		return "uw/uwAuthorityList";
	}

	/**
	 * 심사권한 등록 화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "uw/uwAuthorityRegister"
	 * @exception Exception
	 */
	@RequestMapping(value = "/uw/addUwAuthorityView.do", method = RequestMethod.GET)
	public String addUwAuthorityView(@ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model) throws Exception {
		model.addAttribute("uwAuthorityVO", new UwAuthorityVO());
		return "uw/uwAuthorityRegister";
	}

	/**
	 * 심사권한을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/uw/uwAuthorityList.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/uw/addUwAuthority.do", method = RequestMethod.POST)
	public String addUwAuthority(@ModelAttribute("searchVO") CmmDefaultVO searchVO, UwAuthorityVO uwAuthorityVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("uwAuthorityVO", uwAuthorityVO);
			return "uw/uwAuthorityRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		uwAuthorityVO.setRegId(loginVO.getUserId());
		uwAuthorityVO.setUpdId(loginVO.getUserId());

		uwAuthorityService.insertUwAuthority(uwAuthorityVO);
		status.setComplete();
		return "forward:/uw/uwAuthorityList.do";
	}

	/**
	 * 심사권한 수정화면을 조회한다.
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param model
	 * @return "uw/uwAuthorityRegister"
	 * @exception Exception
	 */
	@RequestMapping("/uw/updateUwAuthorityView.do")
	public String updateUwAuthorityView(@RequestParam("sel_uwGradeCd") String uwGradeCd, @ModelAttribute("searchVO") CmmDefaultVO searchVO, Model model)
			throws Exception {
		UwAuthorityVO vo = new UwAuthorityVO();
		vo.setUwGradeCd(uwGradeCd);
		// 변수명은 CoC 에 따라 uwAuthorityVO
		model.addAttribute(selectUwAuthority(vo, searchVO));
		return "uw/uwAuthorityRegister";
	}

	/**
	 * 심사권한을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 UwAuthorityVO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @return @ModelAttribute("uwAuthorityVO") - 조회한 정보
	 * @exception Exception
	 */
	public UwAuthorityVO selectUwAuthority(UwAuthorityVO vo, @ModelAttribute("searchVO") CmmDefaultVO searchVO) throws Exception {
		return uwAuthorityService.selectUwAuthority(vo);
	}

	/**
	 * 심사권한을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/uw/uwAuthorityList.do"
	 * @exception Exception
	 */
	@RequestMapping("/uw/updateUwAuthority.do")
	public String updateUwAuthority(@ModelAttribute("searchVO") CmmDefaultVO searchVO, UwAuthorityVO uwAuthorityVO, BindingResult bindingResult, Model model,
			SessionStatus status, HttpSession session) throws Exception {

		if (bindingResult.hasErrors()) {
			model.addAttribute("uwAuthorityVO", uwAuthorityVO);
			return "uw/uwAuthorityRegister";
		}

		LoginVO loginVO = (LoginVO) session.getAttribute("loginVO");
		uwAuthorityVO.setUpdId(loginVO.getUserId());

		uwAuthorityService.updateUwAuthority(uwAuthorityVO);
		status.setComplete();
		return "forward:/uw/uwAuthorityList.do";
	}

	/**
	 * 심사권한을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VO
	 * @param searchVO - 목록 조회조건 정보가 담긴 VO
	 * @param status
	 * @return "forward:/uw/uwAuthorityList.do"
	 * @exception Exception
	 */
	@RequestMapping("/uw/deleteUwAuthority.do")
	public String deleteUwAuthority(UwAuthorityVO uwAuthorityVO, @ModelAttribute("searchVO") CmmDefaultVO searchVO, SessionStatus status) throws Exception {
		LOGGER.info("delete UwAuthority : " + uwAuthorityVO.getUwGradeCd());
		uwAuthorityService.deleteUwAuthority(uwAuthorityVO);
		status.setComplete();
		return "forward:/uw/uwAuthorityList.do";
	}

}
